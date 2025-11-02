package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.dto.FinYearDTO;
import com.abm.mainet.common.dto.TbBillMas;
import com.abm.mainet.common.service.HelpDeskService;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.water.dto.TbWtCsmrAddDTO;
import com.abm.mainet.water.dto.TbWtCsmrInfoDTO;
import com.abm.mainet.water.dto.TbduplicateReceiptDTO;


@Primary @Component
@Scope("session")
public class CitizenHelpDeskModel extends AbstractFormModel implements Serializable {
	
	private static final long serialVersionUID = 4287617823962703965L;
	
	/*@Autowired
	private HelpDeskService helpDeskService;*/

	/*@Autowired
	private BRMSCommonService brmsCommonService;*/
	
	/*@Autowired
	private TbWtBillMasService tbWtBillMasService;*/
	
	private TbWtCsmrInfoDTO csmrInfoDTO = new TbWtCsmrInfoDTO();

	private List<TbWtCsmrInfoDTO> csmrInfo;
	/*private TbWtCsmrInfoEntity tbWtCsmrInfoEntity;
	private List<TbWtCsmrInfoEntity> familtyConnectionList;*/
	private TbWtCsmrAddDTO tbWtCsmrAddDTO = new TbWtCsmrAddDTO();
	private TbWtCsmrInfoDTO familyConnectionDTO = new TbWtCsmrInfoDTO();
	private String saveMode;
	private String flag;
/*	private MeterDetailsEntryDTO meterDetailsEntryDTO = new MeterDetailsEntryDTO();
	private List<MeterReadingDTO> meterReadingDTO;*/
	private Map<Long, String> financeMap;
	private Map<Long, String> billCycle;
	private List<TbBillMas> tbBillMas;
	private List<TbBillMas> adjustment;
	/*private List<RefundAndAdjustmentDTO> refundDTO;
	private List<TbServiceReceiptMasBean> tbServiceReceiptMasBean;*/
	private Map<String, List<TbWtCsmrInfoDTO>> familyConnectionMap;
	private Map<String, Map<String, TbWtCsmrInfoDTO>> familyConnMap;
	/*private List<TbWtPriorbillDTO> tbWtPriorbillDTO;
	private List<TbWtOldBillReceiptDTO> tbWtOldBillReceiptDTO;*/
	/*private RefundAndAdjustmentDTO refundAndAdjustmentDTO;
	private RefundAndAdjustmentDTO adjustmentDto;*/
	private BigDecimal totalOutstandingAmount;
	private Date cutOffDate;
	private String cutStatus;
	private String cutReason;
	private Long cutOffReading;
	private BigDecimal totalOutstandingForPriorAmount;

	private BigDecimal excessAmount;
	private BigDecimal securityDeposit;
	private BigDecimal tempDeposit;
	private String securityDepositGlCode;
	private String tempDepositGlCode;
	private String excPaymentGlCode;
	private String securityDepositDesc;
	private String excPaymentDesc;
	private String tempDepositGlDesc;
	private Double rateCharge;
	private List<TbBillMas> tbUnpaidBillMas;
	private String csCcn;
	
	private List<TbduplicateReceiptDTO> tbduplicateReceiptDTO;
	private TbduplicateReceiptDTO dto=new TbduplicateReceiptDTO();
   
	private Long faYearid;
	private List<FinYearDTO> financialYrList = new ArrayList<>(0);
	
	private String reportTypeFlag;
	
	private List<LookUp> location;
	
