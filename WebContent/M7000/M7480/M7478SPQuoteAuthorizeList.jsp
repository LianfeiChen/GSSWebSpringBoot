<%@ include file="/Header/TagHeader.jsp"%>
<%--
    Document   : M7478
    Created on : 07-Aug-2009, 10:48:59
    Author     : Jaty
--%>
 

<html>
<head>
<title>M7478 SP Sale Quotation Authorization</title>
<%@ include file = "/Header.jsp"%>
<!--css -->
<%@ include file="/Header/StyleJSHeader.jsp"%>

<script type="text/javascript">

function doEntry(order_id)
{
	document.all.sub.value = "doEntry";
	document.all.sp_sale_order_id.value = order_id;
	document.forms[0].target="_self";
	document.forms[0].action = "${ctx}/m7478Action.do";
	document.forms[0].submit();
}
</script>
</head>
<body >

<!-- add header  -->
<%@ include file="/Header/cssBodyHeader.inc"%>

<html:form action = "/m7478Action" method = "post">

<center>
<logic:empty property="spApproveOrderList" name="m7478ActionForm">
<div class="subheading">No Quotes for Authorization</div>
</logic:empty>
<logic:notEmpty property="spApproveOrderList" name="m7478ActionForm">
	<table style="border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;" class="normal">
	<caption class='subheading' >Open Quotes  for Authorization</caption>
	<tr class="subheading">
      <td align="center" width="15%">SP Order Number </td>
      <td align="center" width="15%">Customer / Contact </td>
	  <td align="center" width="15%">Total (Ex-VAT) </td>
	  <td align="center" width="15%">Status </td>
	  <td align="center" width="15%">&nbsp; </td>
    </tr>
	<logic:iterate id="item"  indexId="itemIndex" property="spApproveOrderList" name="m7478ActionForm">
	<tr class="oddfield">
	<td align="center"><bean:write name="item" property="SP_SALE_ORDER_ID"/></td>
	<td align="center"><bean:write name="item" property="CUSTOMERNAME"/></td>
	<td align="left"><bean:write name="item" property="PRICE"/></td>
    <td align="center"><bean:write name="item" property="ORDER_STATUS"/></td>
	<td align="center">
		<input type="button" name="ship" class="buttonleg" value="Entry" onclick = "doEntry('<bean:write name="item" property="SP_SALE_ORDER_ID"/>')">
	</td>
    </tr>
	</logic:iterate>
</table>
</logic:notEmpty>
<br>

<html:hidden property="sp_sale_order_id"/>
<html:hidden property="depotName"/>
<html:hidden property="sub" value=""/>

</center>


</html:form>
<!-- add footer -->
 <%@ include file="/Header/cssBodyFooter.inc"%>        
</body>
</html>
