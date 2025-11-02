$(document).ready(function() {	
	if ($('#free').val() == 'Y' || $('#free').val() == 'N') {
		$('#divSubmit').show();
		$('#chekListChargeId').hide();
	}

	if ($('#free').val() == 'O') {
		$('#divSubmit').hide();
		$('#chekListChargeId').show();
	}

	$(".datepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true
	});
	$(".Moredatepicker").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : '0',
	});

	$("#resetform").click(function() {
		this.form.reset();
		resetForm();
	});

	$("#ccnDetails").hide();
	if ($("#name").val() != "" && $("#name").val() != undefined) {
		$("#ccnDetails").show();
	}

});

function resetForm() {
	$('input[type=text]').val('');
	$(".alert-danger").hide();
	$("#eKycForm").validate().resetForm();
}

function searchCcn() {
	var ccn = $("#csCcn").val();
	var errorList = [];

	if (ccn == "" || ccn == undefined) {
		errorList.push("Please enter the Water Connection Number");
	}
	if (ccn.length < 10) {
		errorList.push("Connection Number should contain 10 digits");
	}

	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);

	} else {
		var requestData = {
			"csCcn" : ccn
		};
		var URL = 'eKycUpdateForm.html?searchCsCcn';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		var divName = '#validationDiv';
		$(divName).removeClass('ajaxloader');
		$(divName).html(returnData);
		$(divName).show();
	}
}

function saveApplication(element) {
	var popup=parseInt($("#popupCount").val());
	if ($("#undertaking").is(':checked')) {
		$("#undertaking").val("Y");
	} else {
		if (popup == 0) {
			showConfirmBoxToSubmit(element);
		}
		$("#undertaking").val("N");
	}
	if (popup == 1 || $("#undertaking").is(':checked')) {
		var result = saveOrUpdateForm(element,
				"Your application for E-KYC update  saved successfully!",
				'CitizenHome.html', 'saveApplication');
		$(".fixClass").attr("disabled", "true");
		
		return result;
	}
	popup++;
	$("#popupCount").val(popup);
	
}

function showViewFormJsp(element) {
	debugger;
	var formName = "eKycForm";
	var theForm = '#' + formName;
	var requestData = {};
	requestData = __serializeForm(theForm);
	var URL = 'eKycUpdateForm.html?ShowViewForm';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	var divName = '#validationDiv';
	$(divName).removeClass('ajaxloader');
	$(divName).html(returnData);
	$(divName).show();
	$.fancybox.close();

}

function getChecklistAndCharges(element) {

	var errorList = [];
	var notError = true;
	var flag = false;

	if ($("#category").val() == '0' || $("#category").val() == undefined) {
		errorList.push("please select Category");
	}

	if ($("#mobNo").val() =="" || $("#mobNo").val() == undefined) {
		errorList.push("please Enter Mobile Number");
	}
	
	if ($("#emailId").val() =="" || $("#emailId").val() == undefined) {
		errorList.push("please Enter Email Id");
	}
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
		notError = false;

	}

	if (notError) {
		var formName = findClosestElementId(element, 'form');
		var theForm = '#' + formName;
		var requestData = {};
		requestData = __serializeForm(theForm);
		var URL = 'eKycUpdateForm.html?getCheckList';
		/* var returnData =__doAjaxRequest(URL,'POST',requestData, false); */
		var returnData = __doAjaxRequestValidationAccor(element, URL, 'POST',
				requestData, false, 'html');

		if (returnData) {
			var divName = '#validationDiv';
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnData);
			$(divName).show();
			$("#chekListChargeId").hide();

		}
		$(".fixClass").attr("readOnly", "true");
	}
}

function resetWaterForm() {
	$('input[type=text]').val('');
	$(".alert-danger").hide();
	$("#eKycForm").validate().resetForm();
}
function clearCheckListAndCharges(id, value) {

	var URL = 'NewWaterConnectionForm.html?clearCheckListAndCharges';
	var returnData = __doAjaxRequest(URL, 'POST', '', false);
	var divName = '#validationDiv';
	$(divName).removeClass('ajaxloader');
	$(divName).html(returnData);
	$(divName).show();

}

function chosen() {
	var config = {
		'.chosen-select-results' : {
			no_results_text : 'Oops, nothing found!'
		},
	}
	for ( var selector in config) {
		$(selector).chosen(config[selector]);
	}
	$('.required-chosen').next().addClass('mandColorClass');
	$('.required-control').next().children().addClass('mandColorClass');
}

function showConfirmBoxToSubmit(element) {
	var errMsgDiv = '.child-popup-dialog';
	var message = '';
	var no = "Close";

	message += '<p class="text-center padding-5"><font color="blue">  Kindly tick the box and do opt for e-copy for the water bill.</font><font color="green">   If your city is green, it will be clean!</font></p>';
	message += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''
			+ no + '\'  id=\'no\' ' + ' onclick="closeBox()"/></div>';
	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(message);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showModalBoxWithoutClose(errMsgDiv);
}

function closeBox() {
	$.fancybox.close();
}
