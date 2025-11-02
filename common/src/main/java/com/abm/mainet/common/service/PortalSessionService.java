package com.abm.mainet.common.service;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.domain.Organisation;
import com.abm.mainet.common.util.HttpHelper;
import com.abm.mainet.common.util.UserSession;
import com.abm.mainet.common.util.Utility;
import com.abm.mainet.common.utility.ApplicationContextProvider;

@Primary
@Service
public class PortalSessionService implements IPortalSessionService {

	@Autowired
	private IOrganisationService iOrganisationService;

	@Autowired
	private IEmployeeService iEmployeeService;

	private static final String CURRENT_ULB_HOST_ATTR_NAME = "CURRENT_ULB_HOST";

	protected Logger LOG = Logger.getLogger(PortalSessionService.class);

	// Method added as part of Android Mobile Integration for Default User Creation
	@Override
	public String setOrganisationData(final HttpServletRequest request, final HttpServletResponse response, final String organisationId) {
		if ((organisationId != null) && !organisationId.equalsIgnoreCase(MainetConstants.BLANK) && !organisationId.equalsIgnoreCase("-1")) {
			try {
				final UserSession userSession = UserSession.getCurrent();
				userSession.getMapList().clear();
				final HttpSession session = request.getSession(false);
				session.setAttribute(CURRENT_ULB_HOST_ATTR_NAME, request.getAttribute(CURRENT_ULB_HOST_ATTR_NAME));
				final long orgId = Long.valueOf(organisationId);

				setSessionAttributeValue(request, response, orgId, userSession);
				userSession.setContextName(request.getContextPath());

				if (userSession.getOrganisation() != null) {
					final String orgCode = userSession.getOrganisation().getOrgShortNm();
					final String msgKey = MainetConstants.EIP_WARD + orgCode + ".cordcount";
					final String wardvalue = ApplicationContextProvider.getApplicationContext().getMessage(msgKey,
							(Object[]) null, msgKey, LocaleContextHolder.getLocale());
					if ((wardvalue != null) && !wardvalue.isEmpty() && wardvalue.matches(MainetConstants.NUMBER_REGEX)) {
						final Long wardCount = Long.valueOf(wardvalue);
						final Map<String, String> mapCount = new LinkedHashMap<>(0);
						for (int i = 1; i <= wardCount; i++) {
							mapCount.put(MainetConstants.EIP_WARD + orgCode + ".coordinate" + i, MainetConstants.EIP_WARD + orgCode + ".ward" + i);
						}
						userSession.setMapList(mapCount);
					}
				}
			} catch (final Exception exception) {
				LOG.error("Exception occured while setting OrganisationData Information: ", exception);
			}
		}
		return "redirect:" + request.getServletPath();
	}

	// Method added as part of Android Mobile Integration for Session Handling
	private void setSessionAttributeValue(final HttpServletRequest request, final HttpServletResponse response,
			final long orgId, final UserSession userSession) {
		final Organisation organisation = iOrganisationService.getOrganisationById(orgId);
		userSession.setOrganisation(organisation);
		HttpHelper.setLanguage(request, response, userSession.getOrganisation(), false);
		final String loginName = ApplicationContextProvider.getApplicationContext().getMessage("citizen.noUser.loginName", (Object[]) null, 
				"citizen.noUser.loginName", LocaleContextHolder.getLocale());
		userSession.setEmployee( iEmployeeService.getEmployeeByLoginName(loginName, organisation, MainetConstants.IsDeleted.ZERO));
		userSession.getEmployee().setEmppiservername(Utility.getClientIpAddress(request));
		UserSession.getCurrent().setQuickLinkReg(null);
		UserSession.getCurrent().setQuickLinkEng(null);
		UserSession.getCurrent().setLogoImagesList(null);
		UserSession.getCurrent().setSlidingImgLookUps(null);
	}
}