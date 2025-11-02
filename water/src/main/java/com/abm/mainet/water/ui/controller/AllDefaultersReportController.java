package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.servlet.http.HttpServletRequest;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.model.Filepaths;
import com.abm.mainet.water.dto.TbduplicateReceiptDTO;
import com.abm.mainet.water.service.CitizenHelpDeskService;
import com.abm.mainet.water.ui.model.CitizenHelpDeskModel;

@Primary @Controller
@RequestMapping("/AllDefaultersReport.html")
public class AllDefaultersReportController extends AbstractFormController<CitizenHelpDeskModel> {
	
	@Autowired
	private CitizenHelpDeskService citizenHelpDeskService;
	
@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
public ModelAndView index(final HttpServletRequest httpServletRequest) throws JsonParseException, JsonMappingException, IOException  {
	sessionCleanup(httpServletRequest);
	final CitizenHelpDeskModel model = getModel();
	bindModel(httpServletRequest);
	/*
	 * getModel().getDto().setBillReceiptId(billReceiptId);
	 * getModel().getDto().setFlag(flag); getModel().getDto().setFaYearid(faYearid);
	 * getModel().getDto().setCsCcn(conNo);
	 */
	
	 TbduplicateReceiptDTO tbduplicateReceiptDT=citizenHelpDeskService.getAllDefaultersReport(getModel().getDto());
		
		File someFile = null;
		String filePath = "";
		String pdfNameGenarated = null;
		try {
			if (tbduplicateReceiptDT.getBytes().length > 0) {
				
			     filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
							+ "AllDefaultersReport" + MainetConstants.PDF_EXTENSION;
			
					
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

