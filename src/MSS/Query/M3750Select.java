package MSS.Query;

import java.util.Hashtable;

import com.mitac.utils.ConfigSetfile;
import com.mitac.db.DBBean;

import java.util.Vector;
import java.sql.SQLException;

import com.mitac.utils.ListTool;

import java.util.List;

import MSS.M3000.M3700.M3750ActionForm;

import java.util.ArrayList;
//import MSS.M3000.M3700.M3760ActionForm;

public class M3750Select
{
	private String rmano;
	private String com_sys_id;

	public M3750Select()
	{
	}

	public void setRmano(String rmano)
	{
		this.rmano = rmano;
	}

	public void setCom(String com_sys_id)
	{
		this.com_sys_id = com_sys_id;
	}

	public Vector<Hashtable<String,Object>> getSelect(DBBean db) throws NullPointerException,SQLException
	{
		String sql =  "select d.rma_batch_sys_id,d.rma_line_sys_id,d.customer_def_rma,d.customer_model,d.customer_sn, "
			+ "to_char(d.approve_date,'dd-mm-yyyy') approve_date, "
			+ "m.rma_batch_sys_id,m.customer_sys_id  "
			+ "from rma_detail d,rma_main m  "
			+ "where d.rma_batch_sys_id=m.rma_batch_sys_id "
			+ "and d.rma_live='1' "
			+ "and d.rma_status != '8' "
			+ " and d.rma_line_sys_id =? "
			+ this.getTPM()
			+ " order by d.rma_line_sys_id asc";
		String []aParam={rmano.trim().toUpperCase()};
		return db.getQuery(sql, aParam);
	}

	public Hashtable<String,Object> getSelectAddrinfo(DBBean db) throws NullPointerException,SQLException
	{
		String sql =
			"select o.org_id,o.org_eng_name,org.addr_sys_id,org.addrl1,org.addrl2,org.city,org.country,org.postcode, "
			+ " org.contact_firname,org.contact_surname,org.telephone,org.fax,org.addr_type,d.rma_line_sys_id, "
			+ " d.SHIP_BY,d.SHIP_ACCOUNT_NO ,ORG.company_name,ORG.STATE,org.E_MAIL, org.COUNTY "
			+ " from organization o,org_address org ,rma_main m,rma_detail d "
			+ " where o.org_id = m.customer_sys_id "
			+ " and m.rma_batch_sys_id=d.rma_batch_sys_id "
			+ " and d.shipto_sys_id=org.addr_sys_id "
			+ " and d.rma_line_sys_id='" + rmano + "'";
		Vector<Hashtable<String,Object>> hashAddr = db.getQuery(sql,null);
		if(null==hashAddr) return null;
		return  hashAddr.get(0);
	}

	public Hashtable<String,Object> getSelectBillAddrinfo(DBBean db) throws NullPointerException,SQLException
	{
		String sql =
			"select o.org_id,o.org_eng_name,org.addr_sys_id,org.addrl1,org.addrl2,org.city,org.country,org.postcode, "
			+ "org.contact_firname,org.contact_surname,org.telephone,org.fax,org.addr_type,d.rma_line_sys_id, "
			+" ORG.company_name,org.payment_term ,ORG.STATE,org.E_MAIL "
			+ " from organization o,org_address org ,rma_main m,rma_detail d "
			+ " where  m.customer_sys_id=o.org_id "
			+ " and m.rma_batch_sys_id=d.rma_batch_sys_id "
			+ " and d.billto_sys_id=org.addr_sys_id(+) "
			+ " and d.rma_line_sys_id='" + rmano + "'";
		Vector<Hashtable<String,Object>> hashAddr = db.getQuery(sql,null);
		if(null==hashAddr) return null;
		return hashAddr.get(0);
	}

	/*
	public void setBillAddressInfo(M3760ActionForm form,Hashtable billAddrList)
	{
		form.setCustSysId(billAddrList.get("ORG_ID").toString());
		form.setRmano(billAddrList.get("RMA_LINE_SYS_ID").toString());
		form.setCompanyName(billAddrList.get("COMPANY_NAME").toString());
		form.setAddr1(billAddrList.get("ADDRL1").toString());
		form.setAddr2(billAddrList.get("ADDRL2").toString());
		form.setCity(billAddrList.get("CITY").toString());
		form.setState(billAddrList.get("STATE").toString());
		form.setZip(billAddrList.get("POSTCODE").toString());
		form.setFirstname(billAddrList.get("CONTACT_FIRNAME").toString());
		form.setSurname(billAddrList.get("CONTACT_SURNAME").toString());
		form.setTel(billAddrList.get("TELEPHONE").toString());
		form.setFax(billAddrList.get("FAX").toString());
		form.setEmail(billAddrList.get("E_MAIL").toString());
		form.setOrgEngName(billAddrList.get("ORG_ENG_NAME").toString());
	}
*/
	//get country list
	public List<String> getCountryList(DBBean db) throws SQLException
	{
		String sql = "select  AREA_EN_NAME from area where AREA_TYPE_ID='1' order by area_en_name";
		Vector<Hashtable<String,Object>> vCountry = db.getQuery(sql,null);
		return ListTool.getList(vCountry,"AREA_EN_NAME");
	}

