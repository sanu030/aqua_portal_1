package com.abm.mainet.water.ui.controller;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.service.IServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.service.FileUploadServiceValidator;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.service.NewConsultantPlumbingLicenseService;
import com.abm.mainet.water.ui.model.NewConsultantPlumbingLicenseModel;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;

@Primary
@Controller
@RequestMapping("/NewConsultantPlumbingLicense.html")
public class NewConsultantPlumbingLicenseController extends AbstractFormController<NewConsultantPlumbingLicenseModel> {

	@Autowired
	private NewConsultantPlumbingLicenseService newConsultantPlumbingLicenseService;
	
	@Autowired
	 private transient IServiceMasterService serviceMaster;

	private static final Logger LOGGER = LoggerFactory.getLogger(NewConsultantPlumbingLicenseController.class);

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final NewConsultantPlumbingLicenseModel model = getModel();
		 model.getPlumDto().setFlag(MainetConstants.FlagY);
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		model.getPlumDto().setOrgId(orgId);
		ModelAndView mv = null;
		mv = new ModelAndView("NewConsultantPlumberLicenseForm", MainetConstants.FORM_NAME, model);
		mv.addObject(MainetConstants.REQUIRED_PG_PARAM.COMMAND, model);
		return mv;
	}
	
	 @RequestMapping(method = RequestMethod.POST, params = "getConsultantPlumberForm")
	    public ModelAndView plumberForm(final HttpServletRequest httpServletRequest) {
	        //sessionCleanup(httpServletRequest);
	        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
	        final NewConsultantPlumbingLicenseModel model = this.getModel();
	        ModelAndView mv = null;
	        mv = new ModelAndView("NewConsultantPlumbingLicense", MainetConstants.FORM_NAME, getModel());
	        mv.addObject(MainetConstants.REQUIRED_PG_PARAM.COMMAND, getModel());
	        return mv;
	    }

	@RequestMapping(method = RequestMethod.POST, params = "getLicApplicantDet")
	public ModelAndView searchWaterRecords(final HttpServletRequest httpServletRequest)
			throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);

		final NewConsultantPlumbingLicenseModel model = getModel();
		 model.getPlumDto().setFlag(MainetConstants.FlagN);
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		 final Long serviceId =
		serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.NEW_CONSULTANT_LICENSE,orgId);

		// String serviceName =
		// MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL;
		if (model.getPlumDto().getPlumberLicenceNo().equals(null)
				|| model.getPlumDto().getPlumberLicenceNo().isEmpty()) {
			model.getPlumDto().setFlag(MainetConstants.FlagY);
			getModel().addValidationError(ApplicationSession.getInstance().getMessage("enter.license"));
			return defaultResult();
		}
		PlumberLicenseRequestDTO getplumberDetails = newConsultantPlumbingLicenseService
				.getPlumberDetailsByLicenseNumber(orgId, model.getPlumDto().getPlumberLicenceNo());
		
		String serviceCode = MainetConstants.WaterServiceShortCode.NEW_CONSULTANT_LICENSE;
		if(serviceCode !=null) {
			if(MainetConstants.ServiceShortCode.New_Consultant_Lic.equalsIgnoreCase(serviceCode)) {
				if (getplumberDetails.getRenewalFlag() != null && getplumberDetails.getRenewalFlag().equals(MainetConstants.FlagD)) {
					model.getPlumDto().setFlag(MainetConstants.FlagY);
					getModel().addValidationError(ApplicationSession.getInstance()
							.getMessage("Please Renewal Plumber Licence First After That Apply For New Consultant"));
				} else {
					model.setDefaulter(getplumberDetails.isDefaulter());
					getplumberDetails.setServiceId(serviceId);
					getplumberDetails.setOrgId(orgId);
					model.setPlumDto(getplumberDetails);
					
				}
			}/*else {
				if (getplumberDetails.getRenewalFlag() != null
						&& getplumberDetails.getRenewalFlag().equals(MainetConstants.FlagN)) {
					model.getPlumDto().setFlag(MainetConstants.FlagY);
					getModel().addValidationError(ApplicationSession.getInstance()
							.getMessage("Please Renewal Plumber Licence Between 1st-March To 30th-April"));
				} else {
					model.setDefaulter(getplumberDetails.isDefaulter());
					getplumberDetails.setServiceId(serviceId);
					getplumberDetails.setOrgId(orgId);
					model.setPlumDto(getplumberDetails);
					
				}
			}*/
		}
		
		
		model.findConsultantApplicableCheckListAndCharges(serviceId, orgId,serviceCode);

		ModelAndView mv = null;
		mv = new ModelAndView("SearchConsultantAppData", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;

	}

}
