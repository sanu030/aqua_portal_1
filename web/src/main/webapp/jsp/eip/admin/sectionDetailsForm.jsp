<%@ taglib tagdir="/WEB-INF/tags" prefix="apptags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<script src="assets/libs/ckeditor/ckeditor.js"></script>
<script src="assets/libs/ckeditor/adapters/jquery.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>

<script type="text/javascript">
	$(document).ready(function() {
		  $(".datepicker").datepicker({		     	
		        dateFormat: 'dd/mm/yy'
				
	 		}); 
		  
		$('#String1').ckeditor({skin : 'bootstrapck'});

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
			$("#AdminAdd").hide();
			
			$(".radiobutton").click(function() {
				 if( $(this).is(":checked") ){
			            var val = $(this).val(); 
			            if( val =='Y'){
			            	  $("#Rejction").hide();
			            	  $("#Rejction").val('');
			            	}else
			            	{
			            	 $("#Rejction").show();
			            	}
			        };
		    });
			
			/* if($("input:radio:checked").val()=='Y'){
				$("#AdminFaqCheker").show();
	         }
			if($("input:radio:checked").val()=='N'){
				$("#AdminFaqCheker").show();
				} */
			}else 
				{
				//$("#AdminFaqCheker").hide()
				$("#chekkerflag1").val("N");
				$(".AdminFaqbutton").show();
				$(".AdminFaqChekerbutton").hide();
				$("#AdminFaqChekerback").hide();
				$("#AdminFaqback").show();
				$("#AdminAdd").show();
				 $(".radiobutton").prop('disabled',true);
				 $(".radiobutton").removeClass('mandClassColor');
				 $(".radiobutton").addClass('disablefield');
				/* if($("input:radio:checked").val()=='Y'){
					$("#AdminFaqCheker").show();
					 $(".radiobutton").prop('disabled',true);
					 $(".radiobutton").removeClass('mandClassColor');
					 $(".radiobutton").addClass('disablefield');
		         }
				
				if($("input:radio:checked").val()=='N'){
					$("#AdminFaqCheker").show();
					 $(".radiobutton").prop('disabled',true);
					 $(".radiobutton").removeClass('mandClassColor');
					 $(".radiobutton").addClass('disablefield');
					} */
			}
});

	$(document).ready(function() {
		$('#String2').ckeditor({skin : 'bootstrapck'});
	});
	
	function resetForm1(resetBtn) {
		
		cleareFile(resetBtn);
		if (resetBtn && resetBtn.form) {
			$('div[id*=profile_img_path]').html('');
			$('.alert').hide();
			$('div').removeClass("has-success has-error");
			$('#SectionDetails').find('input:text,textarea').val('');
		};
	}
</script> 
<script>


  $(document).ready(function() {  	
  		$(".form-elements .element label").filter(function () {
  	    if ($.trim($(this).text()) == "{mel :") {
  	    	$(this).next('span').children('input').removeClass('fontfix');
  	    }
	    if ($.trim($(this).text()) == "{-mel :") {
	   	$(this).next('span').children('input').removeClass('fontfix');
	   }
	if ($.trim($(this).text()) == "{melAayDI :") {
	  	$(this).next('span').children('input').removeClass('fontfix');
	  }
	if ($.trim($(this).text()) == "{meLa AayDI :") {
	  	$(this).next('span').children('input').removeClass('fontfix');
	  }
	if ($.trim($(this).text()) == "{-mel AayDI :") { 
	  	$(this).next('span').children('input').removeClass('fontfix');
	  }
  	    
  	   }); 
  		
  		
  		
  		
  		$("table.gridtable tr th").filter(function() {
  		  if ($.trim($(this).text()) == "{mel") {
  		    $(this).addClass('fontfix');
  		    $('table.gridtable tr td:nth-child(' + ($(this).index() + 1) + ')').children('a').addClass('arial')
  		  }

  		  if ($.trim($(this).text()) == "{-mel") {
  		    $(this).addClass('fontfix');
  		    $('table.gridtable tr td:nth-child(' + ($(this).index() + 1) + ')').children('a').addClass('arial')
  		  }

  		  if ($.trim($(this).text()) == "{melAayDI") {
  		    $(this).addClass('fontfix');
  		    $('table.gridtable tr td:nth-child(' + ($(this).index() + 1) + ')').children('a').addClass('arial')
  		  }

  		  if ($.trim($(this).text()) == "{meLa AayDI") {
  		    $(this).addClass('fontfix');
  		    $('table.gridtable tr td:nth-child(' + ($(this).index() + 1) + ')').children('a').addClass('arial')
  		  }

  		  if ($.trim($(this).text()) == "{-mel AayDI") {
  		    $(this).addClass('fontfix');
  		    $('table.gridtable tr td:nth-child(' + ($(this).index() + 1) + ')').children('a').addClass('arial')
  		  }

  		});

  			
  			
  			 
  			
		
		
		
		
		

$('.decimal').keyup(function(){
    var val = $(this).val();
    if(isNaN(val)){
         val = val.replace(/[^0-9]./g,'');

         if(val.split('.').length>2) 
             val =val.replace(/\.+$/,"");

         $(this).val("0.0");
    }
    else
    {
    	$(this).val(val); 
    }
});
});



