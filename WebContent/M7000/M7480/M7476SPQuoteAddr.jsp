<%--
    Document   : M7476
    Created on : 07-Aug-2009, 10:48:59
    Author     : Jaty
--%>

<%@ page contentType = "text/html; charset=UTF-8" %>
<%@ taglib uri = "/WEB-INF/struts-bean.tld" prefix = "bean" %>
<%@ taglib uri = "/WEB-INF/struts-html.tld" prefix = "html" %>
<%@ taglib uri = "/WEB-INF/struts-logic.tld" prefix = "logic" %>


<html>
    <head>
        <title>M7476 SP Sale Quotation</title>
        <%@ include file = "/Header.jsp"%>


<script type="text/javascript">
    function doConfirm(){

        if(document.all.shipContactTel.value==""){
            alert("Please Input the [Ship Contact Tel]!");
            document.all.shipContactTel.focus();
            return false;
        }
        if(document.all.shipAddress1.value==""){
            alert("Please Input the [Ship Address1]!");
            document.all.shipAddress1.focus();
            return false;
        }
        if(document.all.shipTown.value==""){
            alert("Please Input the [Ship City]!");
            document.all.shipTown.focus();
            return false;
        }
        if(document.all.shipPostcode.value==""){
            alert("Please Input the [Ship Postcode]!");
            document.all.shipPostcode.focus();
            return false;
        }
		document.forms[0].confirm.disabled=true;
        document.all.sub.value = "doConfirm";
        document.forms[0].submit();

    }
    function doReturn(){
        document.all.sub.value = "";
        document.forms[0].submit();
    }
	function changeAddr(){
        document.all.shipAddrId.value = "";
	}
</script>
<script type="text/javascript" src="/MSS/scripts/jscalendar/calendar.js">
</script>
<script src="/MSS/scripts/jscalendar/lang/calendar_en.js"></script>
<script type="text/javascript" src="/MSS/scripts/jscalendar/set_time.js">
</script>
<link type="text/css" rel="stylesheet" href="/MSS/scripts/jscalendar/calendar-system.css" />        
    </head>
    <body >

        <html:form action = "/m7476Action" method = "post">

            <center>


<br>
	<table style="border-spacing: 0px; width:800px; margin-right: auto; margin-left: auto;"  class="normal">
		<tr>
			<td class="label" width="50%" colspan="2"> <font size="+2"><b>Shipping Address</b></font></td>
			<td class="field" width="50%" colspan="2"> <font size="+2"><b>Billing Address </b></font></td>
			<tr />
		<tr>
			<td class="label" width="20%" >Company:</td>
			<td class="field"  width="30%" ><html:text property="shipCompany"  onchange="changeAddr()"/></td>
			<td class="field" width="50%" colspan="2"><bean:write property="billCompany" name="m7476ActionForm"/></td>
		<tr />
		<tr>
			<td class="label">Contact Name:</td>
			<td class="field"  ><html:text property="shipContactName" onchange="changeAddr()"/></td>
			<td class="field" colspan="2"><bean:write property="billContactName" name="m7476ActionForm"/></td>
		<tr />
		<tr>
			<td class="label">Contact Tel:<font class="warning">*</font></td>
			<td class="field"  ><html:text property="shipContactTel" onchange="changeAddr()"/></td>
			<td class="field" colspan="2"><bean:write property="billContactTel" name="m7476ActionForm"/></td>
		<tr />
		<tr>
			<td class="label">Contact Email:</td>
			<td class="field"  ><html:text property="shipEmail" onchange="changeAddr()"/></td>
			<td class="field" colspan="2"><bean:write property="billEmail" name="m7476ActionForm"/></td>
		<tr />
		<tr>
			<td class="label">Address Line 1:<font class="warning">*</font></td>
			<td class="field"  ><html:text property="shipAddress1" onchange="changeAddr()"/></td>
			<td class="field" colspan="2"><bean:write property="billAddress1" name="m7476ActionForm"/></td>
		<tr />
		<tr>
			<td class="label">Address Line 2:</td>
			<td class="field"  ><html:text property="shipAddress2" onchange="changeAddr()"/></td>
			<td class="field" colspan="2"><bean:write property="billAddress2" name="m7476ActionForm"/></td>
		<tr />
		<tr>
			<td class="label">City:<font class="warning">*</font></td>
			<td class="field"  ><html:text property="shipTown" onchange="changeAddr()"/></td>
			<td class="field" colspan="2"><bean:write property="billTown" name="m7476ActionForm"/></td>
		<tr />
		<tr>
			<td class="label">Postcode:<font class="warning">*</font></td>
			<td class="field"  ><html:text property="shipPostcode" onchange="changeAddr()"/></td>
			<td class="field" colspan="2"><bean:write property="billPostcode" name="m7476ActionForm"/></td>
		<tr />
		<tr>
			<td class="label">Country:</td>
			<td class="field">
				<bean:write property="shipCountry" name="m7476ActionForm"/>
			</td>
			<td class="field" colspan="2"><bean:write property="billCountry" name="m7476ActionForm"/></td>
		<tr />
		<tr>
			<td colspan="2" valign="top">
				<table style="border-spacing: 0px; width: 100%; margin-right: auto; margin-left: auto;" >
					<tr>
						<td class="label" width="40%" align="left">Remark:</td>
						<td class="field" ><html:textarea property="strRemark" rows="3"></html:textarea></td>
					</tr>
				</table>
			</td>
			<td  colspan="2">
				<table style="border-spacing: 0px; width: 100%; margin-right: auto; margin-left: auto;">
					<tr>
						<td class="label" align="left">Delivery Depot:</td>
						<td class="field" ><bean:write property="depotName" name="m7476ActionForm"/></td>
					<tr />
					<tr>
						<td class="field" ></td>
						<td class="field" align="right">	<input type="button" name="confirm" class="buttonleg" value="Confirm Quotation" onclick = "doConfirm();">
						</td>
					<tr />
				</table>
			</td>
		<tr />

		</table>
		<br>
			<input type="button" name="return" class="buttonleg" value="&nbsp;&nbsp;&nbsp;Return&nbsp;&nbsp;&nbsp;" onclick = "doReturn()">

				<html:hidden property="sub" value="" />
				<html:hidden property="customer_id"/>
				<html:hidden property="depot_id"/>
				<html:hidden property="depotName"/>
				<html:hidden property="vatRate"/>
				<html:hidden property="sp_sale_order_id"/>
				<html:hidden property="shipCountry" />
				<html:hidden property="shipAddrId" />
				<html:hidden property="discountRate"/>
            </center>
        </html:form>
    </body>
</html>
