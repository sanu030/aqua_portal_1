<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<script type="text/javascript" src="js/eip/citizen/citizenForgotPasswordProcess.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<ol class="breadcrumb">
      <li><a href="CitizenHome.html"><i class="fa fa-home"></i> Home</a></li>
      <li>User Profile</li>
    </ol>
    
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2 class="login-heading">User Profile</h2>
		</div>
	<!-- 	<div class="error-div"></div> -->
		<div class="widget-content padding">
		    <form:form action="CitizenHome.html" class="form-horizontal" id="citizenEditPage" name="citizenEditPage">
		    <div class="error-div">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
			</div>
				<div class="mand-label clearfix">
					<span>Field with <i class="text-red-1">*</i> is mandatory<br>
					<spring:message code="EmailIdAndMobileNoLogin" text="NoteToUser" /></span>
				</div>
				
				<spring:message code='eip.select.gender' var="genderSel" />
				<spring:message code="eip.select.title" var="titleSel" />
				<spring:message code='eip.captcha.placeholder' var="captchaP" />

				<div class="form-group">
              		<label class="col-sm-2 control-label required-control"><spring:message code="eip.citizen.reg.title" text="Title " /></label>						
              		<c:set var="baseLookupCode" value="TTL" />
							<apptags:lookupField
							items="${command.getLevelData(baseLookupCode)}"
							path="currentEmpForEditProfile.title" cssClass="form-control"
							selectOptionLabelCode="${titleSel}" hasId="true"
							isMandatory="true" />

					<label class="col-sm-2 control-label required-control"><spring:message code="eip.citizen.reg.firstName" /></label>
					<div class="col-sm-4">
						<form:input path="currentEmpForEditProfile.empname" maxlength="50"
							cssClass="form-control hasSpecialChara" />

					</div>
				</div>
            	<div class="form-group">
					<label class="col-sm-2 control-label"><spring:message code="eip.citizen.reg.MiddleName" /></label>
					<div class="col-sm-4">
						<form:input path="currentEmpForEditProfile.empMName"
							maxlength="50" cssClass="form-control hasSpecialChara" />
					</div>
					<label class="col-sm-2 control-label required-control"><spring:message code="eip.citizen.reg.LastName" /></label>
					<div class="col-sm-4">
						<form:input path="currentEmpForEditProfile.empLName"
							maxlength="50" cssClass="form-control hasSpecialChara" />
					</div>
				</div>
				
				<div class="form-group">
					<label class="col-sm-2 control-label required-control"><spring:message code="eip.citizen.reg.Gender" text="Gender" /></label>
						<c:set var="baseLookupCode" value="GEN" />
						<apptags:lookupField
							items="${command.getLevelData(baseLookupCode)}"
							path="currentEmpForEditProfile.empGender" cssClass="form-control"
							hasId="true" selectOptionLabelCode="${genderSel}" showAll="false"
							isMandatory="true" />

					<label class="col-sm-2 control-label"><spring:message code="eip.citizen.reg.dateOfBirth" text="Date Of Birth" /></label>
					<div class="col-sm-4">
						<apptags:dateField fieldclass="lessthancurrdate"
							datePath="currentEmpForEditProfile.empdob"
							cssClass="datepicker form-control" />

					</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label" for="newCitizen.empemail"> 
							<spring:message code="eip.citizen.reg.emailAddress" /> 
						</label>
						<div class="col-sm-4">
							<form:input path="currentEmpForEditProfile.empemail" maxlength="50" cssClass="form-control" />
							<a href="javascript:void(0);" onclick="changeCitizenEmailId('Nonregister');">(<spring:message code="eip.mail.change" />)</a>
						</div>
						<label class="col-sm-2 control-label required-control" for="newCitizen.empmobno"><spring:message code="eip.citizen.reg.mobileNo" /></label>
						<div class="col-sm-4">
							<form:input path="currentEmpForEditProfile.empmobno" maxlength="10" cssClass="form-control hasMobileNo " readonly="true"/>
							<a href="javascript:void(0);" onclick="getCitizenForgotPassStep1('Nonregister');">(<spring:message code="eip.mobile.change" />)</a>
						</div>
					</div>
					<div class="form-group">
						<label class="col-sm-2 control-label required-control" for="newCitizen.empAddress"> 
							<spring:message code="eip.citizen.reg.address1" text="Parmananet Address" />
							<spring:message code="eip.citizen.reg.add2" />
						</label>
						<div class="col-sm-4">
							<form:textarea path="currentEmpForEditProfile.empAddress"
							maxlength="150" rows="2" cssClass="form-control" />
						</div>
						<label class="col-sm-2 control-label required-control" for="newCitizen.empAddress1">
							<spring:message code="eip.citizen.reg.add1" />
						</label>
						<div class="col-sm-4">
							<form:textarea path="currentEmpForEditProfile.empAddress1"
							maxlength="150" rows="2" cssClass="form-control" />
						</div>
					</div>

					<div class="form-group" id="pincode">
						<label class="col-sm-2 control-label required-control">
							<spring:message code="eip.citizen.reg.pincode" />
						</label>
						<div class="col-sm-4">
							<form:input path="currentEmpForEditProfile.pincode" cssClass="hasPincode form-control" />
						</div>
					</div>
					
				<div class="text-center">
					<input type="button" class="btn btn-success" onclick="return saveForm('','','CitizenHome.html','');" value="<spring:message code="citizen.editProfile.submit" text="Submit" />" />
					<input type="reset" class="btn btn-warning" value="<spring:message code="citizen.editProfile.reset" text="Reset" />" />
					<apptags:backButton url="CitizenHome.html"></apptags:backButton>
				</div>
				
			</form:form>
		</div>
	</div>
	</div>
<script type="text/javascript">
jQuery('.hasPincode').keyup(function () { 
    this.value = this.value.replace(/[^0-9]/g,'');
    $(this).attr('maxlength','6');
});
	$(document).ready(function() {
		setInterval(maxSizeDate, 500);
		$('.datepicker').datepicker({
			dateFormat: 'dd/mm/yy',	
			changeMonth: true,
			changeYear: true,
			maxDate: 0
		});
		
		
	});

	function maxSizeDate() {
		var lastchar = $("input[name='currentEmpForEditProfile.empdob']").val()
				.substring(0, 10);
		$("input[name='currentEmpForEditProfile.empdob']").val(lastchar);
	}

	

	function changeCitizenEmailId() {
		openPopup('CitizenHome.html?viewEmialId');

	}
</script>