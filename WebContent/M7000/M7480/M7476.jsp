<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Frameset//EN" "http://www.w3.org/TR/html4/frameset.dtd">
<%--
    Document   : M7476
    Created on : 07-Aug-2009, 10:48:59
    Author     : Jaty
--%>

<%@ page contentType="text/html; charset=UTF-8"%>

<html>
<head>
<title>M7476 SP Sale Quotation</title>

</head>

<frameset cols="*,370" framespacing="0" style="border:none;"  border="0">

	<frame name="quoteFrame" src="${pageContext.request.contextPath}/m7476Action.do?sub=doSearchByPnWEB" />
	<frameset rows="60,320,*" framespacing="0" style="border:none;" border="0">

		<frame name="qtyFrame" frameborder="0" scrolling="no" id="qtyFrame" src="${pageContext.request.contextPath}/m7476Action.do?sub=qtyWeb" />
		<frame scrolling="no" name="searchFrame" src="${pageContext.request.contextPath}/m7476Action.do?sub=doEntryWeb" />
		<frame name="hisFrame" src="${pageContext.request.contextPath}/m7476Action.do?sub=doSearchHisList" />

	</frameset>
</frameset>

</html>
