/**
 *
 */
package com.abm.mainet.common.ui.model;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.cfc.challan.dto.ChallanDetailsDTO;
import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.dto.CommonChallanDTO;
import com.abm.mainet.common.dto.CommonChallanPayModeDTO;
import com.abm.mainet.common.service.IChallanOlService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.payment.dto.PaymentRequestDTO;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;

/**
 * @author Lalit.Prusti
 *
 */
@Primary
@Component
@Scope(value = "session")
public class ChallanModel extends AbstractFormModel {

	private static final long serialVersionUID = -4698420347491208550L;

	@Autowired
	private IChallanOlService challanService;
	
	@Autowired
    IPortalServiceMasterService iPortalService;

	private String applicationNo;
	private Long challanNo;
	private ChallanDetailsDTO challanDetails;
	private CommonChallanDTO offline;

	private String pageUrlFlag;
	private boolean expiredFlag;

	private boolean redirectFromIndex = false;

	@Override
	public boolean saveForm() {
		boolean result = false;
		if (getOfflineDTO().getCharges() != null && (challanDetails.getChallanAmount() != getOfflineDTO().getCharges())) {
			addValidationError("Partial Payment Is Not Allowed");
			return false;
		}
		final CommonChallanDTO offlineMaster = getOfflineDTO();
		UserSession session = UserSession.getCurrent();
		Employee emp = session.getEmployee();
		offlineMaster.setOnlineOfflineCheck(MainetConstants.PAYMENT.ONLINE);
		offlineMaster.setLoggedLocId(session.getLoggedLocId());
		offlineMaster.setLgIpMac(emp.getEmppiservername());
		offlineMaster.setDeptId(challanDetails.getDeptId());
		offlineMaster.setOrgId(session.getOrganisation().getOrgid());
		offlineMaster.setUniquePrimaryId(String.valueOf(challanDetails.getApplicationId()));
		offlineMaster.setUserId(UserSession.getCurrent().getEmployee().getEmpId());
		offlineMaster.setServiceId(challanDetails.getSmServiceId());
		offlineMaster.setApplNo(challanDetails.getApplicationId());
		offlineMaster.setLoiNo(challanDetails.getLoiNo());
		offlineMaster.setChallanServiceType(challanDetails.getChallanServiceType());
		offlineMaster.setApplicantName(challanDetails.getApplicantName());
		offlineMaster.setChallanNo(String.valueOf(challanDetails.getChallanNo()));
		offlineMaster.setApplicationType("CHALLAN");

		offlineMaster.setChallanServiceType(MainetConstants.CHALLAN_RECEIPT_TYPE.NON_REVENUE_BASED);
		offlineMaster.setApplNo(challanDetails.getApplicationId());
		offlineMaster.setLangId(session.getLanguageId());
		offlineMaster.setLgIpMac(session.getEmployee().getEmppiservername());
		offlineMaster.setAmountToPay(Double.toString(challanDetails.getChallanAmount()));
		offlineMaster.setAmountToShow(challanDetails.getChallanAmount());
		
		if (offlineMaster.getServiceId()!= null) {
			PortalService service = iPortalService.getPortalService(offlineMaster.getServiceId());			
			if (service != null) {				
				offlineMaster.setServiceName(service.getShortName());
			}
		}

		Map<Long, Double> details = new HashMap<>(0);
		Map<Long, Long> billDetails = new HashMap<>(0);
		Map<Long, Long> supplimentryBillIdMap = new HashMap<>();

		if ((details != null) && !details.isEmpty()) {
			offlineMaster.setFeeIds(details);
		}
		offlineMaster.setBillDetIds(billDetails);
		offlineMaster.setSupplimentryBillIdMap(supplimentryBillIdMap);
		result = true;
		if (offlineMaster.getOnlineOfflineCheck() != null
				&& offlineMaster.getOnlineOfflineCheck().equals(MainetConstants.FlagY)) {
			Long lookUpId = CommonMasterUtility
					.getValueFromPrefixLookUp(MainetConstants.DEPARTMENT.ONLINE_SERVICES_CODE, "PAY").getLookUpId();
			CommonChallanPayModeDTO modeDto = new CommonChallanPayModeDTO();
			modeDto.setPayModeIn(lookUpId);
			modeDto.setAmount(challanDetails.getChallanAmount());
			offlineMaster.getMultiModeList().clear();
			offlineMaster.getMultiModeList().add(modeDto);
		}
		setOfflineDTO(offlineMaster);

		return result;
	}

