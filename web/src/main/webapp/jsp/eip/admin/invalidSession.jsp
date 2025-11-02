<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<script src="assets/libs/jquery/jquery-3.7.1.min.js"></script>
<script type="text/javascript" src="js/mainet/script-library.js"></script>
<meta name="_csrf" content="${_csrf.token}" />
<meta name="_csrf_header" content="${_csrf.headerName}" />
<div id="validationDiv">
	<!-- Start Content here -->

	<div class="content">
		<div class="widget">
			<div class="widget-header">
				<h3 style="color: #223475;">Something went wrong, your current
					online session has been ended due to inactivity or a potential
					security concern. please login again</h3>
			</div>
			
			<div class="widget-content padding">
				<div class="mand-label clearfix"></div>

				<form:form action="CitizenHome.html" style=" text-align: center;"
					class="form-horizontal form" name="citizenHome" id="citizenHome">
					<div
						class="warning-div error-div alert alert-danger alert-dismissible"
						id="errorDiv" style="display: none;"></div>
					<button
						style="background-color: #f49c31; padding: 10px 20px; border: none; border-radius: 3px;"
						class="btn btn-blue-1 btn-sm">
						Click here to get back to Home <a href="CitizenHome.html" />
					</button>
				</form:form>

			</div>
		</div>
	</div>
</div>
<script>
$(window).on('load',function () {
	ab();
  });

	function logout(){
		debugger;
		var data=encodeURIComponent($("meta[name='_csrf']").attr("content"));
		requestData = {'data' : data};
		var divName = '.content-page';
		var ajaxResponse = doAjaxLoading('LogOut.html?logout', requestData, 'html', divName);
		$(divName).removeClass('ajaxloader');
		$(divName).html(ajaxResponse);

	}
	function ab() {
		alert("Something went wrong, your current online session has been ended due to inactivity or a potential security concern. please login again");
		var data=window.btoa(encodeURIComponent($("meta[name='_csrf']").attr("content")));
		window.open('LogOut.html', '_self');
	}
	function __doAjaxRequest(url, reqType, data, async, dataType) {

		var result = '';
		var token = null;
		var header = null;
		if (reqType && reqType.toLowerCase() === "post") {
			token = $("meta[name='_csrf']").attr("content");
			header = $("meta[name='_csrf_header']").attr("content");

		}
		$
				.ajax({
					url : url,
					data : data,
					type : reqType,
					async : async,
					dataType : dataType,
					beforeSend : function(xhr) {
						if (header && header != null) {
							xhr.setRequestHeader(header, token);
						}
					},
					success : function(response) {
						result = response;
					},
					error : function(xhr, ajaxOptions, thrownError) {
						var errorList = [];
						errorList
								.push(getLocalMessage("admin.login.internal.server.error"));
						showError(errorList);
					}
				});

		return result;
	}
</script>