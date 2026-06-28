<%@ include file="/Header/TagHeader.jsp"%>
<html lang="en">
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
}
		.normalText {
			font-family: "Arial", "Helvetica", "sans-serif";
    		font-size: 12px;
		}
		.blueText{
			color: #0000DD;
		}
		.quarterTd{
			width: 25%;
		}

		td{
			padding: 2px;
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
    	String approval_status = NullTranslator.convertNullIntoString(request.getParameter("approval_status"),
    		(String) request.getAttribute("approval_status"));
    	//account_name
    	String account_name = NullTranslator.convertNullIntoString(request.getAttribute("account_name"),
    		(String) request.getParameter("account_name"));


    	if (rma_batch_sys_id.compareTo("") == 0 || approval_status == null)
    		return;
    	
    	DBBean db = DBBean.createInstance();
    	db.getConnection();

    	getRMAInfoBean gri = new getRMAInfoBean();
    	gri.setRmaBatchSysId(rma_batch_sys_id);
    	Hashtable[] rma_info = gri.getRMAInfoUtil(db, "dd-MON-yyyy", sLang);
    	if(null==rma_info)
    	{
    		db.closeConnection();
    		return;
    	}
    	
    	request.setAttribute("rmaInfo", rma_info[0]);
   		com.mitac.utils.ConfigSet configSet = new com.mitac.utils.ConfigSet();
   		Hashtable org_info = null;
   		String returnToTpmAddressId = NullTranslator.avoidNull(rma_info[0].get("RETURN_TO_TPM_ADDRESS_ID"));
   		if(null!=returnToTpmAddressId && !returnToTpmAddressId.isEmpty()){
   			org_info = gri.getReturnToTpmAddress(db, returnToTpmAddressId ,sLang);
   		}else{
   	   		if(null!=tpm_id && !tpm_id.isEmpty())
   	   			org_info=gri.getTPMInfo(db, tpm_id,sLang);
   	   			//org_info=gri.getTPMInfo(db, tpm_id,sLang, NullTranslator.avoidNull(rma_info[0].get("SHIPTO_SYS_ID")),rma_batch_sys_id);
   		}
   		request.setAttribute("orgInfo", org_info);//set it into request so it can be used by EL
   		
   		Hashtable[] itemList = gri.getItemHash(rma_info[0].get("RMA_LINE_SYS_ID").toString(), db, sLang);
   		if(itemList!=null)
   			request.setAttribute("accList", itemList);
    		
    		
    %> 
    <BODY >
        <form name="frmprint">
            <%
                if (approval_status.compareTo("1") == 0)
                {
            %>

            <span class="normalText">&nbsp;&nbsp;<b><mtag:message key="WEB.DearCustomer"/></B><BR><BR></span>
            &nbsp;&nbsp;RMA#&nbsp;<B><span class="blueText">${rmaInfo.RMA_LINE_SYS_ID}</span>
                </B>&nbsp;<mtag:message key="WEB.Approve.Is"/>&nbsp;<B><mtag:message key="WEB.Approve.APPROVED"/></B>
                <mtag:message key="WEB.Approve.EffectiveUntil"/> <B>${rmaInfo.LAST_DATE}.</B>
                <mtag:message key="WEB.Approve.AutoRefused"/><BR><BR>

                <%
                shippingBeandetail shipaddr = new shippingBeandetail();
                shipaddr.setSqladdr(NullTranslator.convertNullIntoString(rma_info[0].get("SHIPTO_SYS_ID"),""), sLang);
                shipaddr.setshippindetail();
                boolean flag = shipaddr.getHaveAddress();
                %>
            <c:if test="${rmaInfo.DEPOT_SYS_ID!='com0025056'}">
                &nbsp;&nbsp;<mtag:message key="WEB.Approve.FollowIntru"/><BR><BR>
                &nbsp;&nbsp;1. <B><mtag:message key="WEB.Approve.Packaging"/></B><BR>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<mtag:message key="WEB.Approve.MakeSure"/> <span style="text-decoration:underline;"><mtag:message key="WEB.Approve.PrintCopy"/></span><mtag:message key="WEB.Approve.BatteryPack"/>
                <mtag:message key="WEB.Approve.Tip1"/> <span style="text-decoration:underline;"><mtag:message key="WEB.Approve.Tip2"/></span><BR><BR>

                &nbsp;&nbsp;2. <B><mtag:message key="WEB.Shipping"/></B><BR>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<mtag:message key="WEB.Approve.ShippingNotes"/><BR><BR>

                &nbsp;&nbsp;3. <B><mtag:message key="WEB.Approve.ShipAddr"/></B><BR>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <span style="text-decoration:underline;"><mtag:message key="WEB.Approve.Tip3"/></span>
                    <mtag:message key="WEB.Approve.Tip4"/>
                <BR>

                <span class="normalText">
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
                <c:if test="${not empty orgInfo.E_MAIL}">
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>eMail: ${orgInfo.E_MAIL}</B>
                    <BR>
                </c:if>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|<BR>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+<BR>
                </span>
                <c:if test="${not empty orgInfo.ORG_TEL}">
                    <BR>
                    <span class="normalText">
                        <mtag:message key="WEB.Approve.Tip5"/>
                    </span><br>
                    <br>
                    <span class="normalText"><mtag:message key="WEB.Approve.Department"/></span> <br>
                    <span class="normalText"><mtag:message key="WEB.Approve.Hotline"/>:  ${orgInfo.ORG_TEL} </span><br>
                    <span class="normalText"><mtag:message key="WEB.Email"/>: ${orgInfo.ORG_MAIL}</span><br/>
                    <br />
                    <span class="normalText"> <mtag:message key="WEB.Approve.Tip6"/></span>

                    <BR>
                </c:if>
            </c:if>
            <c:if test="${rmaInfo.DEPOT_SYS_ID=='com0025056'}">
                <span class="normalText"> <mtag:message key="WEB.BESTCOM.SHIP_CONTACT"/></span>

            </c:if>

            <br />
            <span class="blueText"><B><mtag:message key="WEB.Approve.RegDetail"/>:</B></span><BR><br>
            <table style="width:600px; border-width:1px; border-style:solid" >

                <tr>
                    <td class="quarterTd"><span class="blueText">RMA <mtag:message key="WEB.Approve.Group"/>:</span></td>
                    <td class="quarterTd">${rmaInfo.RETURNBY}</td>
                    <td class="quarterTd"><span class="blueText">Getac <mtag:message key="WEB.Approve.Category"/>:</span></td>
                    <td class="quarterTd">${rmaInfo.MITAC_CATEGORY}</td>
                </tr>
                <tr>
                    <td ><span class="blueText">Getac <mtag:message key="WEB.Model"/>:</span></td>
                    <td >${rmaInfo.MITAC_MODEL}</td>
                    <td ><span class="blueText">Getac <mtag:message key="WEB.PartNumber"/>:</span></td>
                    <td >${rmaInfo.MITAC_PN}</td>
                </tr>
                <tr>
                    <td ><span class="blueText">Getac <mtag:message key="WEB.Serial_Number"/>:</span></td>
                    <td  colspan ="3">${rmaInfo.SERIAL_NUMBER}</td>

                </tr>

                <tr>
                    <td ><span class="blueText"> <mtag:message key="WEB.CustomerSerailNo"/>:</span></td>
                    <td >${rmaInfo.CUSTOMER_SN}</td>
                    <td ><span class="blueText"> <mtag:message key="WEB.CustomerReferenceNumber"/>:</span></td>
                    <td >${rmaInfo.CUSTOMER_TRACK_NUM}</td>
                </tr>

                <tr>
                    <td ><span class="blueText"><mtag:message key="WEB.Symptom"/>:</span></td>
                    <td colspan="3">
                        ${rmaInfo.SYMPTOM_CODE_1}<br>
                        ${rmaInfo.SYMPTOM_DESC}</td>
                </tr>
                <tr>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                </tr>
                <tr>
                    <td ><span class="blueText"><mtag:message key="WEB.Accessories"/>:</span></td>
                    <td colspan="3">
  					<c:if test="${not empty accList}">
						<c:forEach items="${accList}" var="item">
							${item.PART},
						</c:forEach>
					</c:if>
                    </td>
                </tr>
                <tr>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                </tr>



                <tr>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                </tr>
    <tr>
     <td ><span class="blueText"><mtag:message
        key="WEB.WarrantyStatus" />:</span></td>
     <td >${rmaInfo.APPROVEIOW}</td>
     <td ><span class="blueText"><mtag:message
        key="WEB.ReIm" />:</span></td>
     <td >
     <c:if test="${rmaInfo.RE_IMAGE=='1'}">
     <mtag:message key="WEB.YES"/>
     </c:if>
     <c:if test="${rmaInfo.RE_IMAGE=='0'}">
      <mtag:message key="WEB.NO"/>
     </c:if>
       </td>    
    </tr>

      <tr>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                </tr>

                <tr>
                    <td ><span class="blueText"><mtag:message key="WEB.ReturnAddress"/>:</span></td>
                    <td colspan="3">
                        <%
                            if (flag)
                            {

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
            else
            {
            %>
            <span class="blueText"><mtag:message key="WEB.M3343RMASubmit.1"/>&nbsp;&nbsp;<B><%=account_name%></B>,</span><BR>
            <BR>
            <span class="normalText">&nbsp;&nbsp;RMA#&nbsp;<B>${rmaInfo.RMA_LINE_SYS_ID}</B>&nbsp;<mtag:message key="WEB.Approve.Is"/>
            <span class="blueText"><B><mtag:message key="WEB.Approve.Registered"/></B></span> <mtag:message key="WEB.Approve.Tip8"/> </span><BR><br>
            <Br>
            <span class="normalText">&nbsp;&nbsp;<mtag:message key="WEB.Approve.Tip5"/>
            </span> <Br>
            <BR>
            <span class="normalText">&nbsp;&nbsp;<mtag:message key="WEB.Approve.Department"/></span> <Br>
            <span class="normalText">&nbsp;&nbsp;<mtag:message key="WEB.Approve.Hotline"/>:  x <%=configSet.getConfig("GUSA_SERVICE_EXT2")%></span> <Br>
            <span class="normalText">&nbsp;&nbsp;<mtag:message key="WEB.Email"/>:  <%=configSet.getConfig("customerSupporter")%> </span><Br>
            <span class="normalText">&nbsp;&nbsp;<mtag:message key="WEB.RegisterRMA"/>: http://rma.getac.com</span><Br>

            <br />
            <span class="blueText"><B><mtag:message key="WEB.Approve.RegDetail"/>:</B></span><BR><br>
                

            <table style="width:600px; border-width:1px; border-style:solid" >
                <tr>
                    <td  colspan="3"><span class="blueText">Getac <mtag:message key="WEB.Invoice"/>#:</span></td>
                    <td >${rmaInfo["INVOICE#"]} </td>
                </tr>
                <tr>
                    <td ><span class="blueText">RMA <mtag:message key="WEB.Approve.Group"/>:</span></td>
                    <td >${rmaInfo.RETURNBY}</td>
                    <td ><span class="blueText">Getac <mtag:message key="WEB.Approve.Category"/>:</span></td>
                    <td >${rmaInfo.MITAC_CATEGORY}</td>
                </tr>
                <tr>
                    <td ><span class="blueText">Getac <mtag:message key="WEB.Model"/>#:</span></td>
                    <td >${rmaInfo.MITAC_MODEL}</td>
                    <td ><span class="blueText">Getac <mtag:message key="WEB.PN"/>#:</span></td>
                    <td >${rmaInfo.MITAC_PN}</td>
                </tr>
                <tr>
                    <td ><span class="blueText">Getac <mtag:message key="WEB.SN"/>#:</span></td>
                    <td  colspan="3">${rmaInfo.SERIAL_NUMBER}</td>
                </tr>
                <tr>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                </tr>

                <tr>
                    <td ><span class="blueText"><mtag:message key="WEB.ProbDesc"/>:</span></td>
                    <td colspan="3">
                        ${rmaInfo.SYMPTOM_CODE_1}<br>
                        ${rmaInfo.SYMPTOM_DESC}</td>
                </tr>
                <tr>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                </tr>
                <tr>
                    <td ><span class="blueText"><mtag:message key="WEB.Approve.Accessories"/>:</span></td>
                    <td colspan="3">
                    <c:if test="${not empty accList}">
						<c:forEach items="${accList}" var="item">
							${item.PART},
						</c:forEach>
					</c:if>
					</td>
                </tr>
                <tr>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                </tr>
                <tr>
                    <td ><span class="blueText"><mtag:message key="WEB.InWarranty"/>?:</span></td>
                    <td  colspan="3">${rmaInfo.APPROVEIOW} </td>
                </tr>
                <tr>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                    <td >&nbsp;</td>
                </tr>
                <tr>
                    <td ><span class="blueText"><mtag:message key="WEB.CustomerName"/>:</span></td>
                    <td  >${rmaInfo.ORG_ENG_NAME}</td>
                    <td ><span class="blueText"><mtag:message key="WEB.Country"/>:</span></td>
                    <td >${rmaInfo.COUNTRYNAME}</td>
                </tr>
            </table>
            <BR>

            <%
                        }
                db.closeConnection();
            %>
        </form>
	<c:if test="${param['mail_status']!='1'}">
	<div align=center>
		<input type="button" value="Print" class="buttonleg" onclick="window.print()">&nbsp;&nbsp;
	</div>
	</c:if>
	</BODY>

</html>
