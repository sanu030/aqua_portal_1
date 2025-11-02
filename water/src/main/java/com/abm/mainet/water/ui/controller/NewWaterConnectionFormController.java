package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
//author sanu imported
import javax.servlet.http.HttpSession;
import com.abm.mainet.common.ui.view.JsonViewObject;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
//import org.springframework.web.servlet.view.json.MappingJackson2JsonView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.ApplicationPortalMaster;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.ChargeDetailDTO;
import com.abm.mainet.common.dto.CheckListModel;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.dto.LocationDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.service.ICommonBRMSService;
import com.abm.mainet.common.service.IDepartmentService;
import com.abm.mainet.common.service.IFileUploadService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.service.LocationService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.model.Filepaths;
//import com.abm.mainet.common.ui.view.JsonViewObject;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.common.util.Utility;
import com.abm.mainet.common.util.UtilityService;
import com.abm.mainet.dms.service.FileUploadServiceValidator;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.integration.ws.dto.WSRequestDTO;
import com.abm.mainet.integration.ws.dto.WSResponseDTO;
import com.abm.mainet.smsemail.dto.EMail;
import com.abm.mainet.smsemail.service.IEmailService;
import com.abm.mainet.smsemail.service.ISMSService;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbprintChallanDTO;
import com.abm.mainet.water.dto.WaterRateMaster;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.service.IWaterBRMSService;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;




