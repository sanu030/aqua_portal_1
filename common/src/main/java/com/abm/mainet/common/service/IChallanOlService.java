package com.abm.mainet.common.service;

import java.io.IOException;

import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;

public interface IChallanOlService {
	ChallanDetailsDTO getChallanDetails(CommonChallanDTO offlineDto) throws JsonParseException, JsonMappingException, IOException;
}
