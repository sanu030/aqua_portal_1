<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/water/citizenHelpDesk.js"></script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content padding-top-30" >
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="" text="Citizen Help Desk" />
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
			<form:form action="CitizenHelpDesk.html" method="get" id="citizenHelpDesk"
				class="form-horizontal">
			
				
<form:hidden path="csCcn" id="csCcnId" value="${command.csCcn}"/>
				<div class="form-group">
				
					<label class="col-sm-2 control-label required-control text-left"><spring:message
							code="" text="CCN Number" /></label>
					<div class="col-sm-4">
						<form:input path="csCcn" id="ccnNumber" type="text"
							class="form-control "  maxlength="12" />
					</div>
					


					<label class="col-sm-2 control-label"><spring:message
							code='' text="Select" /><i
					class="text-red-1">*</i></label>
					<div class="col-sm-4 radio" id="radiobutton">
						<label> <form:radiobutton path="reportTypeFlag" value="B" id="billId"
								name="billId" /> <spring:message code='' text="Duplicate Bill" /></label>
						<label> <form:radiobutton path="reportTypeFlag" value="R" id="receiptId"
								name="receiptId" /> <spring:message code=''
								text="Duplicate Receipt" /></label> 
								<label> <form:radiobutton
								path="reportTypeFlag" value="L" id="ccnLedger" name="ccnLedger" /> <spring:message
								code='' text="CCN Ledger"  /></label>
					</div>
				</div>
					<div class="form-group financial" >
					<label class="col-sm-2 control-label required-control text-left"><spring:message
											code="" text="Financial Year" /></label>
								<div class="col-sm-4 ">
										<form:select path="faYearid"
											cssClass="form-control mandColorClass"
											class="form-control mandColorClass" id="finYear"
											data-rule-required="true">
											<form:option value="">Select</form:option>
											<c:forEach items="${command.financialYrList}" var="lookUp">
												<form:option value="${lookUp.id}">${lookUp.text}</form:option>
											</c:forEach>
										</form:select>
									</div>
				    </div>	
				    


				<div class="text-center padding-bottom-20">
					
						<button type="button" class="btn btn-blue-3" id="search"
							onclick="getHelpDeskDetails(this)">
							<i class="fa fa-search padding-right-5 " aria-hidden="true"></i>
							<spring:message code="" text="View"></spring:message>
						</button>
							<button type="button" id="reset" class="btn btn-warning" onclick="resetCitizenHelpDesk()">
								<i class="fa fa-undo padding-right-5"></i>
								<spring:message code="water.btn.reset" />
							</button> 
					
				</div>

				<div class="panel-group accordion-toggle citizenBillDetails"
					id="accordion_single_collapse">

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#child-level1"><spring:message
										code="helpdesk.billdetails.details"></spring:message></a>
							</h4>
						</div>
						<div id="child-level1" class="panel-collapse collapse">
							<div class="panel-body">
								<div class="table-responsive">

									<table class="table table-bordered table-striped"
										id="searchBillDetails">
										<thead>
											<tr>
												<c:if test="${command.saveMode eq 'C'}">
													<td align="center"><spring:message code="sor.select"
															text="Select" /></td>
												</c:if>
												<td align="center"><spring:message
														code="helpdesk.billdetails.billnumber" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.billdate" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.billamount" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.additionalcharge" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.surcharge" text="" /></td>
												<td align="center"><spring:message code=""
														text="Balance Additonal Charge" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.adjustment" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.refadjamount" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.totalamount" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.paidamount" text="" /></td>
												<%-- <td align="center"><spring:message
														code="helpdesk.billdetails.billstatus" text="" /></td> --%>
												<td align="center"><spring:message
														code="helpdesk.billdetails.cycle" text="Action" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.year" text="Action" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.duedate" text="Action" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.billdispute" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.dishonorflag" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.billdetails.action" text="" /></td>

											</tr>
										</thead>
										<tbody>


											<c:if test="${not empty command.tbBillMas}">
												<c:forEach items="${command.tbBillMas}" var="tbBillMas"
													varStatus="status">
													<tr
														class="${tbBillMas.billAbhayYojna eq 'Y' ? 'bg-yellow-1 text-red-1 text-bold' :''}">

														<td align="center">${tbBillMas.bmNo}</td>
														<%-- <td align="center">${tbBillMas.bmBilldt}</td> --%>
														<td align="center"><fmt:formatDate type="date"
																value="${tbBillMas.bmBilldt}" pattern="dd-MM-yyyy" /></td>

														<c:set var="billAmount" value="${tbBillMas.bmTotalAmount}" />
														<fmt:formatNumber var="totalBillAmount"
															value="${billAmount-(billAmount%1)}" pattern="#"></fmt:formatNumber>
														<td align="center">${totalBillAmount}</td>
														<c:set var="additionalCharges"
															value="${tbBillMas.arrearInterest}" />
														<fmt:formatNumber var="totalAdditonalCharges"
															value="${additionalCharges-(additionalCharges%1)}"
															pattern="#"></fmt:formatNumber>
														<td align="center">${totalAdditonalCharges}</td>
														<c:set var="surcharge"
															value="${tbBillMas.surcharge}" />
														<fmt:formatNumber var="totalSurcharge"
															value="${surcharge-(surcharge%1)}"
															pattern="#"></fmt:formatNumber>
														<td align="center">${totalSurcharge}</td>
														<c:set var="balanceAdditionalChargeAmount"
															value="${tbBillMas.balanceAdditionalChargeAmount}" />
														<fmt:formatNumber var="balanceAdditionalChargeAmount"
															value="${balanceAdditionalChargeAmount-(balanceAdditionalChargeAmount%1)}"
															pattern="#"></fmt:formatNumber>
														<td align="center" class="click"
															onclick="viewAdditionalChargesDetails('${tbBillMas.bmBilldt}');">${balanceAdditionalChargeAmount}</td>

														<c:set var="adjustmentAmount"
															value="${tbBillMas.billAdjAmt}" />
														<fmt:formatNumber var="totalAdjustmentAmount"
															value="${adjustmentAmount-(adjustmentAmount%1)}"
															pattern="#"></fmt:formatNumber>
														<td align="center">${totalAdjustmentAmount}</td>

														<c:set var="refAdjustmentAmount"
															value="${tbBillMas.billRdAdjustment}" />
														<fmt:formatNumber var="totalRefAdjustmentAmount"
															value="${refAdjustmentAmount-(refAdjustmentAmount%1)}"
															pattern="#"></fmt:formatNumber>
														<td align="center">${totalRefAdjustmentAmount}</td>

														<c:set var="balanceAmount"
															value="${tbBillMas.bmTotalBalAmount}" />
														<fmt:formatNumber var="totalBalanceAmount"
															value="${balanceAmount-(balanceAmount%1)}" pattern="#"></fmt:formatNumber>
														<td align="center">${totalBalanceAmount}</td>

														<c:set var="paidAmount" value="${tbBillMas.paidAmount}" />
														<fmt:formatNumber var="totalPaidAmount"
															value="${paidAmount-(paidAmount%1)}" pattern="#"></fmt:formatNumber>
														<td align="center">${totalPaidAmount}</td>

													<%-- 	<td align="center">${tbBillMas.aq9Flag}</td> --%>
														<td align="center">${tbBillMas.billingCycle}</td>
														<td align="center">${tbBillMas.financialyear}</td>
														<%-- <td align="center">${tbBillMas.bmDuedate}</td> --%>
														<td align="center"><fmt:formatDate type="date"
																value="${tbBillMas.bmDuedate}" pattern="dd-MM-yyyy" /></td>
														<td align="center">${tbBillMas.bmbillDispute}</td>
														<td align="center">${tbBillMas.bmbillPrint}</td>
														<td align="center"><a data-toggle="tooltip"
															data-placement="top" title=""
															class="btn btn-success btn-sm"
															data-original-title="View Bill" id=viewBill
															onclick="viewDuplicateBillAndReceipt('${tbBillMas.bmIdno}',0,'B',0);"><i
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
												<!--  -->
												<th></th>
												<th></th>
												<th></th>
												<th></th>
												<th></th>
												<th></th>
												<!--  -->
												<th></th>
												<th></th>
												<th></th>
												<th></th>
												<th></th>
												<th></th>
												<th></th>
											</tr>
										</tfoot>
									</table>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- >Receipt Details Start after 2001 -->

				<div class="panel-group accordion-toggle citizenReceiptDetails"
					id="accordion_single_collapse">

					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 class="panel-title">
								<a data-toggle="collapse" class="collapsed"
									data-parent="#accordion_single_collapse" href="#child-level2"><spring:message
										code="" text="Receipt Details"></spring:message></a>
							</h4>
						</div>
						<div id="child-level2" class="panel-collapse collapse">
							<div class="panel-body">

								<div class="table-responsive clear">
									<table class="table table-striped table-bordered"
										id="searchReceiptDetails">
										<thead>
											<tr>
												<c:if test="${command.saveMode eq 'C'}">
													<td align="center"><spring:message code="sor.select"
															text="Select" /></td>
												</c:if>
												<td align="center"><spring:message
														code="helpdesk.receipt.number" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.receipt.date" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.receipt.amount" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.receipt.bill.number" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.receipt.bill.date" text="" /></td>
												<td align="center"><spring:message
														code="helpdesk.receipt.bill.amount" text="" /></td>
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

													<tr
														class="${tbServiceReceiptMasBean.rebate > 0 ? 'bg-yellow-1 text-red-1 text-bold' :''}">
														<td align="center">${tbServiceReceiptMasBean.receiptNumber}</td>
														<td align="center"><fmt:formatDate type="date"
																value="${tbServiceReceiptMasBean.rmDate}"
																pattern="dd-MM-yyyy" /></td>
														<fmt:formatNumber var="rmAmount"
															value="${tbServiceReceiptMasBean.receiptAmount}"
															pattern="#"></fmt:formatNumber>
														<td align="center">${rmAmount}</td>
														<td align="center">${tbServiceReceiptMasBean.billNumber}</td>
														<td align="center"><fmt:formatDate type="date"
																value="${tbServiceReceiptMasBean.billDate}"
																pattern="dd-MM-yyyy" /></td>
														<fmt:formatNumber var="billAmount"
															value="${tbServiceReceiptMasBean.billAmount}" pattern="#"></fmt:formatNumber>
														<td align="center">${billAmount}</td>
														<td align="center"><a data-toggle="tooltip"
															data-placement="top" title=""
															class="btn btn-success btn-sm"
															data-original-title="View Receipt" id=viewReceipt
															onclick="viewDuplicateBillAndReceipt('${tbServiceReceiptMasBean.rmRcptid}',0,'R',0);"><i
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
