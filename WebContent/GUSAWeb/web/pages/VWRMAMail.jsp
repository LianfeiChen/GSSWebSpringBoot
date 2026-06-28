<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>RMA Registration</title>

<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<%@ page import="com.mitac.db.DBBean"%>
<%@ page import="com.mitac.utils.NullTranslator"%>
<%@ page import="MSS.Query.M3300.getRMAInfoBean"%>
<%@ page import="java.util.*"%>



<%
	String rmaLineId = NullTranslator.avoidNull(request.getParameter("RMA_LINE_SYS_ID"));
	String sLang = "en";
	DBBean db = DBBean.createInstance();
	db.getConnection();

	getRMAInfoBean gri = new getRMAInfoBean();
	gri.setRmaBatchSysId(rmaLineId);
	Hashtable<String, Object>[] rma_info = gri.getRMAInfoUtil(db, "dd-MON-yyyy", sLang);
	if (null == rma_info) {
		db.closeConnection();
		return;
	}
	request.setAttribute("rmaInfo", rma_info[0]);
 
	//get shipto address
	String shipAddrId = NullTranslator.avoidNull(rma_info[0].get("SHIPTO_SYS_ID"));
	Map<String,Object> addrInfo=gri.getAddressByAddrID(db, shipAddrId);
	request.setAttribute("shipAddress", addrInfo);
	//get pickup address
	shipAddrId = NullTranslator.avoidNull(rma_info[0].get("PICKUP_ADDRESS_ID"));
	if(!shipAddrId.isEmpty()){
		addrInfo=gri.getAddressByAddrID(db, shipAddrId);
		request.setAttribute("pickupAddress", addrInfo);
	}
	//get accessory list
	Hashtable<String, Object>[] itemList = gri.getItemHash(rma_info[0].get("RMA_LINE_SYS_ID").toString(), db, sLang);
	if (itemList != null){
		String accStr="";		
		for(Map<String,Object> accItem:itemList){
			accStr+=","+accItem.get("PART");
		}
		request.setAttribute("accList", accStr);
	}
	
	//get TPM Name
	Map<String,Object> tpmInfo=gri.getTPMInfo(db,(String)rma_info[0].get("DEPOT_SYS_ID"));
	if(tpmInfo!=null)
		rma_info[0].put("TPM_NAME",tpmInfo.get("ORG_ENG_NAME"));
	
	db.closeConnection();
 
%>
<style>
body {
	margin: 2px;
	padding: 2px;
}

span {
	display: inline-block;
}

span.underLine {
	text-decoration: underline;
}

li {
	list-style: disc;
	padding-top: 10px;
}

div, ul {
	padding: 10px 0px 10px 40px;
}
</style>


<style type="text/css">
table {
	width: 600px !important;
}

td.labelColumn {
	white-space: nowrap;
	vertical-align: bottom;
	font-weight: bold;
}

.table-bordered {
	border: 1px solid #cc0000;
}

.table-bordered>thead>tr>th, .table-bordered>tbody>tr>th,
	.table-bordered>tfoot>tr>th, .table-bordered>thead>tr>td,
	.table-bordered>tbody>tr>td, .table-bordered>tfoot>tr>td {
	border-bottom: 1px solid #cc0000;
	padding: 5px;
}

.mytext {
	line-height: 27px;
}

body {
	margin: 2px;
	padding: 2px;
}
</style>



</head>


