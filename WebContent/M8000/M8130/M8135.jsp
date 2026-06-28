<!---
  @author Ivan.xie
  @version 1.0
--->
<%@page import="com.mitac.db.DBBean"%>
<%@ page import="java.util.*"%>
<%@ page import="com.mitac.utils.*"%>
<%@ include file="/Header/TagHeader.jsp"%>
<html:html>
<head>

<title>RMA Inquiry</title>
<%@ include file="/Header.jsp"%>
<!--css -->
<%@ include file="/Header/StyleJSHeader.jsp"%>
<script type="text/javascript" src="${ctx}/scripts/jquery.js"></script>
<script type="text/javascript">
	function showRmaDetail(value) {
		document.forms[0].action = "m8130SearchAction.do?functionId=showRMASummary&rma_line_sys_id="
				+ value;
		document.forms[0].target = "_blank";
		document.forms[0].submit();
	}
	function downloadSNList() {
		document.forms[0].method.value = "exportOSBMWSN";
		document.forms[0].submit();
	}
</script>
</head>

<body>
	<!-- add header  -->
	<%@ include file="/Header/cssBodyHeader.inc"%>
	<html:form action="/m8135BMWOSRMAInquiryAction" method="post"
		target="_self">

		<c:if test="${!empty m8135ActionForm.rmaList }">
			<table BORDER='1' class="normal">
				<tr align="center" class="subheading">
					<td nowrap><mtag:message key="WEB.No" /></td>
					<td nowrap><mtag:message key="WEB.RMANo" /></td>
					<td nowrap>BMW Site</td>
					<td nowrap>Customer Ref</td>
					<td>Product Type</td>
					<td nowrap><mtag:message key="WEB.RMAStatus" /></td>
					<td nowrap>Asset Tag</td>
					<td nowrap>Apply Date</td>
					<td nowrap>Good<br> Device <br>Ship Date
					</td>
					<td nowrap>Good <br>Device <br>Received?
					</td>
					<td nowrap>Faulty<br> Device<br>Receive Date
					</td>
				</tr>
				<c:forEach items="${m8135ActionForm.rmaList}" var="item"
					varStatus="itemIndex">
					<tr>
						<td align="center">${itemIndex.count}</td>

						<td align="center" nowrap><a href="#"
							onclick="showRmaDetail('${item.RMA_LINE_SYS_ID}')">${item.RMA_LINE_SYS_ID}</a></td>
						<td align="left" nowrap>${item.CUSTOMER}</td>
						<td align="left">${item.CUSTOMER_REF}</td>
						<td align="left" nowrap>${item.BMW_CATEGORY}</td>
						<td align="left">${item.RMA_STATUS}</td>
						<td align="left" nowrap>${item.ASSET_TAG}</td>
						<td align="left" nowrap>${item.APPLY_DATE}</td>
						<td align="left" nowrap>${item.GOOD_SHIP_DATE}</td>
						<td align="left" nowrap>${item.GOOD_RECEIVED}</td>
						<td align="left" nowrap>${item.FAULTY_RECEIVED_DATE}</td>
					</tr>
				</c:forEach>
			</table>
		</c:if>
		<c:if test="${not empty m8135ActionForm.snList }">
			<table BORDER='1' class="normal">
				<tr align="center" class="subheading">
					<td nowrap><mtag:message key="WEB.No" /></td>
					<td nowrap><mtag:message key="WEB.Serial_Number" /></td>
					<td nowrap>Warranty Expiry Date</td>
					<td nowrap>Purchase/Lease</td>
					<td>Ship to Country</td>
				</tr>
				<c:forEach items="${m8135ActionForm.snList}" var="item"
					varStatus="itemIndex" end="99">
					<tr>
						<td align="center">${itemIndex.count}</td>
						<td align="left">${item.SERIAL_NUMBER}</td>
						<td align="left"><fmt:formatDate type="date"
								value="${item.WARRANTY_EXPIRY_DATE}" /></td>
						<td align="left">${item.PURCHASE_LEASE}</td>
						<td align="left">${item.COUNTRY}</td>
					</tr>
				</c:forEach>
			</table>
			<div style="text-align: center">
				<c:if test="${fn:length(m8135ActionForm.snList)>100}">
					<div style="text-align: center">
						<font color="red" size="2"><b>Report results are more
								than 100 items.You can download them as Excel format.</b></font>
					</div>
				</c:if>
				<input type="button" value='<mtag:message key="WEB.Download" />'
					class="buttonleg" onclick="downloadSNList()" />
			</div>
		</c:if>

		<c:if
			test="${empty m8135ActionForm.rmaList and empty  m8135ActionForm.snList}">
			<div style="text-align: center">
				<font color="red"> <b><mtag:message key="WEB.NoRecord" /></b></font>
			</div>
		</c:if>

		<html:hidden property="method"></html:hidden>
	</html:form>
	<%@ include file="/Header/cssBodyEnd.inc"%>
</body>
</html:html>



