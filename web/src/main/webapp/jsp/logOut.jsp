<BR>You Have Sucessfully Logged Out.<BR>
<%-- <%session.invalidate();%> --%>
<meta name="_csrf" content="${_csrf.token}" />
<meta name="_csrf_header" content="${_csrf.headerName}" />
<%response.sendRedirect("/CitizenHome.html");%>
