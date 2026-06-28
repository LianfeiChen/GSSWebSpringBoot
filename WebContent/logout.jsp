<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="com.mitac.struts.MSSAction"%>
<%
	if (session != null)
	{
		String lang = MSSAction.getLang(request,session);
		session.invalidate();
    	session = request.getSession(true);
    	session.setAttribute("TAG_LANG", lang);		
	}
	String redirectUrl = request.getParameter("redirectUrl");
	if(null==redirectUrl)
		redirectUrl=request.getContextPath()+"/index.jsp?status=1";
	response.sendRedirect(redirectUrl);
%>