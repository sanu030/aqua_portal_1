<%@ taglib tagdir="/WEB-INF/tags" prefix="apptags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<script type="text/javascript">

function openUpdateForm(formName,actionParam,rowId)
{
	
	var theForm	=	'#'+formName;
	
	var divName	=	formDivName;
	
	var url	=	$(theForm).attr('action');
	
	if (!actionParam) 
	{
		
	}
	else
	{
		url+='?'+actionParam;
	}
	
	
	
	var requestData = 'rowId='+rowId;
	var ajaxResponse	=	doAjaxLoading(url, requestData, 'html', divName);
	
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
	
	prepareTags();
	
	$(divName).show();
}
$(document).ready(function(){
	
	var pathname  = document.URL ;
	var txt ="AdminFaqCheker";

	if(pathname.indexOf(txt) > -1) {
		$(".checker").show();
		$(".macker").hide();
		$("#checkerFlag1").val("Y");
	} else {
		$(".checker").hide();
		$(".macker").show();
		$("#checkerFlag1").val("N");
		}
		
	
});

</script>

<apptags:breadcrumb></apptags:breadcrumb>
<div class="content animated slideInDown"> 
	<div class="widget">
	     <div class="widget-header">  
	    	 <h2>${command.entity.subLinkNameEn}</h2>
	     </div>
			<div class="widget-content padding">

<c:if test="${command.entity.hasSubLink eq 'N'}">
</c:if>

<c:if test="${command.listMode}">
<div>
<c:set var="sec"><spring:message code='admin.Section'/></c:set>

<div class="text-center  padding-bottom-20">
<form:form action="SectionEntryForm.html">
<form:hidden path="entity.checkerFlag1" id="checkerFlag1"/>
	<apptags:submitButton entityLabelCode="${sec}" buttonLabel="eip.dept.section" successUrl="SectionEntry.html?AdminFaqCheker" cssClass="btn btn-success checker"/>
	<apptags:submitButton entityLabelCode="${sec}" buttonLabel="eip.dept.section" successUrl="SectionEntry.html" cssClass="btn btn-success macker"/>
	<input type="button" class="btn btn-danger" value="<spring:message code="eip.dept.cancel" />" onclick="retainDetails('${command.entity.id}')"/> 
</form:form>
</div>
</div>
</c:if>

