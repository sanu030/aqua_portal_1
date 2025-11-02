package com.abm.mainet.water.ui.controller;

import java.io.Serializable;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;

@Primary @Controller
@RequestMapping("/NewWaterConnectionView.html")
public class NewWaterConnectionViewController extends AbstractFormController<NewWaterConnectionFormModel>
implements Serializable{
	
	private static final Logger LOGGER = LoggerFactory.getLogger(NewWaterConnectionViewController.class);
	
	
	    @Autowired
	    private INewWaterConnectionService iNewWaterConnectionService;
	
	  @RequestMapping(params = "showDetails", method = RequestMethod.POST)
	    public ModelAndView executeChangeOfOwner(@RequestParam("appId") long applicationId, final HttpServletRequest request) {
	        sessionCleanup(request);
	       
	        getModel().bind(request);
	        ModelAndView mv =null;
	        final NewWaterConnectionFormModel model = getModel();
	       // model.getPlumDto().setRefNum(refNo);
	        model.getReqDTO().setUserId(applicationId);
	        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
	    
	        try {
	        	
	        	NewWaterConnectionReqDTO reqDto = iNewWaterConnectionService.getShowVeiw( applicationId ,orgId);
	         
	        	model.setCsmrInfo(reqDto.getCsmrInfo());
	        	model.setApplicantDetailDto(reqDto.getApplicantDTO());
	        	model.setReqDTO(reqDto);
	        	
	        String slumNonSlumCode=	CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getSlumNonSlum(), UserSession.getCurrent().getOrganisation()).getLookUpDesc();
	        if(slumNonSlumCode!=null&&slumNonSlumCode.equalsIgnoreCase("Slum")) { 
	        mv = new ModelAndView("NewWaterConnectionDashbordViewSlum", "command", model);
	        }else if(slumNonSlumCode!=null&&slumNonSlumCode.equalsIgnoreCase("Non Slum"))  {
	        	 mv = new ModelAndView("NewWaterConnectionDashbordViewNonSulm", "command", model);
	        }

	        } catch (final Exception ex) {
	            LOGGER.error("Problem while rendering form:", ex);
	            return defaultExceptionFormView();
	        }
	        
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            return mv;
 	    }

	
	
	
	
	
	
	

}