	/**
	 * create a new ship address and assign to the rma
	 */
	public void updateShipAddress(DBBean oDB, M3750ActionForm m3750)  throws SQLException
	{
		String addrSysId = oDB.getSequence("ADDR", "ADDR_SYS_ID", 10); //new address id

		String sql = " insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2, " +
			" CITY,STATE,COUNTRY,POSTCODE,TELEPHONE,FAX, " +
			" CONTACT_FIRNAME,CONTACT_SURNAME,E_MAIL, COMPANY_NAME, county) " +
			" values (?, ?,'3',?,?,"+
			" ?,?,?,?,?,?,"+
			" ?,?,?,?,?)";
		String [] addrParam = { addrSysId, m3750.getCustSysId(), m3750.getAddr1(),m3750.getAddr2(),
			m3750.getCity(),m3750.getState(),m3750.getCountry(),m3750.getZip(),m3750.getTel(),m3750.getFax(),
			m3750.getFirstname(),m3750.getSurname(),m3750.getEmail(),m3750.getCompanyName(),m3750.getCounty()
		};
		oDB.executeDML(sql,addrParam);

		//update rma shipto sys id
		sql = "update rma_detail set shipto_sys_id=? where rma_line_sys_id=?";
		String [] aRMAParam = {addrSysId, m3750.getRmano()};
		oDB.executeDML(sql, aRMAParam);
    }



	/**
	 * create a new ship address and assign to the rma
	 */
	/*
	public void updateBillAddress(DBBean oDB, M3760ActionForm m3760)  throws SQLException
	{
		String addrSysId = oDB.getSequence("ADDR", "ADDR_SYS_ID", 10); //new address id

		String sql = " insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2, " +
			" CITY,STATE,COUNTRY,POSTCODE,TELEPHONE,FAX, " +
			" CONTACT_FIRNAME,CONTACT_SURNAME,E_MAIL, COMPANY_NAME,PAYMENT_TERM) " +
			" values (?, ?,'4',?,?,"+
			" ?,?,?,?,?,?,"+
			" ?,?,?,?,?)";
		String [] addrParam = { addrSysId, m3760.getCustSysId(), m3760.getAddr1(),m3760.getAddr2(),
			m3760.getCity(),m3760.getState(),m3760.getCountry(),m3760.getZip(),m3760.getTel(),m3760.getFax(),
			m3760.getFirstname(),m3760.getSurname(),m3760.getEmail(),m3760.getCompanyName(),m3760.getPaymentTerm()
		};
		oDB.executeDML(sql,addrParam);

		//update rma shipto sys id
		sql = "update rma_detail set BILLTO_SYS_ID=? where rma_line_sys_id=?";
		String [] aRMAParam = {addrSysId, m3760.getRmano()};
		oDB.executeDML(sql, aRMAParam);
	}
*/
	private String getTPM()
	{
		if (com_sys_id.equals(ConfigSetfile.Depot_com_id))
		{
			return "";
		}
		else
		{
			return " and m.depot_sys_id = '" + com_sys_id + "' ";
		}
	}


	public ArrayList<String> getSelectTypeLabelByTypeCode( DBBean db, String type_code) throws SQLException{
		String sql = "select std.SELECT_ID,std.select_name,st.type_code from select_type_detail std,select_type st "+
			" where st.type_id=std.type_id and st.type_code=? and std.status<>'0' order by SELECT_CODE";
		String[] aParam ={type_code};
		Vector<Hashtable<String,Object>>  selectTypeList =db.getQuery(sql,aParam);
		ArrayList<String> selectTypeLabel = new ArrayList<String>();
		selectTypeLabel.add("Please Select");
		if (selectTypeList != null)
		{
			for (int i = 0; i < selectTypeList.size(); i++)
			{
				selectTypeLabel.add((String)(selectTypeList.get(i)).get("SELECT_NAME"));
			}
		}
		return selectTypeLabel;
	}

	public ArrayList<String> getSelectTypeValuesByTypeCode( DBBean db, String type_code) throws SQLException
	{
		String sql = "select std.SELECT_ID,std.select_name,st.type_code from select_type_detail std,select_type st " +
			" where st.type_id=std.type_id and st.type_code=? and std.status<>'0' order by SELECT_CODE";
		String[] aParam =
			{
			type_code};
		Vector<Hashtable<String,Object>> selectTypeList = db.getQuery(sql, aParam);
		ArrayList<String> selectTypeVal = new ArrayList<String>();
		selectTypeVal.add("");
		if (selectTypeList != null)
		{
			for (int i = 0; i < selectTypeList.size(); i++)
			{
				selectTypeVal.add( (String)(  selectTypeList.get(i)).get("SELECT_ID"));
			}
		}
		return selectTypeVal;
	}


}
