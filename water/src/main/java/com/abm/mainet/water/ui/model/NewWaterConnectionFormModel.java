package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.ui.validator.CommonApplicantDetailValidator;
import com.abm.mainet.common.ui.validator.CommonOfflineMasterValidator;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.payment.dto.PaymentRequestDTO;
import com.abm.mainet.payment.service.IChallanService;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.TbWtAdcrComplianceDetailDTO;
import com.abm.mainet.water.dto.TbWtAdcrComplianceMasterDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbduplicateReceiptDTO;
import com.abm.mainet.water.dto.TbprintChallanDTO;
import com.abm.mainet.water.ui.validator.NewWaterConnectionFormValidator;

import org.springframework.context.annotation.Primary;

@Primary @Component
@Scope("session")
public class NewWaterConnectionFormModel extends AbstractFormModel implements Serializable {

    private static final long serialVersionUID = 5832005471429522072L;

    private NewWaterConnectionReqDTO reqDTO = new NewWaterConnectionReqDTO();

    private NewWaterConnectionResponseDTO responseDTO = new NewWaterConnectionResponseDTO();

    private TbWtCsmrInfoDTO csmrInfo = new TbWtCsmrInfoDTO();

    private TbWtCsmrInfoDTO csmrInfoView = new TbWtCsmrInfoDTO();

    private ApplicantDetailDTO applicantDetailDtoView = new ApplicantDetailDTO();

    private Long serviceId;

    private Long orgId;

    private Long deptId;

    private Long langId;

    private List<DocumentDetailsVO> checkList = new ArrayList<>();

    private List<DocumentDetailsVO> checkListView = new ArrayList<>();

    private Double charges = 0.0d;

    private String free = MainetConstants.NewWaterServiceConstants.OPEN;

    private Map<Long, Double> chargesMap = new HashMap<>();

    private Long hiddenTitle;

    private String hiddenFname;

    private String hiddenMname;

    private String hiddenLname;

    private String hiddenGender;

    private String hiddenMobile;

    private String hiddenEmail;

    private String mode;

    private String saveMode = MainetConstants.NO;

    private String isBillingSame = MainetConstants.YES;

    private String isConsumerSame = MainetConstants.NewWaterServiceConstants.YES;
    private PortalService serviceMaster = null;

    private List<DocumentDetailsVO> checkListForPreview = new ArrayList<>();
    
  //added for generate supplementary bill challan
    ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();
    private String prior2001Conn;

    //added for generate printChallan 
    
    private List<TbprintChallanDTO> tbprintChallanDTO;
	private TbprintChallanDTO dto=new TbprintChallanDTO();
	
    @Autowired
    private IChallanService challanService;

    private String serviceDuration;
    private String paymentMode;
    private String propOutStanding;
    public List<PlumberLicenseRequestDTO> plumberList = new ArrayList<>();
    
    private List<TbWtAdcrComplianceMasterDTO> complianceMaster = null;

    private List<TbWtAdcrComplianceDetailDTO> complianceDetail = null;
    
    private List<DocumentDetailsVO> complianceDocs = new ArrayList<>();
    
    private String serviceShrtName;

    private String oldReceiptNo;
   
    private List<String> errors = null;

	private List<LookUp> location = null;
	
	private String refId;
	
	@Override
    protected final String findPropertyPathPrefix(final String parentCode) {
        switch (parentCode) {
        case MainetConstants.NewWaterServiceConstants.TRF:
            if ((getMode() != null) && getMode().equals(MainetConstants.NewWaterServiceConstants.VIEW)) {
                return "csmrInfoView.trmGroup";
            } else {
                return "csmrInfo.trmGroup";
            }

        case MainetConstants.NewWaterServiceConstants.WWZ:
            if ((getMode() != null) && getMode().equals(MainetConstants.NewWaterServiceConstants.VIEW)) {
                return "applicantDetailDtoView.dwzid";
            } else {
                return "applicantDetailDto.dwzid";
            }

        case MainetConstants.NewWaterServiceConstants.CCG:
            if ((getMode() != null) && getMode().equals(MainetConstants.NewWaterServiceConstants.VIEW)) {
                return "csmrInfoView.csCcncategory";
            } else {
                return "csmrInfo.csCcncategory";
            }
        default:
            return null;

        }

    }

