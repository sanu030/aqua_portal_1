package com.abm.mainet.water.ui.controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.DocumentDetailsVO;
import com.abm.mainet.common.exception.FrameworkException;
import com.abm.mainet.common.service.IFileUploadService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.ui.view.JsonViewObject;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.common.util.Utility;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.dms.service.FileUploadServiceValidator;
import com.abm.mainet.dms.utility.FileUploadUtility;
import com.abm.mainet.water.dto.NewWaterConnectionReqDTO;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.service.WaterCommonService;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;

@Primary @Controller
@RequestMapping("/ComplianceCertificate.html")
public class ComplianceCertificateController extends AbstractFormController<NewWaterConnectionFormModel> {

    protected static final Logger LOGGER = Logger.getLogger(ComplianceCertificateController.class);

    @Resource
    private WaterCommonService waterCommonService;

	@Autowired
	private IFileUploadService fileUpload;

    @Autowired
    private INewWaterConnectionService newWaterService;
    @Autowired
    private INewWaterConnectionService iNewWaterConnectionService;
    

    @RequestMapping(params = "showDetails", method = RequestMethod.POST)
    public ModelAndView executeComplianceCertificate(@RequestParam("appNo") final Long applicationId,
            @RequestParam("taskId") final String taskId,
            @RequestParam(value = "actualTaskId", required = false) final Long actualTaskId, final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
		FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
		NewWaterConnectionFormModel model = this.getModel();
        model.setApmApplicationId(applicationId);
        model.setServiceId(Long.valueOf(taskId));        
        model.setComplianceMaster(newWaterService.fetchComplianceMaster());
        model.setPlumberList(iNewWaterConnectionService.fetchAllVerifiedPlumber());
        return customDefaultMyResult("ComplianceCertificate");
    }
    
    @RequestMapping(params = "uploadDocuments", method = RequestMethod.GET)
    public ModelAndView uploadComplianceCertificate(@RequestParam("appId") final Long applicationId,
            @RequestParam("refId") final String refId,final HttpServletRequest request) {
        sessionCleanup(request);
        bindModel(request);
		FileUploadServiceValidator.getCurrent().sessionCleanUpForFileUpload();
		NewWaterConnectionFormModel model = this.getModel();
        model.setApmApplicationId(applicationId);
        model.setRefId(refId);
        model.setComplianceMaster(newWaterService.fetchComplianceMaster());
        model.setPlumberList(iNewWaterConnectionService.fetchAllVerifiedPlumber());
        NewWaterConnectionReqDTO reqDto;
		try {
			reqDto = iNewWaterConnectionService.getShowVeiw(applicationId ,UserSession.getCurrent().getOrganisation().getOrgid());
			model.setReqDTO(reqDto);
			model.setCsmrInfo(reqDto.getCsmrInfo());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			LOGGER.error("Exception while getting new water application :"  +applicationId.toString());
		}   
    	
        List<DocumentDetailsVO> documentList = newWaterService.getComplianceFormDetails(applicationId, refId);
        if(documentList!=null && !documentList.isEmpty()) {
        	model.setComplianceDocs(documentList);
        }
        return defaultResult();
    }


