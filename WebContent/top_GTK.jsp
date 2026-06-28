<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<%@ page import="com.mitac.utils.ConfigSet" %>
<%@ page import="com.mitac.utils.NullTranslator" %>
<%@ page import="java.util.Hashtable"%>
<html>
<head>
<%@ include file="/Header.jsp"%>
<!--css -->
<%@ include file="/Header/StyleJSHeader.jsp"%>

	
<title>WebRMA Online System</title>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8">
<base target="content">
<script type="text/javascript">
//activate selected menu item and disable the others
  function activateMenuItem(selected_item)
  {
      //deactivate current menu item
      var oldMenuItem = document.getElementsByClassName("active");
      for (var i = 0; i < oldMenuItem.length; ++i) {
          var item = oldMenuItem[i];  
          item.className="";
      }
      //activate selected item
      selected_item.className="active";
  }
  
function Logout(Form)
{
	//controlMenu("none");
	parent.location.href = "/WEB/logout.jsp";
}
function controlMenu(sFlag)
{
	/*for (i = 1; i < tb.rows[0].cells.length - 1; i++)
	{
		if (tb.rows[0].cells[i] != null)
		tb.rows[0].cells[i].style.display = sFlag;
	}*/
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

		<c:if test="${not empty com_sys_id}">
			<!--              	//user has logged in, so show menu-->
			<div class="top_group">
				<!-- bottom part -->
				<div class="bottom_part">

					<!-- top menu-->
					<ul class="top_menu">
						<li><h1 class="logo">
								<a href="${ctx}/MenuInstruction.jsp">Getac</a>
							</h1></li>
						<li><a id="mm_register_rma" href="${ctx}/M3342Action.do?sub=INIT" onclick="activateMenuItem(this)" class="active" target="content"><mtag:message key="WEB.RegisterRMA" /></a></li>
						<li><a id="mm_check_rma" href="${ctx}/m8130SearchAction.do?functionId=INIT" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.RMACheck" /></a></li>
						<li><a id="mm_update_account" href="${ctx}//M1190Action.do?sub=WEBUpdate" onclick="activateMenuItem(this)" target="content"><mtag:message key="WEB.AccountInfo" /></a></li>
						<li><a id="mm_logout" href="${ctx}/logout.jsp" onclick="activateMenuItem(this)" target="_top"><mtag:message key="WEB.Logout" /></a></li>
					</ul>

				</div>
			</div>
		</c:if>
	<c:if test="${empty com_sys_id}">
		<table>
		<tr>
		<td noWrap align="center" width="7%"><mtag:message key="WEB.top.lang"/>:</td>
		<td width="5%">
			<select name="lang_code" onchange="language_change()">
				<option value="en">English</option>
				<option value="cn">简体中文</option>
			</select>
		</td>
		<td width="50%"></td>
		</tr>
		<tr>
	
			<td bgColor="#c0c0c0" colSpan="3"></td>
		</tr>
		</table>
	</c:if>
<script type="text/javascript">
var tb = document.all("tbTab");
if(document.forms[0].lang_code != null)
	document.forms[0].lang_code.value="${TAG_LANG}";
</script>
</form>
</body>
</html>
