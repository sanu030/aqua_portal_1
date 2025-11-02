var getAllLocations = "locations/ajax/fetchData.html?input=";
var getAllLocationsByPinCode="grievance.html?getAllLocationsByPinCode";
var getAllLocationsByOrgId="locations/ajax/getAllLocationsByOrgId.html";

$(document).ready(function(){

	getGeoLocation();

	$('.Complaint input[type="radio"]').click(function(){
		if($(this).attr("value")=="NewComplaint"){
			$(".box").not(".NewComplaint").hide();
			$(".NewComplaint").show();
		}
		if($(this).attr("value")=="ReopenComplaint" || reopenComplaintMode =="true"){
			$(".box").not(".ExistingComplaint").hide();
			$(".ExistingComplaint").show();
			var response = __doAjaxRequest("grievance.html?getAllGrievanceRaisedByRegisteredCitizenView",'post',"",false,'html');
			$('#reopenComplaintId').html(response);
		}       
	});


	$('#orgId').change(function() {
		var org =$('#orgId').val();
		$('#departmentComplaint').html('');
		$('#departmentComplaint').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
		$('#location').html('');
		$('#location').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
		$('#complaintType').html('');
		$('#complaintType').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
		if(org !="" && org!="0"){
			var requestData = {"orgId":$('#orgId').val()}
			var response = __doAjaxRequest('grievance.html?grievanceDepartments','post',requestData,false,'json');

			$.each(response, function(index, value) {
				$('#departmentComplaint').append($("<option></option>").attr("value",value.lookUpId).attr("code",value.lookUpCode).text(value.lookUpDesc));
			});
			$('#departmentComplaint').trigger('chosen:updated');	
		}
	});

	$(".rstButton").click(function() {      
		$('select').val('0').trigger('chosen:updated');
		$(".otp").html('');
	});

});

function resetFormData(){
	$('#GrievanceLocation').val('').trigger('chosen:updated');
	$('.alert').hide();
}

function getComplaintTypeAndLoc() {

	$('#location').html('');
	$('#location').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
	$('#complaintType').html('');
	$('#complaintType').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
	if( $('#departmentComplaint').val() > 0){

		var deptId=$('#departmentComplaint').val();
		var orgId =null;
		if($('#orgId').val()!=undefined){
			orgId =$('#orgId').val();
		}
		var requestData = {"deptId" : deptId,"orgId" : orgId };
		//Fetch Complaint Types
		var complaintRes = __doAjaxRequest('grievance.html?grievanceComplaintTypes','post',requestData,false,'json');

		$.each(complaintRes, function(index, value) {
			$('#complaintType').append($("<option></option>").attr("value",value.lookUpId).attr("code",value.lookUpCode).text(value.lookUpDesc));
		});
		$('#complaintType').trigger('chosen:updated');	



		var	LocResponse = __doAjaxRequest('grievance.html?grievanceLocations','post',requestData,false,'json');
		$.each(LocResponse, function(index, value) {
			$('#location').append($("<option></option>").attr("value",value.lookUpId).attr("code",value.lookUpCode).text(value.lookUpDesc));
		});
		$('#location').trigger('chosen:updated');	


	}

}

function getLocation() {
	var pinCode = document.getElementById("Pincode2").value;
	var requestData = 'pinCode='+pinCode;
	var response = __doAjaxRequest(getAllLocationsByPinCode,'post',requestData,false,'html');

	var locations = jQuery.parseJSON(response);
	if(locations.length > 0){
		var loc = locations[0];
		$('#location').val(loc.locId);
	}
}

function getPincode() {

	var id = document.getElementById("location").value;
	var orgId =null;
	if($('#orgId').val()!=undefined){
		orgId =$('#orgId').val();
	}

	var getPinCodeByLocation = "grievance.html?getPincodeByLocationId";
	var requestData = {"id":id,"orgId" : orgId};
	var response = __doAjaxRequest(getPinCodeByLocation,'post',requestData,false,'html');
	var obj = jQuery.parseJSON(response);
	if(!$.isEmptyObject(response)){
		$('#Pincode2').empty();
		if(response!=0){
			$('#Pincode2').val(response);
		}else
		{
			$('#Pincode2').val('');
		}
	}
}