    @Override
    public boolean saveForm() {
        CommonChallanDTO offline = getOfflineDTO();
        final String modeDesc = getNonHierarchicalLookUpObject(offline.getOflPaymentMode()).getLookUpCode();
        offline.setOfflinePaymentText(modeDesc);
        if (((offline.getOnlineOfflineCheck() != null)
                && offline.getOnlineOfflineCheck().equals(MainetConstants.NewWaterServiceConstants.NO)) || (getCharges() > 0d)) {
            offline.setApplNo(responseDTO.getApplicationNo());
            offline.setAmountToPay(Double.toString(getCharges()));
            offline.setLoggedLocId(getApplicantDetailDto().getDwzid1());
            offline.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
            offline.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
            offline.setEmpType(UserSession.getCurrent().getEmployee().getEmplType());
            offline.setLangId(UserSession.getCurrent().getLanguageId());
            offline.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
            offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
            offline.setApplicationType(MainetConstants.ReceivableDemandEntry.ONLINE_NWC);
            if ((FileUploadUtility.getCurrent().getFileMap() != null)
                    && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
                offline.setDocumentUploaded(true);
            } else {
                offline.setDocumentUploaded(false);
            }
            offline.setServiceId(getServiceId());
            offline.setServiceName(serviceShrtName);
            offline.setAmountToPay(offline.getAmountToShow().toString());
            offline.setApplicantName(
                    (getApplicantDetailDto().getApplicantFirstName() != null
                            ? getApplicantDetailDto().getApplicantFirstName() + " "
                            : MainetConstants.BLANK) +
                            (getApplicantDetailDto().getApplicantMiddleName() != null
                                    ? getApplicantDetailDto().getApplicantMiddleName() + " "
                                    : MainetConstants.WHITE_SPACE)
                            +
                            (getApplicantDetailDto().getApplicantLastName() != null
                                    ? getApplicantDetailDto().getApplicantLastName()
                                    : MainetConstants.BLANK));
            offline.setMobileNumber(getApplicantDetailDto().getMobileNo());
            offline.setEmailId(getApplicantDetailDto().getEmailId());
            for (final Map.Entry<Long, Double> entry : getChargesMap().entrySet()) {
                offline.getFeeIds().put(entry.getKey(), entry.getValue());
            }
            if (offline.getOnlineOfflineCheck() != null && offline.getOnlineOfflineCheck().equals(MainetConstants.FlagY)) { // Mode is set in case of online payment
                Long lookUpId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_SERVICES_CODE, "PAY").getLookUpId();
                CommonChallanPayModeDTO modeDto = new CommonChallanPayModeDTO();
                modeDto.setPayModeIn(lookUpId);
                modeDto.setAmount(offline.getAmountToShow());
                offline.getMultiModeList().add(modeDto);
            }
            final PortalService portalServiceMaster = getServiceMaster();
            offline.setDeptId(portalServiceMaster.getPsmDpDeptid());
            offline.setOfflinePaymentText(CommonMasterUtility
                    .getNonHierarchicalLookUpObject(offline.getOflPaymentMode(), UserSession.getCurrent().getOrganisation())
                    .getLookUpCode());
            if ((offline.getOnlineOfflineCheck() != null)
                    && offline.getOnlineOfflineCheck().equals(MainetConstants.NewWaterServiceConstants.YES)) {
                setPaymentMode("Online");
            }
            if ((offline.getOnlineOfflineCheck() != null)
                    && offline.getOnlineOfflineCheck().equals(MainetConstants.NewWaterServiceConstants.NO)) {
                setPaymentMode(CommonMasterUtility.getNonHierarchicalLookUpObject(
                        offline.getOflPaymentMode(), UserSession.getCurrent().getOrganisation()).getLookUpDesc());
                offline = challanService.generateChallanNumber(offline);
                setOfflineDTO(offline);
            }
        }
        return true;
    }

    @Override
    public void redirectToPayDetails(final HttpServletRequest httpServletRequest, final PaymentRequestDTO payURequestDTO) {

        final TbWtCsmrInfoDTO reqDTO = getCsmrInfo();
        final NewWaterConnectionResponseDTO responseDTO = getResponseDTO();
        String userName = (reqDTO.getCsName() == null ? MainetConstants.WHITE_SPACE : reqDTO.getCsName().trim())
                + MainetConstants.WHITE_SPACE;
        userName += reqDTO.getCsMname() == null ? MainetConstants.WHITE_SPACE
                : reqDTO.getCsMname().trim() + MainetConstants.WHITE_SPACE;
        userName += reqDTO.getCsLname() == null ? MainetConstants.WHITE_SPACE : reqDTO.getCsLname().trim();
        final PortalService portalServiceMaster = getServiceMaster();
        payURequestDTO.setUdf3("CitizenHome.html");
        payURequestDTO.setUdf5(portalServiceMaster.getShortName());
        payURequestDTO.setUdf7(String.valueOf(responseDTO.getApplicationNo()));
        payURequestDTO.setApplicantName(userName.trim());
        payURequestDTO.setServiceId(portalServiceMaster.getServiceId());
        payURequestDTO.setUdf2(String.valueOf(responseDTO.getApplicationNo()));
        payURequestDTO.setMobNo(getApplicantDetailDto().getMobileNo());
        payURequestDTO.setServiceName(MainetConstants.NewWaterServiceConstants.SERVICE_NAME);
        if (getCharges() != null) {
            payURequestDTO.setDueAmt(new BigDecimal(getCharges()));
        }
        payURequestDTO.setEmail(getApplicantDetailDto().getEmailId());
        payURequestDTO.setApplicationId(responseDTO.getApplicationNo().toString());

        if (portalServiceMaster != null) {
            payURequestDTO.setUdf10(portalServiceMaster.getPsmDpDeptid().toString());
            if (UserSession.getCurrent().getLanguageId() == MainetConstants.ENGLISH) {
                payURequestDTO.setServiceName(portalServiceMaster.getServiceName());
            } else {
                payURequestDTO.setServiceName(portalServiceMaster.getServiceNameReg());
            }
        }
    }

    public boolean validateInputs() {
        validateBean(getApplicantDetailDto(), CommonApplicantDetailValidator.class);
        validateBean(this, NewWaterConnectionFormValidator.class);
        if (getSaveMode().equals(MainetConstants.NewWaterServiceConstants.YES)) {
            if (MainetConstants.NewWaterServiceConstants.NO.equals(getFree())) {
                validateBean(getOfflineDTO(), CommonOfflineMasterValidator.class);
            }
        }

        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    public NewWaterConnectionResponseDTO getResponseDTO() {
        return responseDTO;
    }

    public void setResponseDTO(final NewWaterConnectionResponseDTO responseDTO) {
        this.responseDTO = responseDTO;
    }

    public TbWtCsmrInfoDTO getCsmrInfo() {
        return csmrInfo;
    }

    public void setCsmrInfo(final TbWtCsmrInfoDTO csmrInfo) {
        this.csmrInfo = csmrInfo;
    }

    public List<DocumentDetailsVO> getCheckList() {
        return checkList;
    }

    public void setCheckList(final List<DocumentDetailsVO> checkList) {
        this.checkList = checkList;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(final Long orgId) {
        this.orgId = orgId;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(final Long deptId) {
        this.deptId = deptId;
    }

    public Long getLangId() {
        return langId;
    }

    public void setLangId(final Long langId) {
        this.langId = langId;
    }

    public Double getCharges() {
        return charges;
    }

    public void setCharges(final Double charges) {
        this.charges = charges;
    }

    public Map<Long, Double> getChargesMap() {
        return chargesMap;
    }

    public void setChargesMap(final Map<Long, Double> chargesMap) {
        this.chargesMap = chargesMap;
    }

    public String getFree() {
        return free;
    }

    public void setFree(final String free) {
        this.free = free;
    }

    public Long getHiddenTitle() {
        return hiddenTitle;
    }

    public void setHiddenTitle(final Long hiddenTitle) {
        this.hiddenTitle = hiddenTitle;
    }

    public String getHiddenFname() {
        return hiddenFname;
    }

    public void setHiddenFname(final String hiddenFname) {
        this.hiddenFname = hiddenFname;
    }

    public String getHiddenMname() {
        return hiddenMname;
    }

    public void setHiddenMname(final String hiddenMname) {
        this.hiddenMname = hiddenMname;
    }

    public String getHiddenLname() {
        return hiddenLname;
    }

    public void setHiddenLname(final String hiddenLname) {
        this.hiddenLname = hiddenLname;
    }

    public String getHiddenGender() {
        return hiddenGender;
    }

    public void setHiddenGender(final String hiddenGender) {
        this.hiddenGender = hiddenGender;
    }

    public String getHiddenMobile() {
        return hiddenMobile;
    }

    public void setHiddenMobile(final String hiddenMobile) {
        this.hiddenMobile = hiddenMobile;
    }

    public String getHiddenEmail() {
        return hiddenEmail;
    }

    public void setHiddenEmail(final String hiddenEmail) {
        this.hiddenEmail = hiddenEmail;
    }

    public TbWtCsmrInfoDTO getCsmrInfoView() {
        return csmrInfoView;
    }

    public void setCsmrInfoView(final TbWtCsmrInfoDTO csmrInfoView) {
        this.csmrInfoView = csmrInfoView;
    }

    public List<DocumentDetailsVO> getCheckListView() {
        return checkListView;
    }

    public void setCheckListView(final List<DocumentDetailsVO> checkListView) {
        this.checkListView = checkListView;
    }

    public ApplicantDetailDTO getApplicantDetailDtoView() {
        return applicantDetailDtoView;
    }

    public void setApplicantDetailDtoView(final ApplicantDetailDTO applicantDetailDtoView) {
        this.applicantDetailDtoView = applicantDetailDtoView;
    }

    public String getMode() {
        return mode;
    }

    public void setMode(final String mode) {
        this.mode = mode;
    }

    public NewWaterConnectionReqDTO getReqDTO() {
        return reqDTO;
    }

    public void setReqDTO(final NewWaterConnectionReqDTO reqDTO) {
        this.reqDTO = reqDTO;
    }

    @Override
    public Long getServiceId() {
        return serviceId;
    }

    @Override
    public void setServiceId(final Long serviceId) {
        this.serviceId = serviceId;
    }

    /**
     * @return the saveMode
     */
    public String getSaveMode() {
        return saveMode;
    }

    /**
     * @param saveMode the saveMode to set
     */
    public void setSaveMode(final String saveMode) {
        this.saveMode = saveMode;
    }

    public String getIsBillingSame() {
        return isBillingSame;
    }

    public void setIsBillingSame(final String isBillingSame) {
        this.isBillingSame = isBillingSame;
    }

    public String getIsConsumerSame() {
        return isConsumerSame;
    }

    public void setIsConsumerSame(String isConsumerSame) {
        this.isConsumerSame = isConsumerSame;
    }

    public List<DocumentDetailsVO> getCheckListForPreview() {
        return checkListForPreview;
    }

    public void setCheckListForPreview(List<DocumentDetailsVO> checkListForPreview) {
        this.checkListForPreview = checkListForPreview;
    }

    public String getServiceDuration() {
        return serviceDuration;
    }

    public void setServiceDuration(String serviceDuration) {
        this.serviceDuration = serviceDuration;
    }

    public PortalService getServiceMaster() {
        return serviceMaster;
    }

    public void setServiceMaster(PortalService serviceMaster) {
        this.serviceMaster = serviceMaster;
    }

    public String getPropOutStanding() {
        return propOutStanding;
    }

    public void setPropOutStanding(String propOutStanding) {
        this.propOutStanding = propOutStanding;
    }

    public List<PlumberLicenseRequestDTO> getPlumberList() {
        return plumberList;
    }

    public void setPlumberList(List<PlumberLicenseRequestDTO> plumberList) {
        this.plumberList = plumberList;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public List<LookUp> getLocation() {
        return location;
    }
    
    public String getServiceShrtName() {
	return serviceShrtName;
    }

    public void setServiceShrtName(String serviceShrtName) {
	this.serviceShrtName = serviceShrtName;
    }

    public void setLocation(List<LookUp> location) {
        this.location = location;
    }

	public ReceivableDemandEntryDTO getReceivableDemandEntryDto() {
		return receivableDemandEntryDto;
	}

	public void setReceivableDemandEntryDto(ReceivableDemandEntryDTO receivableDemandEntryDto) {
		this.receivableDemandEntryDto = receivableDemandEntryDto;
	}

	public String getPrior2001Conn() {
		return prior2001Conn;
	}

	public void setPrior2001Conn(String prior2001Conn) {
		this.prior2001Conn = prior2001Conn;
	}

	public List<TbprintChallanDTO> getTbprintChallanDTO() {
		return tbprintChallanDTO;
	}

	public void setTbprintChallanDTO(List<TbprintChallanDTO> tbprintChallanDTO) {
		this.tbprintChallanDTO = tbprintChallanDTO;
	}

	public TbprintChallanDTO getDto() {
		return dto;
	}

	public void setDto(TbprintChallanDTO dto) {
		this.dto = dto;
	}
	public String getOldReceiptNo() {
		return oldReceiptNo;
	}

	public void setOldReceiptNo(String oldReceiptNo) {
		this.oldReceiptNo = oldReceiptNo;
	}

	public List<TbWtAdcrComplianceMasterDTO> getComplianceMaster() {
		return complianceMaster;
	}

	public void setComplianceMaster(List<TbWtAdcrComplianceMasterDTO> complianceMaster) {
		this.complianceMaster = complianceMaster;
	}

	public List<TbWtAdcrComplianceDetailDTO> getComplianceDetail() {
		return complianceDetail;
	}

	public void setComplianceDetail(List<TbWtAdcrComplianceDetailDTO> complianceDetail) {
		this.complianceDetail = complianceDetail;
	}

	public List<String> getErrors() {
		return errors;
	}

	public void setErrors(List<String> errors) {
		this.errors = errors;
	}
	


    public String getRefId() {
		return refId;
	}

	public void setRefId(String refId) {
		this.refId = refId;
	}

	public List<DocumentDetailsVO> getComplianceDocs() {
		return complianceDocs;
	}

	public void setComplianceDocs(List<DocumentDetailsVO> complianceDocs) {
		this.complianceDocs = complianceDocs;
	}
	
	
	
	
	
	//Otp_Plumber 
	
	private String plumberOtp;               // entered OTP (not persisted)
	private boolean plumberOtpVerified;      // gate for Proceed
	private String plumberMaskedMobile;      // UI display (masked)
	private String plumberMaskedEmail;       // UI display (masked)

	public String getPlumberOtp() {
		return plumberOtp;
	}

	public void setPlumberOtp(String plumberOtp) {
		this.plumberOtp = plumberOtp;
	}

	public boolean isPlumberOtpVerified() {
		return plumberOtpVerified;
	}

	public void setPlumberOtpVerified(boolean plumberOtpVerified) {
		this.plumberOtpVerified = plumberOtpVerified;
	}

	public String getPlumberMaskedMobile() {
		return plumberMaskedMobile;
	}

	public void setPlumberMaskedMobile(String plumberMaskedMobile) {
		this.plumberMaskedMobile = plumberMaskedMobile;
	}

	public String getPlumberMaskedEmail() {
		return plumberMaskedEmail;
	}

	public void setPlumberMaskedEmail(String plumberMaskedEmail) {
		this.plumberMaskedEmail = plumberMaskedEmail;
	}


}
