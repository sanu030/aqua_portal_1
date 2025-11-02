package com.abm.mainet.water.ui.controller;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.service.IServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.service.IPlumberLicenseFormService;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;

@Primary @Controller
@RequestMapping("/PlumberLicenseAuth.html")
public class PlumberLicenseAuthController extends AbstractFormController<PlumberLicenseFormModel> {
    private static final Logger LOGGER = LoggerFactory.getLogger(PlumberLicenseAuthController.class);

    
    @Autowired
    IServiceMasterService iServiceMasterService;
    
    @Autowired
    private IPlumberLicenseFormService iPlumberLicenseFormService;

   
   
    

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView executeChangeOfOwner(@RequestParam("appId") final String refNo, final HttpServletRequest request) {
        sessionCleanup(request);
       
        getModel().bind(request);
        PlumberLicenseFormModel model = this.getModel();
        model.getPlumDto().setRefNum(refNo);
        
        //model.getWorkflowActionDto().setApplicationId(applicationId);
        
     
      //  model.setEventName(task.get().getServiceEventName());
        //changes by manish::::::set task.get().getTaskName():--start
        
        //end
       // model.setApplicationId(applicationId);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
       // int langId = UserSession.getCurrent().getLanguageId();
        //String serviceName = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE;
        final Long serviceId = iServiceMasterService.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE, orgId);
       // model.setServiceId(serviceId);
        // model.getWorkflowActionDto().setTaskName(task.get().getServiceEventName());
        try {
        	
        	
        	 PlumberLicenseRequestDTO plumDto = iPlumberLicenseFormService.getPlumberDetailsByReferanceNumber(refNo, orgId);
          /*  PlumberLicenseRequestDTO plumDto = plumberLicenseService.populateApplicationData(applicationId, orgId, langId,
                    serviceName, serviceId, model.getPlumDto().getAmount(), model.getPlumDto().getPlumLicFromDate(),
                    model.getPlumDto().getPlumLicToDate());
*/
            model.setPlumDto(plumDto);

        } catch (final Exception ex) {
            LOGGER.error("Problem while rendering form:", ex);
            return defaultExceptionFormView();
        }

        return new ModelAndView("PlumberLicenseFormView", MainetConstants.FORM_NAME, getModel());

    }

   

}
