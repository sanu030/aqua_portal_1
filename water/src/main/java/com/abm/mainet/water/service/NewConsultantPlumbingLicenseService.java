package com.abm.mainet.water.service;

import java.io.IOException;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;

import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;

public interface NewConsultantPlumbingLicenseService {
	
	 PlumberLicenseRequestDTO getPlumberDetailsByLicenseNumber(Long orgId, String licNo) throws JsonParseException,
     JsonMappingException, IOException;

}
