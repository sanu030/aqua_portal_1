<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 <link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<style>
.fancybox-opened {
	top: 50% !important;
	left: 50% !important;
}
</style>
 <script>
 var selectBillIndex = 0;
 

 $(document).ready(function(e){
	 
 $("#payAmount").keyup(function(){
	 $("#amountToPay").val($("#payAmount").val());
	 });
 
 $("#amountToPay").val($("#payAmount").val());
  
 }); 
 
 
 
 function serachWaterBillPaymentData(obj)
 {
	 var errorList = [];
	 debugger;
	 $("#errorDivId").empty();
	 var ccn = $("#connum").val();
	 if (ccn == ""  
			|| ccn == undefined) {
		errorList.push("Please enter the Connection Number");
	   }
	 if(ccn.length<10){
		 errorList.push("Connection Number should contain 10 digits");
	 }
	if(errorList.length==0){
	 $('#validationerrordiv').hide();
      var theForm	=	'#WaterBillPaymentId';
      showLoader(true);
		var requestData = {};
	    requestData = __serializeForm(theForm);

	    //requestData= $('#WaterBillPaymentId').serialize();
		 var returnData =__doAjaxRequest('WaterBillPayment.html?serachWaterBillPayment','POST',requestData, false,'html');
		 showLoader(false);
		
		if(returnData){
			var divName = '#dataTable';
			var div ='#validationDiv';
			var tempDiv = $('<div id="tempDiv">' + returnData + '</div>');
			var errorsPresent = tempDiv.find('#errorDivId');
			if(errorsPresent.length>0){
				$(div).html(returnData);
			}else{
			$(divName).html(returnData);
			}
			$("#connum").prop("readOnly",true).val();
		}
	}else{
		displayErrorsOnPage(errorList);
	}  
	 /* 
 	var formName	=	findClosestElementId(obj,'form');
 	
 	var theForm	=	'#'+formName;
 	
 	var url		=	'WaterBillPayment.html?serachWaterBillPayment';
 	$(theForm).attr('action',url);
 	dataTable();
 	$(theForm).submit(); */
 }

 function resetbillPayment(element){
		$("#WaterBillPaymentId").submit();
	}

 
 function saveData(element){
	 debugger;
	 var errorList = [];
	 errorList =  validateBill(errorList);
//	 errorList = validationForCollectionType(errorList);


	 
	 if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'Y') {
		
		var undertakingCheck = $("#undertaking").is(':checked');
				if (undertakingCheck) {
					showLoader(true);
					return saveOrUpdateForm(element,
							"Bill Payment done successfully!",
							'WaterBillPayment.html?redirectToPay', 'saveform');
				} else {
					$("#errorDiv").show();
					displayErrorsOnPage([ "Please select Disclaimer checkbox." ]);
				}

			}
			/*  if(errorList.length==0 && $("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() != 'POS'){
			 errorList = collectionModeValidation(errorList);
			      }
			  if(errorList.length==0){
			 
			   if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'N'|| $("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'P')
				{
				var selectBills = $('#billRecipt').DataTable().rows().nodes().to$();
				
				$.each(selectBills, function(index, value){
					var foundObj = $(value).find('.billCheck:checked');
					if(foundObj.length > 0) {
						var nameAttr = $($("<table><tr>"+$(value).html()+"</tr></table>").find("td")[1]).find("input").prop("name");
						if($( "#WaterBillPaymentList" ).find("input[name='"+nameAttr+"']").length==0){
							$( "#WaterBillPaymentList" ).append("<table><tr>"+$(value).html()+"</tr></table>");
							$( "#WaterBillPaymentList" ).find("input[name^='"+nameAttr.split(".")[0]+"'][name$='bmEntryFlag'][type='checkbox']").attr("checked","checked");
						}
					}
				});
				//var shouldProceed = confirm(selectBills.length);
				//if(shouldProceed){
				 return saveOrUpdateForm(element,"Bill Payment done successfully!", 'WaterBillPayment.html?PrintReciptForPaidBills', 'saveform');
				
				}else if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(":checked").val() == 'POS') {
					
				 $("#payModeData").html('');
					var selectBills = $('#billRecipt').DataTable().rows().nodes().to$();
					
					$.each(selectBills, function(index, value){
						var foundObj = $(value).find('.billCheck:checked');
						if(foundObj.length > 0) {
							var nameAttr = $($("<table><tr>"+$(value).html()+"</tr></table>").find("td")[1]).find("input").prop("name");
							if($( "#WaterBillPaymentList" ).find("input[name='"+nameAttr+"']").length==0){
								$( "#WaterBillPaymentList" ).append("<table><tr>"+$(value).html()+"</tr></table>");
								$( "#WaterBillPaymentList" ).find("input[name^='"+nameAttr.split(".")[0]+"'][name$='bmEntryFlag'][type='checkbox']").attr("checked","checked");
							}
						}
					});
					 return saveOrUpdateForm(element,"Bill Payment done successfully!", 'WaterBillPayment.html?PrintReciptForPaidBills', 'redirectToPosPay');
				}
			else
			{
				
			 		return saveOrUpdateForm(element,"Bill Payment done successfully!", 'WaterBillPayment.html', 'saveform');
			}
			}else{
				displayErrorsOnPage(errorList);
			} */
		}

		jQuery('.maxLength30').keyup(function() {
			$(this).attr('maxlength', '60');
		});

		function payAmountFunction(id) {

			var totalPayableAmount = 0;
			var totalInterestExclude = 0;
			var selectedIntArr = $('#billRecipt').DataTable().rows().nodes()
					.to$().find('.exclInt:checked');

			var selectedBillsArr = $('#billRecipt').DataTable().rows().nodes()
					.to$().find('.billCheck:checked');
			var billCount = selectedBillsArr.length;

			selectedBillsArr.each(function(i, val) {
				var outStandAmt = $(val).parent().parent().find(
						'.totalOutstandingAmount');
				totalPayableAmount = +totalPayableAmount
						+ +$(outStandAmt).val();
				var exclIntCheck = $(val).parent().parent().find('.exclInt');
				if ($(exclIntCheck).is(':checked')) {
					var exclIntAmt = $(val).parent().parent().find('.intAmt');
					totalInterestExclude = $(outStandAmt).val()
							- $(exclIntAmt).val()
					totalPayableAmount = totalPayableAmount
							- totalInterestExclude;
				}
			});

			$("#totalOutstanding").val(totalPayableAmount);
		}

		/*   function billCheck(){
		 debugger;
		 var billSelectIndex = $('#billRecipt').DataTable().rows().nodes().to$().find('.billCheck:checked').length;
		 if(billSelectIndex>6){
		 alert("Please Select Only 6 Bills");
		 errorList.push("Please Select Only 6 Bills");
		 }
		 } */

		function validateBill(errorList) {
			var totalOutstanding = $("#totalOutstanding").val();
			var payAmount = $("#payAmount").val();

			if (payAmount == "" || payAmount == undefined || payAmount == 0) {
				errorList.push("Please enter the payble amount");
			}

			return errorList;
		}

		function collectionModeValidation(errorList) {
			$(".billDetails").each(function(i) {
				errorList = validatePayModeDetails(errorList, i);

			});
			if (errorList.length == 0) {
				var payAmount = $("#payAmount").val();
				var multiAmount = $("#multiAmount").val();
				if (payAmount != undefined && payAmount != ""
						&& payAmount != multiAmount) {
					errorList
							.push("Payble amount and total amount paying by multiple payment mode should be same.");
				}
			}
			return errorList;
		}
	</script>
 
