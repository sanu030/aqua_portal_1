



$(document).ready(function(e) {

	debugger
	if ($("#plumFlag").val() == "Y") {
		$("#selectHideShow").hide();

	}

	else if ($("#plumFlag").val() == "N") {
		$("#selectHideShow").show();
	}

	if ($("#duplicatePlumFlag").val() == "Y") {
		$("#selectHideShow1").hide();
	} else if ($("#duplicatePlumFlag").val() == "N") {
		$("#selectHideShow1").show();
	}
	$("#licGenDate").datepicker({
		dateFormat : 'dd/mm/yy',
		changeMonth : true,
		changeYear : true,
		minDate : new Date(),
		maxDate : '-0d',
		yearRange : "-100:-0",
	});

	if ($("#plumIdFlag").val() == "Y") {
		$("#selectPlHide,#getLicense").hide();

	} else if ($("#plumIdFlag").val() == "N") {
		$("#selectPlHide").show();
		$("#getLicense").show();
	}

});

function viewLicenseDetails(obj) {
	var formName = findClosestElementId(obj, 'form');

	var theForm = '#' + formName;

	var url = 'NewConsultantPlumbingLicense.html?getLicApplicantDet';
	$(theForm).attr('action', url);
	$(theForm).submit();
	
}


function saveConsultantLicense(element) {
	debugger;
	var result = saveOrUpdateForm(element,
			"Your Application For Consultant License saved successfully!",
			'CitizenHome.html', 'saveform');
	return result;
}