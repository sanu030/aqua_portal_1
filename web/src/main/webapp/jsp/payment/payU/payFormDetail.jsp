
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>



<%
	request.setCharacterEncoding("UTF-8");
	response.setContentType("text/html;charset=UTF-8");
%>


<script type="text/javascript">
	function cleardata() {
		$('#resetFlag').val('Y');
		$('#payename1').val('');
		$('#payename2').val('');
		$('#payeemail1').val('');
		$('#payeemail2').val('');
		$('#paymobile1').val('');
		$('#paymobile2').val('');
		$("select[name='cbBankid']").val("0");
		$('.error-div').hide();
	}


	function cancelTransaction(element){
		debugger;
		showLoader(true); //Performance Fix
		var actionParam	=	"cancelTransaction";
		var url	=	'PaymentController.html'+'?' + actionParam;
		var requestData = '';
		var response	=__doAjaxRequestForSave(url, 'post',requestData, false,'',element);
		showLoader(false);
		var transactionResponse	=	response["errMsg"];
		if(transactionResponse	==	'')
		{
			var errorList = [];
		   	errorList.push(getLocalMessage("Problem occurs while cancelling the transaction"));
		} else{
			window.location.href = "CitizenHome.html";
		}
		if (errorList.length > 0) {
			$("#error-div").html('');
			var errMsg = '<div class="closeme">	<img alt="Close" title="Close" align="right"  src="css/images/close.png" onclick="closeErrBox()" width="32"/></div>';
			errMsg += '<ul>';
			$.each(errorList, function(index) {
				errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;'
						+ errorList[index] + '</li>';
			});
			errMsg += '</ul>';
			$("#error-div").html(errMsg);
			$("#error-div").show();
			$('html,body').animate({
				scrollTop : 0
			}, 'slow');
			errorList = [];
			return false;
		}
	}
	
	function bankReset() {

		var bank = $('#hideBank').val();

		$('#cbBankid option[value="' + bank + '"]').prop('selected', true);

	}

	function closeErrBox() {
		$('.error-div').hide();
		$("#error-div").html('');
	}
	/* || $('#payename2').val() != ''|| $('#paymobile2').val() != ''|| $('#payeemail2').val() != '' */
	
	function showDisclaimer(){
	
		
		
		var errorList = [];
		
		if ($('#cbBankid').val() != '0' ) {
			$('#abc').hide();
			$('#abcd').show();
			$('#payButton1').prop('disabled', true);
			popup.focus();
		} else {
			
			var bankId = $('#cbBankid').val();
			
			
			if (bankId == '0'){
				errorList.push(getLocalMessage("Select Payment Gateway"));
			}
			
		}
	
		if (errorList.length > 0) {
			$("#error-div").html('');

			var errMsg = '<div class="closeme">	<img alt="Close" title="Close" align="right"  src="css/images/close.png" onclick="closeErrBox()" width="32"/></div>';
			errMsg += '<ul>';

			$.each(errorList, function(index) {
				errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;'
						+ errorList[index] + '</li>';
			});

			errMsg += '</ul>';
			$("#error-div").html(errMsg);
			$("#error-div").show();
			$('html,body').animate({
				scrollTop : 0
			}, 'slow');
			errorList = [];
			return false;
		}
		
		
		
	}
	function submitPayuForm() {
		
		var undertakingCheck= $("#disclaimer").is(':checked');
		if(undertakingCheck){
			
			var errorList = [];
			if ($('#cbBankid').val() != '0' ) {
				document.frmPayForm.submit();
				$('#payButton').prop('disabled', true);
				popup.focus();
			} else {
				
				
				
				var bankId = $('#cbBankid').val();
				/* var appName = $('#payename2').val();
				var mobno = $('#paymobile2').val();
				var email = $('#payeemail2').val(); */
				
				if (bankId == '0'){
					errorList.push(getLocalMessage("Select Payment Gateway"));
				}
				/* if (appName == "") {
					errorList
							.push(getLocalMessage("Applicant Name cannot be empty"));
				}

				if (mobno == "0" || mobno.length != 10) {
					errorList.push(getLocalMessage("Mobile No. cannot be empty"));
				}

				if (email != "") {
					var reg = /^([A-Za-z0-9_\-\.])+\@([A-Za-z0-9_\-\.])+\.([A-Za-z]{2,4})$/;

					if (reg.test(email) == false) {
						errorList
								.push(getLocalMessage("Enter valid email address"));

					}

				} else if (email == "" || email == undefined || email == "0"){
					errorList.push(getLocalMessage("Enter email address"));
				} */
			}
		}else{					
			$("#errorDiv").show();
			displayErrorsOnPage([ "Please select disclaimer checkbox." ]);
		}
		

	
		if (errorList.length > 0) {
			$("#error-div").html('');

			var errMsg = '<div class="closeme">	<img alt="Close" title="Close" align="right"  src="css/images/close.png" onclick="closeErrBox()" width="32"/></div>';
			errMsg += '<ul>';

			$.each(errorList, function(index) {
				errMsg += '<li><i class="fa fa-exclamation-circle"></i> &nbsp;'
						+ errorList[index] + '</li>';
			});

			errMsg += '</ul>';
			$("#error-div").html(errMsg);
			$("#error-div").show();
			$('html,body').animate({
				scrollTop : 0
			}, 'slow');
			errorList = [];
			return false;
		}
	}
