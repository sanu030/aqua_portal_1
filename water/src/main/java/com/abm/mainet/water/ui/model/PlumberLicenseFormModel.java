package com.abm.mainet.water.ui.model;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.ChargeDetailDTO;
import com.abm.mainet.common.dto.CheckListModel;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.service.ICommonBRMSService;
import com.abm.mainet.common.service.IFileUploadService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.domain.CFCAttachment;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.integration.ws.dto.WSRequestDTO;
import com.abm.mainet.integration.ws.dto.WSResponseDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;
import com.abm.mainet.water.dto.PlumberQualificationDTO;
import com.abm.mainet.water.service.IPlumberLicenseFormService;
import com.abm.mainet.water.service.RTSService;

import org.springframework.context.annotation.Primary;

/**
 * @author kemburu.jagadeesh
 *
 */
@Primary @Component
@Scope("session")
public class PlumberLicenseFormModel extends AbstractFormModel implements
        Serializable {

    /**
     * 
     */

    @Autowired
    private ICommonBRMSService iCommonBRMSService;

    @Autowired
    private IPortalServiceMasterService iPortalServiceMasterService;

    @Autowired
    private IPlumberLicenseFormService iPlumberLicenseFormService;

    @Autowired
    IFileUploadService fileUploadService;
    
    @Autowired
	private RTSService rtsService;

    private List<CFCAttachment> documentList = null;

    private List<PlumberQualificationDTO> plumberQualificationDTOList = new ArrayList<>();

    private static final long serialVersionUID = 1L;

    private PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();
    // private TbServiceReceiptMasBean reciptDto = new TbServiceReceiptMasBean();
    private String checkListNCharges;
    private List<DocumentDetailsVO> checkList;
    private String isFree;
    private Map<Long, Double> chargesMap = new HashMap<>();
    boolean lastProcess;

    private String eventName;

    private Long applicationId;
    private Long plumberId;
    private String loiId;

    private String fileDownLoadPath;

    private double amountToPay;

    private boolean scrutinyApplicable;
    private boolean serviceFlag;
    private ApplicantDetailDTO applicantDetailDto;

    private String serviceName;

    private Double total = new Double(0d);
    
    private boolean isDefaulter;
    
    private PortalService serviceMaster;

    /**
     * This method is used for view Application Details on Scrutiny level
     */

    public void findApplicableCheckListAndCharges(final long serviceId, final long orgId, final String serviceCode) {

        // [START] BRMS call initialize model
        final WSRequestDTO dto = new WSRequestDTO();
        dto.setModelName("ChecklistModel");
        final WSRequestDTO initDTO = new WSRequestDTO();
        List<DocumentDetailsVO> checkListList = new ArrayList<>();
        initDTO.setModelName(MainetConstants.NewWaterServiceConstants.CHECKLIST_WATERRATEMASTER_MODEL);
        WSResponseDTO response = iCommonBRMSService.initializeModel(initDTO);
        // List<DocumentDetailsVO> checkListList = new ArrayList<>();
        if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(response.getWsStatus())) {
            setCheckListNCharges(MainetConstants.FlagY);
            final List<Object> checklistModel = JersyCall.castResponse(response, CheckListModel.class, 0);
            // final List<Object> waterRateMasterList = RestClient.castResponse(response, WaterRateMaster.class, 1);
            final CheckListModel checkListModel2 = (CheckListModel) checklistModel.get(0);
            // final WaterRateMaster WaterRateMaster = (WaterRateMaster) waterRateMasterList.get(0);
            checkListModel2.setOrgId(orgId);
            checkListModel2.setServiceCode(serviceCode);
            // checkListModel2.setIsBPL(getApplicantDetailDto().getIsBPL());
            checkListModel2.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
            checkListModel2.setNoOfDays(0l);
            dto.setDataModel(checkListModel2);
            checkListList = iCommonBRMSService.getChecklist(checkListModel2);
            if ((checkListList != null) && !checkListList.isEmpty()) {
                setCheckList(checkListList);
            }
            /*
             * if (MainetConstants.WebServiceStatus.SUCCESS.equalsIgnoreCase(checklistRespDto.getWsStatus()) ||
             * MainetConstants.CommonConstants.NA.equalsIgnoreCase(checklistRespDto.getWsStatus())) { if
             * (!MainetConstants.CommonConstants.NA.equalsIgnoreCase(checklistRespDto.getWsStatus())) { List<DocumentDetailsVO>
             * checkListList = Collections.emptyList(); // final List<?> docs = RestClient.castResponse(checklistRespDto,
             * DocumentDetailsVO.class); checkListList = (List<DocumentDetailsVO>) checklistRespDto.getResponseObj();// docs; long
             * cnt = 1; for (final DocumentDetailsVO doc : checkListList) { doc.setDocumentSerialNo(cnt); cnt++; } if
             * ((checkListList != null) && !checkListList.isEmpty()) { setCheckList(checkListList); } } }
             */else {
                throw new FrameworkException(
                        "Problem while checking Application level charges and Checklist applicable or not.");
            }
        } else {
            throw new FrameworkException(
                    "Problem while checking Application level charges and Checklist applicable or not.");
        }
    }

    /*
     * private void populateChargeModel(final WaterRateMaster master1) { // master1.setIsBPL(getApplicantDetailDto().getIsBPL());
     * // master1.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER); // master1.setRateStartDate(new Date().getTime());
     * master1.setTaxSubCategory(getSubCategoryDesc(master1.getTaxSubCategory(), UserSession.getCurrent().getOrganisation())); }
     */

    private void setChargesMap(final List<ChargeDetailDTO> charges) {
        final Map<Long, Double> chargesMap = new HashMap<>();
        for (final ChargeDetailDTO dto : charges) {
            chargesMap.put(dto.getChargeCode(), dto.getChargeAmount());
        }
        this.setChargesMap(chargesMap);

    }

    private double chargesToPay(final List<ChargeDetailDTO> charges) {
        double amountSum = 0.0;
        for (final ChargeDetailDTO charge : charges) {
            amountSum = amountSum + charge.getChargeAmount();
        }
        return amountSum;
    }

    /*
     * private String getSubCategoryDesc(final String taxsubCategory, final Organisation org) { String subCategoryDesc =
     * MainetConstants.BLANK; final List<LookUp> subCategryLookup =
     * CommonMasterUtility.getLevelData(PrefixConstants.WATERMODULEPREFIX.TAC, MainetConstants.INDEX.TWO, org); for (final LookUp
     * lookup : subCategryLookup) { if (lookup.getLookUpCode().equals(taxsubCategory)) { subCategoryDesc =
     * lookup.getDescLangFirst(); } } return subCategoryDesc; }
     */

    public boolean saveForm() {
        PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO();
        fileUploadService.validateUpload(getBindingResult());
        if (hasValidationErrors()) {
            return false;
        }
        final PortalService portalServiceMaster = iPortalServiceMasterService.getService(getPlumDto().getServiceId(),
                UserSession.getCurrent().getOrganisation().getOrgid());
        // PlumberLicenseResponseDTO requestDTO = new PlumberLicenseResponseDTO();
        /*
         * final Long deptId = departmentService.getDepartmentIdByDeptCode( MainetConstants.DeptCode.WATER,
         * MainetConstants.STATUS.ACTIVE);
         */
        if(null != getTenant()) {
        	getPlumDto().setTenant(getTenant());
        }
        getPlumDto().setDeptId(portalServiceMaster.getPsmDpDeptid());
        getPlumDto().setLangId(Long.valueOf(getUserSession().getLanguageId()));
        getPlumDto().setUserId(getUserSession().getEmployee().getEmpId());
        this.setSuccessMessage("Application Is Saved Sucessfully");

        try {
            List<DocumentDetailsVO> docs = getCheckList();
            docs = setNewFileUploadMethod(docs);
            getPlumDto().setDocumentList(docs);
            responseDTO = iPlumberLicenseFormService.saveOrUpdatePlumberLicense(getPlumDto());
            if(null != responseDTO.getApplicationId() && null != getPlumDto().getTenant()) {
    			rtsService.aapaleSarakarPortalEntry(String.valueOf(responseDTO.getApplicationId()), getPlumDto().getTenant(), String.valueOf(getServiceMaster().getSlaDays()));    	   
    		 }

        } catch (final Exception e1) {
            throw new FrameworkException(
                    "Sorry,Your application for Plumber has not been saved due to some technical problem.", e1);
        }

        return true;
    }
    
    public List<DocumentDetailsVO> setNewFileUploadMethod(
            final List<DocumentDetailsVO> docs) {
        final Map<Long, String> listOfString = new HashMap<>();
        final Map<Long, String> fileName = new HashMap<>();
        if ((FileUploadUtility.getCurrent().getFileMap() != null)
                && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            /*
             * for (final Iterator<Entry<Long, Set<File>>> it = FileUploadUtility
             * .getCurrent().getFileMap().entrySet().iterator(); it .hasNext();) { final Entry<Long, Set<File>> entry = it.next();
             * if (entry.getKey().longValue() == 0) { it.remove(); break; } }
             */

            for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent()
                    .getFileMap().entrySet()) {
                final List<File> list = new ArrayList<>(entry.getValue());
                for (final File file : list) {
                    try {
                        final Base64 base64 = new Base64();
                        final String bytestring = base64.encodeToString(FileUtils
                                .readFileToByteArray(file));
                        fileName.put(entry.getKey(), file.getName());
                        listOfString.put(entry.getKey(), bytestring);
                    } catch (final IOException e) {
                        logger.error(
                                "Exception has been occurred in file byte to string conversions",
                                e);
                    }
                }
            }
        }
        if (!docs.isEmpty() && !listOfString.isEmpty()) {
            for (final DocumentDetailsVO d : docs) {
                final long count = d.getDocumentSerialNo() ;
                if (listOfString.containsKey(count)
                        && fileName.containsKey(count)) {
                    d.setDocumentByteCode(listOfString.get(count));
                    d.setDocumentName(fileName.get(count));
                }
            }
        }
        return docs;
    }

    public List<DocumentDetailsVO> setFileUploadMethod(
            final List<DocumentDetailsVO> docs) {
        final Map<Long, String> listOfString = new HashMap<>();
        final Map<Long, String> fileName = new HashMap<>();
        if ((FileUploadUtility.getCurrent().getFileMap() != null)
                && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            /*
             * for (final Iterator<Entry<Long, Set<File>>> it = FileUploadUtility
             * .getCurrent().getFileMap().entrySet().iterator(); it .hasNext();) { final Entry<Long, Set<File>> entry = it.next();
             * if (entry.getKey().longValue() == 0) { it.remove(); break; } }
             */

            for (final Map.Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent()
                    .getFileMap().entrySet()) {
                final List<File> list = new ArrayList<>(entry.getValue());
                for (final File file : list) {
                    try {
                        final Base64 base64 = new Base64();
                        final String bytestring = base64.encodeToString(FileUtils
                                .readFileToByteArray(file));
                        fileName.put(entry.getKey(), file.getName());
                        listOfString.put(entry.getKey(), bytestring);
                    } catch (final IOException e) {
                        logger.error(
                                "Exception has been occurred in file byte to string conversions",
                                e);
                    }
                }
            }
        }
        if (!docs.isEmpty() && !listOfString.isEmpty()) {
            for (final DocumentDetailsVO d : docs) {
                final long count = d.getDocumentSerialNo() -1;
                if (listOfString.containsKey(count)
                        && fileName.containsKey(count)) {
                    d.setDocumentByteCode(listOfString.get(count));
                    d.setDocumentName(fileName.get(count));
                }
            }
        }
        return docs;
    }

    /*
     * public boolean saveLoiData() { boolean status; final UserSession session = UserSession.getCurrent(); final List<TbLoiDet>
     * loiDetails = new ArrayList<>(0); Long serviceId = this.getServiceId(); boolean loiPayFlag = false; Map<Long, Double>
     * loiCharges = plumberLicenseService.getLoiCharges(applicationId, serviceId, session.getOrganisation().getOrgid(),
     * this.getServiceName(), getPlumDto().getPlumLicToDate()); TbLoiDet loiDet = null; if (loiCharges != null) { final Long
     * payType = CommonMasterUtility .getValueFromPrefixLookUp(MainetConstants.FlagC, PrefixConstants.LookUpPrefix.LPT)
     * .getLookUpId(); Long feeId = null; Double value = 0d; Double ammount = 0d; for (final Entry<Long, Double> entry :
     * loiCharges.entrySet()) { feeId = entry.getKey(); value = entry.getValue(); loiDet = new TbLoiDet(); if (value != null &&
     * value > 0) { loiPayFlag = true; loiDet.setLoiAmount(BigDecimal.valueOf(value)); } loiDet.setLoiChrgid(feeId);
     * loiDet.setLgIpMac(Utility.getMacAddress()); loiDet.setOrgid(session.getOrganisation().getOrgid());
     * loiDet.setUserId(session.getEmployee().getEmpId()); loiDet.setLmoddate(new Date());
     * loiDet.setLoiCharge(MainetConstants.Common_Constant.YES); loiDet.setLoiPaytype(payType); loiDetails.add(loiDet); ammount =
     * ammount + entry.getValue(); setTotal(ammount); } } getEntity().setLgIpMac(Utility.getMacAddress());
     * getEntity().setLoiServiceId(serviceId); getEntity().setOrgid(session.getOrganisation().getOrgid());
     * getEntity().setUserId(session.getEmployee().getEmpId()); getEntity().setLoiDate(new Date()); getEntity().setLmoddate(new
     * Date()); getEntity().setLoiPaid(MainetConstants.Common_Constant.NO); getEntity().setLoiStatus(MainetConstants.FlagA); final
     * Calendar calendar = Calendar.getInstance(); getEntity().setLoiYear(calendar.get(Calendar.YEAR));
     * getEntity().setLoiRefId(applicationId); getEntity().setLoiAmount(BigDecimal.valueOf(getTotal())); status =
     * iTbLoiMasService.saveLoiDetails(entity, loiDetails, null); setLoiId(entity.getLoiNo()); return status; }
     */
    /*
     * public boolean plumberUpdateAction() { WorkflowTaskAction wfAction = this.getWorkflowActionDto(); UserSession userSession =
     * UserSession.getCurrent(); Long empId = userSession.getEmployee().getEmpId(); String empName =
     * userSession.getEmployee().getEmpname(); wfAction.setCreatedBy(empId); wfAction.setEmpName(empName);
     * wfAction.setCreatedDate(new Date()); wfAction.setDateOfAction(new Date());
     * wfAction.setIsFinalApproval(MainetConstants.FAILED); wfAction.setIsObjectionAppealApplicable(MainetConstants.FAILED);
     * wfAction.setEmpId(empId); wfAction.setOrgId(userSession.getOrganisation().getOrgid()); //
     * plumberLicenseService.executeWfAction(wfAction); return plumberLicenseService.executeWfAction(wfAction,
     * this.getEventName()); }
     */

    /*
     * public List<Object[]> getRrceiptDetails() { List<Object[]> receiptMas = plumberLicenseService.getReceiptDetails(plumDto);
     * return receiptMas; }
     */
    public PlumberLicenseRequestDTO getPlumDto() {
        return plumDto;
    }

    public void setPlumDto(PlumberLicenseRequestDTO plumDto) {
        this.plumDto = plumDto;
    }

    public String getCheckListNCharges() {
        return checkListNCharges;
    }

    public void setCheckListNCharges(String checkListNCharges) {
        this.checkListNCharges = checkListNCharges;
    }

    public List<DocumentDetailsVO> getCheckList() {
        return checkList;
    }

    public void setCheckList(List<DocumentDetailsVO> checkList) {
        this.checkList = checkList;
    }

    public String getIsFree() {
        return isFree;
    }

    public void setIsFree(String isFree) {
        this.isFree = isFree;
    }

    public Map<Long, Double> getChargesMap() {
        return chargesMap;
    }

    public void setChargesMap(Map<Long, Double> chargesMap) {
        this.chargesMap = chargesMap;
    }

    public double getAmountToPay() {
        return amountToPay;
    }

    public void setAmountToPay(double amountToPay) {
        this.amountToPay = amountToPay;
    }

    public List<CFCAttachment> getDocumentList() {
        return documentList;
    }

    public void setDocumentList(List<CFCAttachment> documentList) {
        this.documentList = documentList;
    }

    public Long getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }

    public ApplicantDetailDTO getApplicantDetailDto() {
        return applicantDetailDto;
    }

    public void setApplicantDetailDto(ApplicantDetailDTO applicantDetailDto) {
        this.applicantDetailDto = applicantDetailDto;
    }

    public Long getPlumberId() {
        return plumberId;
    }

    public void setPlumberId(Long plumberId) {
        this.plumberId = plumberId;
    }

    public String getFileDownLoadPath() {
        return fileDownLoadPath;
    }

    public void setFileDownLoadPath(String fileDownLoadPath) {
        this.fileDownLoadPath = fileDownLoadPath;
    }

    public List<PlumberQualificationDTO> getPlumberQualificationDTOList() {
        return plumberQualificationDTOList;
    }

    public void setPlumberQualificationDTOList(List<PlumberQualificationDTO> plumberQualificationDTOList) {
        this.plumberQualificationDTOList = plumberQualificationDTOList;
    }

    public boolean isScrutinyApplicable() {
        return scrutinyApplicable;
    }

    public void setScrutinyApplicable(boolean scrutinyApplicable) {
        this.scrutinyApplicable = scrutinyApplicable;
    }

    public boolean isLastProcess() {
        return lastProcess;
    }

    public void setLastProcess(boolean lastProcess) {
        this.lastProcess = lastProcess;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getLoiId() {
        return loiId;
    }

    public void setLoiId(String loiId) {
        this.loiId = loiId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public boolean isServiceFlag() {
        return serviceFlag;
    }

    public void setServiceFlag(boolean serviceFlag) {
        this.serviceFlag = serviceFlag;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

	public boolean isDefaulter() {
		return isDefaulter;
	}

	public void setDefaulter(boolean isDefaulter) {
		this.isDefaulter = isDefaulter;
	}

	public PortalService getServiceMaster() {
		return serviceMaster;
	}

	public void setServiceMaster(PortalService serviceMaster) {
		this.serviceMaster = serviceMaster;
	}
	

}
