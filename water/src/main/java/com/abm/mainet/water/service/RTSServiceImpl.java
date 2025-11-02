package com.abm.mainet.water.service;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.EncryptionAndDecryptionAapleSarkar;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.water.dto.EKYCUpdateDTO;
import com.abm.mainet.water.dto.RTSRequestDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class RTSServiceImpl implements RTSService {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static Logger log = Logger.getLogger(RTSServiceImpl.class);

	@SuppressWarnings("unchecked")
	@Override
	@Transactional(readOnly = true)
	public RTSRequestDTO getCcnDetailsByCsCcn(RTSRequestDTO requestDto) {
		RTSRequestDTO outPutObject = new RTSRequestDTO();
		final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
				.callRestTemplateClient(requestDto, ServiceEndpoints.ServiceCallURI.GET_CCN_DETAILS_FOR_RTS);
		final String d = new JSONObject(responseVo).toString();
		try {
			outPutObject = new ObjectMapper().readValue(d, RTSRequestDTO.class);
		} catch (final IOException e) {
			throw new FrameworkException("Error while casting response to NewWaterConnectionResponseDTO", e);
		}
		return outPutObject;
	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public RTSRequestDTO savePrepareWaterBillApplication(RTSRequestDTO requestDTO) {
		RTSRequestDTO outPutObject = new RTSRequestDTO();
		final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(
				requestDTO, ServiceEndpoints.ServiceCallURI.SAVE_PREPARE_WATER_BILL_APPLICATION);
		final String d = new JSONObject(responseVo).toString();
		try {
			outPutObject = new ObjectMapper().readValue(d, RTSRequestDTO.class);
		} catch (final IOException e) {
			throw new FrameworkException("Error while casting response to NewWaterConnectionResponseDTO", e);
		}
		return outPutObject;
	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public RTSRequestDTO saveComaplaintWaterPressureApplication(RTSRequestDTO requestDTO) {
		RTSRequestDTO outPutObject = new RTSRequestDTO();
		final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(
				requestDTO, ServiceEndpoints.ServiceCallURI.SAVE_COMAPLAINT_WATER_PRESSURE_APPLICATION);
		final String d = new JSONObject(responseVo).toString();
		try {
			outPutObject = new ObjectMapper().readValue(d, RTSRequestDTO.class);
		} catch (final IOException e) {
			throw new FrameworkException("Error while casting response to NewWaterConnectionResponseDTO", e);
		}
		return outPutObject;
	}

	@SuppressWarnings({ "unchecked", "unlikely-arg-type" })
	@Override
	@Transactional(readOnly = true)
	public String validateSACNumber(String sacNo) {
		String response = null;
		ApplicationSession session = ApplicationSession.getInstance();
		JSONObject jo = new JSONObject();
		Map<String, String> request = new HashMap<>(3);
		request.put("ptprhPacno", sacNo);
		request.put("isThirdParty", "Y");// To skip KYC validation at mcgm side
		request.put("vendor", session.getMessage("aqua.sacNo.vendor"));
		request.put("apiKey", session.getMessage("aqua.sacNo.apiKey"));
		jo.put("fetchRequest", request);
		Map<String, Object> header = new HashMap<>(3);
		header.put("version", "1.0");
		header.put("ts", new Date());
		header.put("txn", "100");
		header.put("lang", "en");
		header.put("orgId", "1");
		header.put("oprId", "1");
		header.put("isPortal", "Y");
		Map<String, String> device = new HashMap<>(3);
		device.put("os", "windows");
		device.put("osVersion", "windows-7");
		device.put("deviceType", "B");
		device.put("publicIp", session.getMessage("aqua.sacNo.publicIp"));
		device.put("browser", "RestClient");
		device.put("appVersion", "1.0");
		header.put("deviceInfo", device);
		jo.put("requestHeader", header);

		HttpEntity<String> requestEntity = null;
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		URI serverURI = null;
		try {
			serverURI = new URI(session.getMessage("AQUA_SAC_NO_VALIDATION_URL"));
		} catch (URISyntaxException e) {
			log.error("No URL Found For :" + "AQUA_SAC_NO_VALIDATION_URL");
		}
		RestTemplate restTemplate = new RestTemplate();
		requestEntity = new HttpEntity<>(jo.toString(), headers);
		ResponseEntity<?> responseEntity = restTemplate.exchange(serverURI, HttpMethod.POST, requestEntity,
				Object.class);
		final LinkedHashMap<Long, Object> responseMap = (LinkedHashMap<Long, Object>) responseEntity.getBody();
		LinkedHashMap<Long, Object> obj = (LinkedHashMap<Long, Object>) responseMap.get("responseHeader");
		String responseStatus = obj.get("statusMsg").toString();
		if (responseStatus.equals(MainetConstants.FlagS)) {
			response = responseStatus;
		} else {
			response = session.getMessage("aqua.sacNo.ward.notExist");
		}

		return response;

	}

	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public RTSRequestDTO saveChangeOwnershipApplication(RTSRequestDTO requestDTO) {
		RTSRequestDTO outPutObject = new RTSRequestDTO();
		final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(
				requestDTO, ServiceEndpoints.ServiceCallURI.SAVE_CHANGE_OF_OWNERSHIP_APPLICATION);
		final String d = new JSONObject(responseVo).toString();
		try {
			outPutObject = new ObjectMapper().readValue(d, RTSRequestDTO.class);
		} catch (final IOException e) {
			throw new FrameworkException("Error while casting response to NewWaterConnectionResponseDTO", e);
		}
		return outPutObject;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	@Transactional
	public RTSRequestDTO saveChangeInUseApplication(RTSRequestDTO requestDTO) {
		RTSRequestDTO outPutObject = new RTSRequestDTO();
		final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(
				requestDTO, ServiceEndpoints.ServiceCallURI.SAVE_CHANGE_IN_USE_APPLICATION);
		final String d = new JSONObject(responseVo).toString();
		try {
			outPutObject = new ObjectMapper().readValue(d, RTSRequestDTO.class);
		} catch (final IOException e) {
			throw new FrameworkException("Error while casting response to NewWaterConnectionResponseDTO", e);
		}
		return outPutObject;
	}

	@Override
	@Transactional(readOnly=true)
	public EKYCUpdateDTO getCcnDetailsByCccn(EKYCUpdateDTO eKycDto) {
		EKYCUpdateDTO outPutObject = new EKYCUpdateDTO();
		final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
				.callRestTemplateClient(eKycDto, ServiceEndpoints.ServiceCallURI.GET_CCN_DETAILS_FOR_EKYC);
		final String d = new JSONObject(responseVo).toString();
		try {
			outPutObject = new ObjectMapper().readValue(d, EKYCUpdateDTO.class);
		} catch (final IOException e) {
			throw new FrameworkException("Error while casting response to EKYCUpdateDTO", e);
		}
		return outPutObject;
	}

	@Override
	@Transactional
	public EKYCUpdateDTO saveEkycRequest(EKYCUpdateDTO eKycDto) {
		EKYCUpdateDTO outPutObject = new EKYCUpdateDTO();
		final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(
				eKycDto, ServiceEndpoints.ServiceCallURI.SAVE_EKYC_UPDATE_APPLICATION);
		final String d = new JSONObject(responseVo).toString();
		try {
			outPutObject = new ObjectMapper().readValue(d, EKYCUpdateDTO.class);
		} catch (final IOException e) {
			throw new FrameworkException("Error while casting response to EKYCUpdateDTO", e);
		}
		return outPutObject;
	}
	
	private String calculateFutureDate(String days) {
		int ServiceDays = Integer.parseInt(days);
		LocalDate currentDate = LocalDate.now();
		LocalDate futureDate = currentDate.plusDays(ServiceDays);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(MainetConstants.FORMAT_YYYYMMDD);
		return futureDate.format(formatter);
	}
	
	@Override
    public void aapaleSarakarPortalEntry(String appid,String tenant, String slaDays) {

		try {
			log.error("Aaple Sarkar: " + tenant + "ApplicationId:" + appid);
			String request= tenant;
			
			log.error("Before Updating Status: " + request);
			
			String replace = request.replace("appId", appid);			
			String replace1= replace.replace("appStatus", MainetConstants.Common_Constant.NUMBER.THREE);			
			String replace2= replace1.replace("remark", "Dept Scrutiny");			
			String replace3 = replace2.replace("365", slaDays);
			String serviceDate = calculateFutureDate(slaDays);
			String replace4 = replace3.replace("SD", serviceDate);
			
			log.error("Final Request: " + replace4);

			EncryptionAndDecryptionAapleSarkar encryptDecrypt = new EncryptionAndDecryptionAapleSarkar();			
			encryptDecrypt.getUpdateStatus(replace4);
		} catch (Exception e) {
			log.error("Issue occure at the time of aapaleSarakarPortalEntry :" + e);
		}
		
	}
	 
}
