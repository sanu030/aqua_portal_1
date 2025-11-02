package com.abm.mainet.water.service;

import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

import javax.jws.WebService;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;

import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.dto.RequestDTO;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.PlumberDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtAdcrComplianceMasterDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbprintChallanDTO;

@WebService
public interface INewWaterConnectionService extends Serializable {

    NewWaterConnectionResponseDTO saveOrUpdateNewConnection(NewWaterConnectionReqDTO reqDTO);

    void findNoOfDaysCalculation(TbCsmrInfoDTO csmrDto, Organisation organisation);

    TbCsmrInfoDTO getPropertyDetailsByPropertyNumber(NewWaterConnectionReqDTO requestDTO);

    List<PlumberDTO> getListofplumber(Long orgid);

    PlumberLicenseRequestDTO fetchPlumerByPlumberLicense(String plumberName);

    List<LookUp> fillAllActiveLocationByOrgId(Long deptId, Long orgId);

    List<PlumberLicenseRequestDTO> fetchAllVerifiedPlumber();

    String validateSACNumber(String propertyNo, Long locId);
    
    public TbprintChallanDTO getPrintChallan(TbprintChallanDTO requestDto)throws JsonParseException, JsonMappingException, IOException ;

	boolean checkOldApplicationScrutinyFeeStatus(String receiptNo, String idnNumber);
    
    public NewWaterConnectionReqDTO getShowVeiw(Long applicationId ,Long orgId) throws JsonParseException, JsonMappingException, IOException;
    
    RequestDTO getConsumerDetailsByccnId(Long ccnId, Long orgId) throws JsonParseException, JsonMappingException, IOException;
    
    List<Long> getDeptEmployeeListByGmId(Long gmId,Long orgId);

	List<TbWtAdcrComplianceMasterDTO> fetchComplianceMaster();

	String uploadComplianceFormDetails(NewWaterConnectionReqDTO requestDTO);

	List<DocumentDetailsVO> getComplianceFormDetails(Long applicationId, String refId);

	TbWtCsmrInfoDTO getConsumerDetailsByccnNo(String ccnNo, Long orgId)
			throws JsonParseException, JsonMappingException, IOException;

	Map<String, String> getSacNoNAddressOfMyBMCApp(String token);
    
    

}
