<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<title>
M6750 Approve RMA Quotation
</title>
<script type="text/javascript">

function clickAction(sAction)
{
	if(sAction == "btnApprove" && !checkApprovedParams())
	return false;

	if(sAction == "btnReject" && !checkRejectedParams())
	return false;

	document.all.sub.value = sAction;
	disabledButton();
	document.m6750ActionForm.submit();

}
function disabledButton()
{
	document.all.btnApprove.disabled = true;
	document.all.btnReject.disabled = true;
}
function checkRejectedParams()
{
	if(document.all.strCustomerRemark.value == "")
	{
		alert("Customer Remark is empty!");
		return false;
	}
	return true;
}
function checkApprovedParams()
{
	if(document.all.strCustomerPONo.value == "")
	{
		alert("Customer PO No is empty!");
		return false;
	}
	//if(document.all.fileExcel.value == "")
	//{
	//	alert("Please Choose Excel File!!");
	//	return false;
	//}
	return true;
}
</script>
</head>
<body bgcolor="#ffffff">
	<div style="margin-right: auto; margin-left:auto;">
	<iframe   src="/MSS/m6220RMAQuoteAction.do?method=printQuotationReport&quotationSysId=${m6750ActionForm.strQuotationSysID}"
		 width="800" height="370"  style="border:none;overflow-x:hidden;margin-right: auto; margin-left: auto; display:block;"></iframe>
	<br>
<html:form action="${ctx}/m6750Action" method="POST" enctype="multipart/form-data">
	<table style=" border-spacing: 0px; width: 760px; margin-right: auto; margin-left: auto;"   border="1"  class="normal">
		<tr>
			<td><font color="red">*</font>Customer PO No</td>
			<td><html:text property="strCustomerPONo"></html:text></td>
		</tr>
		<tr>
			<td>Upload PO</td>
			<td><html:file property="fileExcel"/></td>
		</tr>
		<tr>
			<td>Customer Remark</td>
			<td><html:textarea property="strCustomerRemark" rows="5" style="WIDTH:100%"></html:textarea></td>
		</tr>
	</table>
	<br>
	<div align="center">
		<input type="button" name="btnApprove" class="buttonleg" value="Approve" onclick="clickAction('btnApprove');">
		<input type="button" name="btnReject" class="buttonleg" value="Reject" onclick="clickAction('btnReject');">
		<input type="button" name="btnClose" class="buttonleg"  value="Close" onclick="self.history.back();">
	</div>
<br>
<html:hidden property="sub"/>
<html:hidden property="strQuotationSysID"/>
<html:hidden property="strRMALineSysID"/>
<html:hidden property="strAction"/>

</html:form>
</div>
</body>
</html>

