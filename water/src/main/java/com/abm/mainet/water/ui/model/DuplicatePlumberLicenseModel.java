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
import com.abm.mainet.common.dto.CheckListModel;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.service.ICommonBRMSService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.integration.ws.dto.WSRequestDTO;
import com.abm.mainet.integration.ws.dto.WSResponseDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;

import org.springframework.context.annotation.Primary;

@Primary @Component
@Scope("session")
public class DuplicatePlumberLicenseModel extends AbstractFormModel implements Serializable {

	private static final long serialVersionUID = 7066690001782939196L;




	@Autowired
	private transient IPortalServiceMasterService PortalServiceMasterService;
	
    @Autowired
    private ICommonBRMSService iCommonBRMSService;

	private PlumberLicenseRequestDTO plumDto = new PlumberLicenseRequestDTO();

	private String serviceName;

	private Long applicationId;

	private Long plumberId;

	private String fileDownLoadPath;

	private String appovalStatus;

	private String eventName;

	private boolean hideRejection;

	private boolean loiStatus;

	private Double totalAmount;
	
	private String checkListNCharges;
	  
	private List<DocumentDetailsVO> checkList;

	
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
        else {
                throw new FrameworkException(
                        "Problem while checking Application level charges and Checklist applicable or not.");
            }
        } else {
            throw new FrameworkException(
                    "Problem while checking Application level charges and Checklist applicable or not.");
        }
    }
	
    public List<DocumentDetailsVO> setFileUploadMethod(
            final List<DocumentDetailsVO> docs) {
        final Map<Long, String> listOfString = new HashMap<>();
        final Map<Long, String> fileName = new HashMap<>();
        if ((FileUploadUtility.getCurrent().getFileMap() != null)
                && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
          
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
                final long count = d.getDocumentSerialNo()-1;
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

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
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

	public String getFileDownLoadPath() {
		return fileDownLoadPath;
	}

	public void setFileDownLoadPath(String fileDownLoadPath) {
		this.fileDownLoadPath = fileDownLoadPath;
	}

	public String getAppovalStatus() {
		return appovalStatus;
	}

	public void setAppovalStatus(String appovalStatus) {
		this.appovalStatus = appovalStatus;
	}

	public String getEventName() {
		return eventName;
	}

	public void setEventName(String eventName) {
		this.eventName = eventName;
	}

	public boolean isHideRejection() {
		return hideRejection;
	}

	public void setHideRejection(boolean hideRejection) {
		this.hideRejection = hideRejection;
	}

	public boolean isLoiStatus() {
		return loiStatus;
	}

	public void setLoiStatus(boolean loiStatus) {
		this.loiStatus = loiStatus;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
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

}
