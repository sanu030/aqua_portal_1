package com.abm.mainet.water.service;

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
import com.abm.mainet.common.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.TbBillMas;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.water.dto.WaterBillRequestDTO;
import com.abm.mainet.water.dto.WaterBillResponseDTO;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Primary @Service
public class WaterBillPaymentServiceImpl implements IWaterBillPaymentService {

    @SuppressWarnings("unchecked")
    @Override
    public WaterBillResponseDTO fetchBillingData(final WaterBillRequestDTO requestDto)
            throws JsonParseException, JsonMappingException, IOException {

        final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(requestDto, ServiceEndpoints.ServiceCallURI.FETCH_WATER_BILL_DATA);
        final String d = new JSONObject(responseVo).toString();

        return new ObjectMapper().readValue(d,
                WaterBillResponseDTO.class);

    }

    @SuppressWarnings("unchecked")
    @Override
    public WaterBillResponseDTO saveOrUpdateBillPaid(final WaterBillRequestDTO inputData)
            throws JsonParseException, JsonMappingException, IOException {
        final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(inputData,
                        ServiceEndpoints.ServiceCallURI.SAVE_BILL_PAID);
        final String d = new JSONObject(responseVo).toString();
        return new ObjectMapper().readValue(d,
                WaterBillResponseDTO.class);
    }

    @SuppressWarnings("unchecked")
    @Override
    public WaterBillResponseDTO saveOrUpdateAdvancePayment(final WaterBillRequestDTO inputData)
            throws JsonParseException, JsonMappingException, IOException {

        final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
                .callRestTemplateClient(inputData,
                        ServiceEndpoints.ServiceCallURI.TAX_ID_ADVANCE_PAY);
        final String d = new JSONObject(responseVo).toString();
        return new ObjectMapper().readValue(d,
                WaterBillResponseDTO.class);
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<TbBillMas> getBillMasterListByCsidn(String csCcn, Long orgid)
            throws JsonParseException, JsonMappingException, IOException {
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        Map<String, String> requestParam = new HashMap<>();
        requestParam.put("csCcn", csCcn);
        requestParam.put("orgid", String.valueOf(orgid));
        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.FETCH_WATER_BILL_LIST, requestParam);
        final List<LinkedHashMap<Long, Object>> requestList = (List<LinkedHashMap<Long, Object>>) JersyCall
                .callRestTemplateClient(orgid, uri.toString());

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

    @Override
    public Long getAdvanceTaxId(Long orgId, String deptCode, Long dptId)
            throws JsonParseException, JsonMappingException, IOException {
        // TODO Auto-generated method stub
        Long taxId = 0l;
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        Map<String, String> requestParam = new HashMap<>();
        requestParam.put("orgId", String.valueOf(orgId));
        requestParam.put("deptCode", deptCode);
        requestParam.put("dptId", String.valueOf(dptId));
        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.FETCH_ADVANCE_TAXID, requestParam);
        taxId = (Long) JersyCall
                .callRestTemplateClient(orgId, uri.toString());
        // Long taxId;
        return taxId;
    }

    @Override
    public ChallanReceiptPrintDTO savePayAtUlbCounter(CommonChallanDTO offline)
            throws JsonParseException, JsonMappingException, IOException {

        LinkedHashMap<Long, Object> responseChallan = null;

        responseChallan = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(offline,
                ServiceEndpoints.PAYMENT_URL.SAVE_BILL_DATA);
        final String data = new JSONObject(responseChallan).toString();
        ChallanReceiptPrintDTO response = null;
        try {
            response = new ObjectMapper()
                    .readValue(data, ChallanReceiptPrintDTO.class);
        } catch (final Exception e) {
            throw new FrameworkException("Exception while creating challan for service id:" + offline.getServiceId(), e);
        }

        return response;
    }

	@Override
	public List<String> getPendingSuppBillNoByRefNumAndRefFlag(String RefNo, Long orgid, String flag) {		
        DefaultUriTemplateHandler dd = new DefaultUriTemplateHandler();
        Map<String, String> requestParam = new HashMap<>();
        requestParam.put("refNumber", RefNo);
        requestParam.put("orgId", String.valueOf(orgid));
        requestParam.put("refFlag", flag);
        URI uri = dd.expand(ServiceEndpoints.ServiceCallURI.FETCH_DISHONOR_SUPPLEMENTARY_BILL_LIST, requestParam);
        final List<String> requestList = (List<String>) JersyCall.callRestTemplateClient(orgid, uri.toString());        
        return requestList;
    
	}

}
