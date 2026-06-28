<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="/WEB-INF/struts-logic.tld" prefix="logic" %>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean" %>
<%@ taglib uri="/WEB-INF/struts-html.tld" prefix="html" %>
<%@ page import="MSS.Query.M3300.shippingBeandetail" %>
<%@ page import="com.mitac.struts.MSSAction" %>
<%@ page import="com.mitac.db.DBBean" %>
<%@ page import="com.mitac.utils.NullTranslator"%>
<%@ page import="MSS.Query.M3300.getRMAInfoBean"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="MSS.Query.selListBean"%>
<%@ page import="com.mitac.utils.ConfigSetfile" %>
<%@page import="barcode.html.DragBarcode"%>
<%@ page import="com.getac.gss.service.rma.RMAQueryBean" %>
<%@ page import="java.util.Map"%>
<%@taglib uri="/WEB-INF/mitac-tag.tld" prefix="mtag"%>
<%@ include file="/Header.jsp"%>
<%
    DragBarcode dragBarcode = new DragBarcode();
    dragBarcode.setHeight(20);
    dragBarcode.setWidth(1);
%>


<html:html>
    <head>
        <title>
            RMA Approval Mail
        </title>

        <script  type="text/javascript">
            function getSn_detail() {
                var rma_no = document.all.rma_no.value;
                window.open('/MSS/Barcode/mail.jsp?rma_no=' + rma_no, 'index');
            }
        </script>
    </head>
    <%  
    	String lang = MSSAction.getLang(request,session);
        //check whether lang is cn or tw or en, if not, default is en.
		String sLang=MSSAction.getSelectBoxLang(lang);

        DBBean db = DBBean.createInstance();
        db.getConnection();
        String rma_batch_sys_id = NullTranslator.convertNullIntoString(
            request.getParameter("rma_batch_sys_id"),
            (String) request.getAttribute("rma_batch_sys_id"));

        String mail_status = NullTranslator.avoidNull(request.getParameter("mail_status"));


        if (rma_batch_sys_id.compareTo("") != 0)
        {
            getRMAInfoBean gri = new getRMAInfoBean();
            gri.setRmaBatchSysId(rma_batch_sys_id);
            Hashtable<String,Object>[] rma_info = gri.getRMAInfoUtil(db, "dd-MON-yyyy", sLang);
            if (rma_info != null)
            {
//                String pickUpAddressId = (String) rma_info[0].get("PICKUP_ADDRESS_ID");
//                Hashtable pickUpInfo = gri.getAddressByAddrID(db, pickUpAddressId);

    %>
    <BODY >
        <form name="frmprint">

            &nbsp;&nbsp;<b><mtag:message key="WEB.DearCustomer"/></B><BR><BR>
            &nbsp;&nbsp;RMA#&nbsp;<B><font color="blue"><%=rma_info[0].get("RMA_LINE_SYS_ID")%></font></B>&nbsp;<mtag:message key="WEB.Approve.Is"/>&nbsp;<B>WAITING TO APPROVE for Collection and Return Service</B> <mtag:message key="WEB.Approve.EffectiveUntil"/> <B><%=rma_info[0].get("LAST_DATE")%>.</B><br/>
            &nbsp;&nbsp;Getac Service Center already knows this case, but you can contact Service Manager at anytime. 
            <BR><BR>
             



            <%
                shippingBeandetail shipaddr = new shippingBeandetail();
                shipaddr.setSqladdr(NullTranslator.convertNullIntoString(
                    rma_info[0].get("SHIPTO_SYS_ID"),
                    ""), sLang);
                shipaddr.setshippindetail();
                boolean flag = shipaddr.getHaveAddress();
            %>
            <br>
            <%
            	RMAQueryBean rmaQuery = new RMAQueryBean();
            	String depotSysId = NullTranslator.avoidNull(rma_info[0].get("DEPOT_SYS_ID"));
            	String groId = rmaQuery.getGroIdByDepotSysId(db, depotSysId);
            	Map <String,Object> contactInfo = rmaQuery.getOrgDefaultAddress(groId, "2", db);
            	
            %>
            <FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+</FONT><BR>
            <FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<FONT face=Arial size=3><B>Getac Contact Details:</B></FONT></FONT><BR>
            <FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<%=contactInfo!=null?NullTranslator.avoidNull(contactInfo.get("CONTACT_FIRNAME")):"Stephen Shi"%></FONT><BR>
            <FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;Tel: <%=contactInfo!=null?NullTranslator.avoidNull(contactInfo.get("TELEPHONE")):"+44 01952 207223"%></FONT><BR>
            <FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;Tel Email <%=contactInfo!=null?NullTranslator.avoidNull(contactInfo.get("E_MAIL")):"stephen.shi@getac.com"%></FONT><BR>
            <FONT face=Arial size=3>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+</FONT><BR>
            
            <br />
            <FONT face=Arial size=3 color="blue"><B><mtag:message key="WEB.Approve.RegDetail"/>:</B></FONT><br><br>
            <table  style="border-spacing: 0px; width: 600px; margin-right: auto; margin-left: auto;"  border="1"  >

                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue">RMA <mtag:message key="WEB.Approve.Group"/>:</FONT></td>
                    <td width="25%"><%=NullTranslator.convertNullIntoString(rma_info[0].get("RETURNBY"), "")%></td>
                    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Approve.Category"/>:</FONT></td>
                    <td width="25%"><%=(String) rma_info[0].get("MITAC_CATEGORY")%></td>
                </tr>
                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Model"/>:</FONT></td>
                    <td width="25%"><%=(String) rma_info[0].get("MITAC_MODEL")%></td>
                    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.PartNumber"/>:</FONT></td>
                    <td width="25%"><%=(String) rma_info[0].get("MITAC_PN")%></td>
                </tr>
                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue">Getac <mtag:message key="WEB.Serial_Number"/>:</FONT></td>
                    <td width="25%" colspan ="3"><%=(String) rma_info[0].get("SERIAL_NUMBER")%></td>

                </tr>

                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue"> <mtag:message key="WEB.CustomerSerailNo"/>:</FONT></td>
                    <td width="25%"><%=(String) rma_info[0].get("CUSTOMER_SN")%></td>
                    <td width="25%"><FONT face=Arial size=2 color="blue"> <mtag:message key="WEB.CustomerReferenceNumber"/>:</FONT></td>
                    <td width="25%"><%=(String) rma_info[0].get("CUSTOMER_TRACK_NUM")%></td>
                </tr>

                <tr>
                    <td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message key="WEB.Symptom"/>:</FONT></td>
                    <td colspan="3"> 
                        <%=(String) rma_info[0].get("SYMPTOM_CODE_1")%><br>
                        <%=(String) rma_info[0].get("SYMPTOM_DESC")%>
                    </td>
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
                        <%
                        Hashtable<String,Object>[] itemList = gri.getItemHash(rma_info[0].get("RMA_LINE_SYS_ID").toString(), db, sLang);
                        
                            if (itemList != null)
                            {
                                for (int i = 0; i < itemList.length; i++)
                                {
                                    out.println(itemList[i].get("PART").toString() + ",");
                                }
                            }
                        %>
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
						<td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message
									key="WEB.WarrantyStatus" />:</FONT></td>
						<td width="25%"><%=NullTranslator.convertNullIntoString(
								rma_info[0].get("APPROVEIOW"), "")%></td>
						<td width="25%"><FONT face=Arial size=2 color="blue"><mtag:message
								key="WEB.ReIm" />:</FONT></td>
						<td width="25%">
						<%
						String  re=NullTranslator.convertNullIntoString(
								rma_info[0].get("RE_IMAGE"), "");
						if(re.equals("1")){
						%>
						<mtag:message key="WEB.YES"/>
						<% 	
						}else if(re.equals("0")){
						%>
						<mtag:message key="WEB.NO"/>
						 <% 
						 } 
						 %>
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
                            if (flag)
                            {//RETURN ADDRESS

                                out.println(shipaddr.getFirstname()
                                    + "&nbsp;&nbsp;" + shipaddr.getSurname() + "<BR>");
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
            <%


                    }
                }
                db.closeConnection();
            %>
        </form>
        <%
            if (!mail_status.equalsIgnoreCase("1"))
            {
        %>
        <div align=center>
            <input type="button" value="Print" onclick="window.print()">&nbsp;&nbsp;
        </div>
        <%    }
        %>
    </html:html>
