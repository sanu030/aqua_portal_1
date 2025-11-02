
package com.abm.mainet.water.ui.model;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.PrefixConstants;
import com.abm.mainet.common.domain.Department;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.domain.ServiceMaster;
import com.abm.mainet.common.dto.ApplicantDetailDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.RequestDTO;
import com.abm.mainet.common.dto.TbBillMas;
import com.abm.mainet.common.service.IDepartmentService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.payment.dto.PaymentRequestDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.WaterBillTaxDTO;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.service.IWaterBillPaymentService;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;

/**
 * @author Rahul.Yadav
 *
 */
/**
 * @author kemburu.jagadeesh
 *
 */
@Primary @Component
@Scope(value = "session")
public class WaterBillPaymentModel extends AbstractFormModel {

    private static final long serialVersionUID = 7613524106924997028L;

    protected final Logger logger = Logger.getLogger(this.getClass());

    @Autowired
    private IWaterBillPaymentService iWaterBillPaymentService;

    @Autowired
    private IDepartmentService deptService;
    
    @Autowired
    private INewWaterConnectionService newWaterService;

    private TbBillMas billMas = null;

    private Double payAmount;
    
    private Double totalPayAmount;

    private PortalService portalService = null;

    private List<WaterBillTaxDTO> taxes = null;

    List<TbBillMas> billMasterList = new ArrayList<>();

    private String ccnNumber;

    private String message = null;

    private String advancePayment = null;
    private Long applicationNo = null;

    private Double rebateAmount;

    private Double excessAmount;

    private double balanceExcessAmount;

    private Long csIdn;

    private String bmEntryFlag;

    private ServiceMaster service = null;

    private String csName;

    private Long collectionType;

    private Long txnId;

    private List<TbBillMas> billMasList = null;

    private BigDecimal totalPaidAmount;
    
    

    private String recptNo;

    private HashMap<Long, String> recptIdAndNum = new HashMap<>();

    private Double balAmount;

    private String requestParam;

    private String tranFailure;

    String grpCategryCode;

    private String pgUrl;

    private String fifo;
    
    private BigDecimal abhayYojnaPaidAmount;

    private BigDecimal abhayYojnaExemtedAmount;
    
    private boolean isAbhayYojnaActive;
    
    private boolean isMobileTransaction = false;
    
    private Double totalOutstandingAmount;
    
    private String dishonoureFlag;
   
	public Double getTotalOutstandingAmount() {
		return totalOutstandingAmount;
	}

	public void setTotalOutstandingAmount(Double totalOutstandingAmount) {
		this.totalOutstandingAmount = totalOutstandingAmount;
	}

	public double getBalanceExcessAmount() {
        return balanceExcessAmount;
    }

    public void setBalanceExcessAmount(final double balanceExcessAmount) {
        this.balanceExcessAmount = balanceExcessAmount;
    }

