$(document)
		.ready(
				function() {
					debugger;
					$('#frmNewWaterForm').validate({
						onkeyup : function(element) {
							this.element(element);
							console.log('onkeyup fired');
						},
						onfocusout : function(element) {
							this.element(element);
							console.log('onfocusout fired');
						}
					});
					$("#isBhagirathi").hide();
					$("#withBhagiRathi").attr("disabled", true);
					$("#povertyLineId").addClass("changeParameterClass");
					$(".changeParameterClass").change(function(e) {
						var valueAfterData = $(this).val();
						var id = $(this).attr("id");
						if ($('#free').val() != "O") {
							$('#divSubmit').hide();
							$('#chekListChargeId').show();
							clearCheckListAndCharges(id, valueAfterData);

						}

					});
					$(".changeParameter").keyup(function(e) {
						var valueAfterData = $(this).val();
						var id = $(this).attr("id");
						if ($('#free').val() != "O") {
							$('#divSubmit').hide();
							$('#chekListChargeId').show();
							clearCheckListAndCharges(id, valueAfterData);
						}

					});

					$("input[name='csmrInfo.csPtype']").click(function() {
						debugger
						if ($(this).attr('value') == 'U') {
							/*
							 * $("#plumberName").val("");
							 * $("#plumberName").prop("readonly", true)
							 * .data('rule-required', false);
							 */
							$("#ulbPlumber").show();
							$("#licensePlumber").hide();
							$("#licPlumber").attr("disabled", true);
							$("#plumber").attr("disabled", false);

						} else if ($(this).attr('value') == 'L') {
							/*
							 * $("#plumberName").prop("readonly", false)
							 * .data('rule-required', true);
							 */
							$("#ulbPlumber").hide();
							$("#licensePlumber").show();
							$("#plumber").attr("disabled", true);
							$("#licPlumber").attr("disabled", false);
						} else {
							/*
							 * $("#plumberName").prop("readonly", false)
							 * .data('rule-required', true);
							 */
						}
					});

					if ($("input[name='csmrInfo.csPtype']").attr('value') == 'U') {
						debugger;
						$("#ulbPlumber").show();
						$("#licensePlumber").hide();
						$("#licPlumber").attr("disabled", true);
					} else {
						$("#ulbPlumber").hide();
						$("#licensePlumber").show();
						$("#plumber").attr("disabled", true);
					}
					$(".ownerDetails").hide();
					var dateFields = $('.Moredatepicker');
					dateFields.each(function() {
						var fieldValue = $(this).val();
						if (fieldValue.length > 10) {
							$(this).val(fieldValue.substr(0, 10));
						}
					});

					$("#fromtoperiod").hide();
					$("#plumberName").prop("readonly", true);

					if ($("#taxPayerFlag").val() == 'Y') {
						$("#pandiv1").show();
					} else {
						$("#pandiv1").hide();
					}

					$("#taxPayerFlag").change(function() {
						debugger;
						var chk = $('#taxPayerFlag').val();
						if (chk == "Y") {

							$("#pandiv1").show();
							$("#taxPayerFlag").val("Y");
							$("#panNo").data('rule-required', true);

						} else {
							$("#pandiv1").hide();
							$("#taxPayerFlag").val("N");
							$("#panNo").data('rule-required', false);
						}

					});

					$('.p_element').hide();
					$("#trmGroup1").change(
							function(e) {
								debugger;
								if ($('#trmGroup1 option:selected')
										.attr('code') == "H") {
									$('#trans-restaurant').hide();
									$('#trans-hotel').show();
									$('#hotelNumber').prop("disabled", false);
								} else if ($('#trmGroup1 option:selected')
										.attr('code') == "RFC") {
									$('#trans-hotel').hide();
									$('#trans-restaurant').show();
									$('#restaurantNumber').prop("disabled",
											false);
								} else {
									$('#trans-restaurant').hide();
									$('#trans-hotel').hide();
									$('#hotelNumber').prop("disabled", true);
									$('#restaurantNumber').prop("disabled",
											true);
								}

							});

					/*
					 * var propchecked = $('#ExistingProperty').is(':checked');
					 * if (propchecked) { $("#propertyNo").prop("readonly",
					 * false).data( 'rule-required', true); } else {
					 * $("#propertyNo").val("");
					 * $("#propertyOutstanding").val("");
					 * $("#propertyNo").prop("readonly", true).data(
					 * 'rule-required', false); }
					 */
					$("#chargesDiv").hide();

					if ($('#free').val() == 'Y' || $('#free').val() == 'N') {
						$('#chekListChargeId').hide();
						$('#divSubmit').show();
					}

					if ($('#free').val() == 'O') {
						$('#chekListChargeId').show();
						$('#divSubmit').hide();
					}

					$("#tbl2").hide();

					if ($('#povertyLineId').val() == 'N') {
						$("#bpldiv").hide();
					}
					if ($('#povertyLineId').val() == 'Y') {
						$("#bpldiv").show();
						$("#bplNo").data('rule-required', true);
					} else {
						$("#bpldiv").hide();
						$("#bplNo").data('rule-required', false);
					}
					var checked = $('#ExistingConnection').is(':checked');
					if (checked) {

						$("#tbl2").show();
						$("#consumerNo0").data('rule-required', true);
					} else {

						$("#tbl2").hide();
						$("#consumerNo0").data('rule-required', false);
					}
					if ($('#applicantType option:selected').attr('code') == "O"
							|| $('#applicantType option:selected').attr('code') == "G"
							|| $('#applicantType option:selected').attr('code') == "TR") {
						$("#OrgName").show();
						$("#orgName").data('rule-required', true);
						if ($('#applicantType option:selected').attr('code') == "O") {
							$("#orgLabel").show();
							$("#grpLabel").hide();
							$("#trustLabel").hide();
						}
						if ($('#applicantType option:selected').attr('code') == "G") {
							$("#grpLabel").show();
							$("#orgLabel").hide();
							$("#trustLabel").hide();
						}
						if ($('#applicantType option:selected').attr('code') == "TR") {
							$("#trustLabel").show();
							$("#grpLabel").hide();
							$("#orgLabel").hide();
						}
					} else {
						$("#orgName").val("");
						$("#OrgName").hide();
						$("#orgName").data('rule-required', false);
					}
					if ($('#applicantType option:selected').attr('code') == "G"
							|| $('#applicantType option:selected').attr('code') == "g") {
						$(".ownerDetails").show();

						$('[id^="ownerTitle"]').data('rule-required', true);
						$('[id^="ownerFName"]').data('rule-required', true);
						$('[id^="ownerLName"]').data('rule-required', true);
						$('[id^="ownerGender"]').data('rule-required', true);

					}

					$("input[name='csmrInfo.csPtype']").click(function() {
						debugger
						if ($(this).attr('value') == 'U') {
							/*
							 * $("#plumberName").val("");
							 * $("#plumberName").prop("readonly", true)
							 * .data('rule-required', false);
							 */
							$("#ulbPlumber").show();
							$("#licensePlumber").hide();
							$("#licPlumber").attr("disabled", true);
							$("#plumber").attr("disabled", false);

						} else if ($(this).attr('value') == 'L') {
							/*
							 * $("#plumberName").prop("readonly", false)
							 * .data('rule-required', true);
							 */
							$("#ulbPlumber").hide();
							$("#licensePlumber").show();
							$("#plumber").attr("disabled", true);
							$("#licPlumber").attr("disabled", false);
						} else {
							/*
							 * $("#plumberName").prop("readonly", false)
							 * .data('rule-required', true);
							 */
						}
					});

					if ($("input[name='csmrInfo.csPtype']").attr('value') == 'U') {
						debugger;
						$("#ulbPlumber").show();
						$("#licensePlumber").hide();
						$("#licPlumber").attr("disabled", true);
					} else {
						$("#ulbPlumber").hide();
						$("#licensePlumber").show();
						$("#plumber").attr("disabled", true);
					}

					$("#billing").click(function() {
						var chk = $('#billing').is(':checked');
						if (chk) {

							$("#hideBillingDetails").hide();
							$('#hiddenBillingSame').val("Y");
							$("#billingAreaName").data('rule-required', false);
							$("#billingPinCode").data('rule-required', false);

						} else {
							$('#hiddenBillingSame').val("N")
							$("#hideBillingDetails").show();
							$("#billingAreaName").data('rule-required', true);
							$("#billingPinCode").data('rule-required', true);
						}

					});

					/*
					 * $("#ExistingProperty").click( function() { var checked =
					 * $('#ExistingProperty').is( ':checked'); if (checked) {
					 * $("#propertyNo").prop("readonly", false)
					 * .data('rule-required', true); } else {
					 * $("#propertyNo").val("");
					 * $("#propertyOutstanding").val("");
					 * $("#propertyNo").prop("readonly", true)
					 * .data('rule-required', false); } });
					 */

					$("#ExistingConnection").click(function() {
						var checked = $('#ExistingConnection').is(':checked');
						if (checked) {
							$("#consumerNo").prop("readonly", false);
							$("#deleteConnection").removeClass("disabled");
							$("#addConnection").removeClass("disabled");
							$("#tbl2").show();
							$("#consumerNo0").data('rule-required', true);
						} else {
							$("#consumerNo0").val("");
							$("#connectionSize0").val("");
							$("#noOfTaps0").val("");
							$("#connectionSize").prop("disabled", false);
							$("#noOfTaps").prop("readonly", false);
							$("#consumerNo").prop("readonly", true);
							$("#deleteConnection").addClass("disabled");
							$("#addConnection").addClass("disabled");
							var cnt = $('#tbl2 tr').length - 1;
							while (cnt > 1) {
								$('#tbl2 tr:last-child').remove();
								cnt--;
							}

							$("#tbl2").hide();
							$("#consumerNo0").data('rule-required', false);
						}
					});
					$("#typeOfApplication").change(function(e) {

						if ($("#typeOfApplication").val() == 'T') {
							$("#fromtoperiod").show();
							$("#fromdate").data('rule-required', true);
							$("#todate").data('rule-required', true);
						} else {
							$("#fromdate").val("");
							$("#todate").val("");
							$("#fromtoperiod").hide();
							$("#fromdate").data('rule-required', false);
							$("#todate").data('rule-required', false);
						}
					});

					$("#povertyLineId").change(function(e) {

						if ($("#povertyLineId").val() == 'Y') {
							$("#bpldiv").show();
							$("#bplNo").data('rule-required', true);
						} else {
							$("#bpldiv").hide();
							$("#bplNo").data('rule-required', false);
						}
					});

					$("#applicantType").change(
							function(e) {

								if ($('#applicantType option:selected').attr(
										'code') == "O"
										|| $('#applicantType option:selected')
												.attr('code') == "G"
										|| $('#applicantType option:selected')
												.attr('code') == "TR") {
									$("#OrgName").show();
									$("#orgName").data('rule-required', true);

									if ($('#applicantType option:selected')
											.attr('code') == "O") {
										$("#orgLabel").show();
										$("#grpLabel").hide();
										$("#trustLabel").hide();
									}
									if ($('#applicantType option:selected')
											.attr('code') == "G") {
										$("#orgLabel").hide();
										$("#grpLabel").show();
										$("#trustLabel").hide();
									}
									if ($('#applicantType option:selected')
											.attr('code') == "TR") {
										$("#orgLabel").hide();
										$("#grpLabel").hide();
										$("#trustLabel").show();
									}
								} else {
									$("#orgName").val("");
									$("#OrgName").hide();
									$("#orgName").data('rule-required', false);
								}
								if ($('#applicantType option:selected').attr(
										'code') == "G"
										|| $('#applicantType option:selected')
												.attr('code') == "g") {
									$(".ownerDetails").show();
									$('[id^="ownerTitle"]').data(
											'rule-required', true);
									$('[id^="ownerFName"]').data(
											'rule-required', true);
									$('[id^="ownerLName"]').data(
											'rule-required', true);
									$('[id^="ownerGender"]').data(
											'rule-required', true);
								} else {
									$(".ownerDetails").hide();
									$('[id^="ownerTitle"]').data(
											'rule-required', false);
									$('[id^="ownerFName"]').data(
											'rule-required', false);
									$('[id^="ownerLName"]').data(
											'rule-required', false);
									$('[id^="ownerGender"]').data(
											'rule-required', false);
								}
							});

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
						/*
						 * this.form.reset(); resetWaterForm();
						 * resetOtherFields();
						 */
						proceed();
					});
					if ($('#hiddenConsumerSame').val() == "Y") {
						$("#isConsumer").attr("checked", "checked");
					} else {
						$("#isConsumer").attr("checked", "");
					}
					if ($('#hiddenBillingSame').val() == "Y") {
						$("#billing").attr("checked", "checked");
					} else {
						$("#billing").attr("checked", "");
					}

					var chkConsumer = $('#isConsumer').is(':checked');
					if (chkConsumer) {

						$("#hideConsumerDetails").hide();
						$("#cbillingAreaName").data('rule-required', false);
						$("#cbillingPinCode").data('rule-required', false);
						$("#csName").data('rule-required', false);
						$("#csLname").data('rule-required', false);
						$("#csTitle").data('rule-required', false);

					} else {

						$("#hideConsumerDetails").show();
						$("#cbillingAreaName").data('rule-required', true);
						$("#cbillingPinCode").data('rule-required', true);
						$("#csName").data('rule-required', true);
						$("#csLname").data('rule-required', true);
						$("#csTitle").data('rule-required', true);
					}

					$("#isConsumer").click(
							function() {

								var chkConsumer = $('#isConsumer').is(
										':checked');
								if (chkConsumer) {
									$('#hiddenConsumerSame').val("Y");
									$("#hideConsumerDetails").hide();
									$("#cbillingAreaName").data(
											'rule-required', false);
									$("#cbillingPinCode").data('rule-required',
											false);

								} else {
									$('#hiddenConsumerSame').val("N");
									$("#hideConsumerDetails").show();
									$("#cbillingAreaName").data(
											'rule-required', true);
									$("#cbillingPinCode").data('rule-required',
											true);
								}

							});

				});

