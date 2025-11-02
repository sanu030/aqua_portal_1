package com.abm.mainet.water.ui.controller;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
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
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.CheckListModel;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.service.ICommonBRMSService;
import com.abm.mainet.common.service.IFileUploadService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.service.LocationService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.view.JsonViewObject;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.service.FileUploadServiceValidator;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.integration.ws.dto.WSRequestDTO;
import com.abm.mainet.integration.ws.dto.WSResponseDTO;
import com.abm.mainet.water.dto.EKYCUpdateDTO;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.ui.model.EKYCUpdateModel;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;

@Primary
@Controller
@RequestMapping("/eKycUpdateForm.html")
public class EKYCUpdateController extends AbstractFormController<EKYCUpdateModel> implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Autowired
	IPortalServiceMasterService iPortalService;

	@Autowired
	private ICommonBRMSService iCommonBRMSService;
	
	@Autowired
	private IFileUploadService fileUpload;

	@Resource
	private LocationService iLocationMasService;
	
	@Autowired
	private RTSService rtsService;

	@RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
		getModel().bind(httpServletRequest);
		getModel().setCommonHelpDocs("eKycUpdateForm.html");
		final ModelAndView mv = new ModelAndView("eKYCCondition", MainetConstants.FORM_NAME,
				getModel());
		return mv;
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "searchCsCcn")
	public ModelAndView searchCsCcn(final HttpServletRequest httpServletRequest,
			@RequestParam(value = "csCcn") String csCcn) throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		final EKYCUpdateModel model = getModel();
		model.geteKycDto().setCsCcn(csCcn);
		model.seteKycDto(rtsService.getCcnDetailsByCccn(model.geteKycDto()));	
		model.setViewMode(MainetConstants.FlagY);
		return new ModelAndView("EKYCUpdateValidn", MainetConstants.FORM_NAME, model);
	}

	@RequestMapping(params = "accept", method = RequestMethod.POST)
	public ModelAndView accept(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		setCommonFields(getModel());
		final ModelAndView mv = new ModelAndView("EKYCUpdateValidn", MainetConstants.FORM_NAME, getModel());
		return mv;
	}

	private void setCommonFields(final EKYCUpdateModel model) {
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		// model.setOrgId(orgId);
		final Long serviceId = iPortalService.getServiceId(MainetConstants.WaterServiceShortCode.KYC_UPDATE_SERVICE,
				orgId);
		PortalService service = iPortalService.getPortalService(serviceId);
		// model.setServiceMaster(service);
		model.setServiceName(service.getServiceName());
		model.setServiceId(serviceId);
		model.geteKycDto().setServiceId(serviceId);
		model.geteKycDto().setDeptId(service.getPsmDpDeptid());
		model.setServiceShrtName(MainetConstants.WaterServiceShortCode.KYC_UPDATE_SERVICE);
		final Long langId = (long) UserSession.getCurrent().getLanguageId();
		model.geteKycDto().setLangId(langId);
	}

	@RequestMapping(params = "getCheckList", method = RequestMethod.POST)
	public ModelAndView getCheckList(final HttpServletRequest httpServletRequest,
			final HttpServletResponse httpServletResponse) {
		ModelAndView mv = null;
		getModel().bind(httpServletRequest);
		final EKYCUpdateModel model = getModel();
		final WSRequestDTO dto = new WSRequestDTO();
		model.setViewMode(MainetConstants.FlagY);
		dto.setModelName(MainetConstants.CHECKLIST_MODEL_NAME);
		final WSResponseDTO response = iCommonBRMSService.initializeModel(dto);
		List<DocumentDetailsVO> checkListList = new ArrayList<>();
		if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
			final List<Object> checklistModel = JersyCall.castResponse(response, CheckListModel.class, 0);
			final CheckListModel checkListModel2 = (CheckListModel) checklistModel.get(0);
			populateCheckListModel(model, checkListModel2);
			checkListList = iCommonBRMSService.getChecklist(checkListModel2);
			if (checkListList != null && !checkListList.isEmpty()) {
				Long fileSerialNo = 1L;
				for (final DocumentDetailsVO docSr : checkListList) {
					docSr.setDocumentSerialNo(fileSerialNo);
					fileSerialNo++;
				}
				model.setCheckList(checkListList);
				model.setViewMode(MainetConstants.FlagN);
				mv = new ModelAndView("EKYCUpdateValidn", MainetConstants.FORM_NAME, getModel());
			} else {
				mv = new ModelAndView("EKYCUpdate", MainetConstants.FORM_NAME, getModel());
			}
		} else {
			logger.error("Exception found in initializing Checklist: ");
			mv = new ModelAndView(MainetConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);
		}
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	private void populateCheckListModel(final EKYCUpdateModel model, final CheckListModel checklistModel) {
		checklistModel.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		checklistModel.setServiceCode(model.getServiceShrtName());
		checklistModel.setDeptCode(MainetConstants.DeptCode.WATER);
		checklistModel.setFactor1(model.geteKycDto().getCategory());
	}
	
	  @RequestMapping(method = RequestMethod.POST, params = "saveApplication")
	    public ModelAndView saveApplication(
	            final HttpServletRequest httpServletRequest) {
	        bindModel(httpServletRequest);
	        final EKYCUpdateModel model = getModel();
	        UserSession session = UserSession.getCurrent();
	        final Long empId = session.getEmployee().getEmpId();
	        final String macAddress = session.getEmployee().getEmppiservername();
	        final Long orgId = session.getOrganisation().getOrgid();
	        
	        List<DocumentDetailsVO> docs = model.getCheckList();
	        docs = fileUpload.convertFileToByteString(docs);
	        model.geteKycDto().setDocumentList(docs);
	        
	        if(model.getBindingResult().getAllErrors()!=null && !model.getBindingResult().getAllErrors().isEmpty()) {
	        	model.getBindingResult().getAllErrors().clear();
	        }
	        if ((model.getCheckList() != null) && !model.getCheckList().isEmpty()) {
	            for (final DocumentDetailsVO doc : model.getCheckList()) {
	                if (doc.getCheckkMANDATORY().equals(MainetConstants.MENU.Y)) {
	                    if (doc.getDocumentByteCode() == null) {
	                        model.addValidationError(ApplicationSession.getInstance().getMessage("water.fileuplaod.validtnMsg"));
	                        break;
	                    }
	                }
	            }
	        }
	        
	        ModelAndView mv = new ModelAndView("EKYCUpdateValidn", MainetConstants.FORM_NAME,getModel());
	        if (model.hasValidationErrors()) {
	        	mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
	            return mv;
	            
	        }
	        

	        model.setRequestApplicantDetails();
	        EKYCUpdateDTO eKycDto = model.geteKycDto();

	        eKycDto.setOrgId(orgId);
	        eKycDto.setCreatedBy(empId);
	        eKycDto.setCreatedDate(new Date());
	        eKycDto.setIsDeleted(MainetConstants.FlagN);
	        eKycDto.setLgIpMac(macAddress);
	        model.geteKycDto().setEmpId(empId);
	        model.geteKycDto().setUserId(empId);
	        
	       

	        model.seteKycDto(rtsService.saveEkycRequest(model.geteKycDto()));
	        model.setSuccessMessage("Your action saved successfully . your application no is : "
	                + model.geteKycDto().getApplicationId());
	        return jsonResult(JsonViewObject.successResult(model
	                .getSuccessMessage()));

	    }
}
