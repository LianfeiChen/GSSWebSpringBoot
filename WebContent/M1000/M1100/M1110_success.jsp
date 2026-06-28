<%@ include file="/Header/TagHeader.jsp"%>
<%
   /**
   * @author Abbie.Ai
   * @version 1.0
   * @Create Date 2004/10
   * @After add company,turn to this page.
   */
%>
<html>
<head><title>M1100 Add Company</title>
<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache">
<META HTTP-EQUIV="Expires" CONTENT="0">
</head>

<body style="font-family:Arial"><br>
 
<table style="border: 1px; width: 80%"> 
   <tr>
      <td>
         <table style="border: 0px; width: 80%" >
         <c:if test="${flag==true}">
            <tr align=center>
               <td><FONT size=3 color="#FF0000"><mtag:message key="WEB.Congratulations"/>!</FONT>
               </td>
            </tr>
            <tr align=center>
               <td><FONT size=2><mtag:message key="WEB.M1110Success.1"/>!</FONT>
               </td>
            </tr>
			<tr align="center">
				<td align="center">
					<c:if test="${M1110ActionForm.registerFrom=='VIDEO'}">
						<a target="_top" href="${ctx}/Video"> Return to Login </a>
					</c:if>
					<c:if test="${M1110ActionForm.registerFrom!='VIDEO'}">
						<a target="_top" href="${ctx}/index.jsp?status=1"> Return to Login </a>
					</c:if>
					
				</td>
			</tr>
		</c:if>
		<c:if test="${flag!=true}">
            <tr align=center>
               <td><FONT size=3 color="#FF0000"><mtag:message key="WEB.Sorry"/>! <c:out value="${M1110ActionForm.message}" /></FONT>
               </td>
            </tr>
            <tr align=center>
               <td><FONT size=2><mtag:message key="WEB.OperationFail"/>!</FONT>
               </td>
            </tr>
		</c:if>
         </table>
      </td>
   </tr>
</table>
</body>
</html>
