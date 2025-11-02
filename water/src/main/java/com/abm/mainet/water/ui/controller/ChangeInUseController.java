package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.IOException;
import java.util.Map.Entry;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.service.FileUploadServiceValidator;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.water.dto.RTSCommonDTO;
import com.abm.mainet.water.dto.RTSRequestDTO;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.ui.model.RTSModel;

@Controller
@RequestMapping("/ChangeInUse.html")
public class ChangeInUseController extends AbstractFormController<RTSModel> {
	
	@Autowired
	IPortalServiceMasterService iPortalService;
	
	@Autowired
	RTSService rtsService;
	
	@RequestMapping(method = { RequestMethod.POST,RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest, @RequestParam(value="str",required=false) String str,
			@RequestParam(value="ns",required=false) String ns, @RequestParam(value="ULBID",required=false) String ULBID,@RequestParam(value="ULBDistrict",required=false) String ULBDistrict) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("ChangeInUse.html");
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        getModel().bind(httpServletRequest);
       
        final RTSModel model = this.getModel();
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final Long serviceId = iPortalService
				.getServiceId(MainetConstants.WaterServiceShortCode.CHANGE_IN_USE, orgId);
		PortalService service = iPortalService.getPortalService(serviceId);
		model.setServiceName(service.getServiceName());
		model.setServiceId(serviceId);
		model.setServiceMaster(service);
		model.getRequestRTSDto().setServiceShortCode(service.getShortName());
	    model.getRequestRTSDto().setDeptId(service.getPsmDpDeptid());
	    model.getRequestRTSDto().setOrgId(orgId);
	    model.getRequestRTSDto().setServiceId(serviceId);
		
	    ModelAndView mv = new ModelAndView("ChangeInUse", MainetConstants.FORM_NAME, getModel());
		mv=	getAapleSarkarView(mv, str, ns);
        return mv;
    }
	
	private ModelAndView getAapleSarkarView(ModelAndView mv, String str, String ns) {
		String authentication = "";
		if (StringUtils.isNotBlank(str) && StringUtils.isNotBlank(ns)) {
			 authentication = getModel().getAuthenticationData(str, ns);
			if (!authentication.equalsIgnoreCase(MainetConstants.MENU.FALSE)) {
				this.getModel().setTenant(authentication);
			}
		}
			Employee emp = UserSession.getCurrent().getEmployee();
			if (emp.getEmploginname().equalsIgnoreCase("NOUSER")
					&& StringUtils.isNotBlank(authentication) && !authentication.equalsIgnoreCase(MainetConstants.MENU.FALSE)) {
				return mv;

			} else if (!emp.getEmploginname().equalsIgnoreCase("NOUSER")) {
				return mv;
			} else {
				mv = new ModelAndView("AutherizationFail", MainetConstants.FORM_NAME, getModel());
			}
		
		return mv;
	}
	
	 private void setRequestApplicantDetails() {
	        final RTSModel model = this.getModel();
	        final RTSRequestDTO reqDTO = model.getRequestRTSDto();
	        final RTSCommonDTO appDTO = model.getRequestRTSDto().getRtsDto();
	        // reqDTO.setApplicationType(model.getCsmrInfo().getApplicantType());
	        reqDTO.setmName(appDTO.getApplicantMiddleName());
	        reqDTO.setfName(appDTO.getApplicantFirstName());
	        reqDTO.setlName(appDTO.getApplicantLastName());
	        reqDTO.setEmail(appDTO.getEmailId());
	        reqDTO.setMobileNo(appDTO.getMobileNo());
	        reqDTO.setTitleId(appDTO.getApplicantTitle());
	        reqDTO.setSacNo(appDTO.getSacNo());
	        reqDTO.setLangId((long) MainetConstants.DEFAULT_LANGUAGE_ID);
	    }
	 
