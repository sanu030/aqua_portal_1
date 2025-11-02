package com.abm.mainet.dashboard.citizen.ui.controller;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.constant.ServiceEndpoints;
import com.abm.mainet.common.dto.ActionDTOWithDoc;
import com.abm.mainet.common.dto.ProperySearchDto;
import com.abm.mainet.common.dto.ViewPropertyDetailRequestDto;
import com.abm.mainet.common.service.IWorkflowActionService;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.common.utility.ApplicationContextProvider;
import com.abm.mainet.dashboard.citizen.dto.CitizenDashBoardReqDTO;
import com.abm.mainet.dashboard.citizen.dto.CitizenDashBoardResDTO;
import com.abm.mainet.integration.ws.JersyCall;
import com.fasterxml.jackson.databind.ObjectMapper;

@Controller
@RequestMapping("/CitizenDashBoard.html")
public class CitizenDashBoardController {

    private static final String EXCEPTION_AT_CITIZEN_DASHBOARD = "Exception occured at citizen Dashboard ";
    private static final String ACTIONS = "actions";
    private static final String ACTION_HISTORY = "ActionHistory";
    private static final Logger LOGGER = LoggerFactory.getLogger(CitizenDashBoardController.class);

    @Autowired
    private IWorkflowActionService workflowActionService;

    @SuppressWarnings("unchecked")
    @RequestMapping(params = "getApplications", method = RequestMethod.POST)
    public @ResponseBody List<CitizenDashBoardResDTO> getGridForPending(final HttpServletRequest request, final Model model) {
        final UserSession userSession = UserSession.getCurrent();

        CitizenDashBoardReqDTO requestParam = new CitizenDashBoardReqDTO();
        requestParam.setOrgId(userSession.getOrganisation().getOrgid());
        requestParam.setEmpId(userSession.getEmployee().getEmpId());
        requestParam.setMobileNo(userSession.getEmployee().getEmpmobno());

        List<LinkedHashMap<Long, Object>> responseObj = (List<LinkedHashMap<Long, Object>>) JersyCall.callRestTemplateClient(
                requestParam,
                ServiceEndpoints.JercyCallURL.DASHBOARD_DATA);
        List<CitizenDashBoardResDTO> responseList = new ArrayList<>();
        if (responseObj != null && !responseObj.isEmpty()) {
            responseObj.forEach(obj -> {
                String d = new JSONObject(obj).toString();
                try {
                    CitizenDashBoardResDTO app = new ObjectMapper().readValue(d, CitizenDashBoardResDTO.class);
                    responseList.add(app);
                } catch (Exception ex) {
                    LOGGER.error("Exception while casting CitizenDashBoardResDTO to rest response :" + ex);
                }

            });
        }
        return responseList;

    }

    @RequestMapping(method = RequestMethod.POST, params = "viewFormHistoryDetails")
    public ModelAndView showHistoryDetails(@RequestParam("appId") final String appId,
            final HttpServletRequest httpServletRequest, ModelMap modelMap) {
        List<ActionDTOWithDoc> actionHistory = workflowActionService.getActionLogByUuid(appId);
      //Only Action Decision will be displayed in history other than 'PENDING'
        actionHistory=actionHistory.stream().filter(tr->!tr.getDecision().equals(MainetConstants.ApplicationMasterConstant.APPLICATION_STATUS_PENDING)).collect(Collectors.toList());
        modelMap.put(ACTIONS, actionHistory);
        return new ModelAndView(ACTION_HISTORY, MainetConstants.FORM_NAME, modelMap);
    }

    @RequestMapping(method = RequestMethod.POST, params = "viewFormDetails")
    public ModelAndView showDetails(@RequestParam("appId") final Long appId, @RequestParam("orgId") final Long orgId,
            @RequestParam("shortName") final String shortCode, final HttpServletRequest httpServletRequest) {

        ModelAndView modelAndView = null;

        try {
            switch (shortCode) {
            case MainetConstants.WaterServiceShortCode.WATER_NEW_CONNECION:
                modelAndView = getWaterConnectionDetails();
                break;
            case MainetConstants.WaterServiceShortCode.NO_DUES_SERVICE:
                modelAndView = getNoDuesCertificateDetails();
                break;
            default:
                break;
            }

        } catch (final Exception ex) {
            LOGGER.error(EXCEPTION_AT_CITIZEN_DASHBOARD, ex);
            modelAndView = new ModelAndView(MainetConstants.DEFAULT_EXCEPTION_FORM_VIEW);
        }
        return modelAndView;
    }

