<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%
    response.setContentType("text/html; charset=utf-8");
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<link href="assets/css/style.css" rel="stylesheet" type="text/css" />
<script type="text/javascript"> 
	var $ = jQuery.noConflict();
	$(document).ready(function() {
		$('#quote-carousel').carousel({ interval: 4000, cycle: true }); 

		if($("#top-header").hasClass('hide')){
			$("#top-header").removeClass('hide');
		}
		});
	</script>
<style>

#quote-carousel {
    padding: 0 10px 30px 10px;
    margin-top: 60px;
}
#quote-carousel .carousel-control {
    background: none;
    color: #9e9c9c;
    font-size: 2.3em;
    text-shadow: none;
    margin-top: 30px;
}
#quote-carousel .carousel-indicators {
    position: relative;
    right: 50%;
    top: auto;
    bottom: 0px;
    margin-top: 20px;
    margin-right: -19px;
}
#quote-carousel .carousel-indicators li {
    width: 50px;
    height: 50px;
    cursor: pointer;
    border: 1px solid #ccc;
    box-shadow: 0 0 5px rgba(0, 0, 0, 0.1);
    border-radius: 50%;
    opacity: 0.4;
    overflow: hidden;
    transition: all .4s ease-in;
    vertical-align: middle;
}
#quote-carousel .carousel-indicators .active {
    width: 128px;
    height: 128px;
    opacity: 1;
    transition: all .2s;
}
.item blockquote {
    border-left: none;
    margin: 0;
}
.item blockquote p:before {
    content: "\f10d";
    font-family: 'Fontawesome';
    float: left;
    margin-right: 10px;
}
.reply{width: 47%;
    display: inline-block;
    background: #2a4361;
    margin-bottom: 24px;
    padding: 10px 10px 10px 29px;
    margin-right: 26px;
    text-align: left;
    color: #ffffff;
    position: relative;
    border-radius: 15px;
    min-height: 90px;
    vertical-align: top;
		font-size:12px;
	}
.reply h4{color:#fff;}
.reply span{width: 35px;
    height: 35px;
    position: absolute;
    left: -15px;
    background: white;
    text-align: center;
    border-radius: 100%;
    top: 27px;
    display: flex;
    align-items: center;
    justify-content: center;
    border: 2px solid #f74d2b;
    box-shadow: 0px 0px 6px #0000007d;
    font-size: 20px;
    color: #2a4361;
} 
</style>
<!-- <div class="row padding-40"> -->
	<jsp:include page="/jsp/tiles/validationerror.jsp" />
		<div class="message alert" role="alert" style="display: none"></div>
		<div class="error-div alert alert-danger alert-dismissable" role="alert" style="display: none"></div>
		<form:form method="post" action="CitizenFeedBack.html" name="frmCitizenFeedBack" id="frmCitizenFeedBack" role="form">





<div class="container-fluid dashboard-page" style="background: #F5CBA7;min-height: 420px;background: -webkit-linear-gradient(top, #f4f4f7 0%,#9e9def 50%,#93a1e8 51%,#8f97fd 100%);">
    <div class="container-fluid">
      
      
      <div class="container">
        <div class="row">
            <div class="col-md-12">
                <div class="carousel slide" data-ride="carousel" id="quote-carousel">
                    <!-- Carousel Slides / Quotes -->
                    <div class="carousel-inner text-center">
                        <!-- Quote 1 -->
                        
                        
                        
                        
                    <c:forEach items="${publishFeedBackList}" var="feedBack" varStatus="stat">  
                    	<c:choose>
                        <c:when test="${stat.index eq 0 }">
                        	<c:set var="active" value="active"/>
                        </c:when>
                        <c:otherwise>
                        <c:set var="active" value=""/>
                        </c:otherwise>
                        </c:choose>  
                        <div class="item ${active}">
                            <blockquote>
                                <div class="row">
                                    <div class="col-sm-8 col-sm-offset-2">
                                        <p>${feedBack.feedBackDetails}</p>
                                        <small>${feedBack.fdUserName}</small>
                                        
                                        <c:set value="${feedBack.feedBackAnswar}" var="adminAnswars" />
										<c:set var="answars" value="${fn:split(adminAnswars, ':')}" />
										<c:forEach items="${answars}" var="answar" varStatus="loop">
										<c:if test="${loop.last}">
											<c:if test="${not empty answar }">
												<c:set var="ans" value="${fn:split(answar, '|')}" />
                                        <div class="col-sm-4 col-sm-offset-8 reply">
                                         <span><i class="fa fa-hand-o-right" aria-hidden="true"></i></span>
                                        	<h4> Reply from ${ans[0]} : ${ans[1]}</h4>
                                          <p>${ans[2]}</p>
                                        </div>
                                        </c:if>
                                        </c:if>
                                        </c:forEach>
                                    </div>
                                </div>
                            </blockquote>
                        </div>
                        
                      </c:forEach>  
                        
                        
                        
                    </div>

                    <!-- Carousel Buttons Next/Prev -->
                    <a data-slide="prev" href="#quote-carousel" class="left carousel-control"><i class="fa fa-chevron-left"></i></a>
                    <a data-slide="next" href="#quote-carousel" class="right carousel-control"><i class="fa fa-chevron-right"></i></a>
                </div>
            </div>
        </div>
       
    </div>
 
    
  </div>
  </div>

	<div class="margin-top-10 margin-bottom-10 text-center">
		
			
				<a onclick="getfeedbackForm()" class="btn  btn-success"
					href='javascript:void(0);'><span> <spring:message
							code="Feedback.add" text="Add Feedback" /></span></a>
<apptags:backButton url="CitizenHome.html" buttonLabel="feedback.Back"></apptags:backButton>
			
			
		
	</div>



</form:form>
<!-- </div> -->
				
		
