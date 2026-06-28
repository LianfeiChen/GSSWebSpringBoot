<%@ page contentType="text/html; charset=UTF-8"%>
<%@taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<%@ page import="com.mitac.utils.NullTranslator"%>
<%@ page import="MSS.Query.M3300.getRMAInfoBean"%>
<%@ page import="java.util.*"%>
<%@ page import="com.mitac.db.DBBean"%>
<%@ page import="com.mitac.struts.MSSAction" %>

<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<%@ include file="/Header.jsp"%>

<title>Customer Information</title>
</head>
<body>
	<%
		//get rma id 
		DBBean db = DBBean.createInstance();
		db.getConnection();
		String szRMABatchID = NullTranslator.avoidNull(request.getParameter("rma_batch_sys_id"));
		getRMAInfoBean gri = new getRMAInfoBean();
		gri.setRmaBatchSysId(szRMABatchID);

		String lang = MSSAction.getLang(request, session);
		//for select box language: check whether lang is cn or tw or en, if not, default is en.
		String sLang = MSSAction.getSelectBoxLang(lang);
		Hashtable<String, Object>[] rma_info = gri.getM3343ApproveInfoByLang(db, sLang);
		if(null!=rma_info)
			request.setAttribute("rmaInfo", rma_info[0]);

		String translatedCountry = "";
		if (rma_info != null)
		{
			String sqlCountry = "select mss_util.translate_category('" + rma_info[0].get("COUNTRY").toString() + "','AREA','" + sLang + "') country from dual";
			List<Hashtable<String, Object>> hashCountry = db.getQuery(sqlCountry, null);
			if (null != hashCountry)
				translatedCountry = hashCountry.get(0).get("COUNTRY").toString();
			else
				translatedCountry = rma_info[0].get("COUNTRY").toString();
		}
		db.closeConnection();
	%>
	<div style="text-align: right">
		<img src="/MSS/images/print.gif" onClick="window.print();">
	</div>

	<c:if test="${not empty rmaInfo}">
		<br>
		<table style="border: 0px; border-spacing: 0px; width: 600px; margin-right: auto; margin-left: auto;">
			<caption>
				<font size=+2><b><mtag:message key="WEB.M3343Approve.RMA" /> <%=szRMABatchID%> <mtag:message key="WEB.ApproveForm" /></b></font>
			</caption>
			<tbody>
				<tr>
					<td align="left" height="23" width=50%><b> <mtag:message key="WEB.CustomerReferenceNumber" />:
					</b><%=rma_info[0].get("CUSTOMER_TRACK_NUM")%></td>
					<td align="right"><b><mtag:message key="WEB.ApplyDate" />:</b><%=rma_info[0].get("APPLYDATE")%></td>
				</tr>
			</tbody>
		</table>
		<br>
		<table style="border-spacing: 0px; width: 700px; margin-right: auto; margin-left: auto;" border="1">
			<tbody>
				<tr align="left" bgColor="#e4e4e4">
					<td align="left" width="772"><b>&nbsp;<mtag:message key="WEB.CustomerInformation" />:
					</b></td>
				</tr>
				<tr>
					<td><b><mtag:message key="WEB.CustomerName" /></b>:<%=rma_info[0].get("ORG_ENG_NAME")%><br> <b><mtag:message key="WEB.ContactPerson" /> </b>:<%=rma_info[0].get("CONTACT_FIRNAME")%> <%=rma_info[0].get("CONTACT_SURNAME")%><br>
						<b><mtag:message key="WEB.Tel" /></b>:<%=rma_info[0].get("TELEPHONE")%><br> <b> <mtag:message key="WEB.ShiptoAddress" /></b>:<br> 
						<c:if test="${not empty rmaInfo.ADDRL1}">${rmaInfo.ADDRL1}<br/></c:if>
						<c:if test="${not empty rmaInfo.ADDRL2}">${rmaInfo.ADDRL2}<br/></c:if>
						<c:if test="${not empty rmaInfo.CITY}">${rmaInfo.CITY}<br/></c:if>
						<c:if test="${not empty rmaInfo.COUNTY}">${rmaInfo.COUNTY}<br/></c:if>
						<c:if test="${not empty rmaInfo.POSTCODE}">${rmaInfo.POSTCODE}<br/></c:if>
						<c:if test="${not empty rmaInfo.COUNTRY}">${rmaInfo.COUNTRY}<br/></c:if>
					</td>
				</tr>
			</tbody>
		</table>
		<br>
		<table id="RMADetails" style="border-spacing: 0px; width: 700px; margin-right: auto; margin-left: auto;" border="1">
			<tbody>
				<tr bgColor="#e4e4e4">
					<td align="left" width="768" colSpan="4" height="19"><b><mtag:message key="WEB.ReturnMaterialDetail" /> :</b></td>
				</tr>

				<tr>
				 
					<td align="left" height="18" colspan="4">
						<p>
							<b>Getac <mtag:message key="WEB.ProductInformation" />:&nbsp;
							</b>
						</p>
					</td>
				</tr>
				<tr>
					 
					<td align="right" width="170" height="23"><b>Getac <mtag:message key="WEB.Category" />:
					</b></td>
					<td align="left" height="23" width="236">${rmaInfo.GETAC_CATEGORY}</td>
				</tr>
				<tr>
					 
					<td align="right" width="170" height="23"><b>Getac <mtag:message key="WEB.Model" />:
					</b></td>
					<td align="left" height="23" width="236">${rmaInfo.MITACMODEL}</td>
				</tr>
				<tr>
					<td align="right" width="170" height="23"><b>Getac <mtag:message key="WEB.SN" />:
					</b></td>
					<td align="left" height="23" width="236">${rmaInfo.SERIAL_NUMBER}</td>
				</tr>
				<tr>
					 
					<td align="right" width="170" height="23"><b>Getac <mtag:message key="WEB.PartNumber" />:
					</b></td>
					<td align="left" height="23" width="236">${rmaInfo.MITACPN}</td>
				</tr>
			</tbody>
		</table>
		<br>
		<table id="RMADetails" style="border-spacing: 0px; width: 700px; margin-right: auto; margin-left: auto;" border="1">
			<tbody>
				<tr bgColor="#e4e4e4">
					<td colSpan="2"><b><mtag:message key="WEB.M3343Approve.Others" />:</b></td>
				</tr>
				<tr>
					<td width=30%><b><mtag:message key="WEB.SymptomDescription" />:</b></td>
					<td>${rmaInfo.SYMPTOM_DESC}</td>
				</tr>

				<tr>
					<td><b><mtag:message key="WEB.M3343Approve.Remark" />:</b></td>
					<td align="left">${rmaInfo.REMARK}</td>
				</tr>
			</tbody>
		</table>
		<br>
		<table style="border-spacing: 0px; width: 700px; margin-right: auto; margin-left: auto;" border="1">
			<tr align="left" bgColor="#e4e4e4">
				<td align="left"><b><mtag:message key="WEB.RepairCenterAddress" />:</b></td>
			</tr>
			<tr>
				<td>${rmaInfo.TCONTACT_FIRNAME} <br>
						<c:if test="${not empty rmaInfo.TCONTACT_SURNAME}">${rmaInfo.TCONTACT_SURNAME}<br/></c:if>
						<c:if test="${not empty rmaInfo.TADDRL1}">${rmaInfo.TADDRL1}<br/></c:if>
						<c:if test="${not empty rmaInfo.TADDRL2}">${rmaInfo.TADDRL2}<br/></c:if>
						<c:if test="${not empty rmaInfo.TCITY}">${rmaInfo.TCITY}<br/></c:if>
						<c:if test="${not empty rmaInfo.TCOUNTY}">${rmaInfo.TCOUNTY}<br/></c:if>
						<c:if test="${not empty rmaInfo.TPOSTCODE}">${rmaInfo.TPOSTCODE}<br/></c:if>
						<c:if test="${not empty rmaInfo.TCOUNTRY}">${rmaInfo.TCOUNTRY}<br/></c:if> 
				 </td>
			</tr>
		</table>
	</c:if>
</body>

</html>
