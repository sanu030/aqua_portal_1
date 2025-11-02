package com.abm.mainet.water.ui.controller;
import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.ui.model.QRCodeDataModel;

@Controller
@RequestMapping("/QRCodeData.html")
@CrossOrigin
public class QRCodeDataController extends AbstractFormController<QRCodeDataModel>{
	
	@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView index(HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		ModelAndView modelAndView = null;
		final QRCodeDataModel model = getModel();
		modelAndView = new ModelAndView("qrCodeData", MainetConstants.FORM_NAME, model);
		modelAndView.addObject(MainetConstants.FORM_NAME, model);
		return modelAndView;
	}
	
	@RequestMapping(params = "applicationDetails", method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView applicationDetails(@RequestParam("applicationNo") String applicationNo,
			@RequestParam("applicantName") String applicantName,
			@RequestParam("approvingAuthority") String approvingAuthority,
			@RequestParam("approvingDate") String approvingDate) {
		ModelAndView modelAndView = null;
		modelAndView = new ModelAndView("qrCodeData");
		modelAndView.addObject("applicationNo", applicationNo);
		modelAndView.addObject("applicantName", applicantName);
		modelAndView.addObject("approvingAuthority", approvingAuthority);
		modelAndView.addObject("approvingDate", approvingDate);
		return modelAndView;
	}
}
