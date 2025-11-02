<%@ tag language="java" pageEncoding="ISO-8859-1"%>

<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<%@ attribute name="filename" required="true" rtexprvalue="true" type="java.lang.String" %>
<%@ attribute name="filePath" required="true" rtexprvalue="true" type="java.lang.String" %>
<%@ attribute name="actionUrl" required="true" rtexprvalue="true" type="java.lang.String" %>
<%@ attribute name="eipFileName" required="false" rtexprvalue="true" type="java.lang.String" %>


<c:set var="search" value="\\" />
<c:set var="replace" value="\\\\" />
<c:set var="path" value="${fn:replace(filePath,search,replace)}" />
<c:set var="fileExtn" value="${fn:split(filename, '.')}" />
<c:set var="extn" value="${fileExtn[fn:length(fileExtn)-1]}" />
<c:set var="extnList" value="jpeg,jpg,png,gif,bmp"/>
<c:set var="videoExtnList" value="mp4,avi,3gp,mpg,swf,flv"/>
<spring:eval expression="T(com.abm.mainet.common.util.Utility).fileSize(filePath,filename)" var="fileSize"/>	

<c:if test="${filename eq 'EIP'}">
 <a href="javascript:void(0);" onclick="downloadFile('${path}','${actionUrl}')" title="${eipFileName}">${eipFileName}</a>
</c:if>

<c:if test="${filename ne '' && filename ne 'EIP'}">

	<div class="card border-light">
	<spring:eval expression="T(com.abm.mainet.common.util.Utility).getImageDetails('${path}${replace}${filename}')" var="imagePath"/>
			<c:choose>
			<c:when test="${fn:contains(extnList, extn) }">
			<a href="javascript:void(0);" onclick="downloadFile('${path}${replace}${filename}','${actionUrl}')" title="${filename}">
			<img src="./${imagePath}" class="img-thumb"/></a>
			<div class="card-header2">
				<i class="fa fa-picture-o red-thumb" aria-hidden="true"></i>
				<div class="file-name"><span>${filename}</span>
				<p>${fileSize}</p></div>
			<a href="./${imagePath}" title="Download" download><i class="fa fa-download" aria-hidden="true"></i></a>
			</div>
			</c:when>
			
			<c:when test="${fn:contains(videoExtnList, extn) }">
			<video width="100%" controls="controls">
				<source src="./${imagePath}" type='video/mp4; codecs="avc1.42E01E, mp4a.40.2"'>
			</video>
			<div class="card-header2">
				<i class="fa fa-file-video-o red-thumb" aria-hidden="true"></i>
				<div class="file-name"><span>${filename}</span>
				<p>${fileSize}</p></div>
			<a href="./${imagePath}" title="Download" download><i class="fa fa-download" aria-hidden="true"></i></a>
			</div>
			</c:when>
			
			<c:otherwise>
			<a href="javascript:void(0);" onclick="downloadFile('${path}${replace}${filename}','${actionUrl}')" title="${filename}">
			<div class="view-${extn} img-thumb"></div></a>
		<%-- 	<embed src="./${imagePath}" class="view-${extn}" class="img-thumb"> --%>
		<%-- <object type="application/vnd.oasis.opendocument.text" data="./${imagePath}"></object> --%>
		<%-- <object width="775px" height="500px" classid="clsid:00020906-0000-0000-C000-000000000046" data="./${imagePath}"></object> --%>

			<div class="card-header2">
				<div class="thumbnail-${extn}"></div>
				<div class="file-name"><span>${filename}</span>
				<p>${fileSize}</p></div>
			<a href="./${imagePath}" title="Download" download><i class="fa fa-download" aria-hidden="true"></i></a>
			</div>
			
			</c:otherwise>
			</c:choose>		
			
</div>
</c:if>