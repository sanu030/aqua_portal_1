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
	function acceptanceCheck() {
		var ajaxResponse = __doAjaxRequest(
				'eKycUpdateForm.html?accept', 'POST', {}, false, 'html');

		$(".content").html(ajaxResponse);
		return false;
	}
</script>

<!-- Start Content here -->
<div class="content">
	<!-- Start info box -->
	<div class="widget">
		<div class="widget-header">
			<h2>e-KYC Registration</h2>
			<div class="additional-btn">
				<a href="#" data-toggle="tooltip" data-original-title="Help"><i
					class="fa fa-question-circle fa-lg"></i><span class="hide">Help</span></a>
			</div>
		</div>
		<div class="widget-content padding">
			<form id="" name="" class="form-horizontal form" action=""
				method="post">
				<div class="panel-group accordion-toggle"
					id="accordion_single_collapse">
					<!-- Consumer Details -->
					<div class="panel panel-default">
						<div class="panel-heading">
							<h4 type="h4" class="panel-title table" id="">
								<a data-toggle="collapse" class=""
									data-parent="#accordion_single_collapse" href="#1">Disclaimer
									- Terms and Conditions</a>
							</h4>
						</div>
						<div id="1" class="panel-collapse collapse in">
							<div class="panel-body padding-left-10 padding-right-10">
								<p>For e-KYC registration following documents are required.</p>
								<p>Kindly fill & scan the e-KYC form in given format &
									upload along with other document</p>

							</div>
						</div>
					</div>
					<div class="panel panel-default">
						<div class="panel-heading"></div>
						<div id="2" class="panel-collapse collapse in">
							<div class="panel-body padding-left-10 padding-right-10">
								<div class="table-responsive padding-left-0 padding-right-0">
									<table class="table table-bordered">
										<thead>
											<tr>
												<th class="text-center">Sr. No.</th>
												<th class="text-center">Category</th>
												<th class="text-center">Documents</th>
												<th class="text-center">Download e-KYC Form</th>
											</tr>
										</thead>
										<tbody>
											<tr>
												<th class="text-center vertical-align-middle">1</th>
												<td class="vertical-align-middle">For Individual
													connection</td>
												<td class="text-center vertical-align-middle">
													1.Driving license 2. Aadhar Card 3.Passport 4. Election
													card 5. Self attestation Affidavit</td>
												<td class="text-center vertical-align-middle"><a
													class='btn btn-danger  btn-sm ' title='Download e-KYC Form'
													href="images/Individual.pdf" target="_blank"><i
														class='fa fa-download''></i></a></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">2</th>
												<td>For Slum Connection</td>
												<td class="text-center vertical-align-middle">1.
													Authority letter of all residents with name and sign, 2.
													Current water charges bill copy</td>
												<td class="text-center vertical-align-middle"><a
													class='btn btn-danger  btn-sm ' title='Download e-KYC Form'
													href="images/Slum.pdf" target="_blank"><i
														class='fa fa-download''></i></a></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">3</th>
												<td>For Co-op Hsg.Soc./ Industrial Co-op Soc.</td>
												<td class="text-center vertical-align-middle">
													1.Authority letter of co-op society on society's letter
													head (Withsign and rubber stamp, 2. Current water charges
													bill copy</td>
												<td class="text-center vertical-align-middle"><a
													class='btn btn-danger  btn-sm ' title='Download e-KYC Form'
													href="images/Society.pdf" target="_blank"><i
														class='fa fa-download''></i></a></td>
											</tr>
											<tr>
												<th class="text-center vertical-align-middle">4</th>
												<td>For Industrial use connection</td>
												<td class="text-center vertical-align-middle">1.
													Authority letter on company's letter head (With sign and
													rubber stamp) 2. Current water charges bill copy</td>
												<td class="text-center vertical-align-middle"><a
													class='btn btn-danger  btn-sm ' title='Download e-KYC Form'
													href="images/Industrial.pdf" target="_blank"><i
														class='fa fa-download''></i></a></td>

											</tr>

										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="text-center col-sm-12 margin-bottom-10">
					<button type="button" class="btn btn-success "
						onclick="acceptanceCheck();" title="Accept">Accept</button>
				</div>
			</form>
			<!-- End of info box -->
		</div>
	</div>


</div>
