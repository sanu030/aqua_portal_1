package com.abm.mainet.water.ui.controller;

import java.io.IOException;
import java.util.List;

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
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.service.IFileUploadService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.service.IServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.view.JsonViewObject;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;
import com.abm.mainet.water.service.ConsultantLicenseRenewalService;
import com.abm.mainet.water.ui.model.ConsultantLicenseRenewalModel;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;

@Primary
@Controller
@RequestMapping("/ConsultantLicenseRenewal.html")
public class ConsultantLicenseRenewalController extends AbstractFormController<ConsultantLicenseRenewalModel> {

	@Autowired
	private ConsultantLicenseRenewalService consultantLicenseRenewalService;

	@Autowired
	private transient IServiceMasterService serviceMaster;

	@Autowired
	private IPortalServiceMasterService iPortalServiceMasterService;

	@Autowired
	private IFileUploadService fileUploadService;

	private static final Logger LOGGER = LoggerFactory.getLogger(PlumberLicenseRenewalController.class);

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final ConsultantLicenseRenewalModel model = getModel();
		 model.getPlumDto().setFlag(MainetConstants.FlagY);
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
	    model.getPlumDto().setOrgId(orgId);
		ModelAndView mv = null;
		mv = new ModelAndView("ConsultantLicenseRenewal", MainetConstants.FORM_NAME, model);
		mv.addObject(MainetConstants.REQUIRED_PG_PARAM.COMMAND, model);
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getLicApplicantDet")
	public ModelAndView searchWaterRecords(final HttpServletRequest httpServletRequest)
			throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);

		final ConsultantLicenseRenewalModel model = getModel();
		model.getPlumDto().setFlag(MainetConstants.FlagN);
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long serviceId = serviceMaster
				.getServiceId(MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL, orgId);

		// String serviceName =
		// MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL;
		if (model.getPlumDto().getPlumberLicenceNo().equals(null)
				|| model.getPlumDto().getPlumberLicenceNo().isEmpty()) {
			model.getPlumDto().setFlag(MainetConstants.FlagY);
			getModel().addValidationError(ApplicationSession.getInstance().getMessage("enter.license"));
			return defaultResult();
		}
		PlumberLicenseRequestDTO getplumberDetails = consultantLicenseRenewalService
				.getConsultantPlumberDetailsByLicenseNumber(orgId, model.getPlumDto().getPlumberLicenceNo());
		/*if (getplumberDetails.getRenewalFlag() != null
				&& getplumberDetails.getRenewalFlag().equals(MainetConstants.FlagN)) {
			model.getPlumDto().setFlag(MainetConstants.FlagY);
			getModel().addValidationError(ApplicationSession.getInstance()
					.getMessage("Consultant Licence Renewal Already Paid"));
		} else {
			model.setDefaulter(getplumberDetails.isDefaulter());
			getplumberDetails.setServiceId(serviceId);
			getplumberDetails.setOrgId(orgId);
			model.setPlumDto(getplumberDetails);
		}*/
		
		model.setDefaulter(getplumberDetails.isDefaulter());
		getplumberDetails.setServiceId(serviceId);
		getplumberDetails.setOrgId(orgId);
		model.setPlumDto(getplumberDetails);
		
		ModelAndView mv = null;
		mv = new ModelAndView("SearchConsultantRenewalAppData", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;

	}

	@RequestMapping(method = RequestMethod.POST, params = "getCheckListAndCharges")
	public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		ModelAndView modelAndView = null;
		final ConsultantLicenseRenewalModel model = getModel();
		try {
			if(model.getPlumDto().getRenewalFlag()!= null && model.getPlumDto().getRenewalFlag().equals(MainetConstants.FlagN) ) {
				
				model.getPlumDto().setFlag(MainetConstants.FlagY);
				getModel().addValidationError(ApplicationSession.getInstance()
						.getMessage("Consultant Licence Renewal Already Paid"));
			}else {
				final Long serviceId = serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL,
						orgId);
				model.getPlumDto().setServiceId(serviceId);
				model.getPlumDto().setOrgId(orgId);
				model.setCheckListNCharges(MainetConstants.FlagY);
			}

			/*if (model.getPlumDto().isDefaulter()) {
				final Long serviceId = serviceMaster
						.getServiceId(MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL, orgId);
				String serviceCode = MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL;
				model.getPlumDto().setServiceId(serviceId);
				model.getPlumDto().setOrgId(orgId);
				model.findApplicableCheckListAndCharges(serviceId, orgId, serviceCode);
			} else {*/
				
			
			modelAndView = new ModelAndView("ConsultantLicenseRenewalValidn", MainetConstants.REQUIRED_PG_PARAM.COMMAND,
					model);
			if (model.getBindingResult() != null) {
				modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME,
						getModel().getBindingResult());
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
		ConsultantLicenseRenewalModel model = this.getModel();

		fileUploadService.validateUpload(model.getBindingResult());
		if (model.hasValidationErrors()) {
			return defaultMyResult();
		}
		PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		Organisation organisation = UserSession.getCurrent().getOrganisation();
		Integer langId = UserSession.getCurrent().getLanguageId();
		Long userId = UserSession.getCurrent().getEmployee().getEmpId();
		final PortalService portalServiceMaster = iPortalServiceMasterService
				.getService(model.getPlumDto().getServiceId(), organisation.getOrgid());
		/*
		 * final Long deptId = departmentService.getDepartmentIdByDeptCode(
		 * MainetConstants.DeptCode.WATER, MainetConstants.STATUS.ACTIVE);
		 */
		model.getPlumDto().setDeptId(portalServiceMaster.getPsmDpDeptid());
		model.getPlumDto().setOrgId(orgId);
		model.getPlumDto().setLangId(langId.longValue());
		model.getPlumDto().setUserId(userId);

		try {
			/*if (model.getPlumDto().isDefaulter()) {
				List<DocumentDetailsVO> docs = model.getCheckList();

			//	docs = model.setFileUploadMethod(docs);
				model.getPlumDto().setDocumentList(docs);
			}*/
			responseDTO = consultantLicenseRenewalService.saveOrUpdatePlumberRenewalLicense(model.getPlumDto());

		} catch (final Exception e1) {
			throw new FrameworkException(
					"Sorry,Your application for Plumber has not been saved due to some technical problem.", e1);
		}

		if (!responseDTO.equals(null)) {
			respObj = JsonViewObject
					.successResult(ApplicationSession.getInstance().getMessage("water.consultant.license.Renewal")  +   responseDTO.getRefNum());

		} else {
			respObj = JsonViewObject
					.successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
		}

		return jsonResult(respObj);
	}
}
