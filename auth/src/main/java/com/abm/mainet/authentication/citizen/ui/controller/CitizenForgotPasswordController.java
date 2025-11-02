/**
 *
 */
package com.abm.mainet.authentication.citizen.ui.controller;

import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;

import javax.imageio.ImageIO;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.authentication.citizen.ui.model.CitizenForgotPasswordModel;
import com.abm.mainet.authentication.citizen.ui.model.CitizenLoginModel;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.model.MenuRoleEntitlement;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.common.utility.ApplicationContextProvider;

@Primary @Controller
@RequestMapping("/CitizenForgotPassword.html")
public class CitizenForgotPasswordController extends AbstractFormController<CitizenForgotPasswordModel> {
    @RequestMapping(method = RequestMethod.GET)
    public ModelAndView index(final HttpServletRequest request) {
        sessionCleanup(request);
        return new ModelAndView(getViewName(), MainetConstants.FORM_NAME, getModel());
    }

    @RequestMapping(params = "IsRegisteredMobile", method = RequestMethod.POST)
    public ModelAndView isRegisteredCitizen(final HttpServletRequest request,
            @RequestParam("checkOTPTypeValue") final String type) {
    	if(valid(request)) {
        final BindingResult bindingResult = bindModel(request);
        final Cookie[] cookies = request.getCookies();
        final CitizenForgotPasswordModel model = getModel();
        getModel().setMobileNumberType(type);
        String result = null;
        String cookiesforaccessibility = null;
        for (final Cookie cookie : cookies) {
            if ((cookie.getName() != null) && cookie.getName().equalsIgnoreCase("accessibility")) {
                cookiesforaccessibility = cookie.getValue();
            }
        }
        if ((request.getSession().getAttribute("captcha")!=null) && request.getSession().getAttribute("captcha").equals(model.getCaptchaSessionLoginValue())
                || (cookiesforaccessibility!=null && cookiesforaccessibility.equalsIgnoreCase(MainetConstants.AUTH))) {

	        if (!bindingResult.hasErrors()) {
	            if ((model.getMobileNumber() != null) && !model.getMobileNumber().equalsIgnoreCase(MainetConstants.BLANK)) {
	                if (!model.ifRegisteredCitizenThenSendOTP(model.getMobileNumber())) {
	                    if (model.isAccountLock()) {
	                        model.addValidationError(getApplicationSession().getMessage("citizen.reset.pass.account.lock"));
	                    } else {
	                        model.addValidationError(getApplicationSession().getMessage("eip.citizen.forgotPassword.isRegisteredMobile"));
	                    }
	                } else {
	                    result = MainetConstants.SUCCESS;
						request.getSession().removeAttribute("captcha");
	                    getModel().setOtpTime(UserSession.getCurrent().getOtpTime());
						return new ModelAndView("CitizenOTPForgotPassword", MainetConstants.FORM_NAME, getModel());  
	                }
	            } else {
	                model.addValidationError(getApplicationSession().getMessage("eip.citizen.forgotPassword.mobileNoMandatory"));
	            }
	        } else {
	
	            for (final Object error : bindingResult.getAllErrors()) {
	                if (error instanceof FieldError) {
	
	                }
	                if (error instanceof ObjectError) {
	
	                }
	            }
	        }
        
        }else {
        	model.addValidationError(MainetConstants.CAPTCHA_NOT_MATCHED);
        }

       final ModelAndView mv = new ModelAndView("CitizenForgotPasswordValidn", MainetConstants.FORM_NAME, model);
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, model.getBindingResult());
		return mv;   
    	}else {
    		return null;
    	}
    }

    @RequestMapping(params = "changeMobileNumber", method = RequestMethod.POST)
    public ModelAndView changeMobileNumber(final HttpServletRequest request,
            @RequestParam("checkOTPTypeValue") final String type) {
    	if(valid(request)) {
        final BindingResult bindingResult = bindModel(request);
        final CitizenForgotPasswordModel model = getModel();
        getModel().setMobileNumberType(type);
        final Cookie[] cookies = request.getCookies();
        String cookiesforaccessibility = null;
        String result = null;
        for (final Cookie cookie : cookies) {
            if ((cookie.getName() != null) && cookie.getName().equalsIgnoreCase("accessibility")) {
                cookiesforaccessibility = cookie.getValue();
            }
        }
        final Employee emp = UserSession.getCurrent().getEmployee();
        if (emp.getEmpGender() != null && emp.getEmpGender().length() > 1) {
            emp.setEmpGender(model.getNonHierarchicalLookUpObject(new Long(emp.getEmpGender())).getLookUpCode());
        }
        if ((request.getSession().getAttribute("captcha")!=null && request.getSession().getAttribute("captcha").equals(model.getCaptchaSessionLoginValue()))
                || (cookiesforaccessibility!=null && cookiesforaccessibility.equalsIgnoreCase(MainetConstants.AUTH))) {
	        if (!bindingResult.hasErrors()) {
	            if ((model.getMobileNumber() != null) && !model.getMobileNumber().equalsIgnoreCase(MainetConstants.BLANK)) {
	                if (!model.isUniqueMobileNumber(model.getMobileNumber())) {
	                    model.addValidationError( getApplicationSession().getMessage("Employee.uniqueMobileNum"));
	                } else {
	                    if (!model.oneTimePasswordStep2(emp)) {
	                        model.addValidationError(getApplicationSession().getMessage("eip.citizen.forgotPassword.isRegisteredMobile"));
	                    } else {
	                    	request.getSession().removeAttribute("captcha");
	                        return new ModelAndView("CitizenOTPForgotPassword", MainetConstants.FORM_NAME, getModel());  
	
	                    }
	                }
	            } else {
	                model.addValidationError(getApplicationSession().getMessage("eip.citizen.forgotPassword.mobileNoMandatory"));
	            }
	        } else {
	
	            for (final Object error : bindingResult.getAllErrors()) {
	                if (error instanceof FieldError) {
	
	                }
	                if (error instanceof ObjectError) {
	
	                }
	            }
	        }
        }else {
        	model.addValidationError(MainetConstants.CAPTCHA_NOT_MATCHED);
        }

        final ModelAndView mv = new ModelAndView("CitizenForgotPasswordValidn", MainetConstants.FORM_NAME, model);
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, model.getBindingResult());
		return mv;
    	}else {
    		return null;
    	}
    }

    @RequestMapping(params = "OTPVerficationFrm", method = RequestMethod.POST)
    public ModelAndView getOTPVerficationForm(final HttpServletRequest request,
            @RequestParam("checkOTPTypeValue") final String type) {
        bindModel(request);
        final CitizenForgotPasswordModel model = getModel();
        if (type.equals("Nonregister")) {
        }
        model.setMobileNumberType(type);
        model.setOtpTime(UserSession.getCurrent().getOtpTime());//Long.valueOf(getAppSession().getMessage("otp.validation.time"))
        return new ModelAndView("CitizenOTPForgotPassword", MainetConstants.FORM_NAME, model);
    }

    @RequestMapping(params = "ResendOTP", method = RequestMethod.POST)
    public @ResponseBody String resendOTP(final HttpServletRequest request) {

        bindModel(request);
        final CitizenForgotPasswordModel model = getModel();
        String result = null;

        Employee citizen = null;
        if (model.getMobileNumberType().equals(MainetConstants.MOBILE_NUMBER_IDENTIFICATION.REGISTERED_NUMBER)) {
            citizen = model.getCitizenByMobile();
        } else {
            citizen = UserSession.getCurrent().getEmployee();
        }

        if (citizen != null) {
        	long currentTime=System.currentTimeMillis();
        	long beforeTime=UserSession.getCurrent().getSendOtpTime();
        	long otpTotalTime = TimeUnit.SECONDS.toMillis(UserSession.getCurrent().getOtpTime());
        	long time=currentTime-beforeTime;
           if(time<otpTotalTime) {
        	   result = getApplicationSession().getMessage("Otp Already Send Please Wait");
           	}else {
           	 final boolean isValidPeriod = model.oneTimePasswordStep2(citizen);

             if (isValidPeriod) {
                 result = MainetConstants.MENU.TRUE;
                 getModel().setOtpTime(UserSession.getCurrent().getOtpTime());
                 UserSession.getCurrent().setSendOtpTime(System.currentTimeMillis());
             } else {
                 result = getApplicationSession().getMessage("eip.citizen.otp.send.failed");
             }
           	}
        } else {
            result = getApplicationSession().getMessage("Employee.mobileNumNotReg");
        }
        return result;
    }

    @RequestMapping(params = "verifyOTP", method = RequestMethod.POST)
    public Object verficationOfOTP(final HttpServletRequest request, @RequestParam("checkOTPTypeValue") final String type) {
        String result = MainetConstants.BLANK;
        bindModel(request);
        
        result = getModel().verficationOfOTP();
        if(result.equals("success")) {
        	if(type.equals("Register")) {
        		 return new ModelAndView("CitizenSetForgotPassword", MainetConstants.FORM_NAME, getModel()); 
        	//If User Is Not Login Then Not Allowed To Update Mobile Number
        	}else if(UserSession.getCurrent().getEmployee()!=null && !UserSession.getCurrent().getEmployee().getEmploginname().equals("NOUSER") && UserSession.getCurrent().getEmployee().getLoggedIn().equals("Y")){
        		if (getModel().setMobileNumber()) {
                    return new ModelAndView("redirect://CitizenHome.html?forgotOTPView");
                } else {
                    getModel().addValidationError(getApplicationSession().getMessage("eip.citizen.resetPassword.failed"));
                }
        	}
        }
        else {
        	getModel().addValidationError(result);
        }
        final ModelAndView mv = new ModelAndView("CitizenOTPForgotPasswordValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
    }

   

    @RequestMapping(params = "ResetPasswordFrm", method = RequestMethod.POST)
    public ModelAndView getResetPasswordFrm(final HttpServletRequest request) {
        bindModel(request);
        return new ModelAndView("CitizenSetForgotPassword", MainetConstants.FORM_NAME, getModel());
    }

    @RequestMapping(params = "doResetPassword", method = RequestMethod.POST)
    public Object setPassword(final HttpServletRequest request) {
        bindModel(request);
        final CitizenForgotPasswordModel model = getModel();
        String result = null;

        final Employee citizen = model.getCitizenByMobile();
        if (citizen != null) {
            if (model.setPassword(citizen)) {

                if (((MenuRoleEntitlement.getCurrentMenuRoleManager().getChildList() == null)
                        || MenuRoleEntitlement.getCurrentMenuRoleManager().getChildList().isEmpty())
                        && ((MenuRoleEntitlement.getCurrentMenuRoleManager().getParentList() == null)
                                || MenuRoleEntitlement.getCurrentMenuRoleManager().getParentList().isEmpty())) {
                    model.accessListAndMenuForCitizen(citizen);
                }
                result = MainetConstants.MENU.TRUE;
                CitizenLoginModel resetModel = ApplicationContextProvider.getApplicationContext().getBean(CitizenLoginModel.class);
                return new ModelAndView("CitizenLogin", MainetConstants.FORM_NAME, resetModel);
               // return new ModelAndView("CitizenLogin");
            } else {
                getModel().addValidationError(getApplicationSession().getMessage("eip.citizen.resetPassword.failed"));
            }
        } else {
            getModel().addValidationError(getApplicationSession().getMessage("eip.citizen.resetPassword.failed"));
        }

        final ModelAndView mv = new ModelAndView("CitizenOTPForgotPasswordValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
    }

    @RequestMapping(params = "updateMobileNumber", produces = "application/json", method = RequestMethod.POST)
    public @ResponseBody String setMobileNumber(final HttpServletRequest request) {
        bindModel(request);
        final CitizenForgotPasswordModel model = getModel();

        String result = MainetConstants.BLANK;

        if (model.setMobileNumber()) {
            result = MainetConstants.MENU.TRUE;
        } else {
            result = getApplicationSession().getMessage("eip.citizen.resetPassword.failed");
        }

        return result;

    }
    @RequestMapping(method = RequestMethod.GET, params = "captcha")
    public void GlobalPolicy(final HttpServletRequest httpServletRequest, final HttpServletResponse response,
            @RequestParam final String id) {

        final ApplicationSession session = ApplicationSession.getInstance();
        final int width = 150;
        final int height = 50;
        char[] alphNum;
        try {
            final BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            final Graphics2D g2d = bufferedImage.createGraphics();
            final Font font = new Font("Georgia", Font.BOLD, 20);
            g2d.setFont(font);
            final RenderingHints rh = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            rh.put(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g2d.setRenderingHints(rh);
            final GradientPaint gp = new GradientPaint(0, 0,
                    Color.LIGHT_GRAY, 0, height / 2, Color.white, true);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, width, height);
            g2d.setColor(new Color(51, 51, 51));
            if (session.getMessage("captcha.enable").equalsIgnoreCase(MainetConstants.MENU.FALSE)) {
                alphNum = MainetConstants.NO_CAPTCHA_GENERATE_VALUE.toCharArray();
            } else {
                alphNum = MainetConstants.CAPTCHA_GENERATE_VALUE.toCharArray();
            }
            final SecureRandom rnd = new SecureRandom();
            final StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 4; i++) {
                sb.append(alphNum[rnd.nextInt(alphNum.length)]);
            }
            final String generatedCaptcha = sb.toString();
            httpServletRequest.getSession().setAttribute("captcha", generatedCaptcha);
            final char[] charArray = generatedCaptcha.toCharArray();
            int x = 0;
            int y = 0;
            for (int i = 0; i < charArray.length; i++) {
                x += 10 + (Math.abs(rnd.nextInt()) % 15);
                y = 20 + (Math.abs(rnd.nextInt()) % 20);
                g2d.drawChars(charArray, i, 1, x, y);
            }
            g2d.dispose();
            response.setContentType(MainetConstants.GrievanceConstants.CONTENT_TYPE_PNG);
            final OutputStream os = response.getOutputStream();
            ImageIO.write(bufferedImage, MainetConstants.GrievanceConstants.PNG, os);
            os.close();

        } catch (final IOException e) {
            logger.error(e);
        }
    }

}
