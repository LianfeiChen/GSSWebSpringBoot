<%@ include file="/Header/TagHeader.jsp"%>
<%@ page import="MSS.Query.M3300.shippingBeandetail"%>
<%@ page import="MSS.Query.M4250.RmaRepairReportBean"%>
<%@ page import="MSS.Query.DatashowBean"%>

<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.GregorianCalendar"%>
<%@ page import="com.mitac.utils.ConfigSetfile"%>
<%@ page import="MSS.Query.getReceiveBean"%>
<%@ page import="com.mitac.db.DBBean"%>
<%@ page import="MSS.Query.M3300.getRMAInfoBean"%>
<%@ page import="com.mitac.struts.MSSAction" %>

<%
	/**   Modified by Windy.Lai(2004/12/10)
	 *    for M4250 Repair Report Print
	 *
	 * <p>Title:M8115 Check RMA </p>
	 * <p>Description: M8115 Check RMA</p>
	 * <p>Copyright: Copyright (c) 2004-10-11</p>
	 * <p>Company: </p>
	 * @author Kelvin
	 * @version 1.0
	 *
	 * @Modified by sunny 20050309
	 * <p>for not showing Unit Price for IW</p>
	 */
%>

<html>
<head>
<title>M4250_RepairReport</title>
</head>
<body bgcolor="#ffffff">
	<%
		String lang = MSSAction.getLang(request, session);
		//for select box language: check whether lang is cn or tw or en, if not, default is en.
		String sLang = MSSAction.getSelectBoxLang(lang);
		 
		String selectionCountry = "USA";
		String selectedCurrencyID = "2";
		
		GregorianCalendar cal = new GregorianCalendar();
		String currentday = "";
		if (currentday == null || currentday.length() == 0) {
			currentday = String.valueOf(cal.get(GregorianCalendar.MONTH) + 1) + "/"
					+ String.valueOf(cal.get(GregorianCalendar.DAY_OF_MONTH)) + "/"
					+ String.valueOf(cal.get(GregorianCalendar.YEAR));
		}

		//sunny add for shipped--automail 20050713
		String mail = request.getParameter("mail");

		String rmaid = request.getParameter("rmaid");
		String unit = request.getParameter("unit") != null ? request
				.getParameter("unit") : "NO";
		boolean sign = unit.equalsIgnoreCase("NO") ? false : true;
		RmaRepairReportBean rma = new RmaRepairReportBean(rmaid, sLang);
		shippingBeandetail shipto = new shippingBeandetail();
		shippingBeandetail billto = new shippingBeandetail();
		shipto.setSqladdr(rma.getShipto_id(), sLang);
		shipto.setshippindetail();
		billto.setSqladdr(rma.getBillto_id(), sLang);
		billto.setshippindetail();

		//no showing Unit Price for IW
		if (rma.getApp_iwr().equals("Y"))
			sign = true;

		DatashowBean showdata = new DatashowBean();
		String[] repair_action = showdata.repairAction(
				rma.getRepair_action(), "-");


		String user_ip = (String) session.getAttribute("user_ip");
		//sunny for automail 20050713
		if (mail != null)
			user_ip = "http://rma.getac.com";
		session.setAttribute("user_ip", user_ip);
		java.text.NumberFormat digitformat = new java.text.DecimalFormat(
				"#,###,###,###,###,##0.00");

		//sunny 20050401
	 
		DBBean oDB = DBBean.createInstance();
		oDB.getConnection();
		//get picture urls
		getReceiveBean rec = new getReceiveBean();
		rec.setSysid(rmaid);
		Hashtable<String,Object>[] urls = rec.getPic(oDB);
		
		//check tpm
		com.mitac.utils.ConfigSet configSet = new com.mitac.utils.ConfigSet();
		getRMAInfoBean rmaInfo = new getRMAInfoBean();
		//rmaInfo.setRmaBatchSysId(rmaid);
		Hashtable<String,Object>[] rma_info = rmaInfo.getM3343ApproveInfo(oDB, rmaid);
		String tpmAddress = configSet.getConfig("GUSA_ADDRESS_LINE1")
				+ "<br/>" + configSet.getConfig("GUSA_CITY") + ", "
				+ configSet.getConfig("GUSA_STATE") + "  "
				+ configSet.getConfig("GUSA_POSTCODE");
		String tpmTel = "Tel: " + configSet.getConfig("GUSA_TELEPHONE")
				+ "<br/>" + "Fax:   " + configSet.getConfig("GUSA_FAX");
		if (null != rma_info) {
			String tpmID = (String) rma_info[0].get("DEPOT_SYS_ID");
			if (!tpmID.equals(configSet.getConfig("gusa_sys_id"))) {
				tpmAddress = "";
				if (!"".equals(rma_info[0].get("TADDRL1"))) {
					tpmAddress += rma_info[0].get("TADDRL1") + "<br/>";
				}
				if (!"".equals(rma_info[0].get("TADDRL2"))) {
					tpmAddress += rma_info[0].get("TADDRL2") + "<br/>";
				}
				if (!"".equals(rma_info[0].get("TCITY"))) {
					tpmAddress += rma_info[0].get("TCITY") + "<br/>";
				}
				if (!"".equals(rma_info[0].get("TPOSTCODE"))) {
					String sqlCountry = "select mss_util.translate_category('"
							+ rma_info[0].get("TCOUNTRY").toString()
							+ "','AREA','" + sLang + "') country from dual";
					String translatedCountry = "";
					Vector<Hashtable<String,Object>> hashCountry = oDB.getQuery(sqlCountry,null);
					if (null != hashCountry)
						translatedCountry = hashCountry.get(0).get("COUNTRY").toString();
					else
						translatedCountry = rma_info[0].get("TCOUNTRY")
								.toString();

					tpmAddress += rma_info[0].get("TPOSTCODE") + ","
							+ translatedCountry;
				}
				tpmTel = "Tel: " + rma_info[0].get("TTELEPHONE");
			}
		}
		oDB.closeConnection();

	%>
	<form name="frmprint">
		<table  border="1" style="border: 1px solid #CCCCCC; width: 680px;  border-spacing: 0px;margin-right: auto; margin-left:auto;"  >
			<tr>
				<td colspan="2">
					<table style="border: 0px; width: 680px" >
						<tr>
							<td width="340" colspan="2" nowrap><a href=http://www.getac.com> <img border=0 src="${ctx}/images/Getac_Logo2.jpg"></a></td>
							<td width="340" colspan="2"><font size=6><b>RMA <mtag:message key="WEB.RepairReport" /></b></font></td>
						</tr>
						<tr>
							<td width="170"><font face=Arial size=2><%=tpmAddress%></font></td>
							<td colspan="3"><font face=Arial size=2><%=tpmTel%></font></td>
						</tr>


						<tr>
							<td width="170"><font face=Arial size=2><a href="http://tpm.getac.com" >http://tpm.getac.com</a></font></td>
							<td width="170">&nbsp;</td>
							<td align=center colspan="2"><FONT face=Arial size=2><mtag:message key="WEB.Repair.Printed" />:<%=currentday%></FONT></td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					<table style="border: 0px; width: 680px"  >
						<tr>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.Company" />:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=rma.getCustomername()%></font></td>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Email" />:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=shipto.getEmail()%></font></td>
						</tr>
						<tr>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.InTrack" />#:<br>
									<mtag:message key="WEB.Acct.OutTrack" />#:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=rma.getTrack_in()%> <br>&nbsp;<%=rma.getTrack_out()%></font></td>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Tel" /><br>
									<mtag:message key="WEB.Acct.Cell" />:<br>
									<mtag:message key="WEB.Fax" /></b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=shipto.getPhone()%> <br>&nbsp;<%=shipto.getCell()%><br>&nbsp;<%=shipto.getFax()%></font></td>
						</tr>
						<tr>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.ShipTo" />:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=shipto.getContact_name()%></font></td>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.BillTo" />:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=billto.getContact_name()%></font></td>
						</tr>
						<tr>
							<td width="102"><font face=Arial size=2><b>&nbsp;</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=shipto.getAddress()%> <br>&nbsp;<%=shipto.getCity()%>,<%=shipto.getState()%>&nbsp;&nbsp;&nbsp; <%=shipto.getZip()%><br>&nbsp;<%=shipto.getCountry()%></font></td>
							<td width="102"><font face=Arial size=2><b>&nbsp;</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=billto.getAddress()%> <br>&nbsp;<%=billto.getCity()%>,<%=billto.getState()%>&nbsp;&nbsp;&nbsp; <%=billto.getZip()%><br>&nbsp;<%=billto.getCountry()%></font></td>
						</tr>
						<tr>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.ShipBy" />:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=rma.getShipBy()%></font></td>
							<td width="102">&nbsp;</td>
							<td width="238">&nbsp;</td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					<table style="border: 0px; width: 680px" >
						<tr>
							<td width="68"><font face=Arial size=2><b>RMA#:</b></font></td>
							<td width="102"><font face=Arial size=2>&nbsp;<%=rmaid%></font></td>
							<td width="68"><font face=Arial size=2><b><mtag:message key="WEB.Model" />:</b></font></td>
							<td width="102"><font face=Arial size=2>&nbsp;<%=rma.getModel()%></font></td>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.RMAGroup" />:</b></font></td>
							<td width="68"><font face=Arial size=2>&nbsp;<%=rma.getRma_group()%></font></td>
							<td width="68"><font face=Arial size=2><b><mtag:message key="WEB.RMAStatus" />:</b></font></td>
							<td width="102"><font face=Arial size=2>&nbsp;<%=rma.getStatus()%></font></td>
						</tr>
						<tr>
							<td width="68"><font face=Arial size=2><b>Getac <mtag:message key="WEB.PN" />:
								</b></font></td>
							<td width="102"><font face=Arial size=2>&nbsp;<%=rma.getMtc_pn()%></font></td>
							<td width="68"><font face=Arial size=2><b><mtag:message key="WEB.Acct.CustPN" />:</b></font></td>
							<td width="102"><font face=Arial size=2>&nbsp;<%=rma.getCust_pn()%></font></td>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.Type" />:</b></font></td>
							<td width="68"><font face=Arial size=2>&nbsp;<%=rma.getRma_type()%></font></td>
							<td width="68"><font face=Arial size=2><b><mtag:message key="WEB.Acct.ShipDate" />:</b></font></td>
							<td width="102"><font face=Arial size=2>&nbsp;<%=rma.getShip_date()%></font></td>
						</tr>
						<tr>
							<td width="68"><font face=Arial size=2><b>Getac <mtag:message key="WEB.SN" />:
								</b></font></td>
							<td width="102"><font face=Arial size=2>&nbsp;<%=rma.getMtc_sn()%></font></td>
							<td width="68"><font face=Arial size=2><b><mtag:message key="WEB.Acct.CustSN" />:</b></font></td>
							<td width="102"><font face=Arial size=2>&nbsp;<%=rma.getCust_sn()%></font></td>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Quota.IWR" />:</b></font></td>
							<td width="68"><font face=Arial size=2>&nbsp;<%=rma.getApp_iwr()%></font></td>
							<td width="68"><font face=Arial size=2><b><mtag:message key="WEB.Acct.Tech" />:</b></font></td>
							<td width="102"><font face=Arial size=2>&nbsp;<%=rma.getTech()%></font></td>
						</tr>
						<tr>
							<td colspan="4" width="340"><font face=Arial size=2><b>RMA <mtag:message key="WEB.Acct.RecComment" />:
								</b></font></td>
							<td colspan="4" width="340"><font face=Arial size=2><b><mtag:message key="WEB.Acct.CusProDesc" />:</b></font></td>
						</tr>
						<tr>
							<td colspan="4" width="340"><font face=Arial size=2>&nbsp;<%=rma.getRma_receiv_comments()%></font></td>
							<td colspan="4" width="340"><font face=Arial size=2>&nbsp;<%=rma.getCustomer_proble_desc()%></font></td>
						</tr>
						<tr>
							<td colspan="4" width="340"><font face=Arial size=2><b><mtag:message key="WEB.Acct.CusPPO" />:</b></font></td>
							<td colspan="4" width="340"><font face=Arial size=2><b><mtag:message key="WEB.Acct.TechRepComment" />:</b></font></td>
						</tr>
						<tr>
							<td colspan="4" width="340"><font face=Arial size=2>&nbsp;<%=rma.getCustomer_ppo_desc()%></font></td>
							<td colspan="4" width="340"><font face=Arial size=2>&nbsp;<%=rma.getTechnician_repair_comments()%><br></font></td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td width="340">
					<table style="border: 0px; width: 340px" >
						<tr>
							<td colspan="2" width="340"><font face=Arial size=2><b><mtag:message key="WEB.Acct.ConfigSystem" />:</b></font></td>
						</tr>
						<tr>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.RootCause" />:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=rma.getRoot_cause()%></font></td>
						</tr>
						<tr>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.ErrorCode" />:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=rma.getError_code()%></font></td>
						</tr>
						<tr>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.RepairAct" />:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=repair_action[1]%></font></td>
						</tr>
						<tr>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Acct.FieldSym" />:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=rma.getField_sympt()%></font></td>
						</tr>
						<tr>
							<td width="102"><font face=Arial size=2><b><mtag:message key="WEB.Quota.Quote" />#:</b></font></td>
							<td width="238"><font face=Arial size=2>&nbsp;<%=rma.getQuoto()%> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
							</font></td>
						</tr>
					</table>
				</td>
				<td width="340">
					<table style="border: 0px; width: 340px" >
						<tr>
							<td colspan="4" width="340"><font face=Arial size=2><b><mtag:message key="WEB.Acct.ConfigSystem" />:</b></font></td>
						</tr>
						<tr>
							<td width="85"><font face=Arial size=2><b>CPU <mtag:message key="WEB.Type" />:
								</b></font></td>
							<td width="85"><font face=Arial size=2>&nbsp;<%=rma.getCpu()%></font></td>
							<td width="85"><font face=Arial size=2><b><mtag:message key="WEB.HDD" />:</b></font></td>
							<td width="85"><font face=Arial size=2>&nbsp;<%=rma.getHdd()%></font></td>
						</tr>
						<tr>
							<td width="85"><font face=Arial size=2><b>LCD <mtag:message key="WEB.Type" />:
								</b></font></td>
							<td width="85"><font face=Arial size=2>&nbsp;<%=rma.getLcd()%></font></td>
							<td width="85"><font face=Arial size=2><b><mtag:message key="WEB.RAM" />:</b></font></td>
							<td width="85"><font face=Arial size=2>&nbsp;<%=rma.getRam()%></font></td>
						</tr>
						<tr>
							<td width="85"><font face=Arial size=2><b><mtag:message key="WEB.Optical" />:</b></font></td>
							<td width="85"><font face=Arial size=2>&nbsp;<%=rma.getOptical()%></font></td>
							<td width="85"><font face=Arial size=2><b><mtag:message key="WEB.OS" />:</b></font></td>
							<td width="85"><font face=Arial size=2>&nbsp;<%=rma.getOs()%></font></td>
						</tr>
						<tr>
							<td width="85"><font face=Arial size=2><b><mtag:message key="WEB.Accessories" />:</b></font></td>
							<td width="85"><font face=Arial size=2>&nbsp;<%=rma.getSysbios_in()%></font></td>
							<td width="85"><font face=Arial size=2><b><mtag:message key="WEB.SYS" /> BIOS:</b></font></td>
							<td width="85"><font face=Arial size=2>&nbsp;<%=rma.getSysbios_out()%></font></td>
						</tr>
						<tr>
							<td width="85"><font face=Arial size=2><b><mtag:message key="WEB.Battery" />:</b></font></td>
							<td width="85"><font face=Arial size=2>&nbsp;<%=rma.getKbdbios_in()%></font></td>
							<td width="85"><font face=Arial size=2><b><mtag:message key="WEB.KBD" /> BIOS:</b></font></td>
							<td width="85"><font face=Arial size=2>&nbsp;<%=rma.getKdbbios_out()%></font></td>
						</tr>
					</table>
				</td>
			</tr>
			<tr>
				<td width="340"><font face=Arial size=2><b>RMA <mtag:message key="WEB.UploadCustomerPics" />:
					</b></font></td>
				<%
					if (urls != null) {
						//session.setAttribute(rmaid, urls);
						out.println("<td align='left'><font size=2 face=Arial>&nbsp;");
						out.println("<a href='/MSS/M8000/M8120/M8120_UploadPicture.jsp?rma_line_sys_id="
								+ rmaid + "' target='_blank'>");
						out.println("Click here for pictures</a></font></td>");
					} else {
						out.println("<td>&nbsp;</td>");
					}
				%>
			</tr>
			<tr>
				<td colspan="2" width="680" align="center"><font face=Arial size=3><b><mtag:message key="WEB.Acct.PartRepaireReplaced" /></b></font>
					<table border="1" style="border: 1px; width: 680px; border-spacing: 0px;" >
						<tr align="center">
							<td width="30" nowrap><font face=Arial size=2><b><mtag:message key="WEB.Line" /> </b></font></td>
							<td width="30" nowrap><font face=Arial size=2><b><mtag:message key="WEB.QTY" /></b></font></td>
							<td width="80" nowrap><font face=Arial size=2><b>Getac <mtag:message key="WEB.PN" /></b></font></td>
							<!--              <td width="80" nowrap><font face=Arial size=2><b>Getac SN</b></font></td>
               <td width="80" nowrap><font face=Arial size=2><b>Date Code</b></font></td>-->
							<td width="200" nowrap><font face=Arial size=2><b><mtag:message key="WEB.PNDescription" /></b></font></td>
						</tr>
						<%
							Hashtable<String,Object>[] parts = rma.getParts();
							int i = 0;
							if (parts != null) {
								for (i = 0; i < parts.length; i++) {
									//                  String temp=!parts[i].get("REAL_PRICE").equals("")?(String)parts[i].get("REAL_PRICE"):"0";
									//                  String repairno=parts[i].get("PART_REP_SYS_ID").toString();//for show pic: sunny

									//         m6230getQuotationDetail Quotationinfo = new m6230getQuotationDetail("");
									//         m6230querydbBean resultBean3=new m6230querydbBean(Quotationinfo.getPics(rmaid,repairno));
									//         Hashtable[] result=resultBean3.getQuery();
									//          String location_name="";

									out.println("<tr>");
									out.println("<td width='30' align='center'><font face=Arial size=2>"
											+ (i + 1) + "</font></td>");
									out.println("<td width='30' align='right'><font face=Arial size=2>1&nbsp;</font></td>");
									out.println("<td width='80' align='left'><font face=Arial size=2>"
											+ parts[i].get("COM_PART_ID")
											+ "&nbsp;</font></td>");
									// out.println("<td width='80' align='left'><font face=Arial size=2>"+parts[i].get("GOOD_SN")+"&nbsp;</font></td>");
									//out.println("<td width='80' align='left'><font face=Arial size=2>&nbsp;</font></td>");
									out.println("<td width='200' align='left'><font face=Arial size=2>"
											+ parts[i].get("COM_PART_DESC")
											+ "&nbsp;</font></td>");
									out.println("</tr>");

								}
							}

							//if(rma.getApp_iwr().equalsIgnoreCase("N")){
							//                 if(!rma.getLaborfee().equalsIgnoreCase("")||!rma.getQuantity().equalsIgnoreCase("")){
							//                    out.println("<tr>");
							//                    out.println("<td width='30' align='center'><font face=Arial size=2>"+(++i)+"</font></td>");
							//                    out.println("<td width='30' align='right'><font face=Arial size=2>"+rma.getQuantity()+"&nbsp;</font></td>");
							//                    out.println("<td width='80' align='left'><font face=Arial size=2>SERVICELABOR&nbsp;</font></td>");
							//                    out.println("<td width='80' align='left'><font face=Arial size=2>&nbsp;</font></td>");
							//                    out.println("<td width='80' align='left'><font face=Arial size=2>&nbsp;</font></td>");
							//                    out.println("<td width='200' align='left'><font face=Arial size=2>Service Labor Charge&nbsp;</font></td>");
							//                    out.println("<td width='30' align='left'><font face=Arial size=2>&nbsp;</font></td>");
							//                    out.println("</tr>");
							//                 }
							//
							//                 if(!rma.getHandlingfee().equalsIgnoreCase("")){
							//                    out.println("<tr>");
							//                    out.println("<td width='30' align='center'><font face=Arial size=2>"+(++i)+"</font></td>");
							//                    out.println("<td width='30' align='right'><font face=Arial size=2>1&nbsp;</font></td>");
							//                    out.println("<td width='80' align='left'><font face=Arial size=2>SERVICEHANDF&nbsp;</font></td>");
							//                    out.println("<td width='80' align='left'><font face=Arial size=2>&nbsp;</font></td>");
							//                    out.println("<td width='80' align='left'><font face=Arial size=2>&nbsp;</font></td>");
							//                    out.println("<td width='200' align='left'><font face=Arial size=2>Service Handling Fee&nbsp;</font></td>");
							//                     out.println("<td width='30' align='left'><font face=Arial size=2>&nbsp;</font></td>");
							//                    out.println("</tr>");
							//                 }
							// }
						%>
					</table></td>
			</tr>
		</table>
	</form>
	<br>
	<div align=center>
		<input type="button" value="<mtag:message key="WEB.PRINT"/>" onclick="window.print();">&nbsp;&nbsp; <input type="button" value="<mtag:message key="WEB.CLOSE"/>" onclick="window.close();">
	</div>


	<script type="text/javascript">
		function webprint() {
			window
					.open(
							"/MSS/M6000/M6200/webprint.jsp",
							"print",
							"height=0, width=0, top=1,left=1, toolbar=no, menubar=no, scrollbars=yes,resizable=yes,location=no, status=no");//打开打印损失计算书窗口

		}
	</script>

</body>
</html>