function saveWaterForm(element) {
	debugger;
	$("#applicantTitle").prop("disabled", false);
	$("#firstName").prop("disabled", false);
	$("#middleName").prop("disabled", false);
	$("#lastName").prop("disabled", false);
	$("#mobileNo").prop("disabled", false);
	$("#emailId").prop("disabled", false);
	$("#gender").prop("disabled", false);
	$("#aadharNo").val($("#aadharNo").val().replace(/\s/g, ''));
	if ($("#trmGroup1").val() == 0 && $("#trmGroup2").val() == 0) {
		$('a[href$="#waterconnectiondetails"]').removeClass('collapsed');
		$('#waterconnectiondetails').addClass('in');
		return false;
	}
	if ($('#accept').is(':checked')) {
		if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(
				":checked").val() == 'N') {
			return saveOrUpdateForm(
					element,
					"Your application for new Water connection saved successfully!",
					'NewWaterConnectionForm.html?PrintReport', 'save');
		} else if ($("input:radio[name='offlineDTO.onlineOfflineCheck']")
				.filter(":checked").val() == 'Y') {
			return saveOrUpdateForm(
					element,
					"Your application for new Water connection saved successfully!",
					'NewWaterConnectionForm.html?redirectToPay', 'save');
		} else {
			return saveOrUpdateForm(
					element,
					"Your application for new Water connection saved successfully!",
					'CitizenHome.html', 'save');
		}
	} else {
		showErrormsgboxTitle("Please accept terms and conditions");
	}
}
function removeRow(cnt) {

	if ($('#tbl1 tr').size() > 2) {
		$("#tr" + cnt).remove();
		reorderOwner();
		cnt--;
	} else {
		var msg = "can not remove";
		showErrormsgboxTitle(msg);
	}
}

