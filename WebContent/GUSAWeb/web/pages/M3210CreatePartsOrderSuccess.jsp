
<%@ include file="/Header/TagHeader.jsp"%>
<html>
<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>

<body class="fix-sidebar">
	<script type="text/javascript">
	function printContent()
	{
		$('nav').hide();
		$('div[role="navigation"]').hide();
		$('ul[role="tablist"]').hide();
		$('div.bg-title').hide();
		window.print();
		$('nav').show();
		$('div[role="navigation"]').show();
		$('ul[role="tablist"]').show();
		$('div.bg-title').show();
	}
	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">
		<c:if test="${not empty com_sys_id}">
<c:if test="${is_KA=='Y'}">
      	<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebLeftNav.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
</c:if>
		</c:if>
		<!-- page content -->

		<div id="page-wrapper">
			<div class="container-fluid">
				<p></p>


				<!-- .row -->
				<div class="row">
					<div class="col-md-12">
						<div class="white-box">
							<h2 class="m-t-40 text-danger">
								<c:if test="${not empty isVWLogin}">
								<mtag:message key="WEB.M3342CREATEVWRMA.SELF_MAINTENANCE_REQUEST"/><!--Self Maintenance Request--> 
								</c:if>
								<c:if test="${empty isVWLogin}">
								<mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.PARTS_ORDER"/><!--Parts Order--> 
								</c:if>
								<label class="lead">${m3210CreatePartsOrderForm.rmaId}</label> <mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.IS_CREATED_SUCCESSFULLY"/><!--is created successfully!-->
							</h2>
							<p><mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.GETAC_PROCESS"/><!--Getac Service Team will check your request and process it.--></p>						
							<br>
							<div class="form-group text-right">
								<c:if test="${m3210CreatePartsOrderForm.method!='getEmailContent'}">
									<button onClick="javascript:printContent();" class="btn btn-danger" type="button">
										<span><mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.PRINT"/><!--Print--> <i class="fa fa-print"></i></span>
									</button>
								</c:if>
							</div>

							<h3 class="box-title">
							<c:if test="${not empty isVWLogin}">
								<mtag:message key="WEB.M3342CREATEVWRMA.SELF_MAINTENANCE_REQUEST"/><!--Self Maintenance Request--> 
							</c:if>
							<c:if test="${empty isVWLogin}">
								<mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.PARTS_SUMMARY"/><!--Parts Order Request Summary-->
							</c:if>
							</h3>
							<div class="table-responsive">
								<table class="table table-bordered">
									<thead>
										<tr>
											<th><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.NO"/><!--NO.--></th>
											
											<th><mtag:message key="WEB.M3210CREATEPARTSCART.FOR_SN"/><!--For SN--></th>
											<th><mtag:message key="WEB.M3210CREATEPARTSCART.MODEL"/><!--Model--></th>
											<th><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.PART_DESCRIPTION"/><!--Part Description--></th>
										</tr>
									</thead>

									<c:forEach items="${m3210CreatePartsOrderForm.orderedItemList}" var="item" varStatus="itemStatus">
										<tr class="oddfield">
											<td>${itemStatus.count}</td>
											
											<td>${item.SERIAL_NUMBER}</td>
											<td>${item.MODEL}</td>
											<td>${item.PART_SPEC} ${item.CATEGORY}</td>
										</tr>
									</c:forEach>
								</table>
							</div>
							<c:if test="${not empty com_sys_id}">
							<hr>
							<h3 class="box-title"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS"/><!--Shipping Address--></h3>
							<div class="table-responsive">
								<table class="table table-bordered">
									<tbody>
										<tr>
											<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME"/><!--Contact Name--></td>
											<td>${m3210CreatePartsOrderForm.contactName}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE"/><!--Contact Phone--></td>
											<td>${m3210CreatePartsOrderForm.phone}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL"/><!--Contact Email--></td>
											<td>${m3210CreatePartsOrderForm.email}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME"/><!--Company Name--></td>
											<td>${m3210CreatePartsOrderForm.companyName}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY"/><!--Country--></td>
											<td>${m3210CreatePartsOrderForm.country}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1"/><!--Address1--></td>
											<td>${m3210CreatePartsOrderForm.address1}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2"/><!--Address 2--></td>
											<td>${m3210CreatePartsOrderForm.address2}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY"/><!--City--></td>
											<td>${m3210CreatePartsOrderForm.city}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/><!-- State/Province --></td>
											<td>${m3210CreatePartsOrderForm.stateName}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.POSTAL_CODE"/><!--Postal code--></td>
											<td>${m3210CreatePartsOrderForm.postalcode}</td>
										</tr>
									</tbody>
								</table>
							</div>
							</c:if>
						</div>
					</div>
				</div>
				<!-- /.row -->
			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"><mtag:message key="WEB.M3340CREATERMAADDRESS.COPYRIGHT"/> <!--Copyright--> &copy; <mtag:message key="WEB.M3340CREATERMACONFIRMATION.GETAC_INC"/><!--Getac Inc. All rights reserved.-->. </footer>
		</div>
		<!-- /#page-wrapper -->
	</div>
	<script type="text/javascript">
		('#liOrderParts').addClass('active');
	</script>
</body>
</html>