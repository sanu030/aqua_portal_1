<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<script>
$( document ).ready(function()
{
	$("#mobileNumber").focus();
	jQuery('.hasMobileNo').keyup(function () 
	{ 
		this.value = this.value.replace(/[^0-9]/g,'');
		$(this).attr('maxlength','10');
	});
});

</script>
<script>
(function($){
  $(document).ready(function(){		
	if(getCookie("accessibility")=='Y')
		{
		$("#captchaL").hide()
		}
  });
})(jQuery);
</script>
<style>p{padding:0 !important;}</style>
<div class="row padding-40" id="CitizenService">
      <div class="col-lg-4 col-lg-offset-4 col-md-6 col-md-offset-3 col-sm-6 col-sm-offset-3">
        <div class="login-panel">
          <div class="widget margin-bottom-0">

  <div class="widget-header">
    <h2><strong><spring:message code="eip.citizen.resetPassword.validateMobile.FormHeader" text="Citizen Reset Password" /></strong></h2>
  </div>
   <spring:message code="feedback.Mobile" var="Mobile"/>
  <div class="widget-content padding">
    <div class="error-div alert alert-danger alert-dismissable" role="alert" style="display: none"></div>
   <jsp:include page="/jsp/tiles/validationerror.jsp" />
    <div id="basic-form">
       <form:form id="citizenValidateMobileForm" name="citizenValidateMobileForm" method="POST" role="form">
        <form:hidden path="otpTime" id="otpTime" value="${command.otpTime}"/>
        <div class="form-group">
<%--         <label><i class="fa fa-user"></i> <spring:message code="eip.citizen.forgotPassword.MobileNo" text="Mobile No."/></label>
 --%>       <!--  <input type="text" class="form-control"> -->
           <p class="float" id="mobileTextForKeyPress">
           		<label for="mobileNumber" class="hide">${Mobile}</label>
                <form:input id="mobileNumber" cssClass="form-control hasMobileNo" path="mobileNumber" onkeypress="return tryStepI(event)"  maxlength="11" Placeholder="${Mobile}" autocomplete="off"/>  
				
			</p>
        </div>
        
        <div class="form-group" id="captchaL">
					<div class=" margin-top-10" id="captchaLDiv">
						<c:set var="rand"><%=java.lang.Math.round(java.lang.Math.random() * 10000)%></c:set>
						<img id="cimg" src="CitizenResetPassword.html?captcha&id=${rand}"  alt="captcha value <%=request.getDateHeader("captcha3")%>"/>
						<a href="javascript:void(0)" onclick="doRefreshLoginCaptcha()" class="margin-left-20" tabindex="-1" aria-label="Refresh Captcha"><i
							class="fa fa-refresh fa-lg"><span class="hide">Refresh</span></i></a>
					</div>
					<div class="">
						<form:input path="captchaSessionLoginValue"
							cssClass="form-control margin-top-20" placeholder='${captchaP}'
							onkeypress="return tryStepI(event)" autocomplete="off" aria-label="Enter captcha"/>
					</div>
					
		</div>
        	
        	
		<div  id="checkOTPType" class="row">
		 <div class="col-lg-4 col-md-4 col-xs-6 col-lg-offset-2 col-md-offset-2"> <input type="button"  class="btn btn-success btn-block" onclick="validateFormStepI(this);" value="<spring:message code="eip.commons.submitBT" text="Submit"/>" /></div>
		 <div class="col-lg-4 col-md-4  col-xs-6"> <input type="reset"  class="btn btn-warning btn-block" value="<spring:message code="eip.commons.reset" />"   onclick="{$('.error-div').hide();}"> </div>
			
        </div> 
        
        </form:form>
    </div>
  </div>
</div>
</div>
</div>
</div>
