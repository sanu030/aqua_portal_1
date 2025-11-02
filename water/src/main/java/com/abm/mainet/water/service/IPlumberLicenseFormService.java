package com.abm.mainet.water.service;

import java.io.IOException;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;

import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;

public interface IPlumberLicenseFormService {

    PlumberLicenseResponseDTO saveOrUpdatePlumberLicense(PlumberLicenseRequestDTO requestDTO)
            throws JsonParseException, JsonMappingException, IOException;

    PlumberLicenseRequestDTO getPlumberDetailsByLicenseNumber(Long orgId, String licNo) throws JsonParseException,
            JsonMappingException, IOException;

    PlumberLicenseResponseDTO saveOrUpdatePlumberRenewalLicense(PlumberLicenseRequestDTO requestDTO)
            throws JsonParseException, JsonMappingException, IOException;
    
    PlumberLicenseResponseDTO saveOrUpdateDuplicatePlumberLicense(PlumberLicenseRequestDTO requestDTO)
            throws JsonParseException, JsonMappingException, IOException;
    
    PlumberLicenseRequestDTO getPlumberDetailsByReferanceNumber(String refNo, Long orgId) throws JsonParseException,
    JsonMappingException, IOException;
    PlumberLicenseRequestDTO getUndertakingForm(PlumberLicenseRequestDTO requestDto)throws JsonParseException,
    JsonMappingException, IOException;

	PlumberLicenseResponseDTO saveOrUpdateConsultantLicense(PlumberLicenseRequestDTO requestDTO)
			throws JsonParseException, JsonMappingException, IOException; 

}
