package com.abm.mainet.common.ui.controller;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;


import com.abm.mainet.common.ui.model.ChallanModel;

/**
 * @author Rahul.Yadav
 *
 */
@Primary @Controller
@RequestMapping("/ChallanAtULBCounter.html")
public class ChallanAtULBCounterController extends AbstractFormController<ChallanModel> {
	
    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("ChallanAtULBCounter.html");
        this.getModel().setPageUrlFlag("N");
        return defaultResult();
    }
    

    @RequestMapping(method = {RequestMethod.POST }, params = "searchBillPay")
    public ModelAndView challanVerificationDashBoard(@RequestParam(value ="consumerNo") final String applicationId,
    		@RequestParam(value ="billNo", required = false) final String challanNo,
            final HttpServletRequest httpServletRequest) {
    	logger.info("Searching Challan Number  :" + applicationId);
        //bindModel(httpServletRequest);
        final ChallanModel model = getModel();
        model.setRedirectFromIndex(false);
        model.setApplicationNo(applicationId);
        model.setChallanDetails(null);
        try {
			model.searchChallanDetails();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			this.getModel().addValidationError("challan not found for application number : " + applicationId);
			return customDefaultMyResult("ChallanVerificationDashBoardUlb");					
		}
        model.setExpiredFlag(false);
        model.setPageUrlFlag("C");
        return new ModelAndView("ChallanVerificationDashBoardUlb","command", getModel());
    }

	
    
}