function removeConnection(cntConnection) {

	if ($('#tbl2 tr').size() > 2) {

		$("#row" + cntConnection).remove();
		reorderConnection();
		cntConnection--;

	} else {
		var msg = "can not remove";
		showErrormsgboxTitle(msg);
	}

}

function reorderConnection() {
	$('.appendableClass')
			.each(
					function(i) {

						// Ids
						$(this).find("input:text:eq(0)").attr("id",
								"consumerNo" + (i));
						$(this).find("input:text:eq(0)").attr("onblur",
								"checkDuplicateCcn(" + (i) + ")");
						$(this).find("input:text:eq(1)").attr("id",
								"noOfTaps" + (i));
						$(this).find("select:eq(0)").attr("id",
								"connectionSize" + (i));
						$(this).closest("tr").attr("id", "row" + (i));
						// names
						$(this).find("input:text:eq(0)").attr("name",
								"csmrInfo.linkDetails[" + (i) + "].lcOldccn");
						$(this).find("input:text:eq(1)").attr("name",
								"csmrInfo.linkDetails[" + (i) + "].lcOldtaps");
						$(this).find("select:eq(0)").attr(
								"name",
								"csmrInfo.linkDetails[" + (i)
										+ "].lcOldccnsize");
						$(this).find("#deleteConnection").attr("onclick",
								"removeConnection(" + (i) + ")");
					});

}

