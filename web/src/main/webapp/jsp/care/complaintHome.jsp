<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/jQueryMaskedInputPlugin.js"></script>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/care/complaint-registration.js"></script>


<!-- Start Content here -->
<div class="content animated slideInDown">
  <div class="widget">
    <div class="widget-header">
      <h2><spring:message code="care.registration" /></h2>
            <div class="mand-label clearfix"><span><spring:message code="care.fieldwith"/><i class="text-red-1">* </i><spring:message code="care.ismendatory"/></span></div>
      
      <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide"><spring:message code="care.help"/></span></a> </div>
    </div>
    <div class="widget-content padding">
      <form:form id="care" name="care" class="form-horizontal"
					commandName="command"
					action="grievance.html"
					method="POST" enctype="multipart/form-data">
        <jsp:include page="/jsp/care/validationComplaint.jsp" />
        <form:hidden path="userSession.employee.emploginname" id="currentUser"/>
         
        <div class="box NewComplaint">
          <div class="panel-group accordion-toggle" id="accordion_single_collapse">
           <div class="panel panel-default">
              <div class="panel-heading">
                <h4 class="panel-title"><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#Applicant"> <spring:message code="care.applicantInformation" /> </a> </h4>
              </div>
             <jsp:include page="/jsp/care/applicantDetails.jsp" />
             
            </div> 
            <div class="panel panel-default">
              <div class="panel-heading">
                <h4 class="panel-title"> <a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#Complaint_Location_Details"><spring:message code="care.complaintdetails"/></a> </h4>
              </div>
              <div id="Complaint_Location_Details" class="panel-collapse collapse in">
                <div class="panel-body">
                   <c:if test="${userSession.organisation.defaultStatus eq 'Y'}">
	                  <div class="form-group">
	                 	 <label class="col-sm-2 control-label required-control" for="district"><spring:message code="care.district" text="District"/></label>
	                  	 <apptags:lookupField items="${command.getLevelData('DIS')}" path="careRequestDto.district" cssClass="form-control chosen-select-no-results"
			                      selectOptionLabelCode="Select" hasId="true" isMandatory="false" changeHandler="getOrganisation()"/> 
	                 

		                <label class="col-sm-2 control-label required-control" for="orgId"><spring:message code="care.organization" text="Organization" /></label>
						<div class="col-sm-4">
			                  		<form:select path="careRequestDto.orgId"
								cssClass="form-control chosen-select-no-results" id="orgId" onchange="getDepartment();" >
								<form:option value="0">
									<spring:message code='Select' text="Select" />
								</form:option>
								 <c:forEach items="${command.org}" var="list">
									<form:option value="${list.orgid}">${list.oNlsOrgname}</form:option>
								</c:forEach> 
							</form:select>
							</div>
		                 </div>
                  </c:if>
                  <div class="form-group">
                  <!--  <div id="id_department_div"> -->
                     <label class="col-sm-2 control-label required-control" for="departmentComplaint"><spring:message code="care.department" /></label>
                     <div class="col-sm-4">
                      <form:select class="form-control chosen-select-no-results" name="" id="departmentComplaint" path="careRequestDto.departmentComplaint" onchange="getComplaintTypeAndLoc()">
                        <form:option value="0"><spring:message code="Select" text="Select"/></form:option>
                         <c:forEach var="dep" items="${command.dept}">
                          <form:option value="${dep.department.dpDeptid}">
                         	 <c:choose>
								<c:when test="${userSession.getCurrent().getLanguageId()== '1'}">${dep.department.dpDeptdesc}</c:when>
								<c:otherwise>${dep.department.dpNameMar}</c:otherwise>
							</c:choose>	
                          </form:option>
                        </c:forEach> 
                      </form:select>
                      </div>

                     <label class="col-sm-2 control-label required-control" for="complaintType"><spring:message code="care.complaintType" text="Complaint Type"/></label>
                     <div class="col-sm-4">
                      <form:select class="form-control chosen-select-no-results" name="" id="complaintType" path="careRequestDto.complaintType">
                        <form:option value="0"><spring:message code='Select' text="Select" /></form:option>
                         <c:forEach var="comp" items="${command.complaintTypes}">
                          <form:option value="${comp.lookUpId}">${comp.descLangFirst}</form:option>
                        </c:forEach> 
                      </form:select>
                      </div>

                  </div>
                  
                  <div class="form-group">
                    <label class="col-sm-2 control-label required-control" for="ComplaintDescription"><spring:message code="care.complaintDescription" /></label>
                    <div class="col-sm-4">
                      <form:textarea name="" cols="" rows="" class="form-control" id="ComplaintDescription" path="careRequestDto.description"></form:textarea>
                    </div>

                    <label class="col-sm-2 control-label required-control" for="location"><spring:message code="care.nearestLocation" text="Nearest Location"/></label>
                     <div class="col-sm-4">
                      <form:select class="form-control chosen-select-no-results" name="" id="location" path="careRequestDto.location" onchange="getPincode()">
                        <form:option value="0"><spring:message code='Select' text="Select" /></form:option>
                        <c:forEach var="loc" items="${command.locations}">
                          <form:option value="${loc.lookUpId}">${loc.descLangFirst}</form:option>
                        </c:forEach> 
                      </form:select>
                      </div>
                  </div>
                  
                  <div class="form-group">
                    <label class="col-sm-2 control-label" for="Pincode2"><spring:message code="care.complaintPincode" /></label>
                    <div class="col-sm-4">
                      <form:input type="text" class="form-control hasNumber" id="Pincode2" path="" maxlength="6" onchange="getLocation()"></form:input>
                    </div>
                     <label class="col-sm-2 control-label" for="Landmark"><spring:message code="care.landmark" /></label>
                    <div class="col-sm-4">
                      <form:input name="" type="text" id="Landmark" class="form-control" path="careRequestDto.landmark"></form:input>
                    </div>
                  </div>

				<div class="form-group">
                    <label class="col-sm-2 control-label" ><spring:message code="care.uploadphoto" /></label>
                    <div class="col-sm-4">
                     <apptags:formField fieldType="7" labelCode="" hasId="true"
						fieldPath=""
						isMandatory="false" showFileNameHTMLId="true"
						fileSize="CARE_COMMON_MAX_SIZE" maxFileCount="CHECKLIST_MAX_UPLOAD_COUNT"
						validnFunction="CHECK_LIST_VALIDATION_EXTENSION"
						currentCount="0" />
                    <div class="col-sm-8">
                    <small class="text-blue-2" ><spring:message code="care.attachmentsNote" /></small></div>
                     
                    </div>
                    
                    <c:if test="${command.loginFlag eq 'N'}">
                     <div class="col-sm-2">  <button type="button" id="btnOTP" class="btn btn-success" 
      			      onclick="generateOTP()"><spring:message code="care.generateOTP" text="Generate OTP"/></button>  </div>
      			      <spring:message code="care.placeholder.MobileOTP" text="Please Enter Mobile OTP" var="placeholderMobileOTP"></spring:message>
       				  <div class="col-sm-4"> <form:input type="text" maxlength="6" id="mobileOTP" class="form-control" path="enteredMobileOTP" isMandatory="true" placeholder="${placeholderMobileOTP}"></form:input>
       				  <small class="text-blue-2 otp"></small> </div>
       				  
   				     </c:if>
        
                  </div>
                  
                </div>
              </div>
            </div>
          </div>
        
        
          <div class="text-center">
            <button type="button" id="btnSave" class="btn btn-success" 
            onclick="saveOrUpdateForm(this,'','','saveDetails')"><spring:message code="care.submit" /></button>
            <apptags:resetButton cssClass="rstButton"></apptags:resetButton>
            
            <button type="button" class="btn btn-danger" 
            onclick="window.location.href='CitizenHome.html'"><spring:message code="care.back" text="Back" /></button>
          </div>
        </div>
        <input type="hidden" id="taskName" name="taskName"	value="${taskName}" />
        <input type="hidden" id="taskId" name="taskId" value="${taskId}" />
        <input type="hidden" id="processName" name="processName"value="${processName}" />
        <input type="hidden" id="mode" name="mode" value="${mode}" />
        <form:hidden id="id" name="id" path="" value="${careRequest.id}" />
        <form:hidden id="decision" name="decision" path="" value="${actionStatus}" />
        <form:hidden id="comments" name="comments" path="" value="${actionComment}" />
        <input type="hidden" id="reopenComplaintMode" value="${reopenComplaintMode}" />
		<input type="hidden" id="complaintTypeHidden" name="complaintTypeHidden" value="${complaintType}" />
		<form:hidden id="id_latitude" name="latitude" path="careRequestDto.latitude" />
		<form:hidden id="id_longitude" name="longitude" path="careRequestDto.longitude" />
      </form:form>
    </div>
  </div>
