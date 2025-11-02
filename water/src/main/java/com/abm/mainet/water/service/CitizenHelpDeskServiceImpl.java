package com.abm.mainet.water.service;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.util.DefaultUriTemplateHandler;

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.TbBillMas;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.TbduplicateReceiptDTO;

@Primary @Service
public  class CitizenHelpDeskServiceImpl implements CitizenHelpDeskService {
	
	 public List <TbBillMas> getDetailsByConnectionNo(Long orgId, String csCcn) throws JsonParseException,
     JsonMappingException, IOException{
		 DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
	        Map<String, String> requestParam = new HashMap<>();
	        requestParam.put("orgId", String.valueOf(orgId));
	        requestParam.put("csCcn", csCcn);
	        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.CITIZEN_HELP_DESK_DETAILS, requestParam);
	        final List<LinkedHashMap<Long, Object>> requestList = (List<LinkedHashMap<Long, Object>>) JersyCall
	                .callRestTemplateClient(orgId, uri.toString());
	        List<TbBillMas> billMasList = new ArrayList<>();
	        requestList.forEach(obj -> {

	            final String d = new JSONObject(obj).toString();
	            try {
	                final TbBillMas billMas = new ObjectMapper().readValue(d, TbBillMas.class);
	                billMasList.add(billMas);

	            } catch (final Exception e) {
	                throw new RuntimeException(e);
	            }
	        });
	        return billMasList;
	 }
	 public List<TbduplicateReceiptDTO> getReceiptDetailsByConnectionNo(Long orgId, String csCcn) throws JsonParseException,
     JsonMappingException, IOException{
		 DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
	        Map<String, String> requestParam = new HashMap<>();
	        requestParam.put("orgId", String.valueOf(orgId));
	        requestParam.put("csCcn", csCcn);
	        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.CITIZEN_HELP_DESK_RECEIPT_DETAILS, requestParam);
	        final List<LinkedHashMap<Long, Object>> requestList = (List<LinkedHashMap<Long, Object>>) JersyCall
	                .callRestTemplateClient(orgId, uri.toString());
	        List<TbduplicateReceiptDTO> tbReceiptMasList = new ArrayList<>();
	        requestList.forEach(obj -> {

	            final String d = new JSONObject(obj).toString();
	            try {
	                final TbduplicateReceiptDTO duplicateReceipt = new ObjectMapper().readValue(d, TbduplicateReceiptDTO.class);
	                tbReceiptMasList.add(duplicateReceipt);

	            } catch (final Exception e) {
	                throw new RuntimeException(e);
	            }
	        });
	        return tbReceiptMasList;
	 
	 }
	 
	 @Override
		public TbduplicateReceiptDTO getDuplicateBillReceiptReport(TbduplicateReceiptDTO requestDto) throws JsonParseException, JsonMappingException, IOException {
			 final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
		                .callRestTemplateClient(requestDto,
		                        ServiceEndpoints.ServiceCallURI.CITIZEN_HELP_DESK_BILL_RECEIPT_REPORT);
		        final String response = new JSONObject(responseVo).toString();
		        return new ObjectMapper().readValue(response, TbduplicateReceiptDTO.class);
		}	
	 
	 
	 @Override
		public TbduplicateReceiptDTO getCosultantDuplicateReceiptReport(TbduplicateReceiptDTO requestDto) throws JsonParseException, JsonMappingException, IOException {
			 final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
		                .callRestTemplateClient(requestDto,
		                        ServiceEndpoints.ServiceCallURI.CITIZEN_HELP_DESK_CONSULTANT_RECEIPT_REPORT);
		        final String response = new JSONObject(responseVo).toString();
		        return new ObjectMapper().readValue(response, TbduplicateReceiptDTO.class);
		}

	 @Override
		public TbduplicateReceiptDTO getAllDefaultersReport(TbduplicateReceiptDTO requestDto) throws JsonParseException, JsonMappingException, IOException {
			 final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
		                .callRestTemplateClient(requestDto,
		                        ServiceEndpoints.ServiceCallURI.ALL_DEFAULTER_REPORT);
		        final String response = new JSONObject(responseVo).toString();
		        return new ObjectMapper().readValue(response, TbduplicateReceiptDTO.class);
		}	

	 
	 @Override
		public TbduplicateReceiptDTO getAllDefaultersWardWiseReport(TbduplicateReceiptDTO requestDto) throws JsonParseException, JsonMappingException, IOException {
			 final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
		                .callRestTemplateClient(requestDto,
		                        ServiceEndpoints.ServiceCallURI.ALL_DEFAULTER_WARD_WISE_REPORT);
		        final String response = new JSONObject(responseVo).toString();
		        return new ObjectMapper().readValue(response, TbduplicateReceiptDTO.class);
		}	
	 
	 
	 public List<TbduplicateReceiptDTO> getReceiptDetailsByLicno(Long orgId, String licNo,String flag) throws JsonParseException,
     JsonMappingException, IOException{
		 DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
	        Map<String, String> requestParam = new HashMap<>();
	        requestParam.put("orgId", String.valueOf(orgId));
	        requestParam.put("licNo", licNo);
	        requestParam.put("flag", flag);
	        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.CITIZEN_HELP_DESK_CONSULTANT_RECEIPT_DETAILS, requestParam);
	        final List<LinkedHashMap<Long, Object>> requestList = (List<LinkedHashMap<Long, Object>>) JersyCall
	                .callRestTemplateClient(orgId, uri.toString());
	        List<TbduplicateReceiptDTO> tbReceiptMasList = new ArrayList<>();
	        requestList.forEach(obj -> {

	            final String d = new JSONObject(obj).toString();
	            try {
	                final TbduplicateReceiptDTO duplicateReceipt = new ObjectMapper().readValue(d, TbduplicateReceiptDTO.class);
	                tbReceiptMasList.add(duplicateReceipt);

	            } catch (final Exception e) {
	                throw new RuntimeException(e);
	            }
	        });
	        return tbReceiptMasList;
	 
	 }
}
