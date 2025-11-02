<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script>

	$(document).ready(function() {
		showPlumberDetails();
	});
	function saveOrUpdate(element) {
		var errorList = [];
		if ($("#archtName").val() == "") {
			errorList.push(getLocalMessage("Please Enter Architect Name"));
		}
		var regexPattern = /\S+@\S+\.\S+/;
		var emailId = $("#archtEmailId").val();

		if (emailId == '') {
			errorList.push(getLocalMessage("Please Enter Architect/Consultant Email Id"));
		} else if (!regexPattern.test(emailId) && emailId != '') {
			errorList
					.push(getLocalMessage("Please Enter valid Architect/Consultant Email Id"));
		}
		var authEmailId = $("#archtEmailId").val();
		if (!regexPattern.test(authEmailId) && emailId != '') {
			errorList
					.push(getLocalMessage("Please Enter valid Authority Email Id"));
		}
		if (errorList.length > 0) {
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
			notError = false;

		} else {
			return saveOrUpdateForm(
					element,
					"Your application for new Water connection saved successfully!",
					'CitizenHome.html', 'saveComplianceCertificate');
		}

	}

	function showPlumberDetails() {
		var plumid = $("#plumberName").val();
		if (plumid != '' && plumid > 0) {
			var requestData = {
				"plumberId" : plumid
			};
			var URL = 'ComplianceCertificate.html?fetchPlumberData';
			var returnData = __doAjaxRequest(URL, 'POST', requestData, false,
					'json');
			$.each(returnData, function(key, value) {
				$("#plumberContactNo").val(key);
				$("#plumberEmailId").val(value);
			});
		}
	}
</script>



<apptags:breadcrumb></apptags:breadcrumb>

