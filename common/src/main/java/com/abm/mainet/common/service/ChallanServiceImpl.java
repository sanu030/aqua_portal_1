package com.abm.mainet.common.service;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.util.DefaultUriTemplateHandler;

import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.integration.ws.JersyCall;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Primary @Service
public class ChallanServiceImpl implements IChallanOlService{
	
	private static final String EXCEPTION_WHILE_CREATING_CHALLNA_SERVICE_ID = "Exception while creating challan for service id:";

	@SuppressWarnings("unchecked")
	@Override
	public ChallanDetailsDTO getChallanDetails(CommonChallanDTO offlineDto) throws JsonParseException, JsonMappingException, IOException{
		LinkedHashMap<Long, Object> responseChallan = null;

        responseChallan = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(offlineDto,
        		ServiceEndpoints.ServiceCallURI.FETCH_CHALLAN);
        final String data = new JSONObject(responseChallan).toString();
        ChallanDetailsDTO response = null;
        try {
            response = new ObjectMapper().readValue(data, ChallanDetailsDTO.class);
        } catch (final Exception e) {
            throw new FrameworkException(EXCEPTION_WHILE_CREATING_CHALLNA_SERVICE_ID + offlineDto.getServiceId(), e);
        }
        return response;
		
		
		
		/*
		 DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
	        Map<String, String> requestParam = new HashMap<>();
	        requestParam.put("orgId", orgId.toString());
	        requestParam.put("appId", applicationId);
	        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.FETCH_CHALLAN, requestParam);
	        final List<LinkedHashMap<Long, Object>> requestList = (List<LinkedHashMap<Long, Object>>) JersyCall
	        		.callRestTemplateClient(orgId, uri.toString());

	        List<ChallanDetailsDTO> challanList = new ArrayList<>();
	        requestList.forEach(obj -> {

	            final String d = new JSONObject(obj).toString();
	            try {
	                final ChallanDetailsDTO challan = new ObjectMapper().readValue(d, ChallanDetailsDTO.class);
	                challanList.add(challan);

	            } catch (final Exception e) {
	                throw new RuntimeException(e);
	            }
	        });
	       return challanList.get(0);*/
	        
	
	}

}
