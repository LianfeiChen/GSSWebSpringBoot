<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="MSS.Query.M3300.shippingBeandetail" %>
<%@ page import="com.mitac.db.DBBean" %>
<%@ page import="com.mitac.utils.NullTranslator"%>
<%@ page import="MSS.Query.M3300.getRMAInfoBean"%>
<%@ page import="MSS.M3000.M3300.M3347Bean"%>

<%@ page import="java.util.Hashtable"%>
<%@ page import="MSS.Query.selListBean"%>
<%@page import="barcode.html.DragBarcode"%>
<%@taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<%@ include file="/Header.jsp"%>
<%
	DragBarcode dragBarcode = new DragBarcode();
	dragBarcode.setHeight(20);
	dragBarcode.setWidth(1);
%>
<%
	/**
	 * <p>Title:M3347 Register RMA </p>
	 * <p>Description: M3347 Web RMA Apply</p>
	 * <p>Copyright: Copyright (c) 2004-9-21</p>
	 * <p>Company: </p>
	 * @author Kelvin
	 * @version 1.0
	 *  @update date 01/21
	 */
%>

<html:html>
<head>
<title>
RMA Approval Mail
</title>
<style>
.underline {
    text-decoration: underline;
}
</style>
<script type="text/JavaScript">


 function getSn_detail(){
    var rma_no=document.all.rma_no.value;
    window.open('/MSS/Barcode/mail.jsp?rma_no='+rma_no,'index');
 }
