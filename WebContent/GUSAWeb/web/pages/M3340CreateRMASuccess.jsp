
<%@ include file="/Header/TagHeader.jsp"%>
<html> 
<c:if test="${is_KA=='Y'}">
<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebHead.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
<%@ include file="/GUSAWeb/web/header/WebHead.jsp"%>
</c:if>

<body class="fix-sidebar">
<%@ include file="/Header/JQueryValidationHeader.jsp"%>
<style>
@media print {
	.table > tbody > tr > td, .table > tbody > tr > th, .table > tfoot > tr > td, .table > tfoot > tr > th, .table > thead > tr > td, .table > thead > tr > th {
		padding: 1px 8px;
	}
	.wizard-content, .white-box{
		padding: 1px;
		margin-bottom: 1px;
	}
	.form-horizontal .form-group{
		margin-bottom:1px;
	}
	#page-wrapper{
		padding-bottom: 5px;
	}
	blockquote{
		padding: 1px 10px;
		margin:  1px 0px;
	}
}	
</style>
<script type="text/javascript">
function printContent()
{
	$('nav').hide();
	$('div[role="navigation"]').hide();
	$('ul[role="tablist"]').hide();
	$('div.bg-title').hide();
	$('#divPrintButton').hide();
	$('footer').hide();
	$('tr[id^="trNoPrint"]').hide();	
	window.print();
	$('nav').show();
	$('div[role="navigation"]').show();
	$('ul[role="tablist"]').show();
	$('div.bg-title').show();
	$('#divPrintButton').show();
	$('footer').show();
	$('tr[id^="trNoPrint"]').show();
	
}
</script>
	<!-- Preloader -->
	<div class="preloader">
		<div class="cssload-speeding-wheel"></div>
	</div>
	<div id="wrapper">

<c:if test="${is_KA=='Y'}">
      	<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/kasp_header/kasp_WebLeftNav.jsp"%>
</c:if>
<c:if test="${is_KA!='Y'}">
		<%@ include file="/GUSAWeb/web/header/WebTop.jsp"%>
		<%@ include file="/GUSAWeb/web/header/WebLeftNav.jsp"%>
</c:if>
		<!-- page content -->
		<div id="page-wrapper">
			<div class="container-fluid">
				<div class="row bg-title">
					<div class="col-lg-3 col-md-4 col-sm-4 col-xs-12">
						<h4 class="page-title">
							<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
									<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
							</c:if>
							<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
								<mtag:message key="WEB.TOP.CREATE_UPGRADE" />
							</c:if>
						<%-- ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%></h4>
					</div>
					<div class="col-lg-9 col-sm-8 col-md-8 col-xs-12">
						<ol class="breadcrumb">
							<li><a href="../index.html"><!--Home  --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.HOME" />
