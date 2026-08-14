
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>


<body class="fix-sidebar">
	<c:set var="isRestOfWorld" value="N"/>
	<c:if test="${org_country!='USA'  and org_country!='CANADA'  and country_group!='EEA'}">
		<c:set var="isRestOfWorld" value="Y"/>
	</c:if>
	<%@ include file="/Header/JQueryValidationHeader.jsp"%>
	<script type="text/javascript">
	function quoteAction(quoteId, actionMethod, rmaId)
	{
		if('${isRestOfWorld}'=='N' || !rmaId){
			$('#quoteId').val(quoteId);
			$('#method').val(actionMethod);
			$('#m6755MyQuotesForm').submit();
		}
		else{
			$('#m6755MyQuotesForm')[0].action="${ctx}/m6750Action";
			$('#sub').val('btnEnterQuotationApproved');
		    //document.forms[0].target="_self";
			$('#strQuotationSysID').val(quoteId);
			$('#strRMALineSysID').val(rmaId);
			$('#m6755MyQuotesForm').submit();			
		}
	}
	</script>
	<style type="text/css">
	button, input[type=button], input[type=reset], input[type=submit]{
		margin-top: 3px;
		margin-bottom: 3px;
	}
	</style>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>

		<!-- Page Content -->
		<div id="page-wrapper">
			<form:form action="${ctx}/m6755MyQuotesAction" id="m6755MyQuotesForm" modelAttribute="m6755MyQuotesForm" method="POST">
				<input type="hidden" name="method" id="method" />
				<input type="hidden" name="sub" id="sub" />
				<input type="hidden" name="strQuotationSysID" id="strQuotationSysID" />
				<input type="hidden" name="strRMALineSysID" id="strRMALineSysID" />
				<form:hidden path="quoteId" id="quoteId" />
			</form:form>
			<!--  My Quotes section -->
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title"><!-- My Account --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!-- Home --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" /></a></li>
							<li class="active"><!-- My Account --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.MY_ACCOUNT" /></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<div class="row">
					<div class="col-md-12">
						<div class="white-box">
							<%@ include file="/GUSAWeb/web/pages/MyAccountInc.jsp"%>
							<label class="lead font_orange"><!-- My Pre-RMA Quotes --><mtag:message key="WEB.M6755MYQUOTES.MY_PRE" /></label><br> <label class="font_orange"> <!-- Review information -->
								<c:if test="${country_group=='EEA'}">
									<mtag:message key="WEB.M6755MYQUOTES.REVIEW_30_DAYS" />
								</c:if>
								<c:if test="${country_group!='EEA'}">
									<mtag:message key="WEB.M6755MYQUOTES.REVIEW_15_DAYS" />
								</c:if>
								<!-- for any Quotes created in the last 15 days. Any quotes created 15 days ago will be closed automatically. --> 
								</label>
								

							<table class="table table-bordered">
								<thead>
									<tr class="active">
										<th><mtag:message key="WEB.M6755MYQUOTES.QUOTE_NO" /><!-- Quote No --> </th>
										<th><!-- Serial Number --><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></th>
										<th><!-- Date Created --><mtag:message key="WEB.M6755MYQUOTES.DATE_CREATED" /></th>
										<th><!-- Created By --><mtag:message key="WEB.M6755MYQUOTES.CREATED_BY" /></th>
										<th><mtag:message key="WEB.M8138MYRMAS.PROBLEM_REPORTED" /><!-- Problem Reported --> </th>
										<th> <mtag:message key="WEB.M3340CREATERRMASHIPMENT.QUOTE_FEE" /><!-- Quote Fee --> </th>
										<th><!-- Action --><mtag:message key="WEB.M1110LISTBRANCH.ACTION" /></th>
									</tr>
								</thead>
								<c:if test="${not empty m6755MyQuotesForm.recentQuoteList}">
									<c:forEach var="quoteItem" items="${m6755MyQuotesForm.recentQuoteList}">
										<tbody>
											<tr>
												<td>${quoteItem.QUOTE_SYS_ID}</td>
												<td>${quoteItem.SN}</td>
												<td><fmt:formatDate type="date" value="${quoteItem.CREATE_DATE}" /></td>
												<td>${quoteItem.CREATE_BY}</td>
												<td>${quoteItem.SYMPTOM}</td>
												<td>${quoteItem.TOTAL_FEE}</td>
												<td><input type="button" name="btnAcceptQuote" value="<mtag:message key="WEB.BUTTON_PAY_THE_QUOTE" />" class="btn btn-danger"
													onclick="quoteAction( '${quoteItem.QUOTE_SYS_ID}', 'acceptQuote');" /> &nbsp; 
													<input type="button" class="btn btn-danger" value='<mtag:message key="WEB.PRINT"/> <mtag:message key="WEB.Quota.Quote"/>'
														onclick="window.open('/MSS/m6215PreRMAQuoteAction.do?method=printListQuote&quoteNo=${quoteItem.QUOTE_SYS_ID}')">&nbsp;
                                                    <input type="button" class="btn btn-danger" value='<mtag:message key="WEB.PRINT"/> <mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PROFORMA_INVOICE"/>'
                                                           onclick="window.open('/MSS/m6220RMAQuoteAction.do?method=printPDFPreRMAPIReport&quotationSysId=${quoteItem.QUOTE_SYS_ID}')"/>&nbsp;&nbsp;

													<input type="button" name="btnDeleteQuote"
													value='<mtag:message key="WEB.BUTTON_CANCEL" />' class="btn btn-danger" onclick="quoteAction( '${quoteItem.QUOTE_SYS_ID}', 'cancelQuote')" /></td>
											</tr>
										</tbody>
									</c:forEach>
								</c:if>
							</table>
							
							<br/>
							<label class="lead font_orange"><!-- My Existing RMA Quotes --><mtag:message key="WEB.M6755MYQUOTES.MY_EXISTING_RMA_QUOTES" /></label><br> 

							<table class="table table-bordered">
								<thead>
									<tr class="active">
										<th><mtag:message key="WEB.M6755MYQUOTES.QUOTE_NO" /><!-- Quote No --></th>
										<th><mtag:message key="WEB.M8138MYRMAS.RMA_NO" /><!-- RMA No --></th>
										<th><!-- Serial Number --><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></th>
										<th><mtag:message key="WEB.M6755MYQUOTES.QUOTE_CREATED" /><!-- Quote Created --></th>
										<th><mtag:message key="WEB.M6755MYQUOTES.QUOTE_REASON" /><!-- Quote Reason --></th>
										<th><mtag:message key="WEB.M8138MYRMAS.PROBLEM_REPORTED" /><!-- Problem Reported --></th>
										<th>  <!--Paid Amount  --><mtag:message key="WEB.M6755CONFIRMQUOTE.PAID_AMOUNT" /></th>
										<th><!-- Actual Problem --><mtag:message key="WEB.M6755APPROVEQUOTESUCCESS.ACTUAL_PROBLEM" /></th>
										<th><mtag:message key="WEB.M3340CREATERRMASHIPMENT.QUOTE_FEE" /><!-- Quote Fee --></th>
										<th><!--Action  --><mtag:message key="WEB.M1110LISTBRANCH.ACTION" /></th>
									</tr>
								</thead>
								<c:if test="${not empty m6755MyQuotesForm.openRMAQuoteList}">
									<c:forEach var="quoteItem" items="${m6755MyQuotesForm.openRMAQuoteList}">
										<tbody>
											<tr>
												<td>${quoteItem.QUOTATION_SYS_ID}</td>
												<td>${quoteItem.RMA_LINE_SYS_ID}</td>
												<td>${quoteItem.SN}</td>
												<td><fmt:formatDate type="date" value="${quoteItem.QUOT_DATE}" /></td>
												<td>${quoteItem.REASON}</td>
												<td>${quoteItem.REPORTED_PROBLEM}</td>
												<td>${quoteItem.PAID_AMOUNT}</td>
												<td>${quoteItem.ACTUAL_SYMPTOM}</td>
												<td>${quoteItem.CURRENCY} ${quoteItem.TOTAL_COST}</td>
												<td><input type="button" name="btnAcceptQuote" value="Enter" class="btn btn-danger"
													onclick="quoteAction( '${quoteItem.QUOTATION_SYS_ID}', 'enterRMAQuote','${quoteItem.RMA_LINE_SYS_ID}')" /> &nbsp; 
												</td>
											</tr>
										</tbody>
									</c:forEach>
								</c:if>
							</table>							
						</div>
					</div>
				</div>
			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"> <!-- Copyright &copy; Getac Inc. All rights reserved. --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liMyAccount').addClass('active');
		$('#liMyQuotesTab').addClass('active tab');
	</script>
</body>
</html>