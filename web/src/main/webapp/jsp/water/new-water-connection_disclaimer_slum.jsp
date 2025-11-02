<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script>
function acceptanceCheck(){
		var ajaxResponse = __doAjaxRequest(
				'NewWaterConnectionFormSlum.html?accept', 'POST',
				{}, false, 'html');

		$(".content").html(ajaxResponse);
		return false;
}
</script>

<apptags:breadcrumb></apptags:breadcrumb>
<div>
	<p style="font-size: 15px; margin:5px;" class="text-extra-large text-red text-center">
		<spring:message code="eip.citizen.rtsSpecificNote" text="If a consumer applies for RTS services after business hours (6:00 pm), on a public holiday, Saturday, or Sunday, the request will be processed on the next working day."/>
	</p>
</div>
<!-- Start Content here -->
<div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>New Water Connection - Slum</h2>
			<div class="additional-btn"><a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a> 
			</div>
		</div>
		<div class="widget-content padding">
			<div class="mand-label clearfix"><span>Field with <i class="text-red-1">*</i> is mandatory </span> 
			</div>
			<form id="" name="" class="form-horizontal form" action="" method="post">
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
					<!-- Consumer Details -->
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#1">Disclaimer - Terms and Conditions</a></h4>
						</div>
						<div id="1" class="panel-collapse collapse in">
							<div class="panel-body padding-left-10 padding-right-10">
								<p>The following terms and conditions apply to New Water Connection Application facility made by Brihanmumbai Municipal Corporation (hereinafter 'BMC') to the citizens. All citizens using the online application facility are requested to, please, read them carefully before applying water connection application. By using the online application facility on this portal you accept these terms and conditions.</p>
								<p class="margin-top-5">The Slum application documents used for proof of authenticity of structure such as Election card, Electro roll, Photo pass, Ration card ,Aadhar card agreement extract & proof of residence i.e. shall not be used as proof for availing connection on other application.</p>
								<p class="margin-top-5">As per government notification applicant is requested to submit proof of occupancy of the structure for which connection sought.</p>
								<p class="margin-top-5">In case of offline payment via challan , please pay the scrutiny fee at any CFC Counter within 30 days, otherwise your application will be treated as cancelled.</p>
							</div>
						</div>
					</div>
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#2">Following SLUM Hutments erected after 01.01.2000 are excluded From policy of granting Water connection :</a></h4>
						</div>
						<div id="2" class="panel-collapse collapse in">
							<div class="panel-body padding-left-10 padding-right-10">
								<ol type="1" class="margin-left-20">
									<li>Hutments existing on footpath and roads.</li> 
									<li>Non declared slums on private lands.</li> 
									<li>Hutments existing on seashore but not covered under gaothan& survey of land under use.</li> 
									<li>Hutments existing on land / properties developed for public purpose.</li> 
									<li>Hutments existing on land affected by project undertaken by GOVT/BMC such as SWD, Roads, Water etc.</li> 
									<li>Hutments existing on lands / area which are restrained by court for grant of water supply.</li>
									<li>Non Residential Hutments.</li>
								</ol>
							</div>
						</div>
					</div>
					
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#3">List of required documents for new water connection (Slum)</a></h4>
						</div>
						<div id="3" class="panel-collapse collapse in">
							<div class="panel-body padding-top-0">
								<h4>New Water Connection for Residential Purpose for slum existed prior to 01/01/2000</h4>
								<ol type="1" class="margin-left-20">
									<li>Duly Filled in Application Form</li> 
									<li>Any one of the following 4 documents showing that applicants' hutment existed on or prior to 01.01.2000 :-
										<ul type="disc" class="margin-left-20">
											<li>Photo Pass</li> 
											<li>Assessment Extract</li> 
											<li>Electoral Roll extract</li> 
											<li>Election Photo Identity Card</li>
										</ul>
									</li> 
									<li>Any one of the following 2 documents as Proof of the residence of applicants-
										<ul type="disc" class="margin-left-20">
											<li>Adhar Card at given address</li> 
											<li>Valid Ration Card at given address</li> 
										</ul>
									</li> 
									<li>If the applicant was not residing in the hutment prior to 1.1.2000, then it is necessary to submit copies of chain of purcahseaggrement with previous occupants since 1.1.2000</li> 
								</ol>
								<h4>New Water connection for Residential Purpose for slum existed after 01/01/2000</h4>
								<ol type="1" class="margin-left-20">
									<li>Duly Filled in Application Form</li> 
									<li>Any one of the following 2 documents as Proof of the residence of applicants
										<ul type="disc" class="margin-left-20">
											<li>Adhar Card at given address</li> 
											<li>Valid Ration Card at given address</li>
										</ul>
									</li> 
								</ol>
								<h4>New Water Connection for Non-Residential Purpose</h4>
								<ol type="1" class="margin-left-20">
									<li>Duly Filled in Application Form</li> 
									<li>Valid certificate issued by the Competent Authority for carrying out Non residential activity in premissess eg. License u/s. 394 of MMC Act issued for runnung Hotel, Valid Shops & Establishment certificate etc
									<li>Documentary proof showing the existence of structure on or prior to 01.01.2000</li>
								</ol>
								<p class="text-bold margin-top-10">Note: it is responsibility of applicant to give the correct information and if any incorrect information is found out the water connection is liable to cut off</p>
								<p class="text-bold margin-top-10">Note: If Scrutiny fees are not paid, your application will not be processed further.</p>
							</div>
						</div>
					</div>
				</div>
				<div class="text-center col-sm-12 margin-bottom-10">	
					<button type="button" class="btn btn-success " onclick="acceptanceCheck();" title="Accept">Accept</button>
				</div>
				</form>
		<!-- End of info box -->
	</div>
</div>
</div>