	  @RequestMapping(method = RequestMethod.POST, params = "getCcnDetails")
	    public ModelAndView getCcnDetails(final HttpServletRequest httpServletRequest) {
	        bindModel(httpServletRequest);
	        RTSModel model = this.getModel();
	        model.setRequestRTSDto(rtsService.getCcnDetailsByCsCcn(model.getRequestRTSDto()));
	        return new ModelAndView("ChangeInUseForm", "command", model);
	    }
	  
	 
	  @RequestMapping(method = RequestMethod.POST, params = "validateSacNo")
	    public @ResponseBody String validateSacNo(
	            final HttpServletRequest httpServletRequest, @RequestParam("sacNo") String sacNo) {
	        bindModel(httpServletRequest);
	        String msg = rtsService.validateSACNumber(sacNo
	                );
	        return msg;
	    }

	  
	  
	  @RequestMapping(method = RequestMethod.POST, params = "getCheckListAndCharges")
	    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
	        bindModel(httpServletRequest);
	        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
	        ModelAndView modelAndView = null;
	        final RTSModel model = getModel();
	        try {
	            for (final Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
	                if (entry.getKey().longValue() == 0) {
	                    final Set<File> set = entry.getValue();
	                    final File file = set.iterator().next();
	                    String bytestring = MainetConstants.BLANK;
	                    final Base64 base64 = new Base64();
	                    try {
	                        bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
	                    } catch (final IOException e) {
	                        logger.error("Exception has been occurred in file byte to string conversions", e);
	                    }
	                    final String plumberImage = file.getName();
	                    model.getRequestRTSDto().getRtsDto().setChangeInUseImage(plumberImage);
	                    model.getRequestRTSDto().getRtsDto().setImageByteCode(bytestring);
	                   // model.getPlumDto().setPlumImage(plumberImage);
	                   //getPlumDto().setImageByteCode(bytestring);
	                    break;
	                }
	            }

	          //  final Long serviceId = serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE,
	           //         orgId);
	          //  String serviceCode = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE;
	           // model.getPlumDto().setServiceId(serviceId);
	          //  model.getPlumDto().setOrgId(orgId);
	            model.findApplicableCheckListAndCharges(model.getRequestRTSDto().getServiceId(), orgId, MainetConstants.WaterServiceShortCode.CHANGE_IN_USE);
	            setRequestApplicantDetails();
	            modelAndView = new ModelAndView("ChangeInUseValidn", MainetConstants.REQUIRED_PG_PARAM.COMMAND, model);
	            if (model.getBindingResult() != null) {
	                modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	            }
	        } catch (final Exception ex) {
	            logger.error("Exception has been occurred in getChecklist and charges", ex);
	            modelAndView = defaultExceptionFormView();
	        }
	        return modelAndView;
	    }
	  
	  
	 /*  @RequestMapping(method = RequestMethod.POST, params = "saveApplication")
	    public ModelAndView saveApplication(
	            final HttpServletRequest httpServletRequest) {
	        bindModel(httpServletRequest);
	        final RTSModel model = getModel();
	        UserSession session = UserSession.getCurrent();
	        final Long empId = session.getEmployee().getEmpId();
	        final String macAddress = session.getEmployee().getEmppiservername();
	        final Long orgId = session.getOrganisation().getOrgid();

	        setRequestApplicantDetails();
	        RTSCommonDTO rtsDto = model.getRequestRTSDto().getRtsDto();

	        rtsDto.setOrgId(orgId);
	        rtsDto.setCreatedBy(empId);
	        rtsDto.setCreatedDate(new Date());
	        rtsDto.setIsDeleted(MainetConstants.FlagN);
	        rtsDto.setLgIpMac(macAddress);
	        rtsDto.setServiceId(model.getRequestRTSDto().getServiceId());
	        model.getRequestRTSDto().setEmpId(empId);
	        model.getRequestRTSDto().setUserId(empId);

	        model.setRequestRTSDto(rtsService.saveComaplaintWaterPressureApplication(model.getRequestRTSDto()));
	       
	        model.setSuccessMessage("Your action saved successfully . your application no is : "
	                + model.getRequestRTSDto().getRtsDto().getApplicationId());
	        return jsonResult(JsonViewObject.successResult(model
	                .getSuccessMessage()));

	    }
*/
}