function getOrganisation() {

	var distId = $('#district').val();
	$('#orgId').html('');
	$('#orgId').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
	$('#departmentComplaint').html('');
	$('#departmentComplaint').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
	$('#location').html('');
	$('#location').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
	$('#complaintType').html('');
	$('#complaintType').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
	if(distId!="" &&  distId!=0){
		var requestData = {"districtId":$('#district').val()}
		var response = __doAjaxRequest('grievance.html?grievanceOrganisations','post',requestData,false,'json');
		$.each(response, function(index, value) {
			$('#orgId').append($("<option></option>").attr("value",value.lookUpId).attr("code",value.lookUpCode).text(value.lookUpDesc));
		});
		$('#orgId').trigger('chosen:updated');	
	}

}

function generateOTP()
{

	var	formName =	findClosestElementId($("#care"), 'form');
	var theForm	=	'#'+formName;
	var url	=	$(theForm).attr('action')+"?sendOTP";
	var data	=	"mobileNo="+$("#MobileNumber").val();
	var returnData	=	__doAjaxRequest(url, 'post', data , false,'json');
	if(returnData == 'Y'){
		$(".alert").hide();	
		$("#btnOTP").attr('disabled',true);
		$(".otp").html(getLocalMessage("care.otpNote"));	
		setTimeout(function(){
       	 enableSubmit(); //this will send request again and again;
          }, 180000);
	}
	if(returnData == 'N'){

		$(".alert").html(getLocalMessage("care.validation.error.mobileNumber"));
		$(".alert").show();	
	}
	
}
function enableSubmit()
{
	$("#btnOTP").attr('disabled',false);
}

function getDepartment(){
	var org =$('#orgId').val();
	$('#departmentComplaint').html('');
	$('#departmentComplaint').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
	$('#location').html('');
	$('#location').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
	$('#complaintType').html('');
	$('#complaintType').append($("<option></option>").attr("value","0").text(getLocalMessage('selectdropdown'))).trigger('chosen:updated');
	if(org !="" && org!="0"){
		var requestData = {"orgId":$('#orgId').val()}
		var response = __doAjaxRequest('grievance.html?grievanceDepartments','post',requestData,false,'json');

		$.each(response, function(index, value) {
			$('#departmentComplaint').append($("<option></option>").attr("value",value.lookUpId).attr("code",value.lookUpCode).text(value.lookUpDesc));
		});
		$('#departmentComplaint').trigger('chosen:updated');	
	}

}

//  GeoLocation 
function getGeoLocation() {
	if (navigator.geolocation) {
		handleGeoLocationPermission();
	} else { 
		onsole.warn("Geolocation is not supported by this browser.");
	}
}

function handleGeoLocationPermission() {

	var geoSettings = {
			enableHighAccuracy: true,
			timeout: 5000,
			maximumAge: 0
	}

	navigator.permissions.query({name:'geolocation'}).then(function(result) {
		if (result.state == 'granted') {
			reportGeoLocationPermission(result.state);
			navigator.geolocation.getCurrentPosition(revealPosition);
		} else if (result.state == 'prompt') {
			reportGeoLocationPermission(result.state);
			navigator.geolocation.getCurrentPosition(revealPosition,positionDenied,geoSettings);

		} else if (result.state == 'denied') {
			reportGeoLocationPermission(result.state);
			//revokePermission();
		}
		result.onchange = function() {
			reportGeoLocationPermission(result.state);
		}
	});
}

function reportGeoLocationPermission(state) {
	console.log('Permission ' + state);
}

function revealPosition(position){
	var lat = position.coords.latitude;
	var long = position.coords.longitude;
	console.log("latitude: "+lat +" longitude: "+ long);
	$("#id_latitude").val(lat);
	$("#id_longitude").val(long);
}

function positionDenied(error){
	console.warn(`ERROR(${error.code}): ${error.message}`);
}


function revokePermission() {
	navigator.permissions.revoke({name:'geolocation'}).then(function(result) {
		report(result.state);
	});
}