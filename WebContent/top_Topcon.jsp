<%@taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.mitac.utils.ConfigSet" %> 
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.mitac.utils.NullTranslator" %>
<html>
<head>
<LINK href="/WEB/scripts/index.css" type="text/css" rel="stylesheet">
<%@ include file="/Header.jsp"%>
<%
 


String log_com_sys_id=NullTranslator.convertNullIntoString(session.getAttribute("com_sys_id"),"");



%>
<title>WebRMA Online System</title>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8">
<base target="content">
<script type="text/javascript">
function showRefurbishRMA()
{
	SetTabClassToDefault();
	parent.content.location.href = "/WEB/m3353Action.do?sub=init";
}
function showRegisterRMA()
{
	SetTabClassToDefault();
	parent.content.location.href = "/WEB/M3000/M3300/M3343MBInit.jsp";
}
function showRegisterRMAGusa()
{
	SetTabClassToDefault();
	parent.content.location.href = "/WEB/M3347Action.do?sub=INIT";
}
function showApproveRMAGusa()
{
	SetTabClassToDefault();
	parent.content.location.href = "/WEB/m6750Action.do?";
}
function showLeg2Shipping(tdID)
{
	SetTabClassToDefault();
	parent.content.location.href = "/WEB/m7010Action.do";
}
function showPendingRMA()
{
	SetTabClassToDefault();
	parent.content.location.href = "/WEB/m6780Action.do";
}
function showAccountInfo()
{
	SetTabClassToDefault();
	parent.content.location.href = "/WEB/M1000/M1100/M1115_index.jsp";
}
function showAccountInfoGusa(){
//      document.all.sub.value = "update";
      SetTabClassToDefault();
	  parent.content.location.href = "<%=request.getContextPath()%>/M1190Action.do?sub=WEBUpdate";
//	  document.forms[0].submit();
}
function showRMACheck()
{
	SetTabClassToDefault();
	parent.content.location.href = "/WEB/m8130SearchAction.do?functionId=INIT";
}
function Logout(Form)
{
	//controlMenu("none");
	parent.location.href = "/WEB/logout.jsp";
}

function SetTabClassToDefault()
{
	for (var i = 0; i < tb.rows[0].cells.length - 1; i++)
	{
		//alert(i +"_"+tb.rows[0].cells[i].id);
		if (tb.rows[0].cells[i].id != "")
		{

			tb.rows[0].cells[i].className = "TabNavOff";
		}
	}
}
 function language_change()
{
	document.forms[0].action = "/WEB/index.jsp";
    document.forms[0].submit();
}
</script>
</head>
<body>
	<form action="/WEB/index.jsp" method="post" target="_parent">
<table style=" width: 100%; border:0px"   id="tbTab"  >
	 <tr align="left">

		<%if(!log_com_sys_id.equals("")) {%>
		<td class="TabNavDown" onmousedown="showRefurbishRMA();this.className='TabNavDown';" id="tdRefurbishRMA" title="Refurbish RMA" noWrap align="center" width="6%"><mtag:message key="WEB.RefurbishRMA"/></td>
		<td class="TabNavOff" onmousedown="showRegisterRMAGusa();this.className='TabNavDown';" id="tdRegisterRMA" title="Register RMA" noWrap align="center" width="6%"><mtag:message key="WEB.RegisterRMA"/></td>
		<td class="TabNavOff" onmousedown="showRMACheck();this.className='TabNavDown';" id="tdRMACheck" title="RMA Check" noWrap align="center" width="6%" ><mtag:message key="WEB.RMACheck"/></td>
		<td class="TabNavOff" onmousedown="showApproveRMAGusa();this.className='TabNavDown';" id="tdApproveRMA" title="Quotation" noWrap align="center" width="6%" ><mtag:message key="WEB.Quotation"/></td>
		<td class="TabNavOff" onmousedown="showAccountInfoGusa();this.className='TabNavDown';" id="tdAccountInfo" title="Account Info" noWrap align="center" width="6%" ><mtag:message key="WEB.AccountInfo"/></td>
		<td class="TabNavOff" onmousedown="Logout();this.className='TabNavDown';" id="tdLogout" title="Logout" noWrap align="center" width="6%"><mtag:message key="WEB.Logout"/></td>
		<td width="50%" align="right"> <mtag:message key="WEB.LoginUser"/>: ${emp_eng_name}</td>

		<%}else{%>

		<td noWrap align="center" width="7%"><mtag:message key="WEB.top.lang"/>:</td>
		<td width="5%">
			<select name="lang_code" onchange="language_change()">
				<option value="en">English</option>
				<option value="cn">简体中文</option>
			</select>
		</td>
		<td width="50%"></td>
		<%} %>

	</tr>
 
			</table>
<script type="text/javascript">
var tb = document.all("tbTab");
if(document.forms[0].lang_code != null)
document.forms[0].lang_code.value="${TAG_LANG}";
</script>
</form>
</body>
</html>