<c:choose>
	<c:when test="${command.listMode}">
		<table class="table table-bordered table-striped margin_top_10 arial">
			<tr>
				<th><spring:message code="section.FieldEn" text="section.FieldEn"/></th>
				<th><spring:message code="section.FieldRg" text="section.FieldRg"/></th>
				<th><spring:message code="section.Delete" text="section.Delete"/></th>
			</tr>
		
			<c:forEach items="${command.entity.subLinkFieldMappings}" var="subLinkFieldMap">
				<c:if test="${subLinkFieldMap.isDeleted eq 'N'}">
						<tr>
							<td><a href="javascript:void(0);" onclick="return openUpdateForm('frmSectionEntryForm${subLinkFieldMap.rowId}','EditElement',${subLinkFieldMap.rowId});">${subLinkFieldMap.fieldNameEn}</a></td>
							<td><a href="javascript:void(0);" onclick="return openUpdateForm('frmSectionEntryForm${subLinkFieldMap.rowId}','EditElement',${subLinkFieldMap.rowId});">${subLinkFieldMap.fieldNameRg}</a></td>
							<td><a href="javascript:void(0);" onclick="return deleteElementForLink('frmSectionEntryForm${subLinkFieldMap.rowId}','DeleteElement',${subLinkFieldMap.rowId});"><img title="Delete" src="css/images/delete.png" width="17"/></a></td>
							
								<form:form  action="SectionEntryForm.html" name="frmSectionEntryForm${subLinkFieldMap.rowId}" id="frmSectionEntryForm${subLinkFieldMap.rowId}" method="post" class="form">
									<input type="hidden" name="rowId" value="${subLinkFieldMap.rowId}"/>
								</form:form>
								
							
						</tr>
				</c:if>
			</c:forEach>
			<c:if test="${command.entity.subLinkFieldMappings.size() eq 0}">
				<tr>
					<td colspan="3" class="text-center"><spring:message code="section.no.records" text="No record available."/></td>			
				</tr>
			</c:if>
		</table>
		
		<c:if test="${command.entity.hasSubLink eq 'N'}">
		
		<div class="text-center padding-top-20">
			<a href="javascript:void(0);" onclick="return openForm('SectionEntryForm.html','AddElement');" class="btn btn-blue-2 macker"><i class="fa fa-plus"></i> <spring:message code="section.AddElement" text="section.AddElement"/></a>
		</div>
		
		</c:if>
		
	</c:when>
	
	<c:otherwise>
	
		<form:form action="SectionEntryForm.html" method="post" class="form-horizontal">
			
			<jsp:include page="/jsp/tiles/validationerror.jsp"/>
	  
	  <c:choose>   
	  <c:when test="${sectionType3 eq'EEE'}"> 
		 <div class="form-group">
					<label class="col-sm-2 control-label"><spring:message code="section.FieldEn" text="section.FieldEn"/><span class="mand">*</span> :</label>
					<div class="col-sm-4">
						<apptags:inputField fieldPath="subLinkFieldMapping.fieldNameEn" cssClass="form-control"/>
					</div>
 					
				
					<label class="col-sm-2 control-label"><spring:message code="section.FieldRg" text="section.FieldRg"/> <span class="mand">*</span> :</label>
				    <div class="col-sm-4">		
						<apptags:inputField fieldPath="subLinkFieldMapping.fieldNameRg" cssClass="form-control"/>
					</div>
				
			</div>

					<div class="form-group">
						<label class="col-sm-2 control-label"><spring:message code="section.FieldType" text="section.FieldType" />
						<span class="mand">*</span> :</label>
						<div class="col-sm-4">

							<c:set var="type" value="${command.subLinkFieldMapping.fieldType}" />
							<c:set var="lookupId" value="${command.subLinkFieldMapping.sectionType}" />
							<c:set var="fieldType" value="${command.getNonHierarchicalLookUpObject(lookupId).lookUpCode}" />
							<c:if test="${empty fieldType}">
								<c:set var="fieldType" value="${command.findFieldType(type)}" />
							</c:if>
							<apptags:selectField items="${command.getFieldTypes(fieldType)}" isLookUpItem="true" fieldPath="subLinkFieldMapping.fieldType"
								selectOptionLabelCode="Select Field Type" cssClass="form-control" />
						</div>
						<div class="col-sm-6">
							<label class="checkbox-inline"> 
								<form:checkbox path="subLinkFieldMapping.isMandatory" value="Y" /> 
								<spring:message code="section.Mandatory" text="section.Mandatory" />
							</label>
						</div>
					</div>

				</c:when>
		 </c:choose>
			<c:forEach items="${sectionType2}" var="lookUpssectionType2" varStatus="lk"> 
			
		       <c:forEach items="${command.sectionType}" var="lookUpssectionType" varStatus="lk2"> 
		   
					
				  <c:if test="${lookUpssectionType2 == lookUpssectionType.lookUpId }"> 
					   <div class="form-group">
							<label class="control-label col-sm-2 required-control"><spring:message code="section.FieldEn" text="section.FieldEn"/></label>
							<div class="col-sm-4">
								<form:input path="subLinkFieldMapping.subLinkFieldlist[${ lk.index}].fieldNameEn" cssClass=" form-control texboxcase mandClassColor"/>
							</div>
							
						
							<label class="control-label col-sm-2 required-control"><spring:message code="section.FieldRg" text="section.FieldRg"/></label>
							<div class="col-sm-4">
 							   <form:input path="subLinkFieldMapping.subLinkFieldlist[${ lk.index}].fieldNameRg" cssClass=" form-control texboxcase mandClassColor"/>
							</div>
				     </div>
					
					<div class="form-group">
								<label class="control-label col-sm-2 required-control"><spring:message code="section.FieldType" text="section.FieldType"/></label>
								<div class="col-sm-4"> 
								
									 <apptags:selectField items="${command.getFieldTypes(lookUpssectionType.lookUpCode )}" isLookUpItem="true"  fieldPath="subLinkFieldMapping.subLinkFieldlist[${ lk.index}].fieldType" selectOptionLabelCode="Select Field Type" cssClass=" form-control"/> 
								</div>
								<div class="col-sm-6">
								 <label class="checkbox-inline">
									<form:checkbox path="subLinkFieldMapping.isMandatory" value="Y"/> <spring:message code="section.Mandatory" text="section.Mandatory"/></label>
						        </div>	
					</div>
					
				 </c:if> 
					</c:forEach>
					</c:forEach> 
			<div class="text-center">
				<input type="button"  class="btn btn-success" value="<spring:message code="section.saveElement"  text="section.saveElement"/>" onclick="return saveOrUpdateForm(this,false, undefined,'saveElement');"/>
				<input type="button" class="btn btn-danger" value="<spring:message code="section.cancelElement"  text="section.cancelElement"/>" onclick="return goBack();"/>
			</div>
		
		</form:form>
	
	</c:otherwise>
</c:choose>
</div>
</div>
</div>
