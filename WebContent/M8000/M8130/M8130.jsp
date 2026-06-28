<!---
  @author Ivan.xie
  @version 1.0
--->
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
 
<html:html>
<head>

  <title>RMA Inquiry</title>
 
<%@ include file="/Header.jsp"%>
<!--css -->
<%@ include file="/Header/StyleJSHeader.jsp"%>
 
           
  <script type="text/javascript">
    function doprint(value){
      window.open("${ctx}/M3000/M3100/RmaApprovePrint.jsp?rmaLineNum="+value);
    }
    function changeCapitalLetter(value){
      document.forms[0].rmaNo.value=value.toUpperCase();
    }
    function showRmaDetail(value){

		document.all.rma_line_sys_id.value = value;

	   document.forms[0].action="m8130SearchAction.do?functionId=showRMASummary";
       document.forms[0].target="_blank";
       document.forms[0].submit();

    }
    function doSearch(functionId){
    	document.forms[0].target="_self";
		document.forms[0].action="m8130SearchAction.do?functionId="+functionId;
    }

    function checkForm(){
      var flag=true;
      //if(!validchar_dig('Customer ID',document.all.orgRegId.value)) { flag=false;}
      if(!validchar_dig('Getac RMA No',document.all.rmaNo.value)) { flag=false;}
      //if(!validchar_dig('Getac PN',document.all.sysPartNo.value)) { flag=false;}
      //if(!validchar_dig('Engineer ID',document.all.engineerId.value)) { flag=false;}
      document.forms[0].target="_self";
      return flag;
    }
    function retry(){
       document.all.thatDiv.style.display="none";
    }
    function downexcel(timetype){
       document.forms[0].action="m8130SearchAction.do?functionId=m8130_download";//"${ctx}/M8000/M8130/M8130_excel.jsp?timetype="+timetype;
       document.forms[0].target="_blank";
       document.forms[0].submit();
    }
	function clickPrintRMABatchApplyForm()
	{
		document.all.sub.value = "btnPrintRMABatchApplyForm";
		document.forms[0].submit();
	}
  </script>
  <style>
  body {
  	margin-left:auto;
  	margin-right:auto
  }
  input[type="button"]{
  	height:25px;
  	line-height:25px;
  }
  </style>
</head>
 
<body>
<!-- add header  -->
 <%@ include file="/Header/cssBodyHeader.inc"%>
<html:form action="/m8130SearchAction.do" method="post" target="_self" onsubmit="return checkForm();">
<div class="search_form_block">
<table style="width:780px; border: 0px;" class="normal mr_ml_auto">

  <tr>
    <td width="190" class="label">Getac <mtag:message key="WEB.RMANo"/>:</td>
    <td width="200" class="field"><html:text styleClass="fieldinput" property="rmaNo" styleId="rmaNo" size="20" maxlength="20"
                                  onkeyup="javascript:changeCapitalLetter(this.value)"/></td>
	<td class="label">Getac <mtag:message key="WEB.NBSN"/>:</td>
	<td class="field" colspan="3"><html:text styleClass="fieldinput" property="sysSerialNo" size="20" maxlength="20"/></td>
  </tr>
  <tr>
	<td class="label"><mtag:message key="WEB.CustomerReferenceNumber"/><!--Dealer's WO-->:</td>
	<td class="field"><html:text styleClass="fieldinput" property="customerDefNo" size="20" maxlength="20"/></td>
	<td class="label"><mtag:message key="WEB.CustomerSN"/><!--Dealer's WO-->:</td>
	<td class="field"><html:text styleClass="fieldinput" property="customerSN" size="20" maxlength="20"/></td>
  </tr>
  <tr>
    <td class="label"><mtag:message key="WEB.RMAStatus"/>:</td>
    <td class="field" colspan="3">
		<html:radio property="webRmaStatus" value="All"/><mtag:message key="WEB.All"/>
		<html:radio property="webRmaStatus" value="Outstanding"/><mtag:message key="WEB.Outstanding"/>
		<html:radio property="webRmaStatus" value="Closed"/><mtag:message key="WEB.Closed"/>
	</td>
  </tr>
  <tr>
    <td class="label"><mtag:message key="WEB.SelfdefinedDate"/>:</td>

    <td class = "field" colspan="3" align="left"><mtag:message key="WEB.From"/>
                            <html:text property="fromDateU" readonly="true" styleId="fromDateU" />
                            <a href="#" onClick="showCalendar('fromDateU', '%d-%m-%Y', null, true);">
                                <img src="${ctx}/images/date.gif" width="19" height="19" border="0">
                            </a>
		 <mtag:message key="WEB.To"/>
                            <html:text property="toDateU" readonly="true" styleId="toDateU" />
                            <a href="#" onClick="showCalendar('toDateU', '%d-%m-%Y', null, true);">
                                <img src="${ctx}/images/date.gif" width="19" height="19" border="0">
                            </a>
                        <br>
		 <input type="radio" name="datetype" value="0" checked><mtag:message key="WEB.ApprovedDate"/>

        <input name="datetype" type="radio" value="1" ><mtag:message key="WEB.ReceivedDate"/>

		 <input type="radio" name="datetype" value="2"><mtag:message key="WEB.ShippedDate"/>
	</td>
  </tr>
