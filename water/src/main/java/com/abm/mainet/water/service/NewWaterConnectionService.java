package com.abm.mainet.water.service;

import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.json.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.util.DefaultUriTemplateHandler;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.dto.RequestDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.common.util.UtilityService;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.integration.ws.dto.PropertyDetailDto;
import com.abm.mainet.integration.ws.dto.PropertyInputDto;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.PlumberDTO;
import com.abm.mainet.water.dto.PlumberLicenseRequestDTO;
import com.abm.mainet.water.dto.TbCsmrInfoDTO;
import com.abm.mainet.water.dto.TbWtAdcrComplianceMasterDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbprintChallanDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

@Primary 
@Service
public class NewWaterConnectionService implements INewWaterConnectionService {

    private static final long serialVersionUID = 1828977797442600240L;

    private UtilityService utilityService;

    private static Logger log = Logger.getLogger(NewWaterConnectionService.class);

    @SuppressWarnings("unchecked")
    @Override
    public NewWaterConnectionResponseDTO saveOrUpdateNewConnection(final NewWaterConnectionReqDTO reqDTO) {
        NewWaterConnectionResponseDTO outPutObject = new NewWaterConnectionResponseDTO();
        final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(reqDTO, ServiceEndpoints.ServiceCallURI.NEW_WATER_CONNECTION_SAVE_URI);
        final String d = new JSONObject(responseVo).toString();
        try {
            outPutObject = new ObjectMapper().readValue(d, NewWaterConnectionResponseDTO.class);
        } catch (final IOException e) {
            throw new FrameworkException("Error while casting response to NewWaterConnectionResponseDTO", e);
        }
        return outPutObject;
    }

