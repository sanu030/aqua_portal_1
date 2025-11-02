<%@page import="org.w3c.dom.Document"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<jsp:useBean id="stringUtility" class="com.abm.mainet.common.util.StringUtility"/>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%> 

  <!-- <link href="https://fonts.googleapis.com/css?family=Alegreya+Sans" rel="stylesheet"> -->
   
<link rel="stylesheet" href="assets/libs/bootstrap/css/bootstrap.min.css" >

<link href="assets/libs/mCustomScrollbar/jquery.mCustomScrollbar.css" rel="stylesheet" type="text/css" />
<script src="assets/libs/mCustomScrollbar/jquery.mCustomScrollbar.concat.min.js" type="text/javascript"></script>
<script src="assets/js/jquery.marquee.min.js" type="text/javascript"></script>


<style>
@media (max-width: 768px){
 .modal-body{height:auto !important;}
.slimScrollDiv{height:auto !important;}
.fancybox-inner{height:auto !important;}
}



.disclamer{
 padding: 15px 25px;
  text-align: center;
  text-decoration: none;
  display: inline-block;
   color: red;

 
}

 #blink {
    padding: 15px 25px;
    text-align: center;
    text-decoration: none;
     display: inline-block;
      color: red;
            font-size: 20px;
            font-weight: bold;
          
          
        }
        
  #ekyc {
    padding: 15px 25px;
    text-align: center;
    text-decoration: none;
     display: inline-block;
      color: yellow;
            font-size: 20px;
            font-weight: bold;
          
          
        }
</style>

<script>

$(function() {
	var curHeight = $('.about1').height();
	var curHeight2 = $('.about2').height();
		if(curHeight>=117 || curHeight2>=117)
	  {
		  $('.read-more').css('display','block');
	  } else
	         $('.read-more').css('display','none');
	});

	

$(function() {
	$('.drag1 .col-lg-12').find('.col-lg-6').removeClass('col-lg-6').addClass('col-lg-4');
	$('.drag1 .col-lg-12 .dark-blue').removeClass('height-390').addClass('height-200');
	$('.drag1 .col-lg-12 .list-number').removeClass('col-sm-12');
	$('.drag1 .col-lg-12 .dark-blue .helpline').removeClass('help-line').addClass('help-line1');
	
	});
	
function blink_text() {
	$('.blink').fadeOut(700);
    $('.blink').fadeIn(700);
}
setInterval(blink_text, 1500);
</script>
<c:if test="${userSession.getCurrent().getOrganisation().getDefaultStatus() ne 'Y'}">   
<script>
$(function(){
	$('#myCarousel').css('margin-top','0px');
});
</script>
</c:if>
<div class="invisibeHead"></div>
<%-- <div class="sticky-container hidden-xs invisibeHead">
  				 <ul class="sticky-new1"><li><a href="javascript:void(0);" title="Share icon" id="share"><img src="assets/img/newsletter.png" width="32" height="32"></a></li></ul>
                	<ul class="sticky-new">
					 <li><p><a href="javascript:void(0);" onclick="subscribe();"><img src="assets/img/newsletter.png" width="32" height="32"><spring:message code="lable.newsletter" text="Subscribe For Newsletter"/></a></p></li>
                 </ul>
            </div> --%>

<header class="page-heading hidden-md hidden-lg hidden-xs hidden-sm"><div class="container"></div></header>

 <marquee behavior="alternate" direction="left"> <%-- <p style="font-size:15px;" class="text-extra-large text-red"><spring:message code="eip.citizen.abhay.yojna" text="Please Make a Registration Before Applying For Any Service.Take Benefit Under ABHAY YOJNA From 07-Apr-2021 TO 31-Oct-2021 And Get Additional Charges Exempted"/></p> </br> --%>
  
  <p style="font-size:15px;" class="text-extra-large text-red">
  <b><spring:message code="eip.citizen.bill.note1" text=""/></b>
  <span class="notranslate"><spring:message code="eip.citizen.bill.note2" text=""/></span>
  <b><spring:message code="eip.citizen.bill.note3" text=""/></b>
  <span class="notranslate"><spring:message code="eip.citizen.bill.note4" text=""/></span>
  <b><spring:message code="eip.citizen.bill.note5" text=""/></b>
  <span class="notranslate"><spring:message code="eip.citizen.bill.note6" text=""/></span>
  <b><spring:message code="eip.citizen.bill.note7" text=""/></b></p>
  </marquee>
<div id="main">	
${command.setThemeMap()}
<div class="container-fluid">
<div class="row">
 <div id="myCarousel" class="carousel slide carousel-fade" data-ride="carousel">
 
 <c:set var="maxfilecount" value="${userSession.getSlidingImgLookUps().size()}" />
 
    <!-- Indicators -->
    <ol class="carousel-indicators hidden-xs">
	    <c:if test="${maxfilecount gt 0 }">
		    <c:forEach begin="0" end="${maxfilecount-1}" varStatus="index" >
		     <c:choose>
		     	<c:when test="${index.index eq 0}">
		     		<li data-target="#myCarousel" data-slide-to="${index.index}" class="active"></li>
		     	</c:when>
		     	<c:otherwise>
		     		    <li data-target="#myCarousel" data-slide-to="${index.index}"></li>
		     	</c:otherwise>
		     </c:choose>
		    </c:forEach>
	    </c:if>
	</ol>

    <!-- Wrapper for slides -->
    <div class="carousel-inner"> 
    
<c:if test="${command.themeMap['SLIDER_IMG'] ne 'I'}">    
<c:if test="${userSession.getSlidingImgLookUps().size() gt 0}">
<c:forEach items="${userSession.slidingImgLookUps}" var="slide" varStatus="status">

<c:set var="data" value="${fn:split(slide,'*')}"/>
<c:set var="image" value="${data[0]}"/>
<c:choose>
	<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
		<c:set var="caption" value="${data[1]}"/>
	</c:when>
	<c:otherwise>
		<c:set var="caption" value="${data[2]}"/>
	</c:otherwise>
</c:choose>
<c:if test="${status.index eq 0 }">
	<div class="item active">
		<img src="./${image}" alt="${caption}"/>
		<c:if test="${not empty caption}"><div class="container hidden-xs">
            <div class="carousel-caption animate fadeInLeft">
              <h1>${caption}</h1>
             </div>
          </div></c:if>
	</div>
</c:if>
<c:if test="${status.index ne 0 }">
	<div class="item"><img src="./${image}" alt="${caption}"/>
	<c:if test="${not empty caption}"><div class="container hidden-xs">
            <div class="carousel-caption animate fadeInLeft">
              <h1>${caption}</h1>
             </div>
          </div></c:if>
	</div>
</c:if>
</c:forEach>
</c:if>
</c:if>
</div>

    <!-- Left and right controls -->
    <a class="left carousel-control hidden-xs" href="#myCarousel" data-slide="prev"><span class="glyphicon glyphicon-chevron-left"></span><span class="sr-only">Previous</span></a>
    <a class="right carousel-control hidden-xs" href="#myCarousel" data-slide="next"><span class="glyphicon glyphicon-chevron-right"></span><span class="sr-only">Next</span></a>
  </div>
</div>
</div>	
	
<!--MINISTER START  -->
 ${command.setContactList()}

 <c:if test="${command.themeMap['COMMITTEE_MEMBERS'] ne 'I'}">
 <div class="about-bg container-fluid clear padding-top-20 minister-details">

<c:set var="count" value="0" scope="page" />
<c:if test="${not empty sessionScope.mayorProfile}">
<c:set var="count" value="${count + 1}" scope="page"/>
</c:if>
<c:if test="${not empty sessionScope.deputyMayorProfile}">
<c:set var="count" value="${count + 1}" scope="page"/>
</c:if>
<c:if test="${not empty sessionScope.commissionerProfile}">
<c:set var="count" value="${count + 1}" scope="page"/>
</c:if>
<c:if test="${not empty sessionScope.deputycommissionerProfile}">
<c:set var="count" value="${count + 1}" scope="page"/>
</c:if>
<c:if test="${count lt 3}">
<div class="col-sm-6 col-md-4 col-lg-4 col-xs-12">
</c:if>
<c:if test="${count gt 2}">
<div class="col-sm-12 col-md-12 col-lg-12 col-xs-12">
</c:if>


