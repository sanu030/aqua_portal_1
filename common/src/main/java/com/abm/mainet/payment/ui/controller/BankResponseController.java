package com.abm.mainet.payment.ui.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jfree.util.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.service.IPortalSessionService;
import com.abm.mainet.common.ui.controller.AbstractController;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.payment.service.IPaymentService;
import com.abm.mainet.payment.ui.model.PaymentModel;

/**
 *
 * @author himanshu.bhavsar
 *
 */
@ServletSecurity(httpMethodConstraints = { @HttpMethodConstraint(value = "POST", transportGuarantee = TransportGuarantee.CONFIDENTIAL) })
@Primary
@Controller
@RequestMapping("ResponsePage.html")
public class BankResponseController extends AbstractController<PaymentModel> {

	@Autowired
	private IPaymentService paymentService;

	@Autowired
	private IPortalSessionService portalSessionService;

	public static final Logger LOG = LoggerFactory.getLogger(PaymentController.class);

	private ModelAndView paymentExceptionView(final Map<String, String> responseMap) {
		return new ModelAndView("payExceptionView", MainetConstants.REQUIRED_PG_PARAM.COMMAND, responseMap);
	}

	// Sbi response URLs using SBIepay
	@RequestMapping(params = "sbiSuccessUrl", method = RequestMethod.POST)
	public ModelAndView successSBICCAPayment(final HttpServletRequest httpServletRequest, final HttpServletResponse httpServletResponse) {
		String organisationId = String.valueOf(ApplicationSession.getInstance().getSuperUserOrganization().getOrgid());
		portalSessionService.setOrganisationData(httpServletRequest, httpServletResponse, organisationId);
		return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.SBIEPAY, httpServletRequest);
	}

	@RequestMapping(params = "sbiFailUrl", method = RequestMethod.POST)
	public ModelAndView failSBICCAPayment(final HttpServletRequest httpServletRequest) {
		return processPayResponse("failPayU", MainetConstants.PG_SHORTNAME.SBIEPAY, httpServletRequest);
	}

	// Bank of Baroda After Payment URLs using CCA
	@RequestMapping(params = "bobRedirect", method = RequestMethod.POST)
	public ModelAndView successBobCCAPayment(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse) {
		String organisationId = String.valueOf(ApplicationSession.getInstance().getSuperUserOrganization().getOrgid());
		portalSessionService.setOrganisationData(httpServletRequest, httpServletResponse, organisationId);
		return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.CCA, httpServletRequest);
	}

	@RequestMapping(params = "bobCancel", method = RequestMethod.POST)
	public ModelAndView failBobCCAPayment(final HttpServletRequest httpServletRequest) {
		return processPayResponse("cancelPayU", MainetConstants.PG_SHORTNAME.CCA, httpServletRequest);
	}
	
	// Indian Bank After Payment URLs using CCA
	@RequestMapping(params = "iBRedirect", method = RequestMethod.POST)
	public ModelAndView successIBCCAPayment(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse) {
		String organisationId = String.valueOf(ApplicationSession.getInstance().getSuperUserOrganization().getOrgid());
		portalSessionService.setOrganisationData(httpServletRequest, httpServletResponse, organisationId);
		return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.CCAIB, httpServletRequest);
	}

	@RequestMapping(params = "iBCancel", method = RequestMethod.POST)
	public ModelAndView failIBCCAPayment(final HttpServletRequest httpServletRequest) {
		return processPayResponse("cancelPayU", MainetConstants.PG_SHORTNAME.CCAIB, httpServletRequest);
	}
	
	@RequestMapping(params = "bOMRedirect", method = {RequestMethod.POST , RequestMethod.GET})	 
	public ModelAndView successbOMPayment(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse , @RequestParam(value="order_id", required = false) String orderId,
			@RequestParam(value="order_token", required = false) String orderToken) {
		String organisationId = String.valueOf(ApplicationSession.getInstance().getSuperUserOrganization().getOrgid());
		portalSessionService.setOrganisationData(httpServletRequest, httpServletResponse, organisationId);
		
		return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA, httpServletRequest);
	}
	
    @RequestMapping(params = "bomSuccess", method = RequestMethod.POST)
    public ModelAndView bomRedirect(final HttpServletRequest httpServletRequest) {
        return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA, httpServletRequest);
    }

    @RequestMapping(params = "bomFail", method = RequestMethod.POST)
    public ModelAndView bomCancel(final HttpServletRequest httpServletRequest) {
        return processPayResponse("cancelPayU", MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA, httpServletRequest);
    }
	


	private ModelAndView processPayResponse(String viewName, final String gatewayFlag, final HttpServletRequest httpServletRequest) {

		Map<String, String> responseMap = new HashMap<>(0);
		String finalPaymentStatus = "";
		try {
			responseMap = paymentService.finalResponsePage(httpServletRequest, gatewayFlag);
			if (responseMap != null) {
				finalPaymentStatus = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS);

				if (MainetConstants.PAYU_STATUS.SUCCESS.equalsIgnoreCase(finalPaymentStatus) && viewName.equals("successPayU")) {
					responseMap.put(MainetConstants.REQUIRED_PG_PARAM.APP_ID_LABEL, getApplicationSession().getMessage("common.payment.success"));
					responseMap.put(MainetConstants.BankParam.TXN_ID, MainetConstants.PG_REQUEST_PROPERTY.MCGM
							+responseMap.get(MainetConstants.BankParam.TXN_ID));
					
					LOG.error("This Request has been succesfully processed");
				}
				if (MainetConstants.PAYU_STATUS.FAIL.equalsIgnoreCase(finalPaymentStatus)
						|| MainetConstants.PAYU_STATUS.ABORTED.equalsIgnoreCase(finalPaymentStatus)) {

					LOG.error("This Request has been failed. Reason :" + responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ERR_STR));

					if (viewName.equals("successPayU") || viewName.equals("failPayU"))
						viewName = "failPayU";
					else
						viewName = "cancelPayU";
				}

			} else {
				Log.error("Exception occured while updating payment failure details");
				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION, "There is a Technical Error");
				return paymentExceptionView(responseMap);
			}
			return new ModelAndView(viewName, MainetConstants.REQUIRED_PG_PARAM.COMMAND, responseMap);

		} catch (final RuntimeException e) {
			LOG.error("Error Occurred in processPayResponse method " + this.getClass() + " :", e);

			if (!responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION)) {
				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION, "There is a Technical Error");
			}
			return paymentExceptionView(responseMap);

		} finally {
			sessionCleanup(httpServletRequest);
		}
	}
}