function reorderOwner() {
	$('.ownerClass')
			.each(
					function(i) {
						// Ids
						$(this).find("input:text:eq(0)").attr("id",
								"ownerFName" + (i));
						$(this).find("input:text:eq(1)").attr("id",
								"ownerMName" + (i));
						$(this).find("input:text:eq(2)").attr("id",
								"ownerLName" + (i));
						$(this).find("input:text:eq(3)").attr("id",
								"ownerUID" + (i));
						$(this).find("select:eq(0)").attr("id",
								"ownerTitle" + (i));
						$(this).find("select:eq(1)").attr("id",
								"ownerGender" + (i));
						$(this).closest("tr").attr("id", "tr" + (i));
						// names
						$(this).find("input:text:eq(0)").attr(
								"name",
								"csmrInfo.ownerList[" + (i)
										+ "].ownerFirstName");
						$(this).find("input:text:eq(1)").attr(
								"name",
								"csmrInfo.ownerList[" + (i)
										+ "].ownerMiddleName");
						$(this).find("input:text:eq(2)")
								.attr(
										"name",
										"csmrInfo.ownerList[" + (i)
												+ "].ownerLastName");
						$(this).find("input:text:eq(3)").attr("name",
								"csmrInfo.ownerList[" + (i) + "].caoUID");
						$(this).find("select:eq(0)").attr("name",
								"csmrInfo.ownerList[" + (i) + "].ownerTitle");
						$(this).find("select:eq(1)").attr("name",
								"csmrInfo.ownerList[" + (i) + "].gender");
						$(this).find("#deleteOwner").attr("onclick",
								"removeRow(" + (i) + ")");
					});
}