<nav>
  <ul>
<c:if test="${not empty sessionScope.mayorProfile}">
<li>

<div class="content-img">
<img src="${sessionScope.mayorprofileImage}" alt="${sessionScope.mayorprofileImage}" title="${sessionScope.mayorName}" class="img-responsive" >
</div>
<div class="minister-info">
<h3>${sessionScope.mayorName}</h3>
<p class="designation">${sessionScope.mayorProfile}</p> 
<p class="minister-phone"><i class="fa fa-volume-control-phone" aria-hidden="true"></i>${sessionScope.SummaryEng}</p>

</div>
</li>
</c:if>
<c:if test="${not empty sessionScope.deputyMayorProfile}">
<li>
<div class="content-img">
<img src="${sessionScope.deputyMayorProfileImage}" alt="${sessionScope.deputyMayorProfileImage}" title="${sessionScope.deputyMayorName}" class="img-responsive" >
</div>
<div class="minister-info">
<h3>${sessionScope.deputyMayorName}</h3>
<p class="designation">${sessionScope.deputyMayorProfile}</p> 
<p class="minister-phone"><i class="fa fa-volume-control-phone" aria-hidden="true"></i> ${sessionScope.deputyMayorSummaryEng}</p>

</div>
</li>
</c:if>

<c:if test="${not empty sessionScope.commissionerProfile}">
<li>

<div class="content-img">
<img src="${sessionScope.commissionerProfileImage}" alt="${sessionScope.commissionerProfileImage}" title="${sessionScope.commissionerName}" class="img-responsive" >
</div>
<div class="minister-info">
<h3>${sessionScope.commissionerName}</h3>
<p class="designation">${sessionScope.commissionerProfile}</p> 
<p class="minister-phone"><i class="fa fa-volume-control-phone" aria-hidden="true"></i>${sessionScope.commissionerSummaryEng}</p>
</div>
</li>
</c:if>

<c:if test="${not empty sessionScope.deputycommissionerProfile}">
<li>

<div class="content-img">
<img src="${sessionScope.deputycommissionerProfileImage}" alt="${sessionScope.deputycommissionerProfileImage}" title="${sessionScope.deputyCommissionerName}" class="img-responsive" >
</div>
<div class="minister-info">
<h3>${sessionScope.deputyCommissionerName}</h3>
<p class="designation">${sessionScope.deputycommissionerProfile}</p> 
<p class="minister-phone"><i class="fa fa-volume-control-phone" aria-hidden="true"></i> ${sessionScope.deputyMayorSummaryEng}</p>

</div>
</li>
</c:if>
 
</ul>
</nav> 
 
 </div>

<!--MINISTER END  -->


<!--AUBOUT US START  -->
${command.getAboutUs()}
<c:if test="${not empty command.aboutUsDescFirstPara }">
<c:if test="${count lt 3}">
<div class="col-sm-6 col-md-8 col-lg-8 col-xs-12">
</c:if>
<c:if test="${count gt 2}">
<div class="col-sm-12 col-md-12 col-lg-12 col-xs-12">
</c:if>


<div class="about-content">
<h1><spring:message code="eip.citizen.aboutUs.title"/></h1>
<p class="about about1">${command.aboutUsDescFirstPara}</p>

<h1><spring:message code="eip.citizen.aboutUs.vision" text="Vision"/></h1>
<p class="about about2">${command.aboutUsDescSecondPara}</p>
<a href="CitizenAboutUs.html" class="read-more pull-right"><spring:message code="ReadMore" text="read more ...."/> </a>

</div>
</div>
</c:if>
</div>
</c:if>



<!--AUBOUT US END  -->




  
  
  
 
  
  
   			<!--  Complaint Start Here   -->