</table>
<p>
    <input name="Submit" type="submit" class="buttonleg" value="<mtag:message key="WEB.Search"/>" onclick="javascript:doSearch('m8130');">
    <input type="hidden" name="rma_line_sys_id" />
</p>
</div>
</html:form>
 
<!-- add end body -->

 <%@ include file="/Header/cssBodyEnd.inc"%>     
<br/>
 
 
<c:if test="${empty hashM8130}">
<div align="center"><font color="red"><mtag:message key="WEB.NoRecord"/></font></div>
</c:if>

<c:if test="${not empty hashM8130}">

<table BORDER='1'   class="normal   mr_ml_auto">
  <tr align="center" class="subheading">
      <td  nowrap><mtag:message key="WEB.No"/></td>
	  <td nowrap><mtag:message key="WEB.RMANo"/></td>
	  <td ><mtag:message key="WEB.PrintApproveForm"/></td>
	  <td ><mtag:message key="WEB.PrintRepairReport"/></td>
	  <td ><mtag:message key="WEB.PrintQuotationReport"/></td>
	  <td ><mtag:message key="WEB.UploadCustomerPics"/></td>
	  <td ><mtag:message key="WEB.ChangeShippingAddress"/></td>
      <td ><mtag:message key="WEB.CustomerReferenceNumber"/></td>
      <td nowrap><mtag:message key="WEB.RMAStatus"/></td>
      <td >Getac<mtag:message key="WEB.SN"/></td>
      <td ><mtag:message key="WEB.GeneratedDate"/></td>
      <td ><mtag:message key="WEB.ReceiveDate"/></td>
      <td ><mtag:message key="WEB.Leg3BeginTime"/></td>
      <td ><mtag:message key="WEB.TAT"/></td>
  </tr>
<c:forEach items="${hashM8130}" var="item" varStatus="itemStatus">
	 <tr>
    <td height="18">${itemStatus.count}</td>
    <td nowrap><a href="#" onclick="showRmaDetail('${item.RMA_LINE_NO}')">${item.RMA_LINE_NO}</a></td>
	<td nowrap="nowrap">
		<input type="button" name="btnPrintApproveForm" value="<mtag:message key="WEB.PRINT"/>" 
			class="buttonleg" onclick="window.open('${ctx}/M3000/M3300/M3343_ApproveForm.jsp?rma_batch_sys_id=${item.RMA_NO}')">
	</td>
	<td nowrap="nowrap">
		<c:if test="${not empty item.RMA_STATUS_ID and '1'!=item.RMA_STATUS_ID and '0'!=item.RMA_STATUS_ID }">
		<input type="button" name="btnPrintRepairReport" value="<mtag:message key="WEB.PRINT"/>" 
			class="buttonleg" onclick="window.open('${ctx}/M8000/M8130/M8130_RepairReport.jsp?rmaid=${item.RMA_LINE_NO}')">
		</c:if>
	</td>
	<td nowrap="nowrap">
		<c:if test="${not empty item.QUOT_NO and '16'!=item.RMA_STATUS_ID }">
		<input type="button" name="btnPrintQuotationReport" value="<mtag:message key="WEB.PRINT"/>" 
			class="buttonleg" onclick="window.open('/MSS/m6220RMAQuoteAction.do?method=printQuotationReport&quotationSysId=${item.QUOT_NO}')">
		</c:if>
	</td>
	<td nowrap="nowrap">
		<input type="button" name="btnUploadCustomerPics" value="<mtag:message key="WEB.UPLOAD"/>" 
			class="buttonleg" onclick="window.open('${ctx}/M8000/M8130/M8130_upload_apply.jsp?id=${item.RMA_LINE_NO}')">
	</td>


	<td nowrap="nowrap">
		<c:if test="${'8'!=item.RMA_STATUS_ID and item.RMA_LIVE=='Open'}">
		<input type="button" name="btnPrintApproveForm" value="<mtag:message key="WEB.CHANGE"/>" 
			class="buttonleg"  onclick="window.open('${ctx}/m3750Action.do?sub=LAYOUT_ADDRESS_FORM&rmano=${item.RMA_LINE_NO}')">
		</c:if>
	</td>
    <td>${item.CUSTOMER_REF}</td>
    <td>${item.RMA_STATUS}</td>
    <td nowrap>${item.RECEIVED_SN}</td>
    <td nowrap>${item.GENERATED_DATE}</td>
    <td nowrap>${item.RMA_RECEIVE_DATE}</td>
    <td nowrap>${item.RMA_SHIP_DATE}</td>
    <td nowrap>${item.TAT} </td>
	 
	 </tr>
</c:forEach>
  
  </table>
<form action='${ctx}/m8130SearchAction.do?functionId=m8130_download' method='post'>
<div style="text-align:center">
<input type="submit" name="Submit3" value="<mtag:message key="WEB.Download"/>" class="buttonleg">
</div>
</form>
</c:if>

<!-- add footer -->
 <%@ include file="/Header/cssBodyFooter.inc"%>        
   

</body>
</html:html>
