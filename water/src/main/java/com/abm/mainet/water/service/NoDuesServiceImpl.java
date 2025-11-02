package com.abm.mainet.water.service;

import java.io.IOException;
import java.net.URI;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.util.DefaultUriTemplateHandler;

import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class NoDuesServiceImpl implements NoDuesService {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public NewWaterConnectionResponseDTO saveNoDuesApplicationFormRequest(NoDuesRequestDTO requestDTO) {
		NewWaterConnectionResponseDTO outPutObject = new NewWaterConnectionResponseDTO();
		final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
				.callRestTemplateClient(requestDTO, ServiceEndpoints.ServiceCallURI.NO_DUES_SERVICE_SAVE_URI);
		final String d = new JSONObject(responseVo).toString();
		try {
			outPutObject = new ObjectMapper().readValue(d, NewWaterConnectionResponseDTO.class);
		} catch (final IOException e) {
			throw new FrameworkException("Error while casting response to NewWaterConnectionResponseDTO", e);
		}
		return outPutObject;

	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional(readOnly=true)
	public NoDuesRequestDTO getNoDuesDetailsByApplicationId(String applicationId, Long orgId)
			throws JsonParseException, JsonMappingException, IOException {
		Map<String, String> requestParam = new HashMap<>();
		DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
		dd.setParsePath(true);
		requestParam.put("applicationId", String.valueOf(applicationId));
		requestParam.put("orgId", String.valueOf(orgId));
		URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.NO_DUES_SHOW_VIEW, requestParam);

		LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(orgId,
				uri.toString());
		final String response = new JSONObject(responseVo).toString();
		return new ObjectMapper().readValue(response, NoDuesRequestDTO.class);
	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public String uploadReceipts(NoDuesRequestDTO requestDTO) {
		String response="Fail";
		final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
				.callRestTemplateClient(requestDTO, ServiceEndpoints.ServiceCallURI.NO_DUES_SERVICE_UPLOAD_RECEIPT_URI);
		response = new JSONObject(responseVo).getString("status").toString();
		return response;
	}

}
