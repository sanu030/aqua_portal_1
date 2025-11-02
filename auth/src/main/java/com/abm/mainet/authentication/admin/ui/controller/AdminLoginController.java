package com.abm.mainet.authentication.admin.ui.controller;

import java.util.Date;
import java.util.UUID;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.authentication.admin.ui.model.AdminLoginModel;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.common.util.Utility;

@Primary
@Controller
@RequestMapping("/AdminLogin.html")
public class AdminLoginController extends
        AbstractFormController<AdminLoginModel> {

    @Autowired
    private IEmployeeService iEmployeeService;

    @RequestMapping(method = RequestMethod.GET)
    public ModelAndView index(final HttpServletRequest request,
            final HttpServletResponse response) {
        if (isRestrictClickJacking()) {
            response.addHeader("X-FRAME-OPTIONS", MainetConstants.DENY);
        }
        sessionCleanup(request);
        final UserSession session = UserSession.getCurrent();
        UserSession.getCurrent().setUserAgent(request.getHeader("User-Agent"));
        String key = UUID.randomUUID().toString();
		String substringKey = key.substring(key.length() - 17, key.length() - 1);
		session.setUniqueKeyId(substringKey);
        return new ModelAndView("AdminLogin", MainetConstants.FORM_NAME, new AdminLoginModel());
    }

    @RequestMapping(method = RequestMethod.POST)
    public @ResponseBody String authenticatAdminEmployee(final HttpServletRequest request) {
        final BindingResult bindingResult = bindModel(request);
        final Cookie[] cookies = request.getCookies();
        String result = null;
        final AdminLoginModel model = getModel();
        final Employee adminEmployee = model.getAdminEmployee();
        String cookiesforaccessibility = null;
        for (final Cookie cookie : cookies) {
            if ((cookie.getName() != null) && cookie.getName().equalsIgnoreCase("accessibility")) {
                cookiesforaccessibility = cookie.getValue();
            }
        }

        if (request.getSession().getAttribute("captcha").equals(model.getCaptchaSessionLoginValue())
                || (cookiesforaccessibility!=null && cookiesforaccessibility.equalsIgnoreCase(MainetConstants.AUTH))) {

        if (!bindingResult.hasErrors()) {

                final Employee loggedEmployee = model.validateEmployee(
                        adminEmployee.getEmploginname(),
                        adminEmployee.getEmppassword());
                final Organisation organisation = UserSession.getCurrent()
                        .getOrganisation();
                if (loggedEmployee != null) {
                    if (organisation == null) {
                        UserSession.getCurrent().setOrganisation(
                                loggedEmployee.getOrganisation());
                    }
                    if ((null != loggedEmployee.getLockUnlock())
                            && loggedEmployee.getLockUnlock().equals(MainetConstants.NEC.ADVOCATE)) {
                        return "accountLock";
                    }
                    if (null != loggedEmployee.getEmpexpiredt() && new Date().after(loggedEmployee.getEmpexpiredt())) {
                    	return "passwordExpired";
            		}
                    if((null !=loggedEmployee.getLoggedIn()) && loggedEmployee.getLoggedIn().equals(MainetConstants.Common_Constant.FREE)) {
                    	return "FirstLogin";
                    }
                    if (!model.isCitizenEmployee(loggedEmployee)
                            && !model.isAgencyEmployee(loggedEmployee)) {
                        final boolean isOTPVerifed = model
                                .isOTPVerificationDone(loggedEmployee);

                        if (isOTPVerifed) {

                            loggedEmployee.setEmppiservername(Utility
                                    .getClientIpAddress(request));
                            loggedEmployee.setEmpisecuritykey(request
                                    .getRequestedSessionId());
                            model.setUserSession(loggedEmployee);
                            iEmployeeService
                                    .setEmployeeLoggedInFlag(loggedEmployee);
                            model.accessListAndMenuForAdmin(loggedEmployee);
                            result = model.redirectTo(loggedEmployee);

                        } else {
                            UserSession.getCurrent().setMobileNoToValidate(loggedEmployee.getEmpmobno());
                            result = "AdminOTPVerification.html";
                        }
                    } else {
                        return MainetConstants.BLANK;
                    }

                } else {
                    return MainetConstants.BLANK;
                }
            }
            return result;
        } else {
            return MainetConstants.CAPTCHA_NOT_MATCHED;
        }
    }

    @RequestMapping(method = RequestMethod.POST, params = "passEncrypt")
    public @ResponseBody String getEncrypted(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final AdminLoginModel model = getModel();
        return model.getEncryptData();
    }

    public boolean isRestrictClickJacking() {
        Boolean restrictClickJacking = false;
        final String restrictClickJackingCheck = ApplicationSession.getInstance()
                .getMessage(MainetConstants.SECURITY_FLAG.CLICK_JACKING_CHECK);
        if ((restrictClickJackingCheck != null)
                && restrictClickJackingCheck.equals(MainetConstants.YES)) {
            restrictClickJacking = true;
        }
        return restrictClickJacking;
    }
}
