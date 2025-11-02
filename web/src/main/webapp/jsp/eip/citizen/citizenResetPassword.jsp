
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
	$('.form-control').bind("cut copy paste",function(e) {
	    e.preventDefault();
	});
	$(function(e) {
		$("#newPassword").focus();
	});
</script>
<div class="row padding-40" id="CitizenService">
	<div class="col-lg-4 col-lg-offset-4 col-md-6 col-md-offset-3 col-sm-6 col-sm-offset-3">
		<div class="login-panel">
			<div class="widget margin-bottom-0">
				<div class="widget margin-bottom-0">

					<div class="widget-header">
						<h2 class="login-heading">
							<spring:message code="eip.citizen.set.FormHeader" />
						</h2>
					</div>
					<div class="widget-content padding">
						<div class="error-div alert alert-danger alert-dismissable" style="display: none;"></div>

						<form:form id="resetPasswordForm" name="resetPasswordForm"
							method="POST" action="CitizenResetPassword.html" autocomplete="off">

							<div class="form-group">
								<label for="newPassword"><spring:message
										text="Enter New Password" code="eip.commons.enter.newPassword" /></label>
								<p class="float" id="">
									<form:password id="newPassword" path="newPassword"
										onkeypress="return tryStepIII(event)" maxlength="15"
										cssClass="form-control" tabindex="1" placeholder="Enter New Password"/>
								</p>
							</div>

							<div class="form-group">
								<label for="reEnteredPassword"><spring:message
										text="Re-Enter Password"
										code="eip.commons.re-enter.newPassword" /></label>
								<p class="float" id="">
									<input type="password" onkeypress="return tryStepIII(event)"
										name="reEnteredPassword" id="reEnteredPassword"
										class="form-control" maxlength="15" placeholder="Re-Enter New Password"/>
									<form:hidden path="mobileNumber" />
								</p>
							</div>
							<label for=""><spring:message
										text=""
										code="eip.commons.re-enter.instruction.passward" /></label>
							<div class="clear"></div>
							<div class="row">
								<div class="col-lg-6">
									<input type="button" onclick="getCitizenResetPassStepIV();"
										value="<spring:message text="Submit" code="eip.commons.submitBT"/>"
										class="btn btn-success btn-block" />
								</div>
								
								<div class="col-lg-6">
									<input type="reset" onclick="{$('.error-div').html('');}"
										value="<spring:message text="Submit" code="eip.commons.resetBT"/>"
										class="btn btn-warning btn-block">
								</div>
							</div>

						</form:form>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>


