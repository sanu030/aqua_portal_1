<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@page import="java.util.Date"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib uri="www.ABMFrameworkTag.org" prefix="frameworktag"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%
	response.setContentType("text/html; charset=utf-8");
%>
<script type="text/javascript" src="js/mainet/file-upload.js"></script>
<script type="text/javascript" src="js/mainet/validation.js"></script>
<script type="text/javascript" src="js/rnl/service/estateBookingForm.js"></script>
 <script>
$(document).ready(function() {
	 	 var unavailableDates=[];	
		<c:forEach items="${command.fromAndToDate}" var="record">		
		unavailableDates.push('${record}');
		</c:forEach> 
		
		function unavailable(date) {
		    dmy = date.getDate() + "-" + (date.getMonth() + 1) + "-" + date.getFullYear();
		    if ($.inArray(dmy, unavailableDates) == -1) {
		        return [true, ""];
		    } else {
		        return [false, "", "Unavailable"];
		    }
		}	
		
		$('.lessthancurrdateto').datepicker({
			dateFormat: 'dd/mm/yy',	
			changeMonth: true,
			changeYear: true,
			yearRange: "-100:-0",
			numberOfMonths: 2,
		    minDate: 0,
		    maxDate: '+6m',
	        beforeShowDay: unavailable,
	        onSelect: checkBookedDate,
			onClose: function() {$(this).valid();
			}
		    
		});
		
		$('.lessthancurrdatefrom').datepicker({
			dateFormat: 'dd/mm/yy',	
			changeMonth: true,
			changeYear: true,
			yearRange: "-100:-0",
			numberOfMonths: 2,
		    minDate: 0,
		    maxDate: '+6m',
	        beforeShowDay: unavailable,
		    onSelect: function(selected) {
				$(".lessthancurrdateto").datepicker("option","minDate", selected)	
					checkBookedDate();		
		      },
			 onClose: function() {$(this).valid();
			}
		});
			
	});

