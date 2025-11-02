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

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;

import com.abm.mainet.integration.ws.JersyCall;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Primary @Service
public class ReceivableDemandEntryServiceImpl implements IReceivableDemandEntryService {

	@SuppressWarnings("unchecked")
	@Override
	public List<ReceivableDemandEntryDTO> getBillInfoListByBillNoOrRefNo(String billNo, String refNumber, int dueDates,
			Long orgId)  throws JsonParseException, JsonMappingException, IOException{
			        
	        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
	        Map<String, String> requestParam = new HashMap<>();
	        if(billNo==null || billNo.equals("")) {
	        	billNo="X";
	        }
	        if(refNumber==null || refNumber.equals("")) {
	        	refNumber="X";
	        }
	        requestParam.put("billNo", billNo);
	        requestParam.put("orgId", orgId.toString());
	        requestParam.put("refNumber", refNumber);
	        requestParam.put("dueDates", String.valueOf(dueDates));
	        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.FETCH_SUPPLEMENTARY_BILL_LIST, requestParam);
	        final List<LinkedHashMap<Long, Object>> requestList = (List<LinkedHashMap<Long, Object>>) JersyCall
	        		.callRestTemplateClient(orgId, uri.toString());

	        List<ReceivableDemandEntryDTO> billMasList = new ArrayList<>();
		if (requestList != null && !requestList.isEmpty()) {
			requestList.forEach(obj -> {

				final String d = new JSONObject(obj).toString();
				try {
					final ReceivableDemandEntryDTO billMas = new ObjectMapper().readValue(d, ReceivableDemandEntryDTO.class);
					billMasList.add(billMas);

				} catch (final Exception e) {
					throw new RuntimeException(e);
				}
			});
		}
	        return billMasList;	        
	       
	}
	
}
