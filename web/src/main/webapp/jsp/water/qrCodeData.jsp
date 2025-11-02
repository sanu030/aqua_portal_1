<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page import="java.util.Date"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2><spring:message
							code="" text="Application Details" /></h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i></a>
			</div>
		</div>
		<div class="widget-content padding">
			<form:form action="QRCodeData.html" name="qrCodeData"
				method="POST" class="form-horizontal" id="qrCodeData">
				<div class="compalint-error-div">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div
						class="warning-div error-div alert alert-danger alert-dismissible"
						id="errorDiv"></div>
				</div>
				<h4 class="margin-top-0 margin-bottom-10 panel-title">
					<a data-toggle="collapse" href="#QRCodeData"><spring:message
							code="pmc.Details" text="Application Details" /></a>
				</h4>

				<div class="table-responsive">
					<table class="table table-bordered table-hover">
						<tbody>
							<tr>
								<td class="font-weight-bold text-center">Application No</td>
								<td class="text-center">${applicationNo}</td>
							</tr>
							<tr>
								<td class="font-weight-bold text-center">Applicant Name</td>
								<td class="text-center">${applicantName}</td>
							</tr>
							<tr>
								<td class="font-weight-bold text-center">Approving Authority</td>
								<td class="text-center">${approvingAuthority}</td>
							</tr>
							<tr>
								<td class="font-weight-bold text-center">Approving Date</td>
								<td class="text-center">${approvingDate}</td>
							</tr>
						</tbody>
					</table>
				</div>
			</form:form>
		</div>
	</div>
</div>