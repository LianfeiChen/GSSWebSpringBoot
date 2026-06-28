package MSS.M3000.M3350;

import com.mitac.utils.ConfigSet;

import org.apache.commons.lang3.StringUtils;
import org.apache.struts.util.LabelValueBean;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Vector;
import com.mitac.db.DBBean;
import java.util.Hashtable;
import MSS.Query.M3300.getShippingaddressBean;
import MSS.Query.RMAApplyBean;
import MSS.Query.selListBean;
import com.mitac.utils.NullTranslator;

import com.mitac.utils.Translator;


public class M3353Bean
{
	public M3353Bean()
	{
	}
	M3353ActionForm oForm = null;
	DBBean oDB = null;
	String com_sys_id = null;
	String emp_sys_id = null;
	HttpServletRequest servletRequest;
	String strLongDateFormat = new ConfigSet().getConfig("longdateformat2");
	String strShortDateFormat = new ConfigSet().getConfig("shortdateformat");
	String strRefurbishTPM  = new ConfigSet().getConfig("depot_sys_id");//GTK
	String strFrom = null;
	String strTo = null;
	String strFormat = null;



	public M3353Bean(M3353ActionForm form, DBBean db, String com_id, String emp_id) throws Exception

	{
		oForm = form;
		oDB = db;
		com_sys_id = com_id;
		emp_sys_id = emp_id;
	}
	public void setTPMInfo()throws Exception
	{
		String sql = "select * from organization o, org_address o_a where o.org_id = '"+this.strRefurbishTPM+"' and o.org_id = o_a.org_id and PRIMARY_FLAG='Y' and addr_type='1'";
		Vector<Hashtable<String,Object>> vResult = oDB.getQuery(sql, null);
		if (vResult != null)
			oForm.setTableTPMInfo(  vResult.get(0));

	}
	public String setDefaultAddress() throws Exception {

		String shipping_address_id = null;
		if (emp_sys_id != null && !emp_sys_id.equals(""))
		{
			String sql = " select DEFAULT_SHIP_ADDRESS_ID,DEFAULT_BILL_ADDRESS_ID from employee where emp_sys_id =  ? ";
			String[] aParam1 =	{emp_sys_id};
			Vector<Hashtable<String,Object>> hash = oDB.getQuery(sql, aParam1);
			if (hash != null)
			{
				shipping_address_id = (  hash.get(0)).get("DEFAULT_SHIP_ADDRESS_ID").toString();
			}
		}
		if (StringUtils.isEmpty(shipping_address_id))
			oForm.setShipping_address(shipping_address_id);
		return shipping_address_id;
	}

	public void doInit()throws Exception
	{
		this.setShipAddress();
		this.setCountry();
		this.setModel();
		this.setState();
		this.setDefaultAddress();
	}

	public void setShipAddress() throws Exception {
		getShippingaddressBean ship = new getShippingaddressBean();
		ship.setAddressType("ship");
		Vector<Hashtable<String,Object>> vResult = getShippingaddressBean.getShippingHash(com_sys_id, oDB);
		oForm.setListAddress(setDropDownList(vResult, "ADDR_SYS_ID", "LOCATION_NAME", false));
	}
	public void setCountry() throws Exception {
		String strSQL = " select * from area where AREA_TYPE_ID = 1  order by AREA_EN_NAME";
		Vector<Hashtable<String,Object>> vResult = oDB.getQuery(strSQL, null);
		oForm.setListCountry(setDropDownList(vResult, "AREA_EN_NAME", "AREA_EN_NAME", true));
	}
	public void setModel() throws Exception {
		String strSQL = " select * from com_model where PM_PART_CATEGORY_SYS_ID ='R00035' and STATUS = 1 order by COM_MODEL_NAME ";
		Vector<Hashtable<String,Object>> vResult = oDB.getQuery(strSQL, null);
		oForm.setListModel(setDropDownList(vResult, "COM_MODEL_ID", "COM_MODEL_NAME", true));
	}
	public void setState() throws Exception	{
		selListBean list = new selListBean();
		list.setListcode("USA State");
		Vector<Hashtable<String,Object>> vResult = list.selectList(oDB);
		oForm.setListState(setDropDownList(vResult, "SELECT_ID", "SELECT_NAME", true));
	}
	public ArrayList<LabelValueBean> setDropDownList(Vector<Hashtable<String,Object>> vResult, String strValColumn, String strLabelColumn, boolean bFlag) throws Exception
	{
		ArrayList<LabelValueBean> list = new ArrayList<LabelValueBean>();
		LabelValueBean item = null;
		if(bFlag)
		{
			item = new LabelValueBean("Please select", "");
			list.add(item);
		}
		if (vResult != null)
		{
			for (int i = 0; i < vResult.size(); i++)
			{
				item = new LabelValueBean( (String) (  vResult.get(i)).get(strLabelColumn),
										  (String) (  vResult.get(i)).get(strValColumn));
				list.add(item);
			}
		}
		return list;

	}
	public Vector<Hashtable<String,Object>> checkPN(DBBean db, String pn) throws Exception {
			String sql = "select * from com_part where COM_PART_ID = ? and STATUS = '1'";
			String[] aParam = {pn};
			Vector<Hashtable<String,Object>> configurationList = db.getQuery(sql, aParam);
			return configurationList;
    }

