package com.abm.mainet.water.ui.model;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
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
import com.abm.mainet.water.dto.WaterRateMaster;
import com.abm.mainet.water.service.IPlumberLicenseFormService;
import com.abm.mainet.water.service.IWaterBRMSService;

/**
 * @author dipesh.mapare
 *
 */
@Primary
@Component
@Scope("session")
public class NewConsultantPlumbingLicenseModel extends AbstractFormModel implements Serializable {
	private static final long serialVersionUID = 323258174303895439L;

	
	
	@Autowired
    IFileUploadService fileUploadService;
	
	@Autowired
    private IPortalServiceMasterService iPortalServiceMasterService;
	
	 @Autowired
	 private IPlumberLicenseFormService iPlumberLicenseFormService;
	 
	 @Autowired
    private ICommonBRMSService iCommonBRMSService;
	 
		
		
     @Autowired
     private IWaterBRMSService checklistAndChargeService;
	 
	private PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();


	private PlumberLicenseRequestDTO plumberLicenseReqDTO;

	private List<CFCAttachment> documentList = null;

	private List<PlumberQualificationDTO> plumberQualificationDTOList = new ArrayList<>();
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
	
	
	/**
	 * This method is used for set common field
	 */
	private void setUpdateFields(final PlumberLicenseRequestDTO plumberDTO) {
		final UserSession session = UserSession.getCurrent();
		plumberDTO.setUserId(session.getEmployee().getEmpId());
		plumberDTO.setLangId((long) session.getLanguageId());
		plumberDTO.setOrgId(session.getOrganisation().getOrgid());
		plumberDTO.setLgIpMac(session.getEmployee().getEmppiservername());
	}
	
	

    public void findConsultantApplicableCheckListAndCharges(final long serviceId, final long orgId,final String serviceCode) {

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


    private void populateChargeModel(final WaterRateMaster master1) {
      //  master1.setIsBPL(getApplicantDetailDto().getIsBPL());

        master1.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
        // master1.setRateStartDate(new Date().getTime());
        // master1.setTaxSubCategory(getSubCategoryDesc(master1.getTaxSubCategory(), UserSession.getCurrent().getOrganisation()));
    }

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

	private PlumberLicenseRequestDTO getPlumberLicenseReqDTO() {
		// TODO Auto-generated method stub
		return plumberLicenseReqDTO;
	}

	


	/*private void populateChargeModel(final WaterRateMaster master1) {
		master1.setIsBPL(getApplicantDetailDto().getIsBPL());

		master1.setDeptCode(MainetConstants.DEPT_SHORT_NAME.WATER);
	//	master1.setRateStartDate(new Date().getTime());
		// master1.setTaxSubCategory(getSubCategoryDesc(master1.getTaxSubCategory(),
		// UserSession.getCurrent().getOrganisation()));
	}*/
	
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
	        getPlumDto().setDeptId(portalServiceMaster.getPsmDpDeptid());
	        getPlumDto().setLangId(Long.valueOf(getUserSession().getLanguageId()));
	        getPlumDto().setUserId(getUserSession().getEmployee().getEmpId());
	        this.setSuccessMessage("Application Is Saved Sucessfully");

	        try {
	            List<DocumentDetailsVO> docs = getCheckList();
	            docs = setFileUploadMethod(docs);
	            getPlumDto().setDocumentList(docs);
	            responseDTO = iPlumberLicenseFormService.saveOrUpdateConsultantLicense(getPlumDto());

	        } catch (final Exception e1) {
	            throw new FrameworkException(
	                    "Sorry,Your application for Plumber has not been saved due to some technical problem.", e1);
	        }

	        return true;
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
	                final long count = d.getDocumentSerialNo();
	                if (listOfString.containsKey(count)
	                        && fileName.containsKey(count)) {
	                    d.setDocumentByteCode(listOfString.get(count));
	                    d.setDocumentName(fileName.get(count));
	                }
	            }
	        }
	        return docs;
	    }
	   
	   

	public PlumberLicenseRequestDTO getPlumDto() {
		return plumDto;
	}

	public void setPlumDto(PlumberLicenseRequestDTO plumDto) {
		this.plumDto = plumDto;
	}

	public List<CFCAttachment> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<CFCAttachment> documentList) {
		this.documentList = documentList;
	}

	public List<PlumberQualificationDTO> getPlumberQualificationDTOList() {
		return plumberQualificationDTOList;
	}

	public void setPlumberQualificationDTOList(List<PlumberQualificationDTO> plumberQualificationDTOList) {
		this.plumberQualificationDTOList = plumberQualificationDTOList;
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

	public boolean isLastProcess() {
		return lastProcess;
	}

	public void setLastProcess(boolean lastProcess) {
		this.lastProcess = lastProcess;
	}

	public String getEventName() {
		return eventName;
	}

	public void setEventName(String eventName) {
		this.eventName = eventName;
	}

	public Long getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(Long applicationId) {
		this.applicationId = applicationId;
	}

	public Long getPlumberId() {
		return plumberId;
	}

	public void setPlumberId(Long plumberId) {
		this.plumberId = plumberId;
	}

	public String getLoiId() {
		return loiId;
	}

	public void setLoiId(String loiId) {
		this.loiId = loiId;
	}

	public String getFileDownLoadPath() {
		return fileDownLoadPath;
	}

	public void setFileDownLoadPath(String fileDownLoadPath) {
		this.fileDownLoadPath = fileDownLoadPath;
	}

	public double getAmountToPay() {
		return amountToPay;
	}

	public void setAmountToPay(double amountToPay) {
		this.amountToPay = amountToPay;
	}

	public boolean isScrutinyApplicable() {
		return scrutinyApplicable;
	}

	public void setScrutinyApplicable(boolean scrutinyApplicable) {
		this.scrutinyApplicable = scrutinyApplicable;
	}

	public boolean isServiceFlag() {
		return serviceFlag;
	}

	public void setServiceFlag(boolean serviceFlag) {
		this.serviceFlag = serviceFlag;
	}

	public ApplicantDetailDTO getApplicantDetailDto() {
		return applicantDetailDto;
	}

	public void setApplicantDetailDto(ApplicantDetailDTO applicantDetailDto) {
		this.applicantDetailDto = applicantDetailDto;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public boolean isDefaulter() {
		return isDefaulter;
	}

	public void setDefaulter(boolean isDefaulter) {
		this.isDefaulter = isDefaulter;
	}
	
	

}
