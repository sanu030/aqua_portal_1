
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%
	request.setCharacterEncoding("UTF-8");
	response.setContentType("text/html;charset=UTF-8");
%>
<style>
span#typePrompt { display: none;font-size: 0.9em; margin-left: 5px; color: #a0a0a2; }
.lessthancurrdate:hover + span#typePrompt { display: inline; }
.lessthancurrdate:focus + span#typePrompt { display: inline; }
.lessthancurrdate{margin-bottom:0px !important;}
.margin-bottom-20{margin-bottom:20px;}

</style>
<script>

$(document).ready(function() {
			$('#resettButon').on('click',function() {
								$('#citizenRegistrationForm').find('input:text, input:password, select, textarea').val('');
								$('#isAcceptance').prop('checked', false);
								$('#isCorrespondence1').prop('checked', true);
								$('.error-div').hide();
			})
		});
		
	$('.form-control').bind("cut copy paste",function(e) {
	    e.preventDefault();
	});
	jQuery('.hasCharacter').keyup(function() {
		this.value = this.value.replace(/[^a-z A-Z]/g, '');

	});

	function dispose() {

		$('.dialog').html('');
		$('.dialog').hide();
		disposeModalBox();
	}

	$(document).ready(function() {

		$("#isCorrespondence1").prop("checked", true);

		if ($("#isCorrespondence1").val() == "Y") {
			$("#idCAD").hide();
			$("#idCAD2").hide();
			$("#pincode").hide();
		}

		$("#title").val($("#title option[code='O']").val());
		$("#empGender").val($("#empGender option[code='O']").val());

		$("#resettButon").click(function() {
			$('.error-div').html("");

			$('#title').val(0);
			$("#empGender").get(0).selectedIndex = 0;
			$("input[type=text], textarea").val("");
			$(".defaultRadio").attr('checked', true);
			$("#idCAD").hide();
			$("#idCAD2").hide();

		});

		$("input[name='entity.empdob']").change(function(e) {

			this.focus();

		});

		$('.lessthancurrdate').datepicker({
			dateFormat : 'dd/mm/yy',
			changeMonth : true,
			changeYear : true,
			maxDate : '-0d',
			yearRange : "-100:-0"
		});

		jQuery('.hasPincode').keyup(function() {
			this.value = this.value.replace(/[^0-9]/g, '');
			$(this).attr('maxlength', '6');
		});
		jQuery('.hasMobileNo').keyup(function() {
			this.value = this.value.replace(/[^0-9]/g, '');
			$(this).attr('maxlength', '10');
		});

		$("#isCorrespondence1").click(function() {
			if ($(this).is(':checked')) {

				$("#idCAD").hide();
				$("#idCAD2").hide();
				$("#pincode").hide();
			}
		});
		$("#isCorrespondence2").click(function() {
			if ($(this).is(':checked')) {

				$("#idCAD").show();
				$("#idCAD2").show();
				$("#pincode").show();

			}
		});

		$(".datecheker").change(function(e) {
			
			debugger;
			/* var valueAfterData=$(this).val(); */
		
				var errorList = [];
				
				var empDOB = document.getElementById('newCitizen.empdob').value;
				if (document.getElementById('newCitizen.empdob').value == "") {
					errorList.push(getLocalMessage("citizen.login.reg.dob.error"));
					
				} else {
					if (!empDOB
							.match(/^(0[1-9]|[12][0-9]|3[01])[\- \/.](?:(0[1-9]|1[012])[\- \/.](19|20)[0-9]{2})$/)) {
						errorList.push(getLocalMessage("citizen.login.reg.dob.error2"));
						
					} else

					{
						var datePat = /^(\d{1,2})(\/|-)(\d{1,2})\2(\d{4})$/;
						var matchArray = empDOB.match(datePat);
						month = matchArray[3]; // parse date into variables
						day = matchArray[1];
						year = matchArray[4];

						if (month < 1 || month > 12) { // check month range
							errorList.push(getLocalMessage("citizen.login.reg.dob.error1"));
						}

						if (day < 1 || day > 31) {
							errorList.push(getLocalMessage("citizen.login.reg.dob.error1"));
						}

						if ((month == 4 || month == 6 || month == 9 || month == 11)
								&& day == 31) {
							errorList.push(getLocalMessage("citizen.login.reg.dob.error1"));
						}

						if (month == 2) { // check for february 29th
							var isleap = (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0));
							if (day > 29 || (day == 29 && !isleap)) {
								errorList
										.push(getLocalMessage("citizen.login.reg.dob.error1"));
							}
						}

						var today = new Date();
						var curr_date = today.getDate();
						var curr_month = today.getMonth() + 1;
						var curr_year = today.getFullYear();

						var pieces = empDOB.split('/');
						var birth_date = pieces[0];
						var birth_month = pieces[1];
						var birth_year = pieces[2];

						if (curr_date < birth_date)
							curr_month = curr_month - 1;
						if (curr_month < birth_month)
							curr_year = curr_year - 1;
						curr_year = curr_year - birth_year;
						if (curr_year <= 0)
							errorList.push(getLocalMessage("citizen.login.reg.dob.error1"));
						else if (curr_year < 18)
							errorList.push(getLocalMessage("citizen.login.reg.dob.error3"));
						
					}

				}
				if (errorList.length > 0) {
					
					displayErrorsOnPage(errorList);
					

				}
		});
		
	});

	function privacyNotAvailabel() {
		var msg = getLocalMessage("eip.citizen.policy.not.avail");
		showErrormsgboxTitle(msg);
	}
	
	
	
	