    private ModelAndView getWaterConnectionDetails() throws Exception {
        ApplicationContextProvider.getApplicationContext();
        return new ModelAndView("NewWaterConnectionFormDashBoard", MainetConstants.FORM_NAME, null);
    }
    
    private ModelAndView getNoDuesCertificateDetails() throws Exception {
        ApplicationContextProvider.getApplicationContext();
        return new ModelAndView("NoDuesApplicationFormView", MainetConstants.FORM_NAME, null);
    }

    @RequestMapping(method = RequestMethod.POST, params = "viewDetails")
    public @ResponseBody String viewDetails(@RequestParam("appId") final String appId,
            @RequestParam("serviceCode") final String seviceShortCode,
            final HttpServletRequest httpServletRequest) {

        final ApplicationSession appSession = ApplicationSession.getInstance();
        return appSession.getMessage("dashboard." + seviceShortCode);
    }

    @RequestMapping(method = RequestMethod.POST, params = "getUrlForBillPayStatement")
    public @ResponseBody String getUrlForBillPayStatement(@RequestParam("deptShortCode") final String deptShortCode,
            final HttpServletRequest httpServletRequest) {

        final ApplicationSession appSession = ApplicationSession.getInstance();
        appSession.getMessage("dashboard.billPaySate." + deptShortCode);

        return appSession.getMessage("dashboard.billPaySate." + deptShortCode);

    }

    @RequestMapping(params = "getBillingStatus", method = RequestMethod.POST)
    public @ResponseBody List<ProperySearchDto> getGridForBilling(final HttpServletRequest request, final Model model,
            ProperySearchDto searchDto) {
        final UserSession userSession = UserSession.getCurrent();
        // final Long[] requestParam = { userSession.getEmployee().getEmpId(), userSession.getOrganisation().getOrgid()};
        String empmobno = userSession.getEmployee().getEmpmobno();
        Long orgid = userSession.getOrganisation().getOrgid();
        ViewPropertyDetailRequestDto viewRequestDto = new ViewPropertyDetailRequestDto();
        viewRequestDto.setPropSearchDto(searchDto);
        viewRequestDto.getPropSearchDto().setMobileno(empmobno);
        viewRequestDto.getPropSearchDto().setOrgId(orgid);

        viewRequestDto.setPagingDTO(null);
        viewRequestDto.setGridSearchDTO(null);
        List<LinkedHashMap<Long, Object>> responseObj = (List<LinkedHashMap<Long, Object>>) JersyCall.callRestTemplateClient(
                viewRequestDto,
                ApplicationSession.getInstance().getMessage(
                        "SEARCH_PROPERTY_DETAILS"));

        List<ProperySearchDto> responseList = new ArrayList<>();
        if (responseObj != null && !responseObj.isEmpty()) {
            responseObj.forEach(obj -> {
                String d = new JSONObject(obj).toString();
                try {
                    ProperySearchDto app = new ObjectMapper().readValue(d, ProperySearchDto.class);
                    responseList.add(app);
                } catch (Exception ex) {
                    LOGGER.error("Exception while casting ProperySearchDto to rest response :" + ex);
                }

            });
        }
        return responseList;

    }

    @SuppressWarnings("unchecked")
    @RequestMapping(params = "getPayFailureApp", method = RequestMethod.POST)
    public @ResponseBody List<CitizenDashBoardResDTO> getPayFailureApp(final HttpServletRequest request, final Model model) {
        final UserSession userSession = UserSession.getCurrent();
        final Long[] requestParam = { Long.valueOf(userSession.getEmployee().getEmpmobno()),
                userSession.getOrganisation().getOrgid() };
        List<LinkedHashMap<Long, Object>> responseObj = (List<LinkedHashMap<Long, Object>>) JersyCall.callRestTemplateClient(
                requestParam,
                ServiceEndpoints.JercyCallURL.DASHBOARD_PAY_FAIL_DATA);
        List<CitizenDashBoardResDTO> responseList = new ArrayList<>();
        if (responseObj != null && !responseObj.isEmpty()) {
            responseObj.forEach(obj -> {
                String d = new JSONObject(obj).toString();
                try {
                    CitizenDashBoardResDTO app = new ObjectMapper().readValue(d, CitizenDashBoardResDTO.class);
                    responseList.add(app);
                } catch (Exception ex) {
                    LOGGER.error("Exception while casting CitizenDashBoardResDTO to rest response :" + ex);
                }

            });
        }
        return responseList;

    }

}
