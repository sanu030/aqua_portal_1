package com.abm.mainet.common.ui.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;


import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.ChallanReceiptPrintDTO;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.dto.ReceivableDemandEntryDetailsDTO;
import com.abm.mainet.common.dto.RequestDTO;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.payment.dto.PaymentRequestDTO;

@Primary @Component
@Scope("session")
public class MiscDemandCollectionModel extends AbstractFormModel {

    private static final long serialVersionUID = 1L;
    
    @Autowired
    IPortalServiceMasterService iPortalService;

    ReceivableDemandEntryDTO receivableDemandEntryDto = new ReceivableDemandEntryDTO();
    List<ReceivableDemandEntryDTO> receivableDemandEntryDtosList = new ArrayList<>();
    private String saveMode;
    private String processUpdate;
    private boolean isBillAgainstCCN;
    private String billNumbers = "";
    private HashMap<Long, String> recptIdAndNum = new HashMap<>();

    @Override
    public boolean saveForm() {
        boolean status = false;
        if (receivableDemandEntryDto.getReceivedAmount().compareTo(new BigDecimal("0")) == 0) {
            this.addValidationError(getAppSession().getMessage(MainetConstants.ReceivableDemandEntry.BILL_AMOUNT));
            return false;
        } else {
            try {
                CommonChallanDTO offline = getOfflineDTO();
                List<ReceivableDemandEntryDTO> receivableDemandDtosList = new ArrayList<>();
                Employee emp =UserSession.getCurrent().getEmployee();
                for (ReceivableDemandEntryDTO rcvDto : receivableDemandEntryDtosList) {
                    if (rcvDto.isCheckBillPay() == true) {
                        billNumbers = billNumbers + rcvDto.getBillNo() + MainetConstants.WHITE_SPACE;
                        rcvDto.setBillPostingDate(new Date());
                        rcvDto.setUpdatedBy(emp.getEmpId());
                        rcvDto.setUpdatedDate(new Date());
                        rcvDto.setLgIpMacUpd(emp.getEmppiservername());
                        rcvDto.getRcvblDemandList().forEach(tr -> {
                            tr.setUpdatedBy(emp.getEmpId());
                            tr.setUpdatedDate(new Date());
                            tr.setLgIpMacUpd(emp.getEmppiservername());
                        });
                        receivableDemandDtosList.add(rcvDto);
                    }
                }
                offline.setSupplementryBillList(receivableDemandDtosList);
                setChallanDToandSaveChallanData(offline);
                
                updateReceivableDemandEntry(offline);   
                
               // receivableDemandEntryDto.setReceiptNo(printDto.getReceiptNo());
               // setChallanPrintDto(printDto);
                status = true;
               
                setSuccessMessage(getAppSession().getMessage(MainetConstants.ReceivableDemandEntry.MISC_DEMAND_COLLECTION_SUCCESS));
            } catch (Exception e) {
                logger.error("Exception Occured While Misc. Demand Payment", e);
                this.addValidationError(getAppSession().getMessage(MainetConstants.ReceivableDemandEntry.MISC_DEMAND_COLLECTION_EXCEPTION));
            }
        }
        return status;
    }

    private void setChallanPrintDto(ChallanReceiptPrintDTO printDto) {
        printDto.setBillNO(billNumbers);
        printDto.setBillDate(receivableDemandEntryDto.getBilligDate());
        printDto.setBillOutStanding(receivableDemandEntryDto.getReceivedAmount().doubleValue());
        if (receivableDemandEntryDto.getCustomerDetails().getBinder() != null)
            printDto.setBinder(receivableDemandEntryDto.getCustomerDetails().getBinder());
        if (receivableDemandEntryDto.getCustomerDetails().getFolio() != null)
            printDto.setFolio(receivableDemandEntryDto.getCustomerDetails().getFolio());
        printDto.setCcnNumber(receivableDemandEntryDto.getCustomerDetails().getCcnNumber());
        
    }
    
