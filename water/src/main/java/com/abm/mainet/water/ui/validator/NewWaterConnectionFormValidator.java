package com.abm.mainet.water.ui.validator;

import java.util.regex.Pattern;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.dto.LocationDTO;
import com.abm.mainet.common.service.LocationService;
import com.abm.mainet.common.ui.validator.BaseEntityValidator;
import com.abm.mainet.common.ui.validator.EntityValidationContext;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.water.dto.AdditionalOwnerInfoDTO;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;

@Primary @Component
public class NewWaterConnectionFormValidator extends BaseEntityValidator<NewWaterConnectionFormModel> {

    @Autowired
    private INewWaterConnectionService iNewWaterConnectionService;
    
    @Resource
    private LocationService iLocationMasService;

    @Override
    protected void performValidations(final NewWaterConnectionFormModel model,
            final EntityValidationContext<NewWaterConnectionFormModel> entityValidationContext) {
        final ApplicationSession session = ApplicationSession.getInstance();

        if (model.getReqDTO().getIsConsumer() == null) {

            if (model.getCsmrInfo().getAddress().getCsAddressLine1() == null
                    || model.getCsmrInfo().getAddress().getCsAddressLine1().isEmpty()) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ConsumerArea"));
            }
            if (model.getCsmrInfo().getAddress().getCsPinCode() == null
                    || model.getCsmrInfo().getAddress().getCsPinCode().isEmpty()) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ConsumerPincode"));
            } else {
                if (model.getCsmrInfo().getAddress().getCsPinCode().length() < 6 || !model.getCsmrInfo().getAddress()
                        .getCsPinCode().startsWith(MainetConstants.Common_Constant.NUMBER.FOUR)) {
                    entityValidationContext.addOptionConstraint("pinCode.invalid.consumer");
                }
            }

        }

        if (model.getReqDTO().getIsBillingAddressSame() == null) {

            if ((model.getCsmrInfo().getAddress().getCsPostalAddressLine1() == null)
                    || model.getCsmrInfo().getAddress().getCsPostalAddressLine1().isEmpty()) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.validation.billingArea"));
            }
            if (model.getCsmrInfo().getAddress().getCsPostalPinCode() == null
                    || model.getCsmrInfo().getAddress().getCsPostalPinCode().isEmpty()) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.validation.billingPincode"));
            } else {
                if (model.getCsmrInfo().getAddress().getCsPostalPinCode().length() < 6 || !model.getCsmrInfo().getAddress()
                        .getCsPostalPinCode().startsWith(MainetConstants.Common_Constant.NUMBER.FOUR)) {
                    entityValidationContext.addOptionConstraint("pinCode.invalid.billing");
                }
            }

        }
        /*
         * entityValidationContext.rejectIfNotSelected(model.getCsmrInfo().getCsO , "csOtitle");
         * entityValidationContext.rejectIfEmpty(model.getCsmrInfo().getCsOname(), "csOname");
         * entityValidationContext.rejectIfEmpty(model.getCsmrInfo().getCsOlname(), "csOlname"); if
         * (model.getCsmrInfo().getCsOadd() == null || model.getCsmrInfo().getCsOadd().isEmpty()) {
         * entityValidationContext.addOptionConstraint(session.getMessage("water.validation.OwnerArea")); } if
         * (model.getCsmrInfo().getOpincode() == null || model.getCsmrInfo().getOpincode().isEmpty()) {
         * entityValidationContext.addOptionConstraint(session.getMessage("water.validation.OwnerPincode")); }
         * 
         * 
         */
        if (MainetConstants.WaterServiceShortCode.WATER_NEW_CONNECION.equals(model.getReqDTO().getServiceShortCode())) {
        	String code1 = CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsCcnCategory1()).getLookUpCode();
        	
        	String groupCatogry = CommonMasterUtility.getNonHierarchicalLookUpObject(model.getCsmrInfo().getGroupCategory()).getLookUpCode();
        	
			/*
			 * if ((code1.equals("L") ||
			 * code1.equals("C"))&&groupCatogry.equalsIgnoreCase("PRIVATE")) { String msg =
			 * iNewWaterConnectionService.validateSACNumber(model.getReqDTO().getPropertyNo(
			 * ), model.getApplicantDetailDto().getDwzid1()); if
			 * (!MainetConstants.FlagS.equals(msg)) {
			 * entityValidationContext.addOptionConstraint(msg); } }
			 */
         
        // changes are done as per request came by mail subject to 'Application for labor drinking connection not processed due to no SAC no' from EEMeters
        	
        if (MainetConstants.WaterServiceShortCode.WATER_NEW_CONNECION.equals(model.getReqDTO().getServiceShortCode())) {
        	/*if((!groupCatogry.equalsIgnoreCase("PRIVATE") && !(code1.equals("L") || code1.equals("C"))) && (model.getReqDTO().getPropertyNo() == null || model.getReqDTO().getPropertyNo().isEmpty()) ){
        		 entityValidationContext.addOptionConstraint(session.getMessage("water.propNo.errMsg"));
        	}else */
        	 if (model.getApplicantDetailDto().getDwzid1() != null) {
             /*	LocationDTO wardLocation = null;
				try {
					wardLocation = iLocationMasService.getLocationById(model.getApplicantDetailDto().getDwzid1(),MainetConstants.DEFAULT_LANGUAGE_ID);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
                 String wardAddress = replaceNull(wardLocation.getLocNameEng()) ;*/
                 
             
        //	long locId= model.getApplicantDetailDto().getDwzid1();
                 
        	if(!(model.getApplicantDetailDto().getDwzid1() == 45)) {
        		if(!(model.getApplicantDetailDto().getDwzid1() ==44)) {
        			if(!(model.getApplicantDetailDto().getDwzid1() ==32)) {
        				if((code1.equals("H") || code1.equals("P") /*|| (groupCatogry.equalsIgnoreCase("PRIVATE"))*/)&&(model.getReqDTO().getPropertyNo() == null || model.getReqDTO().getPropertyNo().isEmpty()) ) {
        	        		entityValidationContext.addOptionConstraint(session.getMessage("water.propNo.errMsg"));
        	        	}else if (model.getReqDTO().getPropertyNo() != null&&!model.getReqDTO().getPropertyNo().isEmpty()&&model.getReqDTO().getPropertyNo().length() < 15) {
        	                entityValidationContext.addOptionConstraint(session.getMessage("water.propNo.maxLength"));
        	            } else if(model.getReqDTO().getPropertyNo()!=null&&!model.getReqDTO().getPropertyNo().isEmpty()){
        	               /* String msg = iNewWaterConnectionService.validateSACNumber(model.getReqDTO().getPropertyNo(),
        	                        model.getApplicantDetailDto().getDwzid1());
        	                if (!MainetConstants.FlagS.equals(msg)) {
        	                    entityValidationContext.addOptionConstraint(msg);
        	                }*/
        	            }
        			}
        			
        		}
        	}
        }
        	
        } 
        } else if (MainetConstants.WaterServiceShortCode.WATER_NEW_CONNECION_SLUM
                .equals(model.getReqDTO().getServiceShortCode())) {
            String code = CommonMasterUtility.getHierarchicalLookUp(model.getCsmrInfo().getCsTrmGroup1()).getLookUpCode();
            if ("C".equals(code)) {
                if (model.getCsmrInfo().getCsReason() == null || model.getCsmrInfo().getCsReason().isEmpty()) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.slum.mmcAct"));
                } else {/*
                    if (model.getCsmrInfo().getCsReason().equals(MainetConstants.FlagY)) {
                        if (model.getCsmrInfo().getOwnerList() == null || model.getCsmrInfo().getOwnerList().isEmpty()
                                || model.getCsmrInfo().getOwnerList().size() > 1) {
                            entityValidationContext.addOptionConstraint(session.getMessage("water.slum.1member"));
                        }
                    } else {
                        if (model.getCsmrInfo().getOwnerList() == null || model.getCsmrInfo().getOwnerList().isEmpty()
                                || model.getCsmrInfo().getOwnerList().size() < 5) {
                            entityValidationContext.addOptionConstraint(session.getMessage("water.slum.5member"));
                        }
                    }
                    //commented bcoz for non residential no criteria 
                */ 
                	  if (model.getCsmrInfo().getOwnerList() == null || model.getCsmrInfo().getOwnerList().isEmpty()) {
                          entityValidationContext.addOptionConstraint(session.getMessage("water.slum.1member"));
                      }
                	}
            } else {
                if (model.getCsmrInfo().getOwnerList() == null || model.getCsmrInfo().getOwnerList().isEmpty()
                        || model.getCsmrInfo().getOwnerList().size() < 5) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.slum.5member"));
                }
            }
        }

        /*
         * else { Map<String, String> propMas = waterCommonService.validateAndFetchProperty(
         * model.getReqDTO().getPropertyNo().trim(), UserSession.getCurrent().getOrganisation().getOrgid()); if (propMas != null
         * && !propMas.isEmpty()) { model.getReqDTO().setPropertyOutStanding(
         * propMas.get(MainetConstants.NewWaterServiceConstants.PROPERTY_INTEGRATION.RESPONSE_AMOUNT)); } else {
         * model.getReqDTO().setPropertyOutStanding(null);
         * entityValidationContext.addOptionConstraint(session.getMessage("water.valid.property")); } }
         */

        performGroupValidation("csmrInfo.csTrmGroup");
        performGroupValidation("csmrInfo.csCcnCategory");
        entityValidationContext.rejectIfNotSelected(model.getCsmrInfo().getCsCcnSize(), "csCcnSize");
        entityValidationContext.rejectIfNotSelected(model.getCsmrInfo().getGroupCategory(), "groupCategory");

        if ((model.getReqDTO().getIsULBRegisterd() != null)
                && model.getReqDTO().getIsULBRegisterd().equals(MainetConstants.Common_Constant.NO)){ 
        	 if (model.getCsmrInfo().getCsTrmGroup1() != null && !CommonMasterUtility
				.getHierarchicalLookUp(model.getCsmrInfo().getCsTrmGroup1()).getLookUpCode().equals("D")) {
            if (model.getCsmrInfo().getPlumId() == null || model.getCsmrInfo().getPlumId() <= 0) {
                entityValidationContext.addOptionConstraint(session.getMessage("water.valid.plumber"));
            }
        }
        }
        if ((model.getReqDTO().getDocumentList() != null) && !model.getReqDTO().getDocumentList().isEmpty()) {
            for (final DocumentDetailsVO doc : model.getReqDTO().getDocumentList()) {
                if (doc.getCheckkMANDATORY().equals(MainetConstants.MENU.Y)) {
                    if (doc.getDocumentByteCode() == null) {
                        entityValidationContext.addOptionConstraint(session.getMessage("water.fileuplaod.validtnMsg"));
                        break;
                    }
                }
            }
        }

        if (model.getReqDTO().getServiceShortCode().equals(MainetConstants.WaterServiceShortCode.WATER_NEW_CONNECION_SLUM)) {
            for (final AdditionalOwnerInfoDTO owner : model.getCsmrInfo().getOwnerList()) {
                if ((owner.getOwnerFirstName() != null) &&
                        owner.getOwnerFirstName().equals(MainetConstants.BLANK)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ownerfirstname"));
                }
                if ((owner.getOwnerLastName() != null) && owner.getOwnerLastName().equals(MainetConstants.BLANK)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ownerlastname"));
                }
                if ((owner.getOwnerTitle() != null) && owner.getOwnerTitle().equals(MainetConstants.Common_Constant.ZERO_SEC)) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.ctitle"));
                }
                if (owner.getCaoAddEligible() == null || owner.getCaoAddEligible() <= 0) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.addressEligible"));
                }
             
               if(model.getPrior2001Conn()!=null && model.getPrior2001Conn().equals(MainetConstants.FlagY)) {
                    if (owner.getCaoEligible() == null || owner.getCaoEligible() <= 0) {
                        entityValidationContext.addOptionConstraint(session.getMessage("water.validation.eligiblecriteria"));
                    }
                    
                    
                    
                    
                if (owner.getCaoEligibleDoc() == null || owner.getCaoEligibleDoc().isEmpty()) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.eligiblecriteriaDoc"));
                }else {
                    if(owner.getCaoAddEligible() >= 0) {
                        String LookupCode = CommonMasterUtility.findLookUpCode(MainetConstants.CommonConstants.ADD, 1L, owner.getCaoAddEligible()); /*getNonHierarchicalLookUpObjectByPrefix(owner.getCaoAddEligible(),
                                1L, MainetConstants.CommonConstants.ADD).getLookUpCode();*/
                        if(LookupCode.equals(MainetConstants.CommonConstants.AADHAR_CARD)) {
                            if (owner.getCaoAddEligibleDoc().length() != 12
                                    || !Pattern.matches("[0-9]{12}", owner.getCaoAddEligibleDoc().toString())) {
                                entityValidationContext
                                        .addOptionConstraint(session.getMessage("water.validation.eligibleAadharCard"));
                            }
                        }else {
                            if(owner.getCaoEligibleDoc().length()>15) {
                                entityValidationContext
                                        .addOptionConstraint(session.getMessage("water.validation.eligiblevalidAddressProof"));
                            }
                        }
                        
                    }
                }

            }
                
                if (owner.getCaoAddEligibleDoc() == null || owner.getCaoAddEligibleDoc().isEmpty()) {
                    entityValidationContext.addOptionConstraint(session.getMessage("water.validation.addressEligibleDoc"));
                }    
        }
            
    }
    }

	
	
	private String replaceNull(String name) {
        if (name == null) {
            name = MainetConstants.BLANK;
        }
        return name;
    }
}