</a></li>
							<li class="active">
								<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
										<mtag:message key="WEB.M1801SEARCHSN.CREATE_MRA" />
								</c:if>
								<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
									<mtag:message key="WEB.TOP.CREATE_UPGRADE" />
								</c:if>
							<%-- ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade'} --%></li>
						</ol>
					</div>
					<!-- /.col-lg-12 -->
				</div>
				<!-- .row -->
				<div class="row">
					<div class="col-sm-12">
						<div class="white-box">
							<div id="exampleValidator" class="wizard">
								<%@ include file="/GUSAWeb/web/pages/M3340CreateRMAInc.jsp"%>

								<html:form action="/m3340CreateRMAAction.do" styleId="m3340CreateRMAForm"   styleClass="form-horizontal" method="post"  >								
									<div class="wizard-content" id="divPrint">
									  <div class="wizard-pane active" role="tabpanel">
                                
                                <div class="form-group">
								<div class="col-md-12">
            	<h3 class="box-title m-b-0">
					<%-- ${m3340CreateRMAForm.funcId!='M3341'?'RMA':'Upgrade Request'}  --%>
					<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
						<mtag:message key="WEB.SERVICE_REQUEST" />
					</c:if>
					<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
						<mtag:message key="WEB.UPGRADE_REQUEST" />
					</c:if>
					<label class="lead">${m3340CreateRMAForm.rmaId}</label>  <!--  is created successfully! --><mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.IS_CREATED_SUCCESSFULLY" /><br />
					<c:if test="${m3340CreateRMAForm.specialSerialNumber}">
              			<mtag:message key="WEB.M3340.DOCK.SN.CREATE.SCUUESS.MESSAGE" />
              		</c:if>
				</h3>
              
              <c:if test="${!m3340CreateRMAForm.specialSerialNumber}">
	              <blockquote>
	                  <p><!-- Ship to:  --><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.SHIP_TO" />
	                  ${m3340CreateRMAForm.tpmAddress.COMPANY_NAME}<br> 
							<c:if test="${not empty m3340CreateRMAForm.tpmAddress.ADDRL1}">
								<B>${m3340CreateRMAForm.tpmAddress.ADDRL1}</B><BR>
							</c:if> 
							<c:if test="${not empty m3340CreateRMAForm.tpmAddress.ADDRL2}">
								<B>${m3340CreateRMAForm.tpmAddress.ADDRL2}</B> <BR>
							</c:if> 
							<c:if test="${not empty m3340CreateRMAForm.tpmAddress.CITY or not empty m3340CreateRMAForm.tpmAddress.POSTCODE or not empty m3340CreateRMAForm.tpmAddress.STATE}">
								<B>${m3340CreateRMAForm.tpmAddress.CITY}&nbsp;${m3340CreateRMAForm.tpmAddress.STATE}&nbsp;&nbsp;${m3340CreateRMAForm.tpmAddress.POSTCODE}</B> <BR>
							</c:if> 
							<c:if test="${not empty m3340CreateRMAForm.tpmAddress.COUNTRY}">
								<B>${m3340CreateRMAForm.tpmAddress.COUNTRY}</B> <BR>
							</c:if>
					  </p>
					 <c:if test="${m3340CreateRMAForm.country=='USA' || m3340CreateRMAForm.country=='CANADA'}">
						 <c:if test="${not empty m3340CreateRMAForm.labelFileId}">
						 	<small>
							Tracking Number (click link to download ship label):<br> 
							<a href="/MSS/downloadFileAction.do?ID=${m3340CreateRMAForm.labelFileId}">${m3340CreateRMAForm.trackingNumber}</a> 
							</small>
						</c:if>
						<c:if test="${empty m3340CreateRMAForm.labelFileId }">
							
							<small>
							<mtag:message key="WEB.M3340CREATERRMASHIPMENT.SORRY_SHIP_HELPDESK" />
						 	<!-- Sorry, system is unable to create a ship label for you. Please contact Getac helpdesk at -->
								${gro_service_contact}<mtag:message key="WEB.M3340CREATERRMASHIPMENT.PLEASE_NUMBER" /> <!-- to arrange the shipment. 
								Please refer your RMA Number: --><label class="lead">${m3340CreateRMAForm.rmaId}</label>
							</small>	
						 </c:if>
					 </c:if>
		          </blockquote>
	          </c:if>
	
			<div id="divPrintButton" class="form-group text-right">
				<button onClick="javascript:printContent();" class="btn btn-danger" type="button">
					<span><mtag:message key="WEB.M3210CREATEPARTSORDERSUCCESS.PRINT"/><!--Print--> <i class="fa fa-print"></i></span>
				</button>

			</div>
			<h3 class="box-title text-danger"><!--Step 1: Product Information  --><mtag:message key="WEB.M3340CREATERMACONFIRMATION.STEP1" /></h3>
                <div class="col-lg-12">
            <div class="table-responsive">
				<table class="table">
                <tbody>
                  <tr>
                    <td class="col-lg-4"><!--  Serial Number --><mtag:message key="WEB.M1801SEARCHSN.SERIAL_NUMBER" /></td>
                    <td>${m3340CreateRMAForm.sn}</td>
                  </tr>
                  <tr>
                    <td><!-- Model --><mtag:message key="WEB.M3210CREATEPARTSCART.MODEL" /></td>
                    <td>${m3340CreateRMAForm.model}</td>
                  </tr>
					<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
						<tr>
							<td><!--Manufactures' Part Number  --><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.MANUFACTURES_PART_NUMBER" /></td>
							<td>${m3340CreateRMAForm.pn}</td>
						</tr>
		                  <tr>
		                    <td><!-- Warranty Status --><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WARRANTY_STATUS" /></td>
		                    <td>${m3340CreateRMAForm.warranty}</td>
		                  </tr>						
					</c:if>
					<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
						<tr>
							<td><!-- Upgrade option --><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.UPGRADE_OPTION" /></td>
							<td>${m3340CreateRMAForm.quoteInfo}</td>
						</tr>
					</c:if>
                </tbody>
              </table>            
            </div>
        </div>
        </div>
		<div class="col-md-12">
                <h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPING_INFORMATION" /> <!-- Step 2: Shipping Address Information --> <%-- <mtag:message key="" /> --%></h3>
                <div class="col-lg-12">
            <div class="table-responsive">
               <table class="table">
                <tbody>
                  <tr>
                    <td class="col-lg-4"><!-- Contact Name --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_NAME" /></td>
                    <td>${m3340CreateRMAForm.contactName}</td>
                  </tr>
                  <tr>
                    <td><!-- Contact Phone --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_PHONE" /></td>
                    <td>${m3340CreateRMAForm.phone}</td>
                  </tr>
                  <tr>
                    <td><!--Contact Email  --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.CONTACT_EMAIL" /></td>
                    <td>${m3340CreateRMAForm.email}</td>
                  </tr>
                  <tr>
                    <td><!-- Company Name --><mtag:message key="WEB.M1190GUSAUSERADDRESS.COMPANY_NAME" /></td>
                    <td>${m3340CreateRMAForm.companyName}</td>
                  </tr>
				<tr>
					<td> <!-- Country --><mtag:message key="WEB.M1190GUSAUSERADDRESS.COUNTRY" /></td>
					<td>${m3340CreateRMAForm.country}</td>
				</tr>
				<tr>
					<td> <!-- Address1 --><mtag:message key="WEB.M1190GUSAUSERADDRESS.ADDRESS_1" /></td>
					<td>${m3340CreateRMAForm.address1}</td>
				</tr>
				<tr>
					<td> <!-- Address2 --><mtag:message key="WEB.M1110ADDMODIFYBRANCH.ADDRESS_2" /></td>
					<td>${m3340CreateRMAForm.address2}</td>
				</tr>
				<tr>
					<td> <!-- City --><mtag:message key="WEB.M1190GUSAUSERADDRESS.CITY" /></td>
					<td>${m3340CreateRMAForm.city}</td>
				</tr>
				<tr>
					<td> <!-- State/Province --><mtag:message key="WEB.M1190GUSAUSERADDRESS.STATE/PROVINCE" /></td>
					<td> ${m3340CreateRMAForm.stateName}</td>
				</tr>
				<tr>
					<td><!-- Postal code --><mtag:message key="WEB.M3210CREATEPARTSORDERCONFIRMATION.POSTAL_CODE" /></td>
					<td>${m3340CreateRMAForm.postalcode}</td>
				</tr>                  
                
                </tbody>
              </table>
            </div>
        </div>
        </div>
          <div class="col-md-12">
                <h3 class="box-title text-danger"><!-- Step 3: Issue Report --><mtag:message key="WEB.M3340CREATERRMASHIPMENT.ISSUE_REPORT" /></h3>
                <div class="col-lg-12">
            <div class="table-responsive">
              <table class="table">
                <tbody>
					<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
	                  <tr>
	                    <td class="col-lg-4"><!-- Problem description --><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PROBLEM_DESCRIPTION" /></td>
	                    <td>${m3340CreateRMAForm.problemDescription}</td>
	                  </tr>
						<tr>
							<td><mtag:message key="WEB.M3340CREATERRMAPROBLEM.ACCESORIES_FOR_REPAIR" /><!-- Accesories Shipping with Device for Repair --></td>
							<td><c:if test="${not empty m3340CreateRMAForm.accList}">
									<c:forEach items="${m3340CreateRMAForm.accList}" var="item" varStatus="itemIndex">
										<label class="checkbox-inline"> <html:multibox property="accItem" disabled="true"
												value="${item.value}" />${item.label}
										</label>
									</c:forEach>
								</c:if>
							</td>
						</tr>
					</c:if>
					 
                  <tr>
                    <td><!-- Notes Entered --><mtag:message key="WEB.M3340CREATERMACONFIRMATION.NOTES_ENTERED" /></td>
                    <td>${m3340CreateRMAForm.problemNotes}</td>
                  </tr>
                  <tr id="trNoPrint1">
                    <td><!--Windows Username  --><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WINDOWS_USERNAME" /></td>
                    <td>${m3340CreateRMAForm.windowsUsername}</td>
                  </tr>
                  <tr id="trNoPrint2">
                    <td><!-- Windows Password --><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.WINDOWS_PASSWORD" /></td>
                    <td>${m3340CreateRMAForm.windowsPassword}</td>
                  </tr>
                </tbody>
              </table>
            </div>
        </div>
        </div>
          <div class="col-md-12">
                <h3 class="box-title text-danger"><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPMENT_FEE" /><!-- Step 4: Shipment Info &amp; Fee --></h3>
                <div class="col-lg-12">
            <div class="table-responsive">
              <table class="table">
                <tbody>
                  <tr>
                    <td class="col-lg-4"><!-- Shipment Service --><mtag:message key="WEB.M3340CREATERRMASHIPMENT.SHIPPMENT_SERVICE" /></td>
                    <td>${m3340CreateRMAForm.shipServiceInfo}</td>
                  </tr>
                   <c:if test="${not empty m3340CreateRMAForm.quoteInfo}">
					<tr>
						<td> 
							<c:if test="${m3340CreateRMAForm.funcId!='M3341'}">
								<mtag:message key="WEB.SERVICE_REQUEST" />
							</c:if>
							<c:if test="${m3340CreateRMAForm.funcId=='M3341'}">
								<mtag:message key="WEB.WEBTOP.UPGRADE" />
							</c:if>
						<%-- ${m3340CreateRMAForm.funcId!='M3341'?'OOW':'Upgrade'} --%> <mtag:message key="WEB.M3340CREATERRMASHIPMENT.QUOTE_FEE" /><!-- Quote Fee --></td>
						<td> ${m3340CreateRMAForm.quoteInfo}</td>
					</tr>
					</c:if>
		          <c:if test="${not empty m3340CreateRMAForm.totalFee}">
					  <c:if test="${not empty m3340CreateRMAForm.vatFee}">
						<tr>
							<td> <mtag:message key="WEB.VAT" /> </td>
							<td> ${m3340CreateRMAForm.vatFee}</td>
						</tr>
					  </c:if>					
	        			<tr>
						<td><label class="lead"><!-- Total Fee --><mtag:message key="WEB.M3340CREATERRMASHIPMENT.TOTAL_FEE" />:</label></td>
						<td><label class="lead">${m3340CreateRMAForm.totalFee}</label></td>
					</tr>
				</c:if>
                </tbody>
              </table>
            </div>
        </div>
        </div>
            </div>
          </div>
                             
									</div>
									<html:hidden property="funcId" styleId="funcId" />
									<html:hidden property="method" styleId="method" value="layoutProduct" />
									<html:hidden property="formEncode" styleId="formEncode" value=""/>
								</html:form>
							</div>

						</div>
					</div>
				</div>
				<!-- /.row -->

			</div>
			<!-- /.container-fluid -->
			<footer class="footer text-center"> <!--Copyright &copy; Getac Inc. All rights reserved.  --><mtag:message key="WEB.CONTACT-APAC.COPRIGHT_RESERVED" /></footer>
		</div>
	</div>
	<script type="text/javascript">
		$('#liCreate${m3340CreateRMAForm.funcId!="M3341"?"RMA":"Upgrade"}').addClass('active');
		$('#liEnterSNTab').addClass('done');
		$('#liProblemTab').addClass('done');
		$('#liAddressTab').addClass('done');
		$('#liShipTab').addClass('done');
		$('#liConfirmTab').addClass('done');
		$('#liPrintTab').addClass('current');
	</script>
</body>
</html>