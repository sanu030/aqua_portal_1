package com.abm.mainet.water.service;

import java.io.IOException;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.util.DefaultUriTemplateHandler;

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;

@Primary
@Service
public class ConsultantLicenseRenewalServiceImpl implements ConsultantLicenseRenewalService {

	@SuppressWarnings("unchecked")
	@Override
	public PlumberLicenseResponseDTO saveOrUpdatePlumberLicense(final PlumberLicenseRequestDTO requestDTO)
			throws JsonParseException, JsonMappingException, IOException {
		final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
				.callRestTemplateClient(requestDTO, ServiceEndpoints.ServiceCallURI.CONSULTANT_LICENSE_RENEWAL_SAVE);
		final String response = new JSONObject(responseVo).toString();
		return new ObjectMapper().readValue(response, PlumberLicenseResponseDTO.class);

	}

	@Override
	public PlumberLicenseRequestDTO getPlumberDetailsByLicenseNumber(Long orgId, String licNo)
			throws JsonParseException, JsonMappingException, IOException {

		Map<String, String> requestParam = new HashMap<>();
		DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
		dd.setParsePath(true);
		requestParam.put("orgId", String.valueOf(orgId));
		requestParam.put("licenseNumber", String.valueOf(licNo));
		URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.GET_PLUMBER_LICENSE_DETAILS, requestParam);

		LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(orgId,
				uri.toString());

		final String response = new JSONObject(responseVo).toString();

		return new ObjectMapper().readValue(response, PlumberLicenseRequestDTO.class);
	}

	
	@Override
	public PlumberLicenseRequestDTO getConsultantPlumberDetailsByLicenseNumber(Long orgId, String licNo)
			throws JsonParseException, JsonMappingException, IOException {

		Map<String, String> requestParam = new HashMap<>();
		DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
		dd.setParsePath(true);
		requestParam.put("orgId", String.valueOf(orgId));
		requestParam.put("licenseNumber", String.valueOf(licNo));
		URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.GET_CONSULTANT_PLUMBER_LICENSE_DETAILS, requestParam);

		LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(orgId,
				uri.toString());

		final String response = new JSONObject(responseVo).toString();

		return new ObjectMapper().readValue(response, PlumberLicenseRequestDTO.class);
	}
	
	@Override
    public PlumberLicenseResponseDTO saveOrUpdatePlumberRenewalLicense(PlumberLicenseRequestDTO requestDTO)
            throws JsonParseException, JsonMappingException, IOException {
        // TODO Auto-generated method stub
        final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(requestDTO,
                        ServiceEndpoints.ServiceCallURI.CONSULTANT_LICENSE_RENEWAL_SAVEORUPDATE);
        final String response = new JSONObject(responseVo).toString();
        return new ObjectMapper()
                .readValue(response, PlumberLicenseResponseDTO.class);

    }
}
