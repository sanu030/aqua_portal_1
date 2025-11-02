package com.abm.mainet.ui.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.abm.mainet.cms.ui.listener.SessionListener;
import com.abm.mainet.common.service.IEmployeeService;
import com.abm.mainet.common.util.UserSession;
/*import com.abm.mainet.ao2.smart.dao.util.Utility;
import com.abm.mainet.constants.MainetConstants;*/
import com.abm.mainet.domain.PageMaster;
import com.abm.mainet.eip.service.IHitCounterService;

@Controller
@RequestMapping("/HitCounterCookies.html")
public class HitCounterCookiesController  {
    @Autowired
    private IHitCounterService iHitCounterService;

    @Autowired
    private IEmployeeService iEmployeeService;

    @RequestMapping(method = RequestMethod.GET)
    public void index(final HttpServletRequest request, final HttpServletResponse response) {
    	if(valid(request)) {    		
    	final Long pageId = UserSession.getCurrent().getOrganisation().getOrgid();
        final PageMaster master = iHitCounterService.getPageMaster(pageId);
        boolean isNewCookie = true;
       // final Cookie[] cookies = Utility.getCookies(request);

        /*if (null != cookies) {
            for (final Cookie cookie : cookies) {
                if (null != cookie.getName()) {
                    if (cookie.getName().equalsIgnoreCase(pageId.toString())
                            && cookie.getValue().equalsIgnoreCase(
                                    pageId.toString())) {
                        isNewCookie = false;
                        break;
                    }
                }
            }
        }*/
        if ((master != null) && isNewCookie) {
            iHitCounterService.updateCount(pageId, master);
            //createCookie(request, response, pageId, master);
        }
        if (master == null) {
            /* synchronized (this) { */
            PageMaster pageCount = new PageMaster();
            pageCount.setOrg(pageId);
            pageCount.setPageName("CitizenHome.html");

            iHitCounterService.updateCount(pageId, pageCount);

            //createCookie(request, response, pageId, master);
            // }
        }

        final long count = iHitCounterService.getFinalCountOfHits(pageId);
        //Cookie cookie = new Cookie("countuser", count + MainetConstants.BLANK);
        //request.setAttribute("countuser", count + MainetConstants.BLANK);
        Cookie cookie = new Cookie("countuser", String.valueOf(count));
        request.setAttribute("countuser", count);
        response.addCookie(cookie);
        request.setAttribute("countuser2", count);
    	}

    }

    @RequestMapping(params = "userActivity")
    public @ResponseBody Map<String, Long> getUserActivityCount(Model model) {

        Map<String, Long> resultMap = new HashMap<>();

        resultMap.put("totalRegisUser", iEmployeeService.findCountOfRegisteredEmployee());
        resultMap.put("loggedInUser", iEmployeeService.findCountOfLoggedInUser());
        resultMap.put("activeuser", Long.valueOf(SessionListener.getActiveSessions()));
        resultMap.put("countuser", iHitCounterService.getFinalCountOfHits(UserSession.getCurrent().getOrganisation().getOrgid()));

        return resultMap;

    }

/*    private void createCookie(final HttpServletRequest request, final HttpServletResponse response, final Long pageId,
            final PageMaster master) {
    	if(valid(request)) {
        final Cookie coKey = new Cookie(pageId.toString(), pageId.toString());
        String path = Utility.getRequestURI(request);
        coKey.setPath(path);     
        response.addCookie(coKey);
    	}
    }*/
    
    private boolean valid(final HttpServletRequest request) {
    	return true;
    }

}
