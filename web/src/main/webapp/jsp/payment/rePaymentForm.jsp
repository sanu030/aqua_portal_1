<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<script type="text/javascript">

function saveForm(element)
{
	debugger;
	var succMsg = getLocalMessage('eip.citizen.repayment.msg');

	if($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'Y')
	
		return saveOrUpdateForm(element,succMsg,'CitizenHome.html','redirectToPay');
	else
		return saveOrUpdateForm(element,succMsg,'RePaymentForm.html?PrintReport','saveform');
}
</script>

<ol class="breadcrumb">
      <li><a href="CitizenHome.html"><i class="fa fa-home"></i> Home</a></li>
      <li>Payment Of Failed Transactions</li>
    </ol>
    
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2 class="login-heading"><spring:message code="" text="Repayment Of Failed Transaction"/></h2>
		</div>
	<!-- 	<div class="error-div"></div> -->
		<div class="widget-content padding">
		   <form:form method="POST" action="RePaymentForm.html" name="frmRePaymentForm" id="frmRePaymentForm" class="form-horizontal">
		    <div class="error-div">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
			</div>
				<%-- <div class="mand-label clearfix">
					<span>Field with <i class="text-red-1">*</i> is mandatory<br>
					<spring:message code="EmailIdAndMobileNoLogin" text="NoteToUser" /></span>
				</div> --%>
				
				<div class="accordion-toggle"><spring:message code=""  text="Applicant Information"/></div> 
				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message
							code="" text="Service Name"/></label>
					<div class="col-sm-4">
						${command.dto.serviceName}
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message
							code="" text="Reference Id"/></label>
					<div class="col-sm-4">
						${command.dto.refId}
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message
							code="eip.citizen.reg.firstName" /></label>
					<div class="col-sm-4">
						${command.dto.payeeName}
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message
							code="eip.payment.mobileNo" /></label>
					<div class="col-sm-4">
						 ${command.dto.phoneNo}
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message
							code="eip.payment.email" /></label>
					<div class="col-sm-4">
						${command.dto.email}
					</div>
				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message
							code="" text="Amount" /></label>
					<div class="col-sm-4">
						${command.dto.amount}
					</div>
				</div>
				<div class="accordion-toggle"><spring:message code=""  text="Payment Selection"/></div> 
					<div id="onlineOffline">
								<jsp:include page="/jsp/payment/onlineOfflinePay.jsp" />
					</div>
				<div class="text-center">
					<input type="button" class="btn btn-success" onclick="return saveForm(this);" value="<spring:message code="citizen.editProfile.submit" text="Submit" />" />
					<apptags:backButton url="CitizenHome.html"></apptags:backButton>
				</div>
				
			</form:form>
		</div>
	</div>
	</div>




















<%-- 


<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%
	response.setContentType("text/html; charset=utf-8");
%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<script type="text/javascript">

function saveForm(element)
{
	var succMsg = getLocalMessage('eip.citizen.repayment.msg');

	if($("input:radio[name='entity.onlineOfflineCheck']").filter(":checked").val() == 'Y')
	
		return saveOrUpdateForm(element,succMsg,'RePaymentForm.html?redirectToPay','saveform');
	else
		return saveOrUpdateForm(element,succMsg,'RePaymentForm.html?PrintReport','saveform');
}
</script>
<div class="form-div">
		<div id="heading_wrapper">
		
			<div id="heading_bredcrum">
				<ul class="breadcrumbs">
					<li><a href="CitizenHome.html"><spring:message
								code="menu.home" /></a></li>
								<li class="active"><spring:message
								code="" text="Payment Of Failed Transactions"/></li>
								</ul>
								</div>
								</div>
	<h1><spring:message code="" text="Repayment Of Failed Transaction"/></h1>
		<div class="clearfix" id="home_content">
			<div class="col-xs-12">
				<div class="row">

					<div class="form-div">
			
				<div id="content">
		
		
		
	
		<form:form method="POST" action="RePaymentForm.html" name="frmRePaymentForm" id="frmRePaymentForm" class="form-horizontal">
		
		 <jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div class="regheader"><spring:message code=""  text="Applicant Information"/></div> 
		 <fieldset>
		<div class="form-elements">
					<label for=""><spring:message code="" text="Service Nae" />:</label> 
					${command.dto.serviceName}
				</div>
				<br>
			<div class="form-elements">
				
					<label for=""><spring:message code="eip.citizen.repayment.applicationid" />:</label> 
					${command.dto.refId}
				</div>
				<br>
					<div class="form-elements">
					<label for=""><spring:message code="eip.citizen.reg.firstName" />:</label> 
					${command.dto.payeeName}
				</div>
			
			<br>
			<div class="form-elements">
				
					<label for=""><spring:message code="eip.payment.mobileNo" />:</label> 
					${command.dto.phoneNo}
				</div>
				<br>
				<div class="form-elements">
					<label for=""><spring:message code="eip.payment.email" />:</label> 
					${command.dto.email}
				</div>
		
			<br>
			<div class="form-elements">
					<label for=""><spring:message code="" text="Amount" />:</label> 
					${command.dto.amount}
				</div>
				
			<div class="form-elements">
				
					<label for=""><spring:message code="eip.stp.orderno.challan.repayment" />:</label>
					${command.entity.orderNo}
				</div>
			
		</fieldset> 
		<br> --%>
			
			
					<%-- 	<fieldset >
						<div class="regheader">
						<spring:message code="" text="Payment Selection"/>
					</div>
							<div id="onlineOffline">
								<jsp:include page="/jsp/payment/onlineOfflinePay.jsp" />
							</div>
						</fieldset> --%>
			<%-- 			
				<div class="btn-fld margin_top_10 clear">
							<input type="submit" class="css_btn" onclick="return saveForm(this);" value="<spring:message code="tp.save" />" />
						
							<apptags:backButton url="CitizenHome.html"></apptags:backButton>
				</div>
			 --%>
 	<%-- </form:form>   
	</div>       
	</div>
	</div>
	</div>
</div>
</div>
 --%>