package com.abm.mainet.water.service;

import java.io.Serializable;

import javax.jws.WebService;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import com.abm.mainet.water.dto.EKYCUpdateDTO;
import com.abm.mainet.water.dto.RTSRequestDTO;

@WebService
@Consumes({ MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML })
@Produces(MediaType.APPLICATION_JSON)
public interface RTSService extends Serializable{

	RTSRequestDTO getCcnDetailsByCsCcn(RTSRequestDTO requestDto);

	RTSRequestDTO savePrepareWaterBillApplication(RTSRequestDTO requestDTO);

	RTSRequestDTO saveComaplaintWaterPressureApplication(RTSRequestDTO requestDTO);

	String validateSACNumber(String sacNo);
	
	RTSRequestDTO saveChangeOwnershipApplication(RTSRequestDTO requestDTO);

	RTSRequestDTO saveChangeInUseApplication(RTSRequestDTO requestDTO);
	
	EKYCUpdateDTO getCcnDetailsByCccn(EKYCUpdateDTO eKycDto);
	
	EKYCUpdateDTO saveEkycRequest(EKYCUpdateDTO eKycDto);

	void aapaleSarakarPortalEntry(String appid, String tenant, String slaDays);
}
