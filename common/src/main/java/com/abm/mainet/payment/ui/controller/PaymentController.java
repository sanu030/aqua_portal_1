package com.abm.mainet.payment.ui.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.ServletSecurity.TransportGuarantee;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.jfree.util.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.json.MappingJackson2JsonView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.ui.controller.AbstractController;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.integration.ws.JersyCall;
import com.abm.mainet.payment.dto.PaymentRequestDTO;
import com.abm.mainet.payment.ui.model.PaymentModel;

/**
 *
 * @author umashanker.kanaujiya
 *
 */
@ServletSecurity(httpMethodConstraints = {
        @HttpMethodConstraint(value = "POST", transportGuarantee = TransportGuarantee.CONFIDENTIAL) })
@Primary @Controller
@RequestMapping("PaymentController.html")
public class PaymentController extends AbstractController<PaymentModel> {
	
    public static final Logger LOG = LoggerFactory.getLogger(PaymentController.class);

    @RequestMapping(params = "redirectDTO", method = RequestMethod.GET)
    public ModelAndView showPayMentDetailForm(
            @ModelAttribute("payRequestDTO") final PaymentRequestDTO paymentRequestDTO,
            final BindingResult mapping1BindingResult, final HttpServletRequest httpServletRequest) {
    	sessionCleanup(httpServletRequest);
        bindModel(httpServletRequest);
        ModelAndView mv = null;

        getModel().setPaymentRequestDTO(paymentRequestDTO);
        getModel().setOfflineDTO(paymentRequestDTO.getRecieptDTO());
        if (httpServletRequest.getMethod().equalsIgnoreCase(RequestMethod.GET.name())) {
            mv = new ModelAndView("PayFormDetail", MainetConstants.REQUIRED_PG_PARAM.COMMAND, paymentRequestDTO);
        }
        if (httpServletRequest.getMethod().equalsIgnoreCase(RequestMethod.POST.name())) {
            mv = new ModelAndView("PayFormDetailPostLogin", MainetConstants.REQUIRED_PG_PARAM.COMMAND, paymentRequestDTO);
        }
        return mv;
    }

    @RequestMapping(params = "confirm", method = RequestMethod.POST)
    public ModelAndView confirmPayment(@ModelAttribute("command") final PaymentRequestDTO paymentRequestDTO,
            final HttpServletRequest httpServletRequest) {
        ModelAndView modelAndView = null;
        bindModel(httpServletRequest);
        getModel().setOwnerName(paymentRequestDTO.getApplicantName());
        getModel().setPgId(paymentRequestDTO.getBankId());
        if (paymentRequestDTO.getOrgId() == null) {
        getModel().setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
        } else {
            getModel().setOrgId(paymentRequestDTO.getOrgId());
        }
        if (UserSession.getCurrent().getLanguageId() == 1) {
            getModel().setOrgName(UserSession.getCurrent().getOrganisation().getONlsOrgname());
        } else {
            getModel().setOrgName(UserSession.getCurrent().getOrganisation().getONlsOrgnameMar());
        }
        getModel().setLangId(UserSession.getCurrent().getLanguageId());
        if (paymentRequestDTO.getEmail() != null) {
            getModel().setEmailId(paymentRequestDTO.getEmail());
        }
        if (paymentRequestDTO.getMobNo() != null) {
            getModel().setMobNo(paymentRequestDTO.getMobNo());
        }
        final PaymentRequestDTO payRequestDTO = getModel().getPaymentRequestDTO();
        try {
            payRequestDTO.setBankId(paymentRequestDTO.getBankId());
            payRequestDTO.setMobNo(paymentRequestDTO.getMobNo());
            payRequestDTO.setEmail(paymentRequestDTO.getEmail());
            payRequestDTO.setApplicantName(paymentRequestDTO.getApplicantName());

            if (getModel().processPayUTransactionBeforePayment(httpServletRequest, payRequestDTO)) {

                switch (payRequestDTO.getPgName()) {

                case MainetConstants.PG_SHORTNAME.PAYU:
                    modelAndView = new ModelAndView(MainetConstants.REQUIRED_PG_PARAM.PAYU,
                            MainetConstants.REQUIRED_PG_PARAM.COMMAND, payRequestDTO);
                    break;
                case MainetConstants.PG_SHORTNAME.TECH_PROCESS:
                    modelAndView = new ModelAndView(MainetConstants.REQUIRED_PG_PARAM.TP,
                            MainetConstants.REQUIRED_PG_PARAM.COMMAND, payRequestDTO);
                    break;
                case MainetConstants.PG_SHORTNAME.MAHA_ONLINE:
                    modelAndView = new ModelAndView(MainetConstants.REQUIRED_PG_PARAM.MOL,
                            MainetConstants.REQUIRED_PG_PARAM.COMMAND, payRequestDTO);
                    break;
                case MainetConstants.PG_SHORTNAME.HDFC:
                    modelAndView = new ModelAndView(MainetConstants.REQUIRED_PG_PARAM.HDFC,
                            MainetConstants.REQUIRED_PG_PARAM.COMMAND, payRequestDTO);
                    break;
                //Using CCA case for Bank of Baroda implementation    
                case MainetConstants.PG_SHORTNAME.CCA:
                    modelAndView = new ModelAndView(MainetConstants.REQUIRED_PG_PARAM.CCA,
                            MainetConstants.REQUIRED_PG_PARAM.COMMAND, payRequestDTO);
                    break;
                case MainetConstants.PG_SHORTNAME.CCAIB:
                    modelAndView = new ModelAndView(MainetConstants.REQUIRED_PG_PARAM.CCA,
                            MainetConstants.REQUIRED_PG_PARAM.COMMAND, payRequestDTO);
                    break;
                /*
                 * one case of SBI
                 */
                case MainetConstants.PG_SHORTNAME.SBIEPAY:
                    modelAndView = new ModelAndView(MainetConstants.REQUIRED_PG_PARAM.SBI,
                            MainetConstants.REQUIRED_PG_PARAM.COMMAND, payRequestDTO);
                    break;
                    
                case MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA:
                    modelAndView = new ModelAndView(MainetConstants.REQUIRED_PG_PARAM.BOM,
                            MainetConstants.REQUIRED_PG_PARAM.COMMAND, payRequestDTO);
                    break;
                    
                case MainetConstants.PG_SHORTNAME.CREDIT_NOTE:
                	this.getModel().fetchAllVendors();
                    modelAndView = new ModelAndView(MainetConstants.REQUIRED_PG_PARAM.CREDITNOTE,
                            MainetConstants.REQUIRED_PG_PARAM.COMMAND, this.getModel());
                    break;

                }
                return modelAndView;
            }
        } catch (final Exception exception) {
            LOG.error(MainetConstants.ERROR_OCCURED, exception);
            final Map<String, String> responseMap = new HashMap<>(0);

            if (paymentRequestDTO.getErrorCause() == null) {
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION, "Tecnical issue with payment gateway!");
            } else {
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION, payRequestDTO.getErrorCause());
            }