<div class="container-fluid complaint" id="complaint">
	<div class="col-xs-12 col-sm-3 col-md-3 col-lg-3">
		<%-- <div class="nav-container">
			<ul class="nav nav-tabs tabs-left">
				<li class="active"><a href="#home" data-toggle="tab"
					title="<spring:message code="MakeaComplaint" text="Make a Complaint"/>"><spring:message
							code="MakeaComplaint" text="Make a Complaint" /></a></li>
				<li><a href="#profile" data-toggle="tab"
					title="<spring:message code="CheckStatus" text="Check Status"/>"><spring:message
							code="CheckStatus" text="Check Status" /></a></li>
				<li class="active"><a href="#messages" data-toggle="tab"
					title="<spring:message code="MakePayment" text="Make Payment"/>"><spring:message
							code="MakePayment" text="Make Payment" /></a></li>
				<li><a href="#settings" data-toggle="tab"
					title="<spring:message code="GetMobileApp" text="Get Mobile App"/>"><spring:message
							code="GetMobileApp" text="Get Mobile App" /> </a></li>
				<li><a href="#subscribe" data-toggle="tab"
					title="<spring:message code="eip.newsletter" text="Subscribe for Newsletter"/>">
						<spring:message code="eip.newsletter"
							text="Suscribe for Newsletter" /> 
				</a></li>
				<li><a href="<spring:message code="dashboard.url"/>" target=_blank
					title="<spring:message code="portal.dashboard" text="Dashboard"/>">
						<spring:message code="portal.dashboard"
							text="Dashboard" />
				</a></li>
				
			</ul>
		</div> --%>
		<h3  style="font-size:2.6em; color:#ffeb01; text-shadow:3px 3px 0px rgba(000,000,000,0.7); font-family:'oswald'; margin-bottom:10px;"><b> Make Payment</b></h3>
		<div class="box-style-2">
		   
		   
		   <p><spring:message code="eip.online.Payment" text="" /></p><br>
			<p><spring:message code="eip.portal.home.header" text="" /></p><br>
			<p> <spring:message code="eip.portal.home.header2" text="" /></p><br>
			
			 <p><spring:message code="eip.portal.home1" text="" /></p>
			 <p> <spring:message code="eip.portal.home2" text="" /></p>
			  <p> <spring:message code="eip.portal.home3" text="" /></p>
			   <p> <spring:message code="eip.portal.home4" text="" /></p>
			    <p> <spring:message code="eip.portal.home5" text="" /></p><br>
		
			<p><spring:message code="eip.online.Payment.header2" text="" /></p><br>
			<p><spring:message code="eip.online.Payment.header" text="" /></p><br>
			
			<p><spring:message code="eip.online.Payment1" text="" /></p>
			<p> <spring:message code="eip.online.Payment2" text="" /></p>
			 <p><spring:message code="eip.online.Payment3" text="" /></p>
			 <p> <spring:message code="eip.online.Payment4" text="" /></p>
		</div>
	</div>
	
	
	
	
	<div class="col-xs-12 col-sm-9 col-md-9 col-lg-9">
		<div class="tab-content">

			<!--  Nidaan 1100 start Here -->
			<%-- <div class="tab-pane active" id="home">

				<div class="col-sm-7 col-md-7 col-lg-7 col-xs-12">
					<div class="content-tab">
						<h3>
							<spring:message code="eip.nidan1100" text="Nidaan 1100" />
						</h3>
						<p>
							<spring:message code="eip.nidan.desc" text="" />
							&nbsp <a
								href='<spring:message code="care.dashboard.report.url"></spring:message>RP_CARE.rptdesign'
								target="_blank" class="dashboard-blink"><spring:message
									code="eip.care.dashboard" text="DASHBOARD" /></a>
						</p>
						<p class="yellow">
							<spring:message code="eip.comp.time" text="" />
						</p>
					</div>
				</div>

				<div class="col-sm-5 col-md-5 col-lg-5 col-xs-12">
					<div class="content-tab">
						<h3>
							<spring:message code="eip.reg.care" text="Grievance Registration" />
						</h3>
						<ul class="banner-new">
							<li><a href="javascript:void(0);" data-toggle="modal" data-target="#phonemodal"><img
									src="assets/img/phone.png" alt="Registration On Phone" class="hidden-xs hidden-sm"> <span><spring:message
											code="eip.tel" text="Registration On Phone" /></span></a></li>
											
											
											
							<li><a href="grievance.html"><img
									src="assets/img/internet.png" alt="Registration On Internet" class="hidden-xs hidden-sm"> <span><spring:message
											code="eip.ie" text="Registration On Internet" /></span></a></li>
						</ul>

					</div>
				</div>
			</div> --%>
	 <%-- <div class="modal fade" id="phonemodal" role="dialog">
    	<div class="modal-dialog">
    
     		 <!-- Modal content-->
      		<div class="modal-content">
        	<div class="modal-header">
         		 <button type="button" class="close" data-dismiss="modal">&times;</button>
         		 <h4 class="modal-title"><spring:message code="eip.tel" text="Registration On Phone" /></h4>
       		 </div>
       		 <div class="modal-body">
         		 <p><spring:message code="eip.grievance.msg" text="Citizens can Dial 1100 to Register the Grievance. ." /></p>
        	</div>
      
      		</div>
   	 </div>
  </div> --%>
			
			<!--  Nidaan 1100 End Here -->
			<%-- <div class="tab-pane" id="profile">
				<div class="col-sm-12 col-md-12 col-lg-12 col-xs-12">
					<div class="content-tab">
						<h3>
							<spring:message code="CheckStatus" text="Check Status" />
						</h3>
						<p>
							<spring:message code="eip.checkstatus.desc" text="" />
						</p>
						<ul class="banner-new">
							<li class="col-sm-6"><a
								href="grievance.html?grievanceStatus"><img
									src="assets/img/check_status.png" alt="Complaint Status" class="hidden-xs"> <span><spring:message
											code="eip.comp.status" text="Complaint Status" /></span></a></li>
							<li class="col-sm-6"><a href="CitizenHome.html?applicationStatus"><img
									src="assets/img/check_status.png" alt="Applicant Status" class="hidden-xs"> <span><spring:message
											code="eip.app.status" text="Applicant Status" /></span></a></li>
						</ul>
					</div>
				</div>



			</div> --%> 
			<div class="tab-pane active" id="messages">
				<div class="col-sm-7 col-md-7 col-lg-7 col-xs-12">
				
				<div class="content-tab">
						 <h3>
							<spring:message code="" text="Download Duplicate Bills/Receipts" />
						</h3> 
						<p>
							<spring:message code="eip.online.process" text="" />
						</p>

						<ol class="payment">

							<li><spring:message code="eip.ref.no" text="" /></li>
							<li><spring:message code="eip.auth.det" text="" /></li>
							<li><spring:message code="eip.confirm.pay" text="" /></li>
							<li><spring:message code="eip.onl.tran.conf" text="" /></li>
							<li><spring:message code="eip.onl.tran.pay" text="" /></li>
							
							
						</ol>
						<h3>Update e-KYC</h3> 
						<ol class="payment">
						<li style="padding: 10px;">Dear Consumer,<br>As part of our green initiative for digitalization and providing enhanced services in term of billing-related services.we would like to request all kindly update e-KYC and submit updated details.</li>
						</ol>
                       <span> <h4><a href="eKycUpdateForm.html" title="Ekyc" ><span class="blink" id="ekyc" ><spring:message code="" text="Click Here For e-KYC"/></span></a> </h4></span>
						<%-- <div>
							<a href="javascript:void(0);"
								onclick="downloadFile('<spring:message code="eip.waterQualityReport.path" text=""/>','CitizenHome.html?Download')"
								title="BMCWDSWComplie.pdf" role="link" class="internal">
								<h4 style="color: #87CEEB;"><spring:message code="" text="Download Water Quality Report" /></h4>
							</a>
						</div> --%>

					</div>
				<%-- <div class="content-tab">
						
						<ol class="payment">

							<li><spring:message code="eip.port.ref.no" text="" /></li>
							<li> <a href='javascript:void(0);' onclick="getCitizenLoginForm('N')">Click Here For Citizen Login</a></li>
							<li><spring:message code="eip.port.auth.det" text="" /></li>
							<li><spring:message code="eip.port.confirm.pay" text="" /></li>
							<li><a href="./cache/1/HOME_IMAGES/User Manual-Citizen Portal.pdf" title="Download" download="" role="link" class="internal"><i class="fa fa-download" aria-hidden="true"></i>Click Here For Download User Manual</a></li>
							
							
							
						</ol>

					</div> --%>
					
				</div>

			<div class="col-sm-5 col-md-5 col-lg-5 col-xs-12">

					<div class="content-tab">

						<form class="form">
							<div class="form-group">
								<label for="bill-type"><spring:message code="BillType" text="Bill Type" /></label> <select
									class="form-control" name="bill-type" id="billtype">
									
									<option selected="selected"> <spring:message code="selectdropdown" text="Select" /></option>
									
									<%-- <option value="PropertyBillPayment.html"><spring:message code="PropertyBill" text="Property Bill" /></option> --%>
									
									<option value="WaterBillPayment.html" ><spring:message code="WaterBill" text="Water Bill Payment" /></option>
									<option value="CitizenHelpDesk.html" ><spring:message code="" text="Download Bills/Receipts" /></option>	
									<option value="MiscDemandCollection.html" ><spring:message code="" text="Supplementary Bill" /></option>
									<option value="ChallanAtULBCounter.html" ><spring:message code="" text="New Water Apllication Challan" /></option>								
								<%-- 	<option value="WaterBillPayment.html" ><spring:message code="WaterBill" text="Water Bill" /></option>									
									 --%>
								</select>
							</div>
							<div class="form-group">
							<spring:message code="eg" var="placeholder4" />
								<label for="referral"> <spring:message code="ConsumerNumber" text="Consumer Number" /></label> <input type="text"
									class="form-control" name="referral" id="billNumber"
									placeholder="${placeholder4}" maxlength="16">
							</div>
							<!-- <div class="form-group">
								<label for="amount"><spring:message code="AmountRs" text="Amount in Rs." /></label> <input type="text"
									class="form-control" name="amount" id="amount"
									placeholder="Amount in Rupees">
							</div> -->

							<button type="button" onclick="searchBillPay()" class="btn btn-success"><spring:message code="eip.page.process" text="Proceed" /></button>
						</form>
							


					</div>
						<span> <h4><a href="disclaimer.html" title="Disclaimer" ><span class="blink" id="blink" ><spring:message code="" text="Click Here For Disclaimer"/></span></a> </h4></span>
						
				</div>

                       	
			</div>
			
			<%-- <div class="tab-pane" id="settings">

				<div class="col-sm-12 col-md-12 col-lg-12 col-xs-12">
					<div class="content-tab">
						<h3>
							<spring:message code="GetMobileApp" text="Get Mobile App" />
						</h3>
						<p>
							<spring:message code="eip.mobile.app.desc" text="" />
						</p>
						<ul class="">
							<li class="col-sm-5"><a href="javascript:void(0);"
								title="Anroid App"><img src="assets/img/googleplayIcon.png" alt="Anroid App" class="img-responsive">
									<span><spring:message code="eip.android.app" text="" /></span></a></li>
							<li class="col-sm-5"><a href="javascript:void(0);"
								title="I-Phone App"><img src="assets/img/applestoreIcon.png" alt="I-Phone App" class="img-responsive">
									<span><spring:message code="eip.android.app" text="" /></span></a></li>
						</ul>
					</div>
				</div>

			</div> --%>
			<%-- <div class="tab-pane" id="subscribe">

				<div class="col-sm-6 col-md-6 col-lg-6 col-xs-12">
					<div class="content-tab">
						<h3>
							<spring:message code="eip.newsletter"
								text="Suscribe for Newsletter" />
						</h3>
						<p>
							<spring:message code="eip.online.process" text="" />
						</p>


						<form class="form">
						<div class="message alert" role="alert" style="display:none;"></div>
						<div class="error-div2 alert alert-danger alert-dismissable" role="alert" style="display: none"></div>
							<div class="form-group">
								<label for="referral"><spring:message
										code="portal.email.address" /></label>
							<spring:message code="newsletter.placeholder"
								var="placeholder3" />
							<input type="email" class="form-control" name="email" id="email" placeholder="${placeholder3}">
							</div>

							<div class="form-group">
								<div class="col-xs-6">
									<input type="button" class="btn btn-primary btn-block"
										onclick="subscribeNewsLetter(this)" value="<spring:message code="portal.subscribe" text="Subscribe" />">
								</div>
								<div class="col-xs-6">
									<input type="button" class="btn btn-danger btn-block"
										value="<spring:message code="rstBtn" text="Reset" />" id="resettButon">
								</div>
							</div>
						</form>
					</div>
				</div>
			</div> --%>
				
		</div>
	</div>
