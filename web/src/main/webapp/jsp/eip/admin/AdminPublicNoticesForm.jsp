<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%
	response.setContentType("text/html; charset=utf-8");
%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<script type="text/javascript">

	$(document).ready(function() {
		var dateFields = $('.date,.datepicker');
		dateFields.each(function () {
			
			var fieldValue = $(this).val();
			if (fieldValue.length > 10) {
				$(this).val(fieldValue.substr(0, 10));
			}
		});

		$('.datepicker').datepicker({
			dateFormat: 'dd/mm/yy',	
			changeMonth: true,
			changeYear: true,
			minDate: 0
		});
		
		
		fileUploadValidationList();

		if($("input[type='radio'][name='entity.linkType']:checked ").val() === 'E' || $("input[type='radio'][name='entity.linkType']:checked ").val() === 'L'){
			$(".document").hide();
			}

		$('#dpDeptid  option[code="CFC"]').prop('selected', true);
		$('.dept').hide();

		});


	function linkChange(){
		$(".document").hide();
		$("#link").val("");
		if($('#linkType1:checked').val() === 'E'){
				$("#link").val("http://");
				
			}else if($('#linkType:checked').val() === 'L'){
				$("#link").val("SectionInformation.html?editForm&rowId=");
				
			} else{
				$(".document").show(); 
				
			} 	
	}
	
	function saveOrUpdateNotice(obj, message, successUrl, actionParam)
	{
	 
	    var successMessage = getLocalMessage('admin.publicNotice.Smessage');
		if (!actionParam) {
			
			actionParam = "save";
		}
		return doFormActionForSave($('#getFormId'),successMessage, actionParam, true , successUrl);
	}

	function resetFormPub(obj)
	{

		$('.error-div').remove();
	 //  $("#frmAdminPublicNoticesForm").closest('form').find("input[type=text], textarea").val("");
	   $(':input','#frmAdminPublicNoticesForm')
	    .not(':button, :submit, :reset, :hidden')
	    .val('')
	    .removeAttr('checked')
	    .removeAttr('selected');
	   $('select').prop('selectedIndex',0);

	 //  $('#0_file_0').attr('src', '');
		return false; 
		
		
	}
</script>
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
	    });
	/* if($("input:radio:checked").val()=='Y')
         {
			$("#AdminFaqCheker").show();
			
         }
		
		if($("input:radio:checked").val()=='N')
			{
			$("#AdminFaqCheker").show();
			
			} */
		}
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
			/* if($("input:radio:checked").val()=='Y')
	         {
				$("#AdminFaqCheker").show();
				$(".radiobutton").prop('disabled',true);
				$(".radiobutton").removeClass('mandClassColor');
				$(".radiobutton").addClass('disablefield');
	         }
			
			if($("input:radio:checked").val()=='N')
				{
				$("#AdminFaqCheker").show();
				$(".radiobutton").prop('disabled',true);
				$(".radiobutton").removeClass('mandClassColor');
				$(".radiobutton").addClass('disablefield');
				} */
		} 
});

function resetForm(resetBtn) {

	cleareFile(resetBtn);
	
	if (resetBtn && resetBtn.form) {
		
		$('[id*=file_list]').html('');
		$('.error-div').remove();
		resetBtn.form.reset();

		/*prepareTags();*/
		
	};
	$('.form-control').val("");
}

  function countChar(val) {
	  	 var maxlength=val.getAttribute("maxlength");
	  	
	      var len = val.value.length;
	   $('.charsRemaining').next('P').text(maxlength - len);
	     
	    }; 
  function Delete(val) {
	  $('.fa-download').hide();
	  
	  var url	=	'';
		
	    url = 'AdminPublicNoticesForm.html?delete';
	 	var jsonResponse	=	 __doAjaxRequest(url,'get',"",false,'');

	  }; 


	  function resetFormOnAdd(obj)
	  {
		  $(".document").show();
	  	$('.error-div').remove();
	  	$('.alert').remove();
	  	$('[id*=file_list]').html('');
	      $(':input',obj)
	      .not(':button, :submit, :reset, :hidden')
	      .val('')
	      .removeAttr('checked')
	      .removeAttr('selected');
	  	return false; 
	  }
	  $( document ).ready(function() {
			 
			if($("#fileCount").val()=='N'){
				debugger;
				$('input[id=linkType]').attr("disabled",true);
				$('input[id=linkType1]').attr("disabled",true);
				$('input[id=linkType2]').attr("disabled",true);
			}
			else if ($("#fileCount").val()=='Y'){
				$('input[id=linkType]').attr("disabled",false);
				$('input[id=linkType1]').attr("disabled",false);
				$('input[id=linkType2]').attr("disabled",false);
			}
					
			});  
 