</script>

<script type="text/javascript">
	$(document).ready(function() {
		function disableF5(e) {
			if ((e.which || e.keyCode) == 116)
				e.preventDefault();
		}
		;
		$(document).on("keydown", disableF5);
		$(".flipInX").hide();
		$('#abcd').hide();

	});
</script>
<style>
table {
  font-family: arial, sans-serif;
  border-collapse: collapse;
  width: 100%;
}

td {
  border: 1px solid #dddddd;
  text-align: left;
  padding: 8px;
}
a:link, a:visited {

  color: blue;

}
.ex1{

  margin-left: 300px;
}

.ex2{

  margin-left: 450px;
}

.ex3{

  margin-left: 100px;
  margin-right: 100px;
}

.ex4{

  margin-left: 125px;
  margin-right: 125px;
}
.ex5{

  margin-left: 155px;

}
.note{

font-size: 12px;
}

</style>

<style>
.font-label {
	font-style: italic;
	text-align: left;
	font-size: 12px;
	color: #F00;
	display: block;
}
</style>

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
			<jsp:include page="/jsp/tiles/customValidationErrors.jsp" /> 



			<div class="alert alert-warning padding-15 text-center">
				<spring:message code="eip.payment.waringmsg" />
<%-- 				<br>
				<spring:message code="eip.payment.mmsg" /> --%>
			</div>


			<form:form action="PaymentController.html?confirm" name="frmPayForm"
				id="frmPayForm" modelAttribute="command" class="form-horizontal">
