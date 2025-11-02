package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.codehaus.jackson.JsonParseException;
import org.codehaus.jackson.map.JsonMappingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.model.Filepaths;
import com.abm.mainet.common.util.LookUp;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.water.dto.TbduplicateReceiptDTO;
import com.abm.mainet.water.service.CitizenHelpDeskService;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.ui.model.CitizenHelpDeskModel;

@Primary
@Controller
@RequestMapping("/AllDefaulterWardWiseReport.html")
public class AllDefaulterWardWiseReportController extends AbstractFormController<CitizenHelpDeskModel> {

	@Autowired
	private CitizenHelpDeskService citizenHelpDeskService;

	@Autowired
	private INewWaterConnectionService iNewWaterConnectionService;

	@RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
	public ModelAndView index(final HttpServletRequest httpServletRequest)
			throws JsonParseException, JsonMappingException, IOException {
		sessionCleanup(httpServletRequest);

		bindModel(httpServletRequest);
		final CitizenHelpDeskModel model = getModel();
		
		final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();

		final List<LookUp> locationList = iNewWaterConnectionService
				.fillAllActiveLocationByOrgId(MainetConstants.DepartmentCode.deptId, orgId);
		if (locationList != null && !locationList.isEmpty()) {
			model.setLocation(locationList);
			/*
			 * model.setLocation(new ArrayList<>()); locationList.forEach(loc -> { LookUp
			 * locDto = new LookUp(); locDto.setLookUpId(loc.getLocId());
			 * locDto.setDescLangFirst(loc.getLocNameEng());
			 * locDto.setDescLangSecond(loc.getLocNameReg());
			 * locDto.setLookUpCode(loc.getLocId().toString());
			 * model.getLocation().add(locDto);
			 */
			/* }); */
		}
		return index();
	}

	@RequestMapping(method = RequestMethod.GET, params = "getAllDefaultersWardWiseReport")
	public ModelAndView getAllDefaultersReport(final HttpServletRequest httpServletRequest,
			@RequestParam("locId") String locName) throws JsonParseException, JsonMappingException, IOException {

		final CitizenHelpDeskModel model = getModel();
		String path = null;
		TbduplicateReceiptDTO tbduplicateReceiptDTO = new TbduplicateReceiptDTO();
		getModel().getDto().setWardName(locName);

		TbduplicateReceiptDTO tbduplicateReceiptDT = citizenHelpDeskService
				.getAllDefaultersWardWiseReport(getModel().getDto());

		//FileOutputStream fos = null;
		File someFile = null;
		String filePath = "";
		String pdfNameGenarated = null;
		try {
			if (tbduplicateReceiptDT.getBytes().length > 0) {
				filePath = MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER + MainetConstants.FILE_PATH_SEPARATOR
						+ "AllDefaultersWardWiseReport" + MainetConstants.PDF_EXTENSION;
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
