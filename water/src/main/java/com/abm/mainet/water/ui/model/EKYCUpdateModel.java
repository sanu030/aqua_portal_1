package com.abm.mainet.water.ui.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.ui.model.AbstractFormModel;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.water.dto.EKYCUpdateDTO;

@Primary
@Component
@Scope("session")
public class EKYCUpdateModel extends AbstractFormModel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private EKYCUpdateDTO eKycDto = new EKYCUpdateDTO();

	private List<DocumentDetailsVO> checkList = new ArrayList<>();
	
	private String serviceShrtName;
	
	private String viewMode;
	
	
	 public void setRequestApplicantDetails() { 
	        geteKycDto().setmName(eKycDto.getCsMname());
	        geteKycDto().setfName(eKycDto.getCsName());
	        geteKycDto().setlName(eKycDto.getlName());
	        geteKycDto().setEmail(eKycDto.getCsEmailId());
	        geteKycDto().setMobileNo(eKycDto.getMobileNo());
	        if(eKycDto.getCsPhoneNo()!=null)
	        geteKycDto().setCsPhoneNo(eKycDto.getCsPhoneNo());
	        if(org.apache.commons.lang.StringUtils.isNotEmpty(eKycDto.getCsTitle()))
	        geteKycDto().setTitleId(Long.valueOf(eKycDto.getCsTitle()));
	        geteKycDto().setLangId((long) MainetConstants.DEFAULT_LANGUAGE_ID);
	    }

	public List<DocumentDetailsVO> getCheckList() {
		return checkList;
	}

	public void setCheckList(List<DocumentDetailsVO> checkList) {
		this.checkList = checkList;
	}

	public EKYCUpdateDTO geteKycDto() {
		return eKycDto;
	}

	public String getServiceShrtName() {
		return serviceShrtName;
	}

	public void setServiceShrtName(String serviceShrtName) {
		this.serviceShrtName = serviceShrtName;
	}

	public void seteKycDto(EKYCUpdateDTO eKycDto) {
		this.eKycDto = eKycDto;
	}

	public String getViewMode() {
		return viewMode;
	}

	public void setViewMode(String viewMode) {
		this.viewMode = viewMode;
	}
	
	   public String getOutputPath() {
	        return MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
	                + UserSession.getCurrent().getOrganisation().getOrgid() + MainetConstants.FILE_PATH_SEPARATOR
	                + MainetConstants.DirectoryTree.SLIDER_IMAGE;
	    }

}