    private void updateReceivableDemandEntry(CommonChallanDTO offline) {    	 
         List<ReceivableDemandEntryDTO> rcvblDemandList = new ArrayList<>();
         List<ReceivableDemandEntryDetailsDTO> rcvblDemandDetList = null;         

         for (ReceivableDemandEntryDTO receivableDemandEntryDto : getReceivableDemandEntryDtosList()) {
             rcvblDemandDetList = new ArrayList<>();
             for (final ReceivableDemandEntryDetailsDTO det : receivableDemandEntryDto.getRcvblDemandList()) {
                 double taxAmount = det.getBillDetailsAmount().doubleValue();
                 rcvblDemandDetList.add(det);
                 if (det.getIsDeleted().equals(MainetConstants.FlagN)) {
                 	 if(offline.getFeeIds().containsKey(det.getTaxId().longValue())){ // Summed same taxId Amount
                          taxAmount = taxAmount + offline.getFeeIds().get(det.getTaxId().longValue());
                      }
                     offline.getFeeIds().put(det.getTaxId().longValue(), taxAmount);
                     offline.getBillDetIds().put(det.getTaxId().longValue(), det.getBillDetId().longValue());
                     offline.getSupplimentryBillIdMap().put(det.getTaxId().longValue(), receivableDemandEntryDto.getBillId());
                 }
             }
             //offline.setSupplementryBillList(getReceivableDemandEntryDtosList());
             receivableDemandEntryDto.setRcvblDemandList(rcvblDemandDetList);
             rcvblDemandList.add(receivableDemandEntryDto);
         }
    }

    private void setChallanDToandSaveChallanData(final CommonChallanDTO offline) {
        UserSession session = UserSession.getCurrent();
        offline.setUserId(session.getEmployee().getEmpId());
        offline.setOrgId(session.getOrganisation().getOrgid());
        offline.setLangId(session.getLanguageId());
        offline.setLgIpMac(session.getEmployee().getEmppiservername());
        offline.setEmpType(session.getEmployee().getEmplType());
    /*    offline.setFinYearStartDate(session.getFinStartDate());
        offline.setFinYearEndDate(session.getFinEndDate());
        offline.setFaYearId(session.getFinYearId());*/
        offline.setApplicationType(MainetConstants.ReceivableDemandEntry.IDN);
        offline.setAmountToPay(Double.toString(receivableDemandEntryDto.getReceivedAmount().doubleValue()));
        offline.setAmountToShow(receivableDemandEntryDto.getReceivedAmount().doubleValue());
        offline.setEmailId(receivableDemandEntryDto.getCustomerDetails().getEmail());
        offline.setApplicantName(receivableDemandEntryDto.getCustomerDetails().getfName());
        offline.setLoggedLocId(session.getLoggedLocId()); //Setting LocId
       /* offline.setCuCounterid(session.getEmployee().getCounterId());// Setting CounterId 
        offline.setLocName(session.getEmployee().getTbLocationMas().getLocNameEng());*/
        offline.setTotalDemandAmnt(receivableDemandEntryDto.getReceivedAmount().doubleValue());
        offline.setBillType(MainetConstants.BillType.SUPPLEMENTARY_BILL);
        //offline.setEmpName(session.getEmployee().getEmpname()+MainetConstants.WHITE_SPACE+session.getEmployee().getEmpmname()+MainetConstants.WHITE_SPACE+session.getEmployee().getEmplname());
        offline.setEmpName(session.getEmployee().getEmploginname());
        if (isBillAgainstCCN == true) {
            offline.setUniquePrimaryId(receivableDemandEntryDto.getRefNumber());
        } else {
            offline.setUniquePrimaryId(receivableDemandEntryDto.getApplicationId().toString());
        }
        offline.setApplicantAddress(receivableDemandEntryDto.getCustomerDetails().getHouseComplexName());
        if (receivableDemandEntryDto.getCustomerDetails().getMobileNo()!=null || receivableDemandEntryDto.getCustomerDetails().getMobileNo()!="") {
            offline.setMobileNumber(receivableDemandEntryDto.getCustomerDetails().getMobileNo());
        }
        offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
        //offline.setMultipleReciptFlag(MainetConstants.SUCCESS);
        offline.setServiceId(receivableDemandEntryDto.getServiceId());
        offline.setDeptId(receivableDemandEntryDto.getDeptId());
        if (receivableDemandEntryDto.getApplicationId() != null) {
            offline.setApplNo(receivableDemandEntryDto.getApplicationId());
        } else {
            offline.setApplNo(0L);
        }

        Map<Long, Double> details = new HashMap<>(0);
        Map<Long, Long> billDetails = new HashMap<>(0);
        Map<Long, Long> supplimentryBillIdMap = new HashMap<>();

        if ((details != null) && !details.isEmpty()) {
            offline.setFeeIds(details);
        }
        offline.setBillDetIds(billDetails);
        offline.setSupplimentryBillIdMap(supplimentryBillIdMap);
        
        if (offline.getOnlineOfflineCheck() != null && offline.getOnlineOfflineCheck().equals(MainetConstants.FlagY)) {
            Long lookUpId = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_SERVICES_CODE, "PAY").getLookUpId();
            CommonChallanPayModeDTO modeDto = new CommonChallanPayModeDTO();
            modeDto.setPayModeIn(lookUpId);
            modeDto.setAmount(receivableDemandEntryDto.getReceivedAmount().doubleValue());
            offline.getMultiModeList().clear();
            offline.getMultiModeList().add(modeDto);
        }
        
