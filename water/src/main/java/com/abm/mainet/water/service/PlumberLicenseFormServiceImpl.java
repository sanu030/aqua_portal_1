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
import org.springframework.stereotype.Service;
import org.springframework.web.util.DefaultUriTemplateHandler;

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.PlumberLicenseResponseDTO;

import org.springframework.context.annotation.Primary;

@Primary @Service
public class PlumberLicenseFormServiceImpl implements IPlumberLicenseFormService {

    @SuppressWarnings("unchecked")
    @Override
    public PlumberLicenseResponseDTO saveOrUpdatePlumberLicense(final PlumberLicenseRequestDTO requestDTO)
            throws JsonParseException, JsonMappingException, IOException {
        final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(requestDTO,
                        ServiceEndpoints.ServiceCallURI.PLUMBER_LICENSE_SAVE);
        final String response = new JSONObject(responseVo).toString();
        return new ObjectMapper()
                .readValue(response, PlumberLicenseResponseDTO.class);

    }
    
    @Override
    public PlumberLicenseResponseDTO saveOrUpdateConsultantLicense(final PlumberLicenseRequestDTO requestDTO)
            throws JsonParseException, JsonMappingException, IOException {
        final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(requestDTO,
                        ServiceEndpoints.ServiceCallURI.CONSULTANT_LICENSE_SAVE);
        final String response = new JSONObject(responseVo).toString();
        return new ObjectMapper()
                .readValue(response, PlumberLicenseResponseDTO.class);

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

        LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(orgId, uri.toString());

        final String response = new JSONObject(responseVo).toString();

        return new ObjectMapper().readValue(response, PlumberLicenseRequestDTO.class);
    }

    @Override
    public PlumberLicenseResponseDTO saveOrUpdatePlumberRenewalLicense(PlumberLicenseRequestDTO requestDTO)
            throws JsonParseException, JsonMappingException, IOException {
        // TODO Auto-generated method stub
        final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(requestDTO,
                        ServiceEndpoints.ServiceCallURI.PLUMBER_LICENSE_RENEWAL_SAVE);
        final String response = new JSONObject(responseVo).toString();
        return new ObjectMapper()
                .readValue(response, PlumberLicenseResponseDTO.class);

    }

	@Override
	public PlumberLicenseResponseDTO saveOrUpdateDuplicatePlumberLicense(PlumberLicenseRequestDTO requestDTO)
			throws JsonParseException, JsonMappingException, IOException {
		 final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
	                .callRestTemplateClient(requestDTO,
	                        ServiceEndpoints.ServiceCallURI.DUPLICATE_PLUMBER_SAVE);
	        final String response = new JSONObject(responseVo).toString();
	        return new ObjectMapper()
	                .readValue(response, PlumberLicenseResponseDTO.class);
	}

	@Override
	public PlumberLicenseRequestDTO getPlumberDetailsByReferanceNumber(String refNo, Long orgId)
			throws JsonParseException, JsonMappingException, IOException {
		  Map<String, String> requestParam = new HashMap<>();
	        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
	        dd.setParsePath(true);
	        requestParam.put("refNo", refNo);
	        requestParam.put("orgId", String.valueOf(orgId));
	        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.PLUMBER_DETAIL_BY_REFNUM, requestParam);

	        LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
	                .callRestTemplateClient(orgId, uri.toString());

	        final String response = new JSONObject(responseVo).toString();

	        return new ObjectMapper().readValue(response, PlumberLicenseRequestDTO.class);
	}

	@Override
	public PlumberLicenseRequestDTO getUndertakingForm(PlumberLicenseRequestDTO requestDto) throws JsonParseException, JsonMappingException, IOException {
		 final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
	                .callRestTemplateClient(requestDto,
	                        ServiceEndpoints.ServiceCallURI.DOWNLOAD_UNDERTAKING_FORM);
	        final String response = new JSONObject(responseVo).toString();
	        return new ObjectMapper()
	                .readValue(response, PlumberLicenseRequestDTO.class);
	}

}
