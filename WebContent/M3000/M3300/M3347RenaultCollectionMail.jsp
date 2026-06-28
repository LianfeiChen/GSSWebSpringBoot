<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>RMA Registration</title>
<style type="text/css">
table {
	width: 600px !important;
}

td.labelColumn {
	white-space: nowrap;
}

.table-bordered {
	border: 1px solid #dd0000;
}

.table-bordered>thead>tr>th, .table-bordered>tbody>tr>th,
	.table-bordered>tfoot>tr>th, .table-bordered>thead>tr>td,
	.table-bordered>tbody>tr>td, .table-bordered>tfoot>tr>td {
	border-width: 0px;
}

.mytext {
	line-height: 27px;
}
 
table.MsoListParagraph, p.MsoListParagraph {
	margin-top: 0in;
	margin-right: 0in;
	margin-bottom: 0in;
	margin-left: 24.0pt;
	margin-bottom: .0001pt;
	font-size: 12.0pt;
	font-family: "Calibri", "sans-serif";
}

p.MsoNormal {
	margin-bottom: .0001pt;
	font-size: 12.0pt;
	font-family: "Calibri", "sans-serif";
	margin-left: 0in;
	margin-right: 0in;
	margin-top: 0in;
}

a:link {
	font-family: "Times New Roman", "serif";
	color: blue;
	text-decoration: underline;
	text-underline: single;
}

div{
	font-family: Arial;
	font-size: medium;
}
div.warning{
	color:red;
}
div.label{
	color:blue;
}
</style>


</head>

