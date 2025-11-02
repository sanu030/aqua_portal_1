package com.abm.mainet.authentication.security;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.context.annotation.Primary;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.util.ApplicationSession;
import com.abm.mainet.common.util.HttpHelper;
import com.abm.mainet.common.util.JsonHelper;
import com.abm.mainet.common.util.UserSession;

@Primary
public class GlobalRequestInterceptor extends HandlerInterceptorAdapter {
    private final static String homePagePath = "/CitizenHome.html";

    private static final Logger LOGGER = Logger.getLogger(GlobalRequestInterceptor.class);

    private boolean isHomePageUrl(final HttpServletRequest request) {

        LOGGER.info("request.getServletPath():---- " + request.getServletPath());
        return request.getServletPath().equalsIgnoreCase(homePagePath)
                || request.getServletPath().contains("HitCounterCookies.html")
                || request.getServletPath().contains("/ULBHome.html")
                || request.getServletPath().contains("/ULBHome.html?ulbDomain")
                || request.getServletPath().contains("RouteInfo.html")
                || request.getServletPath().contains("CitizenHome.html")
                || request.getServletPath().contains("ResponsePage.html")
                || request.getServletPath().contains("/WaterBillPayment.html"); //URL added Android Mobile Integration Payment
               
    }

    @Override
    public boolean preHandle(final HttpServletRequest request, final HttpServletResponse response, final Object handler)
            throws Exception {

        if (isHomePageUrl(request)) {
            return true;
        }

        final HttpSession session = request.getSession(false);

        if (!isSessionValid(session)) {
            redirectToHomePage(request, response);
            return false;
        }

        return true;
    }

    @Override
    public void postHandle(final HttpServletRequest request,
            final HttpServletResponse response, final Object handler,
            final ModelAndView modelAndView) throws Exception {
        super.postHandle(request, response, handler, modelAndView);

        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
        response.setHeader("Pragma", "no-cache"); // HTTP 1.0
        response.setDateHeader("Expires", 0); // Proxies.
        // response.addHeader("P3P", "CP=\"IDC DSP COR ADM DEVi TAIi PSA PSD IVAi IVDi CONi HIS OUR IND CNT\"");
        response.setHeader("SET-COOKIE", "JSESSIONID=" + request.getSession().getId() + "; HttpOnly");
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, PUT, DELETE");
        response.setHeader("Access-Control-Allow-Headers", "x-requested-with, origin, content-type, accept");
        response.setHeader("Access-Control-Max-Age", "18000");

    }

    private void redirectToHomePage(final HttpServletRequest request, final HttpServletResponse response) throws IOException {
        final String redirectLoginUrl = StringUtils.replace(request.getRequestURL().toString(), request.getServletPath(),
                homePagePath);

        final boolean asyncRequest = HttpHelper.isAjaxRequest(request);

        if (asyncRequest) {
            response.setContentType("application/json");

            final Map<String, String> jsonMap = new HashMap<>();
            final String msg = "<h5 class='text-center padding-10 text-blue-2'>"
                    + ApplicationSession.getInstance().getMessage("eip.admin.session")
                    + "<h5><div class='text-center'><a href='CitizenHome.html' class='btn btn-info'>click here</a></div>";
            jsonMap.put(msg, null);
            String output = JsonHelper.toJsonString(jsonMap);
            output = output.replaceAll("[{}:,]", MainetConstants.BLANK);
            output = output.replace("null", MainetConstants.BLANK);
            final int outputLength = output.length();
            if ((outputLength >= 2) && (output.charAt(0) == '"') && (output.charAt(outputLength - 1) == '"')) {
                output = output.substring(1, outputLength - 1);
            }
            response.getOutputStream().write(output.getBytes());
        } else {
            response.sendRedirect(redirectLoginUrl);
        }
    }

    public Boolean isSessionValid(final HttpSession session) {
        boolean validSession = false;
       if ((session != null) && (UserSession.getCurrent().getOrganisation() != null) && (UserSession.getCurrent().getEmployee() != null) && (UserSession.getCurrent().getEmployee().getEmpId() != null)){
            validSession = true;
        }
        return validSession;

    }
}
