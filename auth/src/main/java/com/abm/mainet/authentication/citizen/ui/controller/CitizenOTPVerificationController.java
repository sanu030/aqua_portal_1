/**
 *
 */
package com.abm.mainet.authentication.citizen.ui.controller;

import java.util.Date;
import java.util.concurrent.TimeUnit;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.authentication.citizen.ui.model.CitizenOTPVerificationModel;
import com.abm.mainet.authentication.citizen.ui.model.CitizenResetPasswordModel;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.common.util.UtilityService;
import com.abm.mainet.common.utility.ApplicationContextProvider;

import org.springframework.context.annotation.Primary;

@Primary
@Controller
@RequestMapping("/CitizenOTPVerification.html")
public class CitizenOTPVerificationController extends AbstractFormController<CitizenOTPVerificationModel> {
	@RequestMapping(method = RequestMethod.GET)
	public ModelAndView index(final HttpServletRequest request) {
		sessionCleanup(request);
		bindModel(request);
		final CitizenOTPVerificationModel model = new CitizenOTPVerificationModel();
		final UserSession session = UserSession.getCurrent();
		model.setMobileNumber(session.getMobileNoToValidate());
		model.setOtpTime(session.getOtpTime());
		return new ModelAndView(getViewName(), MainetConstants.FORM_NAME, model);
	}

	@RequestMapping(method = RequestMethod.POST)
	public ModelAndView validateMobile(final HttpServletRequest request) {
		bindModel(request);
		final CitizenOTPVerificationModel model = getModel();

		String result = MainetConstants.BLANK;
		final Employee citizen = model.getCitizenByMobile();
		if (citizen != null) {
			if ((citizen.getAutMob() == null) || citizen.getAutMob().trim().equalsIgnoreCase(MainetConstants.UNAUTH)) {
				Date validFrom = null;

				if (citizen.getUpdatedDate() != null) {
					validFrom = citizen.getUpdatedDate();
				} else {
					validFrom = citizen.getOndate();
				}

				final boolean isValidPeriod = UtilityService.checkOTPValidityPeriod(validFrom,
						MainetConstants.OTP_VALIDITITY_IN_MINS, new Date());
				ModelAndView mv;
				if (isValidPeriod) {
					if (model.validateMobileByOTP(citizen.getEmploginname(), citizen.getEmplType())) {
						UserSession.getCurrent().setMobileNoToValidate(citizen.getEmpmobno());
						CitizenResetPasswordModel resetModel = ApplicationContextProvider.getApplicationContext()
								.getBean(CitizenResetPasswordModel.class);
						resetModel.setMobileNumber(citizen.getEmpmobno());
						mv = new ModelAndView("CitizenResetPassword", MainetConstants.FORM_NAME, resetModel);
						return mv;

					} else {
						model.addValidationError(
								getApplicationSession().getMessage("eip.admin.forgotPassword.otpVerificationFailed"));
						mv = new ModelAndView("CitizenOTPVerificationValidn", MainetConstants.FORM_NAME, model);
						mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME,
								model.getBindingResult());
						return mv;
					}
				} else {
					model.addValidationError(getApplicationSession().getMessage("otp.expired"));
					mv = new ModelAndView("CitizenOTPVerificationValidn", MainetConstants.FORM_NAME, model);
					mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, model.getBindingResult());
					return mv;
				}
			}
		}
		return defaultResult();
	}

	@RequestMapping(params = "ResendOTP", method = RequestMethod.POST)
	public @ResponseBody String resendOTP(final HttpServletRequest request) {

		bindModel(request);
		final CitizenOTPVerificationModel model = getModel();
		String result = null;

		final Employee citizen = model.getCitizenByMobile();
		if (citizen != null) {
			if ((citizen.getAutMob() == null) || citizen.getAutMob().trim().equalsIgnoreCase(MainetConstants.UNAUTH)) {
				long currentTime = System.currentTimeMillis();
				long beforeTime = UserSession.getCurrent().getSendOtpTime();
				long otpTotalTime = TimeUnit.SECONDS.toMillis(UserSession.getCurrent().getOtpTime());
				long time = currentTime - beforeTime;
				if (time < otpTotalTime) {
					result = getApplicationSession().getMessage("Otp Already Send Please Wait");
				} else {
					final boolean isValidPeriod = model.resendOTP(citizen);

					if (isValidPeriod) {
						result = MainetConstants.MENU.TRUE;
						UserSession.getCurrent().setSendOtpTime(System.currentTimeMillis());
					} else {
						result = getApplicationSession().getMessage("otp.sending.error");
					}
				}
			} else {
				result = getApplicationSession().getMessage("mobile.already.verified");
			}
		} else {
			result = getApplicationSession().getMessage("mobile.not.registered");
		}
		return result;
	}
}
