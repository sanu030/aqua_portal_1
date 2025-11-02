<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%
	request.setCharacterEncoding("UTF-8");
	response.setContentType("text/html;charset=UTF-8");
%>
<script>
	var resetOtpTimeOutInterval;
	$(document).ready(function() {
		if ($("#authFlag").val()=='true') {
			$(".otp").hide();
			$(".otpChecked").hide();
		} else {
			$(".vendor").hide();
			$(".otpChecked").hide();
			$(".otp").hide();
		}
		$("#resendOtpbefore").hide();
		$(".disclaimer").click(function() {
			var radioValueSel = $("#disclaimer").is(':checked');
			if (radioValueSel) {
				$(".otp").show();
				$("#emailOTP").val("");
				$("#mobNoOTP").val("");
			} else {
				$(".otp").hide();
			}
		});
	});

	$('.form-control').bind("cut copy paste", function(e) {
		e.preventDefault();
	});
	$(function(e) {
		$("#oneTimePassword").focus();
	});

	function hideShowResendOTP() {
		clearInterval(resetOtpTimeOutInterval);
		var otpTime = $("#otpTime").val();
		var counter = otpTime;
		$('#timer').text(counter);
		resetOtpTimeOutInterval = setInterval(function() {
			counter--;
			if (counter >= 0) {
				$('#timer').text(counter);
			}
			if (counter == 0 || counter <= 0) {
				$("#resendOtpafter").show();
				$("#resendOtpbefore").hide();
				$("#resendOtpafter").attr("disabled", false);
				clearInterval(resetOtpTimeOutInterval);
			}
		}, 1000);
	}

	function showVendorData() {
		var vendorId = $("#vendorId").val();
		if (vendorId != '' && vendorId > 0) {
			var requestData = {
				"vendorId" : vendorId
			};
			var URL = 'PaymentController.html?fetchVendorData';
			var returnData = __doAjaxRequest(URL, 'POST', requestData, false,
					'json');
			if (returnData != null && returnData.length > 0) {

				$("#paymobile2").val(returnData[0]);
				$("#payeemail2").val(returnData[1]);
				$("#vendorName").val(returnData[2]);
			} else {
				$("#paymobile2").val("");
				$("#payeemail2").val("");
				$("#vendorName").val("");
			}

			$(".vendor").show();
			$(".otpChecked").hide();
		} else {
			$("#paymobile2").val("");
			$("#payeemail2").val("");
			$("#vendorName").val("");
		}
	}

	function generateOTP() {
		var txnid = $("#txnid").val();
		if (txnid != '' && txnid > 0) {

			var formData = $(document.getElementById("creditNote")).serialize();
			var response = __doAjaxRequest(
					'PaymentController.html?sendOtpToVendor', 'post', formData,
					false, 'html');
			if (response) {
				$("#resendOtpafter").attr("disabled", true);
				$("#resendOtpbefore").show();
				$("#vendorId").attr("disabled", true);
			}
			hideShowResendOTP();
		}

	}

	function doPayment() {
		var formData = $(document.getElementById("creditNote")).serialize();
		var response = __doAjaxRequest('PaymentController.html?doFinalPayment',
				'post', formData, false, 'html');
		$('.content-page').html(response);
	}

	function verifyOTP() {
		var errorList = [];
		var emailOtp = $("#emailOTP").val();
		var mobNoOtp = $("#mobNoOTP").val();
		var vendorName = $("#vendorName").val();
		if (emailOtp == "" || mobNoOtp == "") {
			errorList.push("please enter both OTP");
			$("#errorDiv").show();
			displayErrorsOnPage(errorList);
		} else {
			var emailStr = window.btoa(emailOtp);
			var mobStr = window.btoa(mobNoOtp);
			$("#emailOTP").val(emailStr);
			$("#mobNoOTP").val(mobStr);
			var formData = $(document.getElementById("creditNote")).serialize();
			var response = __doAjaxRequest(
					'PaymentController.html?authenticateOtp', 'post', formData,
					false, 'html');
			$('.content-page').html(response);
			$("#vendorName").val(vendorName);
			$("#vendorId").attr("disabled", true);
			if ($("#authFlag").val() == "false") {
				showConfirmBoxToProceed();
			} else {
				if ($("#validForPayment").val() == "false") {
					errorList
							.push("Does not have sufficient balance for Payment");
					$("#errorDiv").show();
					displayErrorsOnPage(errorList);
				}
			}

		}
	}

	function showConfirmBoxToProceed() {
		var errMsgDiv = '.child-popup-dialog';
		var message = '';
		var ok = getLocalMessage('bt.ok');
		message += '<h5 class=\'text-center text-blue-2 padding-5\'>'
				+ "Entered OTP is incorrect." + '</h5>';
		message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-danger" value=\''
				+ ok + '\'  id=\'btnNo\' onclick="closeBox()"/> &nbsp</div>';
		$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
		$(errMsgDiv).html(message);
		$(errMsgDiv).show();
		$('#btnNo').focus();
		showModalBoxWithoutClose(errMsgDiv);
	}

	function closeBox() {
		$.fancybox.close();
		cancleTransaction();
	}
	function cancleTransaction() {
		var formData = $(document.getElementById("creditNote")).serialize();
		var response = __doAjaxRequest(
				'PaymentController.html?cancelTransaction', 'post', formData,
				false, 'html');
		window.open('CitizenHome.html', '_self');
	}