@Primary @Controller
@RequestMapping("/NewWaterConnectionForm.html")
public class NewWaterConnectionFormController extends AbstractFormController<NewWaterConnectionFormModel>
        implements Serializable {
	
    private static final long serialVersionUID = 1773269167981579902L;

    @Autowired
    IPortalServiceMasterService iPortalService;

    @Autowired
    private IWaterBRMSService checklistService;

    @Autowired
    private ICommonBRMSService iCommonBRMSService;

    @Autowired
    private INewWaterConnectionService iNewWaterConnectionService;

    @Autowired
    private IFileUploadService fileUpload;
    
    @Resource
    private LocationService iLocationMasService;
    @Autowired
    private IDepartmentService departmentService;
    
    @Autowired
	private RTSService rtsService;

    @RequestMapping(method = { RequestMethod.POST,RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest, @RequestParam(value="str",required=false) String str) {
    	if(httpServletRequest.getParameterMap().containsKey("getDataFromMyBmcApp?TOKEN")){         
	           return getDataFromMyBmcApp(httpServletRequest, String.valueOf(httpServletRequest.getParameterMap().get("getDataFromMyBmcApp?TOKEN")[0]));
	        }
        sessionCleanup(httpServletRequest);
        NewWaterConnectionFormModel model = this.getModel();
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        getModel().bind(httpServletRequest);
        getModel().setCommonHelpDocs("NewWaterConnectionForm.html");
        ModelAndView mv = new ModelAndView("NewWaterConnectionNonSlumCondition", MainetConstants.FORM_NAME, getModel());
		mv=	getAapleSarkarView(mv, str);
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

    @RequestMapping(params = "accept", method = RequestMethod.POST)
    public ModelAndView accept(final HttpServletRequest httpServletRequest) {
        //sessionCleanup(httpServletRequest);
        final NewWaterConnectionFormModel model = this.getModel();
        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
        setCommonFields(model, reqDTO);
        model.getReqDTO().setIsULBRegisterd(MainetConstants.FlagY);
        final ModelAndView mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
        return mv;
    }
    
    
    private void setCommonFields(final NewWaterConnectionFormModel model, final NewWaterConnectionReqDTO reqDTO) {
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        reqDTO.setOrgId(orgId);
        reqDTO.getCsmrInfo().setOrgId(orgId);
        model.setOrgId(orgId);
        final Long serviceId = iPortalService.getServiceId(MainetConstants.WaterServiceShortCode.WATER_NEW_CONNECION, orgId);
        PortalService service = iPortalService.getPortalService(serviceId);
        model.setServiceMaster(service);
        model.setServiceName(service.getServiceName());
        reqDTO.setServiceId(serviceId);
        model.setServiceId(serviceId);
        model.setDeptId(service.getPsmDpDeptid());
        reqDTO.setDeptId(service.getPsmDpDeptid());
        reqDTO.setServiceShortCode(service.getShortName());
        // model.setPlumberList(iNewWaterConnectionService.getListofplumber(orgId));
        final List<LookUp> locationList = iNewWaterConnectionService.fillAllActiveLocationByOrgId(service.getPsmDpDeptid(),
                orgId);
        model.setLocation(locationList);
        model.setPlumberList(iNewWaterConnectionService.fetchAllVerifiedPlumber());
        model.setServiceShrtName(MainetConstants.WaterServiceShortCode.WATER_NEW_CONNECION);
        final Long langId = (long) UserSession.getCurrent().getLanguageId();
        model.setLangId(langId);
    }

    @RequestMapping(params = "ShowViewForm", method = RequestMethod.POST)
    public ModelAndView ShowViewForm(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();
        ModelAndView mv = null;
        List<DocumentDetailsVO> docs = model.getCheckList();
        docs = fileUpload.convertFileToByteString(docs);
        model.setCheckListForPreview(fileUpload.getUploadedDocForPreview(docs));
        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
        reqDTO.setDocumentList(docs);
        reqDTO.setCsmrInfo(model.getCsmrInfo());
        reqDTO.setApplicantDTO(model.getApplicantDetailDto());
        setUpdateFields(reqDTO);
        getModel().setSaveMode(MainetConstants.NewWaterServiceConstants.NO);
        setCsmrInfoApplicantDetails(reqDTO);
        if (model.validateInputs()) {
            mv = new ModelAndView("NewWaterConnectionApplicationFormView", MainetConstants.FORM_NAME, getModel());
        } else {
            mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
        }
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;

    }

    @RequestMapping(params = "EditApplicationForm", method = RequestMethod.POST)
    public ModelAndView EditApplicationForm(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        getModel().setSaveMode(MainetConstants.NewWaterServiceConstants.NO);
        return defaultMyResult();
    }

    @RequestMapping(params = "SaveAndViewApplication", method = RequestMethod.POST)
    public ModelAndView SaveAndViewApplication(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) throws Exception {
        getModel().bind(httpServletRequest);
        ModelAndView mv = new ModelAndView("NewWaterConnectionApplicationFormView", MainetConstants.FORM_NAME,
                getModel());
        final NewWaterConnectionFormModel model = getModel();
        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
        model.setSaveMode(MainetConstants.NewWaterServiceConstants.YES);
        if (model.validateInputs()) {
            reqDTO.setApplicantDTO(model.getApplicantDetailDto());
            reqDTO.getApplicantDTO().setLangId(UserSession.getCurrent().getLanguageId());
            reqDTO.getCsmrInfo().setSlumNonSlum(CommonMasterUtility.getValueFromPrefixLookUp("N", "WSN")
                    .getLookUpId());
            reqDTO.setLocId(model.getApplicantDetailDto().getDwzid1());
            reqDTO.setEmpId(UserSession.getCurrent().getEmployee().getEmpId());
            if(reqDTO.getCsmrInfo().getPlumId() != null && reqDTO.getCsmrInfo().getPlumId().equals(0L)) {
            	reqDTO.getCsmrInfo().setPlumId(null);
            }
			if (null != this.getModel().getTenant()) {
				reqDTO.setTenant(model.getTenant());
			}
			
            final NewWaterConnectionResponseDTO outPutObject = iNewWaterConnectionService
                    .saveOrUpdateNewConnection(reqDTO);
            if (outPutObject != null) {
                if ((outPutObject.getStatus() != null)
                        && outPutObject.getStatus().equals(MainetConstants.NewWaterServiceConstants.SUCCESS)) {
                    model.getResponseDTO().setApplicationNo(outPutObject.getApplicationNo());
                    final ApplicationPortalMaster applicationMaster = saveApplcationMaster(reqDTO.getServiceId(),
                            outPutObject.getApplicationNo(),
                            FileUploadUtility.getCurrent().getFileMap().entrySet().size());
                   // iPortalService.saveApplicationMaster(applicationMaster, model.getCharges(), FileUploadUtility.getCurrent().getFileMap().entrySet().size());
                    if ((model.getFree() != null)
                            && model.getFree().equals(MainetConstants.NewWaterServiceConstants.NO)) {
                        model.saveForm();
                        if(null != model.getResponseDTO().getApplicationNo() && null != outPutObject.getTenant()) {
                        	rtsService.aapaleSarakarPortalEntry(String.valueOf(model.getResponseDTO().getApplicationNo()), outPutObject.getTenant(), String.valueOf(model.getServiceMaster().getSlaDays()));    	   
                		 }
                        final CommonChallanDTO offline = model.getOfflineDTO();
                        if ((offline.getOnlineOfflineCheck() != null)
                                && offline.getOnlineOfflineCheck().equals(MainetConstants.FlagN)) {
                            return jsonResult(JsonViewObject
                                    .successResult(getApplicationSession().getMessage("continue.forchallan")));
                        } else {
                            return jsonResult(JsonViewObject
                                    .successResult(getApplicationSession().getMessage("continue.forpayment")));
                        }
                    } else {
                        return jsonResult(JsonViewObject.successResult(
                                getApplicationSession().getMessage("water.success") + outPutObject.getApplicationNo()));
                    }
                    
                } 
                else {
                    if (!outPutObject.getErrorList().isEmpty()) {
                        for (final String msg : outPutObject.getErrorList()) {
                            model.addValidationError(msg);
                        }
                    } else {
                        return mv = new ModelAndView(MainetConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);
                    }
                }
            }
        }
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(params = "getCheckListAndCharges", method = RequestMethod.POST)
    public ModelAndView getCheckListAndCharges(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        ModelAndView mv = null;
        getModel().bind(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();
        
      //OTP Validation Immediately After Model Bind
        if ("Y".equalsIgnoreCase(model.getReqDTO().getIsULBRegisterd())) {
            if (model.getCsmrInfo().getPlumId() == null || model.getCsmrInfo().getPlumId().equals(0L)) {
                model.addValidationError("Please select a registered plumber.");
                mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
                mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
                return mv;
            }
            if (!model.isPlumberOtpVerified()) {
                model.addValidationError("Please verify the OTP sent to the plumber's contact before proceeding.");
                mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
                mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
                return mv;
            }
        }

        
        
        
        
        
        
        
        // iNewWaterConnectionService.findNoOfDaysCalculation(model.getCsmrInfo(), org);
        if (model.validateInputs()) {
            // [START] BRMS call initialize model
            final WSRequestDTO dto = new WSRequestDTO();
            dto.setModelName(MainetConstants.MODEL_NAME);
            final WSResponseDTO response = iCommonBRMSService.initializeModel(dto);
            List<DocumentDetailsVO> checkListList = new ArrayList<>();
            if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
                final List<Object> checklistModel = JersyCall.castResponse(response, CheckListModel.class, 0);
                final List<Object> waterRateMasterList = JersyCall.castResponse(response, WaterRateMaster.class, 1);
                final CheckListModel checkListModel2 = (CheckListModel) checklistModel.get(0);
                final WaterRateMaster WaterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
                populateCheckListModel(model, checkListModel2);
                checkListList = iCommonBRMSService.getChecklist(checkListModel2);
                if (checkListList != null && !checkListList.isEmpty()) {
                    Long fileSerialNo = 1L;
                    for (final DocumentDetailsVO docSr : checkListList) {
                        docSr.setDocumentSerialNo(fileSerialNo);
                        fileSerialNo++;
                    }
                    model.setCheckList(checkListList);
                    mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
                } else {
                    final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
                    reqDTO.setCsmrInfo(model.getCsmrInfo());
                    reqDTO.setApplicantDTO(model.getApplicantDetailDto());
                    setUpdateFields(reqDTO);
                    getModel().setSaveMode(MainetConstants.NewWaterServiceConstants.NO);
                    setCsmrInfoApplicantDetails(reqDTO);
                    mv = new ModelAndView("NewWaterConnectionApplicationFormView", MainetConstants.FORM_NAME,
                            getModel());
                }
                // checklist done
                // Charges Start
                final WSResponseDTO res = checklistService.getApplicableTaxes(WaterRateMaster,
                        UserSession.getCurrent().getOrganisation().getOrgid(),
                        model.getReqDTO().getServiceShortCode(),"SBILL");
                if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(res.getWsStatus())) {
                    if (!res.isFree()) {
                        final List<?> rates = JersyCall.castResponse(res, WaterRateMaster.class);
                        final List<WaterRateMaster> requiredCHarges = new ArrayList<>();
                        for (final Object rate : rates) {
                            WaterRateMaster master1 = (WaterRateMaster) rate;
                            master1 = populateChargeModel(model, master1);
                            requiredCHarges.add(master1);
                        }
                        final List<ChargeDetailDTO> detailDTOs = checklistService.getApplicableCharges(requiredCHarges);
                        model.setFree(MainetConstants.NewWaterServiceConstants.NO);
                        model.getReqDTO().setFree(false);
                        model.setChargesInfo(detailDTOs);
                        model.setCharges((chargesToPay(detailDTOs)));
                        setChargeMap(model, detailDTOs);
                        model.getOfflineDTO().setAmountToShow(model.getCharges());
                    } else {
                        model.setFree(MainetConstants.NewWaterServiceConstants.YES);
                        model.getReqDTO().setFree(true);
                        model.getReqDTO().setCharges(0.0d);
                    }
                } else {
                    mv = new ModelAndView(MainetConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);
                }
            }
            // [END]
            else {
                logger.error("Exception found in initializing Charges and Checklist: ");
                mv = new ModelAndView(MainetConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);
            }
        } else {
            mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
        }
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    private void setChargeMap(final NewWaterConnectionFormModel model, final List<ChargeDetailDTO> charges) {
        final Map<Long, Double> chargesMap = new HashMap<>();
        for (final ChargeDetailDTO dto : charges) {
            chargesMap.put(dto.getChargeCode(), dto.getChargeAmount());
        }
        model.setChargesMap(chargesMap);
    }

    @RequestMapping(params = "save", method = RequestMethod.POST)
    public ModelAndView saveWaterForm(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) throws Exception {
        getModel().bind(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();

        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
        reqDTO.setPayMode(model.getOfflineDTO().getOnlineOfflineCheck());
        reqDTO.setCharges(model.getCharges());
        ModelAndView mv = null;
        List<DocumentDetailsVO> docs = model.getCheckList();
        docs = fileUpload.convertFileToByteString(docs);
        reqDTO.setDocumentList(docs);

        model.setSaveMode(MainetConstants.NewWaterServiceConstants.YES);
        if (model.validateInputs()) {
            reqDTO.setCsmrInfo(model.getCsmrInfo());
            setCsmrInfoApplicantDetails(reqDTO);
            if (reqDTO.getCsmrInfo().getOwnerList() != null) {
                if (reqDTO.getCsmrInfo().getOwnerList().get(0).getOwnerTitle().equals(MainetConstants.BLANK)) {
                    reqDTO.getCsmrInfo().setOwnerList(null);
                }
            }
            setUpdateFields(reqDTO);
            reqDTO.setApplicantDTO(model.getApplicantDetailDto());
            reqDTO.setLocId(model.getApplicantDetailDto().getDwzid1());
            reqDTO.getApplicantDTO().setLangId(UserSession.getCurrent().getLanguageId());
            final NewWaterConnectionResponseDTO outPutObject = iNewWaterConnectionService
                    .saveOrUpdateNewConnection(reqDTO);
            if (outPutObject != null) {
                if ((outPutObject.getStatus() != null)
                        && outPutObject.getStatus().equals(MainetConstants.NewWaterServiceConstants.SUCCESS)) {
                    model.getResponseDTO().setApplicationNo(outPutObject.getApplicationNo());
                    final ApplicationPortalMaster applicationMaster = saveApplcationMaster(reqDTO.getServiceId(),
                            outPutObject.getApplicationNo(),
                            FileUploadUtility.getCurrent().getFileMap().entrySet().size());
                    //iPortalService.saveApplicationMaster(applicationMaster, model.getCharges(),FileUploadUtility.getCurrent().getFileMap().entrySet().size());
                    if ((model.getFree() != null)
                            && model.getFree().equals(MainetConstants.NewWaterServiceConstants.NO)) {
                        if (model.saveForm()) {
                            final CommonChallanDTO offline = model.getOfflineDTO();
                            if ((offline.getOnlineOfflineCheck() != null) && offline.getOnlineOfflineCheck()
                                    .equals(MainetConstants.NewWaterServiceConstants.NO)) {
                                return jsonResult(JsonViewObject
                                        .successResult(getApplicationSession().getMessage("continue.forchallan")));
                            } else {
                                return jsonResult(JsonViewObject
                                        .successResult(getApplicationSession().getMessage("continue.forpayment")));
                            }
                        }
                    } else {

                        return jsonResult(
                                JsonViewObject.successResult(getApplicationSession().getMessage("water.free.msg1") + " "
                                        + outPutObject.getApplicationNo() + MainetConstants.WHITE_SPACE
                                        + getApplicationSession().getMessage("water.free.msg2")));
                    }
                } else {
                    if (!outPutObject.getErrorList().isEmpty()) {
                        for (final String msg : outPutObject.getErrorList()) {
                            model.addValidationError(msg);
                        }
                    } else {
                        return mv = new ModelAndView(MainetConstants.NewWaterServiceConstants.DEFAULT_EXCEPTION_VIEW);

                    }

                }
            }
        }
        mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    private void setCsmrInfoApplicantDetails(NewWaterConnectionReqDTO reqDTO) {
        final TbWtCsmrInfoDTO dto = reqDTO.getCsmrInfo();
        final ApplicantDetailDTO appDTO = getModel().getApplicantDetailDto();
        reqDTO.setmName(appDTO.getApplicantMiddleName());
        reqDTO.setfName(appDTO.getApplicantFirstName());
        reqDTO.setlName(appDTO.getApplicantLastName());
        reqDTO.setEmail(appDTO.getEmailId());
        reqDTO.setMobileNo(appDTO.getMobileNo());
        // reqDTO.setTitleId(appDTO.getApplicantTitle());
        reqDTO.setBldgName(appDTO.getBuildingName());
        reqDTO.setRoadName(appDTO.getRoadName());
        reqDTO.setAreaName(appDTO.getAreaName());
        reqDTO.setLocId(appDTO.getDwzid1());
        if ((appDTO.getPinCode() != null) && !appDTO.getPinCode().isEmpty()) {
            reqDTO.setPincodeNo(Long.valueOf(appDTO.getPinCode()));
        }
        reqDTO.setWing(appDTO.getWing());
        reqDTO.setBplNo(appDTO.getBplNo());
        reqDTO.setFloor(appDTO.getFloorNo());
        reqDTO.setWardNo(appDTO.getDwzid2());
        reqDTO.setZoneNo(appDTO.getDwzid1());
        reqDTO.setCityName(appDTO.getVillageTownSub());
        reqDTO.setBlockName(appDTO.getBlockName());
        reqDTO.setHouseComplexName(appDTO.getHousingComplexName());
        reqDTO.setFlatBuildingNo(appDTO.getFlatBuildingNo());
        dto.setCsTitle(appDTO.getApplicantTitle().toString());
        dto.setCsName(appDTO.getApplicantFirstName());
        dto.setCsMname(appDTO.getApplicantMiddleName());
        dto.setCsLname(appDTO.getApplicantLastName());
        dto.getAddress().setCsEmailId(appDTO.getEmailId());
        dto.getAddress().setCsPhoneNo(Long.valueOf(appDTO.getMobileNo()));
        dto.setLocId(appDTO.getDwzid1());
        if ((appDTO.getAadharNo() != null) && !appDTO.getAadharNo().isEmpty()) {
            dto.setCsUid(Long.valueOf(appDTO.getAadharNo()));
        }
        if (reqDTO.getIsConsumer() != null && !reqDTO.getIsConsumer().isEmpty()) {
            setConsumerDetails(appDTO, dto);
        }
        if (reqDTO.getIsBillingAddressSame() != null && !reqDTO.getIsBillingAddressSame().isEmpty()) {
            setBillingDetails(dto);
        }

        reqDTO.setTitleId(appDTO.getApplicantTitle());
        /*
         * if ((appDTO.getAadharNo() != null) && !appDTO.getAadharNo().equals(MainetConstants.BLANK)) {
         * reqDTO.setUid(Long.valueOf(appDTO.getAadharNo())); }
         */
        if (reqDTO.getCsmrInfo().getOwnerList() != null) {
            if (reqDTO.getCsmrInfo().getOwnerList().get(0).getOwnerTitle().equals(0)) {
                reqDTO.getCsmrInfo().setOwnerList(null);
            }
        }

    }

    private void setConsumerDetails(ApplicantDetailDTO applicantDTO, TbWtCsmrInfoDTO tbCsmrInfoDTO) {
        tbCsmrInfoDTO.getAddress().setCsAddressLine1(applicantDTO.getAreaName());
        tbCsmrInfoDTO.getAddress().setCsAddressLine2(applicantDTO.getVillageTownSub());
        tbCsmrInfoDTO.getAddress().setCsAddressLine3(applicantDTO.getRoadName());
        tbCsmrInfoDTO.getAddress().setCsAddressLine4(applicantDTO.getBuildingName());
        tbCsmrInfoDTO.getAddress().setCsPinCode(applicantDTO.getPinCode());

    }

    private void setBillingDetails(final TbWtCsmrInfoDTO tbCsmrInfoDTO) {
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine1(tbCsmrInfoDTO.getAddress().getCsAddressLine1());
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine2(tbCsmrInfoDTO.getAddress().getCsAddressLine2());
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine3(tbCsmrInfoDTO.getAddress().getCsAddressLine3());
        tbCsmrInfoDTO.getAddress().setCsPostalAddressLine4(tbCsmrInfoDTO.getAddress().getCsAddressLine4());
        tbCsmrInfoDTO.getAddress().setCsPostalPinCode(tbCsmrInfoDTO.getAddress().getCsPinCode());

    }

    private void setUpdateFields(final NewWaterConnectionReqDTO reqDTO) {
        final UserSession session = UserSession.getCurrent();
        final TbWtCsmrInfoDTO dto = reqDTO.getCsmrInfo();
        final List<AdditionalOwnerInfoDTO> tempOwnerList = new ArrayList<>();
        reqDTO.setUserId(session.getEmployee().getEmpId());
        reqDTO.setLangId((long) session.getLanguageId());
        reqDTO.setUpdatedBy(session.getEmployee().getEmpId());
        reqDTO.setOrgId(session.getOrganisation().getOrgid());
        reqDTO.setLgIpMac(session.getEmployee().getEmppiservername());
        dto.setOrgId(reqDTO.getOrgId());
        dto.setLgIpMac(reqDTO.getLgIpMac());
        dto.setUpdatedDate(new Date());
        dto.setCreatedBy(session.getEmployee().getEmpId());
        dto.setCreatedDate(new Date());
        if ((dto.getOwnerList() != null) && !dto.getOwnerList().isEmpty()) {
            for (final AdditionalOwnerInfoDTO owner : dto.getOwnerList()) {
                owner.setOrgid(reqDTO.getOrgId());
                owner.setUserId(reqDTO.getUserId());
                owner.setLangId(reqDTO.getLangId());
                owner.setLgIpMac(reqDTO.getLgIpMac());
                owner.setLmoddate(new Date());
                owner.setIsDeleted(MainetConstants.IsDeleted.NOT_DELETE);
                tempOwnerList.add(owner);
            }
            dto.setOwnerList(tempOwnerList);
        }
    }

    private void populateCheckListModel(final NewWaterConnectionFormModel model, final CheckListModel checklistModel) {
        checklistModel.setOrgId(model.getOrgId());
        checklistModel.setServiceCode(model.getReqDTO().getServiceShortCode());
        final TbWtCsmrInfoDTO data = model.getCsmrInfo();

        if (data.getCsTrmGroup1() != null) {
            checklistModel
                    .setUsageSubtype1(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup1()).getDescLangFirst());
        }
        if (data.getCsTrmGroup2() != null) {
            checklistModel
                    .setUsageSubtype2(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup2()).getDescLangFirst());
        }
        if (data.getCsTrmGroup3() != null) {
            checklistModel
                    .setUsageSubtype3(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup3()).getDescLangFirst());
        }
        if (data.getCsTrmGroup4() != null) {
            checklistModel
                    .setUsageSubtype4(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup4()).getDescLangFirst());
        }
        if (data.getCsTrmGroup5() != null) {
            checklistModel
                    .setUsageSubtype5(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup5()).getDescLangFirst());
        }
        if (data.getCsCcnCategory1() != null) {
            checklistModel.setApplicantType(
                    CommonMasterUtility.getHierarchicalLookUp(data.getCsCcnCategory1()).getDescLangFirst());
        }
        /*
         * final LookUp applicantType = CommonMasterUtility
         * .getNonHierarchicalLookUpObject(Long.valueOf(model.getCsmrInfo().getApplicantType()));
         * checklistModel.setApplicantType(applicantType.getDescLangFirst());
         */

        checklistModel.setDeptCode(MainetConstants.DeptCode.WATER);
    }

    private WaterRateMaster populateChargeModel(final NewWaterConnectionFormModel model,
            final WaterRateMaster chargeModel) {
        chargeModel.setOrgId(model.getOrgId());
        chargeModel.setServiceCode(model.getReqDTO().getServiceShortCode());
        /* chargeModel.setIsBPL(model.getApplicantDetailDto().getIsBPL()); */
        chargeModel.setBillingStartDate(new Date().getTime());
        chargeModel.setBillingEndDate(new Date().getTime());
        chargeModel.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        final TbWtCsmrInfoDTO data = model.getCsmrInfo();

        /* Changes For Construction Cost */
        /*
         * if(data.getTypeOfApplication().equals("T")) { chargeModel.setFactor2(getApplicationSession().getMessage("water.temp"));
         * } else { chargeModel.setFactor2(getApplicationSession().getMessage("water.perm")); } chargeModel.setFactor3(
         * CommonMasterUtility.getNonHierarchicalLookUpObject(data.getCsReason(), org).getDescLangFirst());
         * if(data.getConstructionCost()!=null) { chargeModel.setChargeAmount(data.getConstructionCost()); }
         */

        if (data.getCsTrmGroup1() != null) {
            chargeModel
                    .setUsageSubtype1(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup1()).getDescLangFirst());
        }
        if (data.getCsTrmGroup2() != null) {
            chargeModel
                    .setUsageSubtype2(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup2()).getDescLangFirst());
        }
        if (data.getCsTrmGroup3() != null) {
            chargeModel
                    .setUsageSubtype3(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup3()).getDescLangFirst());
        }
        if (data.getCsTrmGroup4() != null) {
            chargeModel
                    .setUsageSubtype4(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup4()).getDescLangFirst());
        }
        if (data.getCsTrmGroup5() != null) {
            chargeModel
                    .setUsageSubtype5(CommonMasterUtility.getHierarchicalLookUp(data.getCsTrmGroup5()).getDescLangFirst());
        }

        if (data.getCsCcnSize() != null) {
            chargeModel.setConnectionSize(
                    Long.valueOf(CommonMasterUtility.getNonHierarchicalLookUpObject(data.getCsCcnSize()).getLookUpCode()));
        }
        if (data.getCsNoOfFamlies() != null) {
            chargeModel.setNoOfFamilies(data.getCsNoOfFamlies().intValue());
        }
        /*
         * if (data.getCsTaxPayerFlag() == null || data.getCsTaxPayerFlag().isEmpty()) {
         * chargeModel.setTaxPayer(MainetConstants.FlagN); } else { chargeModel.setTaxPayer(data.getCsTaxPayerFlag()); }
         */

        return chargeModel;

    }

    public ApplicationPortalMaster saveApplcationMaster(final Long serviceId, final Long applicationNo,
            final int documentListSize) throws Exception {
        /*
         * final PortalService portalMaster = iPortalService.getService(serviceId,
         * UserSession.getCurrent().getOrganisation().getOrgid());
         */
        final ApplicationPortalMaster applicationMaster = new ApplicationPortalMaster();
        // calculateDate(portalMaster, applicationMaster, documentListSize);
        applicationMaster.setPamApplicationId(applicationNo);
        applicationMaster.setSmServiceId(serviceId);
        applicationMaster.setPamApplicationDate(new Date());
        applicationMaster.updateAuditFields();
        return applicationMaster;
    }

    private double chargesToPay(final List<ChargeDetailDTO> charges) {
        double amountSum = 0.0;
        for (final ChargeDetailDTO charge : charges) {
            amountSum = amountSum + charge.getChargeAmount();
        }
        return amountSum;
    }

    @RequestMapping(params = "clearCheckListAndCharges", method = RequestMethod.POST)
    public ModelAndView clearCheckListAndChrages(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        getModel().bind(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();

        model.setFree(MainetConstants.NewWaterServiceConstants.OPEN);
        model.setChargesInfo(null);
        model.setCharges(0.0d);
        model.getChargesMap().clear();
        model.getOfflineDTO().setAmountToShow(0.0d);
        model.getReqDTO().setFree(true);
        model.getReqDTO().setCharges(0.0d);
        model.getCheckList().clear();
        model.getReqDTO().getDocumentList().clear();
        model.getCheckListForPreview().clear();
        model.setSaveMode(MainetConstants.NewWaterServiceConstants.NO);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        final ModelAndView mv = new ModelAndView("NewWaterConnectionFormValidn", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    /**
     * Get Connection Details
     * 
     * @param connectionNo
     * @return TbCsmrInfoDTO
     *//*
        * @ResponseBody
        * @RequestMapping(params = "getConnectionDetails", method = RequestMethod.POST) public TbCsmrInfoDTO
        * getConnectionDetails(@RequestParam("ccnNo") String ccnNo) { try { TbCsmrInfoDTO infoDto =
        * waterCommonService.fetchConnectionDetailsByConnNo(ccnNo, UserSession.getCurrent().getOrganisation().getOrgid(),
        * MainetConstants.FlagA); List<TbBillMas> bill = billMasterService.getBillMasterListByUniqueIdentifier(infoDto.getCsIdn(),
        * UserSession.getCurrent().getOrganisation().getOrgid()); if (!bill.isEmpty()) {
        * infoDto.setCcnOutStandingAmt(Double.toString(bill.get(bill.size() - 1).getBmTotalOutstanding())); } else {
        * infoDto.setCcnOutStandingAmt("0"); } return infoDto; } catch (Exception e) { return new TbCsmrInfoDTO(); } }
        */

    @RequestMapping(params = "fetchPlumberData", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, String> fetchPlumberData(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam("plumberId") Long plumID) {
        Map<String, String> details = new HashMap<>();
        getModel().getPlumberList().forEach(plum -> {
            if (plum.getPlumberId().equals(plumID)) {
                details.put(plum.getPlumContactNo(), plum.getEmailId());
            }
        });
        return details;
    }
    
    
    
    @RequestMapping(method = { RequestMethod.POST,RequestMethod.GET }, params = "printJspChallan")
    public ModelAndView printSupplementaryChallan(@RequestParam(value = "id", required = false) Long id, final HttpServletRequest request) {
        logger.info("Start the PrintChallan()");
        try {
            bindModel(request);
            final Organisation org = UserSession.getCurrent().getOrganisation();
            ReceivableDemandEntryDTO receivableDemandEntryDto = this.getModel().getReceivableDemandEntryDto();
            CommonChallanDTO offline = this.getModel().getOfflineDTO();
            receivableDemandEntryDto.setRefNumber(offline.getApplNo().toString());
            // setting Invoice Data
            TbWtCsmrInfoDTO custDTO = this.getModel().getCsmrInfo();
            if (custDTO.getLocId() != null) {
            	LocationDTO wardLocation = iLocationMasService.getLocationById(custDTO.getLocId(),MainetConstants.DEFAULT_LANGUAGE_ID);
                String wardAddress = replaceNull(wardLocation.getLocNameEng()) ;
                receivableDemandEntryDto.setWardAddress(wardAddress);
                receivableDemandEntryDto.setLocName(wardAddress);
            }
            
            String district = "MUMBAI";
            String state = "MAHARASHTRA";
            String orgAddress = replaceNull(org.getOrgAddress()) + MainetConstants.WHITE_SPACE + district + MainetConstants.WHITE_SPACE + state;
            receivableDemandEntryDto.setOrgAddress(orgAddress);
            receivableDemandEntryDto.setOrgGSTIN(org.getOrgGstNo());
            
            
            String applicatntName = replaceNull(custDTO.getCsName()) + MainetConstants.WHITE_SPACE + replaceNull(custDTO.getCsMname()) + MainetConstants.WHITE_SPACE
                    + replaceNull(custDTO.getCsLname());
            receivableDemandEntryDto.getCustomerDetails().setfName(applicatntName);
            receivableDemandEntryDto.setBillNo(offline.getChallanNo());
            receivableDemandEntryDto.setCreatedDate(new Date());
            String custAddress = replaceNull(custDTO.getAddress().getCsAddressLine1()) + MainetConstants.WHITE_SPACE + replaceNull(custDTO.getAddress().getCsAddressLine2()) + MainetConstants.WHITE_SPACE
                    + replaceNull(custDTO.getAddress().getCsAddressLine3()) +
                    MainetConstants.WHITE_SPACE + replaceNull(custDTO.getAddress().getCsAddressLine4()) + MainetConstants.WHITE_SPACE + (custDTO.getAddress().getCsPinCode() == null ? "" : custDTO.getAddress().getCsPinCode());

            receivableDemandEntryDto.setCustFullAddress(custAddress);
            receivableDemandEntryDto.setBillAmount(new BigDecimal(offline.getAmountToPay()));
            final String amountInWords = Utility.convertNumberToWord(Double.valueOf(offline.getAmountToPay()));
            receivableDemandEntryDto.setBillAmountStr(amountInWords); 
            String deptName = departmentService.getDeptName(offline.getDeptId(),MainetConstants.FlagA).getDpDeptdesc();
            receivableDemandEntryDto.setDeptName(deptName);
      
            this.getModel().setReceivableDemandEntryDto(receivableDemandEntryDto);
            return new ModelAndView("SupplementaryChallan", MainetConstants.FORM_NAME, this.getModel());
        } catch (final Exception e) {  
            logger.error("Exception while printing Receivable Demand challan :", e);
        }
        return null;
    }
    
    private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }
    
    
    @RequestMapping(method = { RequestMethod.POST,RequestMethod.GET }, params = MainetConstants.ReceivableDemandEntry.PRINT_CHALLAN)
	public ModelAndView printChallan(final HttpServletRequest httpServletRequest,
			@RequestParam(value = "applicationId" , required = false) Long applicationId) throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		Long appNo = 0L;		
		if(applicationId == null) {
			appNo= this.getModel().getOfflineDTO().getApplNo();
		}else {
			appNo=applicationId;
			
		}
		getModel().getDto().setApplicationId(appNo);
	    TbprintChallanDTO tbprintChallanDTO =iNewWaterConnectionService.getPrintChallan(getModel().getDto());
		//FileOutputStream fos = null;
		File someFile = null;
		String filePath = "";
		String pdfNameGenarated = null;
		try {
			if (tbprintChallanDTO.getBytes().length > 0) {
				logger.info("Byte Array "+tbprintChallanDTO.getBytes().toString());
				
					filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
							+appNo.toString()+ "_Challan" + MainetConstants.PDF_EXTENSION;
			
					
					
					
				pdfNameGenarated = Filepaths.getfilepath() + filePath;
				someFile = new File(pdfNameGenarated);

				try(FileOutputStream fos = new FileOutputStream(someFile)){
				fos.write(tbprintChallanDTO.getBytes());
				fos.flush();
				fos.close();
				filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
				}catch(Exception e) {
					e.printStackTrace();
				}finally {
            		logger.info("inside finally block");
                }
				
			}
		} catch (Exception ex) {
			logger.error("Exception while Calling Duplicate Bill Receipt report:" + ex);
		}	finally {
    		logger.info("inside finally block");
        }
		this.getModel().setFilePath(filePath);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}
		
    @RequestMapping(params = "getSacNo", method = RequestMethod.POST)
    public ModelAndView getSacNo(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        bindModel(httpServletRequest);
        final String tokenNumber = UtilityService.generateRandomNumericCode(8);
        this.getModel().setRefId(tokenNumber);
        return jsonResult(JsonViewObject.successResult(tokenNumber));        
    }
    
    @RequestMapping(params = "getDataFromMyBmcApp", method = { RequestMethod.POST,RequestMethod.GET })
    public ModelAndView getDataFromMyBmcApp(HttpServletRequest httpServletRequest, @RequestParam(value = "TOKEN",required = false) String token) {        
       // String token = new String(Base64.getDecoder().decode(id));
        if(token.equals(this.getModel().getRefId())) {
            bindModel(httpServletRequest);
            Map<String,String> data= iNewWaterConnectionService.getSacNoNAddressOfMyBMCApp(token);
            if(data.containsKey("ERROR")) {
                this.getModel().addValidationError(data.get("ERROR"));
            }else {
            	this.getModel().getReqDTO().setPropertyNo(data.get("SAC_NO"));
                this.getModel().getCsmrInfo().setPmPropNo(data.get("SAC_NO"));   
                this.getModel().getCsmrInfo().setSacAddress(data.get("ADDRESS"));;
                this.getModel().addValidationError(data.get("ERROR"));       
            }
        }
        return new ModelAndView("NewWaterConnectionForm", MainetConstants.FORM_NAME, getModel());
    }
    
    
    
    //added sanu
    private static final Logger logger = Logger.getLogger(NewWaterConnectionFormController.class);
    //wire OTP send/verify
    @Autowired 
    private ISMSService smsService;
    @Autowired
    private IEmailService emailService;
    
    
    private static final String PLUMBER_OTP_SESSION_KEY = "PLUMBER_OTP_CODE";
    private static final String PLUMBER_OTP_EXPIRY_KEY = "PLUMBER_OTP_EXPIRY";
    private static final long OTP_TTL_MILLIS = 5 * 60 * 1000; // 5 minutes
    private static final SecureRandom OTP_RANDOM = new SecureRandom();
    
    private static final String PLUMBER_OTP_ATTEMPTS_KEY = "PLUMBER_OTP_ATTEMPTS";
    private static final String PLUMBER_OTP_LAST_SENT_KEY = "PLUMBER_OTP_LAST_SENT";
    private static final int OTP_MAX_ATTEMPTS = 3;            // per session
    private static final long OTP_RESEND_COOLDOWN_MS = 60_000; // 60s between sends
    
    private String genOtp() {
        int code = 100000 + OTP_RANDOM.nextInt(900000);
        return String.valueOf(code);
    }

    
	    private boolean isOtpExpired(Long expiryTime) {
	        return expiryTime == null || System.currentTimeMillis() > expiryTime;
	    }
    
//    private boolean isOtpExpired(Long expiryTime) {
//        if (storedAt == null) return true;
//        return (System.currentTimeMillis() - storedAt) > OTP_TTL_MILLIS;
//    }
    

    private static String maskMobile(String mobile) {
        if (mobile == null || mobile.length() < 4) return "****";
        String last4 = mobile.substring(mobile.length() - 4);
        return "******" + last4;
    }

    private static String maskEmail(String email) {
        if (email == null || !email.contains("@")) return "****";
        String[] parts = email.split("@", 2);
        String local = parts[0];
        String domain = parts[1];
        String maskedLocal = local.length() <= 2 ? local.charAt(0) + "*" : local.substring(0,2) + "****";
        return maskedLocal + "@" + domain;
    }
    
    //otp_json
       private JsonViewObject ajax(boolean success, String message) {
    	   return success 
    		        ? JsonViewObject.successResult(message)
    		        : JsonViewObject.failureResult(message);
       }
    
//send otp End points
    
    @RequestMapping(params = "sendPlumberOtp", method = RequestMethod.POST)
    @ResponseBody
    public JsonViewObject sendPlumberOtp(final HttpServletRequest request) {
        bindModel(request);
        final NewWaterConnectionFormModel model = getModel();
        
        //added

        // Guard: // Validate plumber info
        if (!"Y".equalsIgnoreCase(model.getReqDTO().getIsULBRegisterd())
                || model.getCsmrInfo().getPlumId() == null
                || model.getCsmrInfo().getPlumId().equals(0L)) {
        	logger.warn("OTP not sent: plumber not selected or not registered.");
        	return ajax(false, "Please select a registered plumber first.");
        }

        // Get contact details
        String mobile = request.getParameter("plumberContactNo"); // comes from JSP field
        String email  = request.getParameter("plumberEmailId");   // comes from JSP field
        logger.info("OTP request for plumber → mobile: " + mobile + ", email: " + email);

        if ((mobile == null || mobile.trim().isEmpty()) && (email == null || email.trim().isEmpty())) {
        	logger.error("OTP not sent: Missing plumber contact info.");
            return ajax(false, "No plumber contact found. Please select plumber again.");
        }
        
     // ---- RESEND / RATE LIMIT GUARD ----
        HttpSession session = request.getSession();
        Long lastSentAt = (Long) session.getAttribute(PLUMBER_OTP_LAST_SENT_KEY);
        Integer attempts = (Integer) session.getAttribute(PLUMBER_OTP_ATTEMPTS_KEY);
        if (attempts == null) attempts = 0;

        long now = System.currentTimeMillis();
        if (lastSentAt != null && (now - lastSentAt) < OTP_RESEND_COOLDOWN_MS) {
            long waitMs = OTP_RESEND_COOLDOWN_MS - (now - lastSentAt);
            long waitSec = (waitMs + 999) / 1000;
            return ajax(false, "Please wait " + waitSec + " seconds before resending OTP.");
        }
        if (attempts >= OTP_MAX_ATTEMPTS) {
            return ajax(false, "Maximum OTP attempts reached. Please try again after some time.");
        }
        

        // Generate OTP and save to session
        String otp = genOtp();
//        HttpSession session = request.getSession();
        session.setAttribute(PLUMBER_OTP_SESSION_KEY, otp);
        session.setAttribute(PLUMBER_OTP_EXPIRY_KEY, now + OTP_TTL_MILLIS);          // used by your expiry check (5 min)
        session.setAttribute(PLUMBER_OTP_LAST_SENT_KEY, now);       // for cooldown
        session.setAttribute(PLUMBER_OTP_ATTEMPTS_KEY, attempts + 1);
        logger.info("Generated OTP: " + otp);
        
        
        // Send SMS (if available)
        try {
            if (mobile != null && !mobile.trim().isEmpty()) {
                String msg = "Your OTP for plumber verification is " + otp + ". It is valid for 5 minutes.";
                String resp = smsService.sendSMSInBackground(msg, mobile, UserSession.getCurrent().getLanguageId());
                logger.info("SMS sent via SMSService → response: " + resp);
//                smsService.sendSMSInBackground(msg, mobile, UserSession.getCurrent().getLanguageId());
            }
        } catch (Exception ex) {
            logger.error("Failed to send OTP SMS: ", ex);
        }

        
        // Send Email (if available)
        try {
            if (email != null && !email.trim().isEmpty()) {
                EMail mail = new EMail();
                mail.setTo(new String[] { email });
                mail.setSubject("Plumber OTP Verification");
                mail.setMessage("<p>Your OTP is <b>" + otp + "</b>. It is valid for 5 minutes.</p>");
                emailService.sendHTMLEmail(mail, UserSession.getCurrent().getOrganisation());
                logger.info("OTP email sent to: " + email);
            }
        } catch (Exception ex) {
            logger.error("Failed to send OTP email: ", ex);
        }
        
        model.setPlumberOtpVerified(false);
        model.setPlumberMaskedMobile(maskMobile(mobile));
        model.setPlumberMaskedEmail(maskEmail(email));

        String info = "OTP sent to " 
            + (model.getPlumberMaskedMobile() != null ? model.getPlumberMaskedMobile() : "")
            + ((model.getPlumberMaskedMobile()!=null && model.getPlumberMaskedEmail()!=null) ? " and " : "")
            + (model.getPlumberMaskedEmail()!=null ? model.getPlumberMaskedEmail() : "") + ".";
        
        logger.info("OTP sent successfully. Response message: " + info);
        return ajax(true, info);
//        return jsonResult(JsonViewObject.successResult(info));
       }
    
 //2.3 Verify OTP endpoint
    @RequestMapping(params = "verifyPlumberOtp", method = RequestMethod.POST)
    @ResponseBody
    public JsonViewObject  verifyPlumberOtp(final HttpServletRequest request) {
        bindModel(request);
        final NewWaterConnectionFormModel model = getModel();

        String entered = request.getParameter("enteredOtp");
        
        if (entered == null || !entered.matches("\\d{6}")) {
            return ajax(false, "Please enter a valid 6-digit OTP.");
        }
//        if (entered == null || entered.trim().isEmpty()) {
//        	return ajax(false, "Please enter OTP.");
//        }

        HttpSession session = request.getSession(false);
        if (session == null) {
        	return ajax(false, "Session expired. Please resend OTP.");
        }

        String stored = (String) session.getAttribute(PLUMBER_OTP_SESSION_KEY);
        Long storedAt = (Long) session.getAttribute(PLUMBER_OTP_EXPIRY_KEY);
        if (stored == null || isOtpExpired(storedAt)) {
        	return ajax(false, "OTP expired. Please resend OTP.");
        }

        if (!entered.trim().equals(stored)) {
        	return ajax(false, "Invalid OTP. Please try again.");
        }

        model.setPlumberOtpVerified(true);
        // clear OTP from session after success
        session.removeAttribute(PLUMBER_OTP_SESSION_KEY);
        session.removeAttribute(PLUMBER_OTP_EXPIRY_KEY);
        
        
        // reset limits so a new flow can start later
        session.removeAttribute(PLUMBER_OTP_LAST_SENT_KEY);
        session.removeAttribute(PLUMBER_OTP_ATTEMPTS_KEY);

        return ajax(true, "OTP verified successfully.");
    }
    
 // Optional: utility
//    private boolean isOtpExpired(Long expiryTime) {
//        return expiryTime == null || System.currentTimeMillis() > expiryTime;
//    }

    
    
   
    
}

