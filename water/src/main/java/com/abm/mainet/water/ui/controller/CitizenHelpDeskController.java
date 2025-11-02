package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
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
import com.abm.mainet.common.dto.TbBillMas;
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
@RequestMapping("/CitizenHelpDesk.html")
public class CitizenHelpDeskController extends AbstractFormController<CitizenHelpDeskModel> {
	private static Logger logger = Logger.getLogger(CitizenHelpDeskController.class);

	/*
	 * @Autowired private HelpDeskService helpDeskService;
	 */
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
		mv = new ModelAndView("CitizenHelpDesk", MainetConstants.FORM_NAME, getModel());
		return mv;
	}

	 
	@RequestMapping(method = RequestMethod.POST, params = "searchBillPay")
	public ModelAndView getCitizenHelpDeskReceiptDetailsBySearch(final HttpServletRequest httpServletRequest,
			@RequestParam(value ="consumerNo") String conNo) throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final CitizenHelpDeskModel model = getModel();
		
		model.setFlag(MainetConstants.FlagN);
		model.setCsCcn(conNo);
		final RequestDTO dto = new RequestDTO();
		dto.setOrgId(UserSession.getCurrent().getOrganisation().getOrgid());
		final FinYearDTORespDTO finYearDTORespDTO = noDuesCertificateService.getFinancialYear(dto);
		if (finYearDTORespDTO != null) {
			model.setFinancialYrList(finYearDTORespDTO.getFinList());
		}

		List<TbduplicateReceiptDTO> tbDuplicateReceipt = citizenHelpDeskService.getReceiptDetailsByConnectionNo(orgId,
				conNo);
		if (tbDuplicateReceipt != null && !tbDuplicateReceipt.isEmpty()) {
			model.setTbduplicateReceiptDTO(tbDuplicateReceipt);
		}
		ModelAndView mv = null;
		 return new ModelAndView("DuplicateReceiptUlbHome", MainetConstants.FORM_NAME, model);
		/*mv = new ModelAndView("DuplicateReceiptUlbHome", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;*/
	}
	
	@RequestMapping(method = RequestMethod.POST, params = "getCitizenHelpDeskBillDetails")
	public ModelAndView getCitizenHelpDeskDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("ccnNumber") String conNo) throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final CitizenHelpDeskModel model = getModel();
		List<TbBillMas> tbBillMas = citizenHelpDeskService.getDetailsByConnectionNo(orgId, conNo);
		if (tbBillMas != null && !tbBillMas.isEmpty()) {
			model.setTbBillMas(tbBillMas);
		}
		ModelAndView mv = null;
		mv = new ModelAndView("CitizenHelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.POST, params = "getCitizenHelpDeskReceiptDetails")
	public ModelAndView getCitizenHelpDeskReceiptDetails(final HttpServletRequest httpServletRequest,
			@RequestParam("ccnNumber") String conNo) throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
		final CitizenHelpDeskModel model = getModel();
		List<TbduplicateReceiptDTO> tbDuplicateReceipt = citizenHelpDeskService.getReceiptDetailsByConnectionNo(orgId,
				conNo);
		if (tbDuplicateReceipt != null && !tbDuplicateReceipt.isEmpty()) {
			model.setTbduplicateReceiptDTO(tbDuplicateReceipt);
		}else {
			 getModel().addValidationError(ApplicationSession.getInstance().getMessage("water.No.Data.Found"));
		}
		ModelAndView mv = null;
		mv = new ModelAndView("CitizenHelpDeskValidn", MainetConstants.FORM_NAME, getModel());
		mv.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
		return mv;
	}

	@RequestMapping(method = RequestMethod.GET, params = "getDuplicateBillReceiptReport")
	public ModelAndView getDuplicateBillReceiptReport(final HttpServletRequest httpServletRequest,
			@RequestParam("billReceiptId") Long billReceiptId,@RequestParam("dupReceiptId") String dupReceiptId,@RequestParam("receiptType") String receiptType,@RequestParam("flag") String flag,
			@RequestParam("faYearid") Long faYearid, @RequestParam("ccnNumber") String conNo)
			throws JsonParseException, JsonMappingException, IOException {
		bindModel(httpServletRequest);
		getModel().getDto().setBillReceiptId(billReceiptId);
		getModel().getDto().setDupReceiptId(dupReceiptId);
		getModel().getDto().setApplicationType(receiptType);
		getModel().getDto().setFlag(flag);
		getModel().getDto().setFaYearid(faYearid);
		getModel().getDto().setCsCcn(conNo);

		TbduplicateReceiptDTO tbduplicateReceiptDT = citizenHelpDeskService
				.getDuplicateBillReceiptReport(getModel().getDto());
		//FileOutputStream fos = null;
		File someFile = null;
		String filePath = "";
		String pdfNameGenarated = null;
		try {
			if (tbduplicateReceiptDT.getBytes().length > 0) {
				if (flag.equals("B")) {
					filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
							+ "DuplicateBill" +MainetConstants.operator.UNDER_SCORE+billReceiptId+ MainetConstants.PDF_EXTENSION;
				} else if (flag.equals("R")) {
					filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
							+ "DuplicateReceipt" +MainetConstants.operator.UNDER_SCORE+dupReceiptId+ MainetConstants.PDF_EXTENSION;
				}else if (flag.equals("D")) {
					filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
							+ "DuplicateReceipt" +MainetConstants.operator.UNDER_SCORE+dupReceiptId+ MainetConstants.PDF_EXTENSION;
				}else {
					filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
							+ "LedgerReport" +MainetConstants.operator.UNDER_SCORE+faYearid+MainetConstants.operator.UNDER_SCORE+conNo+ MainetConstants.PDF_EXTENSION;
				}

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

	/*
	 * @RequestMapping(method = RequestMethod.GET, params =
	 * "getAllDefaultersReport") public ModelAndView getAllDefaultersReport(final
	 * HttpServletRequest httpServletRequest ) throws JsonParseException,
	 * JsonMappingException, IOException { bindModel(httpServletRequest);
	 * 
	 * getModel().getDto().setBillReceiptId(billReceiptId);
	 * getModel().getDto().setFlag(flag); getModel().getDto().setFaYearid(faYearid);
	 * getModel().getDto().setCsCcn(conNo);
	 * 
	 * 
	 * TbduplicateReceiptDTO
	 * tbduplicateReceiptDT=citizenHelpDeskService.getAllDefaultersReport(getModel()
	 * .getDto()); FileOutputStream fos = null; File someFile = null; String
	 * filePath = ""; String pdfNameGenarated = null; try { if
	 * (tbduplicateReceiptDT.getBytes().length > 0) {
	 * 
	 * filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER +
	 * MainetConstants.FILE_PATH_SEPARATOR + "AllDefaultersReport" +
	 * MainetConstants.PDF_EXTENSION;
	 * 
	 * 
	 * pdfNameGenarated = Filepaths.getfilepath() + filePath; someFile = new
	 * File(pdfNameGenarated);
	 * 
	 * fos = new FileOutputStream(someFile);
	 * fos.write(tbduplicateReceiptDT.getBytes()); fos.flush(); fos.close();
	 * filePath = filePath.replace(MainetConstants.FILE_PATH_SEPARATOR, "/"); } }
	 * catch (Exception ex) {
	 * logger.error("Exception while Calling Duplicate Bill Receipt report:" + ex);
	 * } this.getModel().setFilePath(filePath); return new ModelAndView("viewHelp",
	 * MainetConstants.FORM_NAME, this.getModel()); }
	 */
}
