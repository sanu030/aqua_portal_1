<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/challan/challanAtULB.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript">
	$(document).ready(function() {
		prepareChallanDateTag();
		$("#amount").text(parseInt($("#amount").text()));
	});

	function saveForm(element) {

		if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'Y') {
			return saveOrUpdateForm(element, getLocalMessage('Challan Payment Done Successfully'), 'ChallanAtULBCounter.html?redirectToPay', 'saveform');
		}
			
	}

	function collectionModeValidation(errorList) {

		if ($("input:radio[name='offline.onlineOfflineCheck']").filter(
				":checked").val() != 'POS') {
			$(".billDetails").each(function(i) {
				errorList = validatePayModeDetails(errorList, i);

			});
		}
		if (errorList.length == 0) {
			var payAmount = parseInt($("#amount").text());
			var multiAmount = $("#multiAmount").val();
			if ($("input:radio[name='offline.onlineOfflineCheck']").filter(
					":checked").val() != 'POS') {
				if (payAmount != undefined && payAmount != ""
						&& payAmount != multiAmount) {
					errorList
							.push("Amount and Total Amount Paying By Multiple Payment Mode Should Be Same.");
				}
			}
			if (payAmount == null || payAmount == "0" || payAmount == "") {
				errorList
						.push(getLocalMessage("Amount and Total Amount Paying By Multiple Payment Mode Should Be Same."));
			}
		}
		return errorList;
	}

	function prepareChallanDateTag() {
		var dateFields = $('.lessthancurrdate');
		dateFields.each(function() {
			var fieldValue = $(this).val();
			if (fieldValue.length > 10) {
				$(this).val(fieldValue.substr(0, 10));
			}
		});
	}

	function regenerateChallan(obj) {
		return saveOrUpdateForm(obj, "Challan regenearted successfully!",
				'ChallanAtULBCounter.html?PrintRegenerateChallan',
				'regenerateChallan');
	}

	function downloadChallan() {

		window.open("ChallanAtULBCounter.html?downloadChallan", "_blank");
	}
	function downloadRecipt() {

		window.open("ChallanAtULBCounter.html?downloadRecipt", "_blank");
	}

	function saveChallanAndReceipt(element) {
		
		if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'Y') {
			return saveOrUpdateForm(element, getLocalMessage('Bill Payment Done Successfully'), 'ChallanAtULBCounter.html?redirectToPay', 'saveform');
	}

	/* 	if ($("input:radio[name='offline.onlineOfflineCheck']").filter(
				":checked").val() == 'N'
				|| $("input:radio[name='offline.onlineOfflineCheck']").filter(
						":checked").val() == 'P') {
			var result = saveOrUpdateForm(element, $('#generatereceipt').val(),
					'ChallanAtULBCounter.html?printReceiptJasperReport',
					'saveform');

		} else if ($("input:radio[name='offline.onlineOfflineCheck']").filter(
				":checked").val() == 'POS') {
			$("#payModeData").html('');
			var result = saveOrUpdateForm(element, $('#generatereceipt').val(),
					'ChallanAtULBCounter.html?printReceiptJasperReport',
					'redirectToPosPay');
		} */

	}
</script>


<apptags:breadcrumb></apptags:breadcrumb>


