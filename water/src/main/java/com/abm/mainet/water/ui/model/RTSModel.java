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
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.CheckListModel;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.service.ICommonBRMSService;
import com.abm.mainet.common.service.IFileUploadService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.integration.ws.dto.WSRequestDTO;
import com.abm.mainet.integration.ws.dto.WSResponseDTO;
import com.abm.mainet.water.dto.RTSCommonDTO;
import com.abm.mainet.water.dto.RTSRequestDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.service.RTSService;

@Component
@Scope("session")
public class RTSModel extends AbstractFormModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Autowired
    private ICommonBRMSService iCommonBRMSService;
	
	@Autowired
    IFileUploadService fileUploadService;
	
	
	@Autowired
	RTSService rtsService;

	private TbWtCsmrInfoDTO csmrInfo = new TbWtCsmrInfoDTO();

	private RTSCommonDTO rtsDto = new RTSCommonDTO();

	private RTSRequestDTO requestRTSDto = new RTSRequestDTO();

	private List<String> remarkList = new ArrayList<>();

	private List<String> desgnNameList = new ArrayList<>();	

    private List<DocumentDetailsVO> checkList = new ArrayList<>();
    
 
    private Long locationId;
    
    private List<LookUp> location = null;
    
    private String checkListNCharges;
    
    private PortalService serviceMaster = null;
    
    
   
    
    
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

	
    
    public boolean saveForm() {
        
        fileUploadService.validateUpload(getBindingResult());
        if (hasValidationErrors()) {
            return false;
        }
        
        UserSession session = UserSession.getCurrent();
        final Long empId = session.getEmployee().getEmpId();
        final String macAddress = session.getEmployee().getEmppiservername();
        final Long orgId = session.getOrganisation().getOrgid();
        
        getRequestRTSDto().getRtsDto().setOrgId(orgId); 
        getRequestRTSDto().getRtsDto().setCreatedBy(empId);
        getRequestRTSDto().getRtsDto().setCreatedDate(new Date());
        getRequestRTSDto().getRtsDto().setIsDeleted(MainetConstants.FlagN);
        getRequestRTSDto().getRtsDto().setLgIpMac(macAddress);
        getRequestRTSDto().getRtsDto().setServiceId(getRequestRTSDto().getServiceId());
        getRequestRTSDto().setEmpId(empId);
        getRequestRTSDto().setUserId(empId);
        
        if (null != getTenant()) {
        	getRequestRTSDto().setTenant(getTenant());
		}
       /* final PortalService portalServiceMaster = iPortalServiceMasterService.getService(getPlumDto().getServiceId(),
                UserSession.getCurrent().getOrganisation().getOrgid());*/
        // PlumberLicenseResponseDTO requestDTO = new PlumberLicenseResponseDTO();
        /*
         * final Long deptId = departmentService.getDepartmentIdByDeptCode( MainetConstants.DeptCode.WATER,
         * MainetConstants.STATUS.ACTIVE);
         */
        /*getPlumDto().setDeptId(portalServiceMaster.getPsmDpDeptid());
        getPlumDto().setLangId(Long.valueOf(getUserSession().getLanguageId()));
        getPlumDto().setUserId(getUserSession().getEmployee().getEmpId());*/
        

        try {
            List<DocumentDetailsVO> docs = getCheckList();
            docs = setFileUploadMethod(docs);
            
              getRequestRTSDto().setDocumentList(docs);
         
            setRequestRTSDto(rtsService.saveChangeInUseApplication(getRequestRTSDto()));
            if(null != getRequestRTSDto().getRtsDto().getApplicationId() && null != getRequestRTSDto().getTenant()) {
    			rtsService.aapaleSarakarPortalEntry(String.valueOf(getRequestRTSDto().getRtsDto().getApplicationId()), getRequestRTSDto().getTenant(), String.valueOf(getServiceMaster().getSlaDays()));    	   
    		 }
            setSuccessMessage("Your action saved successfully . your application no is : "
    				+ getRequestRTSDto().getRtsDto().getApplicationId());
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
    

	public TbWtCsmrInfoDTO getCsmrInfo() {
		return csmrInfo;
	}

	public RTSCommonDTO getRtsDto() {
		return rtsDto;
	}

	public RTSRequestDTO getRequestRTSDto() {
		return requestRTSDto;
	}

	public void setCsmrInfo(TbWtCsmrInfoDTO csmrInfo) {
		this.csmrInfo = csmrInfo;
	}

	public void setRtsDto(RTSCommonDTO rtsDto) {
		this.rtsDto = rtsDto;
	}

	public void setRequestRTSDto(RTSRequestDTO requestRTSDto) {
		this.requestRTSDto = requestRTSDto;
	}

	public List<String> getRemarkList() {
		return remarkList;
	}

	public List<String> getDesgnNameList() {
		return desgnNameList;
	}

	public void setRemarkList(List<String> remarkList) {
		this.remarkList = remarkList;
	}

	public void setDesgnNameList(List<String> desgnNameList) {
		this.desgnNameList = desgnNameList;
	}

	public List<DocumentDetailsVO> getCheckList() {
		return checkList;
	}

	public void setCheckList(List<DocumentDetailsVO> checkList) {
		this.checkList = checkList;
	}

	

	public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

	public List<LookUp> getLocation() {
		return location;
	}

	public void setLocation(List<LookUp> location) {
		this.location = location;
	}

	public String getCheckListNCharges() {
		return checkListNCharges;
	}

	public void setCheckListNCharges(String checkListNCharges) {
		this.checkListNCharges = checkListNCharges;
	}

	public PortalService getServiceMaster() {
		return serviceMaster;
	}

	public void setServiceMaster(PortalService serviceMaster) {
		this.serviceMaster = serviceMaster;
	}


}
