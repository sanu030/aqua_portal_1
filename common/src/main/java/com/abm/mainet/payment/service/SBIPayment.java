package com.abm.mainet.payment.service;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;

import org.apache.log4j.Logger;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.payment.dto.PaymentRequestDTO;
import com.toml.dp.util.AES128Bit;

public class SBIPayment implements PaymentStrategy {
    protected Logger LOG = Logger.getLogger(SBIPayment.class);

    @Override
    public PaymentRequestDTO generatePaymentRequest(PaymentRequestDTO payURequestDTO) throws FrameworkException {

        LOG.info("Start of generatePaymentRequest in SBI Payment Class");

        try {
            if (payURequestDTO.getMerchantId() != null && payURequestDTO.getKey() != null) {
                UUID customerId = UUID.randomUUID();
                String seperator = "|";
                String otherDetails = payURequestDTO.getApplicantName() + "~" + payURequestDTO.getMobNo() + "~"
                        + payURequestDTO.getEmail() + "~" +
                        payURequestDTO.getUdf1() + "~" + payURequestDTO.getUdf2() + "~" + payURequestDTO.getUdf3() + "~"
                        + payURequestDTO.getUdf5() + "~" +
                        payURequestDTO.getUdf6() + "~" + payURequestDTO.getUdf7();

                StringBuilder reqParam = new StringBuilder();
                reqParam.append(payURequestDTO.getMerchantId()).append(seperator);
                reqParam.append(payURequestDTO.getRequestType()).append(seperator);
                reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.MERCHANT_COUNTRY).append(seperator);
                reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.CRN).append(seperator);
                reqParam.append(payURequestDTO.getDueAmt()).append(seperator);
                reqParam.append(otherDetails).append(seperator);
                reqParam.append(payURequestDTO.getSuccessUrl()).append(seperator);
                reqParam.append(payURequestDTO.getFailUrl()).append(seperator);
                reqParam.append(payURequestDTO.getSchemeCode()).append(seperator);
                reqParam.append(payURequestDTO.getTxnid()).append(seperator);
                reqParam.append(customerId).append(seperator);
                reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.PAYMODE).append(seperator);
                reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.ACCES_MEDIUM_TXN_SOURCE).append(seperator);
                reqParam.append(MainetConstants.PG_REQUEST_PROPERTY.ACCES_MEDIUM_TXN_SOURCE);

                String encryTrans = AES128Bit.encrypt(reqParam.toString(), payURequestDTO.getKey());
                LOG.info("Request parameters of SBI:: " + reqParam.toString());
                if (encryTrans != null && !encryTrans.isEmpty()) {
                    encryTrans = encryTrans.replaceAll("\n", "");
                    payURequestDTO.setHash(encryTrans);
                    payURequestDTO.setPayRequestMsg(encryTrans);
                    LOG.info("Single Encrypted request String" + encryTrans);
                } else {
                    LOG.error("SBI Encrption jar are not working properly");
                    throw new FrameworkException("SBI Encrption jar are not working properly");
                }

                LOG.info("End  the genreatePaymentRequest() in SBIPayment calss ");

            } else {
                LOG.error("Key and merchantID  are not found -----");
                throw new FrameworkException("Payment Required parameter are not fetch from tables");
            }
        } catch (Exception exception) {
            LOG.error(" Exception occur in genreatePaymentRequest in SBIPayment", exception);
            throw new FrameworkException("Exception occur in genreatePaymentRequest ...", exception);
        }
        return payURequestDTO;
    }

    @Override
    public Map<String, String> generatePaymentResponse(String responseString, Map<String, String> responseMap)
            throws FrameworkException {
        LOG.info("Start generatePaymentResponse of SBI ");

        if (responseString != null && responseMap.size() != 0) {
            String response = AES128Bit.decrypt(responseString, responseMap.get(MainetConstants.REQUIRED_PG_PARAM.KEY));

            if (response != null) {
                LOG.info("Decrypted Response of SBI :: " + response);
                List<String> resString = Arrays.asList(response.split("\\|"));

                if (resString.size() != 0) {

                    if (resString.get(2).equals(MainetConstants.PAYU_STATUS.SUCCESS)) {
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, MainetConstants.PAYU_STATUS.SUCCESS);
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.FIELD9,
                                MainetConstants.PAYU_STATUS.SUCCESS.toUpperCase());
                    } else {
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, resString.get(2));
                        responseMap.put(MainetConstants.REQUIRED_PG_PARAM.FIELD9, resString.get(2));
                    }

                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID, resString.get(0));
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.TRANS_ID, resString.get(1));
                    /*
                     * responseMap.put(MainetConstants.REQUIRED_PG_PARAM.STATUS, resString.get(2));
                     * responseMap.put(MainetConstants.REQUIRED_PG_PARAM.FIELD9, resString.get(2));
                     */
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.AMT, resString.get(3));
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.NET_AMT, resString.get(3));
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.CURRENCYNAME, resString.get(4));
                    responseMap.put(MainetConstants.OrgMaster.MODE, resString.get(5));
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.MSG, resString.get(7));
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BANKID, resString.get(8));
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.BNK_REF_NO, resString.get(9));
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PAYDATE, resString.get(10));
                    responseMap.put(MainetConstants.BankParam.HASH, responseString);
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PAY_SRC, MainetConstants.PG_SHORTNAME.SBIEPAY);

                    String otherDetails[] = resString.get(6).split("\\~");

                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.OWNER_NAME, otherDetails[0]);
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.PHONE_NO, otherDetails[1]);
                    responseMap.put(MainetConstants.BankParam.EMAIL, otherDetails[2]);
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF1, otherDetails[3]);
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF2, otherDetails[4]);
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF3, otherDetails[5]);
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF5, otherDetails[6]);
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF6, otherDetails[7]);
                    responseMap.put(MainetConstants.REQUIRED_PG_PARAM.UDF7, otherDetails[8]);

                    if (responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS)
                            .equalsIgnoreCase(MainetConstants.COMMON_STATUS.FAIL)) {
                        Properties prop = new Properties();

                        try {
                            prop.load(Thread.currentThread().getContextClassLoader()
                                    .getResourceAsStream("/sbiErrorLog.properties"));
                            String key = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.MSG).replaceAll("\\s+", "");
                            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ERR_STR, prop.getProperty(key));

                            LOG.info("Failure Reason of SBI ::" + prop.getProperty(key));

                        } catch (IOException e) {
                            LOG.error("Error while loading error Property file of SBI", e);
                        }
                    }

                }
            } else {
                LOG.error("Problem in Decryption of Response in SBI");
                throw new FrameworkException("Response string are not correct SBI");
            }

        } else {
            LOG.error("Response string are not correct SBI ");
            throw new FrameworkException("Response string are not correct SBI");
        }

        return responseMap;
    }

}