    public boolean getBillPaymentData() throws JsonParseException, JsonMappingException, IOException {
        setMessage(null);
        setBillMas(new TbBillMas());
        setApplicationNo(null);
        setExcessAmount(null);
        setRebateAmount(null);
        setBalanceExcessAmount(0d);
        Long csId= null;
        setTaxes(new ArrayList<WaterBillTaxDTO>(0));
        final TbBillMas entity = getBillMas();
        if (getCcnNumber() == null || getCcnNumber().isEmpty()) {
            addValidationError(getAppSession().getMessage("water.billPayment.search"));
        }

        if (hasValidationErrors()) {
            return false;
        }
        Long orgid = UserSession.getCurrent().getOrganisation().getOrgid();
        
        TbWtCsmrInfoDTO csmrDto= newWaterService.getConsumerDetailsByccnNo(getCcnNumber(), orgid);
        if (csmrDto.getCsCcn() == null || csmrDto.getCsCcn().isEmpty()) {
        	 addValidationError(getAppSession().getMessage("water.billPayment.search.ccnNo"));
        }
        if (hasValidationErrors()) {
            return false;
        }
        List<TbBillMas> billList = iWaterBillPaymentService.getBillMasterListByCsidn(getCcnNumber(), orgid);
        boolean dishnrFlag = billList.stream().anyMatch(flag -> flag.getBmbillPrint().equals("Y"));
        if (dishnrFlag) {
            this.setDishonoureFlag("Y");
        } else {
            this.setDishonoureFlag("N");
        }
        if (billList != null && !billList.isEmpty()) {
        	TbBillMas bill = billList.get(0);
        	 List<String> suppBillIds=iWaterBillPaymentService.getPendingSuppBillNoByRefNumAndRefFlag(
        			 bill.getCsIdn().toString(), orgid, MainetConstants.FlagD);
             if(suppBillIds!=null && !suppBillIds.isEmpty()) {
             	addValidationError(getAppSession().getMessage("water.bill.pay.dishonorchFirst"));
             	return false;
             }
             
            this.setBillMasterList(billList);
            Double recptAmnt = billList.stream().map(TbBillMas::getBmTotalOutstanding)
                    .collect(Collectors.toList()).stream().mapToDouble(i -> i).sum();
            if(recptAmnt!=null) {
            	this.setTotalPaidAmount(BigDecimal.valueOf(recptAmnt));
            }
            
            TbBillMas bmass =billList.get(0);
            setCsIdn(bmass.getCsIdn());
            csId = bmass.getCsIdn();
            setCsName(bmass.getCsName());
            
            this.setFifo(bill.getFifo());
            //if Abhay Yojna active 
            boolean active=billList.get(0).isAbhayYojnaActive();
            this.setAbhayYojnaActive(active);
            
           
            
            if (this.getFifo() != null && this.getFifo().equals(MainetConstants.FlagY)) {
	            double sum = 0d;
	            for (TbBillMas sumOfOutStanding : this.getBillMasterList()) {
	                sum = sum + sumOfOutStanding.getBmTotalOutstanding();
	                //by Apurva
	                //in case of more then 6 bills(more then one receipt) total demand should be the outstanding amount of 6 bills
	                sumOfOutStanding.setTotalOutstandingCal(sumOfOutStanding.getBmTotalOutstanding());
	            }
	            this.setTotalPaidAmount(BigDecimal.valueOf(sum));  
            }else {
                for (TbBillMas billMasEach : this.getBillMasterList()) {
                	billMasEach.setTotalOutstandingCal(billMasEach.getBmTotalOutstanding());
                }
            }	
            //Enhancement #128063 start
            double sum = 0d;
            for (TbBillMas sumOfOutStanding : this.getBillMasterList()) {
                sum = sum + Math.round(sumOfOutStanding.getBmTotalOutstanding());
                //by Apurva
                //in case of more then 6 bills(more then one receipt) total demand should be the outstanding amount of 6 bills
                sumOfOutStanding.setTotalOutstandingCal(sumOfOutStanding.getBmTotalOutstanding());
                //end 
            }
            if (this.getFifo() != null && this.getFifo().equals(MainetConstants.FlagY)) {
				 this.setTotalOutstandingAmount(sum);
            }else {
            	this.setTotalOutstandingAmount(sum);
            }	
            //Enhancement #128063 end
            //Added by Apurva for abhay Yojna Changes
            if(isAbhayYojnaActive()) {
                double abhayYojnaPaidAmt = 0d;
                double abhayYojnaExemtedAmt = 0d;
                for (TbBillMas billMasEach : this.getBillMasterList()) {
                	billMasEach.setExemtedAmount(billMasEach.getBmTotalOutstanding() - billMasEach.getBmTotalBalAmount());
                    abhayYojnaPaidAmt += billMasEach.getBmTotalBalAmount();
                    abhayYojnaExemtedAmt += billMasEach.getExemtedAmount();
                }
                this.setAbhayYojnaPaidAmount(BigDecimal.valueOf(abhayYojnaPaidAmt));
                this.setAbhayYojnaExemtedAmount(BigDecimal.valueOf(abhayYojnaExemtedAmt));              
            }                      
            
        } else {
            addValidationError("No OutStanding Bills Found for entered CCN Number");
            return false;
        }
        
        if(csId!=null) {
        RequestDTO custDto= newWaterService.getConsumerDetailsByccnId(csId, orgid);
        getApplicantDetailDto().setEmailId(custDto.getEmail());
        getApplicantDetailDto().setMobileNo(custDto.getMobileNo());
        getApplicantDetailDto().setApplicantFirstName(custDto.getfName());
        if(getCsName()==null || MainetConstants.BLANK.equals(getCsName())){
        	setCsName(custDto.getfName());
        }
        }
        /*
         * final WaterBillRequestDTO requestDto = new WaterBillRequestDTO(); requestDto.setCcnNumber(getCcnNumber().trim()); final
         * WaterBillResponseDTO outPutData = iWaterBillPaymentService.fetchBillingData(requestDto); if ((outPutData != null) &&
         * (outPutData.getTotalPayableAmount() > 0d) && MainetConstants.FlagS.equals(outPutData.getStatus())) {
         * entity.setOrgid(outPutData.getApplicantDto().getOrgId()); entity.setCsIdn(outPutData.getCsIdn());
         * entity.setBmTotalOutstanding(outPutData.getTotalPayableAmount()); setTaxes(outPutData.getTaxes());
         * setApplicationNo(outPutData.getApplicationNumber()); setRebateAmount(outPutData.getRebateAmount());
         * setExcessAmount(outPutData.getExcessAmount()); setBalanceExcessAmount(outPutData.getBalanceExcessAmount());
         * setApplicantDetailDto(outPutData.getApplicantDto()); return true; } else if
         * (MainetConstants.NO.equals(outPutData.getStatus())) {
         * addValidationError(getAppSession().getMessage("water.bill.search")); return false; } else if
         * (MainetConstants.FlagS.equals(outPutData.getStatus())) { entity.setOrgid(outPutData.getApplicantDto().getOrgId());
         * entity.setCsIdn(outPutData.getCsIdn()); setApplicationNo(outPutData.getApplicationNumber());
         * setApplicantDetailDto(outPutData.getApplicantDto());
         * setMessage(getAppSession().getMessage("water.bill.nodue.advancemsg")); return false; } else { throw new
         * FrameworkException("Some problem while search for water bill payment"); }
         */
        return true;
    }

