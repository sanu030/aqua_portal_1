$(document).ready(function() {
	
	$("#Category").hide();
	
	
});


function searchForm(obj) {
	
	debugger;
	var errorList = [];
	var locId = $("#location option:selected").text();
  
	if(locId=="")
	{
		errorList.push(getLocalMessage("Water.validation.Ward"));
	}
	
	if (errorList.length > 0) {
		$("#errorDiv").show();
		displayErrorsOnPage(errorList);
	} else {
		$("#errorDiv").hide();
		window.open("AllDefaulterWardWiseReport.html?getAllDefaultersWardWiseReport&locId=" + locId , "_blank");
		}

}
