$(document).ready(function() {
	if($("#searchReceiptDetails tbody tr").length>0 && $('input[name="reportTypeFlag"]:checked').val()=='R'){
		$(".citizenBillDetails").hide();
		$(".financial").hide();
	}else if($("#searchBillDetails tbody tr").length>0 && $('input[name="reportTypeFlag"]:checked').val()=='B'){
		$(".citizenReceiptDetails").hide();
		$(".financial").hide();
	}else if($('input[name="reportTypeFlag"]:checked').val()=='L'){
		$(".citizenBillDetails").hide();
		$(".citizenReceiptDetails").hide();
	}else{
		$(".citizenBillDetails").hide();
		$(".citizenReceiptDetails").hide();
		$(".financial").hide();
	}
	
	
    
	 $("#billId").click(function () {
		 $(".financial").hide();
		 $(".citizenReceiptDetails").hide();
		
		    });
	 $("#receiptId").click(function () {
		 $(".financial").hide();
		 $(".citizenBillDetails").hide();
	    });
	 $("#ccnLedger").click(function () {
		 $(".financial").show();
		 $(".citizenReceiptDetails").hide();
		 $(".citizenBillDetails").hide();
		
		    });

});

function getHelpDeskDetails(element) {
	
	var errorList = [];
	errorList = validateForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return getCitizenHelpDeskDetails();
	}
}




function validateForm(errorList) {
	
	var ccnNumber = $("#ccnNumber").val().trim();
	if (ccnNumber == null || ccnNumber == "0" || ccnNumber == "") {
		errorList.push(getLocalMessage("Please Enter Valid Connection Number"));
	}
	if ($("#ccnLedger").is(":checked")) {
		var finYrId=$("#finYear").val()
		if(finYrId == null || finYrId == "0" || finYrId == ""){
			errorList.push(getLocalMessage("Please Select The Financial Year"));
		}
	}
	var nomType = $("input[name='reportTypeFlag']:checked").val();
	
		if (nomType == null || nomType == "0" || nomType == "") {
			errorList.push(getLocalMessage("Please Select Radio Button"));
		}
	
	return errorList;
}

