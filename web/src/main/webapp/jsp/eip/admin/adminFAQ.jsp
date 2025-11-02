<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>


<%
	response.setContentType("text/html; charset=utf-8");
%>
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
			$(".radiobutton").prop('disabled',true);
			 $(".radiobutton").removeClass('mandClassColor');
			 $(".radiobutton").addClass('disablefield');
		}
 
});
function resetFormPub(obj)
{

	$('.error-div').remove();
//     $("#frmAdminFAQ").closest('form').find("input[type=text], textarea").val("");

 $(':input','#frmAdminFAQ')
    .not(':button, :submit, :reset, :hidden')
    .val('')
    .removeAttr('checked')
    .removeAttr('selected');
   $('select').prop('selectedIndex',0);
    
	return false; 
	
	
}
  
</script>
  
    <script>

    function resetForm(resetBtn) {

    	cleareFile(resetBtn);
    	
    	if (resetBtn && resetBtn.form) {
    		
    		$('[id*=file_list]').html('');
    		$('.error-div').remove();
    		resetBtn.form.reset();
	
    		
    	};
    	$('.form-control').val("");
    }
  
       function countChar(val) {
    	 var maxlength=val.getAttribute("maxlength");
        var len = val.value.length;
     $('.charsRemaining').next('P').text(maxlength - len);
       
      }; 



        
    </script>
  </head>
<apptags:breadcrumb></apptags:breadcrumb>

<div class="content">
	<div class="widget">
		<div class="widget-header">
			<h2>
				<spring:message code="admin.adminFAQHeader" />
			</h2>
		</div>
		<div class="widget-content padding">
			<!--Add Section Strat Here-->
			<form:form action="AdminFAQ.html" name="frmAdminFAQ" id="frmAdminFAQ"
				class="form-horizontal">
		<div class="error-div">
				<jsp:include page="/jsp/tiles/validationerror.jsp" />
		</div>
		<form:hidden path="isChecker" id="isCheckerFlag"/>
		<form:hidden path="chekkerflag" id="chekkerflag1"/>
				<div class="form-group">
					<label class="col-sm-2 control-label" for="entity.questionEn"><spring:message
							code="admin.questionEn" text="Question(ENG)" /><span class="mand">*</span></label>
					<div class="col-sm-10">
						<form:textarea path="entity.questionEn" maxlength="250"
							cssClass=" form-control mandColorClass empname maxsize" rows="4" onkeyup="countChar(this)" onfocus="countChar(this)"/>
						 <p class="charsRemaining" id="P2"><spring:message
							code="characters.remaining" text="characters remaining" /></p>
						 <p class="charsRemaining"></p> 
					
					</div>
				 	<!-- <p class="charsRemaining" id="P2">characters remaining</p>  -->
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="entity.answerEn"><spring:message
							code="admin.ansEn" text="Answer(ENG)" /><span class="mand">*</span></label>
					<div class="col-sm-10">
						<form:textarea path="entity.answerEn" maxlength="500"
							cssClass=" form-control mandColorClass empname maxsize" rows="4" onkeyup="countChar(this)"  onfocus="countChar(this)"/>
						<!-- <p class="charsRemaining">characters remaining</p> -->
					 <p class="charsRemaining" id="P2"><spring:message
							code="characters.remaining" text="characters remaining" /></p> 
					   <p class="charsRemaining"></p> 
					</div>

				</div>
				<div class="form-group">
					<label class="col-sm-2 control-label" for="entity.questionReg"><spring:message
							code="admin.questionReg" text="Question(REG)" /><span
						class="mand">*</span></label>
					<div class="col-sm-10">
						<form:textarea path="entity.questionReg" maxlength="1000"
							cssClass=" form-control mandColorClass empname maxsize" rows="4"  onkeyup="countChar(this)" onclick="countChar(this)" />
						 <p class="charsRemaining" id="P3"><spring:message
							code="characters.remaining" text="characters remaining" /></p> 
					   <p class="charsRemaining"></p> 
					</div>
				</div>

				<div class="form-group">
					<label class="col-sm-2 control-label" for="entity.answerReg"><spring:message
							code="admin.ansReg" text="Answer(REG)" /><span class="mand">*</span></label>
					<div class="col-sm-10">
						<form:textarea path="entity.answerReg" maxlength="1000"
							cssClass="form-control mandColorClass empname maxsize" rows="4"   onkeyup="countChar(this)" onclick="countChar(this)" />
					   <p class="charsRemaining" id="P4"><spring:message
							code="characters.remaining" text="characters remaining" /></p> 
					   <p class="charsRemaining"></p> 
					  
					</div>
				</div>
				<div class="form-group padding-top-10" id="AdminFaqCheker">
					<div class="col-sm-12 text-center">
						<form:radiobutton path="entity.chekkerflag" name="radiobutton"
							value="Y" class="radiobutton" />
						<spring:message code="Authenticate" text="Authenticate" />
						<form:radiobutton path="entity.chekkerflag" name="radiobutton"
							value="N" class="radiobutton" />
						<spring:message code="eip.dept.auth.reject" text="Reject" />
					</div>
				</div>
				<div class="text-center padding-top-10">
					<apptags:submitButton successUrl="AdminFAQSearch.html" entityLabelCode="Admin FAQ" cssClass="btn btn-success AdminFaqbutton"  />
					<apptags:submitButton successUrl="AdminFAQSearch.html?AdminFaqCheker" entityLabelCode="Admin FAQ" cssClass="btn btn-success AdminFaqChekerbutton"  />
					<!-- <button type="Reset" class="btn btn-warning"></button> -->
					<c:if test="${command.mode eq 'A'}">
					<input type="button" value="<spring:message code="rstBtn"/>" onclick="resetFormOnAdd(frmAdminFAQ)" class="btn btn-warning"></input>
					</c:if>
					<a href="AdminFAQSearch.html" class="btn btn-danger" id="AdminFaqback"><spring:message code="bckBtn" text="Back" /></a>
					<a href="AdminFAQSearch.html?AdminFaqCheker" class="btn btn-danger" id="AdminFaqChekerback"><spring:message code="bckBtn" text="Back" /></a>
				</div>
			</form:form>
		</div>
	</div>
</div>
