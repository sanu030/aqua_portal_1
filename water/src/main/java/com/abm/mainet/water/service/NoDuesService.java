package com.abm.mainet.water.service;




import java.io.IOException;
import java.io.Serializable;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.water.dto.NewWaterConnectionResponseDTO;
import com.abm.mainet.water.dto.NoDuesRequestDTO;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface NoDuesService extends Serializable {    

    NewWaterConnectionResponseDTO saveNoDuesApplicationFormRequest(NoDuesRequestDTO requestDTO);
    
    NoDuesRequestDTO getNoDuesDetailsByApplicationId(String applicationId,Long orgId) throws JsonParseException, JsonMappingException, IOException;    
    
    String uploadReceipts(NoDuesRequestDTO requestDTO);
    
}
