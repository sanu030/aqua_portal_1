


$(document).ready(function() {
	if($("#searchConsaltantPlumberReceiptDetails tbody tr").length>0){
		$(".citizenConsultantPlumberReceiptDetails").show();
		
	}else{
		$(".citizenConsultantPlumberReceiptDetails").hide();
	}
	 $("#plumReceiptId").click(function () {
		$(".citizenConsultantPlumberReceiptDetails").hide();
		 });
	 $("#receiptId").click(function () {
		 
		 $(".citizenConsultantPlumberReceiptDetails").hide();
	    });
	
	
		
});

function getHelpDeskConsultantDetails(element) {
	
	var errorList = [];
	errorList = validateConsultantForm(errorList);
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		return getCitizenHelpDeskConsultantDetails();
	}
}

function validateConsultantForm(errorList) {
	
	var ccnNumber = $("#ccnNumber").val().trim();
	if (ccnNumber == null || ccnNumber == "0" || ccnNumber == "") {
		errorList.push(getLocalMessage("Please Enter Valid Plumber lic No or Consultant Number"));
	}
	
	var nomType = $("input[name='reportTypeFlag']:checked").val();
	
		if (nomType == null || nomType == "0" || nomType == "") {
			errorList.push(getLocalMessage("Please Select Radio Button"));
		}
	
	return errorList;
}


function getCitizenHelpDeskConsultantDetails() {
	
	var errorList = [];
	var ccnNumber = $("#ccnNumber").val().trim();
	var requestData;
	var radioVal = '';
	var URL;
	var divName;
	var ajaxResponse;
	var decision = $('input[name="reportTypeFlag"]:checked').val();
	
	 if (decision == 'R' || decision == 'P') {
		requestData = {
			'ccnNumber' : ccnNumber,
			'decision':decision
		}
		
		radioVal = 'getCitizenHelpDeskConsultantReceiptDetails';
		URL = 'ConsultantDuplicateReceipt.html?' + radioVal;
		divName = '.content';
		ajaxResponse = doAjaxLoading(URL, requestData, 'html', divName);
		$(divName).html(ajaxResponse);
		$("#ccnNumber").show();
		$("#ccnNumber").val(ccnNumber);
		
		
		$(".citizenConsultantPlumberReceiptDetails").show();
	
		$("#searchConsaltantPlumberReceiptDetails").dataTable(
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

					
					$(api.column(0).footer()).html('Total');
					$(api.column(2).footer()).html(receiptAmount);
				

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
	}

	
	 if (decision == 'R') {
		$("#receiptId").prop('checked', true).val('R');
	    } else if (decision == 'P') {
			$("#plumReceiptId").prop('checked', true).val('P');
		}
	
	

	
}

function resetCitizenHelpDeskConsultant() {
	
	$("#ConsultantDuplicateReceipt").prop('action', '');
	$("#ConsultantDuplicateReceipt").prop('action', 'ConsultantDuplicateReceipt.html');
	$("#ConsultantDuplicateReceipt").submit();
	
}


function viewConsultantDuplicateReceipt(dupReceiptId,serviceId) {
	
	window.open(
			"ConsultantDuplicateReceipt.html?getConsultantDuplicateReceiptReport&dupReceiptId=" + dupReceiptId +"&serviceId=" + serviceId, "_blank");

}