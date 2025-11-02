package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.ActionDTOWithDoc;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.IFileUploadService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.service.IServiceMasterService;
import com.abm.mainet.common.service.IWorkflowActionService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.model.Filepaths;
import com.abm.mainet.common.ui.view.JsonViewObject;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;
import com.abm.mainet.water.service.IPlumberLicenseFormService;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;

@Primary @Controller
@RequestMapping("/PlumberLicenseRenewal.html")
public class PlumberLicenseRenewalController extends AbstractFormController<PlumberLicenseFormModel> {
    @Autowired
    private IPlumberLicenseFormService iPlumberLicenseFormService;

    @Autowired
    private transient IServiceMasterService serviceMaster;

    @Autowired
    private IPortalServiceMasterService iPortalServiceMasterService;

    @Autowired
    private IFileUploadService fileUploadService;
    
    @Autowired
	private RTSService rtsService;

    /*
     * @Autowired private IFileUploadService fileUploadService;
     */

    private static final Logger LOGGER = LoggerFactory.getLogger(PlumberLicenseRenewalController.class);
    
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest, @RequestParam(value = "str", required = false) String str) {
		sessionCleanup(httpServletRequest);
		final PlumberLicenseFormModel model = getModel();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		model.getPlumDto().setFlag(MainetConstants.FlagY);
		model.getPlumDto().setOrgId(orgId);
		ModelAndView mv = null;
		mv = new ModelAndView("PlumberLicenseRenewal", MainetConstants.FORM_NAME, model);
		mv.addObject(MainetConstants.REQUIRED_PG_PARAM.COMMAND, model);
		mv = getAapleSarkarView(mv, str);
		return mv;
	}
	 

    
    private ModelAndView getAapleSarkarView(ModelAndView mv, String str) {
		String authentication = "";
		if (StringUtils.isNotBlank(str)) {
			 authentication = getModel().getAuthenticationPayData(str);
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
    
    
    @RequestMapping(method = RequestMethod.POST, params = "getLicApplicantDet")
    public ModelAndView searchWaterRecords(final HttpServletRequest httpServletRequest)
            throws JsonParseException, JsonMappingException, IOException {
        bindModel(httpServletRequest);

        final PlumberLicenseFormModel model = getModel();
        model.getPlumDto().setFlag(MainetConstants.FlagN);
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final Long serviceId = serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.REGULAR_RENEWAL,orgId);
		 
        // String serviceName = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL;
        if (model.getPlumDto().getPlumberLicenceNo().equals(null) || model.getPlumDto().getPlumberLicenceNo().isEmpty()) {
            model.getPlumDto().setFlag(MainetConstants.FlagY);
            getModel().addValidationError(ApplicationSession.getInstance().getMessage("enter.license"));
            return defaultResult();
        }
        PlumberLicenseRequestDTO getplumberDetails = iPlumberLicenseFormService.getPlumberDetailsByLicenseNumber(orgId,
                model.getPlumDto().getPlumberLicenceNo());
        if(getplumberDetails.getRenewalFlag()!=null && getplumberDetails.getRenewalFlag().equals(MainetConstants.FlagN)) {
        	model.getPlumDto().setFlag(MainetConstants.FlagY);
        	getModel().addValidationError(ApplicationSession.getInstance().getMessage("Please Renewal Plumber Licence Between 1st-March To 30th-April"));
        }else {
        	model.setDefaulter(getplumberDetails.isDefaulter());
            getplumberDetails.setServiceId(serviceId);
            getplumberDetails.setOrgId(orgId);
            model.setPlumDto(getplumberDetails);
        }
        ModelAndView mv = null;
        mv = new ModelAndView("SearchAppData", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;

    }

    @RequestMapping(method = RequestMethod.POST, params = "getCheckListAndCharges")
    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        ModelAndView modelAndView = null;
        final PlumberLicenseFormModel model = getModel();
        try {
        if(model.getPlumDto().isDefaulter()) {
            final Long serviceId = serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL,
                    orgId);
            String serviceCode = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL;
            model.getPlumDto().setServiceId(serviceId);
            model.getPlumDto().setOrgId(orgId);
            model.findApplicableCheckListAndCharges(serviceId, orgId, serviceCode);
         }else {
			 final Long serviceId = serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.REGULAR_RENEWAL,
		             orgId);
			 model.getPlumDto().setServiceId(serviceId);
		     model.getPlumDto().setOrgId(orgId);
			model.setCheckListNCharges(MainetConstants.FlagY);
             }
            modelAndView = new ModelAndView("PlumberLicenseRenewalValidn", MainetConstants.REQUIRED_PG_PARAM.COMMAND, model);
            if (model.getBindingResult() != null) {
                modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            }
        } catch (final Exception ex) {
            logger.error("Exception has been occurred in getChecklist and charges", ex);
            modelAndView = defaultExceptionFormView();
        }
        return modelAndView;
    }

    @Override
    @RequestMapping(params = "saveLicRenewal", method = RequestMethod.POST)
    public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
        JsonViewObject respObj = null;
        this.bindModel(httpServletRequest);
        PlumberLicenseFormModel model = this.getModel();

        fileUploadService.validateUpload(model.getBindingResult());
        if (model.hasValidationErrors()) {
            return defaultMyResult();
        }
        PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        Organisation organisation = UserSession.getCurrent().getOrganisation();
        Integer langId = UserSession.getCurrent().getLanguageId();
        Long userId = UserSession.getCurrent().getEmployee().getEmpId();
        final PortalService portalServiceMaster = iPortalServiceMasterService.getService(model.getPlumDto().getServiceId(),
                organisation.getOrgid());
        /*
         * final Long deptId = departmentService.getDepartmentIdByDeptCode( MainetConstants.DeptCode.WATER,
         * MainetConstants.STATUS.ACTIVE);
         */
        model.getPlumDto().setDeptId(portalServiceMaster.getPsmDpDeptid());
        model.getPlumDto().setOrgId(orgId);
        model.getPlumDto().setLangId(langId.longValue());
        model.getPlumDto().setUserId(userId);
        
        if(null != this.getModel().getTenant()) {
        	model.getPlumDto().setTenant(model.getTenant());
        }

        try {
        	if(model.getPlumDto().isDefaulter()) {
            List<DocumentDetailsVO> docs = model.getCheckList();

            docs = model.setFileUploadMethod(docs);
            model.getPlumDto().setDocumentList(docs);
        	}
            responseDTO = iPlumberLicenseFormService.saveOrUpdatePlumberRenewalLicense(model.getPlumDto());
            if(null != responseDTO.getApplicationId() && null != model.getPlumDto().getTenant()) {
    			rtsService.aapaleSarakarPortalEntry(String.valueOf(responseDTO.getApplicationId()), model.getPlumDto().getTenant(), String.valueOf(portalServiceMaster.getSlaDays()));    	   
    		 }

        } catch (final Exception e1) {
            throw new FrameworkException(
                    "Sorry,Your application for Plumber has not been saved due to some technical problem.", e1);
        }

        if (!responseDTO.equals(null)) {
            respObj = JsonViewObject
                    .successResult(ApplicationSession.getInstance().getMessage("water.license.Renewal")+responseDTO.getRefNum());

        } else {
            respObj = JsonViewObject
                    .successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
        }

        return jsonResult(respObj);
    }

    
    @RequestMapping(method = RequestMethod.GET, params = "downloadUnderTaking")
   	public ModelAndView downloadUnderTaking(final HttpServletRequest httpServletRequest,@RequestParam("serviceId") Long serviceId, @RequestParam("orgId") Long orgId, @RequestParam("plumberId") Long plumberId) throws JsonParseException, JsonMappingException, IOException {
       	bindModel(httpServletRequest);
    	getModel().getPlumDto().setServiceId(serviceId);
       	getModel().getPlumDto().setOrgId(orgId);
    	getModel().getPlumDto().setPlumberId(plumberId);
   		PlumberLicenseRequestDTO getplumberDetails = iPlumberLicenseFormService.getUndertakingForm(getModel().getPlumDto());
       	
   	 //FileOutputStream fos = null;
     File someFile = null;
     String  filePath="";
     String pdfNameGenarated = null;
     try {
               if(getplumberDetails.getBytes().length>0) {
                filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
						+ MainetConstants.UNDER_TAKING_FORM + MainetConstants.PDF_EXTENSION;
				pdfNameGenarated = Filepaths.getfilepath() + filePath;
               someFile = new File(pdfNameGenarated);

               try(FileOutputStream fos = new FileOutputStream(someFile)){
               fos.write(getplumberDetails.getBytes());
               fos.flush();
               fos.close();
               }catch(Exception e) {
					e.printStackTrace();
				}finally {
            		LOGGER.info("inside finally block");
                }
         	}
          
     
     } catch (Exception ex) {
         LOGGER.error("Exception while casting CitizenDashBoardResDTO to rest response :" + ex);
     }finally {
 		LOGGER.info("inside finally block");
     }
     filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
   
     this.getModel().setFilePath(filePath);
  	return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
   	}
}
