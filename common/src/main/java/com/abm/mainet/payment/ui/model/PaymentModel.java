package com.abm.mainet.payment.ui.model;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.VendorMasterDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.payment.dto.PaymentRequestDTO;
import com.abm.mainet.payment.service.IPaymentService;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 *
 * @author umashanker.kanaujiya
 *
 */
@Component
@Scope("session")
@Primary
public class PaymentModel extends AbstractFormModel {
	private static final long serialVersionUID = 1673485505725926573L;
	
	private static final String JERSEY_URL = "jersey.url";
	
	@Autowired
	private IPaymentService paymService;
	
	private PaymentRequestDTO paymentRequestDTO;
	private String emailId;
	private String mobNo;
	private Long orgId;
	private int langId;
	private String orgName;
	private Long empId;
	private boolean authFlag;
	private boolean validForPayment;
	private BigDecimal balanceAmnt;
	private List<VendorMasterDTO> vendorMasterDTOList;

	/**
	 * @return the paymentRequestDTO
	 */
	public PaymentRequestDTO getPaymentRequestDTO() {
		return paymentRequestDTO;
	}

	/**
	 * @param paymentRequestDTO
	 *            the paymentRequestDTO to set
	 */
	public void setPaymentRequestDTO(final PaymentRequestDTO paymentRequestDTO) {
		this.paymentRequestDTO = paymentRequestDTO;
	}

	/**
	 * @return the emailId
	 */
	public String getEmailId() {
		return emailId;
	}

	/**
	 * @param emailId
	 *            the emailId to set
	 */
	public void setEmailId(final String emailId) {
		this.emailId = emailId;
	}

	/**
	 * @return the mobNo
	 */
	public String getMobNo() {
		return mobNo;
	}

	/**
	 * @param mobNo
	 *            the mobNo to set
	 */
	public void setMobNo(String mobNo) {
		this.mobNo = mobNo;
	}

	/**
	 * @return the orgId
	 */
	public Long getOrgId() {
		return orgId;
	}

	/**
	 * @param orgId
	 *            the orgId to set
	 */
	public void setOrgId(final Long orgId) {
		this.orgId = orgId;
	}

	/**
	 * @return the langId
	 */
	public int getLangId() {
		return langId;
	}

	/**
	 * @param langId
	 *            the langId to set
	 */
	public void setLangId(final int langId) {
		this.langId = langId;
	}

	/**
	 * @return the empId
	 */
	public Long getEmpId() {
		return empId;
	}

	/**
	 * @param empId
	 *            the empId to set
	 */
	public void setEmpId(final Long empId) {
		this.empId = empId;
	}

	/**
	 * @return the orgName
	 */
	public String getOrgName() {
		return orgName;
	}

	/**
	 * @param orgName
	 *            the orgName to set
	 */
	public void setOrgName(final String orgName) {
		this.orgName = orgName;
	}

	
	public List<VendorMasterDTO> getVendorMasterDTOList() {
		return vendorMasterDTOList;
	}

	public void setVendorMasterDTOList(List<VendorMasterDTO> vendorMasterDTOList) {
		this.vendorMasterDTOList = vendorMasterDTOList;
	}

	public void fetchAllVendors() {
		setVendorMasterDTOList(paymService.getAllVendors());
		
	}
	