</script>
<div class="row padding-40" id="CitizenService">
      <div class="col-lg-4 col-lg-offset-4 col-md-6 col-md-offset-3 col-sm-6 col-sm-offset-3">
        <div class="login-panel">
          <div class="widget margin-bottom-0">
	<div class="widget-header">
		<h2 class="login-heading">
			<strong><spring:message code="eip.citizen.reg.FormHeader" /></strong>
		</h2>

	</div>


	<div class="widget-content padding">
		
		<div class="error-div alert alert-danger alert-dismissable"
			role="alert" style="display: none"></div>

		<div id="basic-form">
			<form:form id="citizenRegistrationForm"
				name="citizenRegistrationForm" method="POST"
				action="CitizenRegistration.html" class="registration" autocomplete="off">


				<spring:message code='eip.select.gender' var="genderSel" />
				<spring:message code="eip.select.title" var="titleSel" />
				<spring:message code='eip.captcha.placeholder' var="captchaP" />
				
				<spring:message code='eip.citizen.reg.firstName' var="firstName" />
				<spring:message code='eip.citizen.reg.MiddleName' var="middleName" />
				<spring:message code='eip.citizen.reg.LastName' var="lastName" />
				

				<div class="row ">
					<div class=" margin-top-5">
						<div class="col-lg-3 padding-right-0 ">
						<form:select path="newCitizen.title" class="form-control" aria-label="title">
							<c:set var="baseLookupCode" value="TTL" />
							<form:option value=""><spring:message code="eip.admin.reg.Title" text="Title" /></form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}"
								var="lookUp">
								<form:option value="${lookUp.lookUpId}"
									code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
						</div>
						
						<div class="col-lg-3 padding-right-0 padding-left-0">
						<form:input path="newCitizen.empname" maxlength="50"
							cssClass="form-control" placeholder="${firstName}" aria-label="First name" autocomplete="off"/>
						</div>
						<div class="col-lg-3 padding-right-0 padding-left-0">
						<form:input path="newCitizen.empMName" maxlength="50"
							cssClass="form-control hasSpecialChara" placeholder="${middleName}" aria-label="Middle name" autocomplete="off"/>
						</div>
						<div class="col-lg-3 padding-left-0 ">
						<form:input path="newCitizen.empLName" maxlength="50"
							cssClass="form-control hasSpecialChara" placeholder="${lastName}" aria-label="Last name" autocomplete="off"/>
						</div>
					</div>
					</div>

				
				
				<div class="row ">
					<div class=" margin-top-5">
					 <div class="col-sm-12">
						<label for="newCitizen.empGender"> <spring:message
								code="eip.citizen.reg.Gender" text="Gender" /><span
							class="mand">*</span>
						</label></div> 
						<div class="col-sm-12">
						<form:select path="newCitizen.empGender" id="empGender"
							class="form-control" aria-label="Gender">
							<c:set var="baseLookupCode" value="GEN" />
							<form:option value=""><spring:message code="eip.citizen.reg.Gender" text="Gender" /></form:option>
							<c:forEach items="${command.getLevelData(baseLookupCode)}"
								var="lookUp">
								<form:option value="${lookUp.lookUpId}"
									code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
							</c:forEach>
						</form:select>
						</div>
					</div>
					<div class="margin-top-5 ">
					<div class="col-sm-12">
						<label for="newCitizen.empdob"> <spring:message
								code="eip.citizen.reg.dateOfBirth" text="Date Of Birth" /><span
							class="mand">*</span>
						</label>
						</div> 
						<div class="col-sm-12 margin-bottom-20">
						<apptags:dateField fieldclass="lessthancurrdate"
							datePath="newCitizen.empdob" cssClass="form-control datecheker" ></apptags:dateField>
							<span id="typePrompt"><spring:message
								code="eip.citizen.reg.dateOfBirth" text="Date Of Birth" /></span>
						</div>

					</div>
					</div>
				<div class="row ">	
					<div class=" margin-top-5">
					 <div class="col-sm-12">
						<label for="newCitizen.empemail"> <spring:message
								code="eip.citizen.reg.emailAddress" /><span
							class="mand">*</span>
						</label>
						</div> 
						<div class="col-sm-12">
						<form:input path="newCitizen.empemail" maxlength="50" aria-label="Email id"
							cssClass="form-control" placeholder="example@gmail.com" autocomplete="off"/>
						</div>
					</div>
					<div class=" margin-top-5">
					 <div class="col-sm-12">
						<label for="newCitizen.empmobno"><spring:message
								code="eip.citizen.reg.mobileNo" /><span class="mand">*</span></label></div> 
								<div class="col-sm-12">
						<form:input path="newCitizen.empmobno" maxlength="10" aria-label="Mobile number"
							cssClass="form-control hasMobileNo " placeholder="8888888888" autocomplete="off"/>
						</div>
					</div>
				</div>
				<%-- <div class="row ">

					<div class="col-sm-6 margin-top-5">
						<label for="newCitizen.empAddress"> <spring:message
								code="eip.citizen.reg.address1" text="Parmananet Address" />
							<spring:message code="eip.citizen.reg.add2" /><span class="mand">*</span></label>



						<form:textarea path="newCitizen.empAddress" maxlength="150"
							rows="2" cssClass="form-control" />

					</div>

					<div class="col-sm-6 margin-top-5">
						<label for="newCitizen.empAddress1"><spring:message
								code="eip.citizen.reg.add1" /></label>
						<form:textarea path="newCitizen.empAddress1" maxlength="150"
							rows="2" cssClass="form-control" />
					</div>
					</div> --%>
					<%-- <div class="row ">

					<div class="col-sm-6 margin-top-5">
						<label for="newCitizen.pincode"> <spring:message
								code="eip.citizen.reg.pincode" /> <span class="mand">*</span>
						</label>

						<form:input path="newCitizen.pincode"
							cssClass="hasPincode form-control" isDisabled="false" rows="2" />

					</div>
				


			
					<div class="col-sm-6 margin-top-5">
						<label><spring:message code="eip.citizen.selectAdd" /></label>

					<form:radiobutton path="isCorrespondence" value="Y"
						id="isCorrespondence1" />
					&nbsp;
					<spring:message code="eip.citizen.yes" />
					&nbsp; &nbsp;
					<form:radiobutton path="isCorrespondence" value="N"
						id="isCorrespondence2" />
					&nbsp;&nbsp;
					<spring:message code="eip.citizen.no" />
					</div>
				</div> --%>


