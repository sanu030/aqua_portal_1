<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<link rel="shortcut icon" href="../assets/img/favicon.ico">
<meta name="viewport"
	content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />


<script type="text/javascript" src="js/eip/admin/adminAboutUs.js"></script>
<script type="text/javascript">


	
$(document).ready(function(){
	$(".charsRemaining").hide();
	var pathname  = document.URL ;
	var txt ="AdminFaqCheker";
	if(pathname.indexOf(txt) > -1) {
		$("#AdminFaqCheker").show()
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
		
		
		if($("input:radio:checked").val()=='Y')
         {
			$("#AdminFaqCheker").show();
			
         }
		
		if($("input:radio:checked").val()=='N')
			{
			$("#AdminFaqCheker").show();
			
			}
		
	
		}
	   else {
			$("#AdminFaqCheker").hide()
			$("#chekkerflag1").val("N");
			$(".AdminFaqbutton").show();
			$(".AdminFaqChekerbutton").hide();
			$("#AdminFaqChekerback").hide();
			$("#AdminFaqback").show();
			if($("input:radio:checked").val()=='Y')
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
				}
		}
	$( ".btn-warning").click(function() {
	
		 $('.form-control').val("");
		});		
	
	
});

function countChar(val) {
	var maxlength=val.maxLength; 
	
    var len = val.value.length;
    if (len >= maxlength) {
      val.value = val.value.substring(0, maxlength);
    } else {
    	
    	$('.charsRemaining').next('P').text(maxlength - len);
    	$(this).siblings(".charsRemaining").show();
    }
  }; 

</script>

<apptags:breadcrumb></apptags:breadcrumb>

<div id="content" class="content">
	<div class="widget">
		<div class="widget-header">
			<h2><spring:message code="eip.admin.aboutUs.title" />
				
			</h2>
		</div>
		<apptags:helpDoc url="AdminAboutUs.html"></apptags:helpDoc>	
		<div class="widget-content padding">
		<div class="mand-label clearfix"><span><spring:message code="MandatoryMsg" /></span></div>
		
		<form:form method="POST" action="AdminAboutUs.html" name="adminAboutUsFrm" id="adminAboutUsFrmCheker" class="form-horizontal">
			
			<jsp:include page="/jsp/tiles/validationerror.jsp" />
			<form:hidden path="chekkerflag" id="chekkerflag1" />
			<c:if test="${not empty ABOUTUS_MSG}">
				<div class="message text-center">
					<b class="text-large text-red padding-left-5"> <p> ${ABOUTUS_MSG}</p></b>
				</div>
			</c:if>
			<input type="hidden" value="${userSession.languageId}" id="langIDForDiv" />
			
			<div class="form-group">
				<label class="col-sm-2 control-label required-control">
					<spring:message code="eip.admin.aboutUs.descriptionEnPara1" />
				</label>
				<div class="col-sm-10">

					<form:textarea cssClass="form-control" path="adminAboutUs.descriptionEn" rows="6" maxlength="3000" required ="true" id="descriptionEn" onkeyup="countChar(this)" onfocus="countChar(this)"/>

					<p class="charsRemaining" id="P3"><spring:message code="characters.remaining" text="characters remaining"/></p> 
					<p class="charsRemaining"></p> 
				</div>
			</div>


			<div class="form-group">
				<label class="col-sm-2 control-label required-control"> 
					<spring:message code="eip.admin.aboutUs.descriptionEnPara2" />
				</label>
				<div class="col-sm-10">

					<form:textarea cssClass="form-control" path="adminAboutUs.descriptionEn1" rows="6" maxlength="3000" required ="true" onkeyup="countChar(this)" onfocus="countChar(this)"/>

					<p class="charsRemaining" id="P3"><spring:message code="characters.remaining" text="characters remaining"/></p> 
					<p class="charsRemaining"></p> 
				</div>
			</div>


			<div class="form-group">
				<label class="col-sm-2 control-label required-control">
					<spring:message code="eip.admin.aboutUs.descriptionRegPara1" />
				</label>
				<div class="col-sm-10">

					<form:textarea cssClass="form-control" path="adminAboutUs.descriptionReg" rows="6"  maxlength="4000" required ="true" onkeyup="countChar(this)" onfocus="countChar(this)"/>

					<p class="charsRemaining" id="P3"><spring:message code="characters.remaining" text="characters remaining"/></p> 
					<p class="charsRemaining"></p> 
				</div>
			</div>


			<div class="form-group">
				<label class="col-sm-2 control-label required-control">
					<spring:message code="eip.admin.aboutUs.descriptionRegPara2" /></label>
				<div class="col-sm-10">

					<form:textarea cssClass="form-control" path="adminAboutUs.descriptionReg1" rows="6" maxlength="4000" required ="true" onkeyup="countChar(this)" onfocus="countChar(this)" />

					<p class="charsRemaining" id="P3"><spring:message code="characters.remaining" text="characters remaining"/></p> 
					<p class="charsRemaining"></p> 
				</div>
			</div>
			
			
				
				<div class="form-group" id="AdminFaqCheker">				
					<div class="col-sm-12 text-center">
                    
                       <form:radiobutton path="adminAboutUs.chekkerflag" name="radiobutton" value="Y" class="radiobutton"/> <spring:message code="Authenticate" text="Authenticate" />
                       <form:radiobutton path="adminAboutUs.chekkerflag" name="radiobutton" value="N" class="radiobutton"/><spring:message code="Reject" text="Reject" />
	                </div>					
				</div>
				

			<div class="text-center padding-top-10">
				<apptags:submitButton entityLabelCode="eip.admin.aboutUs.saveBtn" actionParam="save" successUrl="AdminAboutUs.html" cssClass="btn btn-success AdminFaqbutton"></apptags:submitButton>
				<apptags:submitButton entityLabelCode="eip.admin.aboutUs.saveBtn" actionParam="save" successUrl="AdminAboutUs.html?AdminFaqCheker" cssClass="AdminFaqChekerbutton btn btn-success"></apptags:submitButton>
				<%--  <input type="reset" class="btn btn-warning" value="<spring:message code="eip.admin.login.resetBT" />"> --%>
				 <a href="CitizenHome.html" class="btn btn-danger" ><spring:message code="bt.back"/></a>
					
					
			</div>
		</form:form>
	</div>
</div>
</div>
