<%@ include file="/Header/TagHeader.jsp"%>
<%@ page import="com.mitac.utils.*"%>
<%@ page import="java.util.*"%>
<%@ page import="com.mitac.db.DBBean"%>
<html>
<head>
<title>MenuInstruction</title>
<%@ include file="/Header.jsp"%>
<script type="text/javascript">
if("undefined"==typeof(jQuery))
	document.write('<script src="${ctx}/scripts/jquery.js"><\/script><script src="${ctx}/scripts/jquery-migrate.js"><\/script>');
</script>

<%@ include file="/Header/StyleJSHeader.jsp"%>

<style type="text/css">
div#popupGDPR {
    width: 80%;
    margin-left: -40%;
}
h2 {text-decoration:underline;}
td{
text-align: left;
}
</style>
<script type="text/javascript">
	var gdprPopup = null;
	var framesetOrigCols = null;
	jQuery(document).ready(function(){
		if('${param.checkGDPR}'=='Y'){
			//init GDPR popup
			updatePrivacyPolicyLink();
			gdprPopup = new PopupWin('popupGDPR', $('#divGDPR').html());
			$('a.btn_close').hide();
			
			$('#support_menu').hide();
            origCols = $(window.parent.document).find('frameset').attr("rows");
            $(window.parent.document).find('frameset').attr("rows", "0, *");
			gdprPopup.show();
			
			//binding gdpr buttons functions
			$('button[name="btnGDPRConsent"]').click(function(){
				gdprPopup.hide();
				//update gdpr
				var param = {
					method : "agreeGDPR",
					userEmpSysId : "${emp_sys_id}"
				};
				var fnCallBack = function(vResult) {
					if (vResult.success ) {
						$('#support_menu').show();
						$(window.parent.document).find('frameset').attr("rows",origCols);
					} else {
						$('#support_menu').show();
						$(window.parent.document).find('frameset').attr("rows",origCols);
					}
				}
				callJQueryAjax("${ctx}/M1110action.do", param, fnCallBack, "Fail to Update System!");
			});
			$('button[name="btnGDPRDecline"]').click(function(){
				$('#gdprAgreed').val('N');
				//clear selected country
				//hide the popup
				gdprPopup.hide();
				window.top.location.href ="${ctx}/logout.jsp"
				
			});
		}
	});
</script>
<%
	DBBean db = DBBean.createInstance();
	db.getConnection();

	String log_com_sys_id=NullTranslator.convertNullIntoString(session.getAttribute("com_sys_id"),"");
	//check if customer is eShop Customer
	String strSQL_c = "select *  from org_relation o_r where '" + log_com_sys_id + "' =  o_r.EX_ORG_ID " +
		" and o_r.RELATION_ID = '7' and o_r.STATUS ='1' and o_r.WEB_STATUS = '1'";
	Vector<?> eShopCustomerResult = db.getQuery(strSQL_c, null);
	request.setAttribute("isEShopCustomer", eShopCustomerResult != null);

	//check if customer is USA customer
	String strSQL_usa = "select * from organization where  upper(trim(COUNTRY_SYS_ID)) in ('USA','CANADA') " +
		"and  org_id = '" + log_com_sys_id + "' and STATUS = '1'";
	Vector<?> usaCustomerResult = db.getQuery(strSQL_usa, null);
// 	if (null != usaCustomerResult)
// 	{
// 		String sql = "select * from tpm_customer_link where CUSTOMER_SYS_ID = '" + log_com_sys_id + "'";
// 		Vector<?> result = db.getQuery(sql, null);

// 		if (null != result)
// 		{
// 			usaCustomerResult = null;
// 		}
// 	}
	request.setAttribute("isUSACustomer", usaCustomerResult != null);

	//then check if it is BMW Customer
	String sqlBMWCustomer = "select org_id from organization where nvl(ORG_PARENT_ID, org_id)=:BMW_HQ_ORG_ID and org_id=:CHECK_ORG_ID";
	Map<String, Object> params = new HashMap<String, Object>();
	String bmwHQId = new ConfigSet().getConfig("BMW_HQ_ORG_ID");
	params.put("BMW_HQ_ORG_ID", bmwHQId);
	params.put("CHECK_ORG_ID", log_com_sys_id);
	List<Map<String, Object>> vBMWCustomer = db.getQueryByNamedParam(sqlBMWCustomer, params);
	request.setAttribute("isBMWCustomer", vBMWCustomer);
	String adtComId = new ConfigSet().getConfig("ADT_ORG_ID");
    Boolean isADTUser= log_com_sys_id.equals(adtComId);
      
    request.setAttribute("isADTUser", isADTUser);
	request.setAttribute("isBMWHQ", bmwHQId.equals(log_com_sys_id));
	db.closeConnection();