</div>
<script type="text/javascript">




$(document).ready(function(){
	
	
$("#hiddenDOCprefix").hide();
	
var complaintTypeId= document.getElementById("complaintTypeHidden").value;
 if(complaintTypeId!='')
	{
	 var getAllComplaintTypeByDepartment = "departmentcomplaint/ajax/findDepartmentComplaintByDepartmentId.html";
	 var id = document.getElementById("departmentComplaint").value;
	 var requestData = 'id='+id;
	 var response = __doAjaxRequest(getAllComplaintTypeByDepartment,'post',requestData,false,'html');
	 var obj = jQuery.parseJSON(response);
	 if(obj!=null){
	 $('#ComplaintSubType').empty();
		$('#ComplaintSubType').append('<option value="">Select</option>');
		$.each(obj,function(i,item) {
			if(complaintTypeId == item.compId){
					$('#ComplaintSubType')
						.append('<option  value="' + item.compId + '"selected=selected>' + item.complaintDesc +  '</option>');
			}
			else
				{
				$('#ComplaintSubType')
				.append('<option  value="' + item.compId + '">' + item.complaintDesc +  '</option>');
				}
				});
	}
	
	}

var reopenComplaintMode=document.getElementById("reopenComplaintMode").value;
if(reopenComplaintMode =="true"){
	document.getElementById('ReopenComplaint').checked = true;
	$(".box").not(".ExistingComplaint").hide();
	$(".ExistingComplaint").show();
	 var response = __doAjaxRequest("grievance.html?getAllGrievanceRaisedByRegisteredCitizenView",'post',"",false,'html');
	 $('#reopenComplaintId').html(response);
}

$('#Title1').attr("readonly", "readonly");
$('#Gender').attr("readonly", "readonly");


});
</script>