    @Override
    public boolean saveForm() throws JsonParseException, JsonMappingException, IOException {
        if ((getPayAmount() == null) || getPayAmount().equals(0D)) {
            addValidationError(getAppSession().getMessage("water.billPayment.amount"));
        }
        if ((getPayAmount() != null) && getPayAmount()<0d) {
            addValidationError(getAppSession().getMessage("water.billPayment.negative.amount"));
        }
        if ((getCcnNumber() == null) || getCcnNumber().isEmpty()) {
            addValidationError(getAppSession().getMessage("water.billPayment.ccnNumber"));
        }
        /*
         * final CommonChallanDTO offline = getOfflineDTO(); final String modeDesc =
         * getNonHierarchicalLookUpObject(offline.getOflPaymentMode()).getLookUpCode(); offline.setOfflinePaymentText(modeDesc);
         * validateBean(offline, CommonOfflineMasterValidator.class); if (hasValidationErrors() ||
         * (ApplicationSession.getInstance().getMessage("citizen.noUser.loginName")
         * .equals(UserSession.getCurrent().getEmployee().getEmploginname()) &&
         * !MainetConstants.PAYMENT.ONLINE.equals(offline.getOnlineOfflineCheck()))) { return false; } if (getMessage() != null) {
         * setAdvancePayment(MainetConstants.YES); } Map<Long, Double> details = new HashMap<>(0); Map<Long, Long> billDetails =
         * new HashMap<>(0); final WaterBillRequestDTO inputData = new WaterBillRequestDTO(); WaterBillResponseDTO outputData =
         * null; inputData.setRebateAmount(getRebateAmount()); inputData.setOrgid(getApplicantDetailDto().getOrgId());
         * inputData.setAmountPaid(getPayAmount()); inputData.setTotalOutstanding(getBillMas().getBmTotalOutstanding()); if
         * ((getAdvancePayment() == null) || getAdvancePayment().isEmpty()) { inputData.setCsIdn(getBillMas().getCsIdn()); try {
         * outputData = iWaterBillPaymentService.saveOrUpdateBillPaid(inputData); } catch (final Exception e) { throw new
         * FrameworkException("Exception in saveBillPayment rest call response ", e); } if ((outputData != null) &&
         * outputData.getStatus().equals(MainetConstants.FlagS)) { details = outputData.getDetails(); billDetails =
         * outputData.getBilldetailsId(); setCsIdn(outputData.getCsIdn()); } else { throw new
         * FrameworkException("error while saving bill payment normal "); } } else if
         * (MainetConstants.YES.equals(getAdvancePayment())) { inputData.setCcnNumber(getCcnNumber()); if
         * (UserSession.getCurrent().getEmployee().getEmpId() != null) {
         * inputData.setUserId(UserSession.getCurrent().getEmployee().getEmpId()); } try { outputData =
         * iWaterBillPaymentService.saveOrUpdateAdvancePayment(inputData); } catch (final Exception e) { throw new
         * FrameworkException("Exception in getTaxDetailAndCsIdn for advance rest call response ", e); } if ((outputData != null)
         * && outputData.getStatus().equals(MainetConstants.FlagS)) { details = outputData.getDetails();
         * setApplicationNo(outputData.getApplicationNumber()); setCsIdn(outputData.getCsIdn()); } else { throw new
         * FrameworkException("error while saving bill payment for advance "); } } setChallanDToandSaveChallanData(offline,
         * details, billDetails, getApplicationNo()); return true;
         */

        final CommonChallanDTO offline = getOfflineDTO();
        if (offline.getOnlineOfflineCheck() == null || offline.getOnlineOfflineCheck().isEmpty()) {
            addValidationError("Please select the Collection Type");
        }
      //Enhancement #128063 start
        Boolean isOnlyAdditionalCharge=false;
        Integer selectedBillcount=0;
        double totalOutstandingViewSum=0d;
      //TotalOutstandingAmount=total Outstanding Amount
        //TotalPaidAmount=addition of bill selected while payment of government connection
        //PayAmount=amount entered in screen for payment
        if(MainetConstants.FlagN.equals(this.getFifo()) && getTotalOutstandingAmount()!=null && getTotalPaidAmount()!=null) {
	        if(getTotalOutstandingAmount()>getTotalPaidAmount().doubleValue() && getPayAmount()>getTotalPaidAmount().doubleValue()){
	        		addValidationError("Please select all bills for advance payment");
	        }       	
	        if(isAbhayYojnaActive() &&  getPayAmount() >= getAbhayYojnaPaidAmount().doubleValue() && getTotalPaidAmount().doubleValue()<getTotalOutstandingAmount()) {	        	
	    		addValidationError("Please select all bills for AbhayYojna payment");//taking benefit of abhay yojna without selecting all bills
	        }  
	       
			for (TbBillMas billMas : getBillMasterList()) {
				if (billMas.getBmEntryFlag() != null && billMas.getBmEntryFlag().equals("Y")) {
					if (billMas.getExcludeInterestPay() != null && billMas.getExcludeInterestPay().equals("Y"))
						totalOutstandingViewSum = totalOutstandingViewSum + (billMas.getBmTotalOutstandingView().doubleValue()
										- (billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount()));
					else
						totalOutstandingViewSum = totalOutstandingViewSum + (billMas.getBmTotalOutstandingView().doubleValue() 
								- (billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount()));
					selectedBillcount++;
				}
				if (billMas.getBmEntryFlag() != null && billMas.getBmEntryFlag().equals("Y")
						&& (billMas.getBmTotalOutstandingView().doubleValue()-(billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount()))== 0d) {
					isOnlyAdditionalCharge=true;
				}
			}
			if (getPayAmount() > totalOutstandingViewSum && getBillMasterList().size() > 1) {
				if (getBillMasterList().size() > selectedBillcount) {
					addValidationError(getAppSession().getMessage("Please select another bill as amount is greater than current bill"));
				}
			}
			logger.error("getAbhayYojnaPaidAmount() amount : " + getAbhayYojnaPaidAmount());
			if (isOnlyAdditionalCharge && getAbhayYojnaPaidAmount() != null && getPayAmount() < Double.valueOf(getAbhayYojnaPaidAmount().doubleValue())) {
				
					addValidationError(getAppSession().getMessage("Kindly pay complete outstanding "+ getAbhayYojnaPaidAmount() +" amount of all bill"));
				
			}
		} //Enhancement #128063 end
        if (hasValidationErrors()) {
            return false;
        }
        if (offline.getOflPaymentMode() != 0) {
            final String modeDesc = getNonHierarchicalLookUpObject(
                    offline.getOflPaymentMode())
                            .getLookUpCode();
            offline.setOfflinePaymentText(modeDesc);
        }

        /*
         * validateBean(offline, CommonOfflineMasterValidator.class); if (hasValidationErrors()) { return false; }
         */
        if (getMessage() != null) {
            setAdvancePayment(MainetConstants.NewWaterServiceConstants.YES);
        }
        Map<Long, Double> details = new HashMap<>(0);
        final Map<Long, Long> billDetails = new HashMap<>(
                0);
        billMasList = new ArrayList<>();
        setTotalPayAmount(getPayAmount());
        if ((getAdvancePayment() == null) || getAdvancePayment().isEmpty()) {
            for (TbBillMas bmass : getBillMasterList()) {
                /*if (MainetConstants.FlagN.equals(this.getFifo()) && MainetConstants.FlagY.equals(bmass.getBmEntryFlag())
                        && bmass.getBmIdno() != 0l)*/ 
            	if(MainetConstants.FlagN.equals(this.getFifo()) && MainetConstants.FlagY.equals(bmass.getBmEntryFlag()) && bmass.getBmIdno() != 0l) {
                    billMasList.add(bmass);
                } else if (MainetConstants.FlagY.equals(this.getFifo()) && bmass.getBmIdno() != 0l) {
                    billMasList.add(bmass);
                }
                setCsIdn(bmass.getCsIdn());
            }
            //Added by Apurva for abhay Yojna Changes
            /*if(isAbhayYojnaActive()) {
            	if(getAbhayYojnaPaidAmount()!=null && getAbhayYojnaExemtedAmount()!=null && getAbhayYojnaExemtedAmount().doubleValue()>0) {
		            if (getTotalPayAmount() >= getAbhayYojnaPaidAmount().doubleValue()) {
		            	setTotalPayAmount(getTotalPayAmount() + getAbhayYojnaExemtedAmount().doubleValue());	     
		                CommonChallanPayModeDTO rebateDto=new CommonChallanPayModeDTO();
		                Long payModeId=CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.PAYMENT.PaymentMode.REBATE, 
		                		PrefixConstants.Common.PAY_AT_COUNTER,  UserSession.getCurrent().getOrganisation()).getLookUpId();		         
				        rebateDto.setPayModeIn(payModeId);
		                rebateDto.setAmount(getAbhayYojnaExemtedAmount().doubleValue());
				        offline.setRebateMode(rebateDto);
		                billMasList.forEach(eachBillMas->{               		
		                	eachBillMas.setBillAbhayYojna(MainetConstants.FlagY);
		                	eachBillMas.setBmToatlRebate(eachBillMas.getExemtedAmount());
	                	});    
		            }	        
            	}
            }*/
            List<TbBillMas> prepBillMasList = new ArrayList<>();
            Double payAmount=getTotalPayAmount();
            logger.error("payAmount amount before deduction: "+ payAmount);//need to remove after testing
            Integer indexCount=0;
            Boolean isAbhayYojana=false;
            Double totalExeptedAmount=0d;
            Double totalRebateAmt=0d;

           //Defect 111681 Billwise Abhaya Yojana
           //Added by Vishal for bill wise Abhaya Yojana Changes as Part of Enhancement
           if (isAbhayYojnaActive()) {
        	   // Condition added for Government Connections where Pure Additional Bills sorted in first order
        	   /*if (this.getFifo().equals("N")) {
        	   for (TbBillMas billMas : billMasList) {
        		   Double billAdditionalCharge = billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount();
        		   Double abhayYojnaBillAmount = billMas.getBmTotalOutstandingView().doubleValue() - billAdditionalCharge;

        		   if (this.getFifo().equals("N") && abhayYojnaBillAmount == 0.00) {
        			   prepBillMasList.add(billMas);
        		   }
        	   }
        	   billMasList.removeAll(prepBillMasList);
        	   }*/
        	   //prepBillMasList.addAll(billMasList); //Creating new sorted List for Abhay Yojana Proceeding

        	   for (TbBillMas billMas : billMasList) {
        		   Double billAdditionalCharge = billMas.getBmTotalOutstanding() - billMas.getBmTotalBalAmount();
        		   Double abhayYojnaBillAmount = billMas.getBmTotalOutstandingView().doubleValue() - billAdditionalCharge;
        		   if (billAdditionalCharge != 0.0 && billAdditionalCharge > 0.0 && (billMas.getExcludeInterestPay() == null 
        				   || (billMas.getExcludeInterestPay() != null && billMas.getExcludeInterestPay().equals("N")))) {

        			   if (payAmount >= 0 && payAmount >= abhayYojnaBillAmount) {
        				   totalRebateAmt = totalRebateAmt + billMas.getExemtedAmount();
        				   totalExeptedAmount = totalExeptedAmount + billMas.getExemtedAmount();
        				   billMasList.get(indexCount).setBillAbhayYojna(MainetConstants.FlagY);
        				   billMasList.get(indexCount).setBmToatlRebate(billMas.getExemtedAmount());

        				   isAbhayYojana = true;
        			   }
        		   }
        		   indexCount++;
        		   payAmount = payAmount - abhayYojnaBillAmount;
        		   logger.error("payAmount amount after deduction: " + payAmount); // need to remove after testing
        	   }
        	   if (isAbhayYojana) {
        		   setTotalPayAmount(getTotalPayAmount() + totalExeptedAmount);
        		   logger.error("abhay yojna is active and payAmount is: " + getPayAmount()); // need to remove after testing

        		   CommonChallanPayModeDTO rebateDto = new CommonChallanPayModeDTO();
        		   Long payModeId = CommonMasterUtility.getValueFromPrefixLookUp(MainetConstants.PAYMENT.PaymentMode.REBATE, 
	                		PrefixConstants.Common.PAY_AT_COUNTER,  UserSession.getCurrent().getOrganisation()).getLookUpId();
        		   rebateDto.setPayModeIn(payModeId);
        		   rebateDto.setAmount(totalRebateAmt);
        		   logger.error("rebate amount set in mode: " + rebateDto.getAmount());// need to remove after testing
        		   offline.setRebateMode(rebateDto);
        	   }
           }
            /*
             * billMasList = billGenerationService.getBillMasterListByUniqueIdentifier(getBillMas().getCsIdn(), orgid);
             */

            /*
             * billMasterCommonService.updateBillData(billMasList, getPayAmount() .doubleValue(), details, billDetails,
             * UserSession.getCurrent() .getOrganisation(), null);
             */
        }          
        if (MainetConstants.NewWaterServiceConstants.YES.equals(getAdvancePayment())) {
            final Organisation org = UserSession.getCurrent().getOrganisation();
            final Long advanceTaxId = iWaterBillPaymentService.getAdvanceTaxId(org.getOrgid(),
                    MainetConstants.DeptCode.WATER, null);
            details.put(advanceTaxId, getTotalPayAmount());

        }
        /*
         * final ServiceMaster service = serviceMaster .getServiceByShortName( PrefixConstants.NewWaterServiceConstants.WNC,
         * orgid);
         */
        List<TbBillMas> regularBillIds=new ArrayList();
        for (TbBillMas bmass : getBillMasterList()) {
        if( bmass.getBmEntryFlag() != null && bmass.getBmEntryFlag().equals("Y")) {
        	regularBillIds.add(bmass);
        }
        }
        if(regularBillIds.size() > 0)
        offline.setRegularBillIdList(regularBillIds);
        
        setService(service);
        //offline.setBillMasList(getBillMasterList());
        offline.setBillMasList(billMasList);
        setChallanDToandSaveChallanData(offline, details, billDetails, null);
        return true;
    }

