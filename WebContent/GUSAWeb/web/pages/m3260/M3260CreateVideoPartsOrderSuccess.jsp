
<%@ include file="/Header/TagHeader.jsp"%>
<html>

<%@ include file="/Video/header/WebHead.jsp"%>


<body class="fix-sidebar">
	<script type="text/javascript">

	</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">
		<%@ include file="/Video/header/WebTop.jsp"%>
		<%@ include file="/Video/header/WebLeftNav.jsp"%>
		<!-- page content -->

		<div id="page-wrapper">
			<div class="container-fluid">
				<p></p>


				<!-- .row -->
				<div class="row">
					<div class="col-md-12">
						<div class="white-box">
							<h2 class="m-t-40 text-danger">
								Parts Order
								<label class="lead">${m3260CreateVideoPartsOrderForm.rmaId}</label>
								is created successfully!
								<c:if test="${not empty supplySiteName}">The supply site is <u>${supplySiteName}</u></c:if>
							</h2>
							<br>


							<h3 class="box-title">

								<mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.PARTS_SUMMARY"/><!--Parts Order Request Summary-->
							</h3>
							<div class="table-responsive">
								<table class="table table-bordered">

									<thead>
									<tr >
										<td>NO.</td>
										<td>PN</td>
										<td>Category</td>
										<td>QTY</td>
									</tr>
									</thead>

									<c:forEach items="${m3260CreateVideoPartsOrderForm.videoPartsOrderList}" var="item" varStatus="itemStatus">
										<tr class="oddfield">
											<td>${itemStatus.count}</td>
											<td>${item.PN}</td>
											<td>${item.CATEGORY}</td>
											<td>${item.QTY}</td>
										</tr>
									</c:forEach>
								</table>
							</div>
							<hr>
							<h3 class="box-title"><mtag:message key="WEB.M3210CREATEPARTSORDERADDRESS.SHIPPING_ADDRESS"/><!--Shipping Address--></h3>
							<div class="table-responsive">
								<table class="table table-bordered">
									<tbody>
										<tr>
											<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME"/><!--Contact Name--></td>
											<td>${m3260CreateVideoPartsOrderForm.contactName}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE"/><!--Contact Phone--></td>
											<td>${m3260CreateVideoPartsOrderForm.phone}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL"/><!--Contact Email--></td>
											<td>${m3260CreateVideoPartsOrderForm.email}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME"/><!--Company Name--></td>
											<td>${m3260CreateVideoPartsOrderForm.companyName}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY"/><!--Country--></td>
											<td>${m3260CreateVideoPartsOrderForm.country}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1"/><!--Address1--></td>
											<td>${m3260CreateVideoPartsOrderForm.address1}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2"/><!--Address 2--></td>
											<td>${m3260CreateVideoPartsOrderForm.address2}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY"/><!--City--></td>
											<td>${m3260CreateVideoPartsOrderForm.city}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M1110ADDMODIFYBRANCH.STATE/PROVINCE"/><!-- State/Province --></td>
											<td>${m3260CreateVideoPartsOrderForm.state}</td>
										</tr>
										<tr>
											<td><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.POSTAL_CODE"/><!--Postal code--></td>
											<td>${m3260CreateVideoPartsOrderForm.postalcode}</td>
										</tr>
									</tbody>
								</table>
							</div>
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