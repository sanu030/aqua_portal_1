
package com.abm.mainet.water.ui.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.service.IPortalSessionService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.water.ui.model.WaterBillPaymentModel;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;

/**
 * @author Rahul.Yadav
 *
 */
@Primary
@Controller
@RequestMapping("/WaterBillPayment.html")
public class WaterBillPaymentController extends AbstractFormController<WaterBillPaymentModel> {

	@Autowired
	private IPortalSessionService iPortalSessionService;

	@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView index(final HttpServletRequest request) {
		sessionCleanup(request);
		return defaultResult();
	}

	@RequestMapping(method = RequestMethod.POST, params = "serachWaterBillPayment")
	public ModelAndView searchWaterBillRecords(final HttpServletRequest httpServletRequest) throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		final WaterBillPaymentModel model = getModel();
		model.getBillPaymentData();
		ModelAndView mv = null;

		if (model.hasValidationErrors()) {
			mv = new ModelAndView("WaterCommonBillPayment", MainetConstants.FORM_NAME, getModel());
		} else {
			mv = new ModelAndView("serachBillPayment", MainetConstants.FORM_NAME, getModel());
		}
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "searchBillPay")
	public ModelAndView searchBillPay(final HttpServletRequest httpServletRequest,
			@RequestParam(value = "consumerNo") String consumerNo) throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		final WaterBillPaymentModel model = getModel();
		model.setCcnNumber(consumerNo);
		model.getBillPaymentData();
		return new ModelAndView("WaterBillPaymentUlbHome", MainetConstants.FORM_NAME, model);
	}

	// Method added as part of Android Mobile Integration
	@RequestMapping(method = RequestMethod.POST, params = "mobileSearchBillPay")
	public ModelAndView mobileSearchBillPay(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse, @RequestParam(value = "consumerNo") String consumerNo)
					throws JsonParseException, JsonMappingException, IOException, ServletException {
		bindModel(httpServletRequest);
		final WaterBillPaymentModel model = getModel();
		String organisationId = String.valueOf(ApplicationSession.getInstance().getSuperUserOrganization().getOrgid());
		iPortalSessionService.setOrganisationData(httpServletRequest, httpServletResponse, organisationId);
		model.setCcnNumber(consumerNo);
		model.setMobileTransaction(true);// To identify the mobile transaction details
		model.getBillPaymentData();
		return new ModelAndView("MobileWaterBillPayment", MainetConstants.FORM_NAME, model);
	}
}
