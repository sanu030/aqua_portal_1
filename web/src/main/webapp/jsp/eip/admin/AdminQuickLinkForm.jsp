<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%
	response.setContentType("text/html; charset=utf-8");
%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>

<script type="text/javascript" src="js/eip/admin/quickLink.js"></script>

<script type="text/javascript">
	$('.decimal').keyup(function() {
		var val = $(this).val();
		if (isNaN(val)) {
			val = val.replace(/[^0-9]./g, '');
			

			if (val.split('.').length > 2)
				val = val.replace(/\.+$/, "");

			$(this).val("0.0");
		} else {
			$(this).val(val);
		}

	});
	$('.btn-warning').click(function() { 

		$("#linkTitleEg").val("");
		$("#linkTitleReg").val("");
		$("#exLink").val("");
		$("#linkPath").val("");
		
		});
	
</script>

<script>
	$(function() {
		$('[name="linksMaster.linkOrder"]').focus();
	});
	jQuery('.hasNotAllowSpecialLangVal').keyup(function() {
		this.value = this.value.replace(/[^a-zA-Z0-9. _-]/g, '');

	});
	jQuery('.hasDecimal').keyup(function () { 
	    this.value = this.value.replace(/[^0-9\.]/g,'');
	});
	
	$('.required-control').next().children().addClass('mandColorClass');
</script>

<script type="text/javascript">
$(document).ready(function(){
	
	var pathname  = document.URL ;
	var txt ="AdminFaqCheker";
	var txt2 =$("#isCheckerFlag").val();
	if(pathname.indexOf(txt) > -1 || txt2=="Y") {
	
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
		
	/* 	if($("input:radio:checked").val()=='Y')
         {
			$("#AdminFaqCheker").show();
			
         }
		
		if($("input:radio:checked").val()=='N')
			{
			$("#AdminFaqCheker").show();
			
			} */
			}
	   else {
		
			/* $("#AdminFaqCheker").hide() */
			$("#chekkerflag1").val("N");
			$(".AdminFaqbutton").show();
			$(".AdminFaqChekerbutton").hide();
			$("#AdminFaqChekerback").hide();
			$("#AdminFaqback").show();
			 $(".radiobutton").prop('disabled',true);
			 $(".radiobutton").removeClass('mandClassColor');
			 $(".radiobutton").addClass('disablefield');
		/* 	if($('input[class=radiobutton]:checked').val()=='Y')
	         {
			
				$("#AdminFaqCheker").show();
				 $(".radiobutton").prop('disabled',true);
				 $(".radiobutton").removeClass('mandClassColor');
				 $(".radiobutton").addClass('disablefield');
	         }
			
			if($('input[class=radiobutton]:checked').val()=='N')
				{
			
				$("#AdminFaqCheker").show();
				 $(".radiobutton").prop('disabled',true);
				 $(".radiobutton").removeClass('mandClassColor');
				 $(".radiobutton").addClass('disablefield');
				} */
		}
			
	
	 
	 
});

function resetFormPub(obj)
{

	$('.error-div').remove();
   $(':input','#frmAdminQuickLinkForm')
    .not(':button, :submit, :reset, :hidden')
    .val('')
    .removeAttr('checked')
    .removeAttr('selected');
   $('select').prop('selectedIndex',0);
   $("#linkOrder").val("0.0");
   $("#linkRadioButton1").prop("checked", true);
 //  $('#0_file_0').attr('src', '');
	return false; 
	
	
}


