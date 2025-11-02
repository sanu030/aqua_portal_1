<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/newWaterConnectionForm.js"></script>
<!-- Start Content here -->
<style>
#printapplication h2 {
	font-size: 1.2em;
	background: #dcdcdc;
	padding: 5px;
	font-weight: 600;
}
</style>

<script>
	function printAppliactionDiv(divName) {
		var printContents = document.getElementById(divName).innerHTML;
		var originalContents = document.body.innerHTML;
		document.body.innerHTML = printContents;
		window.print();
		document.body.innerHTML = originalContents;
	}
</script>
<div id="validationDiv">
	<!-- Start Content here -->
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>Water Connection</h2>
				<apptags:helpDoc url="NewWaterConnectionForm.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">

				<form:form action="NewWaterConnectionForm.html"
					class="form-horizontal form" name="frmNewWaterFormViewApplication"
					id="frmNewWaterFormViewApplication">
					<jsp:include page="/jsp/tiles/validationerror.jsp" />
					<div id="printapplication">


						<h2>
							<spring:message code="water.consumer.details" />
						</h2>
						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label "
								for="billingPinCode"><spring:message code="prop.number" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.reqDTO.propertyNo}</span>
							</div>
							<label class="col-sm-2 col-xs-2 control-label "
								for="billingPinCode"><spring:message
									code="outstanding.prop" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.totalOutsatandingAmt}</span>
							</div>
						</div>
						<div class="clear"></div>

						<c:if test="${not empty command.csmrInfo.linkDetails}">
							<div class="table-responsive">
								<table class="table table-bordered">
									<tr>
										<th><spring:message code="water.ConnectionNo" /> <span
											class="mand">*</span></th>
										<th><spring:message code="water.ConnectionSize" /></th>
										<th><spring:message code="water.NoofTaps" /></th>

									</tr>

									<c:forEach items="${command.csmrInfo.linkDetails}"
										var="details" varStatus="status">
										<tr>
											<td>${command.csmrInfo.linkDetails[status.count-1].lcOldccn}</td>
											<td><c:set var="baseLookupCode" value="CSZ" /> <apptags:lookupField
													items="${command.getLevelData(baseLookupCode)}"
													path="csmrInfo.linkDetails[${status.count-1}].lcOldccnsize"
													cssClass="form-control" hasChildLookup="false" hasId="true"
													showAll="false"
													selectOptionLabelCode="applicantinfo.label.select"
													isMandatory="false" showOnlyLabel="true" /></td>
											<td>
												${command.csmrInfo.linkDetails[status.count-1].lcOldtaps}</td>

										</tr>
									</c:forEach>

								</table>
							</div>
							<div class="clear"></div>
						</c:if>

						<h2>
							<spring:message code="applicantinfo.label.header" />
						</h2>

						<div class="form-group">
							<%-- <label class="col-sm-2 col-xs-2 control-label"
								for="applicantTitle"><spring:message
									code="applicantinfo.label.title" /></label>
							<c:set var="baseLookupCode" value="TTL" />
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCode)}"
								path="applicantDetailDto.applicantTitle"
								cssClass="form-control col-xs-4" hasChildLookup="false"
								hasId="true" showAll="false" disabled="${disabled}"
								selectOptionLabelCode="applicantinfo.label.select"
								isMandatory="false" showOnlyLabel="true" /> --%>
							<label class="col-sm-2 col-xs-2 control-label " for="firstName"><spring:message
									code="water.ApplicantName" text="Applicant Name" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.applicantFirstName}</span>
							</div>
						</div>
						<div class="clear"></div>
						<%-- <div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label" for="middleName"><spring:message
									code="applicantinfo.label.middlename" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.applicantMiddleName}</span>
							</div>
							<label class="col-sm-2 col-xs-2 control-label " for="lastName"><spring:message
									code="applicantinfo.label.lastname" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.applicantLastName}</span>
							</div>
						</div> --%>
						<div class="clear"></div>
						<div class="form-group">
							<%-- <label class="col-sm-2 control-label required-control"><spring:message code="applicantinfo.label.gender"/></label>
			<c:set var="baseLookupCode" value="GEN" />
		<apptags:lookupField items="${command.getLevelData(baseLookupCode)}"
			path="applicantDetailDto.gender" cssClass="form-control"
			hasChildLookup="false" hasId="true" showAll="false" disabled="${disabled}"
			selectOptionLabelCode="applicantinfo.label.select" isMandatory="true" /> --%>
							<label class="col-sm-2 col-xs-2 control-label "><spring:message
									code="applicantinfo.label.mobile" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.mobileNo}</span>
							</div>
							<label class="col-sm-2 col-xs-2 control-label"><spring:message
									code="applicantinfo.label.email" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.emailId}</span>

							</div>

						</div>
						<div class="clear"></div>
						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label "><spring:message
									code="address.line1" text="Address Line1" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.areaName}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label"><spring:message
									code="address.line2" text="Address Line2" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.villageTownSub}</span>

							</div>
						</div>
						<div class="clear"></div>
						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label"><spring:message
									code="address.line3" text="Address Line3" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.roadName}</span>

							</div>
							<label class="col-sm-2  col-xs-2 control-label "><spring:message
									code="water.pin.code" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.pinCode}</span>

							</div>
						</div>
						<div class="clear"></div>
						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label"><spring:message
									code="applicantinfo.label.aadhaar" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.aadharNo}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label"><spring:message
									code="applicantinfo.label.isabovepovertyline" /></label>
							<div class="col-sm-4 col-xs-4">
								<c:if test="${command.applicantDetailDto.isBPL eq 'Y'}">
									<span><spring:message code="applicantinfo.label.yes" /></span>
								</c:if>
								<c:if test="${command.applicantDetailDto.isBPL eq 'N'}">
									<span><spring:message code="applicantinfo.label.no" /></span>
								</c:if>
							</div>
						</div>
						<div class="clear"></div>
						<div class="form-group">
							<apptags:lookupFieldSet baseLookupCode="WWZ" hasId="true"
								showOnlyLabel="true" pathPrefix="csmrInfo.codDwzid"
								isMandatory="false" hasLookupAlphaNumericSort="true"
								hasSubLookupAlphaNumericSort="true" disabled="${disabled}"
								cssClass="form-control col-xs-4" />
						</div>
						<div class="clear"></div>

						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label "><spring:message
									code="applicantinfo.label.bplno" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.applicantDetailDto.bplNo}</span>

							</div>
						</div>
						<div class="clear"></div>


						<%-- <h2><spring:message	code="water.consumer.details" /> </h2>
							<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label "
												for="billingPinCode"><spring:message
													code="prop.number"/></label>
									<div class="col-sm-4 col-xs-4">
										<span>${command.reqDTO.propertyNo}</span>
									</div>
									<label class="col-sm-2 col-xs-2 control-label "
												for="billingPinCode"><spring:message
													code="outstanding.prop"/></label>
									<div class="col-sm-4 col-xs-4">
										<span>${command.reqDTO.propertyOutStanding}</span>
									</div>
									</div>
									<div class="clear"></div>
							
							<c:if test="${not empty command.csmrInfo.linkDetails}">
									<div class="table-responsive">
										<table class="table table-bordered" >
											<tr>
												<th><spring:message code="water.ConnectionNo" /> <span
													class="mand">*</span></th>
												<th><spring:message code="water.ConnectionSize" /></th>
												<th><spring:message code="water.NoofTaps" /></th>
											
											</tr>
											
													<c:forEach items="${command.csmrInfo.linkDetails}"
														var="details" varStatus="status">
														<tr>
															<td>${command.csmrInfo.linkDetails[status.count-1].lcOldccn}</td>
															<td><c:set var="baseLookupCode" value="CSZ" />
															
					<apptags:lookupField items="${command.getLevelData(baseLookupCode)}"
			path="csmrInfo.linkDetails[${status.count-1}].lcOldccnsize" cssClass="form-control"
			hasChildLookup="false" hasId="true" showAll="false" 
			selectOptionLabelCode="applicantinfo.label.select"  isMandatory="false" showOnlyLabel="true"/>
															
														</td>
															<td>
															${command.csmrInfo.linkDetails[status.count-1].lcOldtaps}
															
														</td>
															
														</tr>
													</c:forEach>
												
										</table>
									</div>
									<div class="clear"></div>
									</c:if> --%>

						<h2>Consumer Details</h2>

						<div class="form-group">
							<%-- <label class="col-sm-2 col-xs-2 control-label " for="csTitle"><spring:message
									code="applicantinfo.label.title" /></label>
							<c:set var="baseLookupCode" value="TTL" />
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCode)}"
								path="csmrInfo.csTitle" cssClass="form-control col-xs-4"
								hasChildLookup="false" hasId="true" showAll="false"
								selectOptionLabelCode="applicantinfo.label.select"
								isMandatory="false" showOnlyLabel="true" /> --%>
							<label class="col-sm-2 col-xs-2 control-label" for="csName"><spring:message
									code="water.ApplicantName" text="Applicant Name" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csName}</span>
							</div>
						</div>
						<div class="clear"></div>
						<%-- <div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label" for="csMname"><spring:message
									code="applicantinfo.label.middlename" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csMname}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label" for="csLname"><spring:message
									code="applicantinfo.label.lastname" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csLname}</span>

							</div>
						</div> --%>
						<div class="clear"></div>




						<div class="form-group">

							<label class="col-sm-2 col-xs-2 control-label"
								for="cbillingAreaName"><spring:message
									code="address.line1" text="Address Line1" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csAdd}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label"
								for="cbillingCityName"><spring:message
									code="address.line2" text="Address Line2" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csCcityName}</span>

							</div>
						</div>
						<div class="clear"></div>

						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label"
								for="cbillingRoadName"><spring:message
									code="address.line3" text="Address Line3" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csRdcross}</span>

							</div>

							<label class="col-sm-2 col-xs-2 control-label"
								for="cbillingPinCode"><spring:message
									code="water.pin.code" text="Pincode"/></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csCpinCode}</span>

							</div>

						</div>
						<div class="clear"></div>

						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label" for="annualRent"><spring:message
									code="annual.rent" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.annualRent}</span>

							</div>

							<label class=" col-sm-2  col-xs-2 control-label" for="taxPayer"><spring:message
									code="taxPayer" /> </label>
							<div class="col-sm-4 col-xs-4">
								<c:choose>
									<c:when test="${command.csmrInfo.csTaxPayerFlag eq 'Y'}">
										<span><spring:message code="applicantinfo.label.yes" /></span>
									</c:when>
									<c:otherwise>
										<span><spring:message code="applicantinfo.label.no" /></span>
									</c:otherwise>
								</c:choose>

							</div>

						</div>
						<div class="clear"></div>

						<h2>
							<spring:message code="water.owner.details.buldingadd" />
						</h2>



						<div class="form-group">

							<label class="col-sm-2 col-xs-2 control-label"
								for="billingAreaName"><spring:message
									code="address.line1" text="Address Line1" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csBadd}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label"
								for="billingCityName"><spring:message
									code="address.line2" text="Address Line2" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csBcityName}</span>

							</div>
						</div>

						<div class="clear"></div>
						<div class="form-group">

							<label class="col-sm-2 col-xs-2 control-label"
								for="billingRoadName"><spring:message
									code="address.line3" text="Address Line3" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csBrdcross}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label"
								for="billingPinCode"><spring:message
									code="water.pin.code" text="Pincode"/></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.bpincode}</span>

							</div>

						</div>
						<div class="clear"></div>
						<h2>
							<spring:message code="water.owner.details" />
						</h2>


						<div class="form-group">
							<%-- <label class="col-sm-2 col-xs-2 control-label"
								for="applicantTitle"><spring:message
									code="applicantinfo.label.title" /></label>
							<c:set var="baseLookupCode" value="TTL" />
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCode)}"
								path="csmrInfo.csOtitle" cssClass="form-control col-xs-4"
								hasChildLookup="false" hasId="true" showAll="false"
								selectOptionLabelCode="applicantinfo.label.select"
								isMandatory="false" showOnlyLabel="true" /> --%>
							<label class="col-sm-2 col-xs-2 control-label" for="firstName"><spring:message
									code="water.ApplicantName" text="Applicant Name" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csOname}</span>

							</div>
						</div>
						<div class="clear"></div>
						<%-- <div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label" for="middleName"><spring:message
									code="applicantinfo.label.middlename" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csOmname}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label " for="lastName"><spring:message
									code="applicantinfo.label.lastname" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csOlname}</span>

							</div>
						</div> --%>
						<div class="clear"></div>

						<div class="form-group">

							<label class="col-sm-2 col-xs-2 control-label"
								for="billingAreaName"><spring:message
									code="address.line1" text="Address Line1" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csOadd}</span>

							</div>
							<label class="col-sm-2 col-xs-2 control-label"
								for="billingCityName"><spring:message
									code="address.line2" text="Address Line2" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csOcityName}</span>

							</div>
						</div>
						<div class="clear"></div>


						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label"
								for="billingRoadName"><spring:message
									code="address.line3" text="Address Line3" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.csOrdcross}</span>

							</div>

							<label class="col-sm-2 col-xs-2 control-label"
								for="billingPinCode"><spring:message
									code="water.pincode" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.csmrInfo.opincode}</span>

							</div>

						</div>
						<div class="clear"></div>



						<h2>
							<spring:message code="water.connectiondetails" />
						</h2>
						<div class="form-group">

							<%-- <apptags:lookupFieldSet baseLookupCode="CCG" hasId="true"
								showOnlyLabel="true" pathPrefix="csmrInfo.csCcncategory"
								isMandatory="false" hasLookupAlphaNumericSort="true"
								hasSubLookupAlphaNumericSort="true"
								cssClass="form-control col-xs-4" /> --%>

							<label class="col-sm-2 col-xs-2 control-label"> <spring:message
									code="water.typeOfApplication" />
							</label>
							<div class="col-sm-4 col-xs-4">


								<c:choose>
									<c:when test="${command.csmrInfo.typeOfApplication eq 'P'}">
										<span><spring:message code="water.perm" /></span>
									</c:when>
									<c:otherwise>
										<span><spring:message code="water.temp" /></span>
									</c:otherwise>
								</c:choose>

							</div>
							<apptags:lookupFieldSet baseLookupCode="TRF" hasId="true"
								showOnlyLabel="true" pathPrefix="csmrInfo.trmGroup"
								isMandatory="false" hasLookupAlphaNumericSort="true"
								hasSubLookupAlphaNumericSort="true"
								cssClass="form-control col-xs-4" />

						</div>
						<div class="clear"></div>

						<c:if test="${command.csmrInfo.typeOfApplication eq 'T'}">
							<div class="form-group">

								<label class="col-sm-2 col-xs-2 control-label "><spring:message
										code="water.fromPeriod" /></label>
								<div class="col-sm-4 col-xs-4">
									<div class="input-group">
										<%-- <form:input type="text" class="form-control Moredatepicker  col-xs-2 hideElement"
									id="fromdate" path="csmrInfo.fromDate" />
								<label class="input-group-addon" for="fromdate"><i
									class="fa fa-calendar"></i><span class="hide">Date</span></label> --%>

										<span><fmt:formatDate pattern="dd/MM/yyyy"
												value="${command.csmrInfo.fromDate}" /></span>

									</div>


								</div>

								<label class="col-sm-2 col-xs-2 control-label "><spring:message
										code="water.toPeriod" /></label>

								<div class="col-sm-4 col-xs-4">
									<div class="input-group">
										<%-- <form:input type="text" class="form-control Moredatepicker col-xs-2 hideElement"
									id="todate" path="csmrInfo.toDate" />
								<label class="input-group-addon" for="todate"><i
									class="fa fa-calendar"></i><span class="hide">Date</span></label> --%>

										<c:set var="todAte" value="${command.csmrInfo.toDate}" />
										<span><fmt:formatDate pattern="dd/MM/yyyy"
												value="${todAte}" /></span>
									</div>


								</div>

							</div>
							<div class="clear"></div>
						</c:if>




						<!-- <div class="form-group ">

							

						</div> -->
						<div class="clear"></div>

						<div class="form-group">
							<label class="col-sm-2 col-xs-2 control-label"><spring:message
									code="water.plumber.details" /></label>
							<div class="col-sm-4 col-xs-4">
								<c:choose>
									<c:when test="${command.csmrInfo.csPtype eq 'U'}">
										<span><spring:message code="water.plumber.reg" /></span>
									</c:when>
									<c:otherwise>
										<span><spring:message code="water.plumber.notreg" /></span>
									</c:otherwise>
								</c:choose>

							</div>
							<%-- <label class="col-sm-2 col-xs-2 control-label" for="plumberName"><spring:message
									code="water.plumber.licno" /></label>
							<div class="col-sm-4 col-xs-4">
								<span>${command.reqDTO.plumberName}</span>

							</div> --%>


						</div>
						<div class="clear"></div>




					</div>
					<div class="panel-group accordion-toggle"
						id="accordion_single_collapse">

						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed"
										data-parent="#accordion_single_collapse"
										href="#DocumentDetails"> <spring:message
											code="uploade.doc" />
									</a>
								</h4>
							</div>
							<div id="DocumentDetails" class="panel-collapse collapse">
								<div class="panel-body">
									<c:if test="${not empty command.checkListForPreview}">
										<fieldset class="fieldRound">
											<div class="overflow">
												<div class="table-responsive">
													<table
														class="table table-hover table-bordered table-striped">
														<tbody>
															<tr>
																<th><label class="tbold"><spring:message
																			code="water.serialNo" text="Sr No" /></label></th>
																<th><label class="tbold"><spring:message
																			code="water.docName" text="Document Name" /></label></th>
																<th><label class="tbold"><spring:message
																			code="water.download" /></label></th>
															</tr>

															<c:forEach items="${command.checkListForPreview}"
																var="lookUp" varStatus="lk">
																<tr>
																	<td><label>${lk.count}</label></td>
																	<c:choose>
																		<c:when
																			test="${userSession.getCurrent().getLanguageId() eq 1}">
																			<td><label>${lookUp.doc_DESC_ENGL}</label></td>
																		</c:when>
																		<c:otherwise>
																			<td><label>${lookUp.doc_DESC_Mar}</label></td>
																		</c:otherwise>
																	</c:choose>
																	<td><c:set var="links"
																			value="${fn:substringBefore(lookUp.uploadedDocumentPath, lookUp.documentName)}" />
																		<apptags:filedownload
																			filename="${lookUp.documentName}"
																			filePath="${lookUp.uploadedDocumentPath}"
																			actionUrl="NewWaterConnectionForm.html?Download"></apptags:filedownload>
																	</td>
																</tr>
															</c:forEach>
														</tbody>
													</table>
												</div>
											</div>
										</fieldset>
									</c:if>
								</div>
							</div>
						</div>


						<div class="panel panel-default" id="payment">
							<c:if test="${command.free eq 'N'}">

								<jsp:include page="/jsp/payment/onlineOfflinePay.jsp" />
								<div class="form-group margin-top-10">
									<label class="col-sm-2 control-label"><spring:message
											code="water.field.name.amounttopay" /></label>
									<div class="col-sm-4">
										<input type="text" class="form-control"
											value="${command.offlineDTO.amountToShow}" maxlength="12"
											readonly="readonly"></input> <a
											class="fancybox fancybox.ajax text-small text-info"
											href="NewWaterConnectionForm.html?showChargeDetails"><spring:message
												code="water.lable.name.chargedetail" /> <i
											class="fa fa-question-circle "></i></a>
									</div>
								</div>
							</c:if>
						</div>

					</div>


					<p>
						<spring:message code="Note.selfdeclaration.newwater" />
					</p>


					<div class="form-group padding-top-10">
						<div class="col-sm-12">
							<label class="checkbox-inline"><input name=""
								type="checkbox" value="Y" id="accept"><strong><spring:message
										code="accept.termCondition" /></strong></label>
						</div>
					</div>




					<div class="text-center" id="divSubmit">
						<button type="button" class="btn btn-success"
							onclick="saveWaterForm(this)" id="submit">
							<spring:message code="water.btn.submit" />
						</button>

						<input type="button" class="btn btn-warning"
							onclick="editApplicationForm(this)"
							value="<spring:message code="edit.app" />" /> <input
							type="button" class="btn btn-blue-2"
							onclick="printAppliactionDiv('printapplication')"
							value="<spring:message code="print.app"/>" /> <input
							type="button" class="btn btn-danger"
							onclick="window.location.href='CitizenHome.html'"
							value="<spring:message code="water.btn.cancel"/>" />

					</div>


				</form:form>
			</div>
		</div>
	</div>
</div>