	public boolean setRMAInfoTable(String rma_line_sys_id) throws Exception
	{
		if (rma_line_sys_id.equals(""))
		{
			oForm.setStrMessage("<font color=red size=+1>RMA Info Error!</font>");
			return false;
		}
		String sql = " SELECT rd.rma_line_sys_id rma_no, mss_util.code2name (rd.part_sys_id, 'PARTNUMBER') pn," +
			"        rd.serial_number sn, mss_util.code2name (rd.model_sys_id, 'MODEL') model_name, "+
			"      to_char(rd.approve_date, 'dd-MON-yyyy') approve_date, rsi.symptom_desc, "+
			"     decode(rd.apply_iow, '0', 'In Warranty', '1', 'Out of Wanrranty') iow" +
			"   FROM rma_detail rd, rma_sym_info rsi" +
			"  WHERE rd.rma_line_sys_id = rsi.rma_line_sys_id and rd.rma_line_sys_id =?";
		Object[] oParam =
			{
			rma_line_sys_id};
		Vector<Hashtable<String,Object>> vResult = oDB.getQuery(sql, oParam);

		if (vResult != null)
			oForm.setTableRMAInfo(  vResult.get(0));

		return true;
	}

	public boolean setCustomerInfoTable(String shipping_address_id) throws Exception
	{
		if (shipping_address_id.equals(""))
		{
			oForm.setStrMessage("<font color=red size=+1>Address Info Error!</font>");
			return false;
		}
		String sql = "select addrl1,ADDRL2,telephone, cell_phone,fax,e_mail,contact_firname, " +
			" contact_surname,city,state,country,location_name,POSTCODE,COMPANY_NAME " +
			" FROM ORG_address WHERE  addr_sys_id = ?";
		Object[] oParam =
			{
			shipping_address_id};
		Vector<Hashtable<String,Object>> vResult = oDB.getQuery(sql, oParam);
		if (vResult != null)
			oForm.setTableCustomerInfo(  vResult.get(0));
		return true;
	}
	public boolean checkRMA()throws Exception
	{
		String strSQL ="select * from rma_detail rd where rd.serial_number = '"+oForm.getSerialnumber()+"' and rd.rma_live = '1' and rd.rma_status != 8";
		Vector<Hashtable<String,Object>> vResult = oDB.getQuery(strSQL,null );
		if(vResult == null)
			return true;
		else return false;

	}
	public boolean doCheckParam ()
	{
		if(oForm.getSerialnumber() == null || oForm.getSerialnumber().equals(""))
		{
			oForm.setStrMessage("<font color=red size=+1> Please set up Serial Number.</font>");
			return false;
		}
		if(oForm.getPartnumber() == null || oForm.getPartnumber().equals(""))
		{
			oForm.setStrMessage("<font color=red size=+1> No PN information.</font>");
			return false;
		}
		if(oForm.getWarranty() == null || oForm.getWarranty().equals(""))
		{
			oForm.setStrMessage("<font color=red size=+1> No Warranty Information.</font>");
			return false;
		}
		if(oForm.getDescription() == null || oForm.getDescription().equals(""))
		{
			oForm.setStrMessage("<font color=red size=+1> Please set up Problem Description.</font>");
			return false;
		}

		return true;
	}
	public void doReset()
	{
		oForm.setSerialnumber("");
		oForm.setModel("");
		oForm.setWarranty("");
		oForm.setDescription("");
	}
	public String doApply() throws Exception
	{
		if (!oForm.getPartnumber().equals("") && this.checkPN(oDB, oForm.getPartnumber()) == null)
		{
			oForm.setStrMessage("<font color=red size=+1> The PN can not found, please check it.</font>");
			return null;
		}
		if(!checkRMA())
		{
			oForm.setStrMessage("<font color=red size=+1> The SN has been registered!</font>");
			return null;
		}
		if(!this.doCheckParam())
			return null;

		String rma_Line_sys_id = this.applyRMA();
		if (rma_Line_sys_id == null || rma_Line_sys_id.equals(""))
		{
			oForm.setStrMessage("<font color=red size=+1> Register RMA Error!</font>");
			return null;
		}
		this.setCustomerInfoTable(oForm.getShipto_sys_id());
		this.setRMAInfoTable(rma_Line_sys_id);
		this.setTPMInfo();
		//this.sendApplyMail(request, rma_Line_sys_id, toEmail, strRefurbishTPM, lang);
		return rma_Line_sys_id;

	}
 

