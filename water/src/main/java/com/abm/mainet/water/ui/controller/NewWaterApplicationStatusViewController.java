package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.dto.ActionDTOWithDoc;
import com.abm.mainet.common.service.IWorkflowActionService;
import com.abm.mainet.common.ui.controller.AbstractFormController;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.water.service.INewWaterConnectionService;
import com.abm.mainet.water.ui.model.NewWaterConnectionFormModel;

@Primary
@Controller
@RequestMapping("/NewWaterApplicationStatusView.html")
public class NewWaterApplicationStatusViewController extends AbstractFormController<NewWaterConnectionFormModel> {

    private static final String APP_DATE = "appDate";
    private static final String ACTIONS = "actions";
    private static final String APP_NAME = "appName";
    private static final String JSP_PAGE_RESULT = "NewWaterApplicationStatusViewSearch";
    private static final String SERV_NAME = "servName";
    private static final String APP_ID = "appId";
    private static final Long SUPER_ADMIN_ROLE_ID = 1L;

    @Autowired
    private IWorkflowActionService workflowActionService;

    @Autowired
    private INewWaterConnectionService newWaterService;

    @RequestMapping(method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView index(final HttpServletRequest httpServletRequest) {
        sessionCleanup(httpServletRequest);
        return index();
    }

    @RequestMapping(method = RequestMethod.POST, params = "viewHistoryDetails")
    public ModelAndView showHistoryDetails(@RequestParam("appId") final String appId, final HttpServletRequest httpServletRequest,
            ModelMap modelMap) {
        try {
            List<ActionDTOWithDoc> actionHistory = workflowActionService.getActionLogByUuid(appId);

            ActionDTOWithDoc applicantInfo = actionHistory.stream()
                    .sorted(Comparator.comparing(ActionDTOWithDoc::getDateOfAction)).collect(Collectors.toList())
                    .get(0);
            String empName = applicantInfo.getEmpName();
            Date applicationDate = applicantInfo.getDateOfAction();
            actionHistory.remove(0);
            List<ActionDTOWithDoc> actionHistory1 = new ArrayList<>();

            // Pending to whom at last level other than Super Admin
            AtomicReference<Long> taskId = new AtomicReference<>();
            Long taskIds = actionHistory.get(actionHistory.size() - 1).getTaskId();
            taskId.set(taskIds);

            List<Long> empIdlist = newWaterService.getDeptEmployeeListByGmId(SUPER_ADMIN_ROLE_ID,UserSession.getCurrent().getOrganisation().getOrgid());

            if (actionHistory.stream().filter(tr -> tr.getTaskId().equals(taskId.get()) &&
                    !tr.getDecision().equals(MainetConstants.ApplicationMasterConstant.APPLICATION_STATUS_PENDING)).collect(Collectors.toList()).isEmpty()) {

                for (ActionDTOWithDoc dto : actionHistory) {
                    if (dto.getTaskId().equals(taskId.get())) {
                        if (!empIdlist.contains(dto.getEmpId())) {
                            actionHistory1.add(dto);
                        }
                    }
                }
            }

            // Defect #9461
            // Only Action Decision will be displayed in history other than 'PENDING'
            actionHistory = actionHistory.stream()
                    .filter(tr -> !tr.getDecision().equals(MainetConstants.ApplicationMasterConstant.APPLICATION_STATUS_PENDING))
                    .collect(Collectors.toList());

            actionHistory.addAll(actionHistory1);

            modelMap.put(ACTIONS, actionHistory);
            modelMap.put(APP_NAME, empName);
            modelMap.put(APP_DATE, applicationDate);
            modelMap.put(SERV_NAME, "New Water Connection Service");
            modelMap.put(APP_ID, appId);
            return new ModelAndView(JSP_PAGE_RESULT, MainetConstants.FORM_NAME, modelMap);
        } catch (Exception e) {
            logger.error("Exception while Getting Workflow History : ", e);
            this.getModel().addValidationError("No Record Found !!!!");
        }
        return new ModelAndView("NewWaterApplicationStatusViewValidn", MainetConstants.FORM_NAME, this.getModel());
    }

}
