<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>AES RMA Registration</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>

<%@ page import="MSS.Query.M3300.shippingBeandetail" %>
<%@ page import="com.mitac.db.DBBean" %>
<%@ page import="com.mitac.utils.NullTranslator"%>
<%@ page import="MSS.Query.M3300.getRMAInfoBean"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.mitac.utils.ConfigSetfile" %>
<%@ page import="barcode.html.DragBarcode"%>
<%@ page import="com.mitac.struts.MSSAction" %>
<%@taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>

<%
    DragBarcode dragBarcode = new DragBarcode();
    dragBarcode.setHeight(20);
    dragBarcode.setWidth(1);
%>

<style>
body{
margin: 2px;
padding: 2px;
}</style>
    </head>
    <%
    	String lang = MSSAction.getLang(request, session);
    	//check whether lang is cn or tw or en, if not, default is en.
    	String sLang = MSSAction.getSelectBoxLang(lang);

    	String rma_batch_sys_id = NullTranslator.convertNullIntoString(request.getParameter("rma_batch_sys_id"),
    		(String) request.getAttribute("rma_batch_sys_id"));
    	String tpm_id = NullTranslator.convertNullIntoString((String) request.getAttribute("tpm_id"),
    		request.getParameter("tpm_id"));
    	String approval_status = NullTranslator.convertNullIntoString(request.getParameter("approval_status"),
    		(String) request.getAttribute("approval_status"));
    	//account_name
    	//String account_name = NullTranslator.convertNullIntoString(request.getAttribute("account_name"),
    	//	(String) request.getParameter("account_name"));

    	if (rma_batch_sys_id.compareTo("") == 0 || approval_status == null)
    		return;
    	
    	DBBean db = DBBean.createInstance();
    	db.getConnection();

    	getRMAInfoBean gri = new getRMAInfoBean();
    	gri.setRmaBatchSysId(rma_batch_sys_id);
    	Hashtable<String, Object>[] rma_info = gri.getRMAInfoUtil(db, "dd-MON-yyyy", sLang);
    	if(null==rma_info)
    	{
    		db.closeConnection();
    		return;
    	}
    	
    	request.setAttribute("rmaInfo", rma_info[0]);
   		//com.mitac.utils.ConfigSet configSet = new com.mitac.utils.ConfigSet();
   		Hashtable<String, Object> org_info = gri.getTPMInfo(db, tpm_id, sLang);
   		request.setAttribute("orgInfo", org_info);//set it into request so it can be used by EL
   		
   		Hashtable<String, Object>[] itemList = gri.getItemHash(rma_info[0].get("RMA_LINE_SYS_ID").toString(), db, sLang);
   		if(itemList!=null)
   			request.setAttribute("accList", itemList);

        db.closeConnection();
   		
    		
    %> 
    <BODY >
        <form name="frmprint">

            <font face=Arial size=3>
            &nbsp;&nbsp;<b><mtag:message key="WEB.DearCustomer"/></B><BR><BR>
            &nbsp;&nbsp;RMA#&nbsp;<B><font color="blue">${rmaInfo.RMA_LINE_SYS_ID}</font></B>&nbsp;<mtag:message key="WEB.Approve.Is"/>&nbsp;<B><mtag:message key="WEB.Approve.APPROVED"/></B> <mtag:message key="WEB.Approve.EffectiveUntil"/> <B>${rmaInfo.LAST_DATE}.</B>
            <mtag:message key="WEB.Approve.AutoRefused"/><BR><BR>

            &nbsp;&nbsp;<mtag:message key="WEB.Approve.FollowIntru"/><BR><BR>
            &nbsp;&nbsp;1. <B><mtag:message key="WEB.Approve.Packaging"/></B><BR>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<mtag:message key="WEB.Approve.MakeSure"/> <span style="text-decoration:underline;"><mtag:message key="WEB.Approve.PrintCopy"/></span>
            <mtag:message key="WEB.Approve.Tip1"/> <span style="text-decoration:underline;"><mtag:message key="WEB.Approve.Tip2"/></span><BR><BR>

            &nbsp;&nbsp;2. <B><mtag:message key="WEB.Approve.ShipAddr"/></B><BR>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
            <span style="text-decoration:underline;"><mtag:message key="WEB.Approve.Tip3"/></span>
                <mtag:message key="WEB.Approve.Tip4"/>
            </font><BR>

            <font face=Arial size=3> 
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+<BR>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B><B>${rmaInfo.IS_URGENT}</B></B><BR>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B><B>${orgInfo.COMPANY_NAME}</B></B><BR>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B><mtag:message key="WEB.SERVICEDEPARTMENT"/> [RMA#:&nbsp;<%=rma_batch_sys_id%>]</B><BR>
            <c:if test="${not empty orgInfo.ADDRL1}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${orgInfo.ADDRL1}</B>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=dragBarcode.getHtmlCode(rma_batch_sys_id)%><BR>
            </c:if>
            <c:if test="${not empty orgInfo.ADDRL2}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${orgInfo.ADDRL2}</B><BR>
            </c:if>
            <c:if test="${not empty orgInfo.CITY or not empty orgInfo.POSTCODE or not empty orgInfo.STATE}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${orgInfo.CITY}&nbsp;&nbsp;&nbsp;${orgInfo.STATE}&nbsp;&nbsp;&nbsp;${orgInfo.POSTCODE}</B><BR>
            </c:if>
            <c:if test="${not empty orgInfo.COUNTRY}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${orgInfo.COUNTRY}</B><BR>
            </c:if>
     
            <c:if test="${not empty orgInfo.CONTACT_FIRNAME}">
                
                
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>ATTN: ${orgInfo.CONTACT_FIRNAME}</B><BR>
            </c:if>
            <c:if test="${not empty orgInfo.TELEPHONE}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>TEL: ${orgInfo.TELEPHONE}</B><BR>
            </c:if>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|<BR>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+<BR>
            </font>
            <c:if test="${not empty orgInfo.ORG_TEL}">
            <BR>
            <font face="Arial">
            <mtag:message key="WEB.Approve.Tip5"/>
            </font><br>
            <br>
            <font face="Arial"><mtag:message key="WEB.Approve.Department"/></font> <br>
            <font face="Arial"><mtag:message key="WEB.Approve.Hotline"/>:  ${orgInfo.ORG_TEL} </font><br>
            <font face="Arial"><mtag:message key="WEB.Email"/>: ${orgInfo.ORG_MAIL}</font><br/>
            <br />
            <font size="3" face="Arial"> <mtag:message key="WEB.Approve.Tip6"/></font>

            <BR/>
            </c:if>
            <br />
            <FONT face=Arial size=3 color="blue"><B><mtag:message key="WEB.Approve.RegDetail"/>:</B></FONT><BR><br>
            <table style="width:600px; border-width:1px; border-style:solid" >

                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue">RMA <mtag:message key="WEB.Approve.Group"/>:</FONT></td>
                    <td width="25%">${rmaInfo.RETURNBY}</td>
                    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Approve.Category"/>:</FONT></td>
                    <td width="25%">${rmaInfo.MITAC_CATEGORY}</td>
                </tr>
                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Model"/>:</FONT></td>
                    <td width="25%">${rmaInfo.MITAC_MODEL}</td>
                    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.PartNumber"/>:</FONT></td>
                    <td width="25%">${rmaInfo.MITAC_PN}</td>
                </tr>
                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Serial_Number"/>:</FONT></td>
                    <td width="25%" colspan ="3">${rmaInfo.SERIAL_NUMBER}</td>

                </tr>

                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue"> <mtag:message key="WEB.CustomerSerailNo"/>:</FONT></td>
                    <td width="25%">${rmaInfo.CUSTOMER_SN}</td>
                    <td width="25%"><FONT face=Arial size=2 color="blue"> <mtag:message key="WEB.CustomerReferenceNumber"/>:</FONT></td>
                    <td width="25%">${rmaInfo.CUSTOMER_TRACK_NUM}</td>
                </tr>

                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message key="WEB.Symptom"/>:</FONT></td>
                    <td colspan="3">
                        ${rmaInfo.SYMPTOM_CODE_1}<br>
                        ${rmaInfo.SYMPTOM_DESC}</td>
                </tr>
                <tr>
                    <td width="25%">&nbsp;</td>
                    <td width="25%">&nbsp;</td>
                    <td width="25%">&nbsp;</td>
                    <td width="25%">&nbsp;</td>
                </tr>
                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message key="WEB.Accessories"/>:</FONT></td>
                    <td colspan="3">
  					<c:if test="${not empty accList}">
						<c:forEach items="${accList}" var="item">
							${item.PART},
						</c:forEach>
					</c:if>
                    </td>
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
     <td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message key="WEB.WarrantyStatus" />:</FONT></td>
     <td width="25%">${rmaInfo.APPROVEIOW}</td>
     <td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message key="WEB.ReIm" />:</FONT></td>
     <td width="25%">
	     <c:if test="${rmaInfo.RE_IMAGE=='1'}">
	     <mtag:message key="WEB.YES"/>
	     </c:if>
	     <c:if test="${rmaInfo.RE_IMAGE=='0'}">
	      <mtag:message key="WEB.NO"/>
	     </c:if>
       </td>    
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
                        	shippingBeandetail shipaddr = new shippingBeandetail();
                        	shipaddr.setSqladdr(NullTranslator.convertNullIntoString(rma_info[0].get("SHIPTO_SYS_ID"), ""), sLang);
                        	shipaddr.setshippindetail();
                        	boolean flag = shipaddr.getHaveAddress();

                        	if (flag)
                        	{

                        		out.println(shipaddr.getFirstname() + "&nbsp;&nbsp;" + shipaddr.getSurname() + "<BR>");
                        		if (shipaddr.getCusname() != null && !shipaddr.getCusname().equals(""))
                        			out.println(shipaddr.getCusname() + "<BR>");
                        		out.println(shipaddr.getAddress() + "<BR>");
                        		if (shipaddr.getAddress2() != null && !shipaddr.getAddress2().equals(""))
                        			out.println(shipaddr.getAddress2() + "<BR>");
                        		out.println(shipaddr.getCity() + "&nbsp;&nbsp;&nbsp;");
                        		if (shipaddr.getState() != null && !shipaddr.getState().equals(""))
                        			out.println(shipaddr.getState() + "  &nbsp;&nbsp;&nbsp;");
                        		else if (shipaddr.getProvince() != null && !shipaddr.getProvince().equals(""))
                        			out.println(shipaddr.getProvince() + "  &nbsp;&nbsp;&nbsp;");
                        		out.println(shipaddr.getZip() + "<BR>");
                        		out.println(shipaddr.getCountry() + "<BR>");
                        	}
                        %>

                    </td>
                </tr>

            </table>
            <BR>
        </form>
	<c:if test="${param['mail_status']!='1'}">
	<div align=center>
		<input type="button" value="Print" class="buttonleg" onclick="window.print()">&nbsp;&nbsp;
	</div>
	</c:if>
	</BODY>

</html>
