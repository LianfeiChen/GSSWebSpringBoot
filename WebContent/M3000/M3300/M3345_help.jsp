<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<%@ include file="/Header.jsp"%> 
<%
    /**
     * <p>Title:M3345 Register RMA </p> <p>Description: M3345 Web RMA Apply</p>
     * <p>Copyright: Copyright (c) 2014-9-21</p> <p>Company: </p>
     *
     * @author Jaty
     * @version 1.0
     * @update date 01/21
     */
%>  

<html:html>
    <head>
        <title>
            BMW RMA Approval Help
        </title>
         
<%@ include file="/Header/StyleJSHeader.jsp"%>

    </head>
    <BODY >
    <html:form action="/m3345Action" method="POST">
 <%@ include file="/Header/cssBodyHeader.inc"%> 
    		 <div align="center"> ${M3345ActionForm.userCategoryName} </div>
          <table style="width:900px" border="1"  class="normal">
			
			<c:if test="${!empty M3345ActionForm.fieldNames }"> 
					<tr> 
				<c:forEach items="${M3345ActionForm.fieldNames}" var="item" varStatus="itemIndex">
						<td  align="center">
							  <table style="width:100%; border:0px"  class="normal">
								<tr class="subheading">
									<td align="center" nowrap>${item.MODEL_NAME} </td>
								</tr>
								<c:if test="${!empty M3345ActionForm.imagesList }"> 
								<c:forEach items="${M3345ActionForm.imagesList}" var="itemImages" varStatus="itemIndex">
									<c:if test="${item.MODEL_NAME == itemImages.MODEL_NAME}">
									<tr> 
										<td  align="center">
											 <img src="/MSS/downloadFileAction.do?ID=${itemImages.FILE_ID}"  width="408" height="306" />
										</td>
									</tr>
									</c:if>
								</c:forEach>
								</c:if> 
						      </table>
						</td>
				</c:forEach>
					</tr>
			</c:if> 
		<c:if test="${empty M3345ActionForm.imagesList}">
		<tr>
			<td colspan="11" align="center"> <font color="red"> <b>No Record.</b></font> </td></tr>
		</c:if>
		</table>
 <%@ include file="/Header/cssBodyFooter.inc"%>
        		
   	</html:form>
	 	</BODY>


</html:html>