            return paymentExceptionView(responseMap);

        }
        return new ModelAndView("PayFormDetail", MainetConstants.REQUIRED_PG_PARAM.COMMAND, paymentRequestDTO);
    }

    private ModelAndView paymentExceptionView(final Map<String, String> responseMap) {
        return new ModelAndView("payExceptionView", MainetConstants.REQUIRED_PG_PARAM.COMMAND, responseMap);
    }

    @RequestMapping(params = "failPayU", method = RequestMethod.POST)
    public ModelAndView failurePayment(final HttpServletRequest httpServletRequest) {

        return processPayResponse("failPayU", MainetConstants.PG_SHORTNAME.PAYU, httpServletRequest);
    }

    @RequestMapping(params = "cancelPayU", method = RequestMethod.POST)
    public ModelAndView cencalPayment(final HttpServletRequest httpServletRequest) {

        return processPayResponse("cancelPayU", MainetConstants.PG_SHORTNAME.PAYU, httpServletRequest);
    }

    @RequestMapping(params = "payuSuccess", method = RequestMethod.POST)
    public ModelAndView suceessPayUPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.PAYU, httpServletRequest);
    }

    @RequestMapping(params = "payuCancel", method = RequestMethod.POST)
    public ModelAndView cancelPayUPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("cancelPayU", MainetConstants.PG_SHORTNAME.PAYU, httpServletRequest);
    }

    @RequestMapping(params = "payuFail", method = RequestMethod.POST)
    public ModelAndView failPayUPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("failPayU", MainetConstants.PG_SHORTNAME.PAYU, httpServletRequest);
    }

    @RequestMapping(params = "tpSuccess", method = RequestMethod.POST)
    public ModelAndView suceessTpPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.TECH_PROCESS, httpServletRequest);
    }

    @RequestMapping(params = "tpFail", method = RequestMethod.POST)
    public ModelAndView failTpPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("failPayU", MainetConstants.PG_SHORTNAME.TECH_PROCESS, httpServletRequest);
    }

    @RequestMapping(params = "tpCancel", method = RequestMethod.POST)
    public ModelAndView cancelsTpPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("cancelPayU", MainetConstants.PG_SHORTNAME.TECH_PROCESS, httpServletRequest);
    }

    @RequestMapping(params = "mhSuccess", method = RequestMethod.POST)
    public ModelAndView suceessMHPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.MAHA_ONLINE, httpServletRequest);
    }

    @RequestMapping(params = "mhFail", method = RequestMethod.POST)
    public ModelAndView failMHPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("failPayU", MainetConstants.PG_SHORTNAME.MAHA_ONLINE, httpServletRequest);
    }

    @RequestMapping(params = "mhCancel", method = RequestMethod.POST)
    public ModelAndView cancelMHPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("cancelPayU", MainetConstants.PG_SHORTNAME.MAHA_ONLINE, httpServletRequest);
    }

    @RequestMapping(params = "hdfcSuccess", method = RequestMethod.POST)
    public ModelAndView suceessHDFCPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.HDFC, httpServletRequest);
    }

    @RequestMapping(params = "hdfcFail", method = RequestMethod.POST)
    public ModelAndView failHDFCPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("failPayU", MainetConstants.PG_SHORTNAME.HDFC, httpServletRequest);
    }

    @RequestMapping(params = "hdfcCancel", method = RequestMethod.POST)
    public ModelAndView cancelHDFCPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("cancelPayU", MainetConstants.PG_SHORTNAME.HDFC, httpServletRequest);
    }

    @RequestMapping(params = "hdfcCCARedirect", method = RequestMethod.POST)
    public ModelAndView suceessHdfcCCAPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.CCA, httpServletRequest);
    }

    @RequestMapping(params = "hdfcCCAcancel", method = RequestMethod.POST)
    public ModelAndView cancelHdfcCCAPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("cancelPayU", MainetConstants.PG_SHORTNAME.CCA, httpServletRequest);
    }
    
    @RequestMapping(params = "bomSuccess", method = RequestMethod.POST)
    public ModelAndView bomRedirect(final HttpServletRequest httpServletRequest) {
        return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA, httpServletRequest);
    }

    @RequestMapping(params = "bomFail", method = RequestMethod.POST)
    public ModelAndView bomCancel(final HttpServletRequest httpServletRequest) {
        return processPayResponse("cancelPayU", MainetConstants.PG_SHORTNAME.BANK_OF_MAHARASHTRA, httpServletRequest);
    }

    /*
     * cancel and sucess url mapping for SBI
     */
    @RequestMapping(params = "sbiSuccessUrl", method = RequestMethod.POST)
    public ModelAndView successSBICCAPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.SBIEPAY, httpServletRequest);
    }

    @RequestMapping(params = "sbiFailUrl", method = RequestMethod.POST)
    public ModelAndView failSBICCAPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("failPayU", MainetConstants.PG_SHORTNAME.SBIEPAY, httpServletRequest);
    }
        
    //Bank of Baroda After Payment URLs using CCA
    @RequestMapping(params = "bobCCASuccess", method = RequestMethod.POST)
    public ModelAndView successBobCCAPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.CCA, httpServletRequest);
    }

    @RequestMapping(params = "bobCCAFail", method = RequestMethod.POST)
    public ModelAndView failBobCCAPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("failPayU", MainetConstants.PG_SHORTNAME.CCA, httpServletRequest);
    }
    
    @RequestMapping(params = "iBCCASuccess", method = RequestMethod.POST)
    public ModelAndView successIBCCAPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("successPayU", MainetConstants.PG_SHORTNAME.CCA, httpServletRequest);
    }

    @RequestMapping(params = "iBCCAFail", method = RequestMethod.POST)
    public ModelAndView failIBCCAPayment(final HttpServletRequest httpServletRequest) {
        return processPayResponse("failPayU", MainetConstants.PG_SHORTNAME.CCA, httpServletRequest);
    }

    /*
     * @RequestMapping(params = "hdfcCCAfail", method = RequestMethod.POST) public ModelAndView failHdfcCCAPayment(final
     * HttpServletRequest httpServletRequest) { return processPayResponse("failPayU", MainetConstants.PG_SHORTNAME.CCA,
     * httpServletRequest); }
     */

    private ModelAndView processPayResponse(String viewName, final String gatewayFlag,
            final HttpServletRequest httpServletRequest) {
        Map<String, String> responseMap = new HashMap<>(0);
        CommonChallanDTO offlineDto = null;
        try {
            responseMap = getModel().capturePayUResponseInMapFromRequest(httpServletRequest, gatewayFlag,
                    getModel().getOrgId(), getModel().getLangId());

            if (responseMap == null) {
                responseMap = new HashMap<>(0);
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION, "Problem during redirecting from payU!");
                throw new FrameworkException("Problem during redirecting from payU!");
            }

            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.OWNER_NAME, getModel().getOwnerName());
            if ((getModel().getApmApplicationId() != 0) && (getModel().getServiceId() != null)) {
                // get applicationId and serviceId from Model
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.APPLICATION_NO,
                        Long.valueOf(getModel().getApmApplicationId()).toString());
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.SERVICE_ID, getModel().getServiceId().toString());
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGNAME,
                        Long.valueOf(getModel().getApmApplicationId()).toString());
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.REF_NUMBER,
                		getModel().getOfflineDTO().getReferenceNo());
                
                
                
            } else { // get applicationId and serviceId from Payment response
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.APPLICATION_NO,
                        responseMap.get(MainetConstants.REQUIRED_PG_PARAM.UDF2).toString());
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.SERVICE_ID,
                        responseMap.get(MainetConstants.REQUIRED_PG_PARAM.UDF1).toString());
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.REF_NUMBER,
                		getModel().getOfflineDTO().getReferenceNo());
               
            }
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.APP_ID_LABEL,
                    getApplicationSession().getMessage("common.payment.applNo"));
            if ((responseMap.get(MainetConstants.BankParam.EMAIL) == null) && (getModel().getEmailId() != null)) {
                responseMap.put(MainetConstants.BankParam.EMAIL, getModel().getEmailId());
            }
            if ((responseMap.get(MainetConstants.BankParam.PHONE) == null) && (getModel().getMobNo() != null)) {
                responseMap.put(MainetConstants.BankParam.PHONE, getModel().getMobNo());
            }
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGID, getModel().getOrgId().toString());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.ORGNAME, getModel().getOrgName());
            responseMap.put(MainetConstants.BankParam.PROD_INFO, getModel().getServiceName());

            if (MainetConstants.PAYU_STATUS.SUCCESS
                    .equalsIgnoreCase(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS))) {
                final Long payId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_SERVICES_CODE,
                        MainetConstants.PAY_PREFIX.PREFIX_VALUE).getLookUpId();
                getModel().getOfflineDTO().setPayModeIn(payId);
              //  long txnid =0;
                getModel().getOfflineDTO().setTxnId(Long.parseLong(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID)));
              //  getModel().getOfflineDTO().setBankaAccId(Long.parseLong(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.TRACK_ID)));
                getModel().getOfflineDTO().setPaymentStatus(MainetConstants.PAYU_STATUS.SUCCESS);
                
                
                 offlineDto  = getModel().updateReiceptData(getModel().getOfflineDTO());
           
            } else {
                getModel().getOfflineDTO().setPaymentStatus(MainetConstants.PAYU_STATUS.FAIL);
                final ResponseEntity<?> responseEntity = JersyCall.callAnyRestTemplateClient(getModel().getOfflineDTO(),
                        ServiceEndpoints.PAYMENT_URL.PAYMENT_RECEIPT_FAILURE);
                if (responseEntity.getStatusCode() == HttpStatus.INTERNAL_SERVER_ERROR) {
                    Log.error("Exception occured while updating payment failure details");
                }
            }
            if ((MainetConstants.PAYU_STATUS.FAIL
                    .equalsIgnoreCase(responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS)))
                    && (viewName.equals("successPayU"))) {
                viewName = "failPayU";
            }
 
         
            getModel().processPayUTransactionAfterPayment(httpServletRequest, responseMap);
           
       
          
           /* getModel().sendSMSandEMail(responseMap);*/
             if (offlineDto!=null) {
            	 
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.Receipt_No, offlineDto.getRmRcptno());
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.Connection_No, offlineDto.getConnectionNo());
            if(!offlineDto.getRecptIdAndNum().isEmpty()) {
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.RecptIdAndNum, offlineDto.getRecptIdAndNum().entrySet().iterator().next().getKey());
            }
            responseMap.put(MainetConstants.REQUIRED_PG_PARAM.RECEIPT_TYPE, offlineDto.getApplicationType());
       /*offlineDto.getRecptIdAndNum().keySet().stream().findFirst().get();*/
             }
            return new ModelAndView(viewName, MainetConstants.REQUIRED_PG_PARAM.COMMAND, responseMap);

        } catch (final RuntimeException e) {

            Log.error("Some Exception occured in : " + this.getClass() + " :", e);

            if (!responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION)) {
                responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION, "Tecnical issue with payment gateway!");
                
               
            }

            return paymentExceptionView(responseMap);
        } finally {
            sessionCleanup(httpServletRequest);
        }
    }

   

	@RequestMapping(params = "cancelTransaction", method = { RequestMethod.POST })
    public ModelAndView cancelTransaction(final HttpServletRequest httpServletRequest) {

        bindModel(httpServletRequest);
        PaymentRequestDTO payURequestDTO = this.getModel().getPaymentRequestDTO();
        boolean cancelFlag = this.getModel().cancelTransactionBeforePayment(httpServletRequest, payURequestDTO);
        String respMsg = "";
        if (cancelFlag) {
            respMsg = getApplicationSession().getMessage("common.payment.cancel");
        }
        return new ModelAndView(new MappingJackson2JsonView(), MainetConstants.REQUIRED_PG_PARAM.ERR_MSG, respMsg);
    }
	
	@RequestMapping(params = "sendOtpToVendor", method = RequestMethod.POST)
    public @ResponseBody boolean sendOtpToVendor(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		return getModel().generateOTP();
		}
	
	@RequestMapping(params = "authenticateOtp", method = RequestMethod.POST)
    public ModelAndView authenticateOtp(final HttpServletRequest httpServletRequest) {
		bindModel(httpServletRequest);
		getModel().authenticateOTP();		
		return new ModelAndView("redirectToCreditNoteform", MainetConstants.REQUIRED_PG_PARAM.COMMAND,
				this.getModel());
	}
	
    @RequestMapping(params = "fetchVendorData", method = RequestMethod.POST)
    @ResponseBody
    public List<String> fetchPlumberData(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam("vendorId") Long vendorId) {
        List<String> details = new ArrayList<>();
        getModel().getVendorMasterDTOList().forEach(vendor -> {
            if (vendor.getVendorId().equals(vendorId)) {
            	if(vendor.getVendorMobNo()!=null && vendor.getVendorEmailId()!=null)
                //details.put(vendor.getVendorMobNo().replaceAll(".(?=.{4})", "*"), vendor.getVendorEmailId().replaceAll("(?<=.{2}).(?=[^@]*?.@)", "*"));//masking logic
            		details.add(vendor.getVendorMobNo().replaceAll(".(?=.{4})", "*"));
            	details.add(vendor.getVendorEmailId().replaceAll("(?<=.{2}).(?=[^@]*?.@)", "*"));
            	details.add(vendor.getVendorName());
            }
        });
        return details;
    }
    
    @RequestMapping(params = "doFinalPayment", method = RequestMethod.POST)
 	public ModelAndView processPaymentResponse(final HttpServletRequest httpServletRequest) {
		Map<String, String> responseMap = new HashMap<>(0);
		String finalPaymentStatus = "";
		String viewName="successPayU";
		try {
			responseMap = this.getModel().dofinalPayment();
			if (responseMap != null) {
				finalPaymentStatus = responseMap.get(MainetConstants.REQUIRED_PG_PARAM.STATUS);
				if (MainetConstants.PAYU_STATUS.SUCCESS.equalsIgnoreCase(finalPaymentStatus) && viewName.equals("successPayU")) {
					responseMap.put(MainetConstants.REQUIRED_PG_PARAM.APP_ID_LABEL, getApplicationSession().getMessage("common.payment.success"));
					responseMap.put(MainetConstants.BankParam.TXN_ID, MainetConstants.PG_REQUEST_PROPERTY.MCGM+String.valueOf(responseMap.get(MainetConstants.BankParam.TXN_ID)));
					
					LOG.error("This Request has been succesfully processed");
				}
				if (MainetConstants.PAYU_STATUS.FAIL.equalsIgnoreCase(finalPaymentStatus)
						|| MainetConstants.PAYU_STATUS.ABORTED.equalsIgnoreCase(finalPaymentStatus)) {

					LOG.error("This Request has been failed. Reason :" + responseMap.get(MainetConstants.REQUIRED_PG_PARAM.ERR_STR));

					if (viewName.equals("successPayU") || viewName.equals("failPayU"))
						viewName = "failPayU";
					else
						viewName = "cancelPayU";
				}

			} else {
				Log.error("Exception occured while updating payment failure details");
				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION, "There is a Technical Error");
				return paymentExceptionView(responseMap);
			}
			return new ModelAndView(viewName, MainetConstants.REQUIRED_PG_PARAM.COMMAND, responseMap);

		} catch (final RuntimeException e) {
			LOG.error("Error Occurred in processPayResponse method " + this.getClass() + " :", e);

			if (!responseMap.containsKey(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION)) {
				responseMap.put(MainetConstants.REQUIRED_PG_PARAM.EXCEPTION, "There is a Technical Error");
			}
			return paymentExceptionView(responseMap);

		} finally {
			sessionCleanup(httpServletRequest);
		}
	}
}
