/*Target redirect function Start*/
function redirectWater() {
    if ($("#BillPayment").val() == 2) {
        window.open('WaterBillPayment.html', '_blank');
    }
}




var childDivName = '.child-popup-dialog';

function closelandingPageImage() {
    $(childDivName).hide();
    return false;
}

function getStatus1(event) {
    var keycode = (event.keyCode ? event.keyCode : event.which);
    if (keycode == '13') {
        getServiceStatus();
    }
}

function getStatus2(event) {
    var keycode = (event.keyCode ? event.keyCode : event.which);
    if (keycode == '13') {
        getStatus();
    }
}
/* ***********************Get Status Js Start******************* */
function getStatus() {
    var rtiId = $('#rtiId').val();
    var response = getLocalMessage('eip.citizen.noNotEnter');

    if (rtiId) {
        var postdata = 'rtiId= ' + rtiId;

        response = __doAjaxRequest(
            'RtiApplicationStatus.html?getRtiStatus', 'POST',
            postdata, false, 'html');
    }
    citizenChildPoppup(response);

}

function getServiceStatus() {
    var serviceId = $('#serviceId').val();
    var response = '<html><span>' +
        getLocalMessage('service.noNotEnter') + '</span></html>';

    if (serviceId) {
        var postdata = 'serviceId= ' + serviceId;
        response = __doAjaxRequest(
            'ServiceApplicationStatus.html?getServiceStatus',
            'POST', postdata, false, 'html');
    }
    citizenChildPoppup(response);

}



function getServiceStatus2() {
    var serviceId = $('#serviceId').val();
    var response = '<html><span>' +
        getLocalMessage('service.noNotEnter') + '</span></html>';

    if (serviceId) {
        var postdata = 'serviceId= ' + serviceId;
        response = __doAjaxRequest(
            'ServiceApplicationStatus.html?getServiceStatus',
            'POST', postdata, false, 'html');
        $("#demo1-home").html(response)
        return false;
    } else {
        /*$("#demo2-home").html(response)*/
        return false;
    };
    //citizenChildPoppup1(response);

    return false;
}
/*Target redirect function End*/

/*Box shift start*/
$(document).ready(function() {
	
	$(".bhoechie-tab-menu .list-group>a").click(function(e) {
	    e.preventDefault();
	    $(this).siblings('a.active').removeClass("active");
	    $(this).addClass("active");
	    var index = $(this).index();
	    $(".bhoechie-tab .bhoechie-tab-content").removeClass("active");
	    $(".bhoechie-tab .bhoechie-tab-content").eq(index).addClass("active");
	});
	
	$('.modal-body').slimScroll({
	    color: '#313131',
	    size: '8px',
	    height: '420px',
	    alwaysVisible: true
	});
	

	
	$('#custom, ul.banner').slimScroll({
	    color: '#313131',
	    size: '10px',
	    height: '300px',
	    alwaysVisible: true
	});
	
	$('.nav-scroll').slimScroll({
	    color: '#313131',
	    size: '10px',
	    height: '400px',
	    alwaysVisible: true
	});
	
	
	
	
	
    //$(".top-summary").shapeshift();
    $("#countuser2").attr("data-value", getCookie("countuser") == "" ? 0 : getCookie("countuser"));
});
/*Box shift End*/