function getCitizenHelpDeskDetails() {
	
	var errorList = [];
	var ccnNumber = $("#ccnNumber").val().trim();
	var requestData;
	var radioVal = '';
	var URL;
	var divName;
	var ajaxResponse;
	var decision = $('input[name="reportTypeFlag"]:checked').val();
	
	if ($("#billId").is(":checked")) {
		requestData = {
			'ccnNumber' : ccnNumber
		}

		$(".citizenReceiptDetails").hide();
		radioVal = 'getCitizenHelpDeskBillDetails';
		URL = 'CitizenHelpDesk.html?' + radioVal;
		divName = '.content';
		ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).html(ajaxResponse);
		$("#ccnNumber").val(ccnNumber);
		
		$(".citizenBillDetails").show();
		
		$("#searchBillDetails").dataTable({
			"footerCallback" : function(row, data, start, end,
					display) {
				var api = this.api(), data;
				var intVal = function(i) {
					return typeof i === 'string' ? i.replace(
							/[\$,]/g, '') * 1
							: typeof i === 'number' ? i : 0;
				};
				// computing column Total of the complete result
				var totalBillAmount = api.column(2, {
					page : 'current'
				}).data().reduce(function(a, b) {
					return intVal(a) + intVal(b);
				}, 0);

				var totalAdditionalCharges = api.column(3, {
					page : 'current'
				}).data().reduce(function(a, b) {
					return intVal(a) + intVal(b);
				}, 0);
				
				var totalBalanceAdditionalCharges=api.column(4, {
					page : 'current'
				}).data().reduce(function(a, b) {
					return intVal(a) + intVal(b);
				}, 0);
				
				var totalAdjustmentAmount = api.column(5, {
					page : 'current'
				}).data().reduce(function(a, b) {
					return intVal(a) + intVal(b);
				}, 0);

				var totalRefAdjustmentAmount = api.column(6, {
					page : 'current'
				}).data().reduce(function(a, b) {
					return intVal(a) + intVal(b);
				}, 0);
				var totalAmount = api.column(7, {
					page : 'current'
				}).data().reduce(function(a, b) {
					return intVal(a) + intVal(b);
				}, 0);
				var paidAmount = api.column(8, {
					page : 'current'
				}).data().reduce(function(a, b) {
					return intVal(a) + intVal(b);
				}, 0);

				$(api.column(0).footer()).html('Total');
				$(api.column(2).footer()).html(totalBillAmount);
				$(api.column(3).footer()).html(totalAdditionalCharges);
				$(api.column(4).footer()).html(totalBalanceAdditionalCharges);
				$(api.column(5).footer()).html(totalAdjustmentAmount);
				$(api.column(6).footer()).html(totalRefAdjustmentAmount);
				$(api.column(7).footer()).html(totalAmount);
				$(api.column(8).footer()).html(paidAmount);
			},
			"oLanguage" : {
				"sSearch" : ""
			},
			"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
			"iDisplayLength" : 5,
			"bInfo" : true,
			"lengthChange" : true,
			"aaSorting" : [],
		});

	} else if ($("#receiptId").is(":checked")) {
		requestData = {
			'ccnNumber' : ccnNumber
		}
		$(".citizenBillDetails").hide();
		radioVal = 'getCitizenHelpDeskReceiptDetails';
		URL = 'CitizenHelpDesk.html?' + radioVal;
		divName = '.content';
		ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).html(ajaxResponse);
		$("#ccnNumber").show();
		$("#ccnNumber").val(ccnNumber);
		
		$(".citizenReceiptDetails").show();
		
		$("#searchReceiptDetails").dataTable(
			{
				"footerCallback" : function(row, data, start, end,
						display) {
					var api = this.api(), data;
					var intVal = function(i) {
						return typeof i === 'string' ? i.replace(
								/[\$,]/g, '') * 1
								: typeof i === 'number' ? i : 0;
					};
					// computing column Total of the complete result
					var receiptAmount = api.column(2, {
						page : 'current'
					}).data().reduce(function(a, b) {
						return intVal(a) + intVal(b);
					}, 0);

					var billAmount = api.column(5, {
						page : 'current'
					}).data().reduce(function(a, b) {
						return intVal(a) + intVal(b);
					}, 0);
					$(api.column(0).footer()).html('Total');
					$(api.column(2).footer()).html(receiptAmount);
					$(api.column(5).footer()).html(billAmount);

				},
			"oLanguage" : {
				"sSearch" : ""
			},
			"aLengthMenu" : [ [ 5, 10, 15, -1 ], [ 5, 10, 15, "All" ] ],
			"iDisplayLength" : 5,
			"bInfo" : true,
			"lengthChange" : true,
			"aaSorting" : [],
		});
	} else if ($("#ccnLedger").is(":checked")) {
		$(".citizenReceiptDetails").hide();
		$(".citizenBillDetails").hide();
		var finYrId=$("#finYear").val()
		 	
		var billReceiptId=0;
		var dupReceiptId=0;
		var receiptType="";
		var flag="L";
		csCcnId
		$("#csCcnId").val(ccnNumber);
		window.open(
				"CitizenHelpDesk.html?getDuplicateBillReceiptReport&billReceiptId="
						+ billReceiptId +"&dupReceiptId=" +dupReceiptId +"&flag=" + flag + "&faYearid=" + finYrId + "&ccnNumber=" + ccnNumber+"&receiptType=" + receiptType, "_blank");
	
	
	}

	//$("#ccnNumber").val(ccnNumber);
	if (decision == 'B') {
		$("#billId").prop('checked', true).val('B');
	} else if (decision == 'R') {
		$("#receiptId").prop('checked', true).val('R');
	} else {
		$("#ccnLedger").prop('checked', true).val('L');
	}
	
	

	
}



function viewDuplicateBillAndReceipt(billReceiptId,dupReceiptId,flag,faYearid) {
	//var faYearid=$("#financialYearId").val();
	
	var finYrId=$("#finYear").val()
	var ccnNumber = $("#csCcnId").val()==''?$("#ccnNumber").val():$("#csCcnId").val();
	var receiptType="After2001Bill";
	window.open(
			"CitizenHelpDesk.html?getDuplicateBillReceiptReport&billReceiptId="
					+ billReceiptId +"&dupReceiptId=" +dupReceiptId +"&flag=" + flag + "&faYearid=" + finYrId + "&ccnNumber=" + ccnNumber +"&receiptType=" + receiptType, "_blank");

}


/*
 * function clearCcnDiv(){
 * 
 * var requestUrl = "CitizenHelpDesk.html?clearCcnDiv";
 * 
 * //var requestData = __serializeForm("#meterReadingForm"); var requestData =
 * $.param($('#meterReadingForm').serializeArray())
 * 
 * var ajaxResponse = __doAjaxRequest(requestUrl, 'POST', requestData, false,
 * 'html');
 * 
 * if(ajaxResponse) { var divName = '#validationDiv';
 * $(divName).removeClass('ajaxloader'); $(divName).html(ajaxResponse);
 * //getFreqTypeData(); } }
 */


function resetCitizenHelpDesk() {
	
	$("#citizenHelpDesk").prop('action', '');
	$("#citizenHelpDesk").prop('action', 'CitizenHelpDesk.html');
	$("#citizenHelpDesk").submit();
	
}

