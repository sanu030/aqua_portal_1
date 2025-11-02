package com.abm.mainet.authentication.security;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.util.ApplicationSession;

@WebServlet("/cache/*")
public class CacheAccessServlet extends HttpServlet {

    private static final long serialVersionUID = 1073276429064633080L;
    private static final String BASE_DIR = ApplicationSession.getInstance().getMessage("tempfilepath")+MainetConstants.DirectoryTree.DEFAULT_CACHE_FOLDER+
            MainetConstants.FILE_PATH_SEPARATOR ;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || request.getHeader("User-Agent")== null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Session is invalid or expired.");
            return;
        }

        String pathInfo = request.getPathInfo();
        if (pathInfo == null || pathInfo.contains("..")) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid file path.");
            return;
        }

        File file = new File(BASE_DIR, pathInfo);
        if (!file.exists() || file.isDirectory()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "File not found.");
            return;
        }

        response.setContentType(Files.probeContentType(file.toPath()));
        Files.copy(file.toPath(), response.getOutputStream());
        response.flushBuffer();
    }
}