function getChecklistAndCharges(element) {
	debugger;
	var errorList = [];
	var flag = false;
	if ($("#frmNewWaterForm").valid()) {
		// $("#applicantTitle").prop("disabled", false);
		$("#csOname").prop("disabled", false);
		$("#opincode").prop("disabled", false);
		$("#csOadd").prop("disabled", false);
		$("#mobileNo").prop("disabled", false);
		$("#emailId").prop("disabled", false);
		$("#csOGender").prop("disabled", false);

	}
	if ($("#propOutStanding").val() == 'Y') {
		errorList
				.push(getLocalMessage('Property Dues Exist Could Not Proceed For New Connection'));
		displayErrorsOnPage(errorList);
	}

	if (errorList.length == 0)
		var errorList = validateFormDetails();
	if (errorList.length == 0) {
		debugger;
		var formName = findClosestElementId(element, 'form');
		var theForm = '#' + formName;
		var requestData = {};
		requestData = __serializeForm(theForm);
		var URL = 'NewWaterConnectionForm.html?getCheckListAndCharges';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false,
				'html');
		/*
		 * var returnData = __doAjaxRequestValidationAccor(element, URL, 'POST',
		 * requestData, false, 'html');
		 */

		if (returnData) {
			var divName = '#validationDiv';
			$(divName).removeClass('ajaxloader');
			$(divName).html(returnData);
			$(divName).show();
			var free = $('#free').val();
			if (free == 'N' || free == 'Y') {
				// $("#applicantDetails").show();
				$('#chekListChargeId').hide();
				$('a[href$="#Applicant"]').addClass('collapsed');
				$('#Applicant').removeClass('in');
			} else {
				$('#chekListChargeId').show();
				// $("#applicantDetails").hide();
				$('.required-control').next().children().addClass(
						'mandColorClass');
			}

		}
	} else {
		displayErrorsOnPage(errorList);
	}

}

function resetWaterForm() {
	$('input[type=text]').val('');
	$(".alert-danger").hide();
	$("#frmNewWaterForm").validate().resetForm();
}

