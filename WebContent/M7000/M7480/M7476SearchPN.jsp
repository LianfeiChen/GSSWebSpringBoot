<%--
    Document   : M7476
    Created on : 07-Aug-2009, 10:48:59
    Author     : Jaty
--%>

<%@ page contentType="text/html; charset=UTF-8"%>
<html>
<head>
<title>M7476 SP Sale Quotation</title>
<script type="text/javascript">
	function doActionHref() {
		parent.frames["content"].location.href = "${pageContext.request.contextPath}/m7476Action.do";
	}
	function doSearchByPn() {
		if (alltrim(document.all.pn.value) == "") {
			alert("Please input PN!");
			document.all.pn.focus();
			return false;
		}
		document.all.sub.value = "doSearchByPnWEB";
		document.forms[0].submit();
		//	document.forms[0].action = "/MSS/m7476Action.do";
		//	document.forms[0].submit();
		//doActionHref();
	}
	function doSearchBySn() {
		if (alltrim(document.all.sn.value) == "") {
			alert("Please input SN!");
			document.all.sn.focus();
			return false;
		}
		if (alltrim(document.all.categorySysId.value) == "") {
			alert("Please input Category !");
			document.all.categorySysId.focus();
			return false;
		}
		document.all.sub.value = "doSearchBySnWEB";
		//	doActionHref();
		//	document.forms[0].action = "/MSS/m7476Action.do";
		document.forms[0].submit();
	}
	function doSearchByUnitPn() {
		if (alltrim(document.all.unit_pn.value) == "") {
			alert("Please input Unit Pn!");
			document.all.unit_pn.focus();
			return false;
		}
		if (alltrim(document.all.categorySysId_pn.value) == "") {
			alert("Please input Category !");
			document.all.categorySysId_pn.focus();
			return false;
		}
		document.all.sub.value = "doSearchByUnitPnWEB";
		//	doActionHref();
		//	document.forms[0].action = "/MSS/m7476Action.do";
		document.forms[0].submit();
	}
	function doSearchByPnDesc() {
		if (alltrim(document.all.partDesc.value) == "") {
			alert("Please input Part Desc!");
			document.all.partDesc.focus();
			return false;
		}
		if (alltrim(document.all.modelSysId.value) == "") {
			alert("Please input Model!");
			document.all.modelSysId.focus();
			return false;
		}
		document.all.sub.value = "doSearchByPnDesc";
		//	doActionHref();
		//	document.forms[0].action = "/MSS/m7476Action.do";
		document.forms[0].submit();
	}
</script>
 

<%@ include file="/Header.jsp"%>
<%@ include file="/Header/StyleJSHeader.jsp"%>

</head>

<body>

	<html:form target="quoteFrame" action="/m7476Action" method="post">

		<center>
			 
			<table style="border-spacing: 0px; width: 350px; margin-right: auto; margin-left: auto;"  border="1" class="normal">
				<tr>
					<td class="label2" width="45%">SP Part Number:<font class="warning">*</font>:
					</td>
					<td class="field2" width="55%"><html:text property="pn" name="m7476ActionForm">
						</html:text></td>
				</tr>
				<tr>
					<td colspan="2" align="center"><input type="button" name="create" value="Search SP PN" class="buttonleg" style="height:30px" onclick="doSearchByPn()"></td>
				<tr />
			</table>
			OR <br>
			<table style="border-spacing: 0px; width: 350px; margin-right: auto; margin-left: auto;" border="1" class="normal">
				<tr>
					<td class="label2" width="45%">Unit SN:<font class="warning">*</font></td>
					<td class="field2" width="55%"><html:text property="sn" name="m7476ActionForm" /></td>
				</tr>
				<tr>
					<td class="label2" width="45%">CATEGORY:<font class="warning">*</font></td>
					<td class="field2" width="55%"><html:select property="categorySysId">
							<html:options property="categoryValues" labelProperty="categoryLabels" />
						</html:select></td>
				<tr />
				<tr>
					<td colspan="2" align="center"><input type="button" name="create" value="Search SP PN" class="buttonleg" style="height:30px" onclick="doSearchBySn()"></td>
				<tr />
			</table>
			OR
			<table style="border-spacing: 0px; width: 350px; margin-right: auto; margin-left: auto;" border="1" class="normal">
				<tr>
					<td class="label2" width="45%">Unit PN:<font class="warning">*</font></td>
					<td class="field2" width="55%"><html:text property="unit_pn" name="m7476ActionForm" /></td>
				</tr>
				<tr>
					<td class="label2" width="45%">CATEGORY:<font class="warning">*</font></td>
					<td class="field2" width="55%"><html:select property="categorySysId_pn">
							<html:options property="categoryValues" labelProperty="categoryLabels" />
						</html:select></td>
				<tr />
				<tr>
					<td colspan="2" align="center"><input type="button" name="create" value="Search SP PN" class="buttonleg" style="height:30px" onclick="doSearchByUnitPn()"></td>
				<tr />
			</table>



			<br>
			<html:hidden property="sub" value="" />
			<html:hidden property="depotName" />
			<html:hidden property="depot_id_temp" />
			<html:hidden property="sp_sale_order_id" />
			<html:hidden property="customer_id" />
			<html:hidden property="depot_id" />
		</center>


	</html:form>
</body>
</html>