</script>
</head>
<%


		DBBean db = DBBean.createInstance();
		db.getConnection();
		String rma_batch_sys_id = NullTranslator.convertNullIntoString(
				request.getParameter("rma_batch_sys_id"),
				(String) request.getAttribute("rma_batch_sys_id"));
		String tpm_id = NullTranslator.convertNullIntoString(
				(String) request.getAttribute("tpm_id"),
				request.getParameter("tpm_id"));
		String approval_status = NullTranslator.convertNullIntoString(
				request.getParameter("approval_status"),
				(String) request.getAttribute("approval_status"));
		String mail_status = NullTranslator.avoidNull(request
				.getParameter("mail_status"));
		//account_name
		String account_name = NullTranslator.convertNullIntoString(
				request.getAttribute("account_name"),
				(String) request.getParameter("account_name"));



		if (rma_batch_sys_id.compareTo("") != 0 && approval_status != null) {
			getRMAInfoBean gri = new getRMAInfoBean();
			gri.setRmaBatchSysId(rma_batch_sys_id);
			Hashtable<String,Object>[] rma_info = gri.getRMAInfoUtil(db, "dd-MON-yyyy");
			if (rma_info != null) {
				com.mitac.utils.ConfigSet configSet = new com.mitac.utils.ConfigSet();
				Hashtable<String,Object> org_info = gri.getTPMInfo(db, tpm_id);
%>
<BODY >
<form name="frmprint">
<%
	if (approval_status.compareTo("1") == 0) {
%>

<font face=Arial size=3>
&nbsp;&nbsp;<b><mtag:message key="WEB.DearCustomer"/></B><BR><BR>
&nbsp;&nbsp;RMA#&nbsp;<B><font color="blue"><%=rma_info[0].get("RMA_LINE_SYS_ID")%></font></B>&nbsp;<mtag:message key="WEB.Approve.Is"/>&nbsp;<B><mtag:message key="WEB.Approve.APPROVED"/></B> <mtag:message key="WEB.Approve.EffectiveUntil"/> <B><%=rma_info[0].get("LAST_DATE")%>.</B>
 <mtag:message key="WEB.Approve.AutoRefused"/><BR><BR>

&nbsp;&nbsp;<mtag:message key="WEB.Approve.FollowIntru"/><BR><BR>
&nbsp;&nbsp;1. <B><mtag:message key="WEB.Approve.Packaging"/></B><BR>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<mtag:message key="WEB.Approve.MakeSure"/> <span class="underline"><mtag:message key="WEB.Approve.PrintCopy"/></span>
<mtag:message key="WEB.Approve.Tip1"/> <span class="underline"><mtag:message key="WEB.Approve.Tip2"/></span><BR><BR>

&nbsp;&nbsp;2. <B><mtag:message key="WEB.Approve.ShipAddr"/></B><BR>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
	<span class="underline"><mtag:message key="WEB.Approve.Tip3"/></span>
	<mtag:message key="WEB.Approve.Tip4"/>
</font><BR><BR>

<%
	shippingBeandetail shipaddr = new shippingBeandetail();//寰楀埌鍑鸿揣涓嬫媺鐨勫叾浠栫殑淇℃伅
					shipaddr.setSqladdr(NullTranslator
							.convertNullIntoString(
									rma_info[0].get("SHIPTO_SYS_ID"),
									""));
					shipaddr.setshippindetail();
					boolean flag = shipaddr.getHaveAddress();
					String cust_country = "";
					if (flag) {
						cust_country = shipaddr.getCountry();
					}
%>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+</FONT><BR>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|</FONT><BR>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<FONT face=Arial size=3><B><B><%=org_info.get("COMPANY_NAME")%></B></B></FONT></FONT><BR>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<FONT face=Arial size=3><B>RMA Service Department [RMA#:&nbsp;<%=rma_batch_sys_id%>]</B></FONT></FONT><BR>
<%
	if (!org_info.get("ADDRL1").equals("")) {
%>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<FONT face=Arial size=3><B><%=org_info.get("ADDRL1")%></B></FONT></FONT>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=dragBarcode
										.getHtmlCode(rma_batch_sys_id)%><BR>
<%
	}
%>
<%
	if (!org_info.get("ADDRL2").equals("")) {
%>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<FONT face=Arial size=3><B><%=org_info.get("ADDRL2")%></B></FONT></FONT><BR>
<%
	}
%>
<%
	if (!org_info.get("CITY").equals("")
							|| !org_info.get("POSTCODE").equals("")
							|| !org_info.get("STATE").equals("")) {
%>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<FONT face=Arial size=3><B><%=org_info.get("CITY")%>&nbsp;&nbsp;&nbsp;<%=org_info.get("STATE")%>&nbsp;&nbsp;&nbsp;<%=org_info.get("POSTCODE")%></B></FONT></FONT><BR>
<%
	}
%>
<%
	if (!org_info.get("COUNTRY").equals("")) {
%>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<FONT face=Arial size=3><B><%=org_info.get("COUNTRY")%></B></FONT></FONT><BR>
<%
	}
%>
<%
	if (!cust_country.equalsIgnoreCase("US")) {
%>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<FONT face=Arial size=3><B>For RMA Repair-Unit has no commercial value</B></FONT></FONT><BR>
<%
	}
%>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|</FONT><BR>
<FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+</FONT><BR>
<%
	if (!org_info.get("ORG_TEL").equals("")) {
%>
<BR>
	<font face="Arial">
<mtag:message key="WEB.Approve.Tip5"/>
	</font><br>
	<br>
	<font face="Arial"><mtag:message key="WEB.Approve.Department"/></font> <br>
	<font face="Arial"><mtag:message key="WEB.Approve.Hotline"/>:  +86-512-57367777<%//=org_info.get("ORG_TEL")%> </font><br>
	<font face="Arial"><mtag:message key="WEB.Email"/>: harry.liu@mic.com.tw<%//=org_info.get("ORG_MAIL")%></font><br/>
	<br />


<BR/>
<%
	}
%>
<br />
<FONT face=Arial size=3 color="blue"><B><mtag:message key="WEB.Approve.RegDetail"/>:</B></FONT><BR><br>
<table  style="width: 600px; margin-right: auto; margin-left: auto;"  border="1" >

  <tr>
    <td width="25%"><FONT face=Arial size=2 color="blue">RMA <mtag:message key="WEB.Approve.Group"/>:</FONT></td>
    <td width="25%"><%=NullTranslator.convertNullIntoString(
									rma_info[0].get("RETURNBY"), "")%></td>
	<td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Approve.Category"/>:</FONT></td>
    <td width="25%"><%=(String) rma_info[0]
									.get("MITAC_CATEGORY")%></td>
 </tr>
 <tr>
    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Model"/>:</FONT></td>
    <td width="25%"><%=(String) rma_info[0].get("MITAC_MODEL")%></td>
	<td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.PartNumber"/>:</FONT></td>
    <td width="25%"><%=(String) rma_info[0].get("MITAC_PN")%></td>
 </tr>
 <tr>
    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Serial_Number"/>:</FONT></td>
    <td width="25%" colspan ="3"><%=(String) rma_info[0].get("SERIAL_NUMBER")%></td>

 </tr>



  <tr>
    <td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message key="WEB.Symptom"/>:</FONT></td>
    <td colspan="3"><%=(String) rma_info[0].get("SYMPTOM_DESC")%></td>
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
    <td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message key="WEB.WarrantyStatus"/>:</FONT></td>
    <td width="25%" colspan="3"><%=NullTranslator.convertNullIntoString(
									rma_info[0].get("APPROVEIOW"), "")%></td>
 </tr>
  <tr>
    <td width="25%">&nbsp;</td>
    <td width="25%">&nbsp;</td>
    <td width="25%">&nbsp;</td>
    <td width="25%">&nbsp;</td>
 </tr>

  <tr>
    <td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message key="WEB.ReturnAddress"/>:</FONT></td>
    <td colspan="3">
  <%
  	if (flag) {
  						//        out.println(shipaddr.getAttention1()+"&nbsp;&nbsp;"+shipaddr.getAttention2()+"<BR>");

  						out.println(shipaddr.getFirstname()
  								+ "&nbsp;&nbsp;<BR>"
  								+ shipaddr.getCusname() + "<BR>");
  						out.println(shipaddr.getAddress() + "<BR>");
  						out.println(shipaddr.getAddress2() + "<BR>");
  						out.println(shipaddr.getCity() + ","
  								+ shipaddr.getState() + "  &nbsp;"
  								+ shipaddr.getZip() + "<BR>");
  						out.println(shipaddr.getCountry() + "<BR>");
  					}
  %>

    </td>
 </tr>

</table>
<BR>
  <%
  	} else {
  %>
  <FONT face=Arial size=2 color="blue"><mtag:message key="WEB.M3343RMASubmit.1"/>&nbsp;&nbsp;<B><%=account_name%></B>,</FONT><BR>
  <BR>
  <FONT face=Arial size=2>&nbsp;&nbsp;RMA#&nbsp;<B><%=rma_info[0].get("RMA_LINE_SYS_ID")%></B>&nbsp;<mtag:message key="WEB.Approve.Is"/>
  <FONT face=Arial size=2 color="blue"><B><mtag:message key="WEB.Approve.Registered"/></B></font> <mtag:message key="WEB.Approve.Tip8"/> </FONT><BR><br>
  <Br>
  <FONT face=Arial size=2>&nbsp;&nbsp;<mtag:message key="WEB.Approve.Tip5"/>
 </FONT> <Br>
  <BR>
  <FONT face=Arial size=2>&nbsp;&nbsp;<mtag:message key="WEB.Approve.Department"/></FONT> <Br>
  <FONT face=Arial size=2>&nbsp;&nbsp;<mtag:message key="WEB.Approve.Hotline"/>:  x <%=configSet.getConfig("GUSA_SERVICE_EXT2")%></FONT> <Br>
  <FONT face=Arial size=2>&nbsp;&nbsp;<mtag:message key="WEB.Email"/>:  <%=configSet.getConfig("customerSupporter")%> </FONT><Br>
  <FONT face=Arial size=2>&nbsp;&nbsp;<mtag:message key="WEB.RegisterRMA"/>: http://rma.getac.com</FONT><Br>

	<br />
<FONT face=Arial size=3 color="blue"><B><mtag:message key="WEB.Approve.RegDetail"/>:</B></FONT><BR><br>
  <%
  selListBean selList = new selListBean();

  %>

<table style="width: 600px; margin-right: auto; margin-left: auto;"    border="1"  >
  <tr>
    <td width="25%" colspan="3"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Invoice"/>#:</FONT></td>
    <td width="25%"><%=(String) rma_info[0].get("INVOICE#")%></td>
 </tr>
  <tr>
    <td width="25%"><FONT face=Arial size=2 color="blue">RMA <mtag:message key="WEB.Approve.Group"/>:</FONT></td>
    <td width="25%"><%=NullTranslator.convertNullIntoString(
									rma_info[0].get("RETURNBY"), "")%></td>
	<td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Approve.Category"/>:</FONT></td>
    <td width="25%"><%=(String) rma_info[0]
									.get("MITAC_CATEGORY")%></td>
 </tr>
 <tr>
    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Model"/>#:</FONT></td>
    <td width="25%"><%=(String) rma_info[0].get("MITAC_MODEL")%></td>
	<td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.PN"/>#:</FONT></td>
    <td width="25%"><%=(String) rma_info[0].get("MITAC_PN")%></td>
 </tr>
 <tr>
    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.SN"/>#:</FONT></td>
    <td width="25%" colspan="3"><%=(String) rma_info[0].get("SERIAL_NUMBER")%></td>
 </tr>
  <tr>
    <td width="25%">&nbsp;</td>
    <td width="25%">&nbsp;</td>
    <td width="25%">&nbsp;</td>
    <td width="25%">&nbsp;</td>
 </tr>

  <tr>
    <td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message key="WEB.ProbDesc"/>:</FONT></td>
    <td colspan="3"><%=(String) rma_info[0].get("SYMPTOM_DESC")%></td>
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
    <td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message key="WEB.InWarranty"/>?:</FONT></td>
    <td width="25%" colspan="3"><%=NullTranslator.convertNullIntoString(
									rma_info[0].get("APPROVEIOW"), "")%></td>
 </tr>
  <tr>
    <td width="25%">&nbsp;</td>
    <td width="25%">&nbsp;</td>
    <td width="25%">&nbsp;</td>
    <td width="25%">&nbsp;</td>
 </tr>
</table>
<BR>

  <%
  	}
  			}
  		}
  		db.closeConnection();
  %>
</form>
 
<%
	if (!mail_status.equalsIgnoreCase("1")) {
%>
<div align=center>
<input type="button" value="Print" onclick="window.print()">&nbsp;&nbsp;

<!--input type="button" value="Close" onclick="window.close();"-->
</div>
<%
	}
%>

<script type="text/javascript">

function webprint(){
  window.open("/MSS/M6000/M6200/webprint.jsp","print","height=0, width=0, top=1,left=1, toolbar=no, menubar=no, scrollbars=yes,resizable=yes,location=no, status=no");//打开打印损失计算书窗口

 }

</script>
</html:html>
