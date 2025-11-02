package com.abm.mainet.common.service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public interface IPortalSessionService {

	public String setOrganisationData(final HttpServletRequest request, final HttpServletResponse response, final String organisationId);
}