    private void setChallanDToandSaveChallanData(final CommonChallanDTO offline, final Map<Long, Double> details,
            final Map<Long, Long> billDetailId, final Long applicationNo)
            throws JsonParseException, JsonMappingException, IOException {

        /*
         * UserSession session = UserSession.getCurrent(); offline.setApplNo(applicationNo);
         * offline.setAmountToPay(String.valueOf(getPayAmount())); final ApplicantDetailDTO emp = getApplicantDetailDto();
         * Organisation org = new Organisation(); org.setOrgid(emp.getOrgId()); offline.setEmailId(emp.getEmailId());
         * offline.setMobileNumber(emp.getMobileNo()); offline.setApplicantName(emp.getApplicantFirstName() +
         * MainetConstants.WHITE_SPACE + (emp.getApplicantMiddleName() != null ? emp.getApplicantMiddleName() :
         * MainetConstants.BLANK) + MainetConstants.WHITE_SPACE + emp.getApplicantLastName());
         * offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED); offline.setDocumentUploaded(false);
         * offline.setUniquePrimaryId(getCsIdn().toString()); offline.setUserId(session.getEmployee().getEmpId());
         * offline.setOrgId(emp.getOrgId()); offline.setEmpType(session.getEmployee().getEmplType());
         * offline.setLangId(session.getLanguageId()); offline.setLgIpMac(session.getEmployee().getEmppiservername()); if
         * ((getAdvancePayment() != null) && getAdvancePayment().equals(MainetConstants.YES)) {
         * offline.setPaymentCategory(MainetConstants.ADVANCE); } else { offline.setPaymentCategory(MainetConstants.BILL); } if
         * ((details != null) && !details.isEmpty()) { offline.setFeeIds(details); } offline.setBillDetIds(billDetailId);
         * offline.setServiceId(getPortalService().getServiceId()); offline.setDeptId(getPortalService().getPsmDpDeptid());
         * offline.setOfflinePaymentText(CommonMasterUtility.getNonHierarchicalLookUpObject(offline.getOflPaymentMode(),
         * org).getLookUpCode()); if ((offline.getOnlineOfflineCheck() != null) &&
         * offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.OFFLINE)) { final CommonChallanDTO master =
         * iChallanService.generateChallanNumber(offline); offline.setChallanValidDate(master.getChallanValidDate());
         * offline.setChallanNo(master.getChallanNo()); setSuccessMessage("water.bill.challan"); } else {
         * setSuccessMessage("water.bill.payonline"); } setOfflineDTO(offline);
         */
        final UserSession session = UserSession.getCurrent();
        offline.setApplNo(getApmApplicationId());
        offline.setAmountToPay(String
                .valueOf(getTotalPayAmount()));
        offline.setEmailId(getApplicantDetailDto().getEmailId());
        offline.setMobileNumber(getApplicantDetailDto().getMobileNo());
        offline.setApplicantName(getCsName());
        offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.REVENUE_BASED);
        Department dept = deptService.getDepartment(MainetConstants.DeptCode.WATER, MainetConstants.MENU.A);
        offline.setDocumentUploaded(false);
        offline.setDeptId(dept.getDpDeptid());
        offline.setDeptCode(MainetConstants.DeptCode.WATER);
        offline.setUniquePrimaryId(String.valueOf(this.getCsIdn()));
        if ((getAdvancePayment() != null) && getAdvancePayment().equals(MainetConstants.NewWaterServiceConstants.YES)) {
            offline.setPaymentCategory(MainetConstants.MENU.A);
        } else {
            offline.setPaymentCategory(MainetConstants.NewWaterServiceConstants.BILL_SCHEDULE_DATE);
        }
        offline.setUserId(session.getEmployee().getEmpId());
        offline.setOrgId(session.getOrganisation()
                .getOrgid());
        offline.setLangId(session.getLanguageId());
        offline.setLgIpMac(session.getEmployee().getEmppiservername());

