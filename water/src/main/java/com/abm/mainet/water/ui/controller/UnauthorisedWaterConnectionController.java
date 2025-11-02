package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.view.JsonViewObject;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.service.FileUploadServiceValidator;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.water.dto.RTSCommonDTO;
import com.abm.mainet.water.dto.RTSRequestDTO;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.ui.model.RTSModel;


@Controller
@RequestMapping("/UnauthorisedWaterConnection.html")
public class UnauthorisedWaterConnectionController  extends AbstractFormController<RTSModel> {
	
	private static Logger log = Logger.getLogger(UnauthorisedWaterConnectionController.class); 
	
	@Autowired
	IPortalServiceMasterService iPortalService;
	
	@Autowired
	RTSService rtsService;
	
	@Autowired
	private INewWaterConnectionService iNewWaterConnectionService;
	
	@RequestMapping(method = { RequestMethod.POST,RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest, @RequestParam(value="str",required=false) String str,
			@RequestParam(value="ns",required=false) String ns, @RequestParam(value="ULBID",required=false) String ULBID,@RequestParam(value="ULBDistrict",required=false) String ULBDistrict) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("UnauthorisedWaterConnection.html");
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        getModel().bind(httpServletRequest);
       
        final RTSModel model = this.getModel();
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final Long serviceId = iPortalService
				.getServiceId(MainetConstants.WaterServiceShortCode.UNAUTHORISED_WATER_CONNECTION, orgId);
		PortalService service = iPortalService.getPortalService(serviceId);
		model.setServiceName(service.getServiceName());
		model.setServiceId(serviceId);
		model.setServiceMaster(service);
	    model.getRequestRTSDto().setDeptId(service.getPsmDpDeptid());
	    model.getRequestRTSDto().setOrgId(orgId);
	    model.getRequestRTSDto().setServiceId(serviceId);
	    model.getRequestRTSDto().setServiceShortCode(service.getShortName());
	    
	    final List<LookUp> locationList = iNewWaterConnectionService.fillAllActiveLocationByOrgId(service.getPsmDpDeptid(),
                orgId);
	    model.setLocation(locationList);
	  
	    ModelAndView mv = new ModelAndView("UnauthorisedWaterConnection", MainetConstants.FORM_NAME, getModel());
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
	        return new ModelAndView("UnauthorisedWaterConnectionForm", "command", model);
	    }
	  
	   @RequestMapping(method = RequestMethod.POST, params = "saveApplication")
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
	        
	        if (null != this.getModel().getTenant()) {
	        	model.getRequestRTSDto().setTenant(model.getTenant());
			}
	        
	        rtsDto.setOrgId(orgId);
	        rtsDto.setCreatedBy(empId);
	        rtsDto.setCreatedDate(new Date());
	        rtsDto.setIsDeleted(MainetConstants.FlagN);
	        rtsDto.setLgIpMac(macAddress);
	        rtsDto.setServiceId(model.getRequestRTSDto().getServiceId());
	        model.getRequestRTSDto().setEmpId(empId);
	        model.getRequestRTSDto().setUserId(empId);
	        
	        if ((FileUploadUtility.getCurrent().getFileMap() != null)
					&& !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
				List<DocumentDetailsVO> docs = new ArrayList<>(0);
				DocumentDetailsVO doc = null;
				for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
					if (entry.getKey().equals(1l)) {
						// in upload site map checker action tag has file upload as Key '0' hence other
						// // file upload should start
						// with key '1'
						final List<File> list = new ArrayList<>(entry.getValue());
						for (final File file : list) {
							try {
								doc = new DocumentDetailsVO();
								final Base64 base64 = new Base64();
								final String bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
								doc.setDocumentByteCode(bytestring);
								doc.setDocumentName(file.getName());
								doc.setDoc_DESC_ENGL("DOCUMENT");
								doc.setDoc_DESC_Mar("DOCUMENT");
								docs.add(doc);
							} catch (final IOException e) {
								log.error("Exception has been occurred in file byte to string conversions", e);
								throw new FrameworkException(
										"Exception has been occurred in file byte to string conversions", e);
							}
						}
					}
				}
				model.getRequestRTSDto().setDocumentList(docs);
			}

	        model.setRequestRTSDto(rtsService.saveComaplaintWaterPressureApplication(model.getRequestRTSDto()));
	        if(null != model.getRequestRTSDto().getRtsDto().getApplicationId() && null != model.getRequestRTSDto().getTenant()) {
            	rtsService.aapaleSarakarPortalEntry(String.valueOf(model.getRequestRTSDto().getRtsDto().getApplicationId()), model.getRequestRTSDto().getTenant(), String.valueOf(model.getServiceMaster().getSlaDays()));    	   
    		 }
	        
	        model.setSuccessMessage("Your action saved successfully . your application no is : "
	                + model.getRequestRTSDto().getRtsDto().getApplicationId());
	        return jsonResult(JsonViewObject.successResult(model
	                .getSuccessMessage()));

	    }
	  @RequestMapping(method = RequestMethod.POST, params = "validateSacNo")
	    public @ResponseBody String validateSacNo(
	            final HttpServletRequest httpServletRequest, @RequestParam("sacNo") String sacNo) {
	        bindModel(httpServletRequest);
	        String msg = rtsService.validateSACNumber(sacNo
	                );
	        return msg;
	    }


}
