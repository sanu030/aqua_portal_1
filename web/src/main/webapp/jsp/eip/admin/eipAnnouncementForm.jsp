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
		$("#AdminFaqbutton").hide();
		$("#AdminFaqChekerbutton").show();
		$("#AdminFaqChekerback").show();
		$("#AdminFaqback").hide();
		$("#Rejction").hide();
		$(".AdminFaqbutton").hide();
		$(".AdminFaqChekerbutton").show();
		$("#AdminFaqChekerback").show();
		$("#AdminFaqback").hide();
		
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
			$("#AdminFaqbutton").show();
			$("#AdminFaqChekerbutton").hide();
			$("#AdminFaqChekerback").hide();
			$("#AdminFaqback").show();
			$(".AdminFaqbutton").show();
			$(".AdminFaqChekerbutton").hide();
			$("#AdminFaqChekerback").hide();
			$("#AdminFaqback").show();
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
			
	$('.datepicker').datepicker({
		dateFormat: 'dd/mm/yy',	
		changeMonth: true,
		changeYear: true
	});

	$("#newsDate").val($("#newsDate").val().substr(0,10));
	 
});


  
</script>
<script type="text/javascript">
	$(document).ready(function() {
		
		fileUploadValidationList();
		
		jQuery('.maxLength300').keyup(function () { 
			 $(this).attr('maxlength','300');
		});
	});
	function saveOrUpdateAnnouneMent(obj, message, successUrl, actionParam)
	{
	    var successMessage = getLocalMessage('eip.announcement.sMessagee');
		if (!actionParam) {
			actionParam = "save";
		}
		
		return doFormActionForSave($('#getFormId'),successMessage, actionParam, true , successUrl);
	}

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
	function resetFormPub(obj)
	{

		$('.error-div').remove();
	    $("#frmEipAnnouncementForm").closest('form').find("input[type=text], textarea").val("");
		
		return false; 
		
		
	}
