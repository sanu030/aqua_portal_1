package com.abm.mainet.water.ui.controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Employee;
import com.abm.mainet.common.dto.ActionDTOWithDoc;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.service.IWorkflowActionService;
import com.abm.mainet.common.util.UserSession;

@Controller
@RequestMapping("/AapleSarkarActionHistoryDashBoard.html")
public class AapleSarkarActionHistoryDashBoardController {
	
	private static final String ACTIONS = "actions";
    private static final String ACTION_HISTORY = "AapleSarkarActionHistory";
	
	@Autowired
    private IWorkflowActionService workflowActionService;
	
	@Autowired
    private IEmployeeService employeeService;
	
	@RequestMapping(method = { RequestMethod.POST,RequestMethod.GET })
    public ModelAndView index(final HttpServletRequest httpServletRequest, ModelMap modelMap) {
		
		String appId = httpServletRequest.getParameter("Appid");
		List<ActionDTOWithDoc> actionHistory = workflowActionService.getActionLogByUuid(appId);
        actionHistory.remove(0);
        
        List<ActionDTOWithDoc> actionHistory1 = new ArrayList<>();
        AtomicReference<Long> taskId = new AtomicReference<>();
        Long taskIds = actionHistory.get(actionHistory.size() - 1).getTaskId();
        taskId.set(taskIds);
        
        List<Employee> empIdlist = employeeService.getEmployeeByGroupId(MainetConstants.ApplicationMasterConstant.SUPER_ADMIN_ROLE_ID,UserSession.getCurrent().getOrganisation().getOrgid());
        
        if (actionHistory.stream().filter(tr -> tr.getTaskId().equals(taskId.get())).
                filter(tr->!tr.getDecision().equals(MainetConstants.ApplicationMasterConstant.APPLICATION_STATUS_PENDING)).collect(Collectors.toList()).isEmpty()) {
            
            for (ActionDTOWithDoc dto : actionHistory) {
                if (dto.getTaskId().equals(taskId.get())) {
                    if (!empIdlist.contains(dto.getEmpId())) {
                        actionHistory1.add(dto);
                    }
                }
            }
        }
	      //Only Action Decision will be displayed in history other than 'PENDING'
	        actionHistory=actionHistory.stream().filter(tr->!tr.getDecision().equals(MainetConstants.ApplicationMasterConstant.APPLICATION_STATUS_PENDING)).collect(Collectors.toList());
	        actionHistory.addAll(actionHistory1); 
	        modelMap.put(ACTIONS, actionHistory);
	        return new ModelAndView(ACTION_HISTORY, MainetConstants.FORM_NAME, modelMap);
        
    }

}
