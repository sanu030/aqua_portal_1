<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>
 <%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
 <%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
 <script type="text/javascript" src="js/mainet/validation.js"></script>
 <link href="assets/libs/jquery-datatables/css/dataTables.bootstrap.css"
	rel="stylesheet" type="text/css" />
 
 <script>
 $('#billRecipt').DataTable({
		"oLanguage": { "sSearch": "" } ,
		"aLengthMenu": [ [5, 10, 15, -1], [5, 10, 15, "All"] ],
	    "iDisplayLength" : 5, 
	    "bInfo" : true,
	    "lengthChange": true,
	    "bPaginate": true,
	    "bFilter": true
}); 
 
 </script>
 
 <style>
 .blink_me {
  animation: blinker 1s linear infinite;
}

@keyframes blinker {  
  50% { opacity: 0; }
}
</style>
 
<!-- Start Content here --> 

		<c:if test="${(command.billMasterList ne null) and (not empty command.billMasterList)}">
		 
		 <form:form action="WaterBillPayment.html" method="post" class="form-horizontal" name="WaterBillPaymentList" id="WaterBillPaymentList">
		 
		 <div class="" id="billDetailId">
		 <c:set var="d" value="0" scope="page" />
		 <table class="table table-bordered table-striped" id="billRecipt">
		 
	
		 <thead>
				<tr>
				 <th>Sr.No</th>
				 <th>CCN Number</th>
				 <th>Name</th>
				 <th>Bill Number</th>
				 <th>Bill Date</th>
				 <th>Dishonored Flag</th>
				 <th>Amount</th>
				  <%-- <c:if test="${command.bmEntryFlag ne 'Y'}"> --%>
				  <c:if test="${command.fifo eq 'N'}">
				  <c:choose>
					     <c:when test="${command.fifo eq 'N'}">
					      <!--  <th>Ccn Type</th> -->	
					       <th>Select</th>	
					       <th>Exclude interest?</th> 
					       </c:when>
					      <%--  <c:otherwise>
					       <th>Select</th>	
					       <th>Exclude interest?</th>       
					       </c:otherwise> --%>
				 </c:choose> 
				</c:if> 
				</tr>
				</thead>
				<tbody>
				 <c:forEach items="${command.billMasterList}" var="data" 
								varStatus="status">  
					<tr class="billDetail">
					<td>${status.index+1}</td>
					<td> <form:input path="billMasterList[${status.index}].CcnNum" name="" class="${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''} form-control"   value="" readonly="true" data-rule-required="true"/></td>
					<td> <form:input path="billMasterList[${status.index}].csName" name="" class="${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''} form-control"   value="" readonly="true" data-rule-required="true"/></td>
					<td> <form:input path="billMasterList[${status.index}].bmNo" name="" id="bmNo${status.index}" class="${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''} form-control"   value="" readonly="true" data-rule-required="true"/></td>
					<td> <form:input path="billMasterList[${status.index}].bmBilldt" name="" class="form-control ${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''}"   value="" readonly="true" data-rule-required="true"/></td>
					<td> <form:input path="billMasterList[${status.index}].bmbillPrint" name="" class="form-control ${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''}"   value="" readonly="true" data-rule-required="true"/></td>
					<td> <form:input path="billMasterList[${status.index}].bmTotalOutstandingView" id="totalOutstandingAmount${data.bmIdno}" name="" class="form-control ${command.billMasterList[status.index].bmbillPrint eq 'Y' ? 'text-bold' :''} totalOutstandingAmount"   value="" readonly="true" data-rule-required="true"/></td>
				 <%-- <c:if test="${command.bmEntryFlag ne 'Y'}"> --%>
				 <c:if test="${command.fifo eq 'N'}">
					 <c:choose>
					     <c:when test="${command.fifo eq 'N'}">
					      <%--  <td> <form:input path="" name="" class="form-control" id="billId"  value="PRIVATE" readonly="true" data-rule-required="true"/></td>
					      <form:hidden  id="billCheck${data.bmIdno}"   value="N"  path="billMasterList[${status.index}].excludeInterestPay"/> --%>
					       <td class="text-center">&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<form:checkbox id="billCheck${data.bmIdno}" name=""  onClick="payAmountFunction('${data.bmIdno}')" value="Y" class="billCheck selectedBillPay${status.index} pull-left"  path="billMasterList[${status.index}].bmEntryFlag"/></td>
					      <td> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<form:checkbox id="interestCheck${data.bmIdno}" name=""  onClick="payAmountFunction('${data.bmIdno}')" value="Y" class="exclInt interestExcludePay${status.index} pull-left" path="billMasterList[${status.index}].excludeInterestPay"/></td>
					       <form:hidden path="" id="interestAmount${status.index}" value="${command.billMasterList[status.index].bmTotalBalAmount}" class="intAmt"/>
					       </c:when>
					       
					     <%--   <c:otherwise>
					       <td class="text-center">&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<form:checkbox id="billCheck${data.bmIdno}" name=""  onClick="payAmountFunction('${data.bmIdno}')" value="Y" class="billCheck selectedBillPay${status.index} pull-left"  path="billMasterList[${status.index}].bmEntryFlag"/></td>
					      <td> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<form:checkbox id="interestCheck${data.bmIdno}" name=""  onClick="payAmountFunction('${data.bmIdno}')" value="Y" class="exclInt interestExcludePay${status.index} pull-left" path="billMasterList[${status.index}].excludeInterestPay"/></td>
					       <form:hidden path="" id="interestAmount${status.index}" value="${command.billMasterList[status.index].bmTotalBalAmount}" class="intAmt"/>
					       </c:otherwise> --%>
					   </c:choose> 
					 </c:if> 
					</tr>			
				</c:forEach>
				</tbody>
				   
		 </table>
		 <div class="clear"></div>
		 <c:if test="${command.isAbhayYojnaActive() eq true  && command.abhayYojnaExemtedAmount gt 0}">	 
		    <p class="text-center text-red"><spring:message code="water.bill.pay.benefit"/><span class="text-blue-2 blink_me"><spring:message code="water.bill.pay.abhay.title"/></span><br>
		     <spring:message code="water.bill.pay.payOnly"/> ${command.abhayYojnaPaidAmount} <spring:message code="water.bill.pay.get"/> ${command.abhayYojnaExemtedAmount} <spring:message code="water.bill.pay.waived"/></p>
		 </c:if>
		 
		 <table class="table table-bordered table-striped" >
		 <tr>
		 </tr>
		 <tr>
		 </tr>
		<c:if test="${command.isAbhayYojnaActive() eq true  && command.abhayYojnaExemtedAmount gt 0}">
		  <tr> 		  
            <th colspan="11" class="text-center padding-top-10"><spring:message code="water.bill.pay.totalBill"/></th>           
			<td>${command.getAbhayYojnaPaidAmount()}</td>
		</tr>
		<tr>
			<th colspan="11" class="text-center padding-top-10"><spring:message code="water.bill.pay.interest"/></th>
			 <td>${command.getAbhayYojnaExemtedAmount()}</td>
		</tr>   
		 </c:if>	 
	     <tr> 
            <th colspan="11" class="text-center padding-top-10"><spring:message code="water.bill.pay.total"/></th>
            <fmt:formatNumber type="number" value="${command.totalPaidAmount}" groupingUsed="false" maxFractionDigits="0" minFractionDigits="0" var="amount"/>
		<td><form:input name="" class="form-control" type="text" value="${amount}" readonly="true" id="totalOutstanding" path=""/></td>
		</tr>
	 
		<tr>
			<th colspan="11" class="text-center padding-top-10"><spring:message code="water.bill.pay.PayAmount"/></th>
			<td><form:input name="" class="form-control hasNumber" maxlength="10" type="text" value=""  id="payAmount" path="payAmount"/></td>
			 
		</tr>   
		 </table>
		<div class="panel-group accordion-toggle" id="accordion_single_collapse"> 
		<jsp:include  page="/jsp/payment/onlineOfflinePay.jsp"><jsp:param name="onlineOnly" value="T" /></jsp:include>
		</div>
			<div>
				<p class="text-left text-red">Disclaimer:</p>
			</div>
			<div>
				<form:checkbox path="" id="undertaking" value="Y"
					cssClass="pull-left margin-top-1" />
				<p class="text-left text-red" style="margin-left: 8px;">
					<spring:message code=""
						text="* I understand and agree to the following:" />
					<br>
					<spring:message code=""
						text="1. In the event of an online transaction, where the receipt is not
					generated despite the transaction being successful, the receipt
					will be made available within 48 hours. If it is still unavailable
					after 48 hours, I will contact the respective department for the
					support." />
					<br>
					<spring:message code=""
						text="2. In the event of an online transaction, where the
					receipt is not generated after 48 hours ,despite the transaction
					being shown as successful ,in such cases, I will verify if my
					account/amount had been refunded by payment gateway service
					providers/bank before attempting the transaction again." />
				</p>
			</div>


			<div class="text-center padding-top-10">
           <button type="button" class="btn btn-success"  onclick="saveData(this)">Submit</button>
          <button type="button" class="btn btn-danger" onclick="window.location.href='WaterBillPayment.html'">Back</button>
        </div>
		 </div>
		    </form:form>  
		 </c:if>
		
  