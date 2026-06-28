<%@ include file="/Header/TagHeader.jsp"%>
<%--
    Document   : M7478
    Created on : 07-Aug-2009, 10:48:59
    Author     : Jaty
--%>

 
<html>
<head>

<script type="text/javascript">
function doAction(action)
{
	document.all.sub.value = action;
	if(checkForm(action)){
		document.all.do_approve.disabled=true;
		document.all.do_reject.disabled=true;
		document.forms[0].action = "${ctx}/m7478Action.do";
		document.forms[0].submit();
	}
}
function doReturn()
{
	document.all.sub.value = "Web";
	document.forms[0].action = "${ctx}/m7478Action.do";
	document.forms[0].submit();
}
function checkForm(action)
{
	if(action == "doApprove"){
		if(alltrim(document.all.po_number.value)=="")
		{
			alert("Please input PO Number!");
			document.all.po_number.focus();
			return false;
		}
		if(alltrim(document.all.poDate.value)=="")
		{
			alert("Please input PO Date!");
			document.all.poDate.focus();
			return false;
		}
	}else if(action=="doReject" && alltrim(document.all.strRemark.value)=="")
	{
		alert("Please input Remark!");
		document.all.strRemark.focus();
		return false;
	}
	return true;
}


</script>
<title>M7478 SP Sale Quotation Authorization</title>

<%@ include file="/Header.jsp"%>
<%@ include file="/Header/StyleJSHeader.jsp"%>

</head>
<body >
<!-- add header  -->
<%@ include file="/Header/cssBodyHeader.inc"%>
<html:form action = "/m7478Action" method = "post">

<center>
	<table style="border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"   class="normal">
		<caption class='subheading' >Open Quote <bean:write name="m7478ActionForm" property="sp_sale_order_id"/> for Authorization</caption>

	<tr class="subheading">
      <td align="center" width="15%">PN</td>
	  <td align="center" width="35%">Description </td>
      <td align="center" width="10%">Currency </td>
	  <td align="center" >Actual Price  </td>
	  <td align="center" width="10%">Quantity </td>
	  <td align="center" width="10%">Subtotal  </td>
    </tr>
	<logic:notEmpty property="spApproveOrderDetailList" name="m7478ActionForm">
		<logic:iterate id="item"  indexId="itemIndex" property="spApproveOrderDetailList" name="m7478ActionForm">
			<tr class="oddfield">
				<td align="center"><bean:write name="item" property="PN"/></td>
				<td align="left"><bean:write name="item" property="PN_DESC"/></td>
				<td align="center"><bean:write name="item" property="CURRENCY_NAME"/></td>
				<td nowrap="nowrap"><bean:write name="item" property="ACTUAL_PRICE"/></td>
				<td align="center"><bean:write name="item" property="ORDER_QTY"/></td>
				<td nowrap="nowrap"><bean:write name="item" property="SUBTOTAL"/></td>
			</tr>
		</logic:iterate>
	</logic:notEmpty>
</table>
<br>
<div class="search_form_block">
	<table  style="border-spacing: 0px;   margin-right: auto; margin-left: auto;"  class="normal"  >
		<tr>
			<td class="label" align="right" nowrap>PO Number<font class="warning">*</font>:</td>
			<td class="field" ><html:text   property="po_number" /></td>
			<td class="label" align="right">PO Date<font class="warning">*</font>:</td>
			<td class="field" >
				<html:text property="poDate" readonly="true" styleId="poDate" />
				<a href="#" onClick="showCalendar('poDate', '%d-%m-%Y', null, true);">
					<img src="${ctx}/images/date.gif" width="19" height="19" border="0">
				</a>
			</td>
		</tr>
		<tr>
			<td class="label" width="15%">Remark</td>
			<td class="field" colspan="3" >
				<html:textarea property="strRemark" rows="3"  cols="70" value="">
				</html:textarea>
			</td>
		</tr>
		</table>
		<br />
		<input type="button" name="do_approve" class="buttonleg" value="Approve" onclick = "doAction('doApprove')">
		<input type="button" name="do_reject" class="buttonleg" value=" Reject " onclick = "doAction('doReject')">
		<input type="button" name="return" class="buttonleg" value="Return" onclick = "doReturn()">

<html:hidden property="sp_sale_order_id"/>
<html:hidden property="sp_sale_order_line_id"/>
<html:hidden property="depotName"/>
<html:hidden property="sub" value=""/>
</div>

</center>


</html:form>
<!-- add footer -->
 <%@ include file="/Header/cssBodyFooter.inc"%>        
</body>
</html>
