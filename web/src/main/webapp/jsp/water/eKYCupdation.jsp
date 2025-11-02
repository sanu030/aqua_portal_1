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
<script type="text/javascript" src="js/water/eKycUpdate.js"></script>

<div id="validationDiv">
	<!-- Start Content here -->
	<%-- 	<apptags:breadcrumb ></apptags:breadcrumb>
 --%>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>e-KYC Registration</h2>
				<apptags:helpDoc url="eKycUpdateForm.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith" /> <i
						class="text-red-1">*</i> <spring:message code="water.ismandtry" />
					</span>
				</div>
				<form:form action="eKycUpdateForm.html" class="form-horizontal form"
					name="eKycForm" id="eKycForm">
					<div
						class="warning-div error-div alert alert-danger alert-dismissible"
						id="errorDiv" style="display: none;"></div>
					<jsp:include page="/jsp/tiles/validationerror.jsp" />

					<input type="hidden" id="popupCount" value="0" />
					<div class="form-group">
						<label class="col-sm-2 control-label required-control"
							for="applicantTitle"><spring:message code=""
								text="Water Connection Number" /></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control fixClass" maxlength="15"
								id="csCcn" type="text" value="" path="eKycDto.csCcn" />
						</div>
						<c:if test="${empty command.checkList}">
							<div class="col-sm-2">
								<button type="button" class="btn btn-success" id="search"
									onclick="searchCcn()">
									<spring:message code="" text="Search" />
								</button>
							</div>
						</c:if>
					</div>

					<div id="ccnDetails">
						<div class="form-group">
							<label class="col-sm-2 control-label " for="applicantTitle"><spring:message
									code="applicantinfo.label.title" /></label>
							<c:set var="baseLookupCode" value="TTL" />
							<apptags:lookupField
								items="${command.getLevelData(baseLookupCode)}"
								path="eKycDto.csTitle" cssClass="form-control fixClass"
								hasChildLookup="false" hasId="true" showAll="false"
								disabled="${command.viewMode eq 'Y' ? true : false }"
								selectOptionLabelCode="applicantinfo.label.select"
								isMandatory="true" />
						</div>

						<div class="form-group">
							<label for="" class="col-sm-2 control-label">First Name</label>
							<!-- Enhancement #110104 - Special character and space allow in name -->
							<div class="col-sm-4">
								<form:input name="" class="form-control fixClass"
									maxlength="200" id="name" type="text" value=""
									path="eKycDto.csName"
									disabled="${command.viewMode eq 'Y' ? true : false }" />
							</div>
							<label for="" class="col-sm-2 control-label">Middle Name</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control fixClass"
									maxlength="200" id="mName" type="text" value=""
									path="eKycDto.csMname"
									disabled="${command.viewMode eq 'Y' ? true : false }" />
							</div>
						</div>
						<div class="form-group">
							<label for="" class="col-sm-2 control-label">Last Name</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control fixClass"
									maxlength="200" id="lName" type="text" value=""
									path="eKycDto.csLname"
									disabled="${command.viewMode eq 'Y' ? true : false }" />
							</div>


						</div>
						<h4>Address</h4>
						<div class="form-group">
							<%-- <label for="" class="col-sm-2 control-label">Contact Person<span class="mand">*</span></label>
						<div class="col-sm-4">
							<form:input name="" class="form-control hasCharacter" maxlength="50" type="text" id="contactPerson" value="" path="csmrInfo.csName"/>
						</div> --%>
							<label for="" class="col-sm-2 control-label">Building
								Name </label>
							<div class="col-sm-4">
								<form:input name="" id="buildIngName"
									class="form-control fixClass" type="text" maxlength="50"
									value="" path="eKycDto.csAddressLine1"
									disabled="${command.viewMode eq 'Y' ? true : false }" />
							</div>
							<label for="" class="col-sm-2 control-label">Plot Number</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control fixClass" id="plotNo"
									maxlength="50" type="text" value=""
									path="eKycDto.csAddressLine2"
									disabled="${command.viewMode eq 'Y' ? true : false }" />
							</div>
						</div>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">Street Name</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control fixClass"
									id="streetName" maxlength="50" type="text" value=""
									disabled="${command.viewMode eq 'Y' ? true : false }"
									path="eKycDto.csAddressLine3" />
							</div>

							<label for="" class="col-sm-2 control-label">Area</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control fixClass" id="areaName"
									disabled="${command.viewMode eq 'Y' ? true : false }"
									maxlength="50" type="text" value=""
									path="eKycDto.csAddressLine4" />
							</div>
						</div>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">Pin Code</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control hasNumber fixClass"
									id="pinCode"
									disabled="${command.viewMode eq 'Y' ? true : false }"
									maxlength="6" type="text" value="" path="eKycDto.csPinCode" />
							</div>
						</div>

						<h4>Communication Details</h4>
						<div class="form-group">
							<label for="" class="col-sm-2 control-label required-control">Mobile</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control hasMobileNo" id="mobNo"
									maxlength="10" type="text" value="" path="eKycDto.csPhoneNo" />
							</div>
							<label for="" class="col-sm-2 control-label required-control">Email</label>
							<div class="col-sm-4">
								<form:input name="" class="form-control" id="emailId" type="text"
									value="" path="eKycDto.csEmailId" />
							</div>
						</div>

						<h4>Category</h4>
						<div class="form-group">

							<label for="" class="col-sm-2 control-label">Category<span
								class="mand">*</span>
							</label>
							<div class="col-sm-4">
								<form:select path="eKycDto.category"
									class="form-control fixClass" id="category"
									disabled="${not empty command.checkList}">
									<form:option value="0">Select Category</form:option>
									<form:option value="IDV">For Individual connection</form:option>
									<form:option value="SCN">For Slum Connection</form:option>
									<form:option value="CHS">For Co-op Hsg.Soc./ Industrial Co-op Soc.</form:option>
									<form:option value="IDT">For Industrial use connection</form:option>
								</form:select>
							</div>
						</div>





						<div class="padding-top-10 text-center" id="chekListChargeId">
							<button type="button" class="btn btn-success" id="proceedId"
								onclick="getChecklistAndCharges(this)">
								<spring:message code="" text="Edit Connection" />
							</button>
							<button type="Reset" class="btn btn-warning" id="resetform">
								<spring:message code="water.btn.reset" />
							</button>
						</div>

						<c:if test="${not empty command.checkList}">
							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 id="applicantDetails" class="panel-title">
										<a data-toggle="collapse" class=""
											data-parent="#accordion_single_collapse"
											href="#waterformappdetails"><spring:message
												code="water.documentattchmnt" /><small class="text-blue-2"><spring:message
													code="uploadLimitMsg" /></small></a>
									</h4>
								</div>

								<div id="waterformappdetails" class="panel-collapse collapse in">
									<div class="panel-body">

										<div class="overflow margin-top-10 margin-bottom-10">
											<div class="table-responsive">
												<table
													class="table table-hover table-bordered table-striped">
													<tbody>
														<tr>
															<th><spring:message code="water.serialNo"
																	text="Sr No" /></th>
															<th><spring:message code="water.docName"
																	text="Document Name" /></th>
															<th><spring:message code="water.status"
																	text="Status" /></th>
															<th width="500"><spring:message
																	code="water.uploadText" text="Upload" /></th>
														</tr>

														<c:forEach items="${command.checkList}" var="lookUp"
															varStatus="lk">

															<tr>
																<td>${lookUp.documentSerialNo}</td>
																<c:choose>
																	<c:when
																		test="${userSession.getCurrent().getLanguageId() eq 1}">
																		<td>${lookUp.doc_DESC_ENGL}</td>
																	</c:when>
																	<c:otherwise>
																		<td>${lookUp.doc_DESC_Mar}</td>
																	</c:otherwise>
																</c:choose>
																<c:if test="${lookUp.checkkMANDATORY eq 'Y'}">
																	<td><spring:message code="water.doc.mand" /></td>
																</c:if>
																<c:if test="${lookUp.checkkMANDATORY eq 'N'}">
																	<td><spring:message code="water.doc.opt" /></td>
																</c:if>
																<td>
																	<div id="docs_${lk}" class="">
																		<apptags:formField fieldType="7" labelCode=""
																			hasId="true" fieldPath="checkList[${lk.index}]"
																			isMandatory="false" showFileNameHTMLId="true"
																			fileSize="CHECK_COMMOM_MAX_SIZE"
																			maxFileCount="CHECK_LIST_MAX_COUNT"
																			validnFunction="ALL_UPLOAD_VALID_EXTENSION_AQUA"
																			currentCount="${lk.index}" />
																		<spring:message code="upload.note"
																			text="(Scan all required documents and upload in single file . Max Size Upto 20 MB)" />
																	</div>
																</td>
															</tr>
														</c:forEach>
													</tbody>
												</table>
											</div>
										</div>

									</div>
								</div>
							</div>


							<div class="form-group">
								<label for="" class="col-sm-12 control-label"> * By
									clicking on below message citizen can get online water charges
									bill through Whatsapp Application</label>
							</div>
							<div class="form-group">
								<div class="col-sm-1">
									<form:checkbox path="eKycDto.billPrint" id="undertaking"
										cssClass="pull-right margin-top-10" value="" />
								</div>
								<label for="" class="col-sm-11 control-label">I, hereby
									accept water charges online bill and permit to stop paper bill.
									I will not register /raise any complaint for not receiving hard
									copy of water charges bill hereafter.</label>

							</div>

							<div class="text-center" id="divSubmit">
								<button type="button" class="btn btn-success"
									onclick="saveApplication(this)" id="showView">
									<spring:message code="save.water.continue" />
								</button>

								<input type="button" class="btn btn-danger"
									onclick="window.location.href='CitizenHome.html'"
									value="<spring:message code="water.btn.cancel"/>" />
							</div>
						</c:if>



					</div>
				</form:form>
			</div>
		</div>
	</div>
</div>