/*Service Carousel Start */
$(document).ready(function($) {
	
	 
	 $( "#share" ).click(function() {
		  $( "ul.sticky-new" ).slideToggle( "slow", function() {
		    // Animation complete.
		  });
		});
	 
 
	
    $("#service-carousel2").owlCarousel({
        items: 2
    });
    $("#video-gallery").owlCarousel({
        items: 2
    });
    $("#carosel .owl-carousel").owlCarousel({
        autoPlay: 3000, //Set AutoPlay to 3 seconds
        pagination: false,
        items : 6,
        navigation : true,
        margin:5,
        itemsDesktop : [1199,6],
        itemsDesktopSmall : [980,3],
        itemsTablet: [768,2],
        itemsTabletSmall: false,
        itemsMobile : [479,1]
    });
	

    $("#carosel-services .owl-carousel").owlCarousel({
        autoPlay: 3000, //Set AutoPlay to 3 seconds
        pagination: false,
        items : 4,
       // center: true,
        navigation : true,
        margin:15,
        itemsDesktop : [1199,4],
        itemsDesktopSmall : [980,3],
        itemsTablet: [768,2],
        itemsTabletSmall: false,
        itemsMobile : [479,1]
    });
	
    
    
    
    
    
    
	
	
 $("#schemes-new .owl-carousel").owlCarousel({
        autoPlay: 3000, //Set AutoPlay to 3 seconds
        pagination: true,
        items : 4,
        navigation : true,
        stopOnHover:true,
        margin:5,
        itemsDesktop : [1199,6],
        itemsDesktopSmall : [980,3],
        itemsTablet: [768,2],
        itemsTabletSmall: false,
        itemsMobile : [479,1]
    });	
    
    
    
    
    $("#visitors").owlCarousel({
        autoPlay: 3000, //Set AutoPlay to 3 seconds
        pagination: false,
        items : 2,
        navigation : true,
        margin:5,
        autoHeight : true,
        itemsDesktop : [1199,4],
        itemsDesktopSmall : [980,3],
        itemsTablet: [768,2],
        itemsTabletSmall: false,
        itemsMobile : [479,1]
    });
    
    $("#service-carousel3").owlCarousel({
        items: 4
    });
    $('.citizenservices').scrollbox({
        linear: true,
        step: 1,
        delay: 0,
        speed: 50
    });
});
/*Service Carousel End */
/*Citizen Services script Start*/
var list = document.getElementsByClassName("tab-link");

for (var i = 0; i < list.length; i++) {
    list[i].setAttribute("data-tab", "tab-" + i);
}
var list = document.getElementsByClassName("tab_content_ser");
for (var i = 0; i < list.length; i++) {
  list[i].setAttribute("id", "tab-" + i);
}

$(document).ready(function() {
    $('ul.tabs li:first').addClass('current');
    $('.member .col-sm-8 div:first').addClass('current');
    $('ul.tabs li').click(function() {
        var tab_id = $(this).attr('data-tab');
        $('ul.tabs li').removeClass('current');
        $('.tab-content').removeClass('current');
        $(this).addClass('current');
        $("#" + tab_id).addClass('current');
    })
    
    
        $('.single-news > .row .news-image').each(function () {
            var lnk = $(this).find('a').attr('onclick');
            $('a.download', this).attr('onclick', lnk);
        });
});
/*Citizen Services script End*/




$(function() {
    $('.material-card > .mc-btn-action').click(function () {
        var card = $(this).parent('.material-card');
        var icon = $(this).children('i');
        icon.addClass('fa-spin-fast');

        if (card.hasClass('mc-active')) {
            card.removeClass('mc-active');

            window.setTimeout(function() {
                icon
                    .removeClass('fa-arrow-left')
                    .removeClass('fa-spin-fast')
                    .addClass('fa-comment-o');

            }, 800);
        } else {
            card.addClass('mc-active');

            window.setTimeout(function() {
                icon
                    .removeClass('fa-comment-o')
                    .removeClass('fa-spin-fast')
                    .addClass('fa-arrow-left');

            }, 800);
        }
    });
});

function subscribe() {
	openPopup('NewsLetterSubscription.html');
}



(function($) {
	$(window).on('load', function(){
	      var content = $(".scrolllistbox"),
	          autoScrollTimer = 10000,
	          autoScrollTimerAdjust, autoScroll;
	      content.mCustomScrollbar({
	          scrollButtons: {
	              enable: false
	          },
	          callbacks: {
	              whileScrolling: function() {
	                  autoScrollTimerAdjust = autoScrollTimer * this.mcs.topPct / 12000;
	              },
	          }
	      });
	      content.addClass("auto-scrolling-on auto-scrolling-to-bottom");
	      AutoScrollOn("bottom");

	      $(".auto-scrolling-toggle").click(function(e) {
	          e.preventDefault();
	          if (content.hasClass("auto-scrolling-on")) {
	              AutoScrollOff();
	          } else {
	              if (content.hasClass("auto-scrolling-to-top")) {
	                  AutoScrollOn("top", autoScrollTimerAdjust);
	              } else {
	                  AutoScrollOn("bottom", autoScrollTimer - autoScrollTimerAdjust);
	              }
	          }
	      });

	      function AutoScrollOn(to, timer) {
	          if (!timer) {
	              timer = autoScrollTimer;
	          }
	          content.addClass("auto-scrolling-on").mCustomScrollbar("scrollTo", to, {
	              scrollInertia: timer,
	              scrollEasing: "easeInOutSmooth"
	          });
	          autoScroll = setTimeout(function() {
	              if (content.hasClass("auto-scrolling-to-top")) {
	                  AutoScrollOn("bottom", autoScrollTimer - autoScrollTimerAdjust);
	                  content.removeClass("auto-scrolling-to-top").addClass("auto-scrolling-to-bottom");
	              } else {
	                  AutoScrollOn("top", autoScrollTimerAdjust);
	                  content.removeClass("auto-scrolling-to-bottom").addClass("auto-scrolling-to-top");
	              }
	          }, timer);
	      }

	      function AutoScrollOff() {
	          clearTimeout(autoScroll);
	          content.removeClass("auto-scrolling-on").mCustomScrollbar("stop");
	      }
	      
	     

	  });
	})(jQuery);
