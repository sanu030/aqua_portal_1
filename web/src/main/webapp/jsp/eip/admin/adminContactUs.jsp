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
$(document).ready(function(){
	var pathname  = document.URL ;
	var txt ="AdminFaqCheker";
	var txt2 =$("#isCheckerFlag").val();
	if(pathname.indexOf(txt) > -1 || txt2=="Y") {
		//$("#AdminFaqCheker").show()
		$("#chekkerflag1").val("Y");
		$(".AdminFaqbutton").hide();
		$(".AdminFaqChekerbutton").show();
		$("#AdminFaqChekerback").show();
		$("#AdminFaqback").hide();
		$("#Rejction").hide();
		
		$(".radiobutton").click(function() {
			 if( $(this).is(":checked") ){ 
		            var val = $(this).val(); 
		            if( val =='Y')
		            	{
		            	  $("#Rejction").hide();
		            	  $("#Rejction").val('');
		            	}
		            else
		            	{
		            	 $("#Rejction").show();
		            	}
		            
		        
		        };
	    })}
		
		/* if($('.radiobutton:checked').val()=='Y')
         {
			$("#AdminFaqCheker").show();
			
         }
		
		if($('.radiobutton:checked').val()=='N')
			{
			$("#AdminFaqCheker").show();
			
			}
		} */
	   else {
				//$("#AdminFaqCheker").hide()
				$("#chekkerflag1").val("N");
				$(".AdminFaqbutton").show();
				$(".AdminFaqChekerbutton").hide();
				$("#AdminFaqChekerback").hide();
				$("#AdminFaqback").show();
				$(".radiobutton").prop('disabled',true);
				$(".radiobutton").removeClass('mandClassColor');
				$(".radiobutton").addClass('disablefield');
			/*  if($('.radiobutton:checked').val()=='Y')
	         {
				$("#AdminFaqCheker").show();
				$(".radiobutton").prop('disabled',true);
				$(".radiobutton").removeClass('mandClassColor');
				$(".radiobutton").addClass('disablefield');
	         }
			
			if($('.radiobutton:checked').val()=='N')
				{
				$("#AdminFaqCheker").show();
				$(".radiobutton").prop('disabled',true);
				$(".radiobutton").removeClass('mandClassColor');
				$(".radiobutton").addClass('disablefield');
				}  */
		}

		});

    
function resetForm(resetBtn) {

	cleareFile(resetBtn);
	
	if (resetBtn && resetBtn.form) {
		
		$('[id*=file_list]').html('');
		$('.error-div').remove();
		resetBtn.form.reset();

		
	};
	$('.form-control').val("");
}

$(document).ready(function () {
	
	jQuery('.phonNo').keyup(function () { 
	    this.value = this.value.replace(/[^0-9 -]/g,'');
	});
	});