<div id="abc">
				<div class="form-group">

					<label class="col-sm-2 control-label" for=""><spring:message
							code="eip.payment.payAmount" /></label>
					<div class="col-sm-4">
						<div class="input-group">
							<input type="text" class="form-control" value="${command.dueAmt}"
								disabled> <label class="input-group-addon"><i
								class="fa fa-inr"></i></label>
						</div>
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label " for=""><spring:message
							code="eip.payment.payeeName" text="Payee Name" /></label>
					<div class="col-sm-4">
					 
					<%--  <input type="text" class="form-control"  path="applicantName" id="payename2" value="${command.applicantName}" disabled> --%> 
					 
					   
                        <form:input cssClass="mandClassColor hasSpecialChara form-control"
							path="applicantName" id="payename2"
							value="${command.applicantName}" readonly="true"  />  
					</div>


					<label class="col-sm-2 control-label " for=""><spring:message
							code="eip.payment.mobileNo" text="Mobile No" /></label>
					<div class="col-sm-4">
					<%-- <input type="text" class="form-control"  path="mobNo" id="paymobile2" value="${command.mobNo}"  maxlength="10" disabled> --%> 
	                         <form:input cssClass="mandClassColor hasNumber form-control"
							path="mobNo" value="${command.mobNo}" maxlength="10"
							id="paymobile2" readonly="true"  />  
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label " for=""><spring:message
							code="eip.payment.email" text="Email ID" /></label>
					<div class="col-sm-4">
						<%--  <input type="text" class="form-control"  path="email" id="payeemail2" value="${command.email}"  disabled> --%> 
						 <form:input path="email" value="${command.email}" id="payeemail2"
							class="form-control" readonly="true" /> 
					</div>

					<label class="col-sm-2 control-label required-control" for=""><spring:message
							code="eip.payment.selectBankLable" text="Payment Gateway" /></label>
					<div class="col-sm-4">
						<form:select id="cbBankid" path="bankId"
							cssClass="mandClassColor cbBankid form-control"
							autocomplete="off">
							<form:option value="0">
								<spring:message code="eip.payment.selectBank"></spring:message>
							</form:option>
							<form:options items="${userSession.onlineBankList}" />
						</form:select>
						
					</div>
				
				</div>
				<div class="form-group">
				<div class="col-sm-8">
				</div>
				<div class="col-sm-4">
				<div class="note">
						* &nbsp;Note: "Above mentioned are just bank payment gateways using which citizen can opt for any bank of desired choice."
						</div>
				</div>
				</div>


				<c:if test="${'Y' eq command.chargeFlag}">

					<div class=" form-group">
						<label class="col-sm-2 control-label"><spring:message
								code="eip.payment.netBank" /></label>
						<div class="col-sm-4">
							<spring:message code="netBankingPayment" />
						</div>
						<label class="col-sm-2 control-label"><spring:message
								code="eip.payment.debitCard" /></label>
						<div class="col-sm-4">
							<spring:message code="debitCardpayment" />
						</div>
					</div>
					<div class=" form-group">
						<label class="col-sm-2 control-label"><spring:message
								code="eip.payment.creditCard" /></label>
						<div class="col-sm-4">
							<spring:message code="creditCardPayment" />
						</div>
					</div>


				</c:if>

				<br>
				<div class="text-center padding_top_10">
				<input type="button" class="btn btn-success"
						value="<spring:message code="eip.payment.payButton"  text="Pay"/>"
						onclick="showDisclaimer()" id="payButton1" />

				<%-- 	<input type="button" class="btn btn-success"
						value="<spring:message code="eip.payment.payButton"  text="Pay"/>"
						onclick="submitPayuForm()" id="payButton" /> --%>
						<%-- <input type="button"class="btn btn-warning" onclick="cleardata(this)" value="<spring:message code="eip.payment.resetButton"  text="Reset"/>" /> --%>
					<input type="button" class="btn btn-danger"
						onclick="cancelTransaction(this)"
						value="<spring:message code="eip.payment.cancelButton"  text="Cancel"/>" />
				</div>
				</div>
				
				<div id="abcd">
				
				<html>

