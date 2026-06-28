<%@ include file="/Header/TagHeader.jsp"%>
<html>
<head>
<title>RMA Registration</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>

<%@ page import="MSS.Query.M3300.shippingBeandetail" %>
<%@ page import="com.mitac.db.DBBean" %>
<%@ page import="com.mitac.utils.NullTranslator"%>
<%@ page import="MSS.Query.M3300.getRMAInfoBean"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.mitac.utils.ConfigSetfile" %>
<%@ page import="barcode.html.DragBarcode"%>
<%@ page import="com.mitac.struts.MSSAction" %>

 
<%
    /**
     * <p>Title:M3347 Register RMA </p> <p>Description: M3347 Web RMA Apply Success Page</p>
     * <p>Copyright: Copyright (c) 2004-9-21</p> <p>Company: </p>
     *
     * @author Lianfei
     * @version 1.0
     * @update date 15-10-2015
     */
%>
<style>
body{
	margin: 2px;
	padding: 2px;
}

span{
display: inline-block;
}

span.underLine {
    text-decoration: underline;
}

li
{
	list-style:disc;
	padding-top:10px;
}
div, ul
{
	padding: 10px 0px 10px 40px;
}

</style>
    </head>
    <%
    	String lang = MSSAction.getLang(request, session);
    	//check whether lang is cn or tw or en, if not, default is en.
    	String sLang = MSSAction.getSelectBoxLang(lang);

    	String rma_batch_sys_id = NullTranslator.convertNullIntoString(request.getParameter("rma_batch_sys_id"),
    		(String) request.getAttribute("rma_batch_sys_id"));
    	String tpm_id = NullTranslator.convertNullIntoString((String) request.getAttribute("tpm_id"),
    		request.getParameter("tpm_id"));
    	//account_name
    	//String account_name = NullTranslator.convertNullIntoString(request.getAttribute("account_name"),
    	//	(String) request.getParameter("account_name"));


    	if (rma_batch_sys_id.compareTo("") == 0 )
    		return;
    	
    	//prepare barcode
        DragBarcode dragBarcode = new DragBarcode();
        dragBarcode.setHeight(20);
        dragBarcode.setWidth(1);
        String barcodeHtml = dragBarcode.getHtmlCode(rma_batch_sys_id);
        //convert height:20;width:1; =>height:20px;width:1px;
        barcodeHtml=org.apache.commons.lang3.StringUtils.replace(barcodeHtml,"height:20;width:1;","height:20px;width:1px;");
        
        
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
           
            <div>
            &nbsp;&nbsp;<b><mtag:message key="WEB.DearCustomer"/></B><BR><BR>
            &nbsp;&nbsp;RMA#&nbsp;<B>${rmaInfo.RMA_LINE_SYS_ID}</B>&nbsp;<mtag:message key="WEB.Approve.Is"/>&nbsp;<B><mtag:message key="WEB.Approve.APPROVED"/></B> for 
            <B><c:if test="${rmaInfo.REQ_TYPE=='4'}">Advanced Exchange Buffer Swap</c:if>
            	<c:if test="${rmaInfo.REQ_TYPE=='7'}">Loan Unit Buffer Swap</c:if>
            </B>
            <BR>

            &nbsp;&nbsp;<mtag:message key="WEB.Approve.FollowIntru"/><BR>
	            

			<ul>
					<li>
					<c:if test="${rmaInfo.REQ_TYPE=='4'}">
					<b>Advanced Exchange Unit</b><br/>
						The new device unit provided is a long term replacement. You should return your faulty device with the same items received with your Advanced Exchange unit.
					</c:if>	 
					<c:if test="${rmaInfo.REQ_TYPE=='7'}">
					<b>Loan Unit</b><br/>
						The new device unit provided is a short term loan and all items issued must be returned to Getac fully working once your original device is repaired and returned to you. 
					</c:if>	 
					</li>
					<li><b>Return of Faulty Device</b><br/>
						Make sure to <span class="underLine">print and enclose a copy of this email in your box</span>. Pack the unit in its original box using the original packing materials.
						 If this is not possible, <span class="underLine">make sure the returned items are packaged securely to prevent damage in shipping.</span>
					</li>
					<li><b>Faulty Device Shipping address</b><br/>
						<span class="underLine">The collection of your faulty device will be arranged by Getac. Please ensure the address on the package must appear as listed below or the package.</span>
						Either "cut and paste" the address below to print it or re-create it exactly as it appears making sure to include your correct RMA #. 
					</li>					
				</ul>
             <BR>

            <%
                shippingBeandetail shipaddr = new shippingBeandetail();
                shipaddr.setSqladdr(NullTranslator.convertNullIntoString(rma_info[0].get("SHIPTO_SYS_ID"),""), sLang);
                shipaddr.setshippindetail();
                boolean flag = shipaddr.getHaveAddress();
            %>
            
			<div> 
            +---------------------------------------------+<BR>
            |&nbsp;&nbsp;<B><B>${rmaInfo.IS_URGENT}</B></B><BR>
            |&nbsp;&nbsp;<B><B>${orgInfo.COMPANY_NAME}</B></B><BR>
            |&nbsp;&nbsp;<B><mtag:message key="WEB.SERVICEDEPARTMENT"/> [RMA#:&nbsp;<%=rma_batch_sys_id%>]</B><BR>
            <c:if test="${not empty orgInfo.ADDRL1}">
            |&nbsp;&nbsp;<B>${orgInfo.ADDRL1}</B>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=barcodeHtml%><BR>
            </c:if>
            
            <c:if test="${not empty orgInfo.ADDRL2}">
            |&nbsp;&nbsp;<B>${orgInfo.ADDRL2}</B><BR>
            </c:if>
            
            <c:if test="${not empty orgInfo.CITY or not empty orgInfo.POSTCODE or not empty orgInfo.STATE}">
            |&nbsp;&nbsp;<B>${orgInfo.CITY}&nbsp;&nbsp;&nbsp;${orgInfo.STATE}&nbsp;&nbsp;&nbsp;${orgInfo.POSTCODE}</B><BR>
            </c:if>
            
            <c:if test="${not empty orgInfo.COUNTRY}">
            |&nbsp;&nbsp;<B>${orgInfo.COUNTRY}</B><BR>
            </c:if>
     
            <c:if test="${not empty orgInfo.CONTACT_FIRNAME}">
            |&nbsp;&nbsp;<B>ATTN: ${orgInfo.CONTACT_FIRNAME}</B><BR>
            </c:if>
            
            <c:if test="${not empty orgInfo.TELEPHONE}">
            |&nbsp;&nbsp;<B>TEL: ${orgInfo.TELEPHONE}</B><BR>
            </c:if>
            +---------------------------------------------+<BR>
           </div> 
            <c:if test="${not empty orgInfo.ORG_TEL}">
            <BR>
            <div>
            
            <mtag:message key="WEB.Approve.Tip5"/>
            <br>
            <br>
            <mtag:message key="WEB.Approve.Department"/> <br>
            <mtag:message key="WEB.Approve.Hotline"/>:  ${orgInfo.ORG_TEL} <br>
            <mtag:message key="WEB.Email"/>: ${orgInfo.ORG_MAIL}<br/>
            <br />
             <mtag:message key="WEB.Approve.Tip6"/>
			</div>
            <BR/>
            </c:if>
            <br />
            <div>
            <B><mtag:message key="WEB.Approve.RegDetail"/>:</B><BR><br>
            <table style="width:600px; border-width:1px; border-style:solid" >

                <tr>
                    <td width="25%">RMA <mtag:message key="WEB.Approve.Group"/>:</td>
                    <td width="25%">${rmaInfo.RETURNBY}</td>
                    <td width="25%">Getac <mtag:message key="WEB.Approve.Category"/>:</td>
                    <td width="25%">${rmaInfo.MITAC_CATEGORY}</td>
                </tr>
                <tr>
                    <td width="25%">Getac <mtag:message key="WEB.Model"/>:</td>
                    <td width="25%">${rmaInfo.MITAC_MODEL}</td>
                    <td width="25%">Getac <mtag:message key="WEB.PartNumber"/>:</td>
                    <td width="25%">${rmaInfo.MITAC_PN}</td>
                </tr>
                <tr>
                    <td width="25%">Getac <mtag:message key="WEB.Serial_Number"/>:</td>
                    <td width="25%">${rmaInfo.SERIAL_NUMBER}</td>
                    <td width="25%"><mtag:message key="WEB.SwapDeliveryTimeSlot"/>:</td>
                    <td width="25%">${rmaInfo.LEG1_APPOINT_TIME_SLOT}</td>

                </tr>

                <tr>
                    <td width="25%"> <mtag:message key="WEB.CustomerSerailNo"/>:</td>
                    <td width="25%">${rmaInfo.CUSTOMER_SN}</td>
                    <td width="25%"> <mtag:message key="WEB.CustomerReferenceNumber"/>:</td>
                    <td width="25%">${rmaInfo.CUSTOMER_TRACK_NUM}</td>
                </tr>

                <tr>
                    <td width="25%"><mtag:message key="WEB.Symptom"/>:</td>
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
                    <td width="25%"><mtag:message key="WEB.Accessories"/>:</td>
                    <td colspan="3">
  					<c:if test="${not empty accList}">
						<c:forEach items="${accList}" var="item">
							${item.PART},
						</c:forEach>
					</c:if>
                    </td>
                </tr>

			<tr>
				<td width="25%"><mtag:message key="WEB.WarrantyStatus" />:</td>
				<td width="25%">${rmaInfo.APPROVEIOW}</td>
				<td width="25%"><mtag:message key="WEB.ReIm" />:</td>
				<td width="25%">
					<c:if test="${rmaInfo.RE_IMAGE=='1'}">
						<mtag:message key="WEB.YES" />
					</c:if> 
					<c:if test="${rmaInfo.RE_IMAGE=='0'}">
						<mtag:message key="WEB.NO" />
					</c:if>
				</td>
			</tr>

			<tr>
				<td width="25%"><mtag:message key="WEB.ReturnAddress" />:</td>
				<td colspan="3">
					<%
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
		</div>
		</div>
            <BR>
          
        </form>
	<c:if test="${param['mail_status']!='1'}">
	<div align=center>
		<input type="button" value="Print" class="buttonleg" onclick="window.print()">&nbsp;&nbsp;
	</div>
	</c:if>
	</BODY>

</html>