        // offline.setFaYearId(session.getFinYearId());
        // offline.setFinYearStartDate(session
        // .getFinStartDate());
        offline.setEmpType(session.getEmployee().getEmplType());
        offline.setMultipleReciptFlag(MainetConstants.TRUE);
        // offline.setFinYearEndDate(session.getFinEndDate());

        if ((details != null) && !details.isEmpty()) {
            offline.setFeeIds(details);
        }
        if ((billDetailId != null) && !billDetailId.isEmpty()) {
            offline.setBillDetIds(billDetailId);
        }
        /*
         * offline.setServiceId(getService() .getSmServiceId());
         */
        /*
         * Long lookUpId = departmentService.getDepartmentIdByDeptCode(MainetConstants.WATER_DEPARTMENT_CODE); if (lookUpId !=
         * null) { offline.setDeptId(lookUpId); }
         */

        /*
         * if (offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.PAY_BY_POS)) { Long modeId =
         * CommonMasterUtility .getValueFromPrefixLookUp(MainetConstants.PAYMENT_TYPE.PAY_BY_POS, "PAY",
         * session.getOrganisation()) .getLookUpId(); // modeDto.setPayModeIn(modeId); //
         * modeDto.setAmount(this.getPayAmount().longValue()); offline.getMultiModeList().get(0).setPayModeIn(modeId);
         * offline.getMultiModeList().get(0).setAmount(this.getPayAmount().longValue()); }
         */
        // Preparing Prefix For Receipt
        /*
         * final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1); final String startYear =
         * sdf1.format(UserSession .getCurrent().getFinStartDate()); final String endYaer = sdf1.format(UserSession
         * .getCurrent().getFinEndDate());
         */
        // offline.setRecptPrefix(startYear + endYaer + MainetConstants.HE + MainetConstants.FlagR);

