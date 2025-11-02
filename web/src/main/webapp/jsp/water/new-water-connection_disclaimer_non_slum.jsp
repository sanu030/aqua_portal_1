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
				'NewWaterConnectionForm.html?accept', 'POST',
				{}, false, 'html');

		$(".content").html(ajaxResponse);
		return false;
}
</script>

<apptags:breadcrumb></apptags:breadcrumb>
<!-- Start Content here -->
<div>
	<p style="font-size: 15px; margin: 5px;" class="text-extra-large text-red text-center">
		<spring:message code="eip.citizen.rtsSpecificNote" text="If a consumer applies for RTS services after business hours (6:00 pm), on a public holiday, Saturday, or Sunday, the request will be processed on the next working day." />
	</p>
</div>
<div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>New Water Connection - Non Slum</h2>
			<div class="additional-btn"><a href="#" data-toggle="tooltip" data-original-title="Help"><i class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a> 
			</div>
		</div>
		<div class="widget-content padding">
			<form id="" name="" class="form-horizontal form" action="" method="post">
				<div class="panel-group accordion-toggle" id="accordion_single_collapse">
					<!-- Consumer Details -->
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#1">Disclaimer - Terms and Conditions</a></h4>
						</div>
						<div id="1" class="panel-collapse collapse in">
							<div class="panel-body padding-left-10 padding-right-10">
								<p>The following terms and conditions apply to New Water Connection Application facility made by Brihanmumbai Municipal Corporation (hereinafter BMC) to the citizens. All citizens using the online application facility are requested to, please, read them carefully before applying water connection application. By using the online application facility on this portal you accept these terms and conditions;</p>
								<p class="margin-top-5">As per government notification applicant is requested to submit proof of ownership of the place where connection sought and no due pending certificate from the Competent Authority </p>
								<p class="margin-top-5">In case of offline payment via challan , please pay the scrutiny fee at any CFC Counter within 30 days, otherwise your application will be treated as cancelled.</p>
							</div>
						</div>
					</div>
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#2">List of required documents for new water connection (Non-Slum)</a></h4>
						</div>
						<div id="2" class="panel-collapse collapse in">
							<div class="panel-body padding-left-10 padding-right-10">
								<div class="table-responsive padding-left-0 padding-right-0">
									<table class="table table-bordered">
										<thead>
											<tr>
												<th rowspan="3" class="text-center">Sr. No.</th>
												<th rowspan="3" class="text-center" width="25%">Documents</th>
												<th colspan="4" class="text-center">Type Of Connection</th>
											</tr>
											<tr>
												<th class="text-center">Water connection will be granted after submission of Occupation Certificate / Building Completion Certificate</th>
												<th class="text-center">Humanitarian Ground water connection will be granted  without Occupation Certificate / Building Completion Certificate</th>
												<th class="text-center">Labour drinking water connection on construction site where plans are approved by development authority</th>
												<th class="text-center">Construction water connection where plans are approved by Development Authority (Where extra water charges and extra sewerage charges are paid by the applicant)</th>
											</tr>
											<tr>
												<th class="text-center">1</th>
												<th class="text-center">2</th>
												<th class="text-center">3</th>
												<th class="text-center">4</th>
											</tr>
										</thead>
										<tbody>
											<tr>
												<th class="text-center vertical-align-middle">1</th>
												<td class="vertical-align-middle">Application form duly filled in every respect</td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">2</th>
												<td>If applicantis not the owner, then consent of premise's owner for new water connection</td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
												<td></td>
												<td></td>
												<td></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">3</th>
												<td>Plans approved by the Development Authority and corresponding Commencement Certificate issued by the concerned Development</td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">4</th>
												<td>Occupation Certificate issued, if any, by the concerned Development Authority</td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
												<td></td>
												<td></td>
												<td></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">5</th>
												<td>N.O.C. issued by the Executive Engineer, Water Works (P & R). In case of layout, separate N.O.C. shall also be enclosed for entire layout from Executive Engineer, Water Works (P & R).</td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span><div>(If not asked in IOD then not required)</div></td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
												<td></td>
												<td></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">6</th>
												<td>Valid Licence / Certificate issued for non-residential usage (i.e. Licence u/s. 394 of MMC Act issued by the concerned M.O.H. For running Hotel, Valid Shops & Establishment certificate etc.)</td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span><div>(If the trade is already existing)</div></td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span><div>(If the trade is already existing)</div></td>
												<td></td>
												<td></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">7</th>
												<td>Full Commencement Certificate Or Commencement Certificate for part of the building as issued by the Development Authority and an application duly signed by atleast 25% occupants, mentioning their flat numbers</td>
												<td></td>
												<td class="text-center vertical-align-middle"><span class="check-mark">&#10004;</span></td>
												<td></td>
												<td></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">8</th>
												<td>In case concent of the owner is not obtained on the application then, copy of recent rent receipt issued in the name of the applicant by the owned or any other relevant Proof of applicants occupancy of the </td>
												<td></td>
												<td></td>
												<td></td>
												<td></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">9</th>
												<td>Copy of payment receipt of latest water charges bill</td>
												<td></td>
												<td></td>
												<td></td>
												<td></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">10</th>
												<td>For residential water connection,</td>
												<td></td>
												<td></td>
												<td></td>
												<td></td>
											</tr>
										</tbody>
									</table>
								</div>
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
