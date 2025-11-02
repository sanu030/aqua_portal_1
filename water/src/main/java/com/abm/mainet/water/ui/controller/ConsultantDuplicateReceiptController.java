package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.FinYearDTORespDTO;
import com.abm.mainet.common.dto.RequestDTO;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.model.Filepaths;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.water.dto.TbduplicateReceiptDTO;
import com.abm.mainet.water.service.CitizenHelpDeskService;
import com.abm.mainet.water.service.INoDuesCertificateService;
import com.abm.mainet.water.ui.model.CitizenHelpDeskModel;

@Primary
@Controller
@RequestMapping("/ConsultantDuplicateReceipt.html")
public class ConsultantDuplicateReceiptController extends AbstractFormController<CitizenHelpDeskModel> {
	
	@Autowired
	private CitizenHelpDeskService citizenHelpDeskService;

	@Resource
	private INoDuesCertificateService noDuesCertificateService;
	
	
	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest) {
		sessionCleanup(httpServletRequest);
		final CitizenHelpDeskModel model = getModel();
		model.setFlag(MainetConstants.FlagN);
		final RequestDTO dto = new RequestDTO();
		dto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		final FinYearDTORespDTO finYearDTORespDTO = noDuesCertificateService.getFinancialYear(dto);
		if (finYearDTORespDTO != null) {
			model.setFinancialYrList(finYearDTORespDTO.getFinList());
		}

		ModelAndView mv = null;
		mv = new ModelAndView("ConsultantDuplicateReceipt", MainetConstants.FORM_NAME, getModel());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getCitizenHelpDeskConsultantReceiptDetails")
	public ModelAndView getCitizenHelpDeskConsultantReceiptDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("ccnNumber") String conNo ,@RequestParam("decision") String decision) throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final CitizenHelpDeskModel model = getModel();
		
		List<TbduplicateReceiptDTO> tbDuplicateReceipt = citizenHelpDeskService.getReceiptDetailsByLicno(orgId,
				conNo,decision);
		if (tbDuplicateReceipt != null && !tbDuplicateReceipt.isEmpty()) {
			model.setTbduplicateReceiptDTO(tbDuplicateReceipt);
		}else {
			 getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.No.Data.Found"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView("ConsultantDuplicateReceiptValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}
	

	@RequestMapping(method = RequestMethod.GET, params = "getConsultantDuplicateReceiptReport")
	public ModelAndView getConsultantDuplicateReceiptReport(final HttpServletRequest httpServletRequest,
			@RequestParam("dupReceiptId") String dupReceiptId ,@RequestParam("serviceId") Long serviceId)
			throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		final CitizenHelpDeskModel model = getModel();
		//getModel().getDto().setDupReceiptId(dupReceiptId);
		getModel().getDto().setReceiptNumber(dupReceiptId);
		getModel().getDto().setServiceId(serviceId);
	
		TbduplicateReceiptDTO tbduplicateReceiptDT = citizenHelpDeskService
				.getCosultantDuplicateReceiptReport(getModel().getDto());
		//FileOutputStream fos = null;
		File someFile = null;
		String filePath = "";
		String pdfNameGenarated = null;
		try {
			if (tbduplicateReceiptDT.getBytes().length > 0) {
				
					filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
							+ "DuplicateReceipt" + MainetConstants.PDF_EXTENSION;
				

				pdfNameGenarated = Filepaths.getfilepath() + filePath;
				someFile = new File(pdfNameGenarated);

				try(FileOutputStream fos = new FileOutputStream(someFile)){
				fos.write(tbduplicateReceiptDT.getBytes());
				fos.flush();
				fos.close();
				filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/");
				}catch(Exception e) {
					e.printStackTrace();
				}finally {
            		logger.info("inside finally block");
                }
			}
		} catch (Exception ex) {
			logger.error("Exception while Calling Duplicate Bill Receipt report:" + ex);
		}finally {
    		logger.info("inside finally block");
        }
		this.getModel().setFilePath(filePath);
		return new ModelAndView("viewHelp", MainetConstants.FORM_NAME, this.getModel());
	}

}