(function($) {
	$(window).on('load', function(){
	      var content = $(".service-content"),
	          autoScrollTimer = 8000,
	          autoScrollTimerAdjust, autoScroll;
	      content.mCustomScrollbar({
	          scrollButtons: {
	              enable: false
	          },
	          callbacks: {
	              whileScrolling: function() {
	                  autoScrollTimerAdjust = autoScrollTimer * this.mcs.topPct / 12000;
	              },
	          }
	      });
	      content.addClass("auto-scrolling-on auto-scrolling-to-bottom");
	      AutoScrollOn("bottom");

	      $(".auto-scrolling-toggle").click(function(e) {
	          e.preventDefault();
	          if (content.hasClass("auto-scrolling-on")) {
	              AutoScrollOff();
	          } else {
	              if (content.hasClass("auto-scrolling-to-top")) {
	                  AutoScrollOn("top", autoScrollTimerAdjust);
	              } else {
	                  AutoScrollOn("bottom", autoScrollTimer - autoScrollTimerAdjust);
	              }
	          }
	      });

	      function AutoScrollOn(to, timer) {
	          if (!timer) {
	              timer = autoScrollTimer;
	          }
	          content.addClass("auto-scrolling-on").mCustomScrollbar("scrollTo", to, {
	              scrollInertia: timer,
	              scrollEasing: "easeInOutSmooth"
	          });
	          autoScroll = setTimeout(function() {
	              if (content.hasClass("auto-scrolling-to-top")) {
	                  AutoScrollOn("bottom", autoScrollTimer - autoScrollTimerAdjust);
	                  content.removeClass("auto-scrolling-to-top").addClass("auto-scrolling-to-bottom");
	              } else {
	                  AutoScrollOn("top", autoScrollTimerAdjust);
	                  content.removeClass("auto-scrolling-to-bottom").addClass("auto-scrolling-to-top");
	              }
	          }, timer);
	      }

	      function AutoScrollOff() {
	          clearTimeout(autoScroll);
	          content.removeClass("auto-scrolling-on").mCustomScrollbar("stop");
	      }
	      
	     

	  });
	})(jQuery);

$(document).ready(function userActivity(){
		    $.ajax({
		        url: "HitCounterCookies.html?userActivity",
		        success: 
		          function(result){
		        	$('#activeuser').text(result['activeuser']);
		        	$('#totalRegisUser').text(result['totalRegisUser']);
		        	$('#countuser2').text(result['countuser']);
		        	$('#loggedInUser').text(result['loggedInUser']);
		           
		           setTimeout(function(){
		        	 userActivity2(); //this will send request again and again;
		           }, 10000);
		        }});
		});

function userActivity2(){
    $.ajax({
        url: "HitCounterCookies.html?userActivity",
        success: 
          function(result){
        	$('#activeuser').text(result['activeuser']);
        	$('#totalRegisUser').text(result['totalRegisUser']);
        	$('#countuser2').text(result['countuser']);
        	$('#loggedInUser').text(result['loggedInUser']);
           
        }});
}


function myFunction() {
    var x = document.getElementById("telephone-view");
    if (x.style.display === "none") {
        x.style.display = "block";
    } else {
        x.style.display = "none";
    }
    
}
function getCheckList(serviceCode,serviceUrl,serviceName) {
		var url = "CitizenHome.html?getChecklist";
		var requestData = {'serviceCode':serviceCode,'serviceUrl':serviceUrl,'serviceName':serviceName};
		var response = __doAjaxRequest(url,'post',requestData,false,'html');
		if(response == ''){
			showFancyBoxWithoutClose("No Documents Required");
		}else{
			//$('.modal').html(response);
			showFancyBoxWithoutClose(response);
		}	
}