	public boolean generateOTP() {
		Map<String, String> responseMap = new HashMap<>(0);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.VENDOR_ID,getPaymentRequestDTO().getVendorId().toString());
            getVendorMasterDTOList().forEach(vendor -> {
                if (vendor.getVendorId().equals(getPaymentRequestDTO().getVendorId())) {
                	responseMap.put(MainetConstants.REQUIRED_PG_PARAM.VENDOR_MOBNO, vendor.getVendorMobNo());
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.VENDOR_EMAILID, vendor.getVendorEmailId());
                }});   
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BANK_GATEWAY_FLAG, MainetConstants.PG_SHORTNAME.CREDIT_NOTE);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID, getPaymentRequestDTO().getTxnid().toString());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGID, getPaymentRequestDTO().getOrgId().toString());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.USER_ID, getPaymentRequestDTO().getEmpId().toString());
        
        Boolean isReachable = false;
        final String jerseyUrl = JersyCall.getJerseyUrl(JERSEY_URL);
        if ((jerseyUrl != null) && !jerseyUrl.isEmpty()) {
            isReachable = JersyCall.pingURL(jerseyUrl, 2000);
        }
        if (isReachable) {
            String uri = ServiceEndpoints.CommonPaymentGateway.GENERATE_OTP_CREDIT_NOTE_REQUEST;
            ResponseEntity<?> responseEntity = JersyCall.callAnyRestTemplateClient(responseMap, uri);

            if ((responseEntity == null) || (responseEntity.getStatusCode() != HttpStatus.OK)) {
                logger.error(
                        "Error Occurred while creating response map from payment gateway response " + responseEntity);
                throw new FrameworkException(
                        "Error Occurred while creating response map from payment gateway response " + responseEntity);
            }
            try {
                Map<String, String> map = JersyCall.castResponse(responseEntity, Map.class);
                responseMap.clear();
                responseMap.putAll(map);
                return responseMap.get(MainetConstants.REQUIRED_PG_PARAM.OTP_RESPONSE) != null;
            } catch (Exception e) {
                throw new FrameworkException(
                        "Error Occurred during cast response map received while payment gateway response call is success! ",
                        e);
            }
        } 
        return false;
		
	}
	
	public Map<String,String> authenticateOTP(){
		Map<String, String> responseMap = new HashMap<>(0);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.VENDOR_ID, getPaymentRequestDTO().getVendorId().toString());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BANK_GATEWAY_FLAG, MainetConstants.PG_SHORTNAME.CREDIT_NOTE);
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.MOBNO_OTP,getPaymentRequestDTO().getMobNoOTP());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EMAIL_ID_OTP,getPaymentRequestDTO().getEmailIdOTP());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID, getPaymentRequestDTO().getTxnid().toString());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGID, getPaymentRequestDTO().getOrgId().toString());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.USER_ID, getPaymentRequestDTO().getEmpId().toString());
        
        Boolean isReachable = false;
        final String jerseyUrl = JersyCall.getJerseyUrl(JERSEY_URL);
        if ((jerseyUrl != null) && !jerseyUrl.isEmpty()) {
            isReachable = JersyCall.pingURL(jerseyUrl, 2000);
        }
        if (isReachable) {
            String uri = ServiceEndpoints.CommonPaymentGateway.GET_BALANCE_CREDIT_NOTE_REQUEST;
            ResponseEntity<?> responseEntity = JersyCall.callAnyRestTemplateClient(responseMap, uri);

            if ((responseEntity == null) || (responseEntity.getStatusCode() != HttpStatus.OK)) {
                logger.error(
                        "Error Occurred while creating response map from payment gateway response " + responseEntity);
                throw new FrameworkException(
                        "Error Occurred while creating response map from payment gateway response " + responseEntity);
            }
            try {
                Map<String, String> map = JersyCall.castResponse(responseEntity, Map.class);
                responseMap.clear();
                responseMap.putAll(map);
                if(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.BALANCE_AMNT)!=null && responseMap.get(MainetConstants.REQUIRED_PG_PARAM.BALANCE_AMNT)!="") {
                	BigDecimal balanceAmnt = new BigDecimal(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.BALANCE_AMNT));
                	setBalanceAmnt(balanceAmnt);
                	if(balanceAmnt.compareTo(getPaymentRequestDTO().getDueAmt())>=0) {
                		setValidForPayment(true);                		
                	}
                }
                if(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.AUTH_FLAG)!=null && MainetConstants.SUCCESS.equals(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.AUTH_FLAG))) {
                	setAuthFlag(true);
                }
                
                return responseMap;
            } catch (Exception e) {
                throw new FrameworkException(
                        "Error Occurred during cast response map received while payment gateway response call is success! ",
                        e);
            }
        } 
        return null;
		
	}
	
	public Map<String,String> dofinalPayment(){
		ObjectMapper oMapper = new ObjectMapper();
        Map<String, String> responseMap = oMapper.convertValue(getPaymentRequestDTO(), Map.class);		
        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ENCRYPTED_RESPONSE,MainetConstants.PG_SHORTNAME.CREDIT_NOTE);
		return paymService.doFinalPayment(responseMap, MainetConstants.PG_SHORTNAME.CREDIT_NOTE);
		
	}

	public boolean isAuthFlag() {
		return authFlag;
	}

	public void setAuthFlag(boolean authFlag) {
		this.authFlag = authFlag;
	}

	public BigDecimal getBalanceAmnt() {
		return balanceAmnt;
	}

	public void setBalanceAmnt(BigDecimal balanceAmnt) {
		this.balanceAmnt = balanceAmnt;
	}

	public boolean isValidForPayment() {
		return validForPayment;
	}

	public void setValidForPayment(boolean validForPayment) {
		this.validForPayment = validForPayment;
	}




}