    @Override
    public void findNoOfDaysCalculation(TbCsmrInfoDTO csmrDto, Organisation organisation) {

        // String lookUpId =
        // CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.LookUp.TCD,"NOD",
        // organisation).getOtherField();
        LookUp lookUp = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.LookUp.TCD, "NOD");
        String lookUpId = lookUp.getOtherField();
        SimpleDateFormat myFormat = new SimpleDateFormat("dd/MM/yyyy");
        String date1 = utilityService.convertDateToDDMMYYYY(csmrDto.getFromDate());
        String date2 = utilityService.convertDateToDDMMYYYY(csmrDto.getToDate());
        if (date1 != null && !date1.isEmpty() && date2 != null && !date2.isEmpty()) {
            try {
                Date fromDate = myFormat.parse(date1);
                Date toDate = myFormat.parse(date2);
                Long diff = toDate.getTime() - fromDate.getTime();
                Long diffDays = diff / (60 * 60 * 1000 * 24);
                csmrDto.setNumberOfDays(diffDays);
                Long maxNumberOfDay = Long.parseLong(lookUpId);
                csmrDto.setMaxNumberOfDay(maxNumberOfDay);
            } catch (Exception e) {
                log.error("Exception In Calculation Of Number Of Days.");
            }
        }

    }

    @SuppressWarnings("unchecked")
    @Override
    public TbCsmrInfoDTO getPropertyDetailsByPropertyNumber(NewWaterConnectionReqDTO requestDTO) {
        TbCsmrInfoDTO infoDTO = null;
        PropertyDetailDto detailDTO = null;
        PropertyInputDto propInputDTO = new PropertyInputDto();
        propInputDTO.setPropertyNo(requestDTO.getPropertyNo());
        propInputDTO.setOrgId(requestDTO.getOrgId());
        propInputDTO.setPropertyNo(requestDTO.getPropertyNo());
        propInputDTO.setOrgId(requestDTO.getOrgId());
        Organisation organisation = new Organisation();
        organisation.setOrgid(requestDTO.getOrgId());
        final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(propInputDTO, ServiceEndpoints.ServiceCallURI.PROP_BY_PROP_ID);
        /*
         * if ((responseEntity != null) && (responseEntity.getStatusCode() == HttpStatus.OK)) { try { detailDTO =
         * (PropertyDetailDto) JersyCall.castResponse(responseEntity, PropertyDetailDto.class); } catch (IOException e) { throw
         * new FrameworkException("Error while casting response to PropertyDetailDto", e); }
         */

        final String d = new JSONObject(responseVo).toString();
        try {
            detailDTO = new ObjectMapper().readValue(d, PropertyDetailDto.class);
        } catch (final IOException e) {
            throw new FrameworkException("Error while casting response to NewWaterConnectionResponseDTO", e);
        }
        log.info("PropertyDetailDto formed is " + detailDTO.toString());
        if (detailDTO != null) {
            infoDTO = new TbCsmrInfoDTO();
            infoDTO.setCsOname(detailDTO.getPrimaryOwnerName());
            infoDTO.setCsOcontactno(detailDTO.getPrimaryOwnerMobNo());
            if (detailDTO.getOwnerEmail() != null) {
                infoDTO.setCsOEmail(detailDTO.getOwnerEmail());
            }
            infoDTO.setTotalOutsatandingAmt(detailDTO.getTotalOutsatandingAmt());
            if (detailDTO.getPinCode() != null) {
                infoDTO.setOpincode(detailDTO.getPinCode().toString());
            }

            infoDTO.setCsOadd(detailDTO.getAddress());
            // infoDTO.setCsOrdcross(detailDTO.getLocation());
            /*
             * if (detailDTO.getGender() != null && !detailDTO.getGender().isEmpty()) { Long lookupId =
             * CommonMasterUtility.lookUpIdByLookUpCodeAndPrefix(detailDTO.getGender(), MainetConstants.GENDER,
             * requestDTO.getOrgId()); if (lookupId != null && lookupId != 0L) { LookUp lookUp =
             * CommonMasterUtility.lookUpByLookUpIdAndPrefix(lookupId, MainetConstants.GENDER, requestDTO.getOrgId());
             * infoDTO.setCsOGender(lookUp.getLookUpId()); } }
             */
        }
        return infoDTO;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<PlumberDTO> getListofplumber(Long orgid) {
        Map<String, String> requestParam = new HashMap<>();
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        dd.setParsePath(true);
        requestParam.put("orgId", String.valueOf(orgid));
        URI uri = dd.expand(ServiceEndpoints.WebServiceUrl.GET_PLUMBER_LIST, requestParam);

        List<LinkedHashMap<Long, Object>> requestList = (List<LinkedHashMap<Long, Object>>) JersyCall
                .callRestTemplateClient(orgid, uri.toString());

        List<PlumberDTO> plumbers = new ArrayList<>();
        requestList.forEach(obj -> {
            String d = new JSONObject(obj).toString();
            try {
                PlumberDTO plumberDTO = new ObjectMapper().readValue(d, PlumberDTO.class);

                plumbers.add(plumberDTO);
            } catch (Exception e) {
            }
        });
        return plumbers;
    }

    @Override
    public PlumberLicenseRequestDTO fetchPlumerByPlumberLicense(String plumberNo) {
        Map<String, String> requestParam = new HashMap<>();
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        dd.setParsePath(true);
        requestParam.put("plumberNo", String.valueOf(plumberNo));
        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.FETCH_PLUMBER_DETAILS, requestParam);

        @SuppressWarnings("unchecked")
        LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(plumberNo, uri.toString());
        if (responseVo != null) {
            final String response = new JSONObject(responseVo).toString();

            try {
                return new ObjectMapper().readValue(response, PlumberLicenseRequestDTO.class);

            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override
    public List<LookUp> fillAllActiveLocationByOrgId(Long deptId, Long orgId) {

        Map<String, String> requestParam = new HashMap<>();
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        dd.setParsePath(true);
        // Defect #9815
        // requestParam.put("deptId", String.valueOf(deptId));
        // requestParam.put("orgId", String.valueOf(orgId));
        URI uri = dd.expand(ServiceEndpoints.URLS.GET_LOCATION_BY_DEPTID_ORGID, requestParam);
        final List<LinkedHashMap<Long, Object>> requestList = (List<LinkedHashMap<Long, Object>>) JersyCall
                .callRestTemplateClient(orgId, uri.toString());
        final List<LookUp> locations = new ArrayList<>();
        requestList.forEach(obj -> {
            final String d = new JSONObject(obj).toString();
            try {
                final LookUp l = new ObjectMapper().readValue(d, LookUp.class);

                if (l != null) {
                    LookUp locDto = new LookUp();
                    BeanUtils.copyProperties(l, locDto);
                    locations.add(locDto);
                }

            } catch (final Exception e) {
                throw new RuntimeException(e);
            }
        });

        return locations;

    }

    @SuppressWarnings("unchecked")
	@Override
    public List<PlumberLicenseRequestDTO> fetchAllVerifiedPlumber() {

        Map<String, String> requestParam = new HashMap<>();
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        dd.setParsePath(true);
        URI uri = dd.expand(ServiceEndpoints.WebServiceUrl.GET_PLUMBER_LIST, requestParam);

        List<LinkedHashMap<Long, Object>> requestList = (List<LinkedHashMap<Long, Object>>) JersyCall
                .callRestTemplateClient(null, uri.toString());

        List<PlumberLicenseRequestDTO> plumbers = new ArrayList<>();
        requestList.forEach(obj -> {
            String d = new JSONObject(obj).toString();
            try {
                PlumberLicenseRequestDTO plumberDTO = new ObjectMapper().readValue(d, PlumberLicenseRequestDTO.class);

                plumbers.add(plumberDTO);
            } catch (Exception e) {
                e.printStackTrace();
                throw new FrameworkException("Error while casting response to NewWaterConnectionResponseDTO", e);
            }
        });
        return plumbers;

    }

    @Override
    public String validateSACNumber(String propertyNo, Long locId) {
        /*Map<String, String> requestParam = new HashMap<>();
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        dd.setParsePath(true);
        requestParam.put("sacNo", propertyNo);
        requestParam.put("locId", locId.toString());
        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.AQUA_SAC_NO_VALIDATION_URL, requestParam);
        final String response = (String) JersyCall
                .callRestTemplateClientType(locId, uri.toString(), String.class);
        return response;*/
        return MainetConstants.FlagS;
    }
    
    
    @SuppressWarnings("unchecked")
	@Override
	public TbprintChallanDTO getPrintChallan(TbprintChallanDTO requestDto) throws JsonParseException, JsonMappingException, IOException {
    	/*String url = ServiceEndpoints.ServiceCallURI.NEW_WATER_CONNECTION_PRINT_CHALLAN.concat(applicationId.toString());
    	 final LinkedHashMap<Long, Object> responseVo =  (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(null,url);
	        ObjectMapper mapper = new ObjectMapper();
	        String byteString= mapper.writeValueAsString(responseVo.get("fileBytes"));
	        byte[] backToBytes = Base64.decodeBase64(byteString);	        
	        return backToBytes;*/
	        

    	
    	final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
	                .callRestTemplateClient(requestDto,
	                        ServiceEndpoints.ServiceCallURI.NEW_WATER_CONNECTION_PRINT_CHALLAN);
	        final String response = new JSONObject(responseVo).toString();
	        return new ObjectMapper().readValue(response, TbprintChallanDTO.class);
	}

	@Override
	public boolean checkOldApplicationScrutinyFeeStatus(String receiptNo, String idnNumber) {
		Map<String, String> requestParam = new HashMap<>();
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        dd.setParsePath(true);
        requestParam.put("receiptNo", receiptNo);
        requestParam.put("idnNumber", idnNumber);
        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.NEW_WATER_CHECK_OLD_SCRUTINY_FEES, requestParam);
		final boolean response = (boolean) JersyCall.callRestTemplateClient(null, uri.toString());
		return response;
	}	
    
    @SuppressWarnings("unchecked")
	@Override
	public NewWaterConnectionReqDTO getShowVeiw(Long applicationId ,Long orgId) throws JsonParseException, JsonMappingException, IOException
	{
        Map<String, String> requestParam = new HashMap<>();
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        dd.setParsePath(true);
        requestParam.put("applicationId",String.valueOf(applicationId));
        requestParam.put("orgId", String.valueOf(orgId));
        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.NEW_WATER_CONNECTION_SHOW_VIEW, requestParam);

        LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(orgId, uri.toString());

        final String response = new JSONObject(responseVo).toString();

        return new ObjectMapper().readValue(response, NewWaterConnectionReqDTO.class);
    	
	}
    
   @SuppressWarnings("unchecked")
   @Override
   public RequestDTO getConsumerDetailsByccnId(Long ccnId, Long orgId) throws JsonParseException, JsonMappingException, IOException{
	   Map<String, Long> requestParam = new HashMap<>();
       DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
       dd.setParsePath(true);
       requestParam.put("ccnId",ccnId);
       requestParam.put("orgId", orgId);
       URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.NEW_WATER_CONNECTION_CONSUMER_DETAILS_FETCH, requestParam);

       LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
               .callRestTemplateClient(orgId, uri.toString());
       
       final String response = new JSONObject(responseVo).toString();
       return new ObjectMapper().readValue(response, RequestDTO.class);
	   
   }

	@SuppressWarnings("unchecked")
	@Override
	public List<Long> getDeptEmployeeListByGmId(Long gmId,Long orgId) {
		List<Long> employeeList = new ArrayList<>();
		List<Object> empList =  (List<Object>) JersyCall
				.callRestTemplateClient(null, ServiceEndpoints.ServiceCallURI.FETCH_DEPT_EMPLOYEE_BY_GMID
						+ MainetConstants.WINDOWS_SLASH + gmId+ MainetConstants.WINDOWS_SLASH +"orgId"+ MainetConstants.WINDOWS_SLASH + orgId);
		
		if(empList!=null && !empList.isEmpty()){
			for(Object id : empList) {
				employeeList.add(Long.valueOf(id.toString()));
			}
		}
		return employeeList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public String uploadComplianceFormDetails(NewWaterConnectionReqDTO requestDTO) {
		
        final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(requestDTO, ServiceEndpoints.ServiceCallURI.SAVE_NEW_WATER_COMPLIANCE_DEATILS);
        final String d =  new JSONObject(responseVo).get("status").toString();
        return d;
	}
	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<TbWtAdcrComplianceMasterDTO> fetchComplianceMaster() {
		List<LinkedHashMap<Long, Object>> requestList = (List<LinkedHashMap<Long, Object>>) JersyCall
				.callRestTemplateClient(null,
						ServiceEndpoints.ServiceCallURI.NEW_WATER_COMPLIANCE_MASTER);

		List<TbWtAdcrComplianceMasterDTO> dtoList = new ArrayList<>();
		requestList.forEach(obj -> {
			String d = new JSONObject(obj).toString();
			try {
				TbWtAdcrComplianceMasterDTO dto = new ObjectMapper().readValue(d, TbWtAdcrComplianceMasterDTO.class);
				dtoList.add(dto);
			} catch (Exception e) {
				e.printStackTrace();
				throw new FrameworkException("Error while casting response to TbWtAdcrComplianceMasterDTO", e);
			}
		});

		return dtoList;
	}
	
	
	@SuppressWarnings("unchecked")
	@Override
	public List<DocumentDetailsVO> getComplianceFormDetails(Long applicationId, String refId) {
		
		   Map<String, String> requestParam = new HashMap<>();
	       DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
	       dd.setParsePath(true);
	       requestParam.put("applicationId",applicationId.toString());
	       requestParam.put("refNo", refId);
	       URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.GET_NEW_WATER_COMPLIANCE_DETAILS, requestParam);

	       List<LinkedHashMap<Long, Object>> documentList = (List<LinkedHashMap<Long, Object>>) JersyCall
	               .callRestTemplateClient(null, uri.toString());
	       
	       List<DocumentDetailsVO> docsList = new ArrayList<>();
	       
	       documentList.forEach(obj->{
				String d = new JSONObject(obj).toString();
				try {
					DocumentDetailsVO dto = new ObjectMapper().readValue(d, DocumentDetailsVO.class);
					docsList.add(dto);
				} catch (Exception e) {
					e.printStackTrace();
					throw new FrameworkException("Error while casting response to DocumentDetailsVO", e);
				}
			});
		
        return docsList;
	}
    
	
	  @SuppressWarnings("unchecked")
	   @Override
	   public TbWtCsmrInfoDTO getConsumerDetailsByccnNo(String ccnNo, Long orgId) throws JsonParseException, JsonMappingException, IOException{
		   Map<String, String> requestParam = new HashMap<>();
	       DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
	       dd.setParsePath(true);
	       requestParam.put("ccnId",ccnNo);
	       requestParam.put("orgId", String.valueOf(orgId));
	       URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.NEW_WATER_CONNECTION_CONSUMER_NO_DETAILS_FETCH, requestParam);

	       LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
	               .callRestTemplateClient(orgId, uri.toString());
	       
	       final String response = new JSONObject(responseVo).toString();
	       return new ObjectMapper().readValue(response, TbWtCsmrInfoDTO.class);
	      
	   }

	@SuppressWarnings("unchecked")
	@Override
	public Map<String, String> getSacNoNAddressOfMyBMCApp(String token) {
		Map<String, String> requestParam = new HashMap<>();
	       DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
	       dd.setParsePath(true);
	       requestParam.put("token",token);	       
	       URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.GET_SAC_NO_N_ADDRESS_OF_MY_BMC_APP, requestParam);

	       LinkedHashMap<String, String> responseVo = (LinkedHashMap<String, String>) JersyCall
	               .callRestTemplateClient(null, uri.toString());       
	       return responseVo;
	} 

}