function clearCheckListAndCharges(id, value) {

	var URL = 'NewWaterConnectionForm.html?clearCheckListAndCharges';
	var returnData = __doAjaxRequest(URL, 'POST', '', false);
	var divName = '#validationDiv';
	$(divName).removeClass('ajaxloader');
	$(divName).html(returnData);
	$(divName).show();
	$("#" + id).val(value);
	if (id == 'trmGroup1') {
		$("#trmGroup1").val("0");
		$("#trmGroup2").val("0");
		$("#trmGroup3").val("0");
		$("#trmGroup4").val("0");
	}
	if (id == 'trmGroup2') {
		$("#" + id).val("0");
		$("#trmGroup1").val("0");
	}

}

function saveWaterForm(element) {
	debugger;
	if ($('#accept').is(':checked')) {
		if ($("input:radio[name='offlineDTO.onlineOfflineCheck']").filter(
				":checked").val() == 'N'
				|| $("input:radio[name='offlineDTO.onlineOfflineCheck']")
						.filter(":checked").val() == 'P') {
			return saveOrUpdateForm(
					element,
					"Your application for new Water connection saved successfully!",
					'NewWaterConnectionForm.html?PrintReport',
					'SaveAndViewApplication');
		} else if ($("input:radio[name='offlineDTO.onlineOfflineCheck']")
				.filter(":checked").val() == 'Y') {
			return saveOrUpdateForm(
					element,
					"Your application for new Water connection saved successfully!",
					'NewWaterConnectionForm.html?redirectToPay',
					'SaveAndViewApplication');
		} else {
			return saveOrUpdateForm(
					element,
					"Your application for new Water connection saved successfully!",
					'AdminHome.html', 'SaveAndViewApplication');
		}
	} else {
		showErrormsgboxTitle("Please accept terms and conditions");
	}
}

function showViewFormJsp(element) {

	var formName = "frmNewWaterForm";
	var theForm = '#' + formName;
	var requestData = {};
	requestData = __serializeForm(theForm);
	var URL = 'NewWaterConnectionForm.html?ShowViewForm';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	var divName = '#validationDiv';
	$(divName).removeClass('ajaxloader');
	$(divName).html(returnData);
	$(divName).show();

}

function editApplicationForm(element) {
	var requestData = {};
	var URL = 'NewWaterConnectionForm.html?EditApplicationForm';
	var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
	var divName = '#validationDiv';
	$(divName).removeClass('ajaxloader');
	$(divName).html(returnData);
	$(divName).show();
}

function continueForPayment(element) {
	if ($("#onlineOfflinePay").val() == 'N'
			|| $("#onlineOfflinePay").val() == 'P') {
		window.open('NewWaterConnectionForm.html?PrintReport', '_blank');
	} else if ($("#onlineOfflinePay").val() == 'Y') {
		closebox("", "NewWaterConnectionForm.html?redirectToPay");
	}
}

function getPropertyDetails(element) {
	debugger;
	var propertyNo = $("#propertyNo").val();
	var theForm = '#frmNewWaterForm';
	if (propertyNo != '') {
		var requestData = {};
		requestData = __serializeForm(theForm);

		var URL = 'NewWaterConnectionForm.html?getPropertyDetails';
		var returnData = __doAjaxRequest(URL, 'POST', requestData, false);
		var errMsg = returnData["errMsg"];
		if (errMsg != '' && errMsg != undefined) {
			var errorList = [];
			errorList.push(errMsg);
			showMessageOnSubmit(errMsg, 'NewWaterConnectionForm.html');
		} else {
			$(formDivName).html(returnData);
			$("#propertyNo").attr("readonly", true);
			// prepareTag();
		}
	}

}

function checkDuplicateCcn(index) {
	debugger
	var ccnNo = $("#consumerNo" + index).val().trim();
	var duplicate = '';
	var myarray = new Array();
	for (i = 0; i < index; i++) {
		myarray[i] = $("#consumerNo" + i).val();
	}

	if (myarray.includes(ccnNo)) {
		duplicate = 'There is an existing connection with same number';
	}

	if (duplicate != '') {
		var errorList = [];
		errorList.push(duplicate);
		displayErrorsOnPage(errorList);
	} else {
		if (ccnNo != '') {
			var divName = formDivName;
			var requestData = {
				"ccnNo" : ccnNo,
			}
			var response = __doAjaxRequest(
					'NewWaterConnectionForm.html?getConnectionDetails', 'post',
					requestData, false, 'json');

			if (response.csIdn != 0) {
				$("#connectionSize" + index).val(response.csCcnsize);
				$("#noOfTaps" + index).val();
			} else {
				var errorList = [];
				errorList
						.push(getLocalMessage('Connection Number Does Not Exists'));
				displayErrorsOnPage(errorList);
			}
		}

	}
}

