package com.abm.mainet.water.service;

import java.io.IOException;
import java.util.List;

import com.abm.mainet.common.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.TbBillMas;
import com.abm.mainet.water.dto.WaterBillRequestDTO;
import com.abm.mainet.water.dto.WaterBillResponseDTO;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;

public interface IWaterBillPaymentService {

    WaterBillResponseDTO fetchBillingData(WaterBillRequestDTO requestDto)
            throws JsonParseException, JsonMappingException, IOException;

    WaterBillResponseDTO saveOrUpdateBillPaid(WaterBillRequestDTO inputData)
            throws JsonParseException, JsonMappingException, IOException;

    WaterBillResponseDTO saveOrUpdateAdvancePayment(WaterBillRequestDTO inputData)
            throws JsonParseException, JsonMappingException, IOException;

    List<TbBillMas> getBillMasterListByCsidn(String csCcn, Long orgid)
            throws JsonParseException, JsonMappingException, IOException;

    Long getAdvanceTaxId(Long orgId,
            String deptCode, Long dptId)
            throws JsonParseException, JsonMappingException, IOException;

    ChallanReceiptPrintDTO savePayAtUlbCounter(CommonChallanDTO offline)
            throws JsonParseException, JsonMappingException, IOException;

	List<String> getPendingSuppBillNoByRefNumAndRefFlag(String RefNo, Long orgid, String flag);

}