</script>
<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2><spring:message code="admin.qlGridCaption" /></h2>
			<div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a></div>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix"><span>  <spring:message code="mandatoryField" /> <i class="text-red-1">*</i> <spring:message code="mandatory" /> </span></div>
			
			<form:form method="post" action="AdminQuickLinkForm.html"
				name="frmAdminQuickLinkForm" id="frmAdminQuickLinkForm"
				class="form-horizontal">
			<div class="error-div">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
			</div>
		<form:hidden path="linksMaster.checkerFlag1" id="chekkerflag1" />
		<form:hidden path="isChecker" id="isCheckerFlag"/>
				<div class="form-group">
					<label class="control-label col-sm-2 required-control" for="linkOrder">
						<spring:message code="admin.qlFormLinkOrder" />
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="linksMaster.linkOrder" hasId="true"
							maxlegnth="4" isDisabled="" cssClass="form-control hasDecimal" />
					</div>
					<label class="control-label col-sm-2 required-control" for="linkTitleEg">
						<spring:message code="admin.qlFormTitleTextEng" />
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="linksMaster.linkTitleEg"
							hasId="true" maxlegnth="100" isDisabled=""
							cssClass="form-control hasNotAllowSpecialLangVal" />
					</div>

				</div>
				<div class="form-group">
					<label class="control-label col-sm-2 required-control" for="linkTitleReg">
						<spring:message code="admin.qlFormTitleTextReg" />
					</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="linksMaster.linkTitleReg"
							hasId="true" maxlegnth="120" isDisabled=""
							cssClass="form-control mandClassColor subsize" />

					</div>
					<label class="control-label col-sm-2">
						<spring:message code="admin.qlFormLinkType" /><span class="mand">*</span>
					</label>
					<div class="col-sm-4">
						<c:if test="${command.linkMasterDTO.temp == 'local'}">
							<label class="radio-inline"><form:radiobutton path="linkMasterDTO.linkRadioButton"
								id="linkRadioButton2" name="linkRadioButton2" value="external"
								onclick="chkLinkType()" />
							<spring:message code="admin.qlFormExternalLink" />
							</label>
							<label class="radio-inline">
							<form:radiobutton path="linkMasterDTO.linkRadioButton"
								id="linkRadioButton1" name="linkRadioButton1" checked="checked"
								onclick="chkLinkType();" value="${command.linkMasterDTO.temp}" />
							<spring:message code="admin.qlFormLocalLink" />
							</label>
						</c:if>
						<c:if test="${command.linkMasterDTO.temp == 'external'}">
							<label class="radio-inline"><form:radiobutton path="linkMasterDTO.linkRadioButton"
								id="linkRadioButton2" name="linkRadioButton2"
								value="${command.linkMasterDTO.temp}" checked="checked"
								onclick="chkLinkType()" />
							<spring:message code="admin.qlFormExternalLink" />
							</label>
							<label class="radio-inline">
							<form:radiobutton path="linkMasterDTO.linkRadioButton"
								id="linkRadioButton1" name="linkRadioButton1"
								onclick="chkLinkType();" value="local" />
							<spring:message code="admin.qlFormLocalLink" />
							</label>
						</c:if>
					</div>
				</div>
				<div class="form-group">
					<label class="control-label col-sm-2 required-control" for="linkPath">
						<spring:message code="admin.qlFormLink" />
					</label>
					<div class="col-xs-4">
						<apptags:inputField fieldPath="linkMasterDTO.exLink" cssClass="form-control col-xs-3 mandColorClass" hasId="true" isReadonly="true" />
						<form:hidden path="linksMaster.exLink" id="exLink2"/>
						<apptags:inputField fieldPath="linksMaster.linkPath" maxlegnth="100" cssClass="form-control col-xs-9 mandColorClass" hasId="true" isDisabled="" />
					</div>
					
					<label class="control-label col-sm-2 required-control" for="isLinkModify"><spring:message
							code="admin.isHighlighted" text="Is Highlighted" /> :</label>
					<div class="col-sm-4">
						<form:select cssClass=" form-control"
							path="linksMaster.isLinkModify" id="isLinkModify">
							<form:option value="null"> <spring:message
							code="Select" text="Select" /></form:option>
							<form:option value="T"> <spring:message code="admin.true" text="True" /></form:option>
							<form:option value="F"> <spring:message code="admin.false" text="False" /></form:option>
						</form:select>						
					</div>
				</div>
				<div class="form-group padding-top-10" id="AdminFaqCheker">				
					<div class="col-sm-12 text-center">
                     <form:radiobutton path="entity.chekkerflag" name="radiobutton" value="Y" class="radiobutton"/> <spring:message code="Authenticate" text="Authenticate" />
                       <form:radiobutton path="entity.chekkerflag" name="radiobutton" value="N" class="radiobutton"/><spring:message code="Reject" text="Reject" />
	                </div>					
                       
				</div>				
				
				<div class="text-center padding-top-10">
					<apptags:submitButton
						entityLabelCode="eip.admin.master.quickLinkForm"
						isChildButton="false" successUrl="AdminQuickLink.html"
						cssClass="btn btn-success AdminFaqbutton" />
						<apptags:submitButton
						entityLabelCode="eip.admin.master.quickLinkForm"
						isChildButton="false" successUrl="AdminQuickLink.html?AdminFaqCheker"
						cssClass="btn btn-success AdminFaqChekerbutton" />
<!-- 					<input type="reset" id="Reset" class="btn btn-warning" value="Reset"/> -->
				
					<c:if test="${command.mode eq 'A'}">
					<input type="button" value="<spring:message code="rstBtn"/>" onclick="resetFormPub(frmAdminQuickLinkForm)" class="btn btn-warning"></input>
					</c:if>
					<input type="button" class="btn btn-danger" id="AdminFaqback"
						value="<spring:message code="portal.common.button.back" />"
						onclick="closebox('','AdminQuickLink.html')">
					<input type="button" class="btn btn-danger" id="AdminFaqChekerback"
						value="<spring:message code="portal.common.button.back" />"
						onclick="closebox('','AdminQuickLink.html?AdminFaqCheker')">	
				</div>
			</form:form>
		</div>
	</div>
</div>
