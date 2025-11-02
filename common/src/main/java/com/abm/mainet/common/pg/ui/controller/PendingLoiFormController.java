package com.abm.mainet.common.pg.ui.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedHashMap;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.pg.dto.LoiPaymentSearchDTO;
import com.abm.mainet.common.pg.ui.model.PendingLoiFormModel;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.model.Filepaths;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.integration.ws.JersyCall;
import com.fasterxml.jackson.databind.ObjectMapper;
@Primary
@Controller
@RequestMapping("/PendingLoiForm.html")
public class PendingLoiFormController extends AbstractFormController<PendingLoiFormModel> {
    private static final Logger LOGGER = LoggerFactory.getLogger(RePaymentFormController.class);

    @RequestMapping(params = "edit", method = { RequestMethod.POST })
    public ModelAndView editForm(@RequestParam final String rowId, @RequestParam final long taskId,
            final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        if (getModel().doAuthorizationForRefNum(rowId)) {
            LoiPaymentSearchDTO requestDTO = new LoiPaymentSearchDTO();
            requestDTO.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
            if(rowId.matches("[0-9]+")) {
            requestDTO.setApplicationId(Long.valueOf(rowId));
            }else {
            	requestDTO.setRefNum(rowId);
            }

            LinkedHashMap<Long, Object> responseObj = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(
                    requestDTO, ServiceEndpoints.JercyCallURL.DASHBOARD_LOI_PAYMENT);

            if (responseObj != null && !responseObj.isEmpty()) {
                String d = new JSONObject(responseObj).toString();
                try {
                    LoiPaymentSearchDTO app = new ObjectMapper().readValue(d, LoiPaymentSearchDTO.class);
                    getModel().setDto(app);
                    getModel().setServiceId(app.getLoiMasData().getLoiServiceId());
                    getModel().setTaskId(taskId);
                } catch (Exception ex) {
                    LOGGER.error("Exception while casting CitizenDashBoardResDTO to rest response :" + ex);
                }
            }
        } else {
            getModel().addValidationError(
                    getApplicationSession().getMessage("not.authorized.user"));
        }

        return this.defaultResult();
         
    }

    
    @RequestMapping(params = "PrintJasperReport", method = { RequestMethod.POST, RequestMethod.GET })
    public ModelAndView printRegularBill(final HttpServletRequest request) {
        bindModel(request);
        final PendingLoiFormModel model = getModel();
        /*
         * if (model.getRcptId().size() == 0) { model.addValidationError("No Receipt Found To Print"); return
         * customResult("PosResponseAfterPayment"); }
         */
        LoiPaymentSearchDTO dto=null;
       
        LinkedHashMap<Long, Object> responseObj = (LinkedHashMap<Long, Object>) JersyCall.callRestTemplateClient(
                model.getDto(), ServiceEndpoints.JercyCallURL.LOI_PAYMENT_JASPER);
        //FileOutputStream fos = null;
        File someFile = null;
        String  filePath="";
        String pdfNameGenarated = null;
        try {
        if (responseObj != null && !responseObj.isEmpty()) {
            String d = new JSONObject(responseObj).toString();
           
            	
                  dto = new ObjectMapper().readValue(d, LoiPaymentSearchDTO.class);
                  if(dto.getBytes().length>0) {
                   filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
  						+ dto.getFile().getName();
  				pdfNameGenarated = Filepaths.getfilepath() + filePath;
                  someFile = new File(pdfNameGenarated);

                  try(FileOutputStream fos = new FileOutputStream(someFile)){
                  fos.write(dto.getBytes());
                  fos.flush();
                  fos.close();
            	} catch (Exception e) {
            	    e.printStackTrace();
            	}finally {
            		LOGGER.info("inside finally block");
                }
             
        }  }
        
        } catch (Exception ex) {
            LOGGER.error("Exception while casting CitizenDashBoardResDTO to rest response :" + ex);
        }finally {
        	LOGGER.info("inside finally block");
        }
        filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
      //  this.getModel().setFilePath(path);
       // return new ModelAndView("ReceiptView", MainetConstants.FORM_NAME, model);
        this.getModel().setFilePath(filePath);

        return new ModelAndView("ReceiptView", MainetConstants.FORM_NAME, model);
    }
}