</script>
<apptags:breadcrumb></apptags:breadcrumb>
       <div class="content">
                 <div class="widget">
		          <div class="widget-header">
                    <h2><strong><spring:message code="EIP.Announcement.Form" /></strong></h2>
                   </div>
               <div class="widget-content padding">
				<div class="mand-label">
					<span><spring:message code="MandatoryMsg" text="MandatoryMsg" /></span>
				</div>
	<form:form method="post" action="EipAnnouncementForm.html" name="frmEipAnnouncementForm" id="frmEipAnnouncementForm" class="form-horizontal">
			<div class="error-div">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
			</div>
			<form:hidden path="isChecker" id="isCheckerFlag"/>
			<form:hidden path="entity.chekkerflag1" id="chekkerflag1"/>
		<input type="hidden" id="getFormId">
		 <div class="form-group clear">
			<label class="control-label col-sm-2 required-control">
				<spring:message code="admin.eipAnnounce.DetailEn" /> 
			</label> 
			<div class="col-sm-4">
				<form:textarea path="entity.announceDescEng" cssClass="form-control" maxlength="4000"/>
			</div>
		
			<label class="control-label col-sm-2 required-control">
				<spring:message code="admin.eipAnnounce.DetailReg" /> 
			</label> 
			<div class="col-sm-4">
				<form:textarea path="entity.announceDescReg" cssClass="form-control" maxlength="4000"/>
			</div>
		</div>
		
		 <div class="form-group">
			<apptags:date fieldclass="datepicker" datePath="entity.newsDate" labelCode="admin.eipAnnounce.newsDate"></apptags:date>
			<apptags:date fieldclass="datepicker" datePath="entity.validityDate" labelCode="admin.publicNotice.ValidityDate" isMandatory="true"></apptags:date>
		</div>
		
		<div class="form-group">
		<label class="control-label col-sm-2"><spring:message code="label.checklist.upload" text="UPLOAD"/><span class="mand">*</span></label>
			<div class="col-sm-4">
				<apptags:formField fieldType="7" fieldPath="entity.attach" labelCode="" hasId="true" isMandatory="true" fileSize="MAX_SIZE_100_MB" currentCount="0" showFileNameHTMLId="true" folderName="0" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="CHECK_LIST_VALIDATION_EXTENSION_HELPDOC"/> 
				<c:if test="${command.mode eq 'U'}">
					<input type="hidden" name="downloadLink" value="${command.filesDetails}">
			     	<apptags:filedownload filename="${command.fileName}" filePath="${command.filesDetails}" actionUrl="EipAnnouncement.html?Download"></apptags:filedownload>
				</c:if>	
				<p class="help-block text-small">[<spring:message code="eip.announce.fileUploadText" />]</p>	
			</div>
		</div>
		
		<div class="form-group">
		<label class="control-label col-sm-2"><spring:message code="pg.uploadImage" text="UPLOAD IMAGE"/><span class="mand">*</span></label>
			<div class="col-sm-4">
				<apptags:formField fieldType="7" fieldPath="entity.attachImage" labelCode="" hasId="true" isMandatory="true" fileSize="COMMOM_MAX_SIZE" currentCount="1" showFileNameHTMLId="true" folderName="1" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION"/> 
					<%-- <input type="hidden" name="downloadLink" value="${command.imageDetails}"> --%>
				<c:if test="${command.mode eq 'U'}">
					<input type="hidden" name="downloadLink" value="${command.imageDetails}">
			     	<apptags:filedownload filename="${command.imageFileName}" filePath="${command.imageDetails}" actionUrl="EipAnnouncement.html?Download"></apptags:filedownload>
				</c:if>	
				<p class="help-block text-small">[<spring:message code="eip.announce.fileUploadText" />]</p>
			</div>
		</div>
		
		<div class="form-group padding-top-10" id="AdminFaqCheker">				
			<div class="col-sm-12 text-center">
                  
                   
                     <form:radiobutton path="entity.chekkerflag" name="radiobutton" value="Y" class="radiobutton"/> <spring:message code="Authenticate" text="Authenticate" />
                     <form:radiobutton path="entity.chekkerflag" name="radiobutton" value="N" class="radiobutton"/><spring:message code="Reject" text="Reject" />
               </div>					
		</div>
		<div class="text-center padding-top-10">
			<div id="AdminFaqback">
			<input class="btn btn-success AdminFaqbutton" type="submit" value="<spring:message code="master.save"/>"  onclick="return saveOrUpdateAnnouneMent('','', 'EipAnnouncement.html','');"></input>
			<input class="btn btn-success  AdminFaqChekerbutton" type="submit" value="<spring:message code="master.save"/>"  onclick="return saveOrUpdateAnnouneMent('','', 'EipAnnouncement.html?AdminFaqCheker','');"></input>
<%-- 			<input type="button" value="<spring:message code="rstBtn"/>" onclick="reset('frmEipAnnouncementForm');" class="btn btn-warning"></input> --%>
			<c:if test="${command.mode eq 'A'}">
			<input type="button" onclick="openForm('EipAnnouncementForm.html')" value="<spring:message code="rstBtn"/>" onclick="resetFormPub('frmEipAnnouncementForm')" class="btn btn-warning"></input>
			</c:if>
			<apptags:backButton url="EipAnnouncement.html"  cssClass="btn btn-warning" />
			</div>
			<div id="AdminFaqChekerback">
			<input class="btn btn-success AdminFaqbutton" type="submit" value="Save"  onclick="return saveOrUpdateAnnouneMent('','', 'EipAnnouncement.html','');"></input>
			<input class="btn btn-success  AdminFaqChekerbutton" type="submit" value="Save"  onclick="return saveOrUpdateAnnouneMent('','', 'EipAnnouncement.html?AdminFaqCheker','');"></input>
<%-- 			<input type="button" value="<spring:message code="rstBtn"/>" onclick="reset('frmEipAnnouncementForm');" class="btn btn-warning"></input> --%>
			<c:if test="${command.mode eq 'A'}">
			<input type="button" onclick="openForm('EipAnnouncementForm.html')" value="<spring:message code="rstBtn"/>" onclick="resetFormPub('frmEipAnnouncementForm')" class="btn btn-warning"></input>
			</c:if>
			<apptags:backButton url="EipAnnouncement.html?AdminFaqCheker" cssClass="btn btn-danger" />
		    </div>
		</div>
	</form:form>
</div>
</div>
</div>