package com.abm.mainet.payment.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.VendorMasterDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.util.EncryptionAndDecryption;
import com.abm.mainet.common.util.Utility;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.payment.dao.PaymentDAO;
import com.abm.mainet.payment.domain.PGBankDetail;
import com.abm.mainet.payment.domain.PGBankParameter;
import com.abm.mainet.payment.domain.PaymentTransactionMas;
import com.abm.mainet.payment.dto.PaymentRequestDTO;
import com.abm.mainet.smsemail.dto.SMSAndEmailDTO;
import com.abm.mainet.smsemail.service.ISMSAndEmailService;
import com.aspose.slides.Collections.ArrayList;
import com.fasterxml.jackson.databind.ObjectMapper;

@Primary @Service
public class PaymentServiceImpl implements IPaymentService {

    private static final String PROBLEM_DUE_TO_SECURITY_REASONS_TRY_AGAIN = "Some problem due to security reasons try again...";

    private static final String EXCEPTION_FOR_FETCHING_BANK_PARAMETERS = "Some problem facing for fetching Bank Parameters";
    
    private static final String JERSEY_URL = "jersey.url";

    protected Logger LOG = Logger.getLogger(PaymentServiceImpl.class);

    @Resource
    private PaymentDAO paymentDAO;

    @Autowired
    private ISMSAndEmailService ismsAndEmailService;

    /**
     * This function performs validation save {@link PaymentTransactionMas} When we send request to the respective merchants.
     * 
     * @return
     * @throws IllegalAccessException
     * @throws IllegalArgumentException
     * @throws SecurityException
     * @throws NoSuchFieldException
     */

    @Override
    @Transactional
    public void proceesPaymentTransactionOnApplicationSubmit(final HttpServletRequest httpServletRequest,
            final PaymentRequestDTO payURequestDTO) throws FrameworkException {
        final String serviceName = paymentDAO.findServiceNameForServiceId(payURequestDTO.getServiceId());
        payURequestDTO.setServiceName(serviceName);
        saveOnlineTransactionMasterOnApplicationSubmit(payURequestDTO);
    }

    @Transactional
    public void saveOnlineTransactionMasterOnApplicationSubmit(final PaymentRequestDTO payURequestDTO)
            throws FrameworkException {
        final PaymentTransactionMas paymentTransactionMas = new PaymentTransactionMas();
        paymentTransactionMas.setLmodDate(new Date());
        paymentTransactionMas.setLgIpMac(Utility.getMacAddress());
        paymentTransactionMas.setOrgId(payURequestDTO.getOrgId());
        paymentTransactionMas.setUserId(payURequestDTO.getEmpId());
        paymentTransactionMas.setLangId(MainetConstants.DEFAULT_LANGUAGE_ID);
        paymentTransactionMas.setApmApplicationDate(new Date());
        paymentTransactionMas.setSmServiceId(payURequestDTO.getServiceId());
        paymentTransactionMas.setSendKey(MainetConstants.BankParam.KEY);
        paymentTransactionMas.setSendAmount(payURequestDTO.getDueAmt());
        paymentTransactionMas.setSendProductinfo(payURequestDTO.getServiceName());
        paymentTransactionMas.setSendFirstname(payURequestDTO.getApplicantName());
        paymentTransactionMas.setSendEmail(payURequestDTO.getEmail());
        paymentTransactionMas.setSendPhone(payURequestDTO.getMobNo());
        paymentTransactionMas.setSendSurl(payURequestDTO.getSuccessUrl());
        paymentTransactionMas.setSendFurl(payURequestDTO.getFailUrl());
        paymentTransactionMas.setSendSalt(MainetConstants.BankParam.SALT);
        paymentTransactionMas.setSendHash(MainetConstants.BankParam.HASH);
        paymentTransactionMas.setPgType(MainetConstants.BankParam.PG);
        paymentTransactionMas.setApmApplicationId(payURequestDTO.getUdf2());
        paymentTransactionMas.setSendUrl(MainetConstants.BankParam.SENDURL);
        paymentTransactionMas.setRecvStatus(MainetConstants.PAYMENT_STATUS.PENDING);
        paymentTransactionMas.setFeeIds(payURequestDTO.getFeeIds());
        paymentTransactionMas.setChallanServiceType(payURequestDTO.getChallanServiceType());
        paymentTransactionMas.setDocumentUploaded(payURequestDTO.getDocumentUploaded());
        paymentTransactionMas.setLangId(1);
        paymentDAO.savePaymentTransaction(paymentTransactionMas);
        payURequestDTO.setTxnid(paymentTransactionMas.getTranCmId());

    }

