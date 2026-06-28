<%@ include file="/Header/TagHeader.jsp"%>
<html lang="en">
<head>
<title>CAR RMA</title>
<%@ include file="/Header/StyleJSHeader.jsp"%>

<%@ page import="MSS.Query.M3300.shippingBeandetail"%>
<%@ page import="com.mitac.db.DBBean"%>
<%@ page import="com.mitac.utils.NullTranslator"%>
<%@ page import="MSS.Query.M3300.getRMAInfoBean"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.mitac.utils.ConfigSetfile"%>
<%@page import="barcode.html.DragBarcode"%>
<%@ page import="com.mitac.struts.MSSAction"%>

<%
	//prepare barcode bean
	DragBarcode dragBarcode = new DragBarcode();
	dragBarcode.setHeight(20);
	dragBarcode.setWidth(1);

	//get language
	String lang = MSSAction.getLang(request, session);
	//check whether lang is cn or tw or en, if not, default is en.
	String sLang = MSSAction.getSelectBoxLang(lang);

	String rma_batch_sys_id = NullTranslator.convertNullIntoString(request.getParameter("rma_batch_sys_id"),
		(String) request.getAttribute("rma_batch_sys_id"));
	if (rma_batch_sys_id.compareTo("") == 0)
		return;
	DBBean db = DBBean.createInstance();
	db.getConnection();


	String tpm_id = NullTranslator.convertNullIntoString((String) request.getAttribute("tpm_id"),request.getParameter("tpm_id"));

	getRMAInfoBean gri = new getRMAInfoBean();
	gri.setRmaBatchSysId(rma_batch_sys_id);
	Hashtable[] rma_info = gri.getRMAInfoUtil(db, "dd-MON-yyyy", sLang);
	if (rma_info == null)
	{
		db.closeConnection();
		return;
	}
	
	String pickUpAddressId = (String) rma_info[0].get("PICKUP_ADDRESS_ID");
	Hashtable pickUpInfo = gri.getAddressByAddrID(db, pickUpAddressId);
	Hashtable org_info = gri.getTPMInfo(db, tpm_id, sLang);
	//Hashtable org_info = gri.getTPMInfo(db, tpm_id,sLang, NullTranslator.avoidNull(rma_info[0].get("SHIPTO_SYS_ID")),rma_batch_sys_id);
	Hashtable[] itemList = gri.getItemHash(rma_info[0].get("RMA_LINE_SYS_ID").toString(), db, sLang);
	db.closeConnection();
	
	request.setAttribute("rmaInfo", rma_info[0]);
	request.setAttribute("pickupInfo", pickUpInfo);
	request.setAttribute("orgInfo", org_info);
	String logistics = NullTranslator.avoidNull(rma_info[0].get("UPS_PRN")).startsWith("1Z")?"UPS":"DHL";
	request.setAttribute("logistics", logistics);
	if(itemList!=null)
		request.setAttribute("accList", itemList);
%>
	<style>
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
		body {
			margin: 8px;
		}
		td{
			padding: 2px;
		}

	</style>