</div>


<!--  Complaint End Here   -->   
 
  <div class="container-fluid" id="keyContact">
 <div class="row">
 <c:if test="${empty command.themeMap['NEWS'] || command.themeMap['NEWS'] eq 'A'}">
<c:set var="class3" value="col-lg-6"/>
</c:if>


<c:if test="${command.themeMap['NEWS'] eq 'I'}">
<c:set var="class3" value="col-lg-12"/>
</c:if>
<c:if test="${empty command.themeMap['KEY_CONTACTS'] || command.themeMap['KEY_CONTACTS'] eq 'A'}">
<c:set var="class" value="col-lg-6"/>
</c:if>


<c:if test="${command.themeMap['KEY_CONTACTS'] eq 'I'}">
<c:set var="class" value="col-lg-12"/>
</c:if>
<c:if test="${command.themeMap['KEY_CONTACTS'] ne 'I'}">	

			 
<div class="${class3} key-contact ">


				 <!--Key Contacts  ------------------------------------------------------------------>
				 <h1><spring:message code="KeyContacts" text="Key Contacts"/></h1>
				
				 
				 
				 
					<div id="list-main">
						  <ul id="list">
						 <c:forEach items="${command.organisationContactList }" 	var="contact">
						 <c:if test="${ contact.designationEn ne 'P.S. To Minister'}">
							 <li style="display: block;">
							 
							 	<c:choose>
								<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
							 		<h3>${contact.contactNameEn}  <small> ${contact.designationEn}</small></h3>
								</c:when>
								<c:otherwise>
									<h3>${contact.contactNameReg} <small> ${contact.designationReg}</small></h3>
								</c:otherwise>
								</c:choose>
								<table width="100%" class="table-respns">
								<thead>
								<tr>
								<th class="hidden-lg  hidden-md hidden-sm">Phone</th>	
								<th class="hidden-lg  hidden-md hidden-sm">Mobile</th>
								<th class="hidden-lg  hidden-md hidden-sm">Email</th>							
								</tr>
								</thead>
								<tbody>
								<tr>
									<td class="hidden-xs" width="8%" align="center"><i class="fa fa-phone" aria-hidden="true"><span class="hide">Phone</span></i></td> 
									<td width="20%"><span class="minister-phone"> ${contact.telephoneNo1En}</span></td>
									<td class="hidden-xs" width="8%"  align="center"><i class="fa fa-mobile" aria-hidden="true"><span class="hide">Mobile</span></i></td>
									<td width="20%"><span class="minister-phone">${contact.telephoneNo2En}</span></td>
									<td class="hidden-xs" width="8%" align="center"><i class="fa fa-envelope" aria-hidden="true"><span class="hide">Email</span></i></td>
									<td width="36%"><span class="minister-phone"><a href="mailto:${contact.email1}" title="${contact.email1}">${contact.email1}</a></span></td>
								</tr>
								</tbody>
								</table>
								
								
								
								
								
			  				
			  				 </li>
		  				 </c:if>
		  				 </c:forEach>
		  				</ul>
		  				
		  			</div>
  			 </div>
  			 </c:if>
					 <!--Key Contacts  ------------------------------------------------------------------>
				 	
				 	
				 	 <!--  News and Events  ------------------------------------------------------------------>
<c:if test="${command.themeMap['NEWS'] ne 'I'}">	 
	<div class="${class} news-department ">
		<div class="container-fluid clear">
			<div class="row">
			<div class="col-md-12 col-lg-12"><h1 class="text-center" data-animation-effect="fadeInDown" data-effect-delay="600"><spring:message code="portal.Latest.News" text="Latest News"/></h1></div>
				 <div class="col-md-12 col-lg-12" style="height:600px;">
				 <ul class="news-holder-departments clearfix announcement scrolllistbox">
				 	
				 	<c:forEach items="${command.eipAnnouncement}" var="lookUp" varStatus="status">
				 
				 	<li  class="wow fadeInLeft animated animated" data-wow-offset="10" data-wow-duration="1.5s" style="visibility: visible;-webkit-animation-duration: 1.5s; -moz-animation-duration: 1.5s; animation-duration: 1.5s;">
 				 	
					<c:set var="links" value="${fn:split(lookUp.attach,',')}" />
						<c:forEach items="${links}" var="download" varStatus="count">
								<c:set var="idappender" value="<%=java.util.UUID.randomUUID()%>" />
								<c:set var="idappender" value="${fn:replace(idappender,'-','')}" />
								<c:set var="link" value="${stringUtility.getStringAfterChar('/',download)}" />
				
			                  <div class="news-description">
								
								<c:choose>
									<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
										<div class="col-md-5 col-sm-5 col-lg-5 col-xs-5">
										 <!-- <div class="view overlay hm-white-slight z-depth-1-half"> -->
										
										 <c:if test="${ lookUp.attachImage ne ' '}">
										 <img src="${lookUp.attachImage }" class="img-fluid" alt="Minor sample post image">
										 </c:if>
										 <c:if test="${ lookUp.attachImage eq ' '}">
										 <img src="\images\news.svg" class="img-fluid" alt="Minor sample post image">
										 </c:if>
 										<!-- </div> -->
										</div>
										
										<div class="col-md-7 col-sm-7 col-lg-7 col-xs-7 ">
										
										<c:choose>
						                    <c:when test="${isDMS}">
						                     <h3>
						                    <a href="javascript:void(0);" onClick="downloadDmsFile('${lookUp.docId}','${lookUp.docName}','CitizenPublicNotices.html?DownloadFile' )">${lookUp.announceDescEng}</a></h3>
 						                    </c:when>
										   <c:otherwise>

										    <h3> <apptags:filedownload filename="EIP" filePath="${download}" actionUrl="CitizenHome.html?Download" eipFileName="${lookUp.announceDescEng}" ></apptags:filedownload></h3>

										</c:otherwise>
										</c:choose> 
										<span class="date"><fmt:formatDate value="${lookUp.lmodDate}"  pattern="dd-MM-yyyy"/></span>
										
										</div>
									</c:when>
									<c:otherwise>
									<div class="col-md-5 col-sm-5 col-lg-5 col-xs-5">
										<!--  <div class="view overlay hm-white-slight z-depth-1-half"> -->
										 <c:if test="${ lookUp.attachImage ne ' '}">
										 <img src="${lookUp.attachImage }" class="img-fluid" alt="Minor sample post image">
										 </c:if>
										 <c:if test="${ lookUp.attachImage eq ' '}">
										 <img src="\images\news.svg" class="img-fluid" alt="Minor sample post image">
										 </c:if>
 										<!-- </div> -->
										</div>
  										<div class="col-md-7 col-sm-7 col-lg-7 col-xs-7 ">
										
										<c:choose>
						                    <c:when test="${isDMS}">						                    
						                     <h3> <a href="javascript:void(0);" onClick="downloadDmsFile('${lookUp.docId}','${lookUp.docName}','CitizenPublicNotices.html?DownloadFile' )">${lookUp.announceDescReg}</a></h3>
						                    </c:when>
										     <c:otherwise>


										     <h3>  <apptags:filedownload filename="EIP" filePath="${download}" actionUrl="CitizenHome.html?Download" eipFileName="${lookUp.announceDescReg}"></apptags:filedownload></h3>

										     </c:otherwise>
										     </c:choose>
										     <span class="date"><fmt:formatDate value="${lookUp.lmodDate}"  pattern="dd-MM-yyyy"/></span>
										</div>
									</c:otherwise>
								</c:choose>
								
								</div>
								
		               </c:forEach>
		               
		               </li>
		       
               </c:forEach>  
                 
        
                  
            </ul>
			
			</div>
			</div>
			</div>
			
			
		 
		  
        </div>
        </c:if>
 	 <!--  News and Events  ------------------------------------------------------------------>
        
       
     
