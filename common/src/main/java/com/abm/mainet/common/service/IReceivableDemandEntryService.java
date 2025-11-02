package com.abm.mainet.common.service;

import java.io.IOException;
import java.util.List;

import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;

/**
 * @author satish.kadu
 *
 */

public interface IReceivableDemandEntryService {

	List<ReceivableDemandEntryDTO> getBillInfoListByBillNoOrRefNo(String billNo, String refNumber, int dueDates,Long orgId)  throws JsonParseException, JsonMappingException, IOException;


}