</script>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content" >
	<div class="widget">
		<div class="widget-header">
			<h2>
				<strong><spring:message code="eip.citizen.footer.contactUs" /></strong>
			</h2>
		</div>
		<apptags:helpDoc url="AdminContactUs.html"></apptags:helpDoc>
		<div class="widget-content padding">
			<div class="mand-label text-right">
				<span> <spring:message code="mandatoryField" /> <i class="text-red-1">*</i> <spring:message code="mandatory" /> </span>
			</div>
						
			<form:form method="POST" action="AdminContactUs.html" name="adminContactUsFrm" id="adminContact21" class="form-horizontal">
			<div class="error-div">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
			</div>
			<form:hidden path="isChecker" id="isCheckerFlag"/>
			<form:hidden path="entity.chekkerflag1" id="chekkerflag1"/>
				<div class="error-div"></div>
				<c:if test="${not empty CONTACTUS_MSG}">
					<div class="message">
						<p>${CONTACTUS_MSG}</p>
					</div>
				</c:if>
				<br />
				<div class="form-group">
					<label class="col-sm-2 control-label">						
						<spring:message code="eip.admin.contactUs.contacttype" /><span class="mand">*</span>
					</label>
					<div class="col-sm-4 checkbox">
						<label><form:radiobutton path="entity.flag" class="contactUsType" name="contactUsType" value="P" id="flag1" /><spring:message code="eip.admin.contactUs.contacttypep" /></label>
						<label><form:radiobutton path="entity.flag" class="contactUsType" name="contactUsType" value="S" id="flag2" /><spring:message code="eip.admin.contactUs.contacttypes" /></label>
					</div>
				</div>
				
				<div class="form-group">
					<label class="col-sm-2 control-label" for="entity.address2En">
						<spring:message code="eip.admin.contactUs.address" /> &nbsp;
						<spring:message code="eip.admin.contactUs.english" /> 
					</label>
					<div class="col-sm-4">
						<form:textarea path="entity.address2En" maxlength="100" cssClass="form-control" />
					</div>

					<label class="col-sm-2 control-label" for="address2Reg">
						<spring:message code="eip.admin.contactUs.address" /> &nbsp;
						<spring:message code="eip.admin.contactUs.regional"/>
					</label>
					<div class="col-sm-4">
						<form:textarea path="entity.address2Reg" maxlength="200" cssClass="form-control" id="address2Reg" />
					</div>

				</div>
				<%-- <div class="form-group">
					<label class="col-sm-2 control-label required-control" for="entity.muncipalityName">
						<spring:message code="eip.admin.contactUs.muncipalitynm"/>&nbsp;
						<spring:message code="eip.admin.contactUs.english" />
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="entity.muncipalityName" isMandatory="true" cssClass="form-control mandColorClass" maxlegnth="100"/>
					</div>

					<label class="col-sm-2 control-label required-control" for="muncipalityNameReg">
						<spring:message code="eip.admin.contactUs.muncipalitynm"/> &nbsp;
						<spring:message code="eip.admin.contactUs.regional"/>
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="entity.muncipalityNameReg" isMandatory="true" cssClass="form-control mandColorClass" hasId="true" maxlegnth="200"/>
					</div>
				</div> --%>

				<div class="form-group">
					<label class="col-sm-2 control-label required-control" for="entity.contactNameEn">
						<spring:message code="eip.admin.contactUs.name" /> &nbsp;
						<spring:message code="eip.admin.contactUs.english" />
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="entity.contactNameEn" isMandatory="true" cssClass="form-control mandColorClass" maxlegnth="100" />
					</div>
					<label class="col-sm-2 control-label required-control" for="contactNameReg">
						<spring:message code="eip.admin.contactUs.name" /> &nbsp;
						<spring:message code="eip.admin.contactUs.regional" />
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="entity.contactNameReg" isMandatory="true" cssClass="form-control mandColorClass" hasId="true" maxlegnth="200" />
					</div>
				</div>

				<div class="form-group">

					<label class="col-sm-2 control-label required-control" for="entity.departmentEn"><spring:message code="eip.admin.contactUs.dept.name"  text="Dept. Name"/>  &nbsp;
						<spring:message code="eip.admin.contactUs.english" /> 
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="entity.departmentEn"
							isMandatory="true" cssClass="form-control mandColorClass" maxlegnth="100" />
					</div>

					<label class="col-sm-2 control-label required-control" for="departmentReg"><spring:message code="eip.admin.contactUs.dept.name"  text="Dept. Name"/> &nbsp;
						<spring:message code="eip.admin.contactUs.regional"/> 
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="entity.departmentReg" isMandatory="true" cssClass="form-control mandColorClass" hasId="true"  maxlegnth="100"/>
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label required-control" for="entity.designationEn"><spring:message code="Employee.designation.dsgid"/> &nbsp;
						<spring:message code="eip.admin.contactUs.english" />
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="entity.designationEn" isMandatory="true" cssClass="form-control mandColorClass" maxlegnth="100" />
					</div>
					<label class="col-sm-2 control-label required-control" for="designationReg">
						<spring:message code="Employee.designation.dsgid" /> &nbsp;
						<spring:message code="eip.admin.contactUs.regional" />
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="entity.designationReg" isMandatory="true" cssClass="form-control mandColorClass" hasId="true" maxlegnth="200" />
					</div>
				</div>
				
				<div class="form-group">
					<label class="col-sm-2 control-label" for="entity.telephoneNo1En">
						<spring:message code="eip.admin.contactUs.phoneNo" />
					</label>
					<div class="col-sm-4">
						<apptags:inputField cssClass="form-control phonNo" fieldPath="entity.telephoneNo1En" isMandatory="true" maxlegnth="12" />
					</div>
					<label class="col-sm-2 control-label" for="entity.email1">
						<spring:message code="eip.admin.contactUs.emailAddress" />
					</label>
					<div class="col-sm-4">
						<apptags:inputField cssClass="form-control" fieldPath="entity.email1" maxlegnth="100" />
					</div>
				</div>


				<div class="form-group">
					<label class="col-sm-2 control-label" for="entity.telephoneNo2En"><spring:message code="eip.admin.auth.mobNo"  text="Mobile No."/></label>
					<div class="col-sm-4">
						<apptags:inputField cssClass="hasNumber form-control" fieldPath="entity.telephoneNo2En" isMandatory="true" maxlegnth="10" />
					</div>
					<label class="col-sm-2 control-label required-control" for="entity.sequenceNo">
						<spring:message code="eip.admin.contactUs.seqno" />
					</label>
					<div class="col-sm-4">
						<form:input path="entity.sequenceNo" cssClass="form-control mandColorClass hasNumber" isMandatory="true" maxlength="3" />
					</div>
				</div>
				<div class="form-group padding-top-10" id="AdminFaqCheker">				
					<div class="col-sm-12 text-center">
                      <%--  <label class="checkbox-inline" for="chekkerflag1">
                       <form:checkbox path="entity.chekkerflag" value="Y" id="chekkerflag1" required ="true"/> <spring:message code="Authenticate" text="Authenticate" /></label> --%>
                       <form:radiobutton path="entity.chekkerflag" name="radiobutton" value="Y" class="radiobutton"/> <spring:message code="Authenticate" text="Authenticate" />
                       <form:radiobutton path="entity.chekkerflag" name="radiobutton" value="N" class="radiobutton"/><spring:message code="Reject" text="Rejection" />
	                </div>					
				</div>			

				<div class="text-center padding-top-10">
					<apptags:submitButton entityLabelCode="eip.admin.contactUs.title" successUrl="AdminContactUsList.html" cssClass=" AdminFaqbutton btn btn-success" />
					<apptags:submitButton entityLabelCode="eip.admin.contactUs.title" successUrl="AdminContactUsList.html?AdminFaqCheker" cssClass="AdminFaqChekerbutton btn btn-success" />
					<c:if test="${command.mode eq 'A'}">
					<input type="button" value="<spring:message code="rstBtn"/>" onclick="resetFormOnAdd(adminContact21)" class="btn btn-warning"></input>
					</c:if>
					<a href="AdminContactUsList.html" class="btn btn-danger" id="AdminFaqback"><spring:message code="bckBtn" text="Back"/></a>
					<a href="AdminContactUsList.html?AdminFaqCheker" class="btn btn-danger" id="AdminFaqChekerback"><spring:message code="bckBtn" text="Back"/></a>
				</div>
			</form:form>
		</div>
	</div>
</div>