</div>
</div>
   
<!--NEWS END  -->
<c:if test="${not empty command.themeMap['CITIZEN_SERVICES'] && command.themeMap['CITIZEN_SERVICES'] ne 'I'}">
<c:set var="citizenService" value="${command.getAllDepartmentAndServices()}"/>
<c:if test="${citizenService.size()>0}">
<div class="container-fluid clearfix service-div  padding-bottom-20" id="CitizenService">
    <h1> <spring:message code="eip.citizencervices" text="Citizen Services"/> </h1>
    
    <div id="carosel-services" class="container">
		<div class="owl-carousel owl-theme">
		<c:forEach items="${command.getAllDepartmentAndServices()}" var="dept" varStatus="index">
     <div class="service-box">
            
                <div class=" service-icon service-icon_${dept.departmentCode}">
                    <div class="front-content">
                        <i class="fa-list_${dept.departmentCode}"></i>
                        <h3>${dept.departmentName}</h3>
                    </div>
                </div>
                <div class="service-content-new">
                    <h3>${dept.departmentName}</h3>
                    <ul>
						  <c:forEach items="${dept.childDTO}" var="serv" varStatus="index">
							<li><a href="javascript:void(0);" onclick="getCheckList('${serv.serviceCode}','${serv.serviceurl}','${serv.serviceName}')"> ${serv.serviceName}</a></li>
							
						</c:forEach>
					</ul>
                    
             </div>
        </div>
        </c:forEach>            
    </div>
      </div>
    </div>
    </c:if>
</c:if>
<!--NEWS START  -->

<div class="modal fade" id="myModal" role="dialog">
<div class="modal-dialog">
		<div class="modal-content">
		</div>
		</div>
    
  </div>


 <div class=" drag1" id="PublicNotice">
<div class="container clear">
<div class="row">

<c:if test="${empty command.themeMap['PUBLIC_NOTICE'] || command.themeMap['PUBLIC_NOTICE'] eq 'A'}">
<c:set var="class2" value="col-lg-6"/>
</c:if>

<c:if test="${command.themeMap['PUBLIC_NOTICE'] eq 'I'}">
<c:set var="class2" value="col-lg-12"/>
</c:if>
<c:if test="${empty command.themeMap['HELPLINE_NO'] || command.themeMap['HELPLINE_NO'] eq 'A'}">
<c:set var="class1" value="col-lg-6"/>
</c:if>

<c:if test="${command.themeMap['HELPLINE_NO'] eq 'I'}">
<c:set var="class1" value="col-lg-12"/>
</c:if>

<c:if test="${command.themeMap['PUBLIC_NOTICE'] ne 'I'}">

		<div class="${class1}">
		<div class="widget">
		<div class="widget-header"><h2><i class="fa fa-newspaper-o"></i> <spring:message code="PublicNotice" text="Public Notice"/></h2><!-- <div class="additional-btn">
        	<div class="control pause auto-scrolling-toggle"> <span class="left"></span><span class="right"></span> </div>
        </div> --></div>
		<div class="widget-content announcement height-350 scrolllistbox magazine-section public-notice">
		<c:if test="${command.highlighted eq true}">
 					<c:forEach items="${command.publicNotices}" var="lookUp" varStatus="lk">
 						<c:if test="${lookUp.isHighlighted eq 'Y'}">						
					<div class="public-notice">
 						<div class="col-md-1 col-sm-1 col-lg-1 col-xs-1"><span class="serialno-new">${lk.count}</span></div>
 														
						 <div class="col-md-11 col-sm-11 col-lg-11 col-xs-11">
				         <c:set var="link" value="${stringUtility.getStringAfterChar('/',lookUp.profileImgPath)}" />
						 	<a href="javascript:void(0)">
 						   <c:choose>
						     <c:when test="${isDMS}">
						       <c:choose>
								<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
									<a href="javascript:void(0);" onClick="downloadDmsFile('${lookUp.docId}','${lookUp.docName}','CitizenPublicNotices.html?DownloadFile' )">${lookUp.detailEn}</a> 
								</c:when>	
								<c:otherwise>					
							 <a href="javascript:void(0);" onClick="downloadDmsFile('${lookUp.docId}','${lookUp.docName}','CitizenPublicNotices.html?DownloadFile' )">${lookUp.detailReg}</a>
								</c:otherwise>
							</c:choose>
						    </c:when>
						   <c:otherwise>
						   <c:choose>
								<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
									<apptags:filedownload filename="EIP" filePath="${link}" actionUrl="CitizenPublicNotices.html?Download" eipFileName="${lookUp.detailEn}"></apptags:filedownload>
								</c:when>	
								<c:otherwise>					
									<apptags:filedownload filename="EIP" filePath="${link}" actionUrl="CitizenPublicNotices.html?Download" eipFileName="${lookUp.detailReg}"></apptags:filedownload>
								</c:otherwise>
							</c:choose>
						  </c:otherwise>	
						</c:choose>
						</a>
 									<p><fmt:formatDate type="date" value="${lookUp.issueDate}" pattern="dd/MM/yyyy" var="issueDate" />	${issueDate}</p>	
									<input type="hidden" name="downloadLink" value="${lookUp.profileImgPath}">	
			                   
			                   <c:choose>
				                   <c:when test="${isDMS}">
				                      <a href="jadocIdvascript:void(0);" onClick="downloadDmsFile('${lookUp.docId}','${lookUp.docName}','CitizenPublicNotices.html?DownloadFile' )">${lookUp.docName}</a>
				                   </c:when>
				                   <c:otherwise>
										<apptags:filedownload filename="EIP" filePath="${link}" actionUrl="CitizenPublicNotices.html?Download" 
										eipFileName="${stringUtility.getStringAfterChars(lookUp.profileImgPath)}"></apptags:filedownload>
				                   </c:otherwise>		
			                   </c:choose>
						</div>
					</div>
					</c:if>
					</c:forEach>
					</c:if>
 				
			</div>
	</div>
</div>
</c:if>


<c:if test="${command.themeMap['HELPLINE_NO'] ne 'I'}">
	<div class="${class2} help-no">
	<div class="widget">
	<div class="widget-header"><h2><i class="fa fa-phone" aria-hidden="true"></i><spring:message code="eip.helplineNo" text="Helpline Numbers"/></h2></div>
	<div class="widget-content  magazine-section">
		<div class="dark-blue height-390">
		<div  class="helpline help-line">
		   <div class="col-xs-12 col-sm-12 col-md-12 col-lg-6">
 				<div class="helpline-list orange col-xs-12">
 				<span class="list-number orange-text col-sm-12"><spring:message code="eip.citizen.center" text="Citizen's Call center"/></span>
					<span class="list-text orange"><spring:message code="" text="155300"/></span>
					
				</div>
				</div>
				<div class="col-xs-12 col-sm-12 col-md-12 col-lg-6">
				<div class="helpline-list blue1 col-xs-12">
					<span class="list-number blue1-text col-sm-12"><spring:message code="eip.child.helpline" text="Child Helpline"/></span>
					<span class="list-text blue1"><spring:message code="1098" text="1098"/></span>
				</div>
				</div>
 				<div class="col-xs-12 col-sm-12 col-md-12 col-lg-6">
				<div class="helpline-list red1 col-xs-12">
					<span class="list-number red1-text col-sm-12"><spring:message code="eip.women.helpline" text="Women Helpline"/></span>
					<span class="list-text red1"><spring:message code="" text="1091"/></span>
				</div>
				</div>
				<div class="col-xs-12 col-sm-12 col-md-12 col-lg-6">
				<div class="helpline-list dark-red col-xs-12">
					<span class="list-number dark-red-text col-sm-12"><spring:message code="eip.airport" text="Airport"/></span>
					<span class="list-text dark-red"><spring:message code="" text="2418201"/></span>
				</div>
				</div>
				<div class="col-xs-12 col-sm-12 col-md-12 col-lg-6">
				<div class="helpline-list green1 col-xs-12">
					<span class="list-number green1-text col-sm-12"><spring:message code="eip.railway" text="Railway"/></span>
					<span class="list-text green1"><spring:message code="" text="139/2528131"/></span>
				</div>
				</div>
				<div class="col-xs-12 col-sm-12 col-md-12 col-lg-6">
				<div class="helpline-list lavender col-xs-12">
					<span class="list-number lavender-text col-sm-12"><spring:message code="eip.ambulance" text="Ambulance"/> </span>
					<span class="list-text lavender"><spring:message code="" text="102, 108"/></span>
				</div>
				</div>
						
		</div>							
	</div>
      </div>
     </div>  
    </div>
    </c:if>
