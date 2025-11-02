package com.abm.mainet.common.pg.ui.model;

import java.io.Serializable;


import java.util.Map.Entry;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.pg.dto.LoiPaymentSearchDTO;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.ui.validator.CommonOfflineMasterValidator;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.payment.dto.PaymentRequestDTO;
import com.abm.mainet.payment.service.IChallanService;
@Primary
@Component
@Scope(value = "session")
public class PendingLoiFormModel extends AbstractFormModel implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 5327674309057376136L;

    @Autowired
    private IPortalServiceMasterService iPortalServiceMasterService;

    @Autowired
    private IChallanService iChallanService;

    private Long taskId;

    private LoiPaymentSearchDTO dto = new LoiPaymentSearchDTO();

    public LoiPaymentSearchDTO getDto() {
        return dto;
    }

    public void setDto(LoiPaymentSearchDTO dto) {
        this.dto = dto;
    }

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    @Override
    public void redirectToPayDetails(final HttpServletRequest httpServletRequest, final PaymentRequestDTO payURequestDTO) {
        final PortalService portalServiceMaster = iPortalServiceMasterService.getService(getServiceId(),
                UserSession.getCurrent().getOrganisation().getOrgid());
        payURequestDTO.setUdf1(portalServiceMaster.getServiceId().toString());
        payURequestDTO.setUdf2(String.valueOf(getDto().getApplicationId()));
        payURequestDTO.setUdf3("CitizenHome.html");
        payURequestDTO.setUdf5(portalServiceMaster.getPsmDpDeptCode());
        payURequestDTO.setUdf7(String.valueOf(getDto().getApplicationId()));
        payURequestDTO.setServiceId(portalServiceMaster.getServiceId());
        payURequestDTO.setApplicationId(getDto().getApplicationId().toString());
        payURequestDTO.setDueAmt(getDto().getLoiMasData().getLoiAmount());
        payURequestDTO.setEmail(getDto().getEmail());
        payURequestDTO.setMobNo(getDto().getMobileNo());
        payURequestDTO.setApplicantName(getDto().getApplicantName());
        payURequestDTO.setUdf10(String.valueOf(portalServiceMaster.getPsmDpDeptid()));
        if (UserSession.getCurrent().getLanguageId() == MainetConstants.ENGLISH) {
            payURequestDTO.setServiceName(getDto().getServiceName());
        } /*
           * else { payURequestDTO.setServiceName(getDto().getServiceNameMar()); }
           */
    }

    @Override
    public boolean saveForm() {

        logger.info("start the  saveForm()");
        final CommonChallanDTO offline = getOfflineDTO();
        offline.setServiceId(getServiceId());
        
        final String modeDesc = getNonHierarchicalLookUpObject(
                offline.getOflPaymentMode()).getLookUpCode();
        offline.setOfflinePaymentText(modeDesc);
        validateBean(offline, CommonOfflineMasterValidator.class);
        Long serviceIdCons = iPortalServiceMasterService.getServiceId(MainetConstants.WaterServiceShortCode.CONSULTANT_LICENSE_RENEWAL,UserSession.getCurrent().getOrganisation().getOrgid());
        Long serviceIdNewCons = iPortalServiceMasterService.getServiceId(MainetConstants.WaterServiceShortCode.NEW_CONSULTANT_LICENSE,UserSession.getCurrent().getOrganisation().getOrgid());
        if(offline.getServiceId()==serviceIdCons || offline.getServiceId()==serviceIdNewCons ) {
        	if(offline.getOnlineOfflineCheck().equals("Y")) {
        		/*addValidationError(MainetConstants.TradeLicense.ONLINE_PAYMENT_BLOCK_VALIDATION);*/
        		return false;
        	}
        }
        if (hasValidationErrors()) {
            return false;
        }
        setChallanDtoandSaveChallanData(offline, getDto());
        return true;
    }

    private void setChallanDtoandSaveChallanData(CommonChallanDTO offline, final LoiPaymentSearchDTO loiPaymentSearchDTO) {
        offline.setTaskId(this.getTaskId());
        offline.setApplNo(loiPaymentSearchDTO.getLoiMasData().getLoiRefId());
        offline.setAmountToPay(loiPaymentSearchDTO.getLoiMasData().getLoiAmount().toString());
        offline.setEmailId(loiPaymentSearchDTO.getEmail());
        offline.setApplicantName(loiPaymentSearchDTO.getApplicantName());
        offline.setMobileNumber(loiPaymentSearchDTO.getMobileNo());
        offline.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
        offline.setServiceId(getServiceId());
        offline.setDocumentUploaded(false);
        offline.setLoiNo(loiPaymentSearchDTO.getLoiMasData().getLoiNo());
        offline.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
        offline.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
        offline.setLangId(UserSession.getCurrent().getLanguageId());
        offline.setLgIpMac(UserSession.getCurrent().getEmployee().getEmppiservername());
        offline.setReferenceNo(loiPaymentSearchDTO.getRefNum());
    
        
        if (!offline.getFeeIds().isEmpty()) {
        offline.getFeeIds().clear();
        }
        offline.setEmpType(UserSession.getCurrent().getEmployee().getEmplType());
        
        if (loiPaymentSearchDTO.getLoiCharges() != null) {
        	for (final Entry<Long, Double> entry : loiPaymentSearchDTO.getLoiCharges().entrySet()) {
                offline.getFeeIds().put(entry.getKey(), entry.getValue());
            }
        }
        if (offline.getOnlineOfflineCheck() != null && offline.getOnlineOfflineCheck().equals(MainetConstants.FlagY)) {
            Long lookUpId = CommonMasterUtility
                    .getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_SERVICES_CODE, "PAY").getLookUpId();
            CommonChallanPayModeDTO modeDto = new CommonChallanPayModeDTO();
            modeDto.setPayModeIn(lookUpId);
            modeDto.setAmount(loiPaymentSearchDTO.getLoiMasData().getLoiAmount().doubleValue());
            offline.getMultiModeList().add(modeDto);
        }
        final PortalService portalServiceMaster = iPortalServiceMasterService.getService(getServiceId(),
                UserSession.getCurrent().getOrganisation().getOrgid());
        if(portalServiceMaster.getShortName().equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE)||portalServiceMaster.getShortName().equals(MainetConstants.WaterServiceShortCode.DUPLICATE_PLUMBER_LICENSE)) {
        	offline.setRecptPrefix(MainetConstants.WOR);
        }else if(portalServiceMaster.getShortName().equals(MainetConstants.WaterServiceShortCode.REGULAR_RENEWAL)||portalServiceMaster.getShortName().equals(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE_RENEWAL)) {
        	offline.setRecptPrefix(MainetConstants.WOD);
       }
        offline.setDeptId(portalServiceMaster.getPsmDpDeptid());
        offline.setServiceName(portalServiceMaster.getServiceName());
        offline.setOfflinePaymentText(CommonMasterUtility
                .getNonHierarchicalLookUpObject(offline.getOflPaymentMode(),
                        UserSession.getCurrent().getOrganisation())
                .getLookUpCode());
        if ((offline.getOnlineOfflineCheck() != null)
                && offline.getOnlineOfflineCheck().equals(MainetConstants.PAYMENT_TYPE.OFFLINE)) {
            offline = iChallanService
                    .generateChallanNumber(offline);
        }
        setOfflineDTO(offline);
    }

    
    public final boolean doAuthorizationForRefNum(final String refNum) {
        return hasAccess(refNum);
    }

    /**
     * To check whether use has access to update the link information.
     * <p>
     * The model class need to implement this method to perform valid operation for the link.
     * </p>
     * By default method return <code>true</code>.
     * @return <code>true</code> if has valid right access otherwise <code>false</code>.
     */
    private boolean hasAccess(final String rowId) {
        return true;
    }

}