	public void searchChallanDetails() throws JsonParseException, JsonMappingException, IOException {
		if ((null == applicationNo) && (null == challanNo)) {
			addValidationError(getAppSession().getMessage("search.criteria"));
		} else {
			final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
			ChallanDetailsDTO challan = null;
			offline = new CommonChallanDTO();
			offline.setUniquePrimaryId(getApplicationNo());
			offline.setOrgId(orgId);
			/*
			 * if(this.getApplicationNo()!=null &&
			 * !this.getApplicationNo().equals(MainetConstants.BLANK) &&
			 * !this.getApplicationNo().matches("[0-9]+")) { final Long applicationId =
			 * tbCfcApplicationMstService.fetchApplicationIdByRefNum(this.getApplicationNo()
			 * , UserSession.getCurrent().getOrganisation().getOrgid());
			 * this.setApmApplicationId(applicationId); challan =
			 * iChallanAtULBCounterService .getChallanDetails(challanNo, applicationId,
			 * orgId, langId); }else {
			 */
			if (this.getApplicationNo() != null && !this.getApplicationNo().equals(MainetConstants.BLANK)) {
				challan = challanService.getChallanDetails(offline);
				
				/*
				 * }else { challan = iChallanAtULBCounterService
				 * .getChallanDetails(challanNo,null, orgId, langId); if(challan !=null) {
				 * this.setApmApplicationId(challan.getApplicationId()); } }
				 */

			}

			if (null != challan) {
				this.setApmApplicationId(challan.getApplicationId());
				setChallanDetails(challan);
				getOfflineDTO().setCharges(challan.getChallanAmount());				
				final SimpleDateFormat dateFormatter = new SimpleDateFormat(MainetConstants.COMMON_DATE_FORMAT);
				Date today = null;
				Date challanExpDate = null;
				String challanExpDateStr = null;
				try {
					today = dateFormatter.parse(dateFormatter.format(new Date()));
					challanExpDateStr = dateFormatter.format(challan.getChallanExpierdDate());
					challanExpDate = dateFormatter.parse(challanExpDateStr);
				} catch (final ParseException e) {
					e.printStackTrace();
				}
				if (today.after(challanExpDate)) {
					setExpiredFlag(true);
					addValidationError(getAppSession().getMessage("Challan has expired on date: " + challanExpDateStr));
				}
			} else {
				addValidationError(getAppSession().getMessage("challan.noRecord"));
			}
		}
	}

	public CommonChallanDTO getOffline() {
		return offline;
	}

	public void setOffline(CommonChallanDTO offline) {
		this.offline = offline;
	}

	// Added For Pos
	public void redirectToPayDetails(final HttpServletRequest httpServletRequest,
			final PaymentRequestDTO payURequestDTO) {
		payURequestDTO.setUdf2(String.valueOf(challanDetails.getApplicationId()));
	    payURequestDTO.setApplicationId(payURequestDTO.getUdf2());
        payURequestDTO.setUdf7(payURequestDTO.getUdf2());
        payURequestDTO.setUdf3("CitizenHome.html");
        payURequestDTO.setServiceId(challanDetails.getSmServiceId());
		// payURequestDTO.setUdf5(MainetConstants.NewWaterServiceConstants.WNC);
		payURequestDTO.setDueAmt(new BigDecimal(challanDetails.getChallanAmount()));
		payURequestDTO.setEmail(challanDetails.getEmailId());
		payURequestDTO.setMobNo(challanDetails.getMobileNo());
		String name = challanDetails.getApplicantName();
		payURequestDTO.setApplicantName(name.trim());

	}

	public String getApplicationNo() {
		return applicationNo;
	}

	public void setApplicationNo(String applicationNo) {
		this.applicationNo = applicationNo;
	}

	public Long getChallanNo() {
		return challanNo;
	}

	public void setChallanNo(final Long challanNo) {
		this.challanNo = challanNo;
	}

	public ChallanDetailsDTO getChallanDetails() {
		return challanDetails;
	}

	public void setChallanDetails(final ChallanDetailsDTO challanDetails) {
		this.challanDetails = challanDetails;
	}



	public String getPageUrlFlag() {
		return pageUrlFlag;
	}

	public void setPageUrlFlag(final String pageUrlFlag) {
		this.pageUrlFlag = pageUrlFlag;
	}

	public boolean isExpiredFlag() {
		return expiredFlag;
	}

	public void setExpiredFlag(final boolean expiredFlag) {
		this.expiredFlag = expiredFlag;
	}

	public boolean isRedirectFromIndex() {
		return redirectFromIndex;
	}

	public void setRedirectFromIndex(boolean redirectFromIndex) {
		this.redirectFromIndex = redirectFromIndex;
	}

}