</div>
</div>
</div>	





<!-- SCHEME AND BANNER LINK START -->
<c:if test="${not empty command.themeMap['SCHEMES'] && command.themeMap['SCHEMES'] ne 'I'}">

 <div class="container-fluid highlights-bg" id="schemes">
  
<%-- <c:if test="${command.highlighted eq true}">

	<div class="row">
		<div class="col-md-12 col-lg-12"><h1 class="text-center" data-animation-effect="fadeInDown" data-effect-delay="600"><spring:message code="portal.Highlights" text="Highlights"/></h1></div>
		<div class="col-sm-12 col-lg-12 col-lg-12 col-xs-12 text-center">
			
									<ul>
										<c:forEach items="${command.publicNotices}" var="lookUp" varStatus="lk">
										
											<c:if test="${lookUp.isHighlighted eq 'Y'}">
													<c:choose>
															<c:when test="${not empty lookUp.profileImgPath }">
															
															
															<c:set var="link" value="${stringUtility.getStringAfterChar('/',lookUp.profileImgPath)}" />	
																		<li>
																			<c:if test="${lookUp.imagePath ne ' ' }">
																					<c:set var="search" value="\\" />
																					<c:set var="replace" value="\\\\" />
																					<c:set var="path" value="${fn:replace(link,search,replace)}" />
																					<c:if test="${empty lookUp.detailEn}"><a href="javascript:void(0);" onclick="downloadFile('${path}','CitizenPublicNotices.html?Download')" role="link"><img src="${lookUp.imagePath }" class="img-responsive" alt="Loading.."></a></c:if>	
																					<c:if test="${not empty lookUp.detailEn}"><div class="banner-img"><a href="javascript:void(0);" onclick="downloadFile('${path}','CitizenPublicNotices.html?Download')" role="link"><img src="${lookUp.imagePath }" class="img-responsive" alt="${lookUp.detailEn}"></a> </div></c:if>	
																			</c:if>
																			<c:choose>
																				<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
																					<c:if test="${lookUp.imagePath eq' ' }"><p class="padding-18"></c:if><apptags:filedownload filename="EIP" filePath="${link}" actionUrl="CitizenPublicNotices.html?Download" eipFileName="${lookUp.detailEn}"></apptags:filedownload><c:if test="${lookUp.imagePath eq ' '}"></p></c:if>
																				</c:when>
																				<c:otherwise>
																					<c:if test="${lookUp.imagePath eq' ' }"><p class="padding-18"></c:if><apptags:filedownload filename="EIP" filePath="${link}" actionUrl="CitizenPublicNotices.html?Download" eipFileName="${lookUp.detailReg}"></apptags:filedownload><c:if test="${lookUp.imagePath eq ' '}"></p></c:if>
																				</c:otherwise>
																			</c:choose>
																			
																		</li>
																
															</c:when>
															<c:otherwise>
															
																
																			<li>
																			<c:if test="${lookUp.imagePath ne ' '}">
																				<c:if test="${not empty lookUp.detailEn}"><div class="banner-img"><a class="title" title="${lookUp.detailEn}" href="${lookUp.link}" target="new"><img src="${lookUp.imagePath }" class="img-responsive" alt="${lookUp.detailEn}"></a></div></c:if>
																				<c:if test="${empty lookUp.detailEn}"><a class="title" title="${lookUp.detailEn}" href="${lookUp.link}" target="new"><img src="${lookUp.imagePath }" class="img-responsive" alt="Image Loading.."></a></c:if>
																			</c:if>
													
																			
																			<c:choose>
																				<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
																				<c:if test="${lookUp.imagePath eq ' '}"><p class="padding-18"></c:if>	<a class="title" title="${lookUp.detailEn}" href="${lookUp.link}" target="new">${lookUp.detailEn}<span class="hidden">Image-Link</span></a><c:if test="${lookUp.imagePath eq ' ' }"></p></c:if>
																				</c:when>
																				<c:otherwise>
																					<c:if test="${lookUp.imagePath eq ' '}"><p class="padding-18"></c:if><a class="title" title="${lookUp.detailReg}" href="${lookUp.link}" target="new">${lookUp.detailReg}<span class="hidden">Image-Link</span></a><c:if test="${lookUp.imagePath eq ' ' }"></p></c:if>
																				</c:otherwise>
																			</c:choose>
																			</li>
																			
																</c:otherwise>
													</c:choose> 
												</c:if>
									</c:forEach>
							</ul>
				</div>
		</div>
			
</c:if>	 --%>		

	<c:if test="${command.scheme eq true}">
			
		<div class="row">
			<div class="col-md-12 col-lg-12"><h1 class="text-center" data-animation-effect="fadeInDown" data-effect-delay="600"><spring:message code="portal.Scheme" text="Schemes"/></h1></div>
			<div class="col-sm-12 col-lg-12 col-lg-12 col-xs-12 text-center">
			<c:set var="schemeCount" value="0" scope="page"/>
				<ul class="scheme">
					<c:forEach items="${command.publicNotices}" var="lookUp" varStatus="lk">
											<c:if test="${lookUp.isHighlighted ne 'Y' && lookUp.isUsefullLink ne 'Y'}">
											<c:set var="schemeCount" value="${schemeCount + 1}" scope="page"/>
											<c:if test="${schemeCount le 8}">
													<c:choose>
															<c:when test="${not empty lookUp.profileImgPath }">
															
															
															<c:set var="link" value="${stringUtility.getStringAfterChar('/',lookUp.profileImgPath)}" />	
																		<li>
																			<c:if test="${lookUp.imagePath ne ' ' }">
																					<c:set var="search" value="\\" />
																					<c:set var="replace" value="\\\\" />
																					<c:set var="path" value="${fn:replace(link,search,replace)}" />
																					<c:if test="${empty lookUp.detailEn}"><a href="javascript:void(0);" onclick="downloadFile('${path}','CitizenPublicNotices.html?Download')" role="link"><img src="${lookUp.imagePath }" class="img-responsive" alt="${lookUp.imagePath }"></a></c:if>	
																					<c:if test="${not empty lookUp.detailEn}"><div class="banner-img"><a href="javascript:void(0);" onclick="downloadFile('${path}','CitizenPublicNotices.html?Download')" role="link"><img src="${lookUp.imagePath }" class="img-responsive" alt="${lookUp.detailEn }"></a> </div></c:if>	
																			</c:if>
																			<c:choose>
																				<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
																					<c:if test="${lookUp.imagePath eq' ' }"><p class="padding-18"></c:if><apptags:filedownload filename="EIP" filePath="${link}" actionUrl="CitizenPublicNotices.html?Download" eipFileName="${lookUp.detailEn}"></apptags:filedownload><c:if test="${lookUp.imagePath eq ' '}"></p></c:if>
																				</c:when>
																				<c:otherwise>
																					<c:if test="${lookUp.imagePath eq' ' }"><p class="padding-18"></c:if><apptags:filedownload filename="EIP" filePath="${link}" actionUrl="CitizenPublicNotices.html?Download" eipFileName="${lookUp.detailReg}"></apptags:filedownload><c:if test="${lookUp.imagePath eq ' '}"></p></c:if>
																				</c:otherwise>
																			</c:choose>
																			
																		</li>
																
															</c:when>
															<c:otherwise>
															
																
																			<li>
																			<c:if test="${lookUp.imagePath ne ' '}">
																				<c:if test="${not empty lookUp.detailEn}"><div class="banner-img"><a class="title" title="${lookUp.detailEn}" href="${lookUp.link}" target="new"><img src="${lookUp.imagePath }" class="img-responsive" alt="${lookUp.detailEn }"></a></div></c:if>
																				<c:if test="${empty lookUp.detailEn}"><a class="title" title="${lookUp.detailEn}" href="${lookUp.link}" target="new"><img src="${lookUp.imagePath }" class="img-responsive" alt="${lookUp.imagePath }"></a></c:if>
																			</c:if>
													
																			
																			<c:choose>
																				<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
																					<c:if test="${lookUp.imagePath eq ' '}"><p class="padding-18"></c:if>	<a class="title" title="${lookUp.detailEn}" href="${lookUp.link}" target="new">${lookUp.detailEn}</a><c:if test="${lookUp.imagePath eq ' ' }"></p></c:if>
																				</c:when>
																				<c:otherwise>
																					<c:if test="${lookUp.imagePath eq ' '}"><p class="padding-18"></c:if>	<a class="title" title="${lookUp.detailReg}" href="${lookUp.link}" target="new">${lookUp.detailReg}</a><c:if test="${lookUp.imagePath eq ' ' }"></p></c:if>
																				</c:otherwise>
																			</c:choose>
																			</li>
																			
																</c:otherwise>
													</c:choose> 
													</c:if>
												</c:if>
									</c:forEach>
				</ul>
				
				<c:if test="${schemeCount gt 8}">
					<div class="news-bttn-area text-center">				
	           			<a href="CitizenHome.html?schemes" class="bttn" title="View More"><spring:message code="portal.link.viewmore" text="VIEW MORE"/></a>
	            	</div>
				</c:if>
			</div>
		</div>
			
			
	</c:if>		
