package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.IOException;
import java.util.Map.Entry;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.domain.PortalService;
import com.abm.mainet.common.service.IPortalServiceMasterService;
import com.abm.mainet.common.service.IServiceMasterService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.dms.service.FileUploadServiceValidator;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.water.ui.model.PlumberLicenseFormModel;
import com.abm.mainet.water.ui.model.RTSModel;

@Controller
@RequestMapping("/PlumberLicense.html")
public class NewPlumberLicenseController extends AbstractFormController<PlumberLicenseFormModel> {

    @Autowired
    private transient IServiceMasterService serviceMaster;
    
    @Autowired
	IPortalServiceMasterService iPortalService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest, @RequestParam(value="str",required=false) String str) {
        sessionCleanup(httpServletRequest);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        final PlumberLicenseFormModel model = this.getModel();
        final Long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        final Long serviceId = iPortalService
				.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE, orgId);
		PortalService service = iPortalService.getPortalService(serviceId);
		model.setServiceName(service.getServiceName());
		model.setServiceId(serviceId);
		model.setServiceMaster(service);
        ModelAndView mv = null;
        mv = new ModelAndView("PlumberLicenseForm", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.REQUIRED_PG_PARAM.COMMAND, getModel());
		mv=	getAapleSarkarView(mv, str);
        return mv;
    }
    
    private ModelAndView getAapleSarkarView(ModelAndView mv, String str) {
		String authentication = "";
		if (StringUtils.isNotBlank(str)) {
			 authentication = getModel().getAuthenticationPayData(str);
			if (!authentication.equalsIgnoreCase(MainetConstants.MENU.FALSE)) {
				this.getModel().setTenant(authentication);
			}
		}
			Employee emp = UserSession.getCurrent().getEmployee();
			if (emp.getEmploginname().equalsIgnoreCase("NOUSER")
					&& StringUtils.isNotBlank(authentication) && !authentication.equalsIgnoreCase(MainetConstants.MENU.FALSE)) {
				return mv;

			} else if (!emp.getEmploginname().equalsIgnoreCase("NOUSER")) {
				return mv;
			} else {
				mv = new ModelAndView("AutherizationFail", MainetConstants.FORM_NAME, getModel());
			}
		
		return mv;
	}

    @RequestMapping(method = RequestMethod.POST, params = "getPlumberForm")
    public ModelAndView plumberForm(final HttpServletRequest httpServletRequest) {
        //sessionCleanup(httpServletRequest);
        FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
        final PlumberLicenseFormModel model = this.getModel();
        ModelAndView mv = null;
        mv = new ModelAndView("PlumberLicenseFormData", MainetConstants.FORM_NAME, getModel());
        mv.addObject(MainetConstants.REQUIRED_PG_PARAM.COMMAND, getModel());
        return mv;
    }
    
    
    
    @RequestMapping(method = RequestMethod.POST, params = "getCheckListAndCharges")
    public ModelAndView doGetApplicableCheckListAndCharges(final HttpServletRequest httpServletRequest) {
        bindModel(httpServletRequest);
        final long orgId = UserSession.getCurrent().getOrganisation().getOrgid();
        ModelAndView modelAndView = null;
        final PlumberLicenseFormModel model = getModel();
        try {
            for (final Entry<Long, Set<File>> entry : FileUploadUtility.getCurrent().getFileMap().entrySet()) {
                if (entry.getKey().longValue() == 0) {
                    final Set<File> set = entry.getValue();
                    final File file = set.iterator().next();
                    String bytestring = MainetConstants.BLANK;
                    final Base64 base64 = new Base64();
                    try {
                        bytestring = base64.encodeToString(FileUtils.readFileToByteArray(file));
                    } catch (final IOException e) {
                        logger.error("Exception has been occurred in file byte to string conversions", e);
                    }
                    final String plumberImage = file.getName();
                    model.getPlumDto().setPlumImage(plumberImage);
                    model.getPlumDto().setImageByteCode(bytestring);
                    break;
                }
            }

            final Long serviceId = serviceMaster.getServiceId(MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE,
                    orgId);
            String serviceCode = MainetConstants.WaterServiceShortCode.PlUMBER_LICENSE;
            model.getPlumDto().setServiceId(serviceId);
            model.getPlumDto().setOrgId(orgId);
            model.findApplicableCheckListAndCharges(serviceId, orgId, serviceCode);

            modelAndView = new ModelAndView("PlumberLicenseFormValidn", MainetConstants.REQUIRED_PG_PARAM.COMMAND, model);
            if (model.getBindingResult() != null) {
                modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult());
            }
        } catch (final Exception ex) {
            logger.error("Exception has been occurred in getChecklist and charges", ex);
            modelAndView = defaultExceptionFormView();
        }
        return modelAndView;
    }

    /*
     * @RequestMapping(params = "save", method = RequestMethod.POST) public ModelAndView savePlumberLicenseForm(final
     * HttpServletRequest httpServletRequest, final HttpServletResponse httpServletResponse) {
     * getModel().bind(httpServletRequest); PlumberLicenseResponseDTO responseDTO = new PlumberLicenseResponseDTO(); final
     * PlumberLicenseFormModel model = getModel(); ModelAndView modelAndView = null; try { responseDTO =
     * plumberLicenseService.savePlumberLicenseDetails(model.getPlumDto()); } catch (final Exception ex) {
     * responseDTO.setStatus(MainetConstants.Req_Status.FAIL);
     * log.error("Exception occured at Saving data for Plumber License Controller", ex); } modelAndView = new
     * ModelAndView("PlumberLicenseFormValidn", MainetConstants.FORM_NAME, getModel());
     * modelAndView.addObject(BindingResult.MODEL_KEY_PREFIX + MainetConstants.FORM_NAME, getModel().getBindingResult()); return
     * modelAndView; }
     */

}