<BODY>
	<div>
		<div></div>
		<div class="mytext">
			<strong>VW RMA ${rmaInfo.RMA_LINE_SYS_ID} is created! </strong>
		</div>
		<div>
			<br>
			<table class=" table-bordered">
				<tr>
					<td class="labelColumn" colspan="2"><b>REPAIR INFORMATION</b></td>
				</tr>
				<tr>
					<td class="labelColumn">RMA Number:</td>
					<td>${rmaInfo.RMA_LINE_SYS_ID}</td>
				</tr>
				<tr>
					<td class="labelColumn">Customer</td>
					<td class="mytext">${rmaInfo.ORG_ENG_NAME}</td>
				</tr>



				<tr>
					<td class="labelColumn">Country</td>
					<td class="mytext">${rmaInfo.COUNTRYNAME}</td>
				</tr>



				<tr>
					<td class="labelColumn">Model</td>
					<td class="mytext">${rmaInfo.MITAC_MODEL}</td>
				</tr>



				<tr>
					<td class="labelColumn">SN</td>
					<td class="mytext">${rmaInfo.SERIAL_NUMBER}</td>
				</tr>



				<tr>
					<td class="labelColumn">Repair Center</td>
					<td class="mytext">${rmaInfo.TPM_NAME}<BR>

					</td>
				</tr>



				<tr>
					<td class="labelColumn">Re-Image</td>
					<td class="mytext">${rmaInfo.RE_IMAGE=='1'?'Yes':'No'}</td>
				</tr>



				<tr>
					<td class="labelColumn">Warranty</td>
					<td class="mytext">${rmaInfo.APPROVEIOW}</td>
				</tr>



				<!-- tr>
					<td class="labelColumn">Accessories</td>
					<td class="mytext">${accList}</td>
				</tr -->



				<tr>
					<td class="labelColumn">SYMPTOM</td>
					<td class="mytext">${rmaInfo.SYMPTOM_CODE} - ${rmaInfo.SYMPTOM_CODE_1} <br>${rmaInfo.SYMPTOM_DESC}
					</td>
				</tr>
				<c:if test="${not empty pickupAddress}">
				<tr>
					<td class="labelColumn">PICKUP ADDRESS</td>
					<td class="mytext">Attn: ${pickupAddress.CONTACT_FIRNAME}<br>
						Tel:  ${pickupAddress.TELEPHONE}<br>
						Mail: ${pickupAddress.E_MAIL}<br>
						<c:if test="${not empty pickupAddress.COMPANY_NAME}">${pickupAddress.COMPANY_NAME}<br></c:if>
						<c:if test="${not empty pickupAddress.ADDRL1}">${pickupAddress.ADDRL1}<br></c:if>
						<c:if test="${not empty pickupAddress.ADDRL2}">${pickupAddress.ADDRL2}<br></c:if>
						<c:if test="${not empty pickupAddress.CITY}">${pickupAddress.CITY}<br></c:if>
						<c:if test="${not empty pickupAddress.STATE}">${pickupAddress.STATE}, </c:if><c:if test="${not empty pickupAddress.POSTCODE}">${pickupAddress.POSTCODE}<br></c:if>
						<c:if test="${not empty pickupAddress.COUNTRY}">${pickupAddress.COUNTRY}<br></c:if>
					</td>
				</tr>
				</c:if>
				<tr>
					<td class="labelColumn">SHIP TO ADDRESS</td>
					<td class="mytext">Attn: ${shipAddress.CONTACT_FIRNAME}<br>
						Tel: ${shipAddress.TELEPHONE}<br>
						Mail:${shipAddress.E_MAIL}<br>
						<c:if test="${not empty shipAddress.COMPANY_NAME}">${shipAddress.COMPANY_NAME}<br></c:if>
						<c:if test="${not empty shipAddress.ADDRL1}">${shipAddress.ADDRL1}<br></c:if>
						<c:if test="${not empty shipAddress.ADDRL2}">${shipAddress.ADDRL2}<br></c:if>
						<c:if test="${not empty shipAddress.CITY}">${shipAddress.CITY}<br></c:if>
						<c:if test="${not empty shipAddress.STATE}">${shipAddress.STATE}, </c:if><c:if test="${not empty shipAddress.POSTCODE}">${shipAddress.POSTCODE}<br></c:if>
						<c:if test="${not empty shipAddress.COUNTRY}">${shipAddress.COUNTRY}<br></c:if>
					</td>
				</tr>

			</table>

		</div>
		<br>




	</div>

</BODY>

</html>
