<%@ page import="com.mitac.struts.MSSAction" %>
<%@ include file="/Header/TagHeader.jsp"%> 
<html>
<head>
<title>M3340 Create RMA</title>  
<link rel="stylesheet" href="http://rma.getac.com/WEB/css/bootstrap.css">

<!-- Optional theme -->
<link rel="stylesheet" href="http://rma.getac.com/WEB/css/bootstrap-theme.css">

<link rel="stylesheet" href="http://rma.getac.com/WEB/css/bootstrap-getac.css"> 

<style type="text/css">
table {
	width: 600px !important;
}
td.labelColumn
{
	white-space: nowrap;
}
.table-bordered {
	border: 1px solid #dd0000;
}

.table-bordered>thead>tr>th, .table-bordered>tbody>tr>th,
.table-bordered>tfoot>tr>th, .table-bordered>thead>tr>td,
.table-bordered>tbody>tr>td, .table-bordered>tfoot>tr>td 
{
	border-width: 0px;
}

.mytext
{
	line-height: 27px;
}

</style>


</head>
<body>
<%
MSSAction.getLang(request, session);
%>
	<div class="container">
		<div>
			<img src="http://rma.getac.com/WEB/images/logos/Getac.png" />
		</div>
		<c:if test="${m3340CreateRMAForm.tpmAddress.COUNTRY!='USA' and m3340CreateRMAForm.tpmAddress.COUNTRY!='CANADA' }">
		<!-- emea mail -->
		<c:if test="${not empty TAG_LANG and TAG_LANG!='en'}">
			<div class="wizard-content" id="divPrint">
				<div class="wizard-pane active" role="tabpanel">
					<div class="form-group">
						<div class="col-md-12">
							<h3 class="box-title m-b-0">
								RMA <label class="lead">${m3340CreateRMAForm.rmaId}</label>
								 <mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.IS_CREATED_SUCCESSFULLY"/>
							</h3>

	                        <c:if test="${m3340CreateRMAForm.shipService=='5' or m3340CreateRMAForm.shipService=='H'}">
	                            <blockquote>
                                    <p><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.REPLACEMENT_STATEMENT"/>
                                    </p>
                                </blockquote>
	                        </c:if>

	                        <c:if test="${m3340CreateRMAForm.shipService!='5' and m3340CreateRMAForm.shipService!='H'}">
							<blockquote>
								<p><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.SHIP_TO" />
									 : ${m3340CreateRMAForm.tpmAddress.COMPANY_NAME}<br>
									<c:if test="${not empty m3340CreateRMAForm.tpmAddress.ADDRL1}">
										<B>${m3340CreateRMAForm.tpmAddress.ADDRL1}</B>
										<BR>
									</c:if>
									<c:if test="${not empty m3340CreateRMAForm.tpmAddress.ADDRL2}">
										<B>${m3340CreateRMAForm.tpmAddress.ADDRL2}</B>
										<BR>
									</c:if>
									<c:if
										test="${not empty m3340CreateRMAForm.tpmAddress.CITY or not empty m3340CreateRMAForm.tpmAddress.POSTCODE or not empty m3340CreateRMAForm.tpmAddress.STATE}">
										<B>${m3340CreateRMAForm.tpmAddress.CITY}&nbsp;${m3340CreateRMAForm.tpmAddress.STATE}&nbsp;&nbsp;${m3340CreateRMAForm.tpmAddress.POSTCODE}</B>
										<BR>
									</c:if>
									<c:if test="${not empty m3340CreateRMAForm.tpmAddress.COUNTRY}">
										<B>${m3340CreateRMAForm.tpmAddress.COUNTRY}</B>
										<BR>
									</c:if>
								</p>
	
							</blockquote>
							</c:if>
							<c:if test="${not empty m3340CreateRMAForm.country}">
							<blockquote>
								<p>
									<mtag:message key="WEB.M3340CREATEPACRMASUCCESS.COLLECT_FROM" />: ${m3340CreateRMAForm.companyName}<br>
									<c:if test="${not empty m3340CreateRMAForm.address1}">
										<B>${m3340CreateRMAForm.address1}</B>
										<BR>
									</c:if>
									<c:if test="${not empty m3340CreateRMAForm.address2}">
										<B>${m3340CreateRMAForm.address2}</B>
										<BR>
									</c:if>
									<c:if
										test="${not empty m3340CreateRMAForm.city or not empty m3340CreateRMAForm.postalcode or not empty m3340CreateRMAForm.stateName}">
										<B>${m3340CreateRMAForm.city}&nbsp;${m3340CreateRMAForm.stateName}&nbsp;&nbsp;${m3340CreateRMAForm.postalcode}</B>
										<BR>
									</c:if>
									
									<B>${m3340CreateRMAForm.country}</B>
									<BR>
								</p>
							</blockquote>
							<br /> <mtag:message key="WEB.M3340CREATEPACRMASUCCESS.DHL/UPS_PICK"/>: &nbsp;&nbsp;<b><font color="blue">${m3340CreateRMAForm.trackingNumber}</font></b>
								<c:if test="${m3340CreateRMAForm.country =='SWITZERLAND' or m3340CreateRMAForm.country =='NORWAY' or (m3340CreateRMAForm.tpmAddress.COUNTRY=='UK' and m3340CreateRMAForm.country!='UK') }">
									<br/><br/>Please download <a style="color:blue;" href="https://rma.getac.com/MSS/jsCommonAction.do?method=printPI&funcId=M7970_PRINT_CAR_PI&rmaLineSysId=${m3340CreateRMAForm.rmaId}">
										<b><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PROFORMA_INVOICE"/></b></a> to process custom. 
								</c:if>
							</c:if>
						</div>
					</div>
				</div>
			</div>
			<br>
			<div class="mytext"><mtag:message key="WEB.M3340CREATEQUOTERESULT.CONTACT"/> ${m3340CreateRMAForm.phone}  <mtag:message key="WEB.M3340CREATEQUOTERESULT.QUESTION"/></div>
			&nbsp;<br>
			<hr>
			&nbsp;<br>
		</c:if>
		
		
		<div class="wizard-content" id="divPrint">
			<div class="wizard-pane active" role="tabpanel">
				<div class="form-group">
					<div class="col-md-12">
						<h3 class="box-title m-b-0">
							RMA <label class="lead">${m3340CreateRMAForm.rmaId}</label> is created successfully!
						</h3>
                        <c:if test="${m3340CreateRMAForm.shipService=='5'  or m3340CreateRMAForm.shipService=='H'}">
                            <blockquote>
                                <p>A Replacement Device will be sent out to you shortly. You will be contacted by Getac if any further action is required.
                                </p>
                            </blockquote>
                        </c:if>

                        <c:if test="${m3340CreateRMAForm.shipService!='5' and  m3340CreateRMAForm.shipService!='H'}">
						<blockquote>
							<p>
								Ship to: ${m3340CreateRMAForm.tpmAddress.COMPANY_NAME}<br>
								<c:if test="${not empty m3340CreateRMAForm.tpmAddress.ADDRL1}">
									<B>${m3340CreateRMAForm.tpmAddress.ADDRL1}</B>
									<BR>
								</c:if>
								<c:if test="${not empty m3340CreateRMAForm.tpmAddress.ADDRL2}">
									<B>${m3340CreateRMAForm.tpmAddress.ADDRL2}</B>
									<BR>
								</c:if>
								<c:if
									test="${not empty m3340CreateRMAForm.tpmAddress.CITY or not empty m3340CreateRMAForm.tpmAddress.POSTCODE or not empty m3340CreateRMAForm.tpmAddress.STATE}">
									<B>${m3340CreateRMAForm.tpmAddress.CITY}&nbsp;${m3340CreateRMAForm.tpmAddress.STATE}&nbsp;&nbsp;${m3340CreateRMAForm.tpmAddress.POSTCODE}</B>
									<BR>
								</c:if>
								<c:if test="${not empty m3340CreateRMAForm.tpmAddress.COUNTRY}">
									<B>${m3340CreateRMAForm.tpmAddress.COUNTRY}</B>
									<BR>
								</c:if>
							</p>

						</blockquote>
						</c:if>
						<c:if test="${not empty m3340CreateRMAForm.country}">
						<blockquote>
							<p>
								Collect from: ${m3340CreateRMAForm.companyName}<br>
								<c:if test="${not empty m3340CreateRMAForm.address1}">
									<B>${m3340CreateRMAForm.address1}</B>
									<BR>
								</c:if>
								<c:if test="${not empty m3340CreateRMAForm.address2}">
									<B>${m3340CreateRMAForm.address2}</B>
									<BR>
								</c:if>
								<c:if
									test="${not empty m3340CreateRMAForm.city or not empty m3340CreateRMAForm.postalcode or not empty m3340CreateRMAForm.stateName}">
									<B>${m3340CreateRMAForm.city}&nbsp;${m3340CreateRMAForm.stateName}&nbsp;&nbsp;${m3340CreateRMAForm.postalcode}</B>
									<BR>
								</c:if>
								
								<B>${m3340CreateRMAForm.country}</B>
								<BR>
							</p>

						</blockquote>
						<br /> The DHL/UPS Tracking Number to pick is: &nbsp;&nbsp;<b><font color="blue">${m3340CreateRMAForm.trackingNumber}</font></b>
							<c:if test="${m3340CreateRMAForm.country =='SWITZERLAND' or m3340CreateRMAForm.country =='NORWAY' or (m3340CreateRMAForm.tpmAddress.COUNTRY=='UK' and m3340CreateRMAForm.country!='UK') }">
								<br/><br/>Please download <a style="color:blue;" href="https://rma.getac.com/MSS/jsCommonAction.do?method=printPI&funcId=M7970_PRINT_CAR_PI&rmaLineSysId=${m3340CreateRMAForm.rmaId}">
									<b>Proforma Invoice</b></a> to process custom. 
							</c:if>
						</c:if>

						  

					</div>
				</div>
			</div>
		</div>
									
		</c:if>									
		<c:if test="${m3340CreateRMAForm.tpmAddress.COUNTRY=='USA' or m3340CreateRMAForm.tpmAddress.COUNTRY=='CANADA' }">
		<div class="mytext">
			Getac Product Service Request<br>
			
			We have received your request for product service. 
			<br /> In order to facilitate shipping, we
			have provided a label for you.
			<br /> You may print the label from the link below or ask a FedEx Office to print from
			the bar code provided.<br>
		</div>
		<div>
			<br>
			<table class="table table-bordered">
				<tr>
					<td class="labelColumn"><b>REPAIR INFORMATION</b></td>
					<td></td>
				</tr>
				<tr>
					<td class="labelColumn">RMA Number:</td>
					<td>${m3340CreateRMAForm.rmaId}</td>
				</tr>
				<tr>
					<td class="labelColumn">Ship to location:</td>
					<td class="mytext">${m3340CreateRMAForm.tpmAddress.COMPANY_NAME}<br> 
						<c:if test="${not empty m3340CreateRMAForm.tpmAddress.ADDRL1}">
							<B>${m3340CreateRMAForm.tpmAddress.ADDRL1}</B>
							<BR>
						</c:if> <c:if test="${not empty m3340CreateRMAForm.tpmAddress.ADDRL2}">
							<B>${m3340CreateRMAForm.tpmAddress.ADDRL2}</B>
							<BR>
						</c:if> <c:if
							test="${not empty m3340CreateRMAForm.tpmAddress.CITY or not empty m3340CreateRMAForm.tpmAddress.POSTCODE or not empty m3340CreateRMAForm.tpmAddress.STATE}">
							<B>${m3340CreateRMAForm.tpmAddress.CITY}&nbsp;${m3340CreateRMAForm.tpmAddress.STATE}&nbsp;&nbsp;${m3340CreateRMAForm.tpmAddress.POSTCODE}</B>
							<BR>
						</c:if> <c:if test="${not empty m3340CreateRMAForm.tpmAddress.COUNTRY}">
							<B>${m3340CreateRMAForm.tpmAddress.COUNTRY}</B>
							<BR>
						</c:if>
					</td>
				</tr>
				<c:if test="${not empty m3340CreateRMAForm.labelFileId}">
					<tr>
						<td class="labelColumn">LINK TO LABEL:</td>
						<td><a href="http://rma.getac.com/MSS/downloadFileAction.do?ID=${m3340CreateRMAForm.labelFileId}">Download Ship Label</a></td>
					</tr>
				</c:if>
				<c:if test="${empty m3340CreateRMAForm.labelFileId}">
					<tr>
						<td class="labelColumn">Ship LABEL:</td>
						<td>Sorry, system is unable to create a ship label for you. Please contact Getac helpdesk at ${m3340CreateRMAForm.phone}  
						 to arrange the shipment. Please refer your RMA Number: <label class="lead">${m3340CreateRMAForm.rmaId}</label>
						</td>
					</tr>
				</c:if>

			</table>

		</div>
		</c:if>
		<br>
		<div class="mytext">Please contact the Getac helpdesk at ${m3340CreateRMAForm.phone}  if you have any questions regarding this
			process.<br/>Thank you.</div>


	</div>

</body>
</html>