</script>
<apptags:breadcrumb></apptags:breadcrumb>
<div  class="content">
 <div class="widget">
 <div class="widget-header">
          <h2><strong><spring:message code="admin.publicNotice" /></strong></h2>
        </div>
        <div class="widget-content padding">
	<form:form method="post" action="AdminPublicNoticesForm.html"
		name="frmAdminPublicNoticesForm" id="frmAdminPublicNoticesForm" class="form-horizontal">
		<div class="error-div">
		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		</div>
		<form:hidden path="isChecker" id="isCheckerFlag"/>
		<form:hidden path="entity.chekkerflag1" id="chekkerflag1"></form:hidden>
        <input type="hidden" id="getFormId">
			<div class="form-group dept">
				<label class="control-label col-sm-2 required-control">
					<spring:message code="cms.depName" text="DepName" />
				</label> 
				<apptags:lookupField items="${command.departmentLookUp}" path="entity.department.dpDeptid" selectOptionLabelCode="Select Department" hasId="true" cssClass="form-control mandClassColor empname subsize" showAll="false" />
			</div>
			
			<div class="form-group">
				<label class="control-label col-sm-2 required-control">
					<spring:message code="admin.publicNotice.NoticeSubjectEn" /></label> 
				<div class="col-sm-4"> 
					<apptags:inputField cssClass="form-control empname subsize" maxlegnth="250" fieldPath="entity.noticeSubEn" hasId="true" isDisabled="" />
				</div>
				<label class="control-label col-sm-2 required-control">
					<spring:message code="admin.publicNotice.NoticeSubjectReg" /></label> 
				<div class="col-sm-4"> 
					<apptags:inputField cssClass="form-control empname subsize" maxlegnth="500" fieldPath="entity.noticeSubReg" hasId="true" isDisabled="" />
				</div>
			</div>

			<div class="form-group">
				<label class="control-label col-sm-2">
					<spring:message code="admin.publicNotice.DetailEn" /> 
				</label>
				<div class="col-sm-4">
					<form:textarea cssClass="form-control empname subsize" maxlength="500" path="entity.detailEn" onkeyup="countChar(this)" onclick="countChar(this)"/>
					<p class="charsRemaining" id="P3">characters remaining</p> 
					<p class="charsRemaining">characters remaining</p> 
				</div>
				<label class="control-label col-sm-2">
					<spring:message code="admin.publicNotice.DetailReg" />
				</label> 
				<div class="col-sm-4">
					<form:textarea cssClass="form-control empname subsize" maxlength="1000" path="entity.detailReg" onkeyup="countChar(this)" onclick="countChar(this)"/>
					<p class="charsRemaining" id="P3">characters remaining</p> 
					<p class="charsRemaining">characters remaining</p> 
				</div>					
			</div>
			<div class="form-group">
				<label class="control-label col-sm-2 required-control">
					<spring:message code="admin.publicNotice.IssueDate" />
				</label>
				<div class="col-sm-4">
					<apptags:dateField cssClass="form-control empname subsize" datePath="entity.issueDate" fieldclass="datepicker" readonly="false"></apptags:dateField>
				</div>
			
				<label class="control-label col-sm-2 required-control">
					<spring:message code="admin.publicNotice.ValidityDate" />
				</label>
				<div class="col-sm-4">
					<apptags:dateField cssClass=" form-control empname subsize" datePath="entity.validityDate" fieldclass="datepicker" readonly="false"></apptags:dateField>
				</div>
			</div>

			<div class="form-group">
				<label class="control-label col-sm-2 required-control">
					<spring:message code="admin.publicNotice.Publish" />
				</label> 
				<apptags:lookupField items="${command.publish}" cssClass="form-control empname subsize" path="entity.publishFlag" selectOptionLabelCode="Select" hasId="true" showAll="false" />
				<apptags:input labelCode="admin.publicNotice.seo.keyword" path="entity.noticeTitle"></apptags:input>
			</div>
		
		<div class="form-group">
			<label class="control-label col-sm-2">
				<spring:message code="admin.qlFormLinkType" /><span class="mand required-control"></span>
			</label>
			<div class="col-sm-4">
				<label class="radio-inline">
					<form:radiobutton path="entity.linkType" id="linkType" name="linkType" value="L" onclick="linkChange()" />
					<spring:message code="admin.qlFormLocalLink" />
				</label>
				<label class="radio-inline">
					<form:radiobutton path="entity.linkType" id="linkType1" name="linkType" value="E" onclick="linkChange()" />
					<spring:message code="admin.qlFormExternalLink" />
				</label>
				<label class="radio-inline">
					<form:radiobutton path="entity.linkType" id="linkType2" name="linkType" value="R" onclick="linkChange()" />
					<spring:message code="admin.publicNotice.none" text="none" />
				</label>
			</div>
			<apptags:input labelCode="admin.qlFormLink" path="entity.link"/>
		</div>
		<div class="form-group">
			<apptags:checkbox labelCode="admin.publicNotice.highlighted" value="Y" path="entity.isHighlighted"/>
			<apptags:checkbox labelCode="admin.publicNotice.usefullLink" value="Y" path="entity.isUsefullLink"/>
		</div>
		
			<div class="form-group document">
				<label class="control-label col-sm-2"><spring:message code="eip.dept.upload" text="Upload" /><span class="mand"></span></label>
				<div class="col-sm-4"> 
					<apptags:formField fieldType="7" fieldPath="entity.profileImgPath" labelCode="" hasId="true" isMandatory="true" fileSize="MAX_SIZE_100_MB" currentCount="0" showFileNameHTMLId="true" folderName="0" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION"/> 
					 <p class="help-block text-small"><spring:message code="eip.mayor.image.size"/></p>
					 <p class="help-block text-small"><spring:message code="eip.announce.fileUploadText20" text="Upload Upto 20 MB"/></p>
				<c:if test="${command.mode eq 'U'}">
					<input type="hidden" name="downloadLink" value="${command.filesDetails}">
	    			<apptags:filedownload filename="${command.fileName}" filePath="${command.filesDetails}" actionUrl="EipAnnouncement.html?Download"></apptags:filedownload>
				</c:if>			
			</div>
		</div>
			
		<div class="form-group">
				<label class="control-label col-sm-2"><spring:message code="eip.uploadImage" text="Upload Image"/><span class="mand"></span></label>
				<div class="col-sm-4"> 
					<apptags:formField fieldType="7" fieldPath="entity.imagePath" labelCode="" hasId="true" isMandatory="true" fileSize="BND_COMMOM_MAX_SIZE" currentCount="1" showFileNameHTMLId="true" folderName="1" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION"/> 
					 <p class="help-block text-small"><spring:message code="eip.mayor.image.size"/></p>
					 <p class="help-block text-small"><spring:message code="eip.announce.fileUploadText5" text="Upload Upto 5 MB"/></p>
					
					<c:if test="${command.mode eq 'U'}">
					<input type="hidden" name="downloadLink" value="${command.imageDetails}">
	    			<apptags:filedownload filename="${command.imageName}" filePath="${command.imageDetails}" actionUrl="EipAnnouncement.html?Download"></apptags:filedownload>
				</c:if>		
				
			</div>
		</div>	
			
		
			<div class="form-group" id="AdminFaqCheker">				
				<div class="col-sm-12 text-center">
	                     <%--  <label class="checkbox-inline" for="chekkerflag1">
	                      <form:checkbox path="entity.chekkerflag" value="Y" id="chekkerflag1" required ="true"/> <spring:message code="Authenticate" text="Authenticate" /></label> --%>
	                       <form:radiobutton path="entity.chekkerflag" name="radiobutton" value="Y" class="radiobutton"/> <spring:message code="Authenticate" text="Authenticate" /> 
                           <form:radiobutton path="entity.chekkerflag" name="radiobutton" value="N" class="radiobutton"/><spring:message code="Reject" text="Rejection" />
	               </div>					
			</div>
					
		    <div class="text-center padding-top-10">
	            <input class="btn btn-success AdminFaqChekerbutton" type="submit" value="<spring:message code="eip.admin.helpDocs.save"/>" onclick="return saveOrUpdateNotice('','', 'PublicNotices.html?AdminFaqCheker','');"></input>
	            <input class="btn btn-success AdminFaqbutton" type="submit" value="<spring:message code="eip.admin.helpDocs.save"/>" onclick="return saveOrUpdateNotice('','', 'PublicNotices.html','');"></input>	
				<c:if test="${command.mode eq 'A'}">
					<input type="button" value="<spring:message code="rstBtn"/>" onclick="resetFormOnAdd(frmAdminPublicNoticesForm)" class="btn btn-warning"></input>
					</c:if>
				<input type="button" id="AdminFaqback" class="btn btn-danger" value="<spring:message code="portal.common.button.back" />" onclick="closebox('','PublicNotices.html')">  
				<input type="button" id="AdminFaqChekerback" class="btn btn-danger" value="<spring:message code="portal.common.button.back" />" onclick="closebox('','PublicNotices.html?AdminFaqCheker')">    
            </div>
			<form:hidden id="fileCount"  path="filecount" />
			
	</form:form>
	</div>
     </div>
     </div>