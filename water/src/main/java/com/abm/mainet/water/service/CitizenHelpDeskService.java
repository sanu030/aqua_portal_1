package com.abm.mainet.water.service;

import java.io.IOException;
import java.util.List;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.abm.mainet.common.dto.TbBillMas;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.TbduplicateReceiptDTO;

@Primary @Service
public interface CitizenHelpDeskService {

	public List<TbBillMas> getDetailsByConnectionNo(Long orgId, String csCcn) throws JsonParseException,
    JsonMappingException, IOException;
	public List<TbduplicateReceiptDTO> getReceiptDetailsByConnectionNo(Long orgId, String csCcn) throws JsonParseException,
    JsonMappingException, IOException;
	public List<TbduplicateReceiptDTO> getReceiptDetailsByLicno(Long orgId, String licNo,String flag) throws JsonParseException,
    JsonMappingException, IOException;
	
	TbduplicateReceiptDTO getDuplicateBillReceiptReport(TbduplicateReceiptDTO requestDto)
			throws JsonParseException, JsonMappingException, IOException; 
	TbduplicateReceiptDTO getAllDefaultersReport(TbduplicateReceiptDTO requestDto)
			throws JsonParseException, JsonMappingException, IOException;
	TbduplicateReceiptDTO getAllDefaultersWardWiseReport(TbduplicateReceiptDTO requestDto)
			throws JsonParseException, JsonMappingException, IOException;
	TbduplicateReceiptDTO getCosultantDuplicateReceiptReport(TbduplicateReceiptDTO requestDto)
			throws JsonParseException, JsonMappingException, IOException;
	
}
