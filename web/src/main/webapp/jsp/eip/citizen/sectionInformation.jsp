<%@ taglib tagdir="/WEB-INF/tags" prefix="apptags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<jsp:useBean id="stringUtility" class="com.abm.mainet.common.util.StringUtility"/>

<style media="all">
.section-new {
	position: relative;
	clear: both;
	overflow: hidden;
}

.section-new .article {
	position: relative;
	float: left;
	border-bottom: dotted 1px #CCC;
	padding: 5px 0px;
	margin: 5px 0px;
}

.section-new h1.description {
	font-size: 12px !important;
	padding: 5px 0px !important;
}

.section-new img {
	max-width: 680px;
	max-height: 500px;
	border: 8px #ddd solid;
	display: block;
}

.section-new p.value {
	font-size: 11px;
	float: left;
	color: #333;
	padding: 5px 0px;
	line-height: 15px;
}
</style>

<script type="text/javascript">
	$(document).ready(
			function() {

				if ($('div').find('video')){
						$('.content').removeClass('slideInDown');
					}
				
				$("table.gridtable tr th").filter(function() {
					if ($.trim($(this).text()) == "{mel") {
						$(this).addClass('fontfix');
					}
				});
				$('table.gridtable tr th[class]').each(
						function(idx) {
							$(
									'table.gridtable tr td:nth-child('
											+ ($(this).index() + 1) + ')')
									.addClass('arial')
						})

				$("table.gridtable tr th").filter(function() {
					if ($.trim($(this).text()) == "{mel") {
						$(this).addClass('fontfix');
					}
				});
				$('table.gridtable tr th[class]').each(
						function(idx) {
							$(
									'table.gridtable tr td:nth-child('
											+ ($(this).index() + 1) + ')')
									.addClass('arial')
						})

				$("table.gridtable tr th").filter(function() {
					if ($.trim($(this).text()) == "{-mel") {
						$(this).addClass('fontfix');
					}
				});
				$('table.gridtable tr th[class]').each(
						function(idx) {
							$(
									'table.gridtable tr td:nth-child('
											+ ($(this).index() + 1) + ')')
									.addClass('arial')
						})

				$("table.gridtable tr th").filter(function() {
					if ($.trim($(this).text()) == "{melAayDI") {
						$(this).addClass('fontfix');
					}
				});
				$('table.gridtable tr th[class]').each(
						function(idx) {
							$(
									'table.gridtable tr td:nth-child('
											+ ($(this).index() + 1) + ')')
									.addClass('arial')
						})

				$("table.gridtable tr th").filter(function() {
					if ($.trim($(this).text()) == "{meLa AayDI") {
						$(this).addClass('fontfix');
					}
				});
				$('table.gridtable tr th[class]').each(
						function(idx) {
							$(
									'table.gridtable tr td:nth-child('
											+ ($(this).index() + 1) + ')')
									.addClass('arial')
						})

				$("table.gridtable tr th").filter(function() {
					if ($.trim($(this).text()) == "{-mel AayDI") {
						$(this).addClass('fontfix');
					}
				});
				$('table.gridtable tr th[class]').each(
						function(idx) {
							$(
									'table.gridtable tr td:nth-child('
											+ ($(this).index() + 1) + ')')
									.addClass('arial')
						})

				$("table.gridtable tr th").filter(function() {
					if ($.trim($(this).text()) == "jNmidvs") {
						$(this).addClass('fontfix');
					}
				});
				$('table.gridtable tr th[class]').each(
						function(idx) {
							$(
									'table.gridtable tr td:nth-child('
											+ ($(this).index() + 1) + ')')
									.addClass('arial')
						})

			});

	var childDivName = '.child-popup-dialog';

	function showImage(image) {
		var message = ' ';

		message += '<div >';

		message += '<img src=css/images/imageclose.ico  + " style=\'position:absolute;margin-top:0;margin-left:97%;z-index:999999999;\' onclick=\'dispose()\'+ height=\'20\' >';
		message += '<img src=' + image
				+ " style='margin-bottom:-2px;'   width=\'100%'";
		message += '>';
		message += '</div>';

		$(childDivName).html(message);
		$(childDivName).show();

		showImageBox(childDivName);
	}

	function showImageBox(childDialog) {
		var options = {
			top : 100,
			overlay : 0.5
		};

		var overlay = $("<div id='"+modalDivName+"'></div>");
		$("body").append(overlay);

		$('#' + modalDivName).css({
			"display" : "block",
			opacity : 0.5
		});

		$('#' + modalDivName).fadeTo(200, options.overlay);

		var modal_width = $('.dialog').outerWidth();
		$(childDialog).css({
			"display" : "block",
			"position" : "fixed",
			"background-size" : "cover",
			"opacity" : 10,
			"z-index" : 110000,
			"left" : 50 + "%",
			"margin-left" : -(modal_width / 2) + "px",
			"top" : "10%",
			"width" : "50%",
			"height" : "50%"
		});

		$(childDialog).fadeTo(200, 2);

		$('#' + modalDivName).show();

		return false;
	}

	function dispose() {

		$('.dialog').html('');
		$('.dialog').hide();
		disposeModalBox();
	}
	function checklocation(element) {
		var id = $(element).attr('id');

		$("#idformap").val(id);

		var postdata = 'id=' + id;
		var json = __doAjaxRequest('SectionInformation.html?id', 'POST',
				postdata, false, 'json');

	}