<!-- Start Content here --> 
 <div id="validationDiv">
  <apptags:breadcrumb></apptags:breadcrumb>
 
<div class="content"> 
  <div class="widget">
    <div class="widget-header">
      <h2>Regular Bill Collection</h2>
      <div class="additional-btn"> <a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i></a> </div>
    </div>
    <div class="widget-content padding">
              <div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<button type="button" class="close" onclick="closeOutErrBox()" aria-label="Close"><span aria-hidden="true">&times;</span></button>
	             	</div>
      <form:form action="WaterBillPayment.html" method="post" class="form-horizontal" name="WaterBillPaymentId" id="WaterBillPaymentId">
       	
       	
       		<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div class="form-group" >
		 
		<label class="col-sm-2 control-label required-control"><spring:message code="water.nodues.connectionNo"/></label>
		<div class="col-sm-4">
		<form:input path="ccnNumber" maxlength="10" cssClass="form-control"  id="connum" />
		</div>
		<div class="col-sm-6">
          <button type="button" class="btn btn-info" onclick="return serachWaterBillPaymentData(this);"><i class="fa fa-search"></i> Search</button>
          <button type="button" class="btn btn-warning" onclick="resetbillPayment(this)">Reset</button>
          <button type="button" class="btn btn-danger"  onclick="window.location.href='CitizenHome.html'">Back</button>
        </div>
		</div>
		</form:form>
		 </div>
		 <div  id = "dataTable" class="widget-content padding">
		 <jsp:include page="/jsp/water/WaterBillPaymentList.jsp"></jsp:include>
		 </div>
		 
  </div>
</div>
</div>
