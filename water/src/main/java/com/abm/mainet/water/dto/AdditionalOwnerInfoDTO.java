package com.abm.mainet.water.dto;

import java.io.Serializable;
import java.util.Date;

import org.codehaus.jackson.annotate.JsonAutoDetect;
import org.codehaus.jackson.map.annotate.JsonDeserialize;
import org.codehaus.jackson.map.annotate.JsonSerialize;

@JsonAutoDetect
@JsonSerialize
@JsonDeserialize
public class AdditionalOwnerInfoDTO implements Serializable {

    private static final long serialVersionUID = 8794489611711594319L;
    private String ownerTitle;
    private String ownerFirstName;
    private String ownerMiddleName;
    private String ownerLastName;
    private Long cao_id;
    private TbWtCsmrInfoDTO csIdn;
    private Long caoEligible;
    private String caoEligibleDoc;
    private Long caoAddEligible;
    private String caoAddEligibleDoc;
    private Long orgid;
    private Long userId;
    private Long langId;
    private Date lmoddate;
    private Long updatedBy;
    private Date updatedDate;
    private String lgIpMac;
    private String lgIpMacUpd;
    private String memStatus;
    private String docStatus;
    private String remark;
    private String wtReqEligbl;

    // additional owner detail for change of ownership
    private Long caoNewTitle;
    private String caoNewFName;
    private String caoNewMName;
    private String caoNewLName;
    private Long caoNewGender;
    private Long caoNewUID;
    private String isDeleted;

    public String getOwnerTitle() {
        return ownerTitle;
    }

    public void setOwnerTitle(String ownerTitle) {
        this.ownerTitle = ownerTitle;
    }

    public String getOwnerFirstName() {
        return ownerFirstName;
    }

    public void setOwnerFirstName(String ownerFirstName) {
        this.ownerFirstName = ownerFirstName;
    }

    public String getOwnerMiddleName() {
        return ownerMiddleName;
    }

    public void setOwnerMiddleName(String ownerMiddleName) {
        this.ownerMiddleName = ownerMiddleName;
    }

    public String getOwnerLastName() {
        return ownerLastName;
    }

    public void setOwnerLastName(String ownerLastName) {
        this.ownerLastName = ownerLastName;
    }

    public Long getCao_id() {
        return cao_id;
    }

    public void setCao_id(Long cao_id) {
        this.cao_id = cao_id;
    }

    public TbWtCsmrInfoDTO getCsIdn() {
        return csIdn;
    }

    public void setCsIdn(TbWtCsmrInfoDTO csIdn) {
        this.csIdn = csIdn;
    }

    public Long getCaoEligible() {
        return caoEligible;
    }

    public void setCaoEligible(Long caoEligible) {
        this.caoEligible = caoEligible;
    }

    public String getCaoEligibleDoc() {
        return caoEligibleDoc;
    }

    public void setCaoEligibleDoc(String caoEligibleDoc) {
        this.caoEligibleDoc = caoEligibleDoc;
    }

    public Long getCaoAddEligible() {
        return caoAddEligible;
    }

    public void setCaoAddEligible(Long caoAddEligible) {
        this.caoAddEligible = caoAddEligible;
    }

    public String getCaoAddEligibleDoc() {
        return caoAddEligibleDoc;
    }

    public void setCaoAddEligibleDoc(String caoAddEligibleDoc) {
        this.caoAddEligibleDoc = caoAddEligibleDoc;
    }

    public Long getOrgid() {
        return orgid;
    }

    public void setOrgid(Long orgid) {
        this.orgid = orgid;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getLangId() {
        return langId;
    }

    public void setLangId(Long langId) {
        this.langId = langId;
    }

    public Date getLmoddate() {
        return lmoddate;
    }

    public void setLmoddate(Date lmoddate) {
        this.lmoddate = lmoddate;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public String getLgIpMac() {
        return lgIpMac;
    }

    public void setLgIpMac(String lgIpMac) {
        this.lgIpMac = lgIpMac;
    }

    public String getLgIpMacUpd() {
        return lgIpMacUpd;
    }

    public void setLgIpMacUpd(String lgIpMacUpd) {
        this.lgIpMacUpd = lgIpMacUpd;
    }

    public String getMemStatus() {
        return memStatus;
    }

    public void setMemStatus(String memStatus) {
        this.memStatus = memStatus;
    }

    public String getDocStatus() {
        return docStatus;
    }

    public void setDocStatus(String docStatus) {
        this.docStatus = docStatus;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Long getCaoNewTitle() {
        return caoNewTitle;
    }

    public void setCaoNewTitle(Long caoNewTitle) {
        this.caoNewTitle = caoNewTitle;
    }

    public String getCaoNewFName() {
        return caoNewFName;
    }

    public void setCaoNewFName(String caoNewFName) {
        this.caoNewFName = caoNewFName;
    }

    public String getCaoNewMName() {
        return caoNewMName;
    }

    public void setCaoNewMName(String caoNewMName) {
        this.caoNewMName = caoNewMName;
    }

    public String getCaoNewLName() {
        return caoNewLName;
    }

    public void setCaoNewLName(String caoNewLName) {
        this.caoNewLName = caoNewLName;
    }

    public Long getCaoNewGender() {
        return caoNewGender;
    }

    public void setCaoNewGender(Long caoNewGender) {
        this.caoNewGender = caoNewGender;
    }

    public Long getCaoNewUID() {
        return caoNewUID;
    }

    public void setCaoNewUID(Long caoNewUID) {
        this.caoNewUID = caoNewUID;
    }

    public String getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(String isDeleted) {
        this.isDeleted = isDeleted;
    }

    public String getWtReqEligbl() {
        return wtReqEligbl;
    }

    public void setWtReqEligbl(String wtReqEligbl) {
        this.wtReqEligbl = wtReqEligbl;
    }

}
