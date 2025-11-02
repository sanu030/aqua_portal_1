<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/consultantPlulmberReceiptDetail.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content padding-top-30" >
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Citizen Help Desk Plumber Consultant" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><strong
					class="fa fa-question-circle fa-lg"></strong><span class="hide"><spring:message
							code="water.Help" /></span></a>
			</div>
		</div>

		<div class="widget-content padding">
			<div class="mand-label clearfix">
				<span><spring:message code="water.fieldwith" /><i
					class="text-red-1">*</i> <spring:message code="water.ismandtry" />
				</span>
			</div>
			<jsp:include page="/jsp/tiles/validationerror.jsp" />

			<div
				class="warning-div error-div alert alert-danger alert-dismissible"
				id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<form:form action="ConsultantDuplicateReceipt.html" method="get" id="ConsultantDuplicateReceipt"
				class="form-horizontal">
			
				
<form:hidden path="csCcn" id="csCcnId" value="${command.csCcn}"/>
				<div class="form-group">
				
					<label class="col-sm-2 control-label required-control text-left"><spring:message
							code="" text="Plumber License" /></label>
					<div class="col-sm-4">
						<form:input path="csCcn" id="ccnNumber" type="text"
							class="form-control "  maxlength="12" />
					</div>
					


					<label class="col-sm-2 control-label"><spring:message
							code='' text="Select" /><i
					class="text-red-1">*</i></label>
					<div class="col-sm-4 radio" id="radiobutton">
						<label> <form:radiobutton path="reportTypeFlag" value="P" id="plumReceiptId"
								name="plumReceiptId" /> <spring:message code='' text="PlumberReceipt" /></label>
						<label> <form:radiobutton path="reportTypeFlag" value="R" id="receiptId"
								name="receiptId" /> <spring:message code=''
								text="ConsultantReceipt" /></label> 
								<%-- <label> <form:radiobutton
								path="reportTypeFlag" value="L" id="ccnLedger" name="ccnLedger" /> <spring:message
								code='' text="CCN Ledger"  /></label> --%>
					</div>
				</div>
						
				    


				<div class="text-center padding-bottom-20">
					
						<button type="button" class="btn btn-blue-3" id="search"
							onclick="getHelpDeskConsultantDetails(this)">
							<i class="fa fa-search padding-right-5 " aria-hidden="true"></i>
							<spring:message code="" text="View"></spring:message>
						</button>
							<button type="button" id="reset" class="btn btn-warning" onclick="resetCitizenHelpDeskConsultant()">
								<i class="fa fa-undo padding-right-5"></i>
								<spring:message code="water.btn.reset" />
							</button> 
					
				</div>

				

				<!-- >Receipt Details Start after 2001 -->

				<div class="panel-group accordion-toggle citizenConsultantPlumberReceiptDetails"
					id="accordion_single_collapse">

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#child-level1"><spring:message
										code="" text="Receipt Details"></spring:message></a>
							</h4>
						</div>
						<div id="child-level1" class="panel-collapse collapse">
							<div class="panel-body">

								<div class="table-responsive clear">
									<table class="table table-striped table-bordered"
										id="searchConsaltantPlumberReceiptDetails">
										<thead>
											<tr>
												
												<td align="center"><spring:message
														code="helpdesk.receipt.number" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.receipt.date" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.receipt.amount" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.receipt.action" text="" /></td>
											</tr>
										</thead>
										<tbody>
											<%-- <c:if test="${empty command.tbServiceReceiptMasBean}">
																<span>Receipt Is Empty</span>
															</c:if> --%>
											<c:if test="${not empty command.tbduplicateReceiptDTO}">
												<c:forEach items="${command.tbduplicateReceiptDTO}"
													var="tbServiceReceiptMasBean" varStatus="status">

													<tr>
														
														<td align="center">${tbServiceReceiptMasBean.receiptNumber}</td>
														<td align="center"><fmt:formatDate type="date"
																value="${tbServiceReceiptMasBean.rmDate}"
																pattern="dd-MM-yyyy" /></td>
														<fmt:formatNumber var="rmAmount"
															value="${tbServiceReceiptMasBean.receiptAmount}"
															pattern="#"></fmt:formatNumber>
														<td align="center">${rmAmount}</td>
														
														
														<td align="center"><a data-toggle="tooltip"
															data-placement="top" title=""
															class="btn btn-success btn-sm"
															data-original-title="View Receipt" id=viewReceipt
															onclick="viewConsultantDuplicateReceipt('${tbServiceReceiptMasBean.receiptNumber}','${tbServiceReceiptMasBean.serviceId}');"><i
																class="fa fa-print"></i></a></td>
													</tr>
												</c:forEach>
											</c:if>
										</tbody>
										<tfoot align="right">
											<tr>
												<th></th>
												<th></th>
												<th></th>
												<th></th>
											
												
												<!--  -->

											</tr>
										</tfoot>
									</table>
								</div>



							</div>
						</div>
					</div>
				</div>





			</form:form>

		</div>

	</div>
</div>