function getConnectionSize() {
	debugger;
	var bplNo = $("#bplNo").val();
	if (bplNo != '') {
		if (bplNo == 'Y') {
			$("#isBhagirathi").show();
			$("#notBhagirathi").hide();
			$("#withoutBhagiRathi").attr("disabled", true);
			$("#withBhagiRathi").attr("disabled", false);
		} else {
			$("#isBhagirathi").hide();
			$("#notBhagirathi").show();
			$("#withBhagiRathi").attr("disabled", true);
			$("#withoutBhagiRathi").attr("disabled", false);
		}
	}
}

function validateBhagirathiConnection() {
	debugger;
	var bplNo = $("#bplNo").val();
	if (bplNo != '') {
		var withBhagiRathi = $("#withBhagiRathi").val();

		if (bplNo == 'Y') {
			if (withBhagiRathi != '') {

				var bhagiRathi = $("#withBhagiRathi").find("option:selected")
						.attr('code');
				if (bhagiRathi != '0.5') {
					var errorList = [];
					errorList
							.push(getLocalMessage('Selecting Other Connection Size Than 0.5 Inch May Incurr Extra Charges'));
					displayErrorsOnPage(errorList);
				}
			}
		}
	} else {
		$("#withoutBhagiRathi").val('');
		var errorList = [];
		errorList
				.push(getLocalMessage('Please Select Bhagirathi Connection Type'));
		displayErrorsOnPage(errorList);
	}
}

function showMessageOnSubmit(message, redirectURL) {
	debugger;
	var errMsgDiv = '.msg-dialog-box';
	var cls = "Ok";

	var d = '<h5 class=\'text-center text-blue-2 padding-5\'>' + message
			+ '</h5>';
	d += '<div class=\'text-center\'><input type=\'button\' class= "btn btn-success" value=\''
			+ cls + '\'  id=\'btnNo\' onclick="proceed()"/></div>';

	$(errMsgDiv).addClass('ok-msg').removeClass('warn-msg');
	$(errMsgDiv).html(d);
	$(errMsgDiv).show();
	$('#btnNo').focus();
	showPopUpMsg(errMsgDiv);
}

function showPopUpMsg(childDialog) {
	$.fancybox({
		type : 'inline',
		href : childDialog,
		openEffect : 'elastic',
		closeBtn : false,
		helpers : {
			overlay : {
				closeClick : false
			}
		},
		keys : {
			close : null
		}
	});
	return false;
}

function proceed() {
	window.location.href = "NewWaterConnectionForm.html";
}

function fnValidatePAN(Obj) {
	debugger
	$('.error-div').hide();
	var errorList = [];
	Obj = $('#panNo').val();
	if (Obj != "") {
		ObjVal = Obj;
		var panPat = /^([a-zA-Z]{5})(\d{4})([a-zA-Z]{1})$/;
		var code = /([C,P,H,F,A,T,B,L,J,G])/;
		var code_chk = ObjVal.substring(3, 4);
		if (ObjVal.search(panPat) == -1) {
			errorList.push('Invaild PAN Number');
			/* $('#advPanno').val(""); */
		} else if (code.test(code_chk) == false) {
			errorList.push('Invaild PAN Number');
			/* $('#advPanno').val(""); */
		}
	}
	if (errorList.length > 0) {
		displayErrorsOnPage(errorList);
	}
	return errorList;
}

