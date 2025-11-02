package com.abm.mainet.water.ui.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.abm.mainet.common.util.Utility;
import com.abm.mainet.dms.service.FileUploadServiceValidator;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;
import com.abm.mainet.water.service.IPlumberLicenseFormService;
import com.abm.mainet.water.ui.model.DuplicatePlumberLicenseModel;

import org.springframework.context.annotation.Primary;

@Primary @Controller
@RequestMapping(value = { "/DuplicatePlumberLicense.html", "/DuplicatePlumberLicenseAuth.html" })
public class DuplicatePlumberLicenseController extends AbstractFormController<DuplicatePlumberLicenseModel> {

	private static Logger logger = Logger.getLogger(DuplicatePlumberLicenseController.class);

	@Autowired
	private transient IPortalServiceMasterService PortalServiceMasterService;

	@Autowired
	private IPlumberLicenseFormService iPlumberLicenseFormService;

	@Autowired
	private transient IServiceMasterService serviceMaster;

	@Autowired
	private IPortalServiceMasterService iPortalServiceMasterService;

	@Autowired
	private IFileUploadService fileUpload;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final DuplicatePlumberLicenseModel model = getModel();
		model.getPlumDto().setFlag(MainetConstants.FlagY);
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		model.getPlumDto().setOrgId(orgId);
		ModelAndView mv = null;
		mv = new ModelAndView("DuplicatePlumberLicense", MainetConstants.FORM_NAME, getModel());
		mv.addObject(MainetConstants.REQUIRED_PG_PARAM.COMMAND, getModel());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getPlumberDetails")
	public ModelAndView getPlumberLicDetails(final HttpServletRequest httpServletRequest)
			throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final DuplicatePlumberLicenseModel model = getModel();

		final Long serviceId = serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE, orgId);
		long dateCompare = 0;
		PlumberLicenseRequestDTO getplumberDetails = null;
		if (model.getPlumDto().getPlumberLicenceNo().equals(null)
				|| model.getPlumDto().getPlumberLicenceNo().isEmpty()) {
			model.getPlumDto().setFlag(MainetConstants.FlagY);
			getModel().addValidationError(ApplicationSession.getInstance().getMessage("enter.license"));
		} else {
			getplumberDetails = iPlumberLicenseFormService.getPlumberDetailsByLicenseNumber(orgId,
					model.getPlumDto().getPlumberLicenceNo());
			
			getplumberDetails.setServiceId(serviceId);
			getplumberDetails.setOrgId(orgId);
			model.setPlumDto(getplumberDetails);
			model.getPlumDto().setFlag(MainetConstants.FlagN);
			

			if (!model.getPlumDto().isDupStatus()) {

				if (getplumberDetails.getPlumLicToDate() != null) {
					dateCompare = Utility.getCompareDate(getplumberDetails.getPlumLicToDate());
				}
				if (getplumberDetails.getPlumberLicenceNo() == null || getplumberDetails.getPlumberId() == 0l) {
					model.getPlumDto().setFlag(MainetConstants.FlagY);
					getModel().addValidationError(ApplicationSession.getInstance().getMessage("wwater.Norecord"));
				} else if (dateCompare < 0l) {
					model.getPlumDto().setFlag(MainetConstants.FlagY);
					getModel().addValidationError(
							ApplicationSession.getInstance().getMessage("water.duplicatePlumber.RenewalMsg"));
				}
			} else {
				model.getPlumDto().setFlag(MainetConstants.FlagY);
				getModel().addValidationError(
						ApplicationSession.getInstance().getMessage("water.duplicatelicense.pending"));
			}
		}
		ModelAndView mv = null;
		mv = new ModelAndView("DuplicatePlumberLicense", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;

	}

	@RequestMapping(method = RequestMethod.POST, params = "getCheckListAndCharges")
	public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		ModelAndView modelAndView = null;
		final DuplicatePlumberLicenseModel model = getModel();
		try {

			final Long serviceId = serviceMaster
					.getServiceId(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE, orgId);
			String serviceCode = MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE;
			model.getPlumDto().setServiceId(serviceId);
			model.getPlumDto().setOrgId(orgId);
			model.findApplicableCheckListAndCharges(serviceId, orgId, serviceCode);

			modelAndView = new ModelAndView("DuplicatePlumberLicenseValid", MainetConstants.REQUIRED_PG_PARAM.COMMAND,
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
	@RequestMapping(params = "saveform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		JsonViewObject respObj = null;
		this.bindModel(httpServletRequest);
		DuplicatePlumberLicenseModel model = this.getModel();
		// fileUpload.validateUpload(model.getBindingResult());
		
		FileUploadServiceValidator.getCurrent().validateUpload(model.getBindingResult());
		if (model.hasValidationErrors()) {
			return defaultMyResult();
		}
		PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
		Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		Organisation organisation = UserSession.getCurrent().getOrganisation();
		Integer langId = UserSession.getCurrent().getLanguageId();
		Long userId = UserSession.getCurrent().getEmployee().getEmpId();
		final PortalService portalServiceMaster = iPortalServiceMasterService
				.getService(model.getPlumDto().getServiceId(), UserSession.getCurrent().getOrganisation().getOrgid());
		model.getPlumDto().setDeptId(portalServiceMaster.getPsmDpDeptid());
		model.getPlumDto().setOrgId(orgId);
		model.getPlumDto().setLangId(langId.longValue());
		model.getPlumDto().setUserId(userId);

		try {
			List<DocumentDetailsVO> docs = model.getCheckList();
			docs = model.setFileUploadMethod(docs);
			model.getPlumDto().setDocumentList(docs);
			responseDTO = iPlumberLicenseFormService.saveOrUpdateDuplicatePlumberLicense(model.getPlumDto());
		} catch (final Exception e1) {
			throw new FrameworkException(
					"Sorry,Your application for Duplicate Plumber has not been saved due to some technical problem.",
					e1);
		}

		if (!responseDTO.equals(null)) {
			respObj = JsonViewObject
					.successResult(ApplicationSession.getInstance().getMessage("water.duplicatePlumber.submitMsg.msg"));

		} else {
			respObj = JsonViewObject
					.successResult(ApplicationSession.getInstance().getMessage("water.application.failure"));
		}

		return jsonResult(respObj);
	}

}