function getLogin(serviceURL){
	debugger;
		var data = "serviceURL=" + serviceURL;
		__doAjaxRequest("CitizenHome.html?storeServiceURL", 'post', data, false,'json');
		 $.fancybox.close();
		getCitizenLoginForm("");
	}

function showFancyBoxWithoutClose(childDialog)
{
	
	$.fancybox({
		'width':800,
        'height':535,
        'autoSize' : false,
        type: 'inline',
        href: childDialog,
        closeBtn   : false,
        openEffect  : 'elastic', // 'elastic', 'fade' or 'none'
        helpers: {
			overlay : {
				closeClick : false
			}
		},
		 keys : {
			    close  : null
			  }
    });
	
	
	return false;
}

function subscribeNewsLetter(obj) {
	debugger;
	var errorList = [];
	errorList = validateSubscribeEmail(errorList);
	if (errorList.length == 0) {
		var form = document.getElementById('frmNewsLetterSubscription');
		var formData = $(form).serialize();
		var response = __doAjaxRequest('NewsLetterSubscription.html?subscribe',
				'POST', formData, false);
		if (typeof(response) === "string"){
			errorList.push(getLocalMessage("portal.newssub.save"));
			showError1(errorList);
		}else{
			errorList.push(response.command.message);
			showError1(errorList);
		}
		
		
	} else {
		$('.message').hide();
		showError1(errorList);
		$(obj).prop('disabled', false);
	}
}
function showError1(errorList) {
	var errMsg = '<button type="button" class="close" onclick="closeErrBox1()"><span aria-hidden="true">&times;</span></button><ul>'
	$.each(errorList, function(index) {
		errMsg += '<li>' + errorList[index] + '</li>';
	});
	errMsg += '</ul>';
	$('.message').html(errMsg);
	$('.error-div2').hide();
	$('.message').show();
}
function closeErrBox1() {
	$('.message').hide();
}
$(document).ready(function() {
	$('#resettButon').on('click', function() {
		$('#email').val('');
		$('.error-div2').hide();
		$('.message').hide();
	});
	$('.message').hide();
});
function validateSubscribeEmail(errorList) {
	var empEmail = $('#email').val();
	if (empEmail=='') {
		errorList.push(getLocalMessage("Feedback.clientemailId"));
	} else {
		var reg = /^([A-Za-z0-9_\-\.])+\@([A-Za-z0-9_\-\.])+\.([A-Za-z]{2,4})$/;

		if (reg.test(empEmail) == false) {
			errorList.push(getLocalMessage("citizen.valid.email.error"));

		}
	}
	return errorList;
}
function searchBillPay()
{
	debugger;
var formurl=$("#billtype").val();
var consumerNo = $("#billNumber").val();

var errorList = [];

if(formurl =="Select"){
	
	alert("Please select from Drop down list and enter a valid consumer number");
	/*errorList.push(getLocalMessage("citizen.login.reg.dob.error1"));*/
}
var regCcnno = /^[a-zA-Z @.$#*]{3}\d{7}$/

if(consumerNo == "" && formurl !=="Select" ){
	alert("Please enter a valid Connection Number");
	
   }else if(formurl !=="Select"){
   	
  	 var url = formurl+"?searchBillPay";
  	    var postdata = "consumerNo="+consumerNo;
  	    var response = __doAjaxRequest(url,'POST', postdata, false, 'html');
  	    $('.content-page').html(response);
       }


/*else if(consumerNo == "" ){
	errorList.push(getLocalMessage("citizen.login.reg.dob.error1"));
}*/

/*if (errorList.length > 0) {
	
	displayErrorsOnPage(errorList);
	

}*/
}

$(function(){
	if (navigator.userAgent.indexOf('Safari') != -1 && navigator.userAgent.indexOf('Chrome') == -1)  { 
		   $('.complaint .tab-pane .content-tab ul.banner-new li a').css('display','-webkit-box');
		   if($(window).width() >= 750){
				 $('.minister-details ul li').css({'float' : 'left','width' : '25%'});
			   }
		}
	else if (navigator.userAgent.indexOf('MSIE') != -1)  { 
		   $('.header-search').css('display','inline-block');
		   $('.complaint .tab-pane .content-tab ul.banner-new li a').css('display','block');
		   if($(window).width() >= 750){
			 $('.minister-details ul li').css({'float' : 'left','width' : '25%'});
		   }
	}
});