<body>

	<div class="container-fluid dashboard-page">




		<div class="col-sm-12" id="nischay">

			<h3>Disclaimer</h3>
			<div class="widget">

				<div class="widget-content padding">





					<div class="col-sm-12">

						<form action="" method="get" class="form-horizontal" novalidate>
							<div class="panel-group accordion-toggle"
								id="accordion_single_collapse">
								<div class="panel panel-default">
									<div class="panel-heading margin-bottom-20">
										<h4 class="panel-title">Disclaimer</h4>
									</div>
									<div id="accordion1" class="panel-collapse collapse in">
										<div class="panel-body">

                                       
                                        
                                      
                                                
											<h2 class="ex1"><u><strong>Brihanmumbai Municipal Corporation (BMC)</strong></u></h2>
											 <p class="ex2"><strong>Online Payment Terms and Conditions </strong></p>
											 
											<p class="ex3">The following terms and conditions apply to all online payments made to Hydraulic Engineering (hereinafter HE) Department of Brihanmumbai Municipal Corporation (hereinafter BMC) by the citizens using the online payment facility. Citizens are requested to please read them carefully before making an online payment. By using the online payment facility you accept the following terms and conditions;
												
											</p>
											<div class="ex4">

                                            <p>
												1.&nbsp;&nbsp;&nbsp;&nbsp; HE Department of BMC is only providing a link to the payment gateway service provider or the bank which will <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; enable citizens to pay online for Municipal charges. 
											</p>
											
											<p>
												2.&nbsp;&nbsp;&nbsp;&nbsp;The list of payment options available are internet banking /debit card payment / credit card payment/ UPI from banks that are listed when selecting each of the above options.<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Apart from the fee chargeable to Government against each service, no other extra bank / payment gateway transaction charges will be applicable. In case of a failed transaction <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;the user shall have no right to claim the amount from BMC. The loss on this account shall not be borne by BMC. If any payment gateway service provider or bank <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;imposes any taxes or charges anything over and above Municipal service charges, the same shall be borne by the citizen; BMC shall be indemnified from any such claims. 
											</p>

											<p>
												3.&nbsp;&nbsp;&nbsp;&nbsp; The citizen agrees to indemnify and hold BMC harmless against all claims, losses, damages and actions that citizen may initiate in relation to the online payment gateway.<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Neither BMC nor any of its employees or offices shall be liable for any such losses or damage that may be suffered by the citizen as a result of such usage. 
											</p>
										    
											<p>
												4. &nbsp;&nbsp;&nbsp;&nbsp;The information and data that you provided during this transaction will only be used for the purpose of recording your payment. BMC will take all precautions to ensure that <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;the information is used for no other purpose and is not disclosed to any third party. 
											</p>
											
											<p>
												5.&nbsp;&nbsp;&nbsp;&nbsp; Your payment will take a minimum of two working days to reach the BMC account. You should take this into account if the receipt is not generated immediately. 
											</p>
											<p>
												6. &nbsp;&nbsp;&nbsp;&nbsp;All payment will be processed on the information that you provide. BMC will not accept any liability if you make a mistake while completing a form or for any other reason<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; outside of BMC's control. 
											</p>
											<p>
												7.&nbsp;&nbsp;&nbsp;&nbsp;Once payment has been confirmed online, you will be given a reference number. Please note reference number and quote in any queries about the payment.
											</p>
											<p>
												8.&nbsp;&nbsp;&nbsp;&nbsp;Success of online payment is subject to the risks involved in internet based transactions. Thus, even if the payment is processed successfully by the payment gateway provider,<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; such information may not reach BMC. In such cases, BMC will treat that payment transaction as a failure and no further processing will be done at BMC side. Such<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; payments will be initiated for refund / settlement subsequent to the reconciliation process from the Banks/Payment Gateway. Citizens therefore should make their payment well<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; before due date. It will be entirely the responsibility of the citizen, if the citizen has to make late fee payment due to failure of payment transaction done on or before the due<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; date.
											</p>
										    </div>
											
											
											<h2 class="ex5"><strong>Cancellation and Refund Policy </strong></h2>
											 
											 <div class="ex4">
											<p>
												1.&nbsp;&nbsp;&nbsp;&nbsp; The fees/charges once paid will not be refunded for applications/bills which are successfully submitted to BMC. 
											</p>
											
											<p>
												2. &nbsp;&nbsp;&nbsp;&nbsp;Cancellation of any type of Fees/Charges shall not be accepted by BMC. 
											</p>
											<p>
												3. &nbsp;&nbsp;&nbsp;&nbsp;For cases where the citizen has made a successful payment for any type of Fees/Charges more than once, then <strong>only excess/advance amount</strong> will be refunded <strong>if and only if <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;there is no outstanding dues as on date</strong> against the consumer Number (CCN) bill or any of its related CCN bill or against any application head charges.
											</p>
											<p>
												4. &nbsp;&nbsp;&nbsp;&nbsp;The excess/advance amount if any shall be automatically adjusted in the next bill of the consumer if no refund request is raised by the consumer.
											</p>
											<p>
												5. &nbsp;&nbsp;&nbsp;&nbsp;For any Refund requests, the citizen should first approach their concerned Ward office either in writing or by mailing with transaction details and bank statements of payments <br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;made more than once.
											</p>
											<p>
												6.&nbsp;&nbsp;&nbsp;&nbsp; The consumer should not raise both requests simultaneously i.e. a refund request with BMC as well as chargeback request from Bank/payment gateway. If done,<br>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; appropriate action will be taken against the consumer by BMC.
											</p>
											<p>
												7.&nbsp;&nbsp;&nbsp;&nbsp; Any loss on account of failed or cancelled transaction shall not be borne by BMC.
											</p>
											</div>
											
											<div class="form-group">
						                    <div class="col-sm-1">
								           <form:checkbox path="" id="disclaimer" value="Y" cssClass="pull-right margin-top-10" />
							                </div>
							          <label for="" class="col-sm-11 control-label" for=""><i class="text-red-1">*</i>&nbsp;&nbsp;&nbsp;&nbsp;I have read the Disclaimer document and understood the terms & conditions.</label>
							
						</div>
											<div class="text-center padding_top_10">
										    	<input type="button" class="btn btn-success"
						                          value="<spring:message code="eip.payment.payButton"  text="Pay"/>"
						                       onclick="submitPayuForm()" id="payButton" />
						                       </div>
										</div>
									</div>
								</div>

							</div>

						</form>
					</div>
				</div>

			</div>

		</div>
	</div>

</body>
</html>
				</div>
				
				</div>
			</form:form>
			
			
		</div>
	</div>

</div>

