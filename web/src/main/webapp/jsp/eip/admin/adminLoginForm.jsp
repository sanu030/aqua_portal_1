<%
	response.setContentType("text/html; charset=utf-8");
%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%> 

<script type="text/javascript" src="js/eip/admin/adminLoginForm.js"></script>
<script type="text/javascript" src="js/eip/admin/adminRegistrationForm.js"></script>
<script type="text/javascript" src="js/eip/citizen/adminResetPasswordProcess.js"></script>
<script async src="//bmcapmdgsvr1-2.mcgm.gov.in/nv/netvision/nv_bootstrap.js" type="text/javascript"> </script>
<script type="text/javascript">
$('.form-control').bind("cut copy paste",function(e) {
    e.preventDefault();
});
function dispose() {
	$('.dialog').html('');
	$('.dialog').hide();
	disposeModalBox();
}


$(document).ready(function() 
{
	 setTimeout( function() { $( '#emploginname' ).focus() }, 500 );
	 $(document).keyup(function(e) 
	 {
	    	
     });
	    
});
</script>
<script>
(function($){
  $(document).ready(function(){		
	if(getCookie("accessibility")=='Y'|| localStorage.getItem("accessibilitylocal") =='Y')
		{
		$("#captchaL").hide()
		}
  });
})(jQuery);
</script>

<div class="row padding-40">	
<div class="col-md-4 col-md-offset-4">
        <div class="login-panel">
          <div class="widget margin-bottom-0">
	<div class="widget-header">
		<h2><spring:message code="eip.admin.login.FormHeader.IPRD"/></h2>
	</div>
	<div class="widget-content padding">
	<div id="basic-form">
	<div class="error-div alert alert-danger alert-dismissable" role="alert" style="display: none"></div>

	<form:form id="adminLoginForm" name="adminLoginForm" method="POST" action="AdminLogin.html" autocomplete="off">
	<input type="hidden" id ="unqKyId" value ="${userSession.getCurrent().getUniqueKeyId()}">
	<spring:message code='eip.captcha.placeholder' var="captchaP" />
	<spring:message code='eip.email.mobile.placeholer' var="mobileP" />
	<spring:message code="eip.password.placeholer" var="passP" />
	<div class="form-group">
<%-- 				<label for="emploginname"><i class="fa fa-user"></i> <spring:message code="eip.admin.login.loginName"/></label>
 --%>				
					<input type="text" id="emploginname" class="form-control mandClassColor" onkeypress="return tryLogin(event)" name="adminEmployee.emploginname" onkeypress="return tryLogin(event)" maxlength="50" autocomplete="off" readonly onfocus="this.removeAttribute('readonly');"  placeholder="${mobileP}"/>
		 </div>
	
			<div class="form-group">
				<%-- <label for="adminEmployee.emppassword">	<i class="fa fa-lock"></i>
				<spring:message code="eip.admin.login.password"/></label> --%>
				<input type="password"  id="adminEmployee.emppassword" class="form-control mandClassColor" name="adminEmployee.emppassword" onkeypress="return tryLogin(event)" maxlength="50" autocomplete="off" readonly onfocus="this.removeAttribute('readonly');" placeholder='${passP}'/>
		 </div>
	
	<div class="form-group" id="captchaL">
					<div class=" margin-top-10" id="captchaLDiv">
						<c:set var="rand"><%=java.lang.Math.round(java.lang.Math.random() * 10000)%></c:set>
						<img id="cimg" src="AdminRegistration.html?captcha&id=${rand}"  alt="captcha value <%=request.getDateHeader("captcha3")%>"/>
						<a href="#" onclick="doRefreshLoginCaptcha()" class="margin-left-20" tabindex="-1"><i
							class="fa fa-refresh fa-lg"><span class="hide">Refresh</span></i></a>
					</div>
					<div class="">
					<label for="captchaSessionLoginValue" class="hide">captchaP</label>
						<form:input path="captchaSessionLoginValue"
							cssClass="form-control margin-top-20" placeholder='${captchaP}'
							onkeypress="return tryLogin(event)" autocomplete="off" />
					</div>
				</div>
				<div class="clear"></div>
					
	
	<div class="row margin-top-10">
		<div class="col-lg-4 col-lg-offset-2">
			<input type="button" class="btn btn-success btn-block" onclick="doAdminLogin(this);" value="<spring:message code="eip.commons.submitBT"/>" />
		</div>
		<div class="col-lg-4">	    
		<input type="reset" class="btn btn-warning btn-block" value="<spring:message code="eip.commons.resetBT"/>" onclick="{$('.error-div').hide();}"> 		
		</div> 
	</div>
	
	
	<div class="text-center margin-top-10">
			<a href="javascript:void(0);" onclick="getAdminForgotPassStep1()"  class="text-large text-success"><spring:message code="eip.admin.login.forgotPassword"/></a> |
			<a href="javascript:void(0);" onclick="getAdminResetPassStepI();" class="text-large text-danger"><spring:message code="eip.admin.login.ResetPassword" /></a>
	</div>
</form:form>

</div>
</div>
</div>
</div>
</div>
</div>