<div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message text="Challan At ULB Counter" code="payment.payChallanULB" />
			</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a>
			</div>

		</div>
		<div class="widget-content padding">

			<form:form action="ChallanAtULBCounter.html" name="frmMasterForm" id="frmMasterForm" class="form-horizontal">
				<div class="warning-div error-div alert alert-danger alert-dismissible" id="errorDiv" style="display: none;"></div>
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
				<form:hidden path="pageUrlFlag" id="pageFlag" value="${command.pageUrlFlag}" />
				<input type="hidden" value="<spring:message text="Proceed to Generate Receipt." code="challan.generatereceipt" />" id="generatereceipt">
				<!-- START CODING FROM HERE   -->
				<c:if test="${command.pageUrlFlag eq 'N' }">



					<h4 class="margin-top-0">
						<spring:message code="chn.searchCriteria" text="Search Criteria" />
					</h4>
						<label class="col-sm-2 control-label"><spring:message text="Application No" code="chn.applicationNo" /></label>
						<div class="col-sm-4">
							<form:input path="applicationNo" cssClass="form-control" maxlength="18" />
						</div>
					</div>

					<div class="text-center margin-bottom-10">
						<button type="submit" class="btn btn-info" onclick="searchChallan()">
							<i class="fa fa-search"></i> Search
						</button>
						<button type="button" class="btn btn-warning" onclick="clearForm('ChallanAtULBCounter.html')">Reset</button>
					</div>
					<c:if test="${command.expiredFlag eq true }">
						<input type="button" value="<spring:message  code="" text="Regenerate Challan"/>" class="btn btn-success" onclick="regenerateChallan(this)" />
					</c:if>
				</c:if>

				<c:if test="${command.pageUrlFlag eq 'C' and command.expiredFlag eq true}">
					<div class="text-center margin-bottom-10">
						<input type="button" value="<spring:message  code="" text="Regenerate Challan"/>" class="btn btn-success" onclick="regenerateChallan(this)" />
					</div>
				</c:if>

				<c:if test="${not empty command.challanDetails and command.expiredFlag ne true}">


					<div class="panel-group accordion-toggle" id="accordion_single_collapse">

						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#Additional_Owners"><spring:message text="Challan Details" code="challan.payment.details" /></a>
								</h4>
							</div>
							<div id="Additional_Owners" class="panel-collapse collapse">
								<div class="panel-body">

									<div class="form-group">
										<label class="col-sm-2 control-label"><spring:message text="Challan No" code="chn.challanNumber" /> </label>
										<div class="col-sm-4">
											<span class="form-control disabled"><c:out value="${command.challanDetails.challanNo }"></c:out></span>
										</div>
										<label class="col-sm-2 control-label"><spring:message text="Name Of Applicant" code="chn.name" /> </label>
										<div class="col-sm-4">
											<span class="form-control disabled"><c:out value="${command.challanDetails.applicantName}"></c:out></span>
										</div>
									</div>

									<div class="form-group">
										<label class="col-sm-2 control-label"><spring:message text="Challan Date" code="chn.challanGeneratedDate" /> </label>
										<div class="col-sm-4">
											<div class="input-group">
												<span class="form-control disabled"> <c:set value="${command.challanDetails.challanDate }" var="challanDate"></c:set> <fmt:formatDate type="date" value="${challanDate}" pattern="dd/MM/yyyy" />
												</span> <label class="input-group-addon"><i class="fa fa-calendar"></i></label>
											</div>
										</div>
										<label class="col-sm-2 control-label"><spring:message text="Amount" code="chn.amount" /> </label>
										<div class="col-sm-4">
											<fmt:formatNumber type="number" value="${command.challanDetails.challanAmount }" groupingUsed="false" maxFractionDigits="2" minFractionDigits="2" var="amt" />
											<span class="form-control disabled" id="amount"><c:out value="${amt }"></c:out></span>
										</div>

									</div>

									<c:if test="${command.redirectFromIndex  eq true}">
										<form:hidden path="" id="formIndex" value="${command.redirectFromIndex}" />
										<div class="text-center margin-bottom-10">
											<!-- <button type="submit" class="btn btn-info" onclick="findAll(this)"><i class="fa fa-search"></i> Search</button> -->
											<button type="button" class="btn btn-success" onclick="downloadChallan()">
												<i class="fa fa-download"></i>View Challan Taxes Bifurcation
											</button>
											<button type="button" class="btn btn-success" onclick="downloadRecipt()">
												<i class="fa fa-download"></i>View Recipt
											</button>
										</div>


									</c:if>

								</div>
							</div>

							


							<div class="panel panel-default">
								<div class="panel-heading">
									<h4 class="panel-title">
										<a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#collection"><spring:message code="payment.header.name" text="Collection Details" /></a>
									</h4>
								</div>
								<div class="form-group margin-bottom-10 margin-top-10">
								<label class="col-sm-2 control-label"><spring:message text="Amount to Pay" code="" /> </label>
								<div class="col-sm-4">
									<span class="form-control disabled"><c:out value="${command.offlineDTO.charges}"></c:out></span>
								</div>
							</div>
								<div id="collection" class="panel-collapse collapse in">
									<div class="panel-body">
										<jsp:include page="/jsp/payment/onlineOfflinePay.jsp" />

									</div>

								</div>
							</div>
						</div>
					</div>


					<c:choose>
						<c:when test="${command.redirectFromIndex  eq true}">
							<div class="text-center">
								<input type="button" value="<spring:message code="bt.save" text="Submit"/>" onclick="return saveChallanAndReceipt(this);" class="btn btn-success">

								<apptags:backButton url="AdminHome.html"></apptags:backButton>

							</div>
						</c:when>
						<c:otherwise>
							<div class="text-center">
								<input type="button" value="<spring:message code="bt.save" text="Submit"/>" onclick="return saveForm(this);" class="btn btn-success">

								<apptags:backButton url="AdminHome.html"></apptags:backButton>

							</div>
						</c:otherwise>
					</c:choose>




				</c:if>
			</form:form>
		</div>
	</div>
</div>
