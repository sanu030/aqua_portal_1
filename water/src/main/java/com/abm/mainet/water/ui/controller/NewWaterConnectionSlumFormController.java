package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
import com.abm.mainet.common.domain.ApplicationPortalMaster;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.ChargeDetailDTO;
import com.abm.mainet.common.dto.CheckListModel;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.service.ICommonBRMSService;
import com.abm.mainet.common.service.IFileUploadService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.view.JsonViewObject;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.service.FileUploadServiceValidator;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.integration.ws.dto.WSRequestDTO;
import com.abm.mainet.integration.ws.dto.WSResponseDTO;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WaterRateMaster;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.service.IWaterBRMSService;
import com.abm.mainet.water.service.RTSService;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;

@Controller
@RequestMapping("/NewWaterConnectionFormSlum.html")
public class NewWaterConnectionSlumFormController extends AbstractFormController<NewWaterConnectionFormModel> {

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
    
    @Autowired
	private RTSService rtsService;

    @RequestMapping(method = { RequestMethod.POST,RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest, @RequestParam(value="str",required=false) String str) {
        sessionCleanup(httpServletRequest);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        getModel().bind(httpServletRequest);
        getModel().setCommonHelpDocs("NewWaterConnectionFormSlum.html");
        ModelAndView mv = new ModelAndView("NewWaterConnectionSlumCondition", MainetConstants.FORM_NAME, getModel());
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
        final NewWaterConnectionFormModel model = getModel();
        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
        setCommonFields(model, reqDTO);
        model.getReqDTO().setIsULBRegisterd(MainetConstants.FlagY);
        final ModelAndView mv = new ModelAndView("NewWaterConnectionSlumFormValidn", MainetConstants.FORM_NAME, getModel());
        return mv;
    }

    private void setCommonFields(final NewWaterConnectionFormModel model, final NewWaterConnectionReqDTO reqDTO) {
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        reqDTO.setOrgId(orgId);
        reqDTO.getCsmrInfo().setOrgId(orgId);
        model.setOrgId(orgId);
        final Long serviceId = iPortalService.getServiceId(MainetConstants.WaterServiceShortCode.WATER_NEW_CONNECION_SLUM, orgId);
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
        model.setServiceShrtName(MainetConstants.WaterServiceShortCode.WATER_NEW_CONNECION_SLUM);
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
            model.getReqDTO().setConsumerType(
                    CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsTrmGroup1()).getLookUpCode());
            mv = new ModelAndView("NewWaterConnectionApplicationFormViewSlum", MainetConstants.FORM_NAME, getModel());
        } else {
            mv = new ModelAndView("NewWaterConnectionSlumFormValidn", MainetConstants.FORM_NAME, getModel());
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
        ModelAndView mv = new ModelAndView("NewWaterConnectionApplicationFormViewSlum", MainetConstants.FORM_NAME,
                getModel());
        final NewWaterConnectionFormModel model = getModel();
        final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
        model.setSaveMode(MainetConstants.NewWaterServiceConstants.YES);
        if (model.validateInputs()) {
            reqDTO.setApplicantDTO(model.getApplicantDetailDto());
            reqDTO.getApplicantDTO().setLangId(UserSession.getCurrent().getLanguageId());
            reqDTO.getCsmrInfo().setSlumNonSlum(CommonMasterUtility.getValueFromPrefixLookUp("S", "WSN")
                    .getLookUpId());
            if(reqDTO.getCsmrInfo().getPlumId() != null && reqDTO.getCsmrInfo().getPlumId().equals(0L)) {
            	reqDTO.getCsmrInfo().setPlumId(null);
            }
            if (null != this.getModel().getTenant()) {
				reqDTO.setTenant(model.getTenant());
			}
            reqDTO.setIsSlum(MainetConstants.FlagY);   
            reqDTO.setLocId(model.getApplicantDetailDto().getDwzid1());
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
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(params = "getCheckListAndCharges", method = RequestMethod.POST)
    public ModelAndView getCheckListAndCharges(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse) {
        ModelAndView mv = null;
        getModel().bind(httpServletRequest);
        final NewWaterConnectionFormModel model = getModel();
        // iNewWaterConnectionService.findNoOfDaysCalculation(model.getCsmrInfo(), org);
        
        //for Non-Residential
        if(model.getPrior2001Conn()==null) {
        	model.setPrior2001Conn(MainetConstants.FlagY);
        }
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
                if(model.getPrior2001Conn() != null && model.getPrior2001Conn().equals(MainetConstants.FlagY)) {
                    checkListModel2.setFactor1("PRIOR_2001");
                    }else if(model.getPrior2001Conn() != null && model.getPrior2001Conn().equals(MainetConstants.FlagN)){
                    checkListModel2.setFactor1("AFTER_2001");
                    }
                checkListList = iCommonBRMSService.getChecklist(checkListModel2);
                if (checkListList != null && !checkListList.isEmpty()) {
                    Long fileSerialNo = 1L;
                    for (final DocumentDetailsVO docSr : checkListList) {
                        docSr.setDocumentSerialNo(fileSerialNo);
                        fileSerialNo++;
                    }
                    model.setCheckList(checkListList);
                    mv = new ModelAndView("NewWaterConnectionSlumFormValidn", MainetConstants.FORM_NAME, getModel());
                } else {
                    final NewWaterConnectionReqDTO reqDTO = model.getReqDTO();
                    reqDTO.setCsmrInfo(model.getCsmrInfo());
                    reqDTO.setApplicantDTO(model.getApplicantDetailDto());
                    setUpdateFields(reqDTO);
                    getModel().setSaveMode(MainetConstants.NewWaterServiceConstants.NO);
                    setCsmrInfoApplicantDetails(reqDTO);
                    mv = new ModelAndView("NewWaterConnectionApplicationFormViewSlum", MainetConstants.FORM_NAME,
                            getModel());
                }
                // checklist done
                // Charges Start
                final WSResponseDTO res = checklistService.getApplicableTaxes(WaterRateMaster,
                        UserSession.getCurrent().getOrganisation().getOrgid(),
                        model.getReqDTO().getServiceShortCode(),MainetConstants.NewWaterServiceConstants.APL);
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
            mv = new ModelAndView("NewWaterConnectionSlumFormValidn", MainetConstants.FORM_NAME, getModel());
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

            reqDTO.getApplicantDTO().setLangId(UserSession.getCurrent().getLanguageId());
            reqDTO.setLocId(getModel().getApplicantDetailDto().getDwzid1());
            reqDTO.setIsSlum(MainetConstants.FlagY);
            final NewWaterConnectionResponseDTO outPutObject = iNewWaterConnectionService
                    .saveOrUpdateNewConnection(reqDTO);
            if (outPutObject != null) {
                if ((outPutObject.getStatus() != null)
                        && outPutObject.getStatus().equals(MainetConstants.NewWaterServiceConstants.SUCCESS)) {
                    model.getResponseDTO().setApplicationNo(outPutObject.getApplicationNo());
                    final ApplicationPortalMaster applicationMaster = saveApplcationMaster(reqDTO.getServiceId(),
                            outPutObject.getApplicationNo(),
                            FileUploadUtility.getCurrent().getFileMap().entrySet().size());
                  //  iPortalService.saveApplicationMaster(applicationMaster, model.getCharges(),FileUploadUtility.getCurrent().getFileMap().entrySet().size());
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
        mv = new ModelAndView("NewWaterConnectionSlumFormValidn", MainetConstants.FORM_NAME, getModel());
        mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
        return mv;
    }

    @RequestMapping(params = "deletedAdditionalOwnr", method = RequestMethod.POST)
    public @ResponseBody void deletedAdditionalOwnr(HttpServletRequest httpServletRequest,
            HttpServletResponse httpServletResponse, @RequestParam(value = "deletedRow") int deletedRowCount) {
        this.getModel().bind(httpServletRequest);
        AdditionalOwnerInfoDTO detDto = this.getModel().getCsmrInfo().getOwnerList()
                .get(deletedRowCount);
        if (detDto != null) {
            this.getModel().getCsmrInfo().getOwnerList().remove(detDto);
        }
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
        if (model.getChargesMap() != null)
            model.getChargesMap().clear();
        model.getOfflineDTO().setAmountToShow(0.0d);
        model.getReqDTO().setFree(true);
        model.getReqDTO().setCharges(0.0d);
        if (model.getCheckList() != null)
            model.getCheckList().clear();
        if (model.getReqDTO().getDocumentList() != null)
            model.getReqDTO().getDocumentList().clear();
        if (model.getCheckListForPreview() != null)
            model.getCheckListForPreview().clear();
        model.setSaveMode(MainetConstants.NewWaterServiceConstants.NO);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        final ModelAndView mv = new ModelAndView("NewWaterConnectionSlumFormValidn", MainetConstants.FORM_NAME, getModel());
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

}