</script>

<ol class="breadcrumb">
	<li><a href="CitizenHome.html"><spring:message
				code="menu.home" /></a></li>
	<li>${command.subLinkParentLabel}</li>
	<c:if test="${not empty command.entity.subLinkMaster}">
		<li><c:if test="${userSession.getCurrent().getLanguageId() eq 1}">
			${command.entity.subLinkMaster.subLinkNameEn}</c:if> <c:if
				test="${userSession.getCurrent().getLanguageId() eq 2}">
			${command.entity.subLinkMaster.subLinkNameRg}
		</c:if></li>
	</c:if>
	<li class="active">${command.subLinkLabel}</li>
</ol>

<!-- <div class="content animated">  -->
<!-- 	<div class="widget"> -->
<!-- 		<div class="widget-header"> -->
<%-- 			<c:if test="${not empty command.subLinkLabel}"> --%>
<%-- 				<h2>${command.subLinkLabel}</h2> --%>
<%-- 			</c:if> --%>
<!-- 			</div> -->
			<c:set var="lookUpList" value="${command.sectionInformation}" />
			<c:if test="${fn:length(lookUpList) == 0}">
				<div class="widget-content padding text-center">
				<img src="images/under-maintenance.gif" class="img-20">
				<h3>Page Under Construction</h3>
				</div>
			</c:if>
		
		<div class="widget-content padding">
			<c:forEach items="${command.entity.sectiontypevalue}" var="list1"
				varStatus="LKlist1">


				
				<%-- <c:if test="${list1.fieldType ne 8}"> --%>
					<c:if test="${list1.sectionType eq command.getLookUpId('MAP')}">
						<c:forEach items="${lookUpList}" var="lookUps" varStatus="lk">
							<div class="section">

								<c:forEach items="${lookUps}" var="lookUp">
									<c:if
										test="${lookUp.lookUpType==MainetConstants.PROFILE_IMG && lookUp.lookUpExtraLongOne == list1.sectionType}">
										<c:if test="${not empty lookUp.lookUpDesc}">

											<div align="center">
												<img src="./${lookUp.lookUpDesc}" alt="${lookUp.lookUpDesc}"
													usemap="#planetmap" class="img_style" />
 										<map name="planetmap">
								       <c:forEach items="${command.subLinkMasterList}" var="list1">
											<form:hidden path="command.idformap" id="idformap"/>
											<c:forEach items="${userSession.getMapList()}" var="mapCord" varStatus="status">
											<area shape="poly" coords="<spring:message code="${mapCord.key}" text="0,0,0,0"/>" alt="Sun" title='WARD ${status.count}' href="javascript:void(0);" onmouseup="checklocation(this)" id="<spring:message code="${mapCord.value}" text="WARD0"/>" onclick="$('#frm${list1.id}').submit();"> 
											</c:forEach>
  								       </c:forEach>
  										</map> 
												
											</div>
										</c:if>
									</c:if>
								</c:forEach>
							</div>
						</c:forEach>
					</c:if>
					
					<c:if test="${list1.sectionType eq command.getLookUpId('TABLE')}">
					
						<c:if test="${list1.fieldType eq 8}">
						
					<c:forEach items="${lookUpList}" var="lookUps" varStatus="lk">
						<c:forEach items="${lookUps}" var="lookUp">
						<c:if test="${lookUp.lookUpType eq 8}">
							${lookUp.lookUpDesc}
						</c:if>
						</c:forEach>
					</c:forEach>

				</c:if>
					<c:if test="${list1.fieldType ne 8}">
						<br>
						
							<table class="table table-striped table-bordered display nowrap dataTableNormal">

								<c:forEach items="${lookUpList}" var="lookUps" varStatus="lk">
									<c:if test="${lk.index eq 0}">
									<thead>
										<tr>
											<c:forEach items="${lookUps}" var="lookUp">
												<c:if test="${not empty lookUp.lookUpCode  && lookUp.lookUpExtraLongOne == list1.sectionType && lookUp.lookUpType ne MainetConstants.TEXT_AREA_HTML}">
													<th>${lookUp.lookUpCode}</th>
												</c:if>
											</c:forEach>
										</tr>
										</thead>
									</c:if>
									<tr>

										<c:forEach items="${lookUps}" var="lookUp">
										<c:if
										    test="${lookUp.lookUpType eq null}">
									<td></td>
								</c:if>
										  <c:if
										    test="${lookUp.lookUpType==MainetConstants.TEXT_AREA_HTML && lookUp.lookUpExtraLongOne == list1.sectionType }">
									<td>${lookUp.lookUpDesc}</td>
								</c:if>

								<c:if
												test="${lookUp.lookUpType==MainetConstants.TEXT_FIELD && lookUp.lookUpExtraLongOne == list1.sectionType }">
												<td>${lookUp.lookUpDesc}</td>
											</c:if>
											<c:if
												test="${lookUp.lookUpType==MainetConstants.TEXT_AREA && lookUp.lookUpExtraLongOne == list1.sectionType}">
												<td>${lookUp.lookUpDesc}</td>
											</c:if>
											<c:if
												test="${lookUp.lookUpType==MainetConstants.DATE_PICKER && lookUp.lookUpExtraLongOne == list1.sectionType}">
												<td>${lookUp.lookUpDesc}</td>
											</c:if>
											<c:if
												test="${lookUp.lookUpType==MainetConstants.PROFILE_IMG && lookUp.lookUpExtraLongOne == list1.sectionType}">
												<%-- <c:choose>
													<c:when test="${not empty lookUp.lookUpDesc}">
														<td><c:set var="imgs"
																value="${fn:split(lookUp.lookUpDesc, '|')}" /> <c:forEach
																items="${imgs}" var="img">
																
																<a class="fancybox" href="${img}"
																	data-fancybox-group="images"> <img src="${img}"
																	alt="${img}" class="img-thumbnail" width="300px"></a>
															</c:forEach></td>
													</c:when>
													<c:otherwise>
														<td><div align="center">
																<spring:message code="eip.quicklinkNoImage" />
															</div></td>
													</c:otherwise>
												</c:choose> --%>
												
												
												<c:set var="imgs"
													value="${fn:split(lookUp.lookUpDesc, ',')}" />
												<td><c:forEach items="${imgs}" var="img"
														varStatus="status">

														<c:set var="link"
															value="${stringUtility.getStringAfterChar('/',img)}" />
														<c:set var="path"
															value="${stringUtility.getStringBeforeChar('/',img)}" />
														<c:if test="${not empty lookUp.lookUpDesc}">
															
															<apptags:filedownload filename="${link}"
																filePath="${path}"
																actionUrl="SectionInformation.html?Download"></apptags:filedownload>

														</c:if>
														<c:if test="${empty lookUp.lookUpDesc}">

														</c:if>

													</c:forEach></td>
													
											</c:if>
											<c:if
												test="${lookUp.lookUpType==MainetConstants.VIDEO && lookUp.lookUpExtraLongOne == list1.sectionType}">
												<c:set var="videos"
													value="${fn:split(lookUp.lookUpDesc, ',')}" />
												<td><c:forEach items="${videos}" var="video"
														varStatus="status">
														<c:set var="link"
															value="${stringUtility.getStringAfterChar('/',video)}" />
														<c:set var="path"
															value="${stringUtility.getStringBeforeChar('/',video)}" />
														<c:if test="${not empty lookUp.lookUpDesc}">
															
															<apptags:filedownload filename="${link}"
																filePath="${path}"
																actionUrl="SectionInformation.html?Download"></apptags:filedownload>
														</c:if>
														<c:if test="${empty lookUp.lookUpDesc}">

														</c:if>

													</c:forEach></td>
													
												<%-- 	<c:choose>
													<c:when test="${not empty lookUp.lookUpDesc}">
														<td><c:set var="videos"
																value="${fn:split(lookUp.lookUpDesc, '|')}" /> <c:forEach
																items="${videos}" var="video">
																<video width="100%" controls>
																	<source src="${video}"
																		type='video/mp4; codecs="avc1.42E01E, mp4a.40.2"'>
																</video>
															</c:forEach></td>
													</c:when>
													<c:otherwise>
														<td><div align="center">
																<spring:message code="" text="Video Not found" />
															</div></td>
													</c:otherwise>
												</c:choose> --%>
											</c:if>
											<c:if
												test="${lookUp.lookUpType==MainetConstants.ATTACHMENT_FIELD && lookUp.lookUpExtraLongOne == list1.sectionType}">

												<c:set var="links"
													value="${fn:split(lookUp.lookUpDesc, ',')}" />
												<td><c:forEach items="${links}" var="download"
														varStatus="status">

														<c:set var="link"
															value="${stringUtility.getStringAfterChar('/',download)}" />
														<c:set var="path"
															value="${stringUtility.getStringBeforeChar('/',download)}" />
														<c:if test="${not empty lookUp.lookUpDesc}">
															
															<apptags:filedownload filename="${link}"
																filePath="${path}"
																actionUrl="SectionInformation.html?Download"></apptags:filedownload>

														</c:if>
														<c:if test="${empty lookUp.lookUpDesc}">

														</c:if>

													</c:forEach></td>
											</c:if>

										</c:forEach>
									</tr>
								</c:forEach>
							</table>
						
						</c:if>
					</c:if>
					<c:if test="${list1.sectionType  eq command.getLookUpId('SEC')}">
					<c:if test="${list1.fieldType eq 8}">
					<c:forEach items="${lookUpList}" var="lookUps" varStatus="lk">
						<c:forEach items="${lookUps}" var="lookUp">
						<c:if test="${lookUp.lookUpType eq 8}">
							${lookUp.lookUpDesc}
						</c:if>
						</c:forEach>
					</c:forEach>

				</c:if>
					<c:if test="${list1.fieldType ne 8}">
						<div class="table-responsive">
							<table class="table table-striped table-bordered">

								<c:forEach items="${lookUpList}" var="lookUps" varStatus="lk">
									<c:if test="${lk.index eq 0}">
									
										<tr>
											<c:forEach items="${lookUps}" var="lookUp">
												<c:if
													test="${not empty lookUp.lookUpCode && lookUp.lookUpExtraLongOne == list1.sectionType && lookUp.lookUpType ne MainetConstants.TEXT_AREA_HTML}">
													<th>${lookUp.lookUpCode}</th>
												</c:if>
											</c:forEach>
										</tr>
									</c:if>

									<tr>
										<c:forEach items="${lookUps}" var="lookUp" varStatus="lk">

											<c:if
												test="${lookUp.lookUpType==MainetConstants.TEXT_AREA_HTML  && lookUp.lookUpExtraLongOne == list1.sectionType}">
												<c:if test="${not empty lookUp.lookUpDesc}">
													<td>
														<div class="text">${lookUp.lookUpDesc}</div>
													</td>
												</c:if>
												<c:if test="${empty lookUp.lookUpDesc}">
													<td>
														<div class="text">${lookUp.lookUpDesc}</div>
													</td>
												</c:if>
											</c:if>
											
											<c:if
												test="${lookUp.lookUpType==MainetConstants.TEXT_FIELD  && lookUp.lookUpExtraLongOne == list1.sectionType}">
												<c:if test="${not empty lookUp.lookUpDesc}">
													<td>
														<div class="text">${lookUp.lookUpDesc}</div>
													</td>
												</c:if>
												<c:if test="${empty lookUp.lookUpDesc}">
													<td>
														<div class="text">${lookUp.lookUpDesc}</div>
													</td>
												</c:if>
											</c:if>


											<c:if
												test="${lookUp.lookUpType==MainetConstants.TEXT_AREA && lookUp.lookUpExtraLongOne == list1.sectionType}">
												<c:if test="${not empty lookUp.lookUpDesc}">
													<td>
														<div class="description">${lookUp.lookUpDesc}</div>
													</td>
												</c:if>
												<c:if test="${empty lookUp.lookUpDesc}">
													<td>
														<div class="description">${lookUp.lookUpDesc}</div>
													</td>
												</c:if>
											</c:if>
											<c:if
												test="${lookUp.lookUpType==MainetConstants.DATE_PICKER && lookUp.lookUpExtraLongOne == list1.sectionType }">
												<c:if test="${not empty lookUp.lookUpDesc}">
													<td><div class="text arial">${lookUp.lookUpDesc}</div></td>
												</c:if>
												<c:if test="${empty lookUp.lookUpDesc}">
													<td><div class="text">${lookUp.lookUpDesc}</div></td>
												</c:if>
											</c:if>


											<c:if
												test="${lookUp.lookUpType==MainetConstants.PROFILE_IMG && lookUp.lookUpExtraLongOne == list1.sectionType }">
												<%-- <c:choose>
													<c:when test="${not empty lookUp.lookUpDesc}">
														<td><c:set var="imgs"
																value="${fn:split(lookUp.lookUpDesc, '|')}" />
																<c:forEach
																items="${imgs}" var="img">
																
																	<a class="fancybox" href="./${img}"
																		data-fancybox-group="images"> <img src="./${img}"
																		alt="${img}" class="img-thumbnail" width="300px"></a>
														
															</c:forEach></td>
													</c:when>
													<c:otherwise>
														<td><div align="center">
																<spring:message code="eip.quicklinkNoImage" />
															</div></td>
													</c:otherwise>
												</c:choose> --%>
												<c:set var="imgs"
													value="${fn:split(lookUp.lookUpDesc, ',')}" />
												<td><c:forEach items="${imgs}" var="img"
														varStatus="status">

														<c:set var="link"
															value="${stringUtility.getStringAfterChar('/',img)}" />
														<c:set var="path"
															value="${stringUtility.getStringBeforeChar('/',img)}" />
														<c:if test="${not empty lookUp.lookUpDesc}">
															
															<apptags:filedownload filename="${link}"
																filePath="${path}"
																actionUrl="SectionInformation.html?Download"></apptags:filedownload>

														</c:if>
														<c:if test="${empty lookUp.lookUpDesc}">

														</c:if>

													</c:forEach></td>
											</c:if>
										<c:if test="${lookUp.lookUpType==MainetConstants.VIDEO && lookUp.lookUpExtraLongOne == list1.sectionType}">
												<%-- <c:choose>
													<c:when test="${not empty lookUp.lookUpDesc}">
														<td><c:set var="videos"
																value="${fn:split(lookUp.lookUpDesc, '|')}" /> <c:forEach
																items="${videos}" var="video">
																<video width="300%" controls>
																	<source src="${video}"
																		type='video/mp4; codecs="avc1.42E01E, mp4a.40.2"'>
																</video>
															</c:forEach></td>
													</c:when>
													<c:otherwise>
														<td><div align="center">
																<spring:message code="" text="Video Not found" />
															</div></td>
													</c:otherwise>
												</c:choose> --%>
												<c:set var="videos"
													value="${fn:split(lookUp.lookUpDesc, ',')}" />
												<td><c:forEach items="${videos}" var="video"
														varStatus="status">
														<c:set var="link"
															value="${stringUtility.getStringAfterChar('/',video)}" />
														<c:set var="path"
															value="${stringUtility.getStringBeforeChar('/',video)}" />
														<c:if test="${not empty lookUp.lookUpDesc}">
															
															<apptags:filedownload filename="${link}"
																filePath="${path}"
																actionUrl="SectionInformation.html?Download"></apptags:filedownload>
														</c:if>
														<c:if test="${empty lookUp.lookUpDesc}">

														</c:if>

													</c:forEach></td>
													
											</c:if>



											<c:if
												test="${lookUp.lookUpType==MainetConstants.ATTACHMENT_FIELD && lookUp.lookUpExtraLongOne == list1.sectionType}">

												<td><c:set var="links"
														value="${fn:split(lookUp.lookUpDesc,',')}" /> <c:forEach
														items="${links}" var="download" varStatus="status">
														<c:set var="link"
															value="${stringUtility.getStringAfterChar('/',download)}" />
														<c:set var="doctype"
															value="${stringUtility.getDocType(link)}" />
														<c:set var="fileNames"
															value="${stringUtility.getFileName(link)}" />
														<c:set var="path"
															value="${stringUtility.getStringBeforeChar('/',download)}" />

														<c:if test="${not empty lookUp.lookUpDesc}">
															
																<apptags:filedownload filename="${link}"
																	filePath="${path}"
																	actionUrl="SectionInformation.html?Download"></apptags:filedownload>
															
														</c:if>
														<c:if test="${empty lookUp.lookUpDesc}">

														</c:if>


													</c:forEach></td>
											</c:if>


										</c:forEach>
									</tr>

								</c:forEach>

							</table>
						</div>
						</c:if>
					</c:if>

					
					<c:if test="${list1.sectionType eq command.getLookUpId('LBL')}">
						<c:forEach items="${lookUpList}" var="lookUps" varStatus="lk">
							<div class="section" style="position: relative;">
								<c:forEach items="${lookUps}" var="lookUp">
									<c:if
										test="${lookUp.lookUpType==MainetConstants.TEXT_FIELD && lookUp.lookUpExtraLongOne == list1.sectionType}">
										<c:if test="${not empty lookUp.lookUpDesc}">
											<div class="text">
												<label for="">${lookUp.lookUpCode} :</label>
												${lookUp.lookUpDesc}
											</div>
										</c:if>
									</c:if>

									<c:if
										test="${lookUp.lookUpType==MainetConstants.TEXT_AREA && lookUp.lookUpExtraLongOne == list1.sectionType}">
										<c:if test="${not empty lookUp.lookUpDesc}">
											<div class="description">
												<label for="">${lookUp.lookUpCode} :</label><br />${lookUp.lookUpDesc}</div>
										</c:if>
									</c:if>

									<c:if
										test="${lookUp.lookUpType==MainetConstants.DATE_PICKER && lookUp.lookUpExtraLongOne == list1.sectionType}">
										<c:if test="${not empty lookUp.lookUpDesc}">
											<div class="text arial">
												<label for="">${lookUp.lookUpCode} :</label>${lookUp.lookUpDesc}</div>
										</c:if>
									</c:if>

									<c:if
										test="${lookUp.lookUpType==MainetConstants.PROFILE_IMG && lookUp.lookUpExtraLongOne == list1.sectionType}">
										<c:if test="${not empty lookUp.lookUpDesc}">

											<div class="profile_img move_up"
												style="position: absolute; top: 0px; right: 0px;">
												<img src="./${lookUp.lookUpDesc}" alt="${lookUp.lookUpDesc}"
													title="${lookUp.lookUpDesc}" />
											</div>

										</c:if>
									</c:if>

									<c:if
										test="${lookUp.lookUpType==MainetConstants.ATTACHMENT_FIELD && lookUp.lookUpExtraLongOne == list1.sectionType}">
										<c:set var="links" value="${fn:split(lookUp.lookUpDesc,',')}" />
										
											<c:forEach items="${links}" var="download" varStatus="status">
												<c:set var="link"
													value="${stringUtility.getStringAfterChar('/',download)}" />
												<c:set var="path"
													value="${stringUtility.getStringBeforeChar('/',download)}" />
												
													<apptags:filedownload filename="${link}" filePath="${path}"
														actionUrl="SectionInformation.html?Download"></apptags:filedownload>
												
											</c:forEach>
										
									</c:if>
								</c:forEach>
							</div>
						</c:forEach>
					</c:if>
					<c:if test="${list1.sectionType eq command.getLookUpId('PHOTO')}">
						<div class="section gallery photogallery">

							<ul class="pagination2 photos">
								
								<c:forEach items="${lookUpList}" var="lookUps" varStatus="lk">
									<c:forEach items="${lookUps}" var="lookUp">
										<c:if test="${lookUp.lookUpType==MainetConstants.PROFILE_IMG && lookUp.lookUpExtraLongOne == list1.sectionType}">
											<c:if test="${not empty lookUp.lookUpDesc}">

												<c:set var="imgs" value="${fn:split(lookUp.lookUpDesc, '|')}" />
												<c:forEach items="${imgs}" var="img">
													<li><a class="fancybox thumbnail" href="${img}"
														data-fancybox-group="images" title="${lookUp.otherField}"> <img
															src="${img}" class="img-thumbnail" alt="Loading please wait" title="${lookUp.otherField}"><c:if test="${not empty lookUp.otherField}"><span class="gallery-caption">${lookUp.otherField}</span></c:if></a></li>
												</c:forEach>
											</c:if>
										</c:if>
									</c:forEach>

								</c:forEach>
							</ul>
						</div>
					</c:if>

				
					<c:if
						test="${list1.sectionType eq command.getLookUpId('PORTRAIT')}">
						<c:forEach items="${lookUpList}" var="lookUps" varStatus="lk">
							<div class="section-new" style="position: relative;">
								<c:forEach items="${lookUps}" var="lookUp">
									<c:if
										test="${lookUp.lookUpType==MainetConstants.TEXT_FIELD && lookUp.lookUpExtraLongOne == list1.sectionType}">
										<c:if test="${not empty lookUp.lookUpDesc}">
											<div class="text">
												<label for="">${lookUp.lookUpCode} :</label>
												${lookUp.lookUpDesc}
											</div>
										</c:if>
									</c:if>
									<c:if
										test="${lookUp.lookUpType==MainetConstants.PROFILE_IMG && lookUp.lookUpExtraLongOne == list1.sectionType}">
										<c:if test="${not empty lookUp.lookUpDesc}">
											<c:set var="imgs" value="${fn:split(lookUp.lookUpDesc, '|')}" />
											<c:forEach items="${imgs}" var="img">
												<img class="" src="./${img}" alt="${img}" title="${img}" />
											</c:forEach>
										</c:if>
									</c:if>

									<c:if
										test="${lookUp.lookUpType==MainetConstants.TEXT_AREA && lookUp.lookUpExtraLongOne == list1.sectionType}">
										<c:if test="${not empty lookUp.lookUpDesc}">
											<label for="">${lookUp.lookUpCode} :</label> 
										${lookUp.lookUpDesc}
											</c:if>

									</c:if>

								</c:forEach>
							</div>
						</c:forEach>
					</c:if>

				
					<c:if test="${list1.sectionType eq command.getLookUpId('VD')}">					
							<div class="row">
								<c:forEach items="${lookUpList}" var="lookUps" varStatus="lk">
									<div class="col-sm-4">
										<c:forEach items="${lookUps}" var="lookUp">
				
											<c:if test="${lookUp.lookUpType==MainetConstants.VIDEO && lookUp.lookUpExtraLongOne == list1.sectionType}">
												<div class="video-main">
												<c:if test="${not empty lookUp.descLangFirst}">
													<video class="text-center" width="100%" controls>
														<source src="./${lookUp.descLangFirst}" type='video/mp4; codecs="avc1.42E01E, mp4a.40.2"'>
													</video>
													<c:if test="${not empty lookUp.otherField}">
														<span class="gallery-caption">${lookUp.otherField}</span>
													</c:if>
												</c:if>
												</div>
											</c:if>
										</c:forEach>
									</div>
								</c:forEach>
						</div>
					</c:if>


					<c:if test="${list1.sectionType == 0}">
						<c:forEach items="${lookUps}" var="lookUp">
							<c:if
								test="${lookUp.lookUpType==MainetConstants.TEXT_FIELD && lookUp.lookUpExtraLongOne == list1.sectionType}">
								<c:if test="${not empty lookUp.lookUpDesc}">
									<div class="text">${lookUp.lookUpDesc}</div>
								</c:if>
							</c:if>

							<c:if
								test="${lookUp.lookUpType==MainetConstants.TEXT_AREA && lookUp.lookUpExtraLongOne == list1.sectionType}">
								<c:if test="${not empty lookUp.lookUpDesc}">
									<div class="description">${lookUp.lookUpDesc}</div>
								</c:if>
							</c:if>

							<c:if
								test="${lookUp.lookUpType==MainetConstants.DATE_PICKER && lookUp.lookUpExtraLongOne == list1.sectionType}">
								<c:if test="${not empty lookUp.lookUpDesc}">
									<div class="text arial">${lookUp.lookUpDesc}</div>
								</c:if>
							</c:if>

							<c:if
								test="${lookUp.lookUpType==MainetConstants.PROFILE_IMG && lookUp.lookUpExtraLongOne == list1.sectionType}">
								<c:if test="${not empty lookUp.lookUpDesc}">

									<c:if test="${subLinkMaster.sectionType0 ne MAP }">


										<div class="profile_img move_up">
											<img src="./${lookUp.lookUpDesc}" alt="${lookUp.lookUpDesc}"
												title="${lookUp.lookUpDesc}" />
										</div>

									</c:if>
									<c:if test="${subLinkMaster.sectionType0 eq MAP }">
										<div align="center">
											<img src="./${lookUp.lookUpDesc}" alt="${lookUp.lookUpDesc}"
												title="${lookUp.lookUpDesc}" />
										</div>
									</c:if>

								</c:if>
							</c:if>

							<c:if
								test="${lookUp.lookUpType==MainetConstants.ATTACHMENT_FIELD  && lookUp.lookUpExtraLongOne == list1.sectionType}">
								<c:set var="links" value="${fn:split(lookUp.lookUpDesc,',')}" />

								<c:forEach items="${links}" var="download" varStatus="status">
									<c:set var="link"
										value="${stringUtility.getStringAfterChar('/',download)}" />
									<c:set var="path"
										value="${stringUtility.getStringBeforeChar('/',download)}" />
									<p>
									
										<apptags:filedownload filename="${link}" filePath="${path}"
											actionUrl="SectionInformation.html?Download"></apptags:filedownload>
									
									<p>
								</c:forEach>

							</c:if>
						</c:forEach>
					</c:if>
				<%-- </c:if> --%>
			</c:forEach>
		</div>
<!-- 	</div> -->

<!-- </div> -->