<%@ include file="/Header/TagHeader.jsp"%>
<%@ page import="MSS.Query.*"%>
<%@ page import="com.mitac.db.DBBean"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.mitac.utils.*"%>
<%
	String id = (String) request.getParameter("id");//"RMA0000008396";//
	if (id != null)
	{
		session.setAttribute("repair_sys_id", id);
	}
	String sys_id = session.getAttribute("repair_sys_id").toString();
	DBBean db = DBBean.createInstance();
	db.getConnection();
	getReceiveBean rec = new getReceiveBean();
	rec.setSysid(sys_id);
	Hashtable<String, Object>[] pic = null;
	pic = rec.getPic(db);
	db.closeConnection();
	request.setAttribute("pic", pic);
%>
<html:html locale="true">
<head>
<%@ include file="/Header/StyleJSHeader.jsp"%>
<title>Upload Picture</title>
<Script type="text/JavaScript">
  function delete_pic(value){
    window.location='${ctx}/uploadAction.do?operation=delete&upload_type=1&picfilesysid='+value;
  }
</Script>
</head>
<body>
<html:form action="/uploadAction.do" method="POST" enctype="multipart/form-data">

<table style="margin-left:auto;  	margin-right:auto">
  <tr>
        <td class="label">Photos</td><td colspan="3" class="field"><html:file property="data_name"/>
      </td>
      </tr>

  </table>
   <br>
    <p>
      <input type='hidden' name="upload_type" value="1">
      <input type="hidden" name="sys_id" value='<%=sys_id%>'>
      <input type="hidden" name="operation" value='add'>
      <input class="buttonleg" type="submit" name="add" value="Upload" >
      &nbsp;&nbsp;&nbsp;&nbsp;
      <input class="buttonleg" type="button" name="print" value="Close" onclick="window.close()">
    </p>
</html:form>
 <form method='post'>
<table style="margin-left:auto;  	margin-right:auto; width: 450px" class="normal">
  <tr >
    <td colspan="6" class="subheading">Upload History</td>
  </tr>
  <tr class="header">
    <td>NO.</td>
    <td>Picture</td>
    <td>Upload Date</td>
    <td>Engineer</td>
    <td>Upload Type</td>
    <td></td>
  </tr>

	<c:if test="${not empty pic}">
	<c:forEach items="${pic}" var="item" varStatus="itemIndex">
		<tr>
			<td>${itemIndex.count}</td>
			<td><a href="${item.PICFILE_URL}" target="blank">${item.PICFILE_NAME}</a>&nbsp;</td>
			<td>${item.UPLOAD_DATE}&nbsp;</td>
			<td>${item.ENGINEER}&nbsp;</td>
			<td>${item.UPLOAD_TYPE}&nbsp;</td>
			<td>
				<c:if test="${'1'==item.UPLOAD_TYPE_ID}">
					<a href="#" onclick="delete_pic( '${item.PICFILE_SYS_ID}');">delete</a>
				</c:if>
			</td>
		</tr>
	</c:forEach>
  </c:if>
</table>
</form>
</body>
</html:html>
