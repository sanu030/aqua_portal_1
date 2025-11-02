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

@Primary
@Service
public class NewConsultantPlumbingLicenseServiceImpl implements NewConsultantPlumbingLicenseService {
	
	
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

}
