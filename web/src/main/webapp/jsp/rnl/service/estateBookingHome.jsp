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
<link href="assets/libs/fullcalendar/fullcalendar.css" rel="stylesheet" type="text/css" />
<link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css" rel="stylesheet" type="text/css" />
<script src="assets/libs/fullcalendar/fullcalendar.min.js"></script>
<script src="http://maps.google.com/maps/api/js?sensor=false" type="text/javascript"></script>
<script async src="https://maps.googleapis.com/maps/api/js?key=AIzaSyCd0nuNcJ4n8CpoP9tkaLkjV-ccGdoYa9o&callback=initMap"></script>

    <ol class="breadcrumb">
      <li><a href="CitizenHome.html"><i class="fa fa-home"></i> Home</a></li>
      <li>Estate Booking Calendar</li>
    </ol>
 
 <div class="content animated slideInDown"> 
  <div class="widget">
        <div class="widget-header">
          <h2>Estate Booking</h2>
          <apptags:helpDoc url="EstateBooking.html" />
        </div>
        <div class="widget-content padding">
          <form method="POST" action="EstateBooking.html" class="form-horizontal" name="estateBookingForm" id="estateBookingForm" >
            <div class="form-group">
              <label for="" class="control-label col-sm-2">Category</label>
              <div class="col-sm-4">
                  <select class="form-control" id="locationId">
		                    <option value=""><spring:message code="selectdropdown" /></option>
			                 <c:forEach items="${categorySubType}" var="objArray">
			                     <option value="${objArray.lookUpId}">${objArray.lookUpDesc}</option>
			               </c:forEach> 
			      </select>
              </div>
            </div>
            <hr>
            <div class="table-responsive clear">
              <table class="table table-striped table-bordered" id="datatables">
                <thead>
                  <tr>
                    <th width="80">Sr. No.</th>
                    <th width="150">Property Name</th>
                    <th width="120">Category</th> 
                    <th width="300">Location</th>
                    <th width="70">Availability</th>
                  </tr>
                </thead>
                <tbody id="propertyListId">
                   <c:forEach items="${propertyList}" var="data" varStatus="count">
                     <tr>  
                           <td>${count.index+1}</td>
                           <td>${data.propName}</td>
                           <td>${data.category}</td>
                           <td>${data.location}</td>
                           <td><a href="javascript:void(0);" class="btn btn-blue-2 btn-sm" onClick="showCalAndMap(${data.propId})"><i class="fa fa-check-circle-o"></i> Check</a></td>
                      </tr>
                   </c:forEach>
                  
                </tbody>
              </table>
            </div>
          </form>
          <div id="Availabilitydiv">
	            <div class="text-center padding-top-5"> 
	            <button type="button" class="btn btn-blue-2" id="openbookingFormId"><i class="fa fa-plus-circle"></i>&nbsp;Book Now</button>
	             <input type="hidden" id="propId"></div>
	            <div class="row">
	              <div class="col-sm-5">
	                <div class="text-left padding-bottom-5" id="termCondi"></div>
	                <div id="map" style="width: 100%; height: 400px;"></div>
	              </div>
	              <div class="col-sm-2 padding-top-30" id="propImages" style="height: 330px; overflow-y:auto;">
	              </div>
	              <div class="col-sm-5">
	                <div id="calendar"></div>
	                <p class="col-xs-3 padding-left-0"><i class="fa fa-square text-red"></i> Booked</p>
	                <p class="col-xs-5"><i class="fa fa-square text-blue-2"></i> Partial Booked</p>
	                <p class="col-xs-4 padding-left-0"><i class="fa fa-square text-green-1"></i> Freeze Booking</p>
	              </div>
	            </div>
	       </div>
        </div>
      </div>
  </div>    
<script src="assets/libs/jquery-datatables/js/jquery.dataTables.min.js"></script>
<script src="assets/libs/jquery-datatables/js/dataTables.bootstrap.js"></script>
<script src="js/rnl/service/estateBookingHome.js"></script>