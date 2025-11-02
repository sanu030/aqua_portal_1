function searchResult(formUrl, actionParam) {
	var errorList = [];
	var appId = $('#refNumber').val();

	var divName = '.content-page';
	var requestData = {
		"appId" : appId
	};

	var ajaxResponse = doAjaxLoading(formUrl + '?' + actionParam, requestData, 'html', divName);
	$(divName).removeClass('ajaxloader');
	$(divName).html(ajaxResponse);
}