    @Override
    @Transactional
    public void proceesPaymentTransactionBeforePayment(final HttpServletRequest httpServletRequest,
            final PaymentRequestDTO payURequestDTO) throws FrameworkException {

        final PGBankDetail bankMaster = paymentDAO.getBankDetailByBankId(payURequestDTO.getBankId(),
                payURequestDTO.getOrgId());
        if (bankMaster != null) {
            payURequestDTO.setPgUrl(bankMaster.getPgUrl());
            payURequestDTO.setMerchantId(bankMaster.getMerchantId());
            payURequestDTO.setBankId(bankMaster.getBankId());
            payURequestDTO.setPgName(bankMaster.getPgName());
        } else {
            throw new FrameworkException(PROBLEM_DUE_TO_SECURITY_REASONS_TRY_AGAIN);
        }

        final List<PGBankParameter> pgBankParamDets = paymentDAO
                .getMerchantMasterParamByBankId(payURequestDTO.getBankId(), payURequestDTO.getOrgId());

        if ((pgBankParamDets != null && !pgBankParamDets.isEmpty())
                && !MainetConstants.PG_SHORTNAME.SBIEPAY.equals(bankMaster.getPgName())) {
            for (final PGBankParameter pgBankParamDet : pgBankParamDets) {
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.KEY)) {
                    payURequestDTO.setKey(pgBankParamDet.getParaValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SALT)) {
                    payURequestDTO.setSalt(pgBankParamDet.getParaValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SCHEME_CODE)
                        && (pgBankParamDet.getParaValue() != null)) {
                    payURequestDTO.setSchemeCode(pgBankParamDet.getParaValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.REQUESTTYPE)
                        && (pgBankParamDet.getParaValue() != null)) {
                    payURequestDTO.setRequestType(pgBankParamDet.getParaValue());
                }

                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PRODUCTION)
                        && (pgBankParamDet.getParaValue() != null)) {
                    payURequestDTO.setProduction(pgBankParamDet.getParaValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PG)
                        && (pgBankParamDet.getParaValue() != null)) {
                    payURequestDTO.setPgName(pgBankParamDet.getParaValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SURL)
                        && (pgBankParamDet.getParaValue() != null)) {
                    payURequestDTO.setSuccessUrl(pgBankParamDet.getParaValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.FURL)
                        && (pgBankParamDet.getParaValue() != null)) {
                    payURequestDTO.setFailUrl(pgBankParamDet.getParaValue());
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.CURL)
                        && (pgBankParamDet.getParaValue() != null)) {
                    payURequestDTO.setCancelUrl(pgBankParamDet.getParaValue());
                }
            }
        } else if ((pgBankParamDets != null && !pgBankParamDets.isEmpty())
                && MainetConstants.PG_SHORTNAME.SBIEPAY.equals(bankMaster.getPgName())) {
            processPaymentTransactionForSBIEPAY(pgBankParamDets, payURequestDTO);
        } else {
            payURequestDTO.setErrorCause(EXCEPTION_FOR_FETCHING_BANK_PARAMETERS);

            throw new FrameworkException(EXCEPTION_FOR_FETCHING_BANK_PARAMETERS);
        }
        if(valid(httpServletRequest)) {
        final String url = httpServletRequest.getRequestURL().toString();

        try {
            String amt = EncryptionAndDecryption.decryptUsingGCMPadding(payURequestDTO.getFinalAmount());
            if (amt != null && !amt.isEmpty()) {
                payURequestDTO.setDueAmt(new BigDecimal(amt));
            }

        } catch (final Exception e) {
            throw new FrameworkException(PROBLEM_DUE_TO_SECURITY_REASONS_TRY_AGAIN);
        }
        if (payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.PAYU)) {
            payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.SUCCESS_PAYU);
            payURequestDTO.setFailUrl(url + MainetConstants.REQUIRED_PG_PARAM.FAIL_PAYU);
            payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.CANCEL_PAYU);
            getRequestDTO(payURequestDTO, payURequestDTO.getPgName());
        } else if (payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.TECH_PROCESS)) {
            payURequestDTO.setHash(MainetConstants.REQUIRED_PG_PARAM.NA);
            payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.SUCCESS_TP);
            payURequestDTO.setFailUrl(url + MainetConstants.REQUIRED_PG_PARAM.FAIL_TP);
            payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.CANCEL_TP);
            getRequestDTO(payURequestDTO, payURequestDTO.getPgName());
        } else if (payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.MAHA_ONLINE)) {

            payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.SUCCESS_MH);
            payURequestDTO.setFailUrl(url + MainetConstants.REQUIRED_PG_PARAM.FAIL_MH);
            payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.CANCEL_MH);
            getRequestDTO(payURequestDTO, payURequestDTO.getPgName());
        } else if (payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.HDFC)) {
            payURequestDTO.setHash(MainetConstants.REQUIRED_PG_PARAM.NA);
            payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.SUCCESS_HDFC);
            payURequestDTO.setFailUrl(url + MainetConstants.REQUIRED_PG_PARAM.FAIL_HDFC);
            payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.CANCEL_HDFC);
            getRequestDTO(payURequestDTO, payURequestDTO.getPgName());
        } else if (payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCA)) {
            payURequestDTO.setHash(MainetConstants.REQUIRED_PG_PARAM.NA);
            if (payURequestDTO.getSuccessUrl() == null || payURequestDTO.getSuccessUrl().isEmpty()) {
                payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.SUCCESS_HDFC_CCA);
            }
            if (payURequestDTO.getCancelUrl() == null || payURequestDTO.getCancelUrl().isEmpty()) {
                payURequestDTO.setCancelUrl(url + MainetConstants.REQUIRED_PG_PARAM.CANCEL_HDFC_CCA);
            }
            if (payURequestDTO.getFailUrl() == null || payURequestDTO.getFailUrl().isEmpty()) {
                payURequestDTO.setFailUrl(url + MainetConstants.REQUIRED_PG_PARAM.FAIL_HDFC_CCA);
            }

            getRequestDTO(payURequestDTO, payURequestDTO.getPgName());
        } else if (payURequestDTO.getPgName().equalsIgnoreCase(MainetConstants.PG_SHORTNAME.SBIEPAY)) {
            /*
             * SBI Code
             */
            payURequestDTO.setHash(MainetConstants.REQUIRED_PG_PARAM.NA);
            if (payURequestDTO.getSuccessUrl() == null || payURequestDTO.getSuccessUrl().isEmpty()) {
                payURequestDTO.setSuccessUrl(url + MainetConstants.REQUIRED_PG_PARAM.SBI_SUCCESS_URL);
            }
            if (payURequestDTO.getFailUrl() == null || payURequestDTO.getFailUrl().isEmpty()) {
                payURequestDTO.setFailUrl(url + MainetConstants.REQUIRED_PG_PARAM.SBI_FAIL_URL);
            }
            getRequestDTO(payURequestDTO, payURequestDTO.getPgName());
        }

        saveOnlineTransactionMaster(payURequestDTO);
        }

    }

    private void processPaymentTransactionForSBIEPAY(List<PGBankParameter> pgBankParamDets, PaymentRequestDTO payURequestDTO) {
        for (final PGBankParameter pgBankParamDet : pgBankParamDets) {
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.KEY)) {
                payURequestDTO.setKey(pgBankParamDet.getParaValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.OPERATINGMODE)) {
                payURequestDTO.setRequestType(pgBankParamDet.getParaValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SUCCESSURL)
                    && (pgBankParamDet.getParaValue() != null)) {
                payURequestDTO.setSuccessUrl(pgBankParamDet.getParaValue());
            }
            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.FAILURL)
                    && (pgBankParamDet.getParaValue() != null)) {
                payURequestDTO.setFailUrl(pgBankParamDet.getParaValue());
            }

            if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SCHEME_CODE)
                    && (pgBankParamDet.getParaValue() != null)) {
                payURequestDTO.setSchemeCode(pgBankParamDet.getParaValue());
            }

        }
    }

    private void getRequestDTO(PaymentRequestDTO paymentRequestDTO, final String pgName) {
        try {

            final PaymentStrategy paymentStrategy = PaymentBeanFactory.getInstance(pgName);
            paymentRequestDTO = paymentStrategy.generatePaymentRequest(paymentRequestDTO);

        } catch (final Exception e) {
            throw new FrameworkException(" Exeception  occur in getRequestDTO() ...", e);
        }

    }

    public void saveOnlineTransactionMaster(final PaymentRequestDTO payURequestDTO) throws FrameworkException {
        final PaymentTransactionMas paymentTransactionMas = paymentDAO
                .getOnlineTransactionMasByTrackId(payURequestDTO.getTxnid());
        paymentTransactionMas.setSendFirstname(payURequestDTO.getApplicantName());
        paymentTransactionMas.setSendPhone(payURequestDTO.getMobNo());
        paymentTransactionMas.setSendEmail(payURequestDTO.getEmail());
        paymentTransactionMas.setLmodDate(new Date());
        paymentTransactionMas.setLgIpMac(Utility.getMacAddress());
        paymentTransactionMas.setSendUrl(payURequestDTO.getPgUrl());
        paymentTransactionMas.setSendKey(payURequestDTO.getKey());
        paymentTransactionMas.setSendSalt(payURequestDTO.getSalt());
        paymentTransactionMas.setSendHash(payURequestDTO.getHash());
        paymentTransactionMas.setSendSurl(payURequestDTO.getSuccessUrl());
        paymentTransactionMas.setPgType(String.valueOf(payURequestDTO.getBankId()));
        paymentTransactionMas.setPgSource(payURequestDTO.getPgName());
        paymentTransactionMas.setRecvStatus(MainetConstants.PAYMENT_STATUS.PENDING);
        paymentDAO.updateOnlineTransactionMas(paymentTransactionMas);
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void proceesPaymentTransactionAfterPayment(final HttpServletRequest httpServletRequest,
            final Map<String, String> responseMap) throws FrameworkException {

        final Long transId = Long.parseLong(responseMap.get(MainetConstants.BankParam.TXN_ID));

        final PaymentTransactionMas paymentTransactionMas = paymentDAO.getOnlineTransactionMasByTrackId(transId);

        if (paymentTransactionMas == null) {
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION,
                    "Could not find current transaction ! Please try again!");

            throw new FrameworkException("Could not find current transaction ! Please try again!");
        }

        paymentTransactionMas.setRecvStatus(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS));
        paymentTransactionMas.setRecvErrm(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ERR_STR));
        paymentTransactionMas.setRecvMode(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MODE));
        paymentTransactionMas
                .setRecvNetAmountDebit(Double.parseDouble(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.NET_AMT)));
        paymentTransactionMas.setRecvHash(responseMap.get(MainetConstants.BankParam.HASH));
        paymentTransactionMas.setUpdatedDate(new Date());
        paymentTransactionMas.setRecvBankRefNum(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.BNK_REF_NO));
        paymentTransactionMas.setRecvMihpayid(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRANS_ID));
        paymentTransactionMas.setPgSource(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC));
        paymentDAO.updateOnlineTransactionMas(paymentTransactionMas);

    }

    @Override
    @Transactional(readOnly = true)
    public Map<Long, String> getAllPgBank(final long orgid) throws FrameworkException {
        return paymentDAO.getAllPgBank(orgid);
    }

    @Transactional(readOnly = true)
    public String getServiceShortName(final Long smServiceId, final long orgid) {

        return paymentDAO.getServiceShortName(smServiceId, orgid);
    }

    /*
     * (non-Javadoc)
     * @see com.abm.mainetsource.payment.service.PaymentService# getOnlineTransactionMasByTrackId(java.lang.Long)
     */
    @Override
    @Transactional(readOnly = true)
    public PaymentTransactionMas getOnlineTransactionMasByTrackId(final Long trackId) {

        return paymentDAO.getOnlineTransactionMasByTrackId(trackId);
    }

    @Override
    public Map<String, String> genrateResponse(Map<String, String> responseMap, final String pgFlag,
            final String sessionAmount, final Long pgId, final Long orgId, final int LangId) {

        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.LANG, String.valueOf(LangId));
        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PG_ID, pgId.toString());
        setPgbankDeatilInMap(pgId, responseMap, orgId);

        if (responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.MSG)
                && pgFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.TECH_PROCESS)) {

            getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MSG), responseMap, pgFlag);
        }

        if (responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.MSG)
                && pgFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.MAHA_ONLINE)) {

            getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MSG), responseMap, pgFlag);

        }

        else if (responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.MSG)
                && pgFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.HDFC)) {
            getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MSG), responseMap, pgFlag);

        }

        else if (pgFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.PAYU)) {

            final String responseAmount = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.AMT);
            final String[] amount = responseAmount.split("\\.");
            final String mnt = amount[0];
            final String[] checkamount = sessionAmount.split("\\.");
            final String sesAmount = checkamount[0];
            if ((responseAmount != null) && !responseAmount.isEmpty() && mnt.equals(sesAmount)) {
                getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MSG), responseMap, pgFlag);
            } else {
                throw new FrameworkException("Some Problem Due To Security Reason...Amount Are Not Match");
            }

        } else if (pgFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCA) || pgFlag.equalsIgnoreCase(MainetConstants.PG_SHORTNAME.CCAIB)) {

            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.WORKING_KEY,
                    responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY));
            getPaymentResponseDTO(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ENCRYPTED_RESPONSE), responseMap,
                    pgFlag);
        }
        return responseMap;
    }

    private void getPaymentResponseDTO(final String responseString, Map<String, String> responseMap,
            final String pgName) {
        try {

            final PaymentStrategy paymentStrategy = PaymentBeanFactory.getInstance(pgName);
            responseMap = paymentStrategy.generatePaymentResponse(responseString, responseMap);
        } catch (final Exception e) {
            throw new FrameworkException("Exeception occur in getPaymentResponseDTO...", e);
        }

    }

    @Transactional(readOnly = true)
    private void setPgbankDeatilInMap(final Long bankId, final Map<String, String> responseMap, final Long orgId) {

        final List<PGBankParameter> pgBankParamDets = paymentDAO.getMerchantMasterParamByBankId(bankId, orgId);
        if ((pgBankParamDets != null) && !pgBankParamDets.isEmpty()) {
            for (final PGBankParameter pgBankParamDet : pgBankParamDets) {
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.KEY)) {
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.KEY, pgBankParamDet.getParaValue());

                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SALT)) {
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.IV, pgBankParamDet.getParaValue());
                }

                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.SCHEME_CODE)) {
                    if (pgBankParamDet.getParaValue() != null) {
                        responseMap.put(MainetConstants.BankParam.SCHEME_CODE, pgBankParamDet.getParaValue());
                    }
                }

                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.PRODUCTION)) {
                    if (pgBankParamDet.getParaValue() != null) {
                        responseMap.put(MainetConstants.BankParam.PRODUCTION, pgBankParamDet.getParaValue());
                    }
                }
                if (pgBankParamDet.getParName().equals(MainetConstants.BankParam.REQUESTTYPE)) {
                    if (pgBankParamDet.getParaValue() != null) {
                        responseMap.put(MainetConstants.BankParam.REQUESTTYPE, pgBankParamDet.getParaValue());
                    }
                }
            }
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PG_ID, bankId.toString());
        } else {
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR,
                    "Some problem facing for fatching Bank Parameters");
            throw new FrameworkException("Some problem facing for fatching Bank Parameters");
        }
    }

    /*
     * @Override
     * @Transactional public List<LookUp> getBankList(final String bankId, final int langId) { List<LookUp> list = new
     * ArrayList<>(); try { final List<PGPortalBankDetail> bankList = paymentDAO.getPGPortalBankList(bankId); LookUp lookup =
     * null; if ((bankList != null) && (bankList.size() != 0)) { list = new ArrayList<>(); for (final PGPortalBankDetail pg :
     * bankList) { lookup = new LookUp(); lookup.setLookUpId(pg.getBankCode()); if (langId == 1) {
     * lookup.setLookUpCode(pg.getBankName()); } else { lookup.setLookUpCode(pg.getBankNameMar()); } list.add(lookup); } } } catch
     * (final Exception exception) { throw new FrameworkException("Exception occur in getBankList ...", exception); } return list;
     * }
     */

    @Override
    public CommonChallanDTO updateReiceptData(final CommonChallanDTO offlineDTO) {
        try {
            @SuppressWarnings("unchecked")
            final LinkedHashMap<Long, Object> responseVo = (LinkedHashMap<Long, Object>) JersyCall
            		.callRestTemplateClient(offlineDTO, ServiceEndpoints.PAYMENT_URL.PAYMENT_RECEIPT_ENTRY);
    final String response = new JSONObject(responseVo).toString();
    return new ObjectMapper().readValue(response, CommonChallanDTO.class);
        } catch (final Exception exception) {
            throw new FrameworkException("Exception occur in updateReiceptData ...", exception);
        }

    }

	@Override
	public Map<String, String> finalResponsePage(final HttpServletRequest httpServletRequest, final String gatewayFlag) {

		ResponseEntity<?> responseEntity = null;
		Map<String, String> responseMap = new HashMap<>(0);
		Boolean isReachable = false;
		String paramName;
		String paramValue;
		if(valid(httpServletRequest)) {
		final Enumeration<String> paramNames = httpServletRequest.getParameterNames();
		while (paramNames.hasMoreElements()) {
			paramName = paramNames.nextElement();
			paramValue = httpServletRequest.getParameter(paramName);
			responseMap.put(paramName, paramValue);
		}
		responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BANK_GATEWAY_FLAG, gatewayFlag);
		
		final String jerseyUrl = JersyCall.getJerseyUrl(JERSEY_URL);
		if ((jerseyUrl != null) && !jerseyUrl.isEmpty()) {
			isReachable = JersyCall.pingURL(jerseyUrl, 2000);
		}
		if (isReachable) {
			responseEntity = JersyCall.callAnyRestTemplateClient(responseMap, ServiceEndpoints.CommonPaymentGateway.BANK_PAYMENT_POSTING);

			if ((responseEntity == null) || (responseEntity.getStatusCode() != HttpStatus.OK)) {
				LOG.error("********Error while Rest call: Response is not available while calling BANK_PAYMENT_POSTING URL*********");
				throw new FrameworkException("====Exception occur in finalResponsePage method====" + responseEntity);
			}
			try {
				Map<String, String> map = JersyCall.castResponse(responseEntity, Map.class);
				responseMap.clear();
				responseMap.putAll(map);
			} catch (Exception e) {
				throw new FrameworkException("Error Occurred during cast response map at payment response ", e);
			}
		} else {
			LOG.error("********Bill has been Paid. Bank Response is successfully updated in Aqua*********");
		}
		}
		return responseMap;
	}
  
    @Override
    @Transactional
    public void sendSMSandEMail(final Map<String, String> responseMap) {

        final SMSAndEmailDTO dto = new SMSAndEmailDTO();
        dto.setEmail(responseMap.get(MainetConstants.BankParam.EMAIL));
        dto.setAppNo(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.APPLICATION_NO));
        dto.setMobnumber(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.PHONE_NO));
        dto.setAppName(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.OWNER_NAME));
        dto.setAppAmount(responseMap.get(MainetConstants.BankParam.AMT));
        dto.setDeptShortCode(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.UDF5));
        dto.setServiceUrl(responseMap.get(MainetConstants.BankParam.UDF3));
        dto.setLangId(Integer.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.LANG)));
        dto.setV_muncipality_name(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ORGNAME));
        dto.setTemplateType(MainetConstants.PAYMENT.OFFLINE);
        dto.setTransactionType(MainetConstants.PAYMENT.ONLINE);
        ismsAndEmailService.sendEmailAndSMS(dto,
                Long.valueOf(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ORGID)));
    }

    @Override
    @Transactional
    public void canceTransactionBeforePayment(HttpServletRequest httpServletRequest, PaymentRequestDTO payURequestDTO)
            throws FrameworkException {
        final PaymentTransactionMas paymentTransactionMas = paymentDAO
                .getOnlineTransactionMasByTrackId(payURequestDTO.getTxnid());
        paymentTransactionMas.setRecvStatus(MainetConstants.PAYU_STATUS.CANCEL);
        paymentDAO.updateOnlineTransactionMas(paymentTransactionMas);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentTransactionMas> getPaymentMasterListById(Long tranCmId) {
        return paymentDAO.getPaymentMasterListById(tranCmId);
    }

	@Override
	@Transactional(readOnly = true)
	public List<VendorMasterDTO> getAllVendors() {
		List<VendorMasterDTO> vendorList = new ArrayList();
		List<Object[]> dataList = paymentDAO.getAllVendors();
		if (dataList != null && !dataList.isEmpty()) {
			VendorMasterDTO masterDTO = null;
			for (Object[] data : dataList) {
				masterDTO = new VendorMasterDTO();
				if (data[0] != null) {
					masterDTO.setVendorId(Long.valueOf(data[0].toString()));
				}
				if (data[1] != null) {
					masterDTO.setVendorCode(data[1].toString());
				}
				if (data[2] != null) {
					masterDTO.setVendorName(data[2].toString());
				}
				if (data[3] != null) {
					masterDTO.setVendorMobNo(data[3].toString());
				}
				if (data[4] != null) {
					masterDTO.setVendorEmailId(data[4].toString());
				}
				vendorList.add(masterDTO);
			}
		}
		return vendorList;
	}

	@Override
	public Map<String, String> doFinalPayment(Map<String, String> responseMap, String gatewayFlag) {
		ResponseEntity<?> responseEntity = null;		
		Boolean isReachable = false;
		responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BANK_GATEWAY_FLAG, gatewayFlag);		
		final String jerseyUrl = JersyCall.getJerseyUrl(JERSEY_URL);
		if ((jerseyUrl != null) && !jerseyUrl.isEmpty()) {
			isReachable = JersyCall.pingURL(jerseyUrl, 2000);
		}
		if (isReachable) {
			responseEntity = JersyCall.callAnyRestTemplateClient(responseMap, ServiceEndpoints.CommonPaymentGateway.BANK_PAYMENT_POSTING);

			if ((responseEntity == null) || (responseEntity.getStatusCode() != HttpStatus.OK)) {
				LOG.error("********Error while Rest call: Response is not available while calling BANK_PAYMENT_POSTING URL*********");
				throw new FrameworkException("====Exception occur in finalResponsePage method====" + responseEntity);
			}
			try {
				Map<String, String> map = JersyCall.castResponse(responseEntity, Map.class);
				responseMap.clear();
				responseMap.putAll(map);
			} catch (Exception e) {
				throw new FrameworkException("Error Occurred during cast response map at payment response ", e);
			}
		} else {
			LOG.error("********Bill has been Paid. Bank Response is successfully updated in Aqua*********");
		}
		return responseMap;
	}
	
	private boolean valid(final HttpServletRequest request) {
    	return true;
    }
}