function deleteUploadFileFromEIP(obj,fileName,cnt,del)
{
	
var formName	=	findClosestElementId(obj,'form');

   var theForm	=	'#'+formName;
		
		var url	=	$(theForm).attr('action');
		
		url=url.split("?");

		var data = "fileName="+fileName+"&del="+del;
		
		
		var mainUrl=url[0]+'?DeleteImage';
		
		__doAjaxRequest(mainUrl, 'post', data , false,'json');
           
		if(del=='image')
			{
			 $("#id_"+cnt).hide(); 
			
			}
		else if(del=='video')
			{
		   $("#videoId_"+cnt).hide();
			}
		else
		{
	  	 $("#filid_"+cnt).hide();
		}
		   $("#fileupload").show();
		
}
$(document).ready(function() { 
	


	
	 $( "#String1" ).blur(function() {
		 
		
		 
	console.log("hellooooo");
    var post  =  $( "#String1").val();	
    var firstimg =  $(post ).find("img:first").attr("src");
    var second =  $(post ).find("img:eq(1)").attr("src");
    var third =  $(post ).find("img:eq(2)").attr("src");
    var fourth =  $(post ).find("img:eq(3)").attr("src");
    var five =  $(post ).find("img:eq(4)").attr("src");
    var res = post.replace($(post ).find("img:eq(0)").attr("src"),firstimg+"\\"); 
    post = res;
    var post = post.replace($(post ).find("img:eq(1)").attr("src"),second+"\\");
    var post = post.replace($(post ).find("img:eq(2)").attr("src"),third+"\\");
    var post = post.replace($(post ).find("img:eq(3)").attr("src"),fourth+"\\");
    var post = post.replace($(post ).find("img:eq(4)").attr("src"),five+"\\");
    $( "#String1" ).val(post);
  
    var res ;
    var count= 0 ; 
    $(post ).find("img").each(function () {
		  var curSrc = $(this).attr('src');
		  post =post.replace('src="','src=\\"');
		  $( "#String1" ).val(post);
		 
		});
   
	});

});


   


</script>



<apptags:breadcrumb></apptags:breadcrumb>


<div class="content animated slideInDown">
      <div class="widget">
        <div class="widget-header">
          <h2><strong><spring:message code="section.header" text="section.header"/></strong></h2>
        </div> 
     <div class="widget-content padding">   
