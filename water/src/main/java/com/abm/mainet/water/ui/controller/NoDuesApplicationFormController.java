package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.CheckListModel;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.service.ICommonBRMSService;
import com.abm.mainet.common.service.IFileUploadService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.view.JsonViewObject;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.service.FileUploadServiceValidator;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.integration.ws.dto.WSRequestDTO;
import com.abm.mainet.integration.ws.dto.WSResponseDTO;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.service.NoDuesService;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.ui.model.NoDuesFormModel;

@Primary
@Controller
@RequestMapping("/NoDuesApplicationForm.html")
public class NoDuesApplicationFormController extends AbstractFormController<NoDuesFormModel> {

	@Autowired
	private IFileUploadService fileUpload;

	@Autowired
	private INewWaterConnectionService iNewWaterConnectionService;

	@Autowired
	private ICommonBRMSService brmsCommonService;

	@Autowired
	IPortalServiceMasterService iPortalService;

	@Autowired
	private NoDuesService noDueService;
	
	@Autowired
	private RTSService rtsService;

	private static final Logger LOGGER = LoggerFactory.getLogger(NoDuesApplicationFormController.class);

	@RequestMapping(method = { RequestMethod.POST,RequestMethod.GET })
	public ModelAndView index(final HttpServletRequest httpServletRequest, @RequestParam(value="str",required=false) String str,
			@RequestParam(value="ns",required=false) String ns, @RequestParam(value="ULBID",required=false) String ULBID,@RequestParam(value="ULBDistrict",required=false) String ULBDistrict) {
		sessionCleanup(httpServletRequest);
		this.getModel().setCommonHelpDocs("NoDuesApplicationForm.html");
		FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
		getModel().bind(httpServletRequest);
		final NoDuesFormModel model = this.getModel();

		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long serviceId = iPortalService.getServiceId(MainetConstants.WaterServiceShortCode.NO_DUES_SERVICE,
				orgId);
		PortalService service = iPortalService.getPortalService(serviceId);
		model.setServiceMaster(service);
		model.setServiceName(service.getServiceName());
		model.setServiceShrtName(service.getShortName());
		model.setServiceMaster(service);
		model.getNoDuesDto().setServiceId(serviceId);
		model.setServiceId(serviceId);
		model.setDeptId(service.getPsmDpDeptid());
		model.getNoDuesDto().setDeptId(service.getPsmDpDeptid());
		final List<LookUp> locationList = iNewWaterConnectionService
				.fillAllActiveLocationByOrgId(service.getPsmDpDeptid(), orgId);
		model.setLocation(locationList);
		model.getNoDuesDto().setServiceShortCode(service.getServiceName());
		model.getNoDuesDto().setLocId(UserSession.getCurrent().getLoggedLocId());
		ModelAndView mv = new ModelAndView("NoDuesApplicationForm", MainetConstants.FORM_NAME, getModel());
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

	private void setRequestApplicantDetails(final NoDuesFormModel model) {
		final NoDuesRequestDTO reqDTO = model.getNoDuesDto();
		final ApplicantDetailDTO appDTO = model.getApplicantDetailDto();
		// reqDTO.setApplicationType(model.getCsmrInfo().getApplicantType());
		reqDTO.setmName(appDTO.getApplicantMiddleName());
		reqDTO.setfName(appDTO.getApplicantFirstName());
		reqDTO.setlName(appDTO.getApplicantLastName());
		reqDTO.setEmail(appDTO.getEmailId());
		reqDTO.setMobileNo(appDTO.getMobileNo());
		reqDTO.setTitleId(appDTO.getApplicantTitle());
		reqDTO.setBldgName(appDTO.getBuildingName());
		reqDTO.setRoadName(appDTO.getRoadName());
		reqDTO.setAreaName(appDTO.getAreaName());
		if ((appDTO.getPinCode() != null) && !appDTO.getPinCode().isEmpty()) {
			reqDTO.setPincodeNo(Long.valueOf(appDTO.getPinCode()));
		}
		reqDTO.setWing(appDTO.getWing());
		reqDTO.setBplNo(appDTO.getBplNo());
		reqDTO.setDeptId(model.getDeptId());
		reqDTO.setFloor(appDTO.getFloorNo());
		reqDTO.setWardNo(appDTO.getDwzid2());
		reqDTO.setZoneNo(appDTO.getDwzid1());
		reqDTO.setLocId(appDTO.getDwzid1());
		reqDTO.setCityName(appDTO.getVillageTownSub());
		reqDTO.setBlockName(appDTO.getBlockName());
		reqDTO.setHouseComplexName(appDTO.getHousingComplexName());
		reqDTO.setFlatBuildingNo(appDTO.getFlatBuildingNo());
		if ((appDTO.getAadharNo() != null) && !appDTO.getAadharNo().equals(MainetConstants.BLANK)) {
			reqDTO.setUid(Long.valueOf(appDTO.getAadharNo()));
		}
		reqDTO.setGender(appDTO.getGender());

		reqDTO.setApmPostalAddress1(appDTO.getApmPostalAddress1());
		reqDTO.setApmPostalAddress2(appDTO.getApmPostalAddress2());
		reqDTO.setApmPostalAddress3(appDTO.getApmPostalAddress3());
		reqDTO.setApmPostalAddress4(appDTO.getApmPostalAddress4());
		reqDTO.setApaPostalPincode(appDTO.getApaPostalPincode());
		reqDTO.setSacNo(appDTO.getSacNo());
	}

	@RequestMapping(params = "getCheckList", method = RequestMethod.POST)
	public ModelAndView getCheckList(final HttpServletRequest httpServletRequest) {
		getModel().bind(httpServletRequest);
		ModelAndView mv = null;
		final NoDuesFormModel model = getModel();
		final Organisation org = UserSession.getCurrent().getOrganisation();
		setRequestApplicantDetails(model);
		model.setApplicantDetailDto(model.getApplicantDetailDto());
		if (model.validateInputs()) {
			// [START] BRMS call initialize model
			final WSRequestDTO requestDTO = new WSRequestDTO();
			requestDTO.setModelName("ChecklistModel");
			WSResponseDTO response = brmsCommonService.initializeModel(requestDTO);
			List<DocumentDetailsVO> checkListList = new ArrayList<>();
			if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
				final List<Object> checklistModel = JersyCall.castResponse(response, CheckListModel.class, 0);
				final CheckListModel checkListModel2 = (CheckListModel) checklistModel.get(0);

				checkListModel2.setServiceCode(model.getServiceShrtName());
				checkListModel2.setDeptCode(MainetConstants.DeptCode.WATER);
				checkListModel2.setOrgId(org.getOrgid());

				WSRequestDTO checklistReqDto = new WSRequestDTO();
				checklistReqDto.setDataModel(checkListModel2);
				checkListList = brmsCommonService.getChecklist(checkListModel2);
				if (checkListList != null && !checkListList.isEmpty()) {
					long cnt = 1;
					for (final DocumentDetailsVO doc : checkListList) {
						doc.setDocumentSerialNo(cnt);
						cnt++;
					}
					model.setCheckList(checkListList);
					mv = new ModelAndView("NoDuesApplicationFormValidn", MainetConstants.FORM_NAME, getModel());
				} else {
					setRequestApplicantDetails(model);
					getModel().setApplicantDetailDto(model.getApplicantDetailDto());
					mv = new ModelAndView("NoDuesApplicationFormValidn", MainetConstants.FORM_NAME, getModel());
				}
			}

			// [END]
			else {
				mv = new ModelAndView(MainetConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);
			}
			// [END]
		} else {
			mv = new ModelAndView("NoDuesApplicationFormValidn", MainetConstants.FORM_NAME, getModel());
		}
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@Override
	@RequestMapping(params = "saveNoDuesform", method = RequestMethod.POST)
	public ModelAndView saveform(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final NoDuesFormModel model = getModel();
		List<DocumentDetailsVO> docs = model.getCheckList();
		docs = fileUpload.convertFileToByteString(docs);
		model.getNoDuesDto().setDocumentList(docs);

		if (null != this.getModel().getTenant()) {
        	model.getNoDuesDto().setTenant(model.getTenant());
		}
		if (getModel().saveForm()) {
			if(null != model.getNoDuesDto().getApplicationId() && null != model.getNoDuesDto().getTenant()) {
            	rtsService.aapaleSarakarPortalEntry(String.valueOf(model.getApmApplicationId()), model.getNoDuesDto().getTenant(), String.valueOf(model.getServiceMaster().getSlaDays()));    	   
    		 }
			getModel().setSuccessMessage("Your Application Is Submitted SuccessFully. Your Application No is :"
					+ model.getApmApplicationId() + ". Please Note it for future reference.");
			return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
		}
		return defaultMyResult();
	}

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST }, params = "viewApplication")
	public ModelAndView viewApplication(final HttpServletRequest httpServletRequest,
			@RequestParam("applicationNumber") String applicationNumber) {
		bindModel(httpServletRequest);
		final NoDuesFormModel model = getModel();
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final Long serviceId = iPortalService.getServiceId(MainetConstants.WaterServiceShortCode.NO_DUES_SERVICE,
				orgId);
		PortalService service = iPortalService.getPortalService(serviceId);
		final List<LookUp> locationList = iNewWaterConnectionService
				.fillAllActiveLocationByOrgId(service.getPsmDpDeptid(), orgId);
		model.setLocation(locationList);
		// Added to handle Exception
		try {
			NoDuesRequestDTO reqDto = noDueService.getNoDuesDetailsByApplicationId(applicationNumber,
					UserSession.getCurrent().getOrganisation().getOrgid());
			model.setNoDuesDto(reqDto);

			reqDto.getPlanDetails().forEach(tr -> {
				if (tr.getFlag().equals("MAIN")) {
					model.setMainDto(tr);
				} else if (tr.getFlag().equals("EWCR")) {
					model.getResPlanDetails().add(tr);
					model.setEscOrEwc("EWC");
				} else if (tr.getFlag().equals("EWCNR")) {
					model.getNonResPlanDetails().add(tr);
					model.setEscOrEwc("EWC");
				} else if (tr.getFlag().equals("ESC")) {
					model.getEscPlanDetails().add(tr);
					model.setEscOrEwc("ESC");
				}
			});

			reqDto.getConnDetails().forEach(tr -> {
				if (tr.getFlag().equals("METERED")) {
					model.getMeteredConnDetails().add(tr);
				} else if (tr.getFlag().equals("UNMETERED")) {
					model.getUnMeteredConnDetails().add(tr);

				}
			});
			model.setApplicantDetailDto(reqDto.getApplicantDetailDto());

			String fullAddress = replaceNull(model.getApplicantDetailDto().getApmPostalAddress1())
					+ MainetConstants.WHITE_SPACE + replaceNull(model.getApplicantDetailDto().getApmPostalAddress2())
					+ MainetConstants.WHITE_SPACE + replaceNull(model.getApplicantDetailDto().getApmPostalAddress3())
					+ MainetConstants.WHITE_SPACE + replaceNull(model.getApplicantDetailDto().getApmPostalAddress4());

			model.setSiteAddress(fullAddress);

		} catch (Exception e) {
			LOGGER.error("Exception Occured While Fetching the Applicant Details For NO Dues :", e);
			return defaultExceptionFormView();
		}
		return new ModelAndView("NoDuesApplicationFormView", MainetConstants.FORM_NAME, getModel());
	}

	private String replaceNull(String name) {
		if (name == null) {
			name = MainetConstants.BLANK;
		}
		return name;
	}

	@RequestMapping(params = "showDetails", method = RequestMethod.POST)
	public ModelAndView showDetails(@RequestParam("appId") Long applicationId, final HttpServletRequest request) {
		sessionCleanup(request);
		return viewApplication(request, applicationId.toString());
	}

	@RequestMapping(params = "viewNoDuesCertificate", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewDemandNote(final HttpServletRequest request,
			@RequestParam("appId") Long applicationId) {
		bindModel(request);
		String reportName = "DemandNote";
		return ServiceEndpoints.ServiceCallURI.AQUA_BIRT_REPORT_URL + "=" + reportName + ".rptdesign&appId="
				+ applicationId + "&__format=pdf";

	}

	@RequestMapping(params = "paymentLink", method = { RequestMethod.POST, RequestMethod.GET })
	public ModelAndView openPaymentLink(final HttpServletRequest request,@RequestParam("appId") Long applicationId) {
		sessionCleanup(request);
		FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
		bindModel(request);
		this.getModel().setApmApplicationId(applicationId);
		DocumentDetailsVO doc1 = new DocumentDetailsVO();
		doc1.setDocumentSerialNo(1l);
		doc1.setCheckkMANDATORY(MainetConstants.FlagN);
		this.getModel().getCheckList().add(doc1);		
		return new ModelAndView("NoDuesApplicationPaymentBase", MainetConstants.FORM_NAME, getModel());
	}

	@RequestMapping(params = "uploadReceipts", method = RequestMethod.POST)
	public ModelAndView uploadDocuments(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		final NoDuesFormModel model = getModel();
		List<DocumentDetailsVO> docs = model.getCheckList();
		docs = convertFileToByteString(docs);
		model.getNoDuesDto().setDocumentList(docs);
		model.getNoDuesDto().setApplicationId(model.getApmApplicationId());
		model.getNoDuesDto().setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		model.getNoDuesDto().setUserId(UserSession.getCurrent().getEmployee().getEmpId());
		final Long serviceId = iPortalService.getServiceId(MainetConstants.WaterServiceShortCode.NO_DUES_SERVICE,UserSession.getCurrent().getOrganisation().getOrgid());
		model.getNoDuesDto().setServiceId(serviceId);
		PortalService service = iPortalService.getPortalService(serviceId);
		model.getNoDuesDto().setDeptId(service.getPsmDpDeptid());
		model.getNoDuesDto().setLangId((long) MainetConstants.DEFAULT_LANGUAGE_ID);		
		model.getNoDuesDto().setReferenceId("AQUA/NO_DUES/RECEIPTS/" + model.getApmApplicationId());
		
		String responseString = noDueService.uploadReceipts(model.getNoDuesDto());
        if (!MainetConstants.NewWaterServiceConstants.SUCCESS.equals(responseString)) {
            model.addValidationError("Exception occured while Uploading Dcouments");
            return jsonResult(JsonViewObject.successResult("Error Occured While Uploading Documents"));
        }
		return jsonResult(JsonViewObject.successResult("Document uploaded SuccessFully For Application No :" + model.getApmApplicationId() + ""));
	}
	
    private List<DocumentDetailsVO> convertFileToByteString(final List<DocumentDetailsVO> docs) {
        final Map<Long, String> listOfString = new HashMap<>();
        final Map<Long, String> fileName = new HashMap<>();

        if ((FileUploadUtility.getCurrent().getFileMap() != null) && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            Base64 base64 = null;
            List<File> list = null;
            for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
                list = new ArrayList<>(entry.getValue());
                for (final File file : list) {
                    try {
                        base64 = new Base64();
                        final String bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
                        fileName.put(entry.getKey(), file.getName());
                        listOfString.put(entry.getKey(), bytestring);
                    } catch (final IOException e) {
                    	LOGGER.error("Exception has been occurred in file byte to string conversions", e);
                    }
                }
            }
        }
        if (!docs.isEmpty() && !listOfString.isEmpty()) {
            for (final DocumentDetailsVO d : docs) {
                final long count = d.getDocumentSerialNo();
                if (listOfString.containsKey(count) && fileName.containsKey(count)) {
                    d.setDocumentByteCode(listOfString.get(count));
                    d.setDocumentName(fileName.get(count));
                    d.setDoc_DESC_ENGL("Uploaded Receipts");
                    d.setDoc_DESC_Mar("Uploaded Receipts");
                }
            }
        }
        return docs;
    }
}