	private String getBilltoAddress(String comid)throws Exception
	{
		String billing_address = null;
		String sql = "SELECT addr_sys_id "
			+ " FROM org_address WHERE  org_id='" + comid
			+ "' "
			+ "  AND addr_type ='2' order by  primary_flag, addr_sys_id desc";
		Vector<Hashtable<String,Object>> hashOrg = oDB.getQuery(sql, null);
		if (hashOrg != null)
			billing_address = (  hashOrg.get(0)).get("ADDR_SYS_ID").toString();

		return billing_address;

	}
	public String applyRMA() throws Exception {
			String phone = oForm.getPhone();
			String attention1 = oForm.getAttention1();
			String fax = oForm.getFax();
			String address = oForm.getAddress();
			String address2 = oForm.getAddress2();
			String city = oForm.getCity();
			String state = oForm.getState();
			String zip = oForm.getZip();
			String companyName = oForm.getCompanyName();
			String email = oForm.getEmail();
			String country = oForm.getCountry();
			String model = oForm.getModel();
			String rma_group = "1";//1: System; 2: Key Parts; 3: MB
			String bu = "IBU";
			String req_type = "1";
			String strReturnBy = "A";

			String sql = "";

			//get part number
			String partnumber = oForm.getPartnumber().trim().toUpperCase();//from the text box

			//get sn
			String sn = NullTranslator.avoidNull(oForm.getSerialnumber());
			if (!sn.equalsIgnoreCase("")) {
				sn = sn.trim().toUpperCase();
			}

			String Description = Translator.signToAscii2(oForm.getDescription());
			String warranty = oForm.getWarranty();



			//get customer org name
			sql = "select to_char(sysdate,'yyyy-mm-dd'),org_eng_name from organization where org_id='" + com_sys_id + "'";
			Vector<Hashtable<String,Object>> hashOrg = oDB.getQuery(sql, null);
			String comname = ( hashOrg.get(0)).get("ORG_ENG_NAME").toString();
			//get bill to sys id
			String billing_address = null;
			if (billing_address == null || billing_address.equals(""))
				billing_address = NullTranslator.avoidNull(getBilltoAddress(com_sys_id));


			String shipping_address_id = oForm.getShipto_sys_id();

			//create address
			if (shipping_address_id.equals("")) {
				shipping_address_id = oDB.getSequence("ADDR", "addr_sys_id", 10);
				sql = "insert into ORG_address(addr_sys_id,org_id,addr_type,addrl1,ADDRL2,telephone,"
						+ "cell_phone,fax,e_mail,contact_firname,contact_surname,city,state,country,location_name,POSTCODE,COMPANY_NAME"
						+ ") values('" + shipping_address_id + "','" + com_sys_id
						+ "','3','" + address + "','" + address2 + "','" + phone + "','','" + fax + "','" + email
						+ "','" + attention1 + "','','" + city + "','" + state + "','"
						+ country + "','" + attention1 + "','" + zip + "','" + companyName + "')";
				oDB.executeDML(sql, null);
				oForm.setShipto_sys_id(shipping_address_id);
			}


			String rma_batch_sys_id = new RMAApplyBean().getRmaSeq(oDB, strReturnBy);
			String rma_Line_sys_id = rma_batch_sys_id;

			//create rma_main record
			sql = "INSERT INTO rma_main (rma_batch_sys_id,customer_sys_id,"
					+ "apply_date,APP_STATUS,TOTAL_QTY,DEPOT_SYS_ID,info_source,bat_id_non"
					+ ") VALUES (?,?,sysdate,'1',1,?,'2','1'"
					+ ")";
			String[] aParam1 = {rma_batch_sys_id, com_sys_id,  strRefurbishTPM};
			oDB.executeDML(sql, aParam1);
			//add in rma_detail
			//request.setAttribute("rmaid", rma_Line_sys_id);//kelly
			if (strRefurbishTPM.equals(""))// no tmp site found, just Register RMA.
			{
				sql = "INSERT INTO RMA_DETAIL ( APPR_REQ_TYPE,RMA_LINE_SYS_ID,RMA_BATCH_SYS_ID,"
						+ "MODEL_SYS_ID, PART_SYS_ID, SERIAL_NUMBER, REMARK, "+
						" DEALER_NAME, RMA_STATUS, APPR_STATUS,req_type,billto_sys_id,shipto_sys_id, "+
						" RMA_LIVE,LEG_TWO_NUM, APPLY_IOW, APPROVE_IOW, "+
						" RETURN_BY,BU,return_times,system_sn,)"
						+ " VALUES (?,?,?,"+
						" ?,mss_util.name2code(?,'PARTNUMBER'),?,'',"
						+ "?,'0','0',?,?,?"
						+ ",'1','',?,?,"
						+ "?,?,'',?,)";
			} else {
//				sql = "INSERT INTO RMA_DETAIL ( APPR_REQ_TYPE,RMA_LINE_SYS_ID,RMA_BATCH_SYS_ID,CATEGORY_SYS_ID,"
				sql = "INSERT INTO RMA_DETAIL ( APPR_REQ_TYPE,RMA_LINE_SYS_ID,RMA_BATCH_SYS_ID,"
						+ "MODEL_SYS_ID, PART_SYS_ID, SERIAL_NUMBER, REMARK,"+
						" DEALER_NAME, RMA_STATUS, APPR_STATUS,req_type,billto_sys_id,shipto_sys_id,"+
						" RMA_LIVE,LEG_TWO_NUM, APPLY_IOW, APPROVE_IOW,"+
						" RETURN_BY,BU,return_times,system_sn,APPROVE_DATE)"
						+ " VALUES (?,?,?,"+
						" ?,mss_util.name2code(?,'PARTNUMBER'),?,'',"
						+ "?,'1','1',?,?,?,"
						+ "'1','',?,?,"
						+ "?,?,'',?,sysdate)"; //rma is approved directly
			}
			String[] aParam1_d = {req_type, rma_batch_sys_id, rma_batch_sys_id,
				model, partnumber, sn,
				comname, req_type, billing_address, shipping_address_id,
				warranty, warranty,
				rma_group,bu, sn};
			oDB.executeDML(sql, aParam1_d);
			//add in rma_sym_info
			String sym_info_sys_id = oDB.getSequence("SYM", "SYM_INFO_SEQ", 10);
			sql = "insert into rma_sym_info (sym_info_sys_id,symptom_code,rma_line_sys_id,symptom_desc)"
					+ " values (?,'0',?,?)";
			String[] aParam1_i = {sym_info_sys_id, rma_Line_sys_id, Description};
			oDB.executeDML(sql, aParam1_i);


			return rma_Line_sys_id;

	}


}

