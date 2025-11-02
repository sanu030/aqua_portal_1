<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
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

function resetFormOnAdd(obj)
{
	$('.error-div').remove();
	$('.alert').remove();
	$('[id*=file_list]').html('');
    $(':input',obj)
    .not(':button, :submit, :reset, :hidden')
    .val('')
    .removeAttr('checked')
    .removeAttr('selected');
    $('select').val(0);
	return false; 
}

</script>	

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content">
<div class="widget animated slideInDown">
    <div class="widget-header">
      <h2><spring:message code="eipAdminHomeImages.breadcrumb"/></h2>
       <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a> </div>
    </div>
  
<div class="widget-content padding">
     <div class="mand-label">
					<span><spring:message code="MandatoryMsg" text="MandatoryMsg" /></span>
				</div>
  <c:choose>
    <c:when test="${command.flag eq 'S'}">
      <form:form action="EIPHomeImages.html" name="frmMasterForm" id="frmMasterForm" class="form-horizontal">
       <div class="error-div"> 
        <jsp:include page="/jsp/tiles/validationerror.jsp" />
        </div>
       <form:hidden path="entity.chekkerflag1" id="chekkerflag1"/>
       <form:hidden path="isChecker" id="isCheckerFlag"/>
          <c:if test="${command.addMode}">
            <div class="form-group">
              <label class="col-sm-2 control-label required-control" for="entity.hmImgOrder"><spring:message code="eipAdminHomeImages.imageOrder" /></label>
              <c:set var="maxfilecount">
              <spring:message code="landingPage.maxImages" />
              </c:set>
              <div class="col-sm-4">
              <form:select path="entity.hmImgOrder" class="form-control">
                <form:option value="0">
                  <spring:message code="eipAdminHomeImages.selectImageOrder" />
                </form:option>
                <c:forEach begin="1" end="${maxfilecount}" var="i">
                  <form:option value="${i}">${i}</form:option>
                </c:forEach>
              </form:select>
              </div>
              
               </div>
               <div class="form-group">
               		<apptags:input labelCode="eipAdminHomeImages.caption" path="entity.caption" maxlegnth="50"></apptags:input>
               		<apptags:input labelCode="eipAdminHomeImages.caption.reg" path="entity.captionReg" maxlegnth="50"></apptags:input>
               </div>
               
          </c:if>
      
       
        <c:choose>
          <c:when test="${command.addMode}">
            <c:set var="currCount" value="0" />
            <div class="form-group">
              <label class="col-sm-2 control-label" for="entity.imageName"><spring:message code="mayorForm.ProfileImage" text="Profile Image" /><span class="mand">*</span></label>
              <div class="col-sm-4">
                <c:set var="errmsg">
                <spring:message code="file.upload.size" />
                </c:set>
                <apptags:formField fieldType="7" hasId="true"
									fieldPath="entity.imageName" isMandatory="false" labelCode=""
									currentCount="${currCount}" showFileNameHTMLId="true"
									folderName="EIP_HOME" fileSize="COMMOM_MAX_SIZE"
									maxFileCount="CHECK_LIST_MAX_COUNT"
									validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION"
									cssClass="form-control" />
                <p class="help-block text-small"><spring:message code="eip.home.image.size" /> </p>
                <p class="help-block text-small"><spring:message code="eip.announce.fileUploadText" /></p>	
              </div>
            </div>
             <div class ="form-group" id="AdminFaqCheker">				
					<div class="col-sm-12 text-center">
                        <!-- <label class="checkbox-inline" for="chekkerflag1"> -->
                       <form:radiobutton path="entity.makkerchekerflage" name="radiobutton" value="Y" class="radiobutton" /> <spring:message code="Authenticate" text="Authenticate" />
                       <form:radiobutton path="entity.makkerchekerflage" name="radiobutton" value="N" class="radiobutton" /> <spring:message code="Reject" text="Reject" />
                      
	                </div>					
				</div>
          </c:when>
          <c:otherwise>
          <c:choose>
          <c:when test="${command.mode eq 'edit'}">
          <c:set var="currCount" value="0" />
          <div class="form-group">
              <label class="col-sm-2 control-label required-control" for="entity.hmImgOrder"><spring:message code="eipAdminHomeImages.imageOrder" /></label>
              <c:set var="maxfilecount">
              <spring:message code="landingPage.maxImages" />
              </c:set>
              <div class="col-sm-4">
              <form:select path="entity.hmImgOrder" class="form-control">
                <form:option value="0">
                  <spring:message code="eipAdminHomeImages.selectImageOrder" />
                </form:option>
                <c:forEach begin="1" end="${maxfilecount}" var="i">
                  <form:option value="${i}">${i}</form:option>
                </c:forEach>
              </form:select>
              </div>
               </div>
               <div class="form-group">
               		<apptags:input labelCode="eipAdminHomeImages.caption" path="entity.caption" maxlegnth="50"></apptags:input>
               		<apptags:input labelCode="eipAdminHomeImages.caption.reg" path="entity.captionReg" maxlegnth="50"></apptags:input>
               </div>
               
          <div class="form-group">
              <label class="col-sm-2 control-label "> <spring:message code="eipAdminHomeImages.imagesaveLabel" /></label>
             <%--  <div class="col-sm-4"> <img src="./${command.imagesDetail}" class="img-responsive" alt="sliderImage"> </div> --%>
             <div class="col-sm-4">
               <apptags:formField fieldType="7" hasId="true"
									fieldPath="entity.imageName" isMandatory="false" labelCode=""
									currentCount="${currCount}" showFileNameHTMLId="true"
									folderName="EIP_HOME" fileSize="COMMOM_MAX_SIZE"
									maxFileCount="CHECK_LIST_MAX_COUNT"
									validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION"
									cssClass="form-control" />
                <p class="help-block text-small"><spring:message code="eip.home.image.size" /> </p>
                <p class="help-block text-small"><spring:message code="eip.announce.fileUploadText" /></p>	
                 <apptags:filedownload filename="${command.image}" filePath="${command.imagesDetail}" actionUrl="EIPHomeImagesSearch.html?Download"></apptags:filedownload>
            </div>
            </div>
          	   
             <div class ="form-group" id="AdminFaqCheker">				
					<div class="col-sm-12 text-center">
                       
                       <form:radiobutton path="entity.makkerchekerflage" name="radiobutton" value="Y" class="radiobutton" /> <spring:message code="Authenticate" text="Authenticate" />
                       <form:radiobutton path="entity.makkerchekerflage" name="radiobutton" value="N" class="radiobutton" /> <spring:message code="Reject" text="Reject" />
                      
	                </div>					
				</div>
          </c:when>
          <c:otherwise>
           <div class="form-group">
            <label class="col-sm-2 control-label required-control" for="entity.hmImgOrder"><spring:message code="eipAdminHomeImages.imageOrder" /></label>
            <div class="col-sm-4">
              <apptags:inputField fieldPath="entity.hmImgOrder" isReadonly="true" cssClass="form-control"></apptags:inputField>
            </div>
            </div>
            <div class="form-group" id="divid">
             <c:if test="${not empty command.imagesDetail}">
              <label class="col-sm-2 control-label "> <spring:message code="eipAdminHomeImages.imagesaveLabel" /></label>
              <div class="col-sm-4"> <img src="./${command.imagesDetail}" class="img-responsive" alt="sliderImage"> </div>
              </c:if>
            </div>
             <div id="showupload"  class="form-elements clear">
 		     <c:set var="currCount" value="0"/> 
               <apptags:formField fieldType="7" fieldPath="profileMaster.imageName" labelCode="mayorForm.ProfileImage" currentCount="${currCount}" showFileNameHTMLId="true" folderName="EIP_HOME" fileSize="COMMOM_MAX_SIZE" maxFileCount="CHECK_LIST_MAX_COUNT" validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION"/>
 		       </div>
          </c:otherwise>
         </c:choose>
          </c:otherwise>
        </c:choose>
      
        <div class="btn_fld margin_top_10 clear">
          <c:choose>
            <c:when test="${command.addMode}">
              <div class="text-center padding-bottom-10">
                <apptags:submitButton successUrl="EIPHomeImagesSearch.html"
									entityLabelCode="eipAdminHomeImages.imagesaveLabel"
									cssClass="btn btn-success AdminFaqbutton" />
                <apptags:submitButton successUrl="EIPHomeImagesSearch.html?AdminFaqCheker"
									entityLabelCode="eipAdminHomeImages.imagesaveLabel"
									cssClass="btn btn-success AdminFaqChekerbutton" />
					<input type="button" value="<spring:message code="rstBtn"/>" onclick="resetFormOnAdd(frmMasterForm)" class="btn btn-warning"></input>

             
                 <a href="EIPHomeImagesSearch.html" class="btn btn-danger" id="AdminFaqback"><spring:message code="bckBtn" text="Back"/></a>
				 <a href="EIPHomeImagesSearch.html?AdminFaqCheker" class="btn btn-danger" id="AdminFaqChekerback" ><spring:message code="bckBtn" text="Back"/></a>
              </div>
            </c:when>
            <c:otherwise>
              <div class="text-center padding-bottom-10">
                  <c:if test="${command.mode eq 'edit'}">
                 <apptags:submitButton successUrl="EIPHomeImagesSearch.html"
									entityLabelCode="eipAdminHomeImages.imagesaveLabel"
									cssClass="btn btn-success AdminFaqbutton" />
			   <apptags:submitButton successUrl="EIPHomeImagesSearch.html?AdminFaqCheker"
									entityLabelCode="eipAdminHomeImages.imagesaveLabel"
									cssClass="btn btn-success AdminFaqChekerbutton" />
                </c:if>
              	 <a href="EIPHomeImagesSearch.html" class="btn btn-danger" id="AdminFaqback"><spring:message code="bckBtn" text="Back"/></a>
				 <a href="EIPHomeImagesSearch.html?AdminFaqCheker" class="btn btn-danger" id="AdminFaqChekerback" ><spring:message code="bckBtn" text="Back"/></a>
              </div>
            </c:otherwise>
          </c:choose>
        </div>
        <form:hidden path="entity.moduleType" value="${command.flag}" />
      </form:form>
    </c:when>
    <c:otherwise>
      <form:form action="EIPLogoImages.html" name="frmMasterForm" id="frmMasterForm" class="form-horizontal">
       
        <div class="error-div"> 
       		 <jsp:include page="/jsp/tiles/validationerror.jsp" />
      </div>
        <c:if test="${command.addMode}">
          <div class="form-group">
            <label class="col-sm-2 control-label required-control" for="entity.hmImgOrder">
              <spring:message code="eipAdminHomeImages.imageSide" /></label>
            <div class="col-sm-4">
              <form:select path="entity.hmImgOrder" class="form-control" for="entity.hmImgOrder">
                <form:option value="0">
                  <spring:message code="eipAdminHomeImages.selectLogoOrder" />
                </form:option>
                <form:option value="1">Left</form:option>
                <form:option value="2">Right</form:option>
              </form:select>
            </div>
          </div>
        </c:if>
        <c:if test="${!command.addMode}">
      <c:choose>
         <c:when test="${command.mode eq 'edit'}">
           <div class="form-group">
            <label class="col-sm-2 control-label required-control" for="entity.hmImgOrder">
              <spring:message code="eipAdminHomeImages.imageSide" /></label>
            <div class="col-sm-4">
              <form:select path="entity.hmImgOrder" class="form-control" for="entity.hmImgOrder">
                <form:option value="0">
                  <spring:message code="eipAdminHomeImages.selectLogoOrder" />
                </form:option>
                <form:option value="1">Left</form:option>
                <form:option value="2">Right</form:option>
              </form:select>
            </div>
          </div>
          </c:when>
          <c:otherwise>
          <div class="form-group">
            <label class="col-sm-2 control-label required-control" for="entity.hmImgOrder"><spring:message code="eipAdminHomeImages.imageSide" /></label>
             <div class="col-sm-4"><apptags:inputField fieldPath="entity.hmImgOrder" cssClass="form-control" isReadonly="true"></apptags:inputField></div>
            
			<script>
			$(document) .ready(
				function() {
					if ('${command.entity.hmImgOrder}' == "1")
						$("input[name='entity.hmImgOrder']") .val('Left');
					else
						$("input[name='entity.hmImgOrder']") .val('Right');
				});
			</script> 
          </div>
          </c:otherwise>
          </c:choose>
          </c:if>
        <c:choose>
          <c:when test="${command.addMode}">
            <c:set var="currCount" value="0" />
            <div class="form-group">
             <label class="col-sm-2 control-label" for="entity.imageName"><spring:message code="upload.logo" text="Upload Logo"/> <span class="mand">*</span></label>
              <div class="col-sm-4">
              	<apptags:formField fieldType="7" fieldPath="entity.imageName"
								labelCode="eipAdminHomeImages.imageupload"
								currentCount="${currCount}" showFileNameHTMLId="true"
								folderName="EIP_HOME" fileSize="COMMOM_MAX_SIZE"
								maxFileCount="CHECK_LIST_MAX_COUNT"
								validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION" />
				  <p class="help-block text-small"><spring:message code="eip.mayor.image.size" />  </p>				
				  <p class="help-block text-small"><spring:message code="eip.announce.fileUploadText" /></p>				
            </div>
            </div>
            <div class ="form-group" id="AdminFaqCheker">				
					<div class="col-sm-12 text-center">
                       
                       <form:radiobutton path="entity.makkerchekerflage" name="radiobutton" value="Y" class="radiobutton"/> <spring:message code="Authenticate" text="Authenticate" />
                       <form:radiobutton path="entity.makkerchekerflage" name="radiobutton" value="N" class="radiobutton"/> <spring:message code="Reject" text="Reject" />
                      
	                </div>					
				</div>
          </c:when>
          <c:otherwise>
          <c:set var="currCount" value="0" />
            <div class="form-group">
              <label class="col-sm-2 control-label"><spring:message code="eipAdminHomeImages.imagesaveLabel" /><span class="mand">*</span></label>
           <%--    <div class="col-sm-4">
               <img src="./${command.imagesDetail}" class="img-responsive" alt="image"> </div> --%>
               <div class="col-sm-4">
              <apptags:formField fieldType="7" fieldPath="entity.imageName"
								labelCode="eipAdminHomeImages.imageupload"
								currentCount="${currCount}" showFileNameHTMLId="true"
								folderName="EIP_HOME" fileSize="COMMOM_MAX_SIZE"
								maxFileCount="CHECK_LIST_MAX_COUNT"
								validnFunction="IMAGE_UPLOAD_VALIDATION_EXTENSION" />
				  <p class="help-block text-small"><spring:message code="eip.mayor.image.size" />  </p>				
				  <p class="help-block text-small"><spring:message code="eip.announce.fileUploadText" /></p>	
				  <apptags:filedownload filename="${command.image}" filePath="${command.imagesDetail}" actionUrl="EIPHomeImagesSearch.html?Download"></apptags:filedownload>
            </div></div>
              <div class ="form-group" id="AdminFaqCheker">				
					<div class="col-sm-12 text-center">
                      
                       <form:radiobutton path="entity.makkerchekerflage" name="radiobutton" value="Y" class="radiobutton"  /> <spring:message code="Authenticate" text="Authenticate" />
                       <form:radiobutton path="entity.makkerchekerflage" name="radiobutton" value="N" class="radiobutton"  /> <spring:message code="Reject" text="Reject" />
                      
	                </div>					
				</div>
          </c:otherwise>
        </c:choose>
          <c:choose>
            <c:when test="${command.addMode}">
              <div class="text-center padding-bottom-10">
                <apptags:submitButton successUrl="EIPHomeImagesSearch.html" entityLabelCode="eipAdminHomeImages.imagesaveLabel" cssClass="btn btn-success AdminFaqbutton" />
                <apptags:submitButton successUrl="EIPHomeImagesSearch.html?AdminFaqCheker" entityLabelCode="eipAdminHomeImages.imagesaveLabel" cssClass="btn btn-success AdminFaqChekerbutton" />
				
					<input type="button" value="<spring:message code="rstBtn"/>" onclick="resetFormOnAdd(frmMasterForm)" class="btn btn-warning"></input>
					
                 <a href="EIPHomeImagesSearch.html" class="btn btn-danger" id="AdminFaqback"><spring:message code="bckBtn" text="Back"/></a>
				 <a href="EIPHomeImagesSearch.html?AdminFaqCheker" class="btn btn-danger" id="AdminFaqChekerback" ><spring:message code="bckBtn" text="Back"/></a>
              </div>
            </c:when>
            <c:otherwise>
              <div class="text-center padding-bottom-10">
                 <c:if test="${command.mode eq 'edit'}">
                <apptags:submitButton successUrl="EIPHomeImagesSearch.html" entityLabelCode="eipAdminHomeImages.imagesaveLabel" cssClass="btn btn-success AdminFaqbutton" />
                <apptags:submitButton successUrl="EIPHomeImagesSearch.html?AdminFaqCheker" entityLabelCode="eipAdminHomeImages.imagesaveLabel" cssClass="btn btn-success AdminFaqChekerbutton" />
			
                </c:if>
                  <a href="EIPHomeImagesSearch.html" class="btn btn-danger" id="AdminFaqback"><spring:message code="bckBtn" text="Back"/></a>
				 <a href="EIPHomeImagesSearch.html?AdminFaqCheker" class="btn btn-danger" id="AdminFaqChekerback" ><spring:message code="bckBtn" text="Back"/></a>
              </div>
            </c:otherwise>
          </c:choose>
        <form:hidden path="entity.moduleType" value="${command.flag}" />
         <form:hidden path="entity.chekkerflag1" id="chekkerflag1"/>
      </form:form>
    </c:otherwise>
  </c:choose>
</div>
</div></div>