</head>
<BODY>
	<form name="frmprint">

		<span class="normalText"> &nbsp;&nbsp;<b><mtag:message key="WEB.DearCustomer" /></B><BR></span>
		<BR> &nbsp;&nbsp;RMA#&nbsp;<B><span class="blueText">${rmaInfo.RMA_LINE_SYS_ID}</span></B>&nbsp;<mtag:message key="WEB.Approve.Is" />&nbsp;
			<B><mtag:message key="WEB.Approve.APPROVED" /></B> <mtag:message
				key="WEB.Approve.EffectiveUntil" /> <B>${rmaInfo.LAST_DATE}.</B><br /> &nbsp;&nbsp;
            <mtag:message key="WEB.Approve.CollectNotice" />
			<mtag:message key="WEB.Approve.MakeSure"/> <span style="text-decoration:underline;">
			<mtag:message key="WEB.Approve.PrintCopy"/></span><mtag:message key="WEB.Approve.BatteryPack"/>
			<mtag:message key="WEB.Approve.Tip1"/> <span style="text-decoration:underline;"><mtag:message key="WEB.Approve.Tip2"/></span><BR><BR>

 			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+<BR> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>Pick Up Address:</B><BR>
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<BR> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B><B>${pickupInfo.COMPANY_NAME}</B></B><BR> <c:if
				test="${not empty pickupInfo.CONTACT_FIRNAME}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${pickupInfo.CONTACT_FIRNAME}</B>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <BR>
			</c:if> <c:if test="${not empty pickupInfo.ADDRL1}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${pickupInfo.ADDRL1}</B>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <BR>
			</c:if> <c:if test="${not empty pickupInfo.ADDRL2}">
              
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${pickupInfo.ADDRL2}</B>
				<BR>
			</c:if> <c:if test="${not empty pickupInfo.CITY or not empty pickupInfo.POSTCODE or not empty pickupInfo.STATE}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${pickupInfo.CITY}&nbsp;&nbsp;&nbsp;${pickupInfo.STATE}&nbsp;&nbsp;&nbsp;${pickupInfo.POSTCODE}</B>
				<BR>
			</c:if> <c:if test="${not empty pickupInfo.COUNTRY}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${pickupInfo.COUNTRY}</B>
				<BR>
			</c:if> <c:if test="${not empty pickupInfo.TELEPHONE}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;
            <B> Tel:${pickupInfo.TELEPHONE}&nbsp; /Mobile:&nbsp;${pickupInfo.CELL_PHONE} </B>
				<br />
			</c:if> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+<BR>
			The ${logistics} Tracking Number to pick is: &nbsp;&nbsp;<B><span class="blueText" >${rmaInfo.UPS_PRN}</span></b>,<br />
			Your RMA will be sent to: <br /> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+<BR> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B><B>${orgInfo.COMPANY_NAME}</B></B><BR>
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B><mtag:message key="WEB.SERVICEDEPARTMENT" /> </B><BR> <c:if test="${not empty orgInfo.ADDRL1}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${orgInfo.ADDRL1}</B>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=dragBarcode.getHtmlCode(rma_batch_sys_id)%><BR>
			</c:if> <c:if test="${not empty orgInfo.ADDRL2}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${orgInfo.ADDRL2}</B>
				<BR>
			</c:if> <c:if test="${not empty orgInfo.CITY or not empty orgInfo.POSTCODE or not empty orgInfo.STATE}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${orgInfo.CITY}&nbsp;&nbsp;&nbsp;${orgInfo.STATE}&nbsp;&nbsp;&nbsp;${orgInfo.POSTCODE}</B>
				<BR>
			</c:if> <c:if test="${not empty orgInfo.COUNTRY}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>${orgInfo.COUNTRY}</B>
				<BR>
			</c:if> <c:if test="${not empty orgInfo.CONTACT_FIRNAME}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>ATTN: ${orgInfo.CONTACT_FIRNAME}</B>
				<BR>
			</c:if> <c:if test="${not empty orgInfo.TELEPHONE}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>TEL: ${orgInfo.TELEPHONE}</B>
				<BR>
			</c:if> <c:if test="${not empty orgInfo.CELL_PHONE}">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>Mobile/Cell: ${orgInfo.CELL_PHONE}</B>
				<BR>
			</c:if>
			<c:if test="${not empty orgInfo.E_MAIL}">
				&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|&nbsp;&nbsp;<B>eMail: ${orgInfo.E_MAIL}</B>
				<BR>
			</c:if>
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;+---------------------------------------------+<BR>

		<c:if test="${pickupInfo.COUNTRY =='SWITZERLAND' or pickupInfo.COUNTRY =='NORWAY' or (orgInfo.COUNTRY=='UK' and pickupInfo.COUNTRY!='UK') }">
			<br/><br/>Please download <a style="color:blue;" href="https://rma.getac.com/MSS/jsCommonAction.do?method=printPI&funcId=M7970_PRINT_CAR_PI&rmaLineSysId=${rmaInfo.RMA_LINE_SYS_ID}">
			<b><mtag:message key="WEB.M3340CREATEPACRMASUCCESS.PROFORMA_INVOICE"/></b></a> to process custom.
			<br><br> 
		</c:if>
		<span class="blueText"><B><mtag:message key="WEB.Approve.RegDetail" />:</B></span><BR>
			
		<br>
		<table style="width: 600px; border-width: 1px; border-style: solid">

			<tr>
				<td class="quarterTd"><span class="blueText">RMA <mtag:message key="WEB.Approve.Group" />:
				</span></td>
				<td class="quarterTd">${rmaInfo.RETURNBY}</td>
				<td class="quarterTd"><span class="blueText">Getac <mtag:message key="WEB.Approve.Category" />:
				</span></td>
				<td class="quarterTd">${rmaInfo.MITAC_CATEGORY}</td>
			</tr>
			<tr>
				<td ><span class="blueText">Getac <mtag:message key="WEB.Model" />:
				</span></td>
				<td >${rmaInfo.MITAC_MODEL}</td>
				<td ><span class="blueText">Getac <mtag:message key="WEB.PartNumber" />:
				</span></td>
				<td >${rmaInfo.MITAC_PN}</td>
			</tr>
			<tr>
				<td ><span class="blueText">Getac <mtag:message key="WEB.Serial_Number" />:
				</span></td>
				<td  colspan="3">${rmaInfo.SERIAL_NUMBER}</td>

			</tr>

			<tr>
				<td ><span class="blueText"> <mtag:message key="WEB.CustomerSerailNo" />:
				</span></td>
				<td >${rmaInfo.CUSTOMER_SN}</td>
				<td ><span class="blueText"> <mtag:message key="WEB.CustomerReferenceNumber" />:
				</span></td>
				<td >${rmaInfo.CUSTOMER_TRACK_NUM}</td>
			</tr>

			<tr>
				<td ><span class="blueText"><mtag:message key="WEB.Symptom" />:</span></td>
				<td colspan="3">${rmaInfo.SYMPTOM_CODE_1}<br> ${rmaInfo.SYMPTOM_DESC}
				</td>
			</tr>
			<tr>
				<td >&nbsp;</td>
				<td >&nbsp;</td>
				<td >&nbsp;</td>
				<td >&nbsp;</td>
			</tr>
			<tr>
				<td ><span class="blueText"><mtag:message key="WEB.Accessories" />:</span></td>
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
				<td ><span class="blueText"><mtag:message key="WEB.WarrantyStatus" />:</span></td>
				<td >${rmaInfo.APPROVEIOW}</td>
				<td ><span class="blueText"><mtag:message key="WEB.ReIm" />:</span></td>
				<td ><c:if test="${rmaInfo.RE_IMAGE=='1'}">
						<mtag:message key="WEB.YES" />
					</c:if> <c:if test="${rmaInfo.RE_IMAGE=='0'}">
						<mtag:message key="WEB.NO" />
					</c:if></td>
			</tr>
			<tr>
				<td >&nbsp;</td>
				<td >&nbsp;</td>
				<td >&nbsp;</td>
				<td >&nbsp;</td>
			</tr>

			<tr>
				<td ><span class="blueText">After Repaired &nbsp;<mtag:message key="WEB.ReturnAddress" />:
				</span></td>
				<td colspan="3">
					<%
			 			shippingBeandetail shipaddr = new shippingBeandetail();
			 			shipaddr.setSqladdr(NullTranslator.convertNullIntoString(rma_info[0].get("SHIPTO_SYS_ID"), ""),sLang);
			 			shipaddr.setshippindetail();
			 			boolean flag = shipaddr.getHaveAddress(); 
						if (flag)
						{//RETURN ADDRESS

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
