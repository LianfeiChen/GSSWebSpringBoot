<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<html:html>
<head>
<title>
M6750 Approve RMA Quotation
</title>

<%@ include file="/Header.jsp"%>
<!--css -->
<%@ include file="/Header/StyleJSHeader.jsp"%>
<script type="text/javascript">
function openRMADetail(sRMALineSysID)
{
	//window.open("/MSS/M8000/M8120/M8120_rmadetail.jsp?rma_line_sys_id="+sRMALineSysID,"_blank");
	//window.open("/WEB/M8000/M8120/M8120_RMA_Summary.jsp?rma_line_sys_id="+sRMALineSysID,"_blank");
	   document.forms[0].action="${ctx}/m8130SearchAction?functionId=showRMASummary&rma_line_sys_id="+sRMALineSysID;
       document.forms[0].target="_blank";
       document.forms[0].submit();
	
}
function printIt(quot_id)
{
	window.open("/MSS/m6220RMAQuoteAction.do?method=printQuotationReport&quotationSysId="+quot_id ,"_blank");
}
function enterQuotationApproved(sAction, sQuotationSysID,sRMAID)
{
	document.forms[0].action="${ctx}/m6750Action";
	document.all.sub.value = sAction;
    document.forms[0].target="_self";
	document.all.strQuotationSysID.value = sQuotationSysID;
	document.all.strRMALineSysID.value = sRMAID;
	document.m6750ActionForm.submit();
}
function on_load(){
	if(document.all.doQoutation.value == 'TRUE'){
		document.getElementById("do_qoutation").style.display = "";
	}else
		document.getElementById("do_qoutation").style.display = "none";
}
</script>
</head>
<body bgcolor="#ffffff" >
<!-- add header  -->
<%@ include file="/Header/cssBodyHeader.inc"%>

 <div class="content_block">
<html:form action="${ctx}/m6750Action" method="POST">


${m6750ActionForm.strMessage}

		<c:if test="${empty m6750ActionForm.tableQuotation}">
			<font color="red"><mtag:message key="WEB.NOQuotation"/></font>
		</c:if>
		<c:if test="${not empty m6750ActionForm.tableQuotation}">
<br>
	<div id="do_qoutation" style="Display:none">
		<table style="border: 0px; border-spacing: 0px; width: 800px; margin-right: auto; margin-left: auto;"  >
			<tr>
				<td align="left">
					<font color="red">1. “ Enter“  :  approve Quotation with PO</font>
					<br><font color="red">2. “ PRINT“ : Print quotation</font>
						<br><font color="red">3. “  RMA#“  : Detail  information of RMA</font> 
							</td>
						</tr>
		</table>
	</div>
<br>
	<table   style="border: 0px; border-spacing: 0px;   margin-right: auto; margin-left: auto;"  class="normal">
		<tr class="subheading">
			<td colspan="11"><mtag:message key="WEB.Quota.AppRMA"/></td>
		</tr>

		<tr class="subheading">

			<td align="center"><mtag:message key="WEB.No"/></td>
			<td align="center"></td>
			<td align="center"></td>
			<td align="center">RMA#</td>
			<td align="center"><mtag:message key="WEB.Quota.Quote"/>#</td>
			<td align="center"><mtag:message key="WEB.Model"/></td>
			<td align="center">Getac <mtag:message key="WEB.SN"/></td>
			<td align="center"><mtag:message key="WEB.Quota.IWR"/></td>
			<td align="center"><mtag:message key="WEB.Quota.QuDate"/></td>
			<td align="center">RMA <mtag:message key="WEB.ReceiveDate"/></td>
			<td align="center">TAT</td>
		</tr>
			<c:forEach items="${m6750ActionForm.tableQuotation}" var="item" varStatus="itemIndex">
				<tr>
					<td id="tdIndex2" nowrap="nowrap" align="center">
						${itemIndex.count}
					</td>
					<td nowrap="nowrap" align="center"> 
						<input type="button" value="Enter" class="buttonleg" onclick="enterQuotationApproved('btnEnterQuotationApproved','${item.QUOTATION_SYS_ID}','${item.RMA_LINE_SYS_ID}')"/>
 
					</td>
					<td nowrap="nowrap" align="center"> 
						<input type="button" value="Print" class="buttonleg" onclick="printIt('${item.QUOTATION_SYS_ID}')"/>
 
					</td>
					<td nowrap="nowrap" align="center">
						 <a href="#" onclick="openRMADetail('${item.RMA_LINE_SYS_ID}')">
						     ${item.RMA_LINE_SYS_ID}
					      </a>
					</td>
					<td nowrap="nowrap" align="center">
						${item.QUOTATION_SYS_ID}
					</td>
					<td nowrap="nowrap" align="center">
						${item.MODEL_NAME}
					</td>
					<td nowrap="nowrap" align="center">
						${item.SERIAL_NUMBER}
					</td>
					<td nowrap="nowrap" align="center">
						${item.APPROVE_IOW}
					</td>
					<td nowrap="nowrap" align="center">
						${item.QUOT_DATE}
					</td>
					<td nowrap="nowrap" align="center">
						${item.RECEIVE_DATE}
					</td>
					<td nowrap="nowrap" align="center">
						${item.TAT}
					</td>
				</tr>
			</c:forEach>
		</table>
		</c:if>
<br>
<html:hidden property="sub" styleId="sub"/>
<html:hidden property="strQuotationSysID"/>
<html:hidden property="strRMALineSysID"/>
<html:hidden property="doQoutation"/>

</html:form>
</div>
<!-- add footer -->
 <%@ include file="/Header/cssBodyFooter.inc"%>        

</body>
</html:html>
