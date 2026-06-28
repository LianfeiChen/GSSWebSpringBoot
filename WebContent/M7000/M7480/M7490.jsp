<%--
    Document   : M7490
    Created on : 07-Aug-2009, 10:48:59
    Author     : Jaty
--%>

<%@ include file="/Header/TagHeader.jsp"%>
<script type="text/javascript">


function doSearch(){

//	if(document.all.depot_id.value=="" ){
//		alert("Please Select [Delivery Depot]!");
//		return false;
//	}
	document.all.sub.value = "doSearch";
	document.forms[0].target="_self";
	document.forms[0].action = "${ctx}/m7490Action.do";
	document.forms[0].submit();
}
function doDownload(){
	document.all.sub.value = "btnDownload";
	document.forms[0].target="_self";
	document.forms[0].action = "${ctx}/m7490Action.do";
	document.forms[0].submit();
}
function doMonthlyReport(){
//	if(document.all.depot_id.value=="" ){
//		alert("Please Select [Delivery Depot]!");
//		return false;
//	}
	document.all.sub.value = "monthlyReport";
	document.forms[0].target="_self";
	document.forms[0].action = "${ctx}/m7490Action.do";
	document.forms[0].submit();
}
</script>
 
<html>
<head>
<title>M7490 SP Sale Order Inquiry</title>
<%@ include file="/Header.jsp"%>
<!--css -->
<%@ include file="/Header/StyleJSHeader.jsp"%>

<body >

<!-- add header  -->
<%@ include file="/Header/cssBodyHeader.inc"%>
<html:form action = "/m7490Action" method = "post">

<center>
<div class="search_form_block">
	<table style="border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"  class="normal">
		<tr>
			<td class="label" width="20%" nowrap>SP Order Number:</td>
			<td class="field" width="30%">
				<html:text styleClass="fieldInput" property="order_id" />
			</td>
			<td class="label" width="20%" nowrap>Customer PO:</td>
			<td class="field" width="30%">
				<html:text styleClass="fieldInput" property="customer_po" />
			</td>
		</tr>
		<tr>
			<td class="label" width="20%" nowrap>PN:</td>
			<td class="field" width="30%">
				<html:text styleClass="fieldInput" property="pn" />
			</td>
			<td class="label" width="20%" nowrap>Order Status:</td>
			<td class="field" width="30%">
				<html:select property="orderStatus" styleClass="fieldInput" >
					<html:options  property="orderStatusValues" labelProperty="orderStatusLabels" />
				</html:select>
			</td>

		</tr>
			<tr>
				<td class="label" width="20%" nowrap>Self-defined Date:</td>
				<td class = "field" colspan="3">From
					<html:text  property="fromDate" readonly="true" styleId="fromDate" />
					<a href="#" onClick="showCalendar('fromDate', '%d-%m-%Y', null, true);">
						<img src="${ctx}/images/date.gif" width="19" height="19" border="0">
					</a>
					To
					<html:text  property="toDate" readonly="true" styleId="toDate" />
					<a href="#" onClick="showCalendar('toDate', '%d-%m-%Y', null, true);">
						<img src="${ctx}/images/date.gif" width="19" height="19" border="0">
					</a>
					<br>
					<html:radio property="dateType" value="0"/>
					Create  Date
					<html:radio property="dateType" value="1" />
					Shipped Date
				</td>
		<tr />
		</table>		<br>
		<input type="button" name="search" value="Search" class="buttonleg" onclick="doSearch()" >&nbsp;<!--input type="button" name="download" value="Monthly Report" class="buttonleg" onclick="doMonthlyReport()" -->
</div>
    <br>
 
	<table  style="border-spacing: 0px;  margin-right: auto; margin-left: auto;" class="normal">
	<tr class="subheading">
      <td align="center" nowrap>SP Order</td>
	  <td align="center" nowrap>Customer PO</td>
      <td align="center" nowrap>PN</td>
      <td align="center" nowrap>PN Desc</td>
      <td align="center" nowrap>Price</td>
      <td align="center" nowrap>Order Qty</td>
	  <td align="center" nowrap>Ship  Qty</td>
      <td align="center" nowrap>Create Date</td>
      <td align="center" nowrap>Ship Date</td>
      <td align="center" nowrap>Status</td>
    </tr>
<logic:notEmpty property="spOrderList" name="m7490ActionForm">
	<logic:iterate id="item"  indexId="itemIndex" property="spOrderList" name="m7490ActionForm">
	<logic:notEqual name="item" property="PN" value="">
	<tr>
	<td align="center" nowrap><a href="${ctx}/m7490Action.do?sub=orderDeatilInfo&sp_sale_order_id=<bean:write name="item" property="SP_SALE_ORDER_ID"/>" target="new"><bean:write name="item" property="SP_SALE_ORDER_ID"/></a></td>
    <td align="center"><bean:write name="item" property="PO_NUMBER"/></td>
    <td align="center" nowrap><bean:write name="item" property="PN"/></td>
    <td align="center"><bean:write name="item" property="PN_DESC"/></td>
    <td  nowrap="nowrap"><bean:write name="item" property="CURRENCY"/>&nbsp;&nbsp;<bean:write name="item" property="ACTUAL_PRICE"/></td>
	<td align="center"><bean:write name="item" property="ORDER_QTY"/></td>
	<td align="center"><bean:write name="item" property="SHIP_QTY"/></td>
	<td align="center" nowrap><bean:write name="item" property="CREATE_DATE"/></td>
	<td align="center" nowrap><bean:write name="item" property="SHIP_DATE"/></td>
	<td nowrap="nowrap" align="center"><bean:write name="item" property="ORDER_STATUS"/></td>
	</tr>
	</logic:notEqual>
</logic:iterate>
</logic:notEmpty>
</table><br>
		<!--input type="button" name="download" value="Download" class="buttonleg" onclick="doDownload()" -->
    <br>

<html:hidden property="customerId"/>
<html:hidden property="sub" value=""/>
</center>


</html:form>
<!-- add footer -->
 <%@ include file="/Header/cssBodyFooter.inc"%>        


</body>
</html>
