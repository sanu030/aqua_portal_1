package com.abm.mainet.water.service;

import java.io.IOException;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;

import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;

public interface ConsultantLicenseRenewalService {

	PlumberLicenseRequestDTO getPlumberDetailsByLicenseNumber(Long orgId, String licNo)
			throws JsonParseException, JsonMappingException, IOException;

	PlumberLicenseResponseDTO saveOrUpdatePlumberLicense(PlumberLicenseRequestDTO requestDTO)
			throws JsonParseException, JsonMappingException, IOException;

	PlumberLicenseResponseDTO saveOrUpdatePlumberRenewalLicense(PlumberLicenseRequestDTO requestDTO)
			throws JsonParseException, JsonMappingException, IOException;

	PlumberLicenseRequestDTO getConsultantPlumberDetailsByLicenseNumber(Long orgId, String licNo)
			throws JsonParseException, JsonMappingException, IOException;

}