</script> 
 


 
<div class="widget">
	<div class="widget-header">
		<h2>Book Estate</h2>
		<apptags:helpDoc url="EstateBooking.html" />		
	</div>
	<div class="widget-content padding">
		<div class="mand-label clearfix">
			<span>Field with <i class="text-red-1">*</i> is mandatory
			</span>
		</div>
		 <div class="error-div alert alert-danger alert-dismissible" id="errorDivId" style="display: none;">
				<ul>
					<li><label id="errorId"></label></li>
				</ul>
		 </div>
		<form:form action="EstateBooking.html" method="POST" class="form-horizontal" name="estateBookingForm" id="estateBookingForm">
		    <jsp:include page="/jsp/tiles/validationerror.jsp" />
			<div class="panel-group accordion-toggle" id="accordion_single_collapse">
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse"
								data-parent="#accordion_single_collapse" href="#estate">
								Property Information </a>
						</h4>
					</div>
					<div id="estate" class="panel-collapse collapse in">
						<div class="panel-body">
							<div class="table-responsive">
								<table class="table table-bordered table-striped">
									<tr>
										<th width="50">Estate Code</th>
										<th width="180">Estate Name</th>
										<th width="50">Property Number</th>
										<th width="180">Property Name</th>
										<th width="50">Unit Number</th>
										<th width="100">Occupancy Type</th>
										<th width="80">Usage</th>
										<th width="80">Floor</th>
										<th width="100">Total Area</th>
									</tr>
									<tr>
										<td>${command.bookingReqDTO.estatePropResponseDTO.estateCode}</td>
										<td><c:choose><c:when test="${userSession.languageId eq 1}">${command.bookingReqDTO.estatePropResponseDTO.estateName}</c:when><c:otherwise>${command.bookingReqDTO.estatePropResponseDTO.estateNameReg}</c:otherwise></c:choose></td>
										<td>${command.bookingReqDTO.estatePropResponseDTO.propertyNo}</td>
										<td>${command.bookingReqDTO.estatePropResponseDTO.propName}</td>
										<td>${command.bookingReqDTO.estatePropResponseDTO.unit}</td>
										 <c:choose >
										         <c:when test="${userSession.languageId eq 1}">
													<td>${command.bookingReqDTO.estatePropResponseDTO.occupancy}</td>
													<td>${command.bookingReqDTO.estatePropResponseDTO.usage}</td>
													<td>${command.bookingReqDTO.estatePropResponseDTO.floor}</td>
											     </c:when>
											     <c:otherwise>
											        <td>${command.bookingReqDTO.estatePropResponseDTO.occupancyForm}</td>
													<td>${command.bookingReqDTO.estatePropResponseDTO.usageForm}</td>
													<td>${command.bookingReqDTO.estatePropResponseDTO.floorForm}</td>
											     </c:otherwise>
										   </c:choose>		
										<td>${command.bookingReqDTO.estatePropResponseDTO.totalArea}</td> 
									</tr>
								</table>
							</div>
						</div>
					</div>
				</div>
				<div class="panel panel-default">
					<div class="panel-heading">
						<h4 class="panel-title">
							<a data-toggle="collapse" class="collapsed"
								data-parent="#accordion_single_collapse" href="#Applicant">
								Applicant Information </a>
						</h4>
					</div>
					<div id="Applicant" class="panel-collapse collapse">
						   <jsp:include page="/jsp/rnl/service/applicantDetails.jsp"></jsp:include>  
					</div>
				</div>
			
			<div class="panel panel-default">
				<div class="panel-heading">
					<h4 class="panel-title">
						<a data-toggle="collapse" class="collapsed"
							data-parent="#accordion_single_collapse" href="#Booking_Details">Booking Details</a>
					</h4>
				</div>
				<div id="Booking_Details" class="panel-collapse collapse">
					<div class="panel-body">
						<div class="form-group">
							<label class="control-label col-sm-2 required-control"
								for="FromDate">From Date</label>
							<div class="col-sm-4">
								<div class="input-group">
									<form:input path="bookingReqDTO.estateBookingDTO.fromDate" type="text" id="fromDate" class="lessthancurrdatefrom  form-control" data-rule-required="true" readOnly="true"></form:input> 
									<span class="input-group-addon"><i
										class="fa fa-calendar"></i><span class="hide">From Date</span></span>
								</div>
							</div>
							<label class="control-label col-sm-2 required-control"
								for="ToDate">To Date</label>
							<div class="col-sm-4">
								<div class="input-group">
								    <form:input path="bookingReqDTO.estateBookingDTO.toDate" type="text" id="toDate" class="lessthancurrdateto form-control" data-rule-required="true" readOnly="true"></form:input> 
									<span class="input-group-addon"><i class="fa fa-calendar"></i><span class="hide">To Date</span></span>
								</div>
							</div>
						</div>
						<form:hidden id="hideShiftId" path="" value="${command.bookingReqDTO.estateBookingDTO.shiftId}"/>
					 	<div class="form-group">
							<label class="control-label col-sm-2 required-control"
								for="Shift">Shift</label>
									<div class="col-sm-4">
									   <c:set var="baseLookupCode" value="SHF" />
									        <form:select path="bookingReqDTO.estateBookingDTO.shiftId" class="shift form-control" id="shiftId" data-rule-required="true" >
												   <form:option value="">Select</form:option>
													<c:forEach items="${command.getLevelData(baseLookupCode)}" var="lookUp">
														<form:option value="${lookUp.lookUpId}" code="${lookUp.lookUpCode}">${lookUp.lookUpDesc}</form:option>
													</c:forEach>
											</form:select>
                                    </div>
							
							<label class="control-label col-sm-2 required-control" for="PurposeofBooking">Purpose of Booking</label>
							<div class="col-sm-4">
							    <form:input path="bookingReqDTO.estateBookingDTO.purpose" type="text" id="purposeofBooking" class="form-control" data-rule-required="true" data-rule-maxlength="250"></form:input>
							</div>
						</div> 
					</div>
				</div>
			</div>
			<div id="payandCheckIdDiv">
			   <jsp:include page="/jsp/rnl/service/paymentCheckList.jsp"></jsp:include> 	
	        </div>
	                                 
	     </div>
	
	             <c:if test="${command.enableCheckList eq true}">
                    <div class="padding-top-10 text-center" id="chekListChargeId">
						<button type="button" class="btn btn-success"
							onclick="getChecklistAndCharges(this)">
							<spring:message code="water.btn.proceed" />
						</button>
						<input type="button" id="backBtn" class="btn btn-danger" onclick="back()" 
						   value="<spring:message code="bt.backBtn"/>" />
					</div>
				 </c:if>
					
					<c:if test="${command.enableSubmit eq true}"> 
						 <div class="padding-top-10 text-center">
							<button type="button" class="btn btn-success"
								onclick="saveBooking(this)" id="submit">
								<spring:message code="bt.save" text="save"/>
							</button>
							<button type="Reset" class="btn btn-warning" id="resetEstate" ><spring:message code="bt.clear"/></button>
							<input type="button" id="backBtn" class="btn btn-danger" onclick="back()" 
							   value="<spring:message code="bt.backBtn"/>" />
						   </div>		
					</c:if> 
	</form:form>
</div>
</div>

<script>
$(document).ready(function() {
	 getShiftList(); 
	 if($('#hideShiftId').val()!='')
		 {
		 $('#shiftId').val($('#hideShiftId').val());
		 }
});
</script>