</script>

<ol class="breadcrumb">
	<li><a href="CitizenHome.html"><spring:message
				code="menu.home" /></a></li>
	<li><spring:message code="" text="Payment" /></li>
</ol>

<div class="content">

	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="eip.payment.paymentDetails"
					text="Payment Details" />
			</h2>
		</div>

		<div class="widget-content padding">

			<div class="mand-label clearfix">
				<span><spring:message code="MandatoryMsg" /></span>
			</div>
			<div class="alert alert-danger alert-dissmissible error-div"
				id="error-div" style="display: none;"></div>
			<%-- <jsp:include page="/jsp/tiles/customValidationErrors.jsp" /> --%>



			<div class="alert alert-warning padding-15 text-center">
				<spring:message code="eip.payment.waringmsg" />
				<%-- 				<br>
				<spring:message code="eip.payment.mmsg" /> --%>
			</div>


			<form:form action="PaymentController.html" name="frmPayForm"
				id="creditNote" modelAttribute="command" class="form-horizontal">
				<div id="alo">

					<form:hidden path="authFlag" id="authFlag" />
					<form:hidden path="validForPayment" id="validForPayment" />
					<form:hidden path="paymentRequestDTO.txnid" id="txnid" />
					<form:hidden path="" id="otpTime" value="60" />
					<div class="form-group">
						<label class="col-sm-2 required-control" for=""><spring:message
								code="" text="Vendor Code" /></label>
						<div class="col-sm-4">
							<form:select id="vendorId" path="paymentRequestDTO.vendorId"
								onchange="showVendorData()" cssClass="form-control">
								<form:option value="0">
									<spring:message code="" text="select Vendor"></spring:message>
								</form:option>
								<c:forEach items="${command.vendorMasterDTOList}"
									var="vendorObj">
									<form:option value="${vendorObj.vendorId}">${vendorObj.vendorCode}</form:option>
								</c:forEach>
							</form:select>
						</div>
					</div>
					<div class="form-group vendor">
						<label class="col-sm-2 control-label " for=""><spring:message
								code="" text="Vendor Email ID" /></label>
						<div class="col-sm-4">
							<form:input path="emailId" id="payeemail2" class="form-control"
								readonly="true" />
						</div>


						<label class="col-sm-2 control-label " for=""><spring:message
								code="" text="Vendor Mobile No" /></label>
						<div class="col-sm-4">
							<form:input cssClass="mandClassColor hasNumber form-control"
								path="mobNo" maxlength="10" id="paymobile2" readonly="true" />
						</div>
					</div>

					<div class="form-group vendor">


						<label class="col-sm-2 control-label " for=""><spring:message
								code="" text="Vendor Name" /></label>
						<div class="col-sm-4">
							<form:input cssClass="mandClassColor hasNumber form-control"
								path="" id="vendorName" readonly="true" />
						</div>
						<label class="col-sm-2 control-label" for=""><spring:message
								code="eip.payment.payAmount" /></label>
						<div class="col-sm-4">
							<div class="input-group">
								<input type="text" class="form-control"
									value="${command.paymentRequestDTO.dueAmt}" disabled> <label
									class="input-group-addon"><i class="fa fa-inr"></i></label>
							</div>
						</div>
					</div>

					<c:if test="${!command.authFlag}">
						<div class="panel panel-default">
							<div class="panel-heading">
								<h4 class="panel-title">
									<spring:message code="" text="Acceptance" />
								</h4>
							</div>

							<div>
								<spring:message code=""
									text="1.If displayed mobile no. and email-id is incorrect, Kindly update" />
								</br>
								<spring:message code=""
									text="2.If displayed mobile no. and email-id is correct, Kindly accept and click on Generate OTP button" />

							</div>

							<div class="form-group">
								<div class="col-sm-1">
									<form:checkbox path="" id="disclaimer" value="Y"
										cssClass="pull-right margin-top-10 disclaimer" />
								</div>
								<label for="" class="col-sm-11 control-label" for=""><i
									class="text-red-1">*</i>&nbsp;&nbsp;&nbsp;&nbsp;I accept that
									displayed mobile No and Email-ID used by me.</label>

							</div>


							<div class="text-center otp">

								<div class="form-group">
									<label class="col-sm-2 control-label " for=""><spring:message
											code="" text="Email-ID OTP" /></label>
									<div class="col-sm-4">
										<form:input path="paymentRequestDTO.emailIdOTP" id="emailOTP"
											class="form-control mandClassColor hasNumber" maxlength="6" />
									</div>


									<label class="col-sm-2 control-label " for=""><spring:message
											code="" text="Mobile No OTP" /></label>
									<div class="col-sm-4">
										<form:input cssClass="mandClassColor hasNumber form-control"
											path="paymentRequestDTO.mobNoOTP" maxlength="6" id="mobNoOTP" />
									</div>
								</div>

								<p class="text-success" id="resendOtpbefore">
									<a href="javascript:void(0);" onclick="return false;"
										class="alert-dark"><spring:message
											code="eip.citizen.otp.resendOTP" /></a>&nbsp;<span
										class="timerId">After <span id="timer"></span></span>
								</p>

								<button type="button" class="btn btn-blue-2"
									onclick="generateOTP()" id="resendOtpafter">
									<spring:message code="" text="Generate OTP" />
								</button>
								<button type="button" class="btn btn-blue-2"
									onclick="verifyOTP()" id="verify">
									<spring:message code="" text="Verify OTP and Proceed" />
								</button>
								<%-- <input type="button" class="btn btn-danger"
									onclick="cancleTransaction()"
									value="<spring:message code="water.btn.cancel"/>" /> --%>
							</div>
						</div>
					</c:if>
					<c:if test="${command.authFlag}">

						<div class="form-group">
							<label class="col-sm-2 control-label " for=""><spring:message
									code="" text="Balance Amount" /></label>
							<div class="col-sm-4">
								<form:input path="balanceAmnt" id="balanceAmount"
									class="form-control mandClassColor hasNumber" maxlength="20"
									readonly="true" />
							</div>
						</div>

						<div class="form-group text-center padding-top-20">
							<c:if test="${command.validForPayment}">
								<button type="button" class="btn btn-blue-2"
									onclick="doPayment()" id="submitdiv">
									<spring:message code="" text="Pay" />
								</button>
							</c:if>
							<%-- <input type="button" class="btn btn-danger"
								onclick="cancleTransaction()"
								value="<spring:message code="water.btn.cancel"/>" /> --%>
						</div>
					</c:if>
					<div class="form-group text-center padding-top-20">

						<input type="button" class="btn btn-danger"
							onclick="cancleTransaction()"
							value="<spring:message code="water.btn.cancel"/>" />
					</div>
				</div>
			</form:form>
		</div>
	</div>
</div>
