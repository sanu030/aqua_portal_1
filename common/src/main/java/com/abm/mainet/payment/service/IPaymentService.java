package com.abm.mainet.payment.service;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.VendorMasterDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.payment.domain.PaymentTransactionMas;
import com.abm.mainet.payment.dto.PaymentRequestDTO;
@Primary
public interface IPaymentService {

    void proceesPaymentTransactionOnApplicationSubmit(HttpServletRequest httpServletRequest, PaymentRequestDTO payURequestDTO)
            throws FrameworkException;

    void proceesPaymentTransactionBeforePayment(HttpServletRequest httpServletRequest, PaymentRequestDTO payURequestDTO)
            throws FrameworkException;

    Map<String, String> genrateResponse( Map<String, String> responseMap, String gatewayFlag, String sessionAmount,
            Long pgId, Long orgId, int LangId);

    void proceesPaymentTransactionAfterPayment(HttpServletRequest httpServletRequest, Map<String, String> responseMap)
            throws FrameworkException;

    Map<Long, String> getAllPgBank(long orgId) throws FrameworkException;

    PaymentTransactionMas getOnlineTransactionMasByTrackId(Long trackId);

    CommonChallanDTO updateReiceptData(CommonChallanDTO offlineDTO);

    void sendSMSandEMail(Map<String, String> responseMap);

    void canceTransactionBeforePayment(HttpServletRequest httpServletRequest, PaymentRequestDTO payURequestDTO)
            throws FrameworkException;
    
    List<PaymentTransactionMas> getPaymentMasterListById(Long tranCmId);

	Map<String, String> finalResponsePage(HttpServletRequest httpServletRequest, String gatewayFlag);
	
	List<VendorMasterDTO> getAllVendors();
	
	Map<String, String> doFinalPayment(Map<String, String> responseMap, String gatewayFlag);
}
