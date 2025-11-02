<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script>
function uploadReceipt(element){
	return saveOrUpdateForm(element, "Document Uploaded successfully!",'CitizenHome.html', 'uploadReceipts');
}
</script>

<div id="validationDiv">
	<!-- Start Content here -->
	<apptags:breadcrumb></apptags:breadcrumb>
	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h2>No Dues Certificate Form</h2>
				<apptags:helpDoc url="NoDuesApplicationForm.html"></apptags:helpDoc>
			</div>
			<div class="widget-content padding">
				<div class="mand-label clearfix">
					<span><spring:message code="water.fieldwith" /> <i class="text-red-1">*</i> <spring:message code="water.ismandtry" /> </span>
				</div>
				<form:form action="NoDuesApplicationForm.html" class="form-horizontal form" name="NoDuesApplicationForm" id="NoDuesApplicationForm">

					<div class="padding-top-20">
						<h4>
							<spring:message code="" text="Payment Link :" />
						</h4>
					</div>

					<div class="padding-top-10 text-center">
						<a onclick="window.location.href='WaterBillPayment.html'"><u>Click Here To Do After 01/04/2001 Water Bill Payment</u></a>
					</div>

					<div class="padding-top-10 text-center">
						<a onclick="window.location.href='MiscDemandCollection.html?searchSupplementaryBill&appId=${command.apmApplicationId}'"><u>Click Here To Do Challan Payment</u></a>
					</div>

					<div class="form-group padding-top-20">
						<label for="" class="col-sm-2 control-label">Upload Receipts<span class="mand">*</span></label>
						<div class="col-sm-4">
							<apptags:formField fieldType="7" labelCode="" hasId="true" fieldPath="checkList[0]" isMandatory="false" showFileNameHTMLId="true" fileSize="CHECK_COMMOM_MAX_SIZE" maxFileCount="AQUA_COMMOM_MAX_SIZE" validnFunction="ALL_UPLOAD_VALID_EXTENSION_AQUA" currentCount="1" />
							<label class=" col-sm-8 text-bold text-small" for=""> <spring:message code="" text="Please upload all receipts of No Dues Demand payment in .pdf/.zip/.rar file to initiate further processing of No Dues Certificate." />
							</label>
						</div>
					</div>

					<div class="text-center">
						<button type="button" class="btn btn-blue-2" onclick="uploadReceipt(this)" id="submitdiv">
							<spring:message code="water.btn.submit" />
						</button>
						<input type="button" class="btn btn-danger" onclick="window.location.href='CitizenHome.html'" value="<spring:message code="water.btn.cancel"/>" />
					</div>
				</form:form>
			</div>
		</div>
	</div>
</div>