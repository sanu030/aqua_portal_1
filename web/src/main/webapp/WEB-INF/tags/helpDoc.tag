<%@tag import="com.abm.mainet.common.exception.FrameworkException"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ attribute name="url" required="true" rtexprvalue="true" type="java.lang.String" description="url of the helpdoc"%>

<div class="helpDocViewLabel">
    <c:if test="${command.commonHelpDoc.filePath ne null and (not empty command.commonHelpDoc.filePath) }">
		<div class="additional-btn"><a href="${URL}?ShowHelpDoc" target="_new"  data-toggle="tooltip" data-original-title="<spring:message code="cms.helpLable" />"><i class="fa fa-question-circle fa-lg"></i><span class="hide"><spring:message code="cms.helpLable" /> ?</span></a></div>
	</c:if>
	<c:if test="${command.commonHelpDoc.filePath eq null}">
		<div class="additional-btn"><a onclick="helpDocMsg();" href="javascript:void(0);" id="help" class="tooltips"><i class="fa fa-question-circle fa-lg"></i><span class="hide"><spring:message code="cms.helpLable" /> ?</span></a></div>
	</c:if>
</div>