<div class="clearfix" id="content">
<c:choose>
	<c:when test="${command.listMode}"> 
		<div class="text-center btn_fld padding-bottom-10">
			<input type="button" class="css_btn btn btn-info" id="AdminAdd" value="<spring:message code="portal.common.button.add" />" onclick="return openForm('SectionDetails.html','AddDetails');" />
			<%-- <input type="button" class="css_btn btn btn-danger" onclick="closebox('','SectionDetails.html')" value="<spring:message code="portal.common.button.back" />"> --%>
			<a href="SectionDetails.html" class="btn btn-danger" id="AdminFaqback"><spring:message code="portal.common.button.back" /></a>
			<a href="SectionDetails.html?AdminFaqCheker" class="btn btn-danger" id="AdminFaqChekerback"><spring:message code="portal.common.button.back" /></a>
		</div>
		<c:set var="colSpan" value="1"/>
		<c:set var="detailsList" value="${command.tableDetails}"/>
		<c:if test="${command.section.subLinkFieldMappings.size() gt 0}">
		<div class="table-responsive">
		<table class="table table-bordered table-striped" >
			<tr>
			<c:forEach items="${detailsList.get(0)}" var="lookUp">
			 <c:choose>
			 <c:when test="${fn:contains(lookUp.lookUpType, 'rg')}">
				<th class="fontfix">${lookUp.lookUpDesc}</th>
				<c:set var="colSpan" value="${colSpan+1}"/>
				</c:when>
				<c:otherwise>
				<th>${lookUp.lookUpDesc}</th>
				<c:set var="colSpan" value="${colSpan+1}"/>
				</c:otherwise>
				 </c:choose> 
			</c:forEach>
				<th><spring:message code="grid.edit" text="EDIT"/> / <spring:message code="SectionDetail.delete" text="SectionDetail.delete" /> </th>
			</tr>
			
			
			<c:choose>
				<c:when test="${fn:length(detailsList.get(1)) > 0 }">
					<c:set var="temp" value="0"/>
					<tr>
					<c:forEach items="${detailsList.get(1)}" var="lookUp" varStatus="status">
						<td><a href="javascript:void(0);" onclick="editDetails('${lookUp.lookUpId}')">${lookUp.lookUpDesc}</a></td>
						<c:set var="temp" value="${temp+1}"/>
						<c:if test="${temp == ((colSpan-1))}">
							<td>
						<a href="javascript:void(0);" onclick="editDetails('${lookUp.lookUpId}')" style="display:inline-block;"><img alt="Edit" title="Edit" src="css/images/edit.png" width="17"/></a>
								<form action="SectionDetails.html" method="post" class="form" style="display:inline-block;"  id="frmSectionDetails${lookUp.lookUpId}" name="frmSectionDetails${lookUp.lookUpId}">
								<a 	href="javascript:void(0);" title="Delete"
									onclick="return deleteElementForLink('frmSectionDetails${lookUp.lookUpId}','DeleteDetail',${lookUp.lookUpId});">
									<img alt="Delete" title="Delete" src="css/images/delete.png" width="17"/>
								</a>
								<input type="hidden" name="rowId" id="rowId${lookUp.lookUpId}" value="${lookUp.lookUpId}"/>
								</form>
							</td>
							</tr>
							<c:set var="temp" value="0"/>
						</c:if>
					</c:forEach>
				</c:when>
				<c:otherwise>
					<tr>
						<td colspan="${colSpan}"><spring:message code="SectionDetails.NoRow" text="SectionDetails.NoRow" /></td>
					</tr>
				</c:otherwise>
			</c:choose>
			
		</table>
		</div>
		</c:if>
	
	</c:when>
	
	<c:otherwise>
		<form:form action="SectionDetails.html" name="SectionDetails" method="post" enctype="multipart/form-data" class="form-horizontal">
			
			<jsp:include page="/jsp/tiles/validationerror.jsp"/>
			<form:hidden path="entity.subLinkMaster.checkerFlag1" id="chekkerflag1" />
			<form:hidden path="isChecker" id="isCheckerFlag"/>
			<c:forEach items="${command.section.subLinkFieldMappings}" var="subLinkFieldMap">
			<c:if test="${subLinkFieldMap.isDeleted eq 'N'}">
				
				<c:set var="ele" value="${fn:toLowerCase(subLinkFieldMap.filedNameMap)}"/>
				<c:set var="star" value="" />
					<c:set var="imgpath" value="${command.imgpath} " />
				<c:if test="${subLinkFieldMap.isMandatory eq 'Y'}">
					<c:set var="star" value="*" />
				</c:if>
				<c:choose>
					<c:when test="${subLinkFieldMap.fieldType==MainetConstants.TEXT_FIELD or subLinkFieldMap.fieldType==MainetConstants.TEXT_AREA or subLinkFieldMap.fieldType==MainetConstants.DATE_PICKER or subLinkFieldMap.fieldType==MainetConstants.TEXT_AREA_HTML  }">
						 <c:if test="${subLinkFieldMap.fieldType==MainetConstants.TEXT_FIELD}">
								<c:set var="maxlengthprop" value="150"></c:set>
						</c:if>
						
						<c:if test="${subLinkFieldMap.fieldType==MainetConstants.TEXT_AREA}">						
							<c:set var="maxlengthprop" value="2000"></c:set>						
						</c:if>
						<c:if test="${subLinkFieldMap.fieldType==MainetConstants.TEXT_AREA_HTML}">
					       <input type ="hidden" name="fieldType" value="${subLinkFieldMap.fieldType}">
						 <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="img_path" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true"  randNum="${command.getUUIDNo()}" validnFunction="" maxFileCount="1" />
						 <div class="row padding-bottom-10">
							 <div class="col-sm-6">
								 <label><spring:message code="section.add.english" text="Add Section in English"/></label>													
							     <textarea id="String1" name="String1" required="required" >${String1}</textarea>
						     </div>
						     <div class="col-sm-6">
							     <label><spring:message code="section.add.hindi" text="Add Section in Hindi"/></label>
							     <textarea id="String2" name="String2" required="required" >${String2}</textarea>
						     </div>
					     </div>
					     <div class="form-group">
						       
	   								<label class="col-sm-2 control-label"><spring:message code="section.add.uploadPath" text="Upload Path"/></label>
	   								<div class="col-sm-4">					     	
	  									 <input type="text" readonly="readonly" value="${command.uploadPath}" class="form-control">
	  								</div>
					     </div>
						</c:if>	
							
						<c:if test="${subLinkFieldMap.fieldType !=MainetConstants.TEXT_AREA_HTML}">		
						 <div class="form-group">
						<apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="form-control" fieldPath="entity.${ele}" labelCode="${subLinkFieldMap.fieldNameEn}" labelCodeRg="${subLinkFieldMap.fieldNameRg}" isMandatory="${subLinkFieldMap.isMandatory eq 'Y'}" maxlength="${maxlengthprop}" />
						</div> 
						</c:if>	
					</c:when>
					<c:otherwise>
						<div class="form-group">
	
								<c:set var="showFileNameHTMLId" value="false"/>
								<c:if test="${subLinkFieldMap.fieldType==MainetConstants.ATTACHMENT_FIELD or subLinkFieldMap.fieldType==MainetConstants.PROFILE_IMG or subLinkFieldMap.fieldType==MainetConstants.VIDEO}">
							              <c:choose>
							             <c:when  test="${subLinkFieldMap.fieldType=='6'}">
												     	<c:set var="del" value="video"></c:set>
												     	<c:if test="${command.mode eq 'Edit'}">
												      <div class ="">
												      <c:if test="${not empty command.videoName}">
												     	  <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="video_path" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true"  randNum="${command.getUUIDNo()}" validnFunction="filterVideo" />
												          <c:forEach items="${command.videoName}" var="Namelist" varStatus="sts">
												         	<c:set var="count" value="${sts.count}"/>
												     		 <div id="videoId_${count}"> 
												          		<p>${Namelist}<img src="css/images/close.png" width="17" title='Delete File' onclick="deleteUploadFileFromEIP(this,'${Namelist}','${count}','${del}')"> </p> 
													        </div> 
													    </c:forEach>
													    </c:if>
													    <c:if test="${empty command.videoName}">
													    <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="entity.${ele}" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true"  randNum="${command.getUUIDNo()}" validnFunction="filterVideo" />
													    </c:if>
													  </div>
													    </c:if>
													  <c:if test="${command.mode ne 'Edit'}">
												     	  <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="entity.${ele}" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true"  randNum="${command.getUUIDNo()}" validnFunction="filterVideo" />
												      
													    </c:if>
													
							             
							             </c:when>
							              <c:otherwise>
													<c:choose>
														<c:when test="${subLinkFieldMap.fieldType==MainetConstants.ATTACHMENT_FIELD}">
															<c:set var="del" value="file"></c:set>
														<c:if test="${command.mode eq 'Edit'}">
														<div class ="">
														<c:if test="${not empty command.attName}">
												     	    <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="att_path" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true" validnFunction="pdfWordExcelvalidn" randNum="${command.getUUIDNo()}" />
												          <c:forEach items="${command.attName}" var="Attlist" varStatus="sts">
												         	<c:set var="count" value="${sts.count}"/>
												     		 <div id="filid_${count}"> 
												          		<p>${Attlist}<img src="css/images/close.png" width="17" title='Delete File' onclick="deleteUploadFileFromEIP(this,'${Attlist}','${count}','${del}')"> </p> 
													        </div> 
													    </c:forEach>
													    </c:if>
													    <c:if test="${empty command.attName}">
													    <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="entity.${ele}" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true" validnFunction="pdfWordExcelvalidn" randNum="${command.getUUIDNo()}" />
													    </c:if>
													    </div>
													    </c:if>
														<c:if test="${command.mode ne 'Edit'}">
															<apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="entity.${ele}" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true" validnFunction="pdfWordExcelvalidn" randNum="${command.getUUIDNo()}" />
														</c:if>
															
														
														
														</c:when>
													<c:otherwise>
										
												<c:if test="${command.secType ne command.getLookUpId('PHOTO')}"> 
												<c:choose>
													<c:when test="${command.mode eq 'Edit'}">
													<c:set var="del" value="image"></c:set>
													<c:if test="${not empty command.imgName}">
												       <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="img_path" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true"  randNum="${command.getUUIDNo()}" validnFunction="filterImage" maxFileCount="1" />
													<c:forEach items="${command.imgName}" var="Namelist" varStatus="sts">
												         	<c:set var="count" value="${sts.count}"/>
												     		 <div id="id_${count}"> 
												     	 <p>${Namelist}<img src="css/images/close.png" width="17" title='Delete File' onclick="deleteUploadFileFromEIP(this,'${Namelist}','${count}','${del}')"> </p> 
													        </div> 
													    </c:forEach>
													    </c:if>
													    <c:if test="${empty command.imgName}">
													     <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="entity.${ele}" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true"  randNum="${command.getUUIDNo()}" validnFunction="filterImage" maxFileCount="1"/>
													    </c:if>
													    
												        </c:when>
												     <c:otherwise>
												    <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="entity.${ele}" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true"  randNum="${command.getUUIDNo()}" validnFunction="filterImage" maxFileCount="1"/>
												   </c:otherwise>
												    </c:choose>
												     </c:if>
												     <c:if test="${command.secType eq command.getLookUpId('PHOTO')}"> 
												     
												     	<c:set var="del" value="image"></c:set>
												     	<c:if test="${command.mode eq 'Edit'}">
												        <div class =""> 
												         <c:if test="${not empty command.imgName}">
												     	    <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="img_path" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true"  randNum="${command.getUUIDNo()}" validnFunction="filterImage" />
												          <c:forEach items="${command.imgName}" var="Namelist" varStatus="sts">
												         	<c:set var="count" value="${sts.count}"/>
												     		 <div id="id_${count}"> 
												          		<p>${Namelist}<img src="css/images/close.png" width="17" title='Delete File' onclick="deleteUploadFileFromEIP(this,'${Namelist}','${count}','${del}')"> </p> 
													        </div> 
													    </c:forEach>
													    </c:if>
													    <c:if test="${empty command.imgName}">
													     <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="entity.${ele}" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true"  randNum="${command.getUUIDNo()}" validnFunction="filterImage" fileSize="20000" maxFileCount="1"/>
													    </c:if>
													    </div>
													    </c:if>
													  <c:if test="${command.mode ne 'Edit'}">
													  <div class =""> 
													     
													      <apptags:formField fieldType="${subLinkFieldMap.fieldType}" cssClass="mandClassColor empname subsize" fieldPath="entity.${ele}" labelCode="${subLinkFieldMap.fieldNameEn}"  showFileNameHTMLId="true"  randNum="${command.getUUIDNo()}" validnFunction="filterImage" fileSize="20000" maxFileCount="1"/>
													   </div>
													    </c:if>
													</c:if>
													
												     </c:otherwise>
													</c:choose>
											</c:otherwise>
									</c:choose>	
													
								</c:if>

						</div>
					</c:otherwise>
				</c:choose>
			</c:if>
				
			</c:forEach>
			<c:if test="${command.subLinkMaster.isArchive eq 'Y'}">
				<label class="control-label col-sm-2 required-control">
					<spring:message code="admin.publicNotice.ValidityDate" />
				</label>
				<div class="col-sm-4">
					<apptags:dateField cssClass=" form-control empname subsize" datePath="entity.validityDate" fieldclass="datepicker" readonly="false"></apptags:dateField>
				</div>
			</c:if>
			<div class="form-group" id="yoyo">
						<label class="col-sm-2 control-label"><spring:message code="eip.secDetOrd" text="Section Detail Order"/></label>
						<div class="col-sm-4">
							<form:input path="entity.subLinkFieldDtlOrd" cssClass=" hasNumber form-control"/>
						</div>
			</div>
			
			<div class="form-group padding-top-10" id="AdminFaqCheker">				
					<div class="col-sm-12 text-center">
                      
                       <form:radiobutton path="entity.chekkerflag" name="radiobutton" value="Y" class="radiobutton"/> <spring:message code="Authenticate" text="Authenticate" />
                       <form:radiobutton path="entity.chekkerflag" name="radiobutton" value="N" class="radiobutton"/> <spring:message code="Reject" text="Reject" />
	                </div>					
				</div> 
				
			<div class="text-center margin-top-10" >
				<apptags:submitButton entityLabelCode="Details"  cssClass="btn btn-success" successUrl="SectionDetails.html" actionParam="SaveDetail"/>
				<input type="button" class="btn btn-warning" value="<spring:message code="rstBtn"/>" onclick="resetForm1(this)" >
				<input type="button" class="btn btn-danger" value="<spring:message code="section.cancelElement" text="section.cancelElement"/>" onclick="return goBack();"/>
			</div>
			
		</form:form>
		
	</c:otherwise>
	
</c:choose>
</div>
 </div>
 </div>
 </div>