<BODY>



	<div> &nbsp;&nbsp;<b>Dear Getac Service Provider:</B><BR> <BR> &nbsp;&nbsp;RMA#&nbsp;<B><font
			color="blue">${rmaInfoSQL[0].RMA_LINE_SYS_ID}</font></B>&nbsp;
			<mtag:message key="WEB.Approve.Is" />&nbsp; <B><mtag:message key="WEB.Approve.APPROVED" /></B>. 
			There is extra service for this request, please follow up accordingly:<br>


	</div>
	<BR>
	<div class="warning"><b>Additional activities:</b></div>
	<br>


	<div> &nbsp;&nbsp; <BR>1 . &nbsp;&nbsp;Getac Service Provider needs to collect this device to
		repair.<BR> &nbsp;&nbsp;Please contact and pick up from below information:<BR>
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+<BR>
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>Pick Up Address:</B><BR>
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<BR> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B><B>${pickupInfoSQL[0].COMPANY_NAME}</B></B><BR>
		<c:if test="${not empty pickupInfoSQL[0].CONTACT_FIRNAME}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${pickupInfoSQL[0].CONTACT_FIRNAME}</B>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <BR>
		</c:if> <c:if test="${not empty pickupInfoSQL[0].ADDRL1}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${pickupInfoSQL[0].ADDRL1}</B>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <BR>
		</c:if> <c:if test="${not empty pickupInfoSQL[0].ADDRL2}">
              
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${pickupInfoSQL[0].ADDRL2}</B>
			<BR>
		</c:if> <c:if test="${not empty pickupInfoSQL[0].CITY or not empty pickupInfoSQL[0].POSTCODE or not empty pickupInfoSQL[0].STATE}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${pickupInfoSQL[0].CITY}&nbsp;&nbsp;&nbsp;${pickupInfoSQL[0].STATE}&nbsp;&nbsp;&nbsp;${pickupInfoSQL[0].POSTCODE}</B>
			<BR>
		</c:if> <c:if test="${not empty pickupInfoSQL[0].COUNTRY}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${pickupInfoSQL[0].COUNTRY}</B>
			<BR>
		</c:if> <c:if test="${not empty pickupInfoSQL[0].TELEPHONE}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;
            <B> Tel:${pickupInfoSQL[0].TELEPHONE}&nbsp; /Mobile:&nbsp;${pickupInfoSQL[0].CELL_PHONE} </B>
			<br />
		</c:if>
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+<BR>
		 <br>
	</div>
	<c:if test="${rmaInfoSQL[0].IS_RLOGIC=='Y'}">
		<div> &nbsp;&nbsp;

			<p >
				2<b><span>.<span>&nbsp;&nbsp;&nbsp; </span></span></b><b> <span>If any re-image request during repair
						process, please contact below customer information and get confirmation first.</span></b>
			</p>
			<p class="MsoListParagraph">
				<span><strong>Bosch India</strong></span>
			</p>
			<p class="MsoListParagraph">
				<span> <span>1.<span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </span></span></span> <span>Mr Sooraj Babu<span>&nbsp;
				</span>( First point of contact ) 
				</span>
			</p>
			<p class="MsoListParagraph">
				<span>Mobile No - +91- 9987564777</span>
			</p>
			<p class="MsoListParagraph">
				<span>Email: <a href="mailto:Sooraj.Babu@in.bosch.com"> <span> <span>Sooraj.Babu@in.bosch.com</span></span></a></span>
			</p>
			<p class="MsoListParagraph">
				<span> <span>2.<span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </span></span></span> <span>Mr Rajendran B (
					Escalation Manager ) </span>
			</p>
			<p class="MsoListParagraph">
				<span>Mobile No<span>&nbsp; </span>+91-98868-74316
				</span>
			</p>
			<p class="MsoNormal">
				<span><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </span>Email: <a
					href="mailto:Rajendran.B@in.bosch.com"> <span> <span>Rajendran.B@in.bosch.com</span></span></a></span>
			</p>

		</div>
	</c:if>
	<br>
		<div class="label"><B><mtag:message key="WEB.Approve.RegDetail" />:</B></div><BR> <br>
	
	<table class="MsoListParagraph" style="width: 600px; border-width: 1px; border-style: solid">

		<tr>
			<td width="25%"><div class="label">RMA <mtag:message key="WEB.Approve.Group" />:
			</div></td>
			<td width="25%">${rmaInfoSQL[0].RETURNBY}</td>
			<td width="25%"><div class="label">Getac <mtag:message key="WEB.Approve.Category" />:
			</div></td>
			<td width="25%">${rmaInfoSQL[0].MITAC_CATEGORY}</td>
		</tr>
		<tr>
			<td width="25%"><div class="label">Getac <mtag:message key="WEB.Model" />:
			</div></td>
			<td width="25%">${rmaInfoSQL[0].MITAC_MODEL}</td>
			<td width="25%"><div class="label">Getac <mtag:message key="WEB.PartNumber" />:
			</div></td>
			<td width="25%">${rmaInfoSQL[0].MITAC_PN}</td>
		</tr>
		<tr>
			<td width="25%"><div class="label">Getac <mtag:message key="WEB.Serial_Number" />:
			</div></td>
			<td width="25%" colspan="3">${rmaInfoSQL[0].SERIAL_NUMBER}</td>

		</tr>

		<tr>
			<td width="25%"><div class="label"> <mtag:message key="WEB.CustomerSerailNo" />:
			</div></td>
			<td width="25%">${rmaInfoSQL[0].CUSTOMER_SN}</td>
			<td width="25%"><div class="label"> <mtag:message key="WEB.CustomerReferenceNumber" />:
			</div></td>
			<td width="25%">${rmaInfoSQL[0].CUSTOMER_TRACK_NUM}</td>
		</tr>

		<tr>
			<td width="25%"><div class="label"><mtag:message key="WEB.Symptom" />:</div></td>
			<td colspan="3">${rmaInfoSQL[0].SYMPTOM_DESC}
			</td>
		</tr>
		<tr>
			<td width="25%">&nbsp;</td>
			<td width="25%">&nbsp;</td>
			<td width="25%">&nbsp;</td>
			<td width="25%">&nbsp;</td>
		</tr>
	 



		<tr>
			<td width="25%">&nbsp;</td>
			<td width="25%">&nbsp;</td>
			<td width="25%">&nbsp;</td>
			<td width="25%">&nbsp;</td>
		</tr>
		<tr>
			<td width="25%"><div class="label"><mtag:message key="WEB.WarrantyStatus" />:</div></td>
			<td width="25%">${rmaInfoSQL[0].APPROVEIOW}</td>
			<td width="25%"><div class="label"><mtag:message key="WEB.ReIm" />:</div></td>
			<td width="25%"><c:if test="${rmaInfoSQL[0].RE_IMAGE=='1'}">
					<mtag:message key="WEB.YES" />
				</c:if> <c:if test="${rmaInfoSQL[0].RE_IMAGE=='0'}">
					<mtag:message key="WEB.NO" />
				</c:if></td>
		</tr>
		<tr>
			<td width="25%">&nbsp;</td>
			<td width="25%">&nbsp;</td>
			<td width="25%">&nbsp;</td>
			<td width="25%">&nbsp;</td>
		</tr>

		<tr>
			<td width="25%"><div class="label">After Repaired &nbsp;<mtag:message key="WEB.ReturnAddress" />:
			</div></td>
			<td colspan="3">${rmaInfoSQL[0].SHIP_TO_ADDRESS}</td>
		</tr>

	</table>
</BODY>

</html>
