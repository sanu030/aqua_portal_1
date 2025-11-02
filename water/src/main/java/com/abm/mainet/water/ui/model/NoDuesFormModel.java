package com.abm.mainet.water.ui.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.drools.core.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.ui.validator.CommonApplicantDetailValidator;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.domain.CFCAttachment;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.NoDuesConnectionDetails;
import com.abm.mainet.water.dto.NoDuesPlanDetails;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.service.NoDuesService;

@Primary
@Component
@Scope("session")
public class NoDuesFormModel extends AbstractFormModel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    @Autowired
    private NoDuesService noDueService;
    
    @Autowired
    private INewWaterConnectionService iNewWaterConnectionService;

    private String escOrEwc;

    private Long deptId;
    
    private String viewMode;    

    private String whetherDPRoad;

    private String isConsumer;
    
    private String serviceShrtName;
    
    private String undertaking;

	private List<LookUp> location = null;

    private ApplicantDetailDTO applicantDetailDto = new ApplicantDetailDTO();

    private List<DocumentDetailsVO> checkList = new ArrayList<>();
    
    private List<CFCAttachment> documentList = new ArrayList<>();

    private NoDuesRequestDTO noDuesDto = new NoDuesRequestDTO();

    private List<NoDuesPlanDetails> resPlanDetails = new ArrayList<>();

    private List<NoDuesPlanDetails> nonResPlanDetails = new ArrayList<>();

    private List<NoDuesPlanDetails> escPlanDetails = new ArrayList<>();

    private List<NoDuesConnectionDetails> meteredConnDetails = new ArrayList<>();

    private List<NoDuesConnectionDetails> unMeteredConnDetails = new ArrayList<>();
    
    private List<CFCAttachment> attachmentList = new ArrayList<>(0);
    
    private List<LookUp> documentsList = new ArrayList<>();
    
    private Double proRataTotalBalance;
    
    private String siteAddress;

    private NoDuesPlanDetails mainDto = new NoDuesPlanDetails();

    private PortalService serviceMaster = null;    
    
    private String path;
    
    private int fileSize;

    @Override
    public boolean saveForm() {

        UserSession session = UserSession.getCurrent();

        if (mainDto.getPlanId() == null) {
            mainDto.setCreatedDate(new Date());
            mainDto.setCreatedBy(session.getEmployee().getEmpId());
            mainDto.setLgIpMac(session.getEmployee().getEmppiservername());
        } else {
            mainDto.setUpdatedDate(new Date());
            mainDto.setUpdatedBy(session.getEmployee().getEmpId());
            mainDto.setLgIpMacUpd(session.getEmployee().getEmppiservername());
        }
        mainDto.setOrgId(session.getOrganisation().getOrgid());
        // tr.setApplicationId(applicationId);
        mainDto.setIsDeleted(MainetConstants.FlagN);
        mainDto.setFlag("MAIN");
        getNoDuesDto().getPlanDetails().add(mainDto);

        if (getEscOrEwc().equals("ESC")) {
            getEscPlanDetails().forEach(tr -> {
                if (tr.getPlanId() == null) {
                    tr.setCreatedDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdatedDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMacUpd(session.getEmployee().getEmppiservername());
                }
                tr.setOrgId(session.getOrganisation().getOrgid());
                // tr.setApplicationId(applicationId);
                tr.setIsDeleted(MainetConstants.FlagN);
                tr.setFlag("ESC");
                getNoDuesDto().getPlanDetails().add(tr);
            });
        }

        if (getEscOrEwc().equals("EWC")) {
            getResPlanDetails().forEach(tr -> {
                if (tr.getPlanId() == null) {
                    tr.setCreatedDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdatedDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMacUpd(session.getEmployee().getEmppiservername());
                }
                tr.setOrgId(session.getOrganisation().getOrgid());
                // tr.setApplicationId(applicationId);
                tr.setIsDeleted(MainetConstants.FlagN);
                tr.setFlag("EWCR");
                getNoDuesDto().getPlanDetails().add(tr);
            });

            getNonResPlanDetails().forEach(tr -> {
                if (tr.getPlanId() == null) {
                    tr.setCreatedDate(new Date());
                    tr.setCreatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMac(session.getEmployee().getEmppiservername());
                } else {
                    tr.setUpdatedDate(new Date());
                    tr.setUpdatedBy(session.getEmployee().getEmpId());
                    tr.setLgIpMacUpd(session.getEmployee().getEmppiservername());
                }
                tr.setOrgId(session.getOrganisation().getOrgid());
                // tr.setApplicationId(applicationId);
                tr.setIsDeleted(MainetConstants.FlagN);
                tr.setFlag("EWCNR");
                getNoDuesDto().getPlanDetails().add(tr);
            });
        }

        getMeteredConnDetails().forEach(tr -> {
            if (tr.getNoDuesConId() == null) {
                tr.setCreatedDate(new Date());
                tr.setCreatedBy(session.getEmployee().getEmpId());
                tr.setLgIpMac(session.getEmployee().getEmppiservername());
            } else {
                tr.setUpdatedDate(new Date());
                tr.setUpdatedBy(session.getEmployee().getEmpId());
                tr.setLgIpMacUpd(session.getEmployee().getEmppiservername());
            }
            tr.setOrgId(session.getOrganisation().getOrgid());
            // tr.setApplicationId(applicationId);
            tr.setIsDeleted(MainetConstants.FlagN);
            tr.setFlag("METERED");
            getNoDuesDto().getConnDetails().add(tr);
        });

        getUnMeteredConnDetails().forEach(tr -> {
            if (tr.getNoDuesConId() == null) {
                tr.setCreatedDate(new Date());
                tr.setCreatedBy(session.getEmployee().getEmpId());
                tr.setLgIpMac(session.getEmployee().getEmppiservername());
            } else {
                tr.setUpdatedDate(new Date());
                tr.setUpdatedBy(session.getEmployee().getEmpId());
                tr.setLgIpMacUpd(session.getEmployee().getEmppiservername());
            }
            tr.setOrgId(session.getOrganisation().getOrgid());
            // tr.setApplicationId(applicationId);
            tr.setIsDeleted(MainetConstants.FlagN);
            tr.setFlag("UNMETERED");
            getNoDuesDto().getConnDetails().add(tr);
        });

        getNoDuesDto().setFree(true);
        getNoDuesDto().setServiceId(getServiceId());
        getNoDuesDto().setLangId((long) MainetConstants.DEFAULT_LANGUAGE_ID);
        getNoDuesDto().setDeptId(getDeptId());
        getNoDuesDto().setUserId(session.getEmployee().getEmpId());
        getNoDuesDto().setEmpId(session.getEmployee().getEmpId());
        getNoDuesDto().setApplicantDetailDto(getApplicantDetailDto());
        //getNoDuesDto().setLocId(session.getLoggedLocId());
        getNoDuesDto().setOrgId(session.getOrganisation().getOrgid());
        getNoDuesDto().setServiceShortCode(getServiceShrtName());

        NewWaterConnectionResponseDTO responseDto = noDueService.saveNoDuesApplicationFormRequest(getNoDuesDto());
        if (MainetConstants.NewWaterServiceConstants.SUCCESS.equals(responseDto.getStatus())) {
        	setApmApplicationId(responseDto.getApplicationNo());
        	getNoDuesDto().setApplicationId(responseDto.getApplicationNo());
            return true;
        } else {
            addValidationError("Exception occured while Saving No Dues Application");
        }
        return false;

    }
    
    
    public boolean validateInputs() {
        validateBean(getApplicantDetailDto(), CommonApplicantDetailValidator.class);
        if (getApplicantDetailDto().getSacNo() == null || getApplicantDetailDto().getSacNo().isEmpty()) {
           // addValidationError(ApplicationSession.getInstance().getMessage("water.propNo.errMsg"));
        } else if (!StringUtils.isEmpty(getApplicantDetailDto().getSacNo()) &&  getApplicantDetailDto().getSacNo().length() < 15) {
            addValidationError(ApplicationSession.getInstance().getMessage("water.propNo.maxLength"));
        } else {
            String msg = iNewWaterConnectionService.validateSACNumber(getApplicantDetailDto().getSacNo(),
                    getApplicantDetailDto().getDwzid1());
            if (!MainetConstants.FlagS.equals(msg)) {
                addValidationError(msg);
            }
        }
        if (hasValidationErrors()) {
            return false;
        }
        return true;
    }

    public String getEscOrEwc() {
        return escOrEwc;
    }

    public void setEscOrEwc(String escOrEwc) {
        this.escOrEwc = escOrEwc;
    }

    public NoDuesRequestDTO getNoDuesDto() {
        return noDuesDto;
    }

    public void setNoDuesDto(NoDuesRequestDTO noDuesDto) {
        this.noDuesDto = noDuesDto;
    }

    public List<LookUp> getLocation() {
        return location;
    }

    public void setLocation(List<LookUp> location) {
        this.location = location;
    }

    public ApplicantDetailDTO getApplicantDetailDto() {
        return applicantDetailDto;
    }

    public void setApplicantDetailDto(ApplicantDetailDTO applicantDetailDto) {
        this.applicantDetailDto = applicantDetailDto;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }


    public PortalService getServiceMaster() {
		return serviceMaster;
	}

	public void setServiceMaster(PortalService serviceMaster) {
		this.serviceMaster = serviceMaster;
	}

	public List<DocumentDetailsVO> getCheckList() {
        return checkList;
    }

    public void setCheckList(List<DocumentDetailsVO> checkList) {
        this.checkList = checkList;
    }

    public String getIsConsumer() {
        return isConsumer;
    }

    public void setIsConsumer(String isConsumer) {
        this.isConsumer = isConsumer;
    }

    public List<NoDuesPlanDetails> getResPlanDetails() {
        return resPlanDetails;
    }

    public void setResPlanDetails(List<NoDuesPlanDetails> resPlanDetails) {
        this.resPlanDetails = resPlanDetails;
    }

    public List<NoDuesPlanDetails> getNonResPlanDetails() {
        return nonResPlanDetails;
    }

    public void setNonResPlanDetails(List<NoDuesPlanDetails> nonResPlanDetails) {
        this.nonResPlanDetails = nonResPlanDetails;
    }

    public List<NoDuesConnectionDetails> getMeteredConnDetails() {
        return meteredConnDetails;
    }

    public void setMeteredConnDetails(List<NoDuesConnectionDetails> meteredConnDetails) {
        this.meteredConnDetails = meteredConnDetails;
    }

    public List<NoDuesConnectionDetails> getUnMeteredConnDetails() {
        return unMeteredConnDetails;
    }

    public void setUnMeteredConnDetails(List<NoDuesConnectionDetails> unMeteredConnDetails) {
        this.unMeteredConnDetails = unMeteredConnDetails;
    }

    public List<NoDuesPlanDetails> getEscPlanDetails() {
        return escPlanDetails;
    }

    public void setEscPlanDetails(List<NoDuesPlanDetails> escPlanDetails) {
        this.escPlanDetails = escPlanDetails;
    }

    public NoDuesPlanDetails getMainDto() {
        return mainDto;
    }

    public void setMainDto(NoDuesPlanDetails mainDto) {
        this.mainDto = mainDto;
    }

    public String getSiteAddress() {
        return siteAddress;
    }

    public void setSiteAddress(String siteAddress) {
        this.siteAddress = siteAddress;
    }

  
    public List<LookUp> getDocumentsList() {
        final List<LookUp> documentDetailsList = new ArrayList<>(0);
        setPath(attachmentList.get(0).getAttPath());
        LookUp lookUp = null;
        for (final CFCAttachment temp : attachmentList) {
            lookUp = new LookUp(temp.getAttId(), temp.getAttPath());
            lookUp.setDescLangFirst(temp.getChkDocDesc());
            lookUp.setDescLangSecond(temp.getClmDesc());
            lookUp.setDefaultVal(temp.getAttPath());
            lookUp.setLookUpCode(temp.getAttFname());
            lookUp.setLookUpType(temp.getAttBy());
            lookUp.setLookUpParentId(temp.getAttId());            
            lookUp.setOtherField(temp.getMandatory());
            lookUp.setExtraStringField1(temp.getRejectedMsg());// reject message
            documentDetailsList.add(lookUp);
        }
        fileSize = 0;
        if (!documentDetailsList.isEmpty()) {
            fileSize = documentDetailsList.size();
        }
        return documentDetailsList;
    }
    
    public void setDocumentsList(List<LookUp> documentsList) {
        this.documentsList = documentsList;
}

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getFileSize() {
        return fileSize;
    }

    public void setFileSize(int fileSize) {
        this.fileSize = fileSize;
    }

    public String getViewMode() {
        return viewMode;
    }

    public void setViewMode(String viewMode) {
        this.viewMode = viewMode;
    }

    public String getWhetherDPRoad() {
        return whetherDPRoad;
    }

    public void setWhetherDPRoad(String whetherDPRoad) {
        this.whetherDPRoad = whetherDPRoad;
    }

    public Double getProRataTotalBalance() {
        return proRataTotalBalance;
    }

    public void setProRataTotalBalance(Double proRataTotalBalance) {
        this.proRataTotalBalance = proRataTotalBalance;
    }

    public String getServiceShrtName() {
        return serviceShrtName;
    }

    public void setServiceShrtName(String serviceShrtName) {
        this.serviceShrtName = serviceShrtName;
    }

    public List<CFCAttachment> getDocumentList() {
        return documentList;
    }

    public void setDocumentList(List<CFCAttachment> documentList) {
        this.documentList = documentList;
    }


    public String getUndertaking() {
		return undertaking;
	}


	public void setUndertaking(String undertaking) {
		this.undertaking = undertaking;
	}


}