	/*private List<DepositRegisterReportDTO> depositRegisterReportDTO;*/
	/*public HelpDeskService getHelpDeskService() {
		return helpDeskService;
	}*/
/*	public void setHelpDeskService(HelpDeskService helpDeskService) {
		this.helpDeskService = helpDeskService;
	}*/
	public TbWtCsmrInfoDTO getCsmrInfoDTO() {
		return csmrInfoDTO;
	}
	public void setCsmrInfoDTO(TbWtCsmrInfoDTO csmrInfoDTO) {
		this.csmrInfoDTO = csmrInfoDTO;
	}
	public List<TbWtCsmrInfoDTO> getCsmrInfo() {
		return csmrInfo;
	}
	public void setCsmrInfo(List<TbWtCsmrInfoDTO> csmrInfo) {
		this.csmrInfo = csmrInfo;
	}
	public TbWtCsmrAddDTO getTbWtCsmrAddDTO() {
		return tbWtCsmrAddDTO;
	}
	public void setTbWtCsmrAddDTO(TbWtCsmrAddDTO tbWtCsmrAddDTO) {
		this.tbWtCsmrAddDTO = tbWtCsmrAddDTO;
	}
	public TbWtCsmrInfoDTO getFamilyConnectionDTO() {
		return familyConnectionDTO;
	}
	public void setFamilyConnectionDTO(TbWtCsmrInfoDTO familyConnectionDTO) {
		this.familyConnectionDTO = familyConnectionDTO;
	}
	public String getSaveMode() {
		return saveMode;
	}
	public void setSaveMode(String saveMode) {
		this.saveMode = saveMode;
	}
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}
	public Map<Long, String> getFinanceMap() {
		return financeMap;
	}
	public void setFinanceMap(Map<Long, String> financeMap) {
		this.financeMap = financeMap;
	}
	public Map<Long, String> getBillCycle() {
		return billCycle;
	}
	public void setBillCycle(Map<Long, String> billCycle) {
		this.billCycle = billCycle;
	}
	public List<TbBillMas> getTbBillMas() {
		return tbBillMas;
	}
	public void setTbBillMas(List<TbBillMas> tbBillMas) {
		this.tbBillMas = tbBillMas;
	}
	public List<TbBillMas> getAdjustment() {
		return adjustment;
	}
	public void setAdjustment(List<TbBillMas> adjustment) {
		this.adjustment = adjustment;
	}
	public Map<String, List<TbWtCsmrInfoDTO>> getFamilyConnectionMap() {
		return familyConnectionMap;
	}
	public void setFamilyConnectionMap(Map<String, List<TbWtCsmrInfoDTO>> familyConnectionMap) {
		this.familyConnectionMap = familyConnectionMap;
	}
	public Map<String, Map<String, TbWtCsmrInfoDTO>> getFamilyConnMap() {
		return familyConnMap;
	}
	public void setFamilyConnMap(Map<String, Map<String, TbWtCsmrInfoDTO>> familyConnMap) {
		this.familyConnMap = familyConnMap;
	}
	public BigDecimal getTotalOutstandingAmount() {
		return totalOutstandingAmount;
	}
	public void setTotalOutstandingAmount(BigDecimal totalOutstandingAmount) {
		this.totalOutstandingAmount = totalOutstandingAmount;
	}
	public Date getCutOffDate() {
		return cutOffDate;
	}
	public void setCutOffDate(Date cutOffDate) {
		this.cutOffDate = cutOffDate;
	}
	public String getCutStatus() {
		return cutStatus;
	}
	public void setCutStatus(String cutStatus) {
		this.cutStatus = cutStatus;
	}
	public String getCutReason() {
		return cutReason;
	}
	public void setCutReason(String cutReason) {
		this.cutReason = cutReason;
	}
	public Long getCutOffReading() {
		return cutOffReading;
	}
	public void setCutOffReading(Long cutOffReading) {
		this.cutOffReading = cutOffReading;
	}
	public BigDecimal getTotalOutstandingForPriorAmount() {
		return totalOutstandingForPriorAmount;
	}
	public void setTotalOutstandingForPriorAmount(BigDecimal totalOutstandingForPriorAmount) {
		this.totalOutstandingForPriorAmount = totalOutstandingForPriorAmount;
	}
	public BigDecimal getExcessAmount() {
		return excessAmount;
	}
	public void setExcessAmount(BigDecimal excessAmount) {
		this.excessAmount = excessAmount;
	}
	public BigDecimal getSecurityDeposit() {
		return securityDeposit;
	}
	public void setSecurityDeposit(BigDecimal securityDeposit) {
		this.securityDeposit = securityDeposit;
	}
	public BigDecimal getTempDeposit() {
		return tempDeposit;
	}
	public void setTempDeposit(BigDecimal tempDeposit) {
		this.tempDeposit = tempDeposit;
	}
	public String getSecurityDepositGlCode() {
		return securityDepositGlCode;
	}
	public void setSecurityDepositGlCode(String securityDepositGlCode) {
		this.securityDepositGlCode = securityDepositGlCode;
	}
	public String getTempDepositGlCode() {
		return tempDepositGlCode;
	}
	public void setTempDepositGlCode(String tempDepositGlCode) {
		this.tempDepositGlCode = tempDepositGlCode;
	}
	public String getExcPaymentGlCode() {
		return excPaymentGlCode;
	}
	public void setExcPaymentGlCode(String excPaymentGlCode) {
		this.excPaymentGlCode = excPaymentGlCode;
	}
	public String getSecurityDepositDesc() {
		return securityDepositDesc;
	}
	public void setSecurityDepositDesc(String securityDepositDesc) {
		this.securityDepositDesc = securityDepositDesc;
	}
	public String getExcPaymentDesc() {
		return excPaymentDesc;
	}
	public void setExcPaymentDesc(String excPaymentDesc) {
		this.excPaymentDesc = excPaymentDesc;
	}
	public String getTempDepositGlDesc() {
		return tempDepositGlDesc;
	}
	public void setTempDepositGlDesc(String tempDepositGlDesc) {
		this.tempDepositGlDesc = tempDepositGlDesc;
	}
	public Double getRateCharge() {
		return rateCharge;
	}
	public void setRateCharge(Double rateCharge) {
		this.rateCharge = rateCharge;
	}
	public List<TbBillMas> getTbUnpaidBillMas() {
		return tbUnpaidBillMas;
	}
	public void setTbUnpaidBillMas(List<TbBillMas> tbUnpaidBillMas) {
		this.tbUnpaidBillMas = tbUnpaidBillMas;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getCsCcn() {
		return csCcn;
	}
	public void setCsCcn(String csCcn) {
		this.csCcn = csCcn;
	}
	public List<TbduplicateReceiptDTO> getTbduplicateReceiptDTO() {
		return tbduplicateReceiptDTO;
	}
	public void setTbduplicateReceiptDTO(List<TbduplicateReceiptDTO> tbduplicateReceiptDTO) {
		this.tbduplicateReceiptDTO = tbduplicateReceiptDTO;
	}
	public TbduplicateReceiptDTO getDto() {
		return dto;
	}
	public void setDto(TbduplicateReceiptDTO dto) {
		this.dto = dto;
	}
	public Long getFaYearid() {
		return faYearid;
	}
	public void setFaYearid(Long faYearid) {
		this.faYearid = faYearid;
	}
	public List<FinYearDTO> getFinancialYrList() {
		return financialYrList;
	}
	public void setFinancialYrList(List<FinYearDTO> financialYrList) {
		this.financialYrList = financialYrList;
	}
	public String getReportTypeFlag() {
		return reportTypeFlag;
	}
	public void setReportTypeFlag(String reportTypeFlag) {
		this.reportTypeFlag = reportTypeFlag;
	}
	public List<LookUp> getLocation() {
		return location;
	}
	public void setLocation(List<LookUp> location) {
		this.location = location;
	}
	
	
	


}
