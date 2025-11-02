package com.abm.mainet.common.dto;

import java.io.Serializable;

public class VendorMasterDTO implements Serializable{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2952718683389470190L;

	private Long vendorId;
	
	private String vendorCode;
	
	private String vendorMobNo;
	
	private String vendorEmailId;
	
	private String vendorName;

	public Long getVendorId() {
		return vendorId;
	}

	public void setVendorId(Long vendorId) {
		this.vendorId = vendorId;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getVendorMobNo() {
		return vendorMobNo;
	}

	public void setVendorMobNo(String vendorMobNo) {
		this.vendorMobNo = vendorMobNo;
	}

	public String getVendorEmailId() {
		return vendorEmailId;
	}

	public void setVendorEmailId(String vendorEmailId) {
		this.vendorEmailId = vendorEmailId;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

}
