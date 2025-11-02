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
<c:if test="${not empty command.checkList && command.amountToPay ne 0.0}"> 
<div class="panel panel-default">
                <div class="panel-heading">
                  <h4 class="panel-title"> <a data-toggle="collapse" class="collapsed" data-parent="#accordion_single_collapse" href="#Upload_Attachment"> Upload Attachment <small class="text-blue-2">(Upload File upto 5MB and only .pdf or .doc)</small></a> </h4>
                </div>
                <div id="Upload_Attachment" class="panel-collapse collapse in">
                  <div class="panel-body">
                    
										<div class="overflow margin-top-10">
											<div class="table-responsive">
												<table
													class="table table-hover table-bordered table-striped">
													<tbody>
														<tr>
															<th> <spring:message
																		code="water.serialNo" text="Sr No" />
															</th>
															<th> <spring:message
																		code="water.docName" text="Document Name" />
															</th>
															<th> <spring:message
																		code="water.status" text="Status" />
															</th>
															<th> <spring:message
																		code="water.uploadText" text="Upload" />
															</th>
														</tr>
														<c:forEach items="${command.checkList}" var="lookUp"
															varStatus="lk">
															<tr>
																<td>${lookUp.documentSerialNo}</td>
																<c:choose>
																	<c:when
																		test="${userSession.getCurrent().getLanguageId() eq 1}">
																		<td>${lookUp.doc_DESC_ENGL}</td>
																	</c:when>
																	<c:otherwise>
																		<td>${lookUp.doc_DESC_Mar}</td>
																	</c:otherwise>
																</c:choose>
																<c:if test="${lookUp.checkkMANDATORY eq 'Y'}">
																	<td> <spring:message
																				code="water.doc.mand" />
																	</td>
																</c:if>
																<c:if test="${lookUp.checkkMANDATORY eq 'N'}">
																	<td> <spring:message
																				code="water.doc.opt" />
																	</td>
																</c:if>
																<td><div id="docs_${lk}" class="">
																		<apptags:formField fieldType="7" labelCode=""
																			hasId="true" fieldPath="checkList[${lk.index}]"
																			isMandatory="false" showFileNameHTMLId="true"
																			fileSize="BND_COMMOM_MAX_SIZE"
																			maxFileCount="CHECK_LIST_MAX_COUNT"
																			validnFunction="CHECK_LIST_VALIDATION_EXTENSION_PDF_DOC_XLS"
																			currentCount="${lk.index}" />
																	</div>
																	</td>
															</tr>
														</c:forEach>
													</tbody>
												</table>
											</div>
										</div>
									
                  </div>
                </div>
        </div>
             
              <div class="panel panel-default">
                <div class="panel-heading">
                  <h4 class="panel-title"> <a data-toggle="collapse" class="" data-parent="#accordion_single_collapse" href="#Payment_mode"> Payment </a> </h4>
                </div>
                <div id="Payment_mode" class="panel-collapse collapse in">
                         <div class="panel-body">
                   
								
								           <div class="form-group">
		                                        <label class="control-label col-sm-2"><spring:message text="Payment Mode"/><span class="mand">*</span></label>
			                                       <div class="radio">
														<label class="col-sm-1" id="onlineLabel">
														<form:radiobutton path="offlineDTO.onlineOfflineCheck" value="Y"  disabled="false"  checked="checked" data-rule-required="true"/>
														<spring:message code="onlineoffline.label.onlinePay"/>
														</label>
											        </div>	
										   </div>		
											<div class="form-group margin-top-10">
												<label class="col-sm-2 control-label"> <spring:message
														code="water.field.name.amounttopay" />
												</label>
												<div class="col-sm-4">
													<input type="text" class="form-control"
														value="${command.offlineDTO.amountToShow}"  data-rule-required="true" data-rule-maxlength="8" readonly="readonly" /> <a
														class="fancybox fancybox.ajax text-small text-info"
														href="EstateBooking.html?showChargeDetails">
														<spring:message code="water.field.name.amounttopay" /> <i
														class="fa fa-question-circle "></i>
													</a>
												</div>
											</div>
									
								<div class="form-group">
			                      <div class="col-xs-10 col-xs-push-2">
			                        <label class="checkbox-inline">
			                          <form:checkbox path="accept" data-rule-required="true"></form:checkbox>
			                             <strong> I Accept
			                              <c:choose><c:when test="${not empty command.docName}">
									        <a href="javascript:void(0);" onclick="downloadFile('${command.docName}','EstateBooking.html?Download')">Terms &amp; Conditions</a></c:when>
									      <c:otherwise> <a href="#" >Terms &amp; Conditions</a></c:otherwise>
									      </c:choose>
									   </strong>
									    <span></span>
									   </label>
			                      </div>
			                    </div>
                  </div>
                </div>
              </div>
         </c:if>  
           