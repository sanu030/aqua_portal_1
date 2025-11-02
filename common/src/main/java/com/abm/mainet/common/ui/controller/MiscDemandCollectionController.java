package com.abm.mainet.common.ui.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.ReceivableDemandEntryDTO;
import com.abm.mainet.common.service.IReceivableDemandEntryService;
import com.abm.mainet.common.ui.model.MiscDemandCollectionModel;
import com.abm.mainet.common.util.CommonMasterUtility;
import com.abm.mainet.common.util.UserSession;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;

/**
 * @author satish.kadu
 *
 */
@Primary @Controller
@RequestMapping("/MiscDemandCollection.html")
public class MiscDemandCollectionController extends AbstractFormController<MiscDemandCollectionModel> {

    protected final Logger logger = Logger.getLogger(MiscDemandCollectionController.class);

    @Autowired
    private IReceivableDemandEntryService receivableDemandEntryService;


    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        this.getModel().setCommonHelpDocs("MiscDemandCollection.html");
        return defaultResult();
    }

    /**
     * @param billNo
     * @param httpServletRequest
     * @return complete bill Details with outstanding Amount
     */
    @RequestMapping(method = { RequestMethod.POST }, params = "searchBillPay")
    public ModelAndView searchMscDemandEntry(@RequestParam(value ="billNo", required = false) final String billNo,
            @RequestParam("consumerNo") String refNumber, final HttpServletRequest httpServletRequest) {
        logger.info("Searching Bill Number  :" + billNo);
        try {
            bindModel(httpServletRequest);
            searchBill(billNo, refNumber);
        } catch (Exception e) {
            logger.error("Exception while printing challan :", e);
            this.getModel().addValidationError(this.getModel().getAppSession().getMessage(MainetConstants.ReceivableDemandEntry.SEARCH_BILL_NO_EXCEPTION) + billNo);
        }
        if (this.getModel().hasValidationErrors()) {
            return customDefaultMyResult("MiscDemandCollection");
        } else {
            return new ModelAndView(MainetConstants.ReceivableDemandEntry.MISC_JSP_FORM_SEARCH, MainetConstants.FORM_NAME, this.getModel());
        }
    }

    private void searchBill(String billNo, String refNumber) throws JsonParseException, JsonMappingException, IOException {
        Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        List<ReceivableDemandEntryDTO> newReceivableDemandEntryDtoList = new ArrayList<>();
        int dueDates = Integer.parseInt(CommonMasterUtility.getDefaultValueByOrg(MainetConstants.ReceivableDemandEntry.SUPPLEMENTRY_BILL_DUE_DATE,UserSession.getCurrent().getOrganisation()).getLookUpCode().toString());
        List<ReceivableDemandEntryDTO> receivableDemandEntryDtoList = receivableDemandEntryService.getBillInfoListByBillNoOrRefNo(billNo, refNumber, dueDates, orgId);
        Long getCustomerInfo = 1L;

        if (receivableDemandEntryDtoList == null || receivableDemandEntryDtoList.isEmpty()) {
            this.getModel().addValidationError(this.getModel().getAppSession().getMessage(MainetConstants.ReceivableDemandEntry.BILL_NUMBER_NOT_FOUND) + billNo + ":" + refNumber);
        } else {
            if (receivableDemandEntryDtoList.size() == 1 && receivableDemandEntryDtoList.get(0).getApplicationId()!=null) {                
                this.getModel().setBillAgainstCCN(false);
            } else { 
                if(receivableDemandEntryDtoList.get(0).getApplicationId()!=null) {
                    this.getModel().setBillAgainstCCN(false);
                }else {
                    this.getModel().setBillAgainstCCN(true);
                }                
            }
            for (ReceivableDemandEntryDTO receivableDemandEntryDto : receivableDemandEntryDtoList) {
                if (getCustomerInfo.equals(1L)) {
                    this.getModel().setReceivableDemandEntryDto(receivableDemandEntryDto);
                    getCustomerInfo++;
                }
                if (receivableDemandEntryDto.getReceiptId() != null) {
                    this.getModel().addValidationError(this.getModel().getAppSession().getMessage(MainetConstants.ReceivableDemandEntry.BILL_PAID) + billNo);
                } else {
                    Calendar c = Calendar.getInstance();
                    c.setTime(receivableDemandEntryDto.getCreatedDate());
                    c.add(Calendar.DAY_OF_MONTH, dueDates);
                    if (!(new Date().before(receivableDemandEntryDto.getCreatedDate()) || new Date().after(c.getTime()))) {                       
                            receivableDemandEntryDto.setSliStatus(MainetConstants.Common_Constant.ACTIVE);                     
                    } else {
                        this.getModel().addValidationError(this.getModel().getAppSession().getMessage(MainetConstants.ReceivableDemandEntry.BILL_DUE_DATE_OVER) + billNo);
                    }
                }
                newReceivableDemandEntryDtoList.add(receivableDemandEntryDto);
            }
            this.getModel().setReceivableDemandEntryDtosList(newReceivableDemandEntryDtoList);
        }
    }
    
    @RequestMapping(method = { RequestMethod.POST, RequestMethod.GET}, params = "searchSupplementaryBill")
    public ModelAndView searchSupplementaryBill(@RequestParam(value ="billNo", required = false) final String billNo,
            @RequestParam("appId") String appId, final HttpServletRequest httpServletRequest) {
        logger.info("Searching Bill for application number Number  :" + appId);
        try {
            bindModel(httpServletRequest);
            searchBill(billNo, appId);
        } catch (Exception e) {
            logger.error("Exception while printing challan :", e);
            this.getModel().addValidationError(this.getModel().getAppSession().getMessage(MainetConstants.ReceivableDemandEntry.SEARCH_BILL_NO_EXCEPTION) + billNo);
        }        
        ModelAndView mv =  new ModelAndView("MiscDemandCollectionSearchBase", MainetConstants.FORM_NAME, this.getModel());
        if (this.getModel().hasValidationErrors()) {
            mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, this.getModel().getBindingResult());
        }        
       	return mv;      
    }

 
}