    @RequestMapping(params = "saveComplianceCertificate", method = RequestMethod.POST)
    public ModelAndView saveComplianceCertificate(final HttpServletRequest request) {
        bindModel(request);
        NewWaterConnectionFormModel model = this.getModel();
        UserSession session = UserSession.getCurrent();
        
        
        if ((FileUploadUtility.getCurrent().getFileMap() != null)
                && !FileUploadUtility.getCurrent().getFileMap().isEmpty()) {
            final String fileNetPath = ApplicationContextProvider.getApplicationContext().getBean(MessageSource.class).getMessage(
                    "upload.physicalPath", new Object[] {}, org.apache.commons.lang.StringUtils.EMPTY,
                    Locale.ENGLISH);
            for (final Entry<Long, Set<File>> entry : FileUploadUtility
                    .getCurrent().getFileMap().entrySet()) {
                final List<File> list = new ArrayList<>(
                        entry.getValue());
                for (final File file : list) {
                    final Base64 base64 = new Base64();
                    String bytestring = null;
                    try {
                        bytestring = base64
                                .encodeToString(FileUtils
                                        .readFileToByteArray(file));
                    } catch (final IOException e) {
                        LOGGER.error("error while encoding", e);
                        throw new FrameworkException("error while encoding",e);
                    }
                    String fileName = file.getName();
                    if ((fileName != null) && fileName.contains(MainetConstants.operator.FORWARD_SLACE)) {
                        fileName = fileName.replace(MainetConstants.operator.FORWARD_SLACE,
                                MainetConstants.operator.UNDER_SCORE);
                    }
                    final StringBuilder builder = new StringBuilder();
                    builder.append(session.getOrganisation().getOrgid())
                            .append(MainetConstants.FILE_PATH_SEPARATOR)
                            .append("AUTO_DCR")
                            .append(MainetConstants.FILE_PATH_SEPARATOR)
                            .append(Utility.getTimestamp());

                    final String dirPath = builder.toString();
                    // data.setMrdImageName(fileName);
                    // data.setMrdImagePath(dirPath);
                    List<DocumentDetailsVO> documentList = new ArrayList<>();
                    final DocumentDetailsVO documentDetailsVO = new DocumentDetailsVO();
                    documentDetailsVO.setDocumentByteCode(bytestring);
                    documentDetailsVO.setDocumentName(fileName);
                    documentList.add(documentDetailsVO);
                    fileUpload.convertAndSaveFile( documentDetailsVO, fileNetPath,dirPath, fileName);
                    model.getComplianceDetail().get(entry.getKey().intValue()).setDocument(documentList);
                    model.getComplianceDetail().get(entry.getKey().intValue()).setAbmAdcrCompDocument(dirPath + MainetConstants.FILE_PATH_SEPARATOR + fileName);

                }   
            }
        }
        model.getComplianceDetail().forEach(tr->{
       /* 	if(model.getComplianceDocs()!=null && !model.getComplianceDocs().isEmpty()) {  // logic to replace document by current uploaded document
        		model.getComplianceDocs().forEach(docs->{
        			if(docs.getDocumentName().equals(tr.getAbmAdcrCompCode())){
        				tr.setAbmAdcrCompDetSrno(docs.getAttachmentId());
        				if(tr.getAbmAdcrCompDocument()==null) {
        					tr.setAbmAdcrCompDocument(docs.getUploadedDocumentPath());
        				}
        				if(tr.getAbmAdcrCompType()==null) {
        					tr.setAbmAdcrCompType(docs.getDocumentType());
        				}
        			}
        			
        		});
        	}*/
        	tr.setIsdeleted(MainetConstants.FlagN);
        	tr.setAbmAdcrIdnid(model.getApmApplicationId());
        });
        
        model.getReqDTO().setComplianceDetail(model.getComplianceDetail());
        if(model.getReqDTO().getCsmrInfo()!=null)
        model.getReqDTO().getCsmrInfo().setUpdatedBy(UserSession.getCurrent().getEmployee().getEmpId());
        
        String response = newWaterService.uploadComplianceFormDetails(model.getReqDTO());        

        if(response.equals("1")) {
    	   model.setSuccessMessage("Documents uploaded SuccessFully !!");
       }else {
    	   model.setSuccessMessage("Something went Wrong.. Kindly resubmit Form !!");
       }  
        return jsonResult(JsonViewObject.successResult(model.getSuccessMessage()));
    }
    
    
    
	@RequestMapping(params = "viewPForm", method = { RequestMethod.POST, RequestMethod.GET })
	public @ResponseBody String viewDemandNote(final HttpServletRequest request,
			@RequestParam("appId") Long applicationId, @RequestParam("refNo") String refNo) {
		bindModel(request);
		String[] refNoArray = refNo.split("[/]");
		if (refNoArray.length == 3) {
			Long fkId = Long.valueOf(refNoArray[1]);
			return ServiceEndpoints.ServiceCallURI.AQUA_PFORM_URL + "/generatePForm/" + applicationId + "/" + fkId;
		} else {
			return ServiceEndpoints.ServiceCallURI.AQUA_PFORM_URL + "/generatePFormCertificate/" + applicationId;
		}

	}
	
    @RequestMapping(params = "fetchPlumberData", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, String> fetchPlumberData(final HttpServletRequest httpServletRequest,
            final HttpServletResponse httpServletResponse, @RequestParam("plumberId") Long plumID) {
        Map<String, String> details = new HashMap<>();
        getModel().getPlumberList().forEach(plum -> {
            if (plum.getPlumberId().equals(plumID)) {
                details.put(plum.getPlumContactNo(), plum.getEmailId());
            }
        });
        return details;
    }
}