<!-- Start Content here -->
<div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>Compliance Of Permission Form Conditions</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<form:form action="ComplianceCertificate.html" method="post" class="form-horizontal" name="ComplianceCertificate" id="ComplianceCertificate">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>


				<div class="form-group">
					<label class="col-sm-2 control-label prvt" for="plumberName"><spring:message code="water.plumber.licno" /></label>
					<div class="col-sm-4 prvt">
						<form:select path="csmrInfo.plumId" id="plumberName" onchange="showPlumberDetails()" cssClass="form-control chosen-select-no-results">
							<form:option value="0">Select</form:option>
							<c:forEach items="${command.plumberList}" var="plumber">
								<form:option value="${plumber.plumberId}">${plumber.plumberFullName}</form:option>
							</c:forEach>
						</form:select>
					</div>
					<label class="col-sm-2 control-label"><spring:message code="plum.email" text="Plumber Email-Id" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control" path="" id="plumberEmailId" readonly="true"></form:input>
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message code="" text="Authority Name" /></label>
					<div class="col-sm-4 govt">
						<form:input name="" type="text" class="form-control govt" path="csmrInfo.authName" id="authName" readonly="" maxlength="100"></form:input>
					</div>
					<label class="col-sm-2 control-label"><spring:message code="" text="Authority Email-Id" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control" path="csmrInfo.authEmailId" id="authEmailId" maxlength="50"></form:input>
					</div>
				</div>

				<div class="form-group">

					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Architect/Consultant Name" /></label>
					<div class="col-sm-4 govt">
						<form:input name="" type="text" class="form-control govt" path="csmrInfo.archtName" id="archtName" readonly="" maxlength="150"></form:input>
					</div>
					<label class="col-sm-2 control-label required-control"><spring:message code="" text="Architect/Consultant Email-Id" /></label>
					<div class="col-sm-4">
						<form:input name="" type="text" class="form-control" path="csmrInfo.archtEmailId" id="archtEmailId" maxlength="50"></form:input>
					</div>
				</div>

				<c:if test="${not empty command.complianceDocs}">
					<div class="panel-heading padding-top-20">
						<h4 class="panel-title">
							<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#complianceDocs1"><spring:message code="" text="Uploaded Documents Compliance Details "></spring:message></a>
						</h4>
					</div>
					<div id="complianceDocs1" class="panel-collapse">
						<div class="panel-body">
							<table class="table table-bordered">
								<tbody>
									<tr>
										<th>Sr No.</th>
										<th>Questions</th>
										<th>Status/Uploaded Document</th>
									</tr>
									<c:set var="search" value="\\" />
									<c:set var="replace" value="\\\\" />
									<c:set var="srNoIndex" value='1' />
									<c:forEach items="${command.complianceDocs}" var="lookUp" varStatus="lk">
										<c:if test="${lookUp.documentType ne null || lookUp.uploadedDocumentPath ne null }">
											<tr>
												<td class="text-center">${srNoIndex}</td>
												<td class="text-left"><spring:message code="${lookUp.documentName}" text="${lookUp.documentName}" /></td>
												<c:set var="filePath" value="${lookUp.uploadedDocumentPath}" />
												<c:set var="path" value="${fn:replace(filePath,search,replace)}" />
												<c:if test="${lookUp.uploadedDocumentPath ne null}">
													<td class="text-center"><a href="javascript:void(0);" onclick="downloadFile('${path}','CitizenHome.html?Download')"><i class="fa fa-download"></i> Download</a></td>
												</c:if>
												<c:if test="${lookUp.documentType ne null}">
													<td class="text-center"><c:choose>
															<c:when test="${lookUp.documentType eq 'Y'}">Yes</c:when>
															<c:otherwise>No</c:otherwise>
														</c:choose></td>
												</c:if>
												<c:set var="srNoIndex" value="${srNoIndex + 1}" scope="page" />
											</tr>
										</c:if>
									</c:forEach>
								</tbody>
							</table>
						</div>
					</div>
				</c:if>


				<table class="table table-bordered">
					<thead>
						<tr>
							<th colspan="4" class="text-center">Compliance of Permission Form of Labour Drinking /Construction Connection And Permanent Water Connection</th>
						</tr>
						<tr>
							<th class="text-center">Sr. No.</th>
							<th class="text-center" width="60%">Questions</th>
							<!-- <th class="text-center">Remarks If Any</th> -->
							<th class="text-center">Status / Uploading</th>
						</tr>
					</thead>
					<tbody>
						<c:set var="countIndex" value="0"></c:set>
						<c:forEach items="${command.complianceMaster}" var="compMaster" varStatus="status">
							<tr>
								<th class="text-center">${status.count}</th>
								<td><spring:message code="${compMaster.abmAdcrCompCode}" text="${compMaster.abmAdcrCompDesc}" /></td>
								<%-- 	<td><form:textarea rows="1" cols="50" class="form-control padding-left-10" path="complianceDetail[${status.index}]."></form:textarea></td> --%>
								<td><form:hidden path="complianceDetail[${status.index}].abmAdcrCompCode" value="${compMaster.abmAdcrCompCode}" /> <c:choose>
										<c:when test="${compMaster.abmAdcrCompCode eq 'CRPF' || compMaster.abmAdcrCompCode eq 'CASD' || compMaster.abmAdcrCompCode eq 'CBCN' }">
											<div class="padding-top-10 padding-left-20">
												<form:radiobutton path="complianceDetail[${status.index}].abmAdcrCompType" value="Y" class="pull-left margin-top-0 margin-right-5" checked="checked"></form:radiobutton>
												<label class="pull-left margin-right-30">Yes</label>
												<%-- <form:radiobutton path="complianceDetail[${status.index}].abmAdcrCompType" value="N" class="pull-left margin-top-0 margin-right-5" disabled="true"></form:radiobutton>
												<label class="pull-left">No</label> --%>
											</div>
										</c:when>
										<c:otherwise>
											<label class=""> <apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="errors[${status.index}]" isMandatory="false" showFileNameHTMLId="true" fileSize="CHECK_COMMOM_MAX_SIZE" maxFileCount="AQUA_COMMOM_MAX_SIZE" validnFunction="ALL_UPLOAD_VALID_EXTENSION_AQUA"
													currentCount="${status.index}" /> <spring:message code="upload.note" text="(Scan all required documents and upload in single file . Max Size Upto 20 MB)" />
											</label>
											<c:set var="countIndex" value="${countIndex+1}"></c:set>
										</c:otherwise>
									</c:choose></td>
							</tr>
						</c:forEach>

					</tbody>
				</table>





				<div class="text-center">
					<form:button type="button" class="btn btn-blue-2" onclick="saveOrUpdate(this)" id="submitdiv">
						<spring:message code="water.btn.submit" />
					</form:button>
					<input type="button" class="btn btn-danger" onclick="window.location.href='CitizenHome.html'" value="<spring:message code="water.btn.cancel"/>" />
				</div>

			</form:form>
		</div>
	</div>
</div>