        if (offline.getOnlineOfflineCheck() != null && offline.getOnlineOfflineCheck().equals(MainetConstants.FlagY)) {
            Long lookUpId = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_SERVICES_CODE, "PAY").getLookUpId();
            CommonChallanPayModeDTO modeDto = new CommonChallanPayModeDTO();
            modeDto.setPayModeIn(lookUpId);
            modeDto.setAmount(Math.abs(this.getPayAmount()));
            offline.getMultiModeList().add(modeDto);
        }

        /*
         * offline.setOfflinePaymentText(CommonMasterUtility .getNonHierarchicalLookUpObject( offline.getOflPaymentMode(),
         * session.getOrganisation()) .getLookUpCode());
         */
        /*
         * if ((offline.getOnlineOfflineCheck() != null) && offline.getOnlineOfflineCheck().equals(
         * MainetConstants.PAYMENT_TYPE.OFFLINE)) { final ChallanMaster master = iChallanService .InvokeGenerateChallan(offline);
         * offline.setChallanValidDate(master .getChallanValiDate()); offline.setChallanNo(master.getChallanNo());
         * setSuccessMessage(getAppSession().getMessage("challan.msg")); } else
         */ /*if ((offline.getOnlineOfflineCheck() != null)
                && (offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.ONLINE))) {
             final ChallanReceiptPrintDTO printDto = 
            ChallanReceiptPrintDTO printDto = iWaterBillPaymentService.savePayAtUlbCounter(offline);

            // this.setRecptIdAndNum(printDto.getRecptIdAndNum());

        }*/
         setOfflineDTO(offline);
    }

    @Override
    public void redirectToPayDetails(final HttpServletRequest httpServletRequest,
            final PaymentRequestDTO payURequestDTO) {
        // payURequestDTO.setUdf1(getPortalService().getServiceId().toString());
        payURequestDTO.setUdf2(getCsIdn().toString());
        final ApplicantDetailDTO emp = getApplicantDetailDto();
        payURequestDTO.setUdf3("CitizenHome.html");
        payURequestDTO.setUdf5(getCcnNumber()); //Using UDF5 field to send Connection Number for Bank MIS Report
        // payURequestDTO.setUdf4(MainetConstants.NewWaterServiceConstants.WNC);
        payURequestDTO.setUdf7(getCsIdn().toString());

        // payURequestDTO.setServiceId(getPortalService().getServiceId());
        payURequestDTO.setApplicationId(getCsIdn().toString());
        if (getPayAmount() != null) {
            payURequestDTO.setDueAmt(new BigDecimal(Math.abs(getPayAmount())));
        }
        payURequestDTO.setEmail(emp.getEmailId());
        payURequestDTO.setMobNo(emp.getMobileNo());
        /*
         * String name = emp.getApplicantFirstName().trim() + MainetConstants.WHITE_SPACE + (emp.getApplicantMiddleName() != null
         * ? emp.getApplicantMiddleName().trim() : MainetConstants.BLANK) + MainetConstants.WHITE_SPACE +
         * emp.getApplicantLastName().trim();
         */
        payURequestDTO.setApplicantName(getCsName());
        // payURequestDTO.setUdf10(getPortalService().getPsmDpDeptid().toString());
        /*
         * if (UserSession.getCurrent().getLanguageId() == MainetConstants.ENGLISH) {
         * payURequestDTO.setServiceName(getPortalService().getServiceName()); } else {
         * payURequestDTO.setServiceName(getPortalService().getServiceNameReg()); }
         */
        if(isMobileTransaction) { //To identify the mobile transaction details
        	payURequestDTO.setUdf9("Y"); //Using UDF9 field for Mobile Transaction Flag
        	setMobileTransaction(false);
        }
        
        String billIdsCommaSeparated = getOfflineDTO().getRegularBillIdList().stream().map(a -> String.valueOf(a.getBmIdno())).collect(Collectors.joining(MainetConstants.operator.COMA));
        payURequestDTO.setRegularBillIds(billIdsCommaSeparated); 
    }

    /**
     * @return the billMas
     */
    public TbBillMas getBillMas() {
        return billMas;
    }

    /**
     * @param billMas the billMas to set
     */
    public void setBillMas(final TbBillMas billMas) {
        this.billMas = billMas;
    }

    public Double getPayAmount() {
        return payAmount;
    }

    public void setPayAmount(final Double payAmount) {
        this.payAmount = payAmount;
    }

    public PortalService getPortalService() {
        return portalService;
    }

    public void setPortalService(final PortalService portalService) {
        this.portalService = portalService;
    }

    public String getCcnNumber() {
        return ccnNumber;
    }

    public void setCcnNumber(final String ccnNumber) {
        this.ccnNumber = ccnNumber;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(final String message) {
        this.message = message;
    }

    public String getAdvancePayment() {
        return advancePayment;
    }

    public void setAdvancePayment(final String advancePayment) {
        this.advancePayment = advancePayment;
    }

    public Long getApplicationNo() {
        return applicationNo;
    }

    public void setApplicationNo(final Long applicationNo) {
        this.applicationNo = applicationNo;
    }

    public Long getCsIdn() {
        return csIdn;
    }

    public void setCsIdn(final Long csIdn) {
        this.csIdn = csIdn;
    }

    public Double getRebateAmount() {
        return rebateAmount;
    }

    public void setRebateAmount(final Double rebateAmount) {
        this.rebateAmount = rebateAmount;
    }

    public List<WaterBillTaxDTO> getTaxes() {
        return taxes;
    }

    public void setTaxes(final List<WaterBillTaxDTO> taxes) {
        this.taxes = taxes;
    }

    public Double getExcessAmount() {
        return excessAmount;
    }

    public void setExcessAmount(final Double excessAmount) {
        this.excessAmount = excessAmount;
    }

    public List<TbBillMas> getBillMasterList() {
        return billMasterList;
    }

    public void setBillMasterList(List<TbBillMas> billMasterList) {
        this.billMasterList = billMasterList;
    }

    public String getBmEntryFlag() {
        return bmEntryFlag;
    }

    public void setBmEntryFlag(String bmEntryFlag) {
        this.bmEntryFlag = bmEntryFlag;
    }

    public ServiceMaster getService() {
        return service;
    }

    public void setService(ServiceMaster service) {
        this.service = service;
    }

    public String getCsName() {
        return csName;
    }

    public void setCsName(String csName) {
        this.csName = csName;
    }

    public Long getCollectionType() {
        return collectionType;
    }

    public void setCollectionType(Long collectionType) {
        this.collectionType = collectionType;
    }

    public Long getTxnId() {
        return txnId;
    }

    public void setTxnId(Long txnId) {
        this.txnId = txnId;
    }

    public List<TbBillMas> getBillMasList() {
        return billMasList;
    }

    public void setBillMasList(List<TbBillMas> billMasList) {
        this.billMasList = billMasList;
    }

    public BigDecimal getTotalPaidAmount() {
        return totalPaidAmount;
    }

    public void setTotalPaidAmount(BigDecimal totalPaidAmount) {
        this.totalPaidAmount = totalPaidAmount;
    }

    public String getRecptNo() {
        return recptNo;
    }

    public void setRecptNo(String recptNo) {
        this.recptNo = recptNo;
    }

    public HashMap<Long, String> getRecptIdAndNum() {
        return recptIdAndNum;
    }

    public void setRecptIdAndNum(HashMap<Long, String> recptIdAndNum) {
        this.recptIdAndNum = recptIdAndNum;
    }

    public Double getBalAmount() {
        return balAmount;
    }

    public void setBalAmount(Double balAmount) {
        this.balAmount = balAmount;
    }

    public String getRequestParam() {
        return requestParam;
    }

    public void setRequestParam(String requestParam) {
        this.requestParam = requestParam;
    }

    public String getTranFailure() {
        return tranFailure;
    }

    public void setTranFailure(String tranFailure) {
        this.tranFailure = tranFailure;
    }

    public String getGrpCategryCode() {
        return grpCategryCode;
    }

    public void setGrpCategryCode(String grpCategryCode) {
        this.grpCategryCode = grpCategryCode;
    }

    public String getPgUrl() {
        return pgUrl;
    }

    public void setPgUrl(String pgUrl) {
        this.pgUrl = pgUrl;
    }

    public String getFifo() {
        return fifo;
    }

    public void setFifo(String fifo) {
        this.fifo = fifo;
    }

	public BigDecimal getAbhayYojnaPaidAmount() {
		return abhayYojnaPaidAmount;
	}

	public void setAbhayYojnaPaidAmount(BigDecimal abhayYojnaPaidAmount) {
		this.abhayYojnaPaidAmount = abhayYojnaPaidAmount;
	}

	public BigDecimal getAbhayYojnaExemtedAmount() {
		return abhayYojnaExemtedAmount;
	}

	public void setAbhayYojnaExemtedAmount(BigDecimal abhayYojnaExemtedAmount) {
		this.abhayYojnaExemtedAmount = abhayYojnaExemtedAmount;
	}

	public boolean isAbhayYojnaActive() {
		return isAbhayYojnaActive;
	}

	public void setAbhayYojnaActive(boolean isAbhayYojnaActive) {
		this.isAbhayYojnaActive = isAbhayYojnaActive;
	}

	public Double getTotalPayAmount() {
		return totalPayAmount;
	}

	public void setTotalPayAmount(Double totalPayAmount) {
		this.totalPayAmount = totalPayAmount;
	}

	public boolean isMobileTransaction() {
		return isMobileTransaction;
	}

	public void setMobileTransaction(boolean isMobileTransaction) {
		this.isMobileTransaction = isMobileTransaction;
	}

	public String getDishonoureFlag() {
		return dishonoureFlag;
	}

	public void setDishonoureFlag(String dishonoureFlag) {
		this.dishonoureFlag = dishonoureFlag;
	}

	
}