        // Start #12143 -- Supplementary  Receipt Number Format
       /* final SimpleDateFormat sdf1 = new SimpleDateFormat(MainetConstants.YEAR_FORMAT1);
        final String startYear = sdf1.format(session.getFinStartDate());
        final String endYaer = sdf1.format(session.getFinEndDate());
        offline.setRecptPrefix(startYear + endYaer + MainetConstants.HE + MainetConstants.FlagR); */
        // End #12143 -- Supplementary Receipt Number Format     
               
        offline.setOfflinePaymentText(CommonMasterUtility.getNonHierarchicalLookUpObject(offline.getOflPaymentMode(), session.getOrganisation()).getLookUpCode());
        
		if (receivableDemandEntryDto.getServiceId() != null) {
			PortalService service = iPortalService.getPortalService(receivableDemandEntryDto.getServiceId());
			offline.setServiceId(receivableDemandEntryDto.getServiceId());
			if (service != null) {
				offline.setDeptId(service.getPsmDpDeptid());
				offline.setServiceName(service.getShortName());
			}
		}
        setOfflineDTO(offline);
    }
    
    public void redirectToPayDetails(final HttpServletRequest httpServletRequest,
            final PaymentRequestDTO payURequestDTO) {
        final RequestDTO emp = getReceivableDemandEntryDto().getCustomerDetails();
        payURequestDTO.setUdf2(getOfflineDTO().getUniquePrimaryId());
        payURequestDTO.setApplicationId(getOfflineDTO().getUniquePrimaryId());
        payURequestDTO.setUdf7(getOfflineDTO().getUniquePrimaryId());
        payURequestDTO.setServiceId(getOfflineDTO().getServiceId());
        payURequestDTO.setUdf3("CitizenHome.html");
        // payURequestDTO.setUdf5(MainetConstants.NewWaterServiceConstants.WNC);
        if (getReceivableDemandEntryDto().getReceivedAmount() != null) {
            payURequestDTO.setDueAmt(getReceivableDemandEntryDto().getReceivedAmount());
        }

        payURequestDTO.setEmail(emp.getEmail());
        payURequestDTO.setMobNo(emp.getMobileNo());
        String name = emp.getfName().trim();
        payURequestDTO.setApplicantName(name.trim());
        String billIdsCommaSeparated = getOfflineDTO().getSupplementryBillList().stream().map(a -> String.valueOf(a.getBillId())).collect(Collectors.joining(MainetConstants.operator.COMA));
        payURequestDTO.setRegularBillIds(billIdsCommaSeparated); 

    }

    public String getSaveMode() {
        return saveMode;
    }

    public void setSaveMode(String saveMode) {
        this.saveMode = saveMode;
    }

    public ReceivableDemandEntryDTO getReceivableDemandEntryDto() {
        return receivableDemandEntryDto;
    }

    public void setReceivableDemandEntryDto(ReceivableDemandEntryDTO receivableDemandEntryDto) {
        this.receivableDemandEntryDto = receivableDemandEntryDto;
    }

    public String getProcessUpdate() {
        return processUpdate;
    }

    public void setProcessUpdate(String processUpdate) {
        this.processUpdate = processUpdate;
    }

    public List<ReceivableDemandEntryDTO> getReceivableDemandEntryDtosList() {
        return receivableDemandEntryDtosList;
    }

    public void setReceivableDemandEntryDtosList(List<ReceivableDemandEntryDTO> receivableDemandEntryDtosList) {
        this.receivableDemandEntryDtosList = receivableDemandEntryDtosList;
    }

    public boolean isBillAgainstCCN() {
        return isBillAgainstCCN;
    }

    public void setBillAgainstCCN(boolean isBillAgainstCCN) {
        this.isBillAgainstCCN = isBillAgainstCCN;
    }

    public HashMap<Long, String> getRecptIdAndNum() {
        return recptIdAndNum;
    }

    public void setRecptIdAndNum(HashMap<Long, String> recptIdAndNum) {
        this.recptIdAndNum = recptIdAndNum;
    }


}