%>
</head>
<body bgcolor="#FFFFFF">
	<!--Submenu Container-->
	<%@ include file="/Header/cssBodyHeader.inc"%>
	<div class="support_menu">

		<table id="MenuInstruction" class="normal" style="min-width:500px">
			<tr>
				<td width="40%"   height="35"  align=left><h2>
						<b> <mtag:message key="WEB.MenuItem" /> </b>
					</h2></td>
				<td align=left   ><h2>
						<b> <mtag:message key="WEB.MenuItem.Description" /> </b>
					</h2></td>
			</tr>
			<c:if test="${not empty isBMWCustomer}">

				<!-- //show bmw customer menu -->
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/m3345Action.do?sub=INIT" target="content"><mtag:message key="WEB.RegisterRMA" /></a></td>
					<td align=left ><mtag:message key="WEB.RegisterRMA" /></td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/m8135BMWOSRMAInquiryAction.do?method=init" target="content"><mtag:message key="WEB.OSRMA" /></a></td>
					<td align=left ><mtag:message key="WEB.OSRMA" /></td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/m8135BMWOSRMAInquiryAction.do?method=listOSBMWSN" target="content"><mtag:message key="WEB.SNCheck" /></a></td>
					<td align=left ><mtag:message key="WEB.SNCheck" /></td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a href="/MSS/m8600BMWReportAction.do?method=init&webLoginComId=${com_sys_id}" target="content"><mtag:message key="WEB.BMWReport" /></a></td>
					<td align=left ><mtag:message key="WEB.BMWReport" /></td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/M1190Action.do?sub=WEBUpdate" target=content><mtag:message key="WEB.AccountInfo" /></a></td>
					<td align=left ><mtag:message key="WEB.MenuItem.AcctDesc" /></td>
				</tr>				
			</c:if>
		   <c:if test="${isADTUser}">
		   		<!-- //show ADT menu -->
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/m8136Action.do?sub=listADTSN" target="content">List SN</a></td>
					<td align=left >List All SN Warranty</td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/m8136Action.do?sub=doSearch" target="content">Query SN</a></td>
					<td align=left >Query one SN Warranty</td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/m1200Action.do?sub=WEBUpdate" target=content><mtag:message key="WEB.AccountInfo" /></a></td>
					<td align=left ><mtag:message key="WEB.MenuItem.AcctDesc" /></td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a href="https://service.getac.us/" target="_top">Create RMA</a></td>
					<td align=left >Create an RMA</td>
				</tr>			
			</c:if>
			<c:if test="${empty isBMWCustomer and not isADTUser}">
				<c:if test="${isUSACustomer}">
				<!-- for USA customer, RMA apply page direct to FTC portal -->
					<tr>
						<td width="40%" height="35" align=left><a href="http://us.getac.com/page-support/service" target="_top"><mtag:message key="WEB.RegisterRMA" /></a></td>
						<td align=left ><mtag:message key="WEB.MenuItem.RMADESC" /></td>
					</tr>
				</c:if>
				<c:if test="${not isUSACustomer}">
				<!-- for non-USA customer, RMA apply page direct to RMA Web -->
					<tr>
						<td width="40%" height="35" align=left><a href="${ctx}/M3347Action.do?sub=INIT"> <mtag:message key="WEB.RegisterRMA" /> (RTB)
						</a></td>
						<td align=left ><mtag:message key="WEB.MenuItem.RMADESC" /></td>
					</tr>

					<c:if test="${iSCARSERVICE_COUNTRY=='YES'}">
						<!-- show car service rma apply option if customer has car service option -->
						<tr>
							<td width="40%" height="35" align=left><a href="${ctx}/M3347Action.do?sub=INITCARRMA"> <mtag:message key="WEB.RegisterRMA" /> (CAR) </a></td>
							<td align=left ><mtag:message key="WEB.MenuItem.CARRMADESC" /></td>
						</tr>
				
						<tr>
							<td width="40%" height="35" align=left><a href="${ctx}/M3350Action.do?sub=INIT" target="content"><mtag:message key="WEB.RegisteMultiple"/> SR (RTB)</a></td>
							<td align=left ><mtag:message key="WEB.RegisteMultiple"/> SR (RTB)</td>
						</tr>
					</c:if>
					
					<c:if test="${is_AES_COUNTRY=='YES'}">
						<tr>
							<td width="40%" height="35"><a href="${ctx}/M3347Action.do?sub=INIT_AES"> <mtag:message key="WEB.RegisterRMA" /> (AES) </a></td>
							<td><mtag:message key="WEB.MenuItem.AESRMADESC" /></td>
						</tr>

					</c:if>
					<c:if test="${is_DOA_UPGRADE_COUNTRY=='YES'}">
						<tr>
							<td width="40%" height="35"><a href="${ctx}/M3347Action.do?sub=INIT_DOA_UPGRADE"> <mtag:message key="WEB.RegisterDOAUpgrade" /></a></td>
							<td><mtag:message key="WEB.MenuItem.DOAUpgradeDESC" /></td>
						</tr>
					</c:if>				
				</c:if>
				
				
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/m8130SearchAction.do?functionId=INIT" target=content><mtag:message key="WEB.RMACheck" /></a></td>
					<td align=left ><mtag:message key="WEB.MenuItem.RMACheck" /></td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/m1801SearchSNAction.do?method=init" target=content><mtag:message key="WEB.WarrantyCheck" /></a></td>
					<td align=left ><mtag:message key="WEB.WarrantyCheck" /></td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/m6750Action.do" target=content><mtag:message key="WEB.Quotation" /></a></td>
					<td align=left ><mtag:message key="WEB.MenuItem.QutaDesc" /></td>
				</tr>
				<tr>
					<td width="40%" height="35" align=left><a href="http://us.getac.com/support/drivers.html" target="_blank"><mtag:message key="WEB.BIOSDRIVERS" /></a></td>
					<td align=left ><mtag:message key="WEB.BIOSDRIVERSDesc" /></td>
				</tr>
				
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/m3240PRSRegisterProductAction.do?method=initRegisterSNStep" target=content><mtag:message key="WEB.PRS.PRODUCT_REGISTRATION" /></a></td>
					<td align=left ><mtag:message key="WEB.PRS.TITLE" /></td>
				</tr>
				
				<tr>
					<td width="40%" height="35" align=left><a href="${ctx}/M1190Action.do?sub=WEBUpdate" target=content><mtag:message key="WEB.AccountInfo" /></a></td>
					<td align=left ><mtag:message key="WEB.MenuItem.AcctDesc" /></td>
				</tr>

				<c:if test="${isEShopCustomer}">
					<!-- show eshop menu item if customer has this option -->
					<tr>
						<td width="40%" height="35" align=left><a href="${ctx}/SpSaleMenu.jsp" target=content><mtag:message key="WEB.SPORDER" /></a></td>
						<td align=left ><mtag:message key="WEB.MenuItem.SpOrderDesc" /></td>
					</tr>
				</c:if>

			</c:if>
			<tr>
				<td width="40%" height="35" align=left><a href="${ctx}/logout.jsp" target=_top><mtag:message key="WEB.Logout" /></a></td>
				<td align=left ><mtag:message key="WEB.MenuItem.LogoutDesc" /></td>
			</tr>
		</table>
		<c:if test="${not empty isBMWCustomer}">

			<br />
			<br />
			<table  class="normal">
				<tr>
					<td><a href="/MSS/downloadFileAction.do?REFERENCE_ID=BMW_WEBRMA_MANUAL"><img src="${ctx}/images/download.jpg" />Portal Site User Guide</a> </td>
				</tr>

				
			</table>

		</c:if>
	</div>
	<%@ include file="/Header/cssBodyFooter.inc"%>
	<%@ include file="/Header/GDPRNotice.jsp"%>	

</body>
</html>
