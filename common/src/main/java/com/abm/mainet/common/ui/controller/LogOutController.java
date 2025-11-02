package com.abm.mainet.common.ui.controller;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Base64;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.support.RequestContextUtils;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.ui.model.LogOutModel;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.UserSession;

@Controller
@Primary
@RequestMapping("/LogOut.html")
public class LogOutController extends AbstractController<LogOutModel> {

    @Autowired
    private IEmployeeService iEmployeeService;

    @RequestMapping(method = RequestMethod.GET)
    public ModelAndView index(@RequestParam(value = "data", required = false) final String data ,final HttpServletRequest request,
			final HttpServletResponse response) throws UnsupportedEncodingException {

		if (data != null) {
			if (URLDecoder.decode(new String((Base64.getDecoder().decode(data))), "UTF-8").equals(((CsrfToken) request.getAttribute("_csrf")).getToken())) {
				return logout(request, response);
			} else {
				return new ModelAndView("redirect:/CitizenHome.html");
			}
		} else {
			return logout(request, response);
		}
	}

	private ModelAndView logout(final HttpServletRequest request, final HttpServletResponse response) {
		Employee employee = UserSession.getCurrent().getEmployee();
        if ((employee != null)
                && (employee.getEmploginname() != null)
                && !employee.getEmploginname().equalsIgnoreCase(
                        ApplicationSession.getInstance().getMessage(
                                "citizen.noUser.loginName"))) {
            iEmployeeService.resetEmployeeLoggedInFlag(employee);
        }
        final Organisation org = UserSession.getCurrent().getOrganisation();
        // UserSession.getCurrent().setIsPIO(MainetConstants.IsDeleted.NOT_DELETE);
        final String loginName = ApplicationSession.getInstance().getMessage(
                "citizen.noUser.loginName");
        final Employee emp = getModel().getEmployeeByLoginName(loginName, org);
        final int languageId = UserSession.getCurrent().getLanguageId();
        final Map<Long, String> onlineBankList = UserSession.getCurrent()
                .getOnlineBankList();
        String requestLang = null;
        request.getSession(false).invalidate();

        if ((org != null) && (emp != null)) {
            UserSession.getCurrent().setOrganisation(org);
            UserSession.getCurrent().setEmployee(emp);
            UserSession.getCurrent().setLanguageId(languageId);
            // payment mode
            UserSession.getCurrent().setOnlineBankList(onlineBankList);// store
                                                                       // PayU
                                                                       // BANK
                                                                       // LIST
            if (languageId == 1) {
                requestLang = MainetConstants.DEFAULT_LOCALE_STRING;
            } else {
                requestLang = MainetConstants.DEFAULT_LOCAL_REG_STRING;
            }
            final LocaleResolver localeResolver = RequestContextUtils
                    .getLocaleResolver(request);
            localeResolver.setLocale(request, response,
                    StringUtils.parseLocaleString(requestLang));
            ApplicationSession.getInstance().getSuperUserOrganization()
                    .setLangId(Integer.valueOf(languageId).shortValue());
            return new ModelAndView("redirect:/CitizenHome.html");
        }
        return new ModelAndView("redirect:/CitizenHome.html");
	}
    
    @RequestMapping(method = RequestMethod.POST)
    public ModelAndView logout(@RequestParam("data") String data ,final HttpServletRequest request,
			final HttpServletResponse response) throws UnsupportedEncodingException {
		if (URLDecoder.decode(data, "UTF-8").equals(((CsrfToken) request.getAttribute("_csrf")).getToken())) {
			return index(data,request, response);
		}
		return new ModelAndView("redirect:/CitizenHome.html");
	}

    @RequestMapping(params = "resetFlag", produces = MainetConstants.URL_EVENT.JSON_APP, method = RequestMethod.POST)
    public @ResponseBody void resetFlag(final HttpServletRequest request, final HttpServletResponse response) {
        final Employee employee = UserSession.getCurrent().getEmployee();
        if ((employee != null)
                && (employee.getEmploginname() != null)
                && !employee.getEmploginname().equalsIgnoreCase(
                        ApplicationSession.getInstance().getMessage(
                                "citizen.noUser.loginName"))) {
            iEmployeeService.resetEmployeeLoggedInFlag(employee);
        }
        request.getSession(false).invalidate();
    }
}