function validateFormDetails() {
	var errorList = [];
	var propertyNo = $("#propertyNo").val().trim();
	var bplNo = $("#bplNo").val();
	var csOname = $("#csOname").val();
	if (propertyNo == '') {
		errorList.push(getLocalMessage('Please Select Property No.'));
	}

	if (bplNo == '') {
		errorList.push(getLocalMessage('Please Select BPL Connection'));
	}
	if (csOname == '') {
		errorList.push(getLocalMessage('Please Enter Owner Name'));
	}
	var chkConsumer = $('#isConsumer').is(':checked');
	if (!chkConsumer) {
		var csFirstName = $("#csFirstName").val().trim();
		var csAddress1 = $("#csAddress1").val().trim();
		var csPinCode = $("#csPinCode").val();
		var csMobileNo = $("#csMobileNo").val().trim();

		if (csFirstName == '') {
			errorList.push(getLocalMessage('Please Enter Consumer Name'));
		}
		if (csAddress1 == '') {
			errorList.push(getLocalMessage('Please Enter Consumer Address'));
		}
		if (csPinCode == '') {
			errorList.push(getLocalMessage('Please Enter Consumer Pincode'));
		}
		if (csMobileNo == '') {
			errorList.push(getLocalMessage('Please Enter Consumer Mobile No.'));
		}

	}
	var codDwzid1 = $("#codDwzid1").val();
	var codDwzid2 = $("#codDwzid2").val();
	if (codDwzid1 == 0) {
		errorList.push(getLocalMessage('Please Enter Consumer Zone Code'));
	}
	if (codDwzid2 == 0) {
		errorList.push(getLocalMessage('Please Enter Consumer Ward No.'));
	}
	var chk = $('#billing').is(':checked');
	if (!chk) {
		var billingAreaName = $("#billingAreaName").val().trim();
		var billingPinCode = $("#billingPinCode").val().trim();

		if (billingAreaName == '') {
			errorList.push(getLocalMessage('Please Enter Billing Area Name'));
		}
		if (billingPinCode == '') {
			errorList.push(getLocalMessage('Please Enter Billing Pin Code'));
		}

	}

	var typeOfApplication = $("#typeOfApplication").val();
	var trmGroup1 = $("#trmGroup1").val();

	if (typeOfApplication == '') {
		errorList.push(getLocalMessage('Please Select Type Of Application'));
	}

	if (trmGroup1 == 0) {
		errorList.push(getLocalMessage('Please Select Terrif Category'));
	}

	else {
		if ($('#trmGroup1 option:selected').attr('code') == "H") {
			var hotelNumber = $("#hotelNumber").val().trim();
			if (hotelNumber == '') {
				errorList.push(getLocalMessage('Please Enter No. Of Rooms'));
			}
		} else if ($('#trmGroup1 option:selected').attr('code') == "RFC") {
			var restaurantNumber = $("#restaurantNumber").val().trim();
			if (restaurantNumber == '') {
				errorList.push(getLocalMessage('Please Enter No. Of Tables'));
			}
		}
	}

	if (bplNo != '') {
		if (bplNo == 'N') {
			var withoutBhagiRathi = $("#withoutBhagiRathi").val();
			if (withoutBhagiRathi == 0) {
				errorList.push(getLocalMessage('Please Select Conection Size'));
			}
		} else {
			var withBhagiRathi = $("#withBhagiRathi").val();
			if (withBhagiRathi == 0) {
				errorList.push(getLocalMessage('Please Select Conection Size'));
			}
		}
	}
	/*
	 * var csCcnsize = $("#csCcnsize").val(); if (csCcnsize == 0) {
	 * errorList.push(getLocalMessage('Please Select Conection Size')); }
	 */

	if ($("input[name='csmrInfo.csPtype']").attr('value') == 'U') {
		var plumber = $("#plumber").val();
		if (plumber == '') {
			errorList.push(getLocalMessage('Please Select Plumber Name'));
		}
	} else {
		var licPlumber = $("#licPlumber").val();
		if (licPlumber == '') {
			errorList.push(getLocalMessage('Please Select Plumber Name'));
		}
	}

	var checked = $('#ExistingConnection').is(':checked');
	if (checked) {
		$("#tbl2 tbody tr")
				.each(
						function(i) {
							var consumerNo = $("#consumerNo" + i).val().trim();
							if (consumerNo == '') {
								errorList
										.push(getLocalMessage('Please Select Conection No. For Entry No.')
												+ (i + 1));
							} else {
								validateConnectionNo(consumerNo, errorList, i);
							}
						});
	}
	return errorList;
}

function validateConnectionNo(data, errorList, i) {
	debugger;

	var divName = formDivName;
	var requestData = {
		"ccnNo" : data,
	}
	var response = __doAjaxRequest(
			'NewWaterConnectionForm.html?getConnectionDetails', 'post',
			requestData, false, 'json');

	if (response.csIdn != 0) {

		return errorList;
	} else {
		errorList
				.push(getLocalMessage('Connection Number Does Not Exists for Entry No.')
						+ (i + 1));
	}
}
