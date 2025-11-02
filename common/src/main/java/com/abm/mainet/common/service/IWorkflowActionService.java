package com.abm.mainet.common.service;

import java.util.List;

import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.dto.ActionDTOWithDoc;

/**
 * @author hiren.poriya
 * @Since 08-Jan-2018
 */
@Primary
public interface IWorkflowActionService {
    /**
     * this service is used to get citizen application's action history.
     * @param applicationId
     * @return List of Actions of application
     */
    List<ActionDTOWithDoc> getWorkflowActionLogByApplicationId(String applicationId, int langId);

	List<ActionDTOWithDoc> getActionLogByUuid(String uuid);
}