<%-- 
				<div class="row " id="idCAD">
					<div class="col-sm-6 margin-top-5">
						<label> <spring:message code="eip.citizen.reg.address2" />
							<span class="mand">*</span>:
						</label>

						<form:textarea path="newCitizen.empCorAddress1" maxlength="150"
							rows="2" cssClass="form-control" />

					</div>
					<div class="col-sm-6 margin-top-5">
						<label for="newCitizen.empAddress1"><spring:message
								code="eip.citizen.reg.add1" /></label>
						<form:textarea path="newCitizen.empCorAddress2" maxlength="150"
							rows="2" cssClass="form-control" />
					</div>

					
				</div> --%>
				<%-- <div class="row " id="idCAD2">
				<div class="col-sm-6 margin-top-5" id="pincode">

						<label><spring:message code="eip.citizen.pinCode" /><span
							class="mand">*</span></label>


						<form:input path="newCitizen.corPincode"
							cssClass="hasPincode form-control" />


					</div>
					</div> --%>

				<div class="row ">
				<div class="col-lg-12">
						<div id="captchaDiv" class=" margin-top-10">
							
								<c:set var="rand"><%=java.lang.Math.round(java.lang.Math.random() * 10000)%></c:set>
								<img id="simg" alt="Captcha content" src="CitizenRegistration.html?captcha&id=${rand}" aria-label="Captcha"/>
								<a href="javascript:void(0);" onclick="doRefreshCaptcha()" class="margin-left-20" aria-label="Refresh Captcha"><i
									class="fa fa-refresh fa-lg"></i></a>
							
							<div class="">
								<form:input path="captchaSessionValue" cssClass="form-control margin-top-20"
									placeholder="${captchaP}" aria-label="Enter captcha" autocomplete="off"/>
							</div>
						</div>
					</div>
				</div>
				<div class="clear"></div>
				<div class="row ">
				<div class="col-sm-12 margin-top-5">

						<input type="checkbox" name="isAcceptance" id="isAcceptance" aria-label="Select Agree to Terms and conditions">
						<spring:message code="citizen.login.policy.approval.msg1" />
						<c:choose>
							<c:when test="${not empty command.commonHelpDoc.moduleName}">
								<a href="CitizenRegistration.html?ShowHelpDoc" id="PrivacyLink"
									class="underline blue" target="_blank"> <spring:message
										code="citizen.login.policy.approval.msg2" /></a>
							</c:when>
							<c:otherwise>
								<a onclick="privacyNotAvailabel();" href="javascript:void(0);"
									id="PrivacyLink" class="text-blue-2"> <spring:message
										code="citizen.login.policy.approval.msg2" /></a>
							</c:otherwise>

						</c:choose>



					</div>
				</div>






				<div class="text-center clearfix padding-top-10">
					<input type="button" class="btn btn-success"
						value="<spring:message code="eip.commons.submitBT"/>"
						onclick="doCitizenRegistrationForm();" />
					<input type="button" class="btn btn-warning"
						value="<spring:message code="eip.agency.login.resetBT"/>"
						id="resettButon">
					<a href="CitizenHome.html" class="btn btn-danger"><spring:message code="bckBtn" text="Back"/></a>	
				</div>


			</form:form>
		</div>
	</div>
</div>
</div>
</div>
</div>