</div>			
</c:if>

<!-- SCHEME AND BANNER LINK END -->

<c:if test="${not empty command.themeMap['IMP_LINKS'] && command.themeMap['IMP_LINKS'] ne 'I'}">
<div class="container-fluid important-bg" id="importantLink">
<div class="row">
<div class="col-md-12 col-lg-12"><h1 class="text-center" data-animation-effect="fadeInDown" data-effect-delay="600"><spring:message code="ImportantLinks" text="Important Links"/></h1></div>
<div class="col-sm-12 col-lg-12 col-lg-12 col-xs-12 text-center">
<ul>



 <c:forEach items="${command.publicNotices}" var="lookUp" varStatus="lk">
										
											<c:if test="${lookUp.isUsefullLink eq 'Y'}">
													<c:choose>
															<c:when test="${not empty lookUp.profileImgPath }">
															
															
															<c:set var="link" value="${stringUtility.getStringAfterChar('/',lookUp.profileImgPath)}" />	
																		<li>
																			<c:if test="${lookUp.imagePath ne ' ' }">
																					<c:set var="search" value="\\" />
																					<c:set var="replace" value="\\\\" />
																					<c:set var="path" value="${fn:replace(link,search,replace)}" />
																					<c:if test="${empty lookUp.detailEn}"><a href="javascript:void(0);" onclick="downloadFile('${path}','CitizenPublicNotices.html?Download')" role="link"><img src="${lookUp.imagePath }" class="img-responsive" alt="${lookUp.imagePath }" ></a></c:if>	
																					<c:if test="${not empty lookUp.detailEn}"><div class="banner-img"><a href="javascript:void(0);" onclick="downloadFile('${path}','CitizenPublicNotices.html?Download')" role="link"><img src="${lookUp.imagePath }" class="img-responsive" alt="${lookUp.detailEn }"></a> </div></c:if>	
																			</c:if>
																			<c:choose>
																				<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
																					<c:if test="${lookUp.imagePath eq' ' }"><p class="padding-18"></c:if><apptags:filedownload filename="EIP" filePath="${link}" actionUrl="CitizenPublicNotices.html?Download" eipFileName="${lookUp.detailEn}"></apptags:filedownload><c:if test="${lookUp.imagePath eq ' '}"></p></c:if>
																				</c:when>
																				<c:otherwise>
																					<c:if test="${lookUp.imagePath eq' ' }"><p class="padding-18"></c:if><apptags:filedownload filename="EIP" filePath="${link}" actionUrl="CitizenPublicNotices.html?Download" eipFileName="${lookUp.detailReg}"></apptags:filedownload><c:if test="${lookUp.imagePath eq ' '}"></p></c:if>
																				</c:otherwise>
																			</c:choose>
																			
																		</li>
																
															</c:when>
															<c:otherwise>
															
																
																			<li>
																			<c:if test="${lookUp.imagePath ne ' '}">
																				<c:if test="${not empty lookUp.detailEn}"><div class="banner-img"><a class="title" title="${lookUp.detailEn}" href="${lookUp.link}" target="_blank"><img src="${lookUp.imagePath }" class="img-responsive" alt="${lookUp.detailEn}"></a></div></c:if>
																				<c:if test="${empty lookUp.detailEn}"><a class="title" title="${lookUp.detailEn}" href="${lookUp.link}" target="_blank"><img src="${lookUp.imagePath }" class="img-responsive" alt="${lookUp.imagePath }"></a></c:if>
																			</c:if>
													
																			
																			<c:choose>
																				<c:when test="${userSession.getCurrent().getLanguageId() eq 1}">
																					<c:if test="${lookUp.imagePath eq ' '}"><p class="padding-18"></c:if>	<a class="title" title="${lookUp.detailEn}" href="${lookUp.link}" target="_blank">${lookUp.detailEn}</a><c:if test="${lookUp.imagePath eq ' ' }"></p></c:if>
																				</c:when>
																				<c:otherwise>
																					<c:if test="${lookUp.imagePath eq ' '}"><p class="padding-18"></c:if><a class="title" title="${lookUp.detailReg}" href="${lookUp.link}" target="_blank">${lookUp.detailReg}</a><c:if test="${lookUp.imagePath eq ' ' }"></p></c:if>
																				</c:otherwise>
																			</c:choose>
																			</li>
																			
																</c:otherwise>
													</c:choose> 
												</c:if>
									</c:forEach>
  
  
  </ul>
</div>
</div>
</div>
</c:if>
<!--  IMPORTANT LINK-->



<c:if test="${command.themeMap['PHOTO_GALLERY'] ne 'I'}">

  <div class="container-fluid photo-box" id="photo-box">
  
  <div class="row">
  
				 <div class="col-md-12 col-lg-12">
						 <h1 class="text-center " data-animation-effect="fadeInDown" data-effect-delay="600"><spring:message code="portal.Media.Gallery" text="Media Gallery"/></h1>
				</div>
    
   <div class="col-md-12 col-lg-12">
   <div class="col-sm-4">
    <h3><spring:message code="PhotoGallery" text="Photo Gallery"/></h3>
   <div class="gallery-box"><a href="Content.html?links&page=Photo Gallery" title="<spring:message code="PhotoGallery" text="Photo Gallery"/>"><img src="assets/img/photos1.png" class="img-responsive" alt="Photo Gallery"></a>
   
     <a href="Content.html?links&page=Photo Gallery" class="view-more"  title="<spring:message code="portal.link.viewmore" text="View More"/>"><spring:message code="portal.link.viewmore" text="View More"/> <i class="fa fa-arrow-right" aria-hidden="true"></i></a>

   </div>
   
   </div>
     <div class="col-sm-4">
	     <h3><spring:message code="VideoGallery" text="Video Gallery"/></h3>
 	 <div class="gallery-box"><a href="Content.html?links&page=Video Gallery" title="<spring:message code="VideoGallery" text="Video Gallery"/>"><img src="assets/img/videos1.png" class="img-responsive" alt="Video Gallery"></a>
  <a href="Content.html?links&page=Video Gallery" class="view-more"  title="<spring:message code="portal.link.viewmore" text="View More"/>"><spring:message code="portal.link.viewmore" text="View More"/> <i class="fa fa-arrow-right" aria-hidden="true"></i> </a>
  
   
     </div></div>
 <%--   <div class="col-sm-3">
    <h3><spring:message code="portal.dashboard" text="Dashboard"/></h3>

   <div class="gallery-box"><a href="<spring:message code="dashboard.url"/>" title="Publications"><img src="assets/img/desktop.png" class="text-center img-responsive" alt="Dashboard"></a>
     <a href="<spring:message code="dashboard.url"/>" class="view-more" title="<spring:message code="portal.link.viewmore" text="View More"/>"><spring:message code="portal.link.viewmore" text="View More"/> <i class="fa fa-arrow-right" aria-hidden="true"></i> </a>

   </div></div> --%>
   <div class="col-sm-4">
    <h3><spring:message code="Feedback" text="Feedback"/></h3>

   <div class="gallery-box"><a onclick="openPopup('CitizenFeedBack.html?publishFeedBack')" href='#' title="Feedback"><img src="assets/img/feedback1.png" class="text-center img-responsive" alt="Feedback"></a>
     <a onclick="openPopup('CitizenFeedBack.html?publishFeedBack')" href='#' class="view-more" title="<spring:message code="portal.link.viewmore" text="View More"/>"><spring:message code="portal.link.viewmore" text="View More"/> <i class="fa fa-arrow-right" aria-hidden="true"></i> </a>

   </div></div>
  </div>
  </div>
  </div>
 </c:if>  

<c:if test="${command.themeMap['EXTERNAL_SERVICES'] ne 'I'}">	
 <div id="footer">
<div class="container-fluid">

	<div class="row">
		
		<div class="col-md-12 col-xs-12">
		<h2><spring:message code="external.services" text="External Services"/></h2>
		<div class="row">
		<div class="container-fluid ">
			<div class="col-sm-2 col-xs-12">
			<h3><spring:message code="ex.certificates" text="Certificates"/></h3>
				
				<ul class="nav nav-list narrow">
					
					<li><a href="https://edistrict.cgstate.gov.in/PACE/instructionPageHome.do?serviceId=1&OWASP_CSRFTOKEN=ET80-2MFL-5TQK-IR1S-8DYU-D423-QPPH-REMZ" target="_new"><i class="fa fa-angle-double-right"></i> <spring:message code="ex.birth.certificate" text="Birth Certificate"/></a></li>
                    <li><a href="https://edistrict.cgstate.gov.in/PACE/instructionPageHome.do?serviceId=2&OWASP_CSRFTOKEN=ET80-2MFL-5TQK-IR1S-8DYU-D423-QPPH-REMZ" target="_new"><i class="fa fa-angle-double-right"></i> <spring:message code="ex.death.certificate" text="Death Certificate"/></a></li>
                      <li><a href="https://edistrict.cgstate.gov.in/PACE/instructionPageHome.do?serviceId=7&OWASP_CSRFTOKEN=ET80-2MFL-5TQK-IR1S-8DYU-D423-QPPH-REMZ" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.residence.certificate" text="Residence Certificate"/></a></li>
                   <li><a href="https://edistrict.cgstate.gov.in/PACE/instructionPageHome.do?serviceId=3&OWASP_CSRFTOKEN=ET80-2MFL-5TQK-IR1S-8DYU-D423-QPPH-REMZ" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.marriage.registration" text="Marriage Registration"/> </a></li>
                    <li><a href="https://edistrict.cgstate.gov.in/PACE/instructionPageHome.do?serviceId=7&OWASP_CSRFTOKEN=ET80-2MFL-5TQK-IR1S-8DYU-D423-QPPH-REMZ" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.caste.certificate" text="Caste Certificate"/> </a></li>
                   </ul>
                 
			</div>
			<div class="col-sm-2 col-xs-12">
			 <h3><spring:message code="ex.bills" text="Bills"/></h3> 
			 
				<ul class="nav nav-list narrow">					
                  
                   
                    <li><a href="https://portal2.bsnl.in/myportal/cfa.do?gclid=EAIaIQobChMIn_qSxqHF2QIVwQ0rCh3zPgMcEAAYASAAEgLzVfD_BwE" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.pay.bill" text="Pay Telephone Bill Online"/></a></li>
                    <li><a href="http://www.cspdcl.co.in/cseb/(S(jwufbn0pgajoqjirwogy22xc))/billPayment.aspx" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.electricity.bill" text="Electricity Bill Payment"/> </a></li>
                    <li><a href="http://www.nagarnigamprojects.in/tax/admin/old-tax-pay/create" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.online.property" text="Online Property Tax Payment"/> </a></li>
				
				</ul>
			</div>
			<div class="col-sm-2 col-xs-12">
			<h3><spring:message code="ex.election" text="Election"/></h3> 
			
				<ul class="nav nav-list narrow">					
                  
                    <li><a href=" http://election.cg.nic.in/elesrch/" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.search.name" text="Search Your Name In Voters List"/>  </a></li>
                    <li><a href="http://election.cg.nic.in/voterlist/Default.aspx" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.voter.list" text="Voters List"/>  </a></li>
                    <li><a href="http://election.cg.nic.in/voterlist/Default.aspx" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.list.polling" text="List of Polling Stations"/> </a></li>
				</ul>
			
			</div>
			<div class="col-sm-2 col-xs-12">
			<h3><spring:message code="ex.magisterial" text="Magisterial"/></h3>
			
				<ul class="nav nav-list narrow">					
                  
                    <li><a href="http://districtcourt-raipur.cg.nic.in/dcraipur/" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.district.court" text="District Court Raipur"/>  </a></li>
                    <li><a href=" http://highcourt.cg.gov.in/" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.high.court" text="High Court of Chhattisgarh"/>  </a></li>
				</ul>
				
			</div>
			
			<div class="col-sm-2 col-xs-12">
			<h3><spring:message code="ex.revenue" text="Revenue"/></h3>
			
				<ul class="nav nav-list narrow">					
                   
                    <li><a href="https://revenue.cg.nic.in/revcase/" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.ecourt" text="Ecourt "/> </a></li>
                    <li><a href="http://cg.nic.in/bhunaksha/" target="_new"><i class="fa fa-angle-double-right"></i> <spring:message code="ex.bhunaksha" text="Bhu-Naksha"/></a></li>
					<li><a href="https://bhuiyan.cg.nic.in/" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.bhuiyan" text="Bhuiyan"/>  </a></li>
                    <li><a href="http://cg.nic.in/raipur/misal/UserSearch.aspx" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.missal" text="Missal/Chakbandi"/></a></li>
				</ul>
				
			</div>
			
			<div class="col-sm-2 col-xs-12">
			<h3><spring:message code="ex.social.security" text="Social Security"/></h3> 
			
				<ul class="nav nav-list narrow">					
                 
                    <li><a href=" http://sw.cg.gov.in/" target="_new"><i class="fa fa-angle-double-right"></i><spring:message code="ex.social.welfare" text="Social Welfare"/>  </a></li>
                    
				</ul>
				
			</div>
			
			</div>
		</div>	
	</div>
</div>
</div>
</div>
</c:if>
</div>








 
<script type="text/javascript" src="js/eip/citizen/guest-home.js"></script>

 <script>
$(document).ready(function() {

    var show_per_page = 5;
    var number_of_items = $('#list').children('li').length;
    var number_of_pages = Math.ceil(number_of_items / show_per_page);

    $('#list-main').append('<ul class="pagination"></ul><input id=current_page type=hidden><input id=show_per_page type=hidden>');
    $('#current_page').val(0);
    $('#show_per_page').val(show_per_page);

    var navigation_html = '';
    var current_link = 0;
    while (number_of_pages > current_link) {
        navigation_html += '<li><a class="page" onclick="go_to_page(' + current_link + ')" longdesc="' + current_link + '">' + (current_link + 1) + '</a></li>';
        current_link++;
    }
    navigation_html += '';

    $('.pagination').html(navigation_html);
    $('.pagination li a.page:first').addClass('active');

    $('#list').children().css('display', 'none');
    $('#list').children().slice(0, show_per_page).css('display', 'block');

});



function go_to_page(page_num) {
	
    var show_per_page = parseInt($('#show_per_page').val(), 0);
    start_from = page_num * show_per_page;
    end_on = start_from + show_per_page;
    $('#list').children().css('display', 'none').slice(start_from, end_on).css('display', 'block');
  
    $('ul li a.active').removeClass('active');
    $('.pagination li a.page[longdesc=' + page_num + ']').addClass('active');
    $('#current_page').val(page_num);
}

$(function(){
	  $('ul.scrolllistbox-new').marquee(); 
});

 </script>
 
