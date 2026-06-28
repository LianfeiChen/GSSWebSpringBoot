package MSS.M1000.M1100;

import MSS.Login.LoginBean;

import java.io.IOException;
import java.sql.*;
import java.util.*;

import org.apache.commons.collections4.CollectionUtils;

import com.getac.gss.service.utils.SupportWSUtil;
import com.mitac.db.*;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.Translator;
import org.apache.commons.lang3.StringUtils;

/**
 * <p>
 * Title:
 * </p>
 *
 * <p>
 * Description:
 * </p>
 *
 * <p>
 * Copyright: Copyright (c) 2009
 * </p>
 *
 * <p>
 * Company:
 * </p>
 *
 * @author not attributable
 * @version 1.0
 */
public class M1190Bean
{

	final private M1190ActionForm m1190Form;

	/**
	 * constructor of M1190Bean
	 * 
	 * @param oForm
	 *            : form from Action
	 */
	public M1190Bean(M1190ActionForm oForm)
	{
		m1190Form = oForm;
	}

	// get a select type
	/*
	void getSelectType(DBBean oDB, String typeName, ArrayList<String> valueList, ArrayList<String> labelList)
		throws Exception
	{
		selListBean list = new selListBean();
		list.setListcode(typeName);
		Vector<Hashtable<String, Object>> hash = list.selectList(oDB);
		InitFormUtilBean ifb = new InitFormUtilBean();
		ifb.Hash2ArrayList(hash, "SELECT_ID", valueList);
		ifb.Hash2ArrayList(hash, "SELECT_NAME", labelList);
	}
	*/

	// get login user info by its empSysId
	public Vector<Hashtable<String, Object>> getLoginUserById(DBBean db, String emp_sys_id) throws SQLException
	{
		String sql = "select distinct o.org_eng_name,o.org_id, OB.payment_term,ea.emp_pid, "
			+ " o.contact_person_name,o.org_fax_id,o.org_mail,o.org_tel,o.org_mobil,"
			+ " os.location_name, os.addrl1,os.addrl2,os.city,os.county,os.state,os.country,os.postcode,"
			+ " os.fax,os.telephone,os.contact_firname,os.contact_surname,os.cell_phone,os.e_mail,"
			+ " ob.location_name location_name_b, ob.addrl1 addrl1_b,ob.addrl2 addrl2_b,ob.city city_b,"
			+ "	ob.county county_b,ob.state state_b,ob.country country_b,ob.postcode postcode_b,"
			+ " ob.fax fax_b,ob.telephone telephone_b,ob.contact_firname contact_firname_b,"
			+ "ob.contact_surname contact_surname_b,ob.cell_phone cell_phone_b,ob.e_mail e_mail_b "
			+ ",os.PROVINCE ship_province,ob.PROVINCE bill_province, "
			+ "os.company_name ship_company_name, ob.company_name bill_company_name, o.currency, e.emp_eng_name,"
			+ " e.CONTACT_PREF, e.JOB_TITLE_SYS_ID, o.main_business,ob.VAT_NUMBER " //for PRS
			+ " from employee e,org_address os,org_address ob ,organization o, emp_agent ea "
			+ " where e.default_ship_address_id=os.addr_sys_id(+) and e.default_bill_address_id = ob.addr_sys_id(+) "
			+ " and ea.COM_ID = o.org_id and e.emp_sys_id = ea.emp_sys_id "
			+ " and e.emp_sys_id = ? ";
		String[] aParam = { emp_sys_id };
		Vector<Hashtable<String, Object>> configurationList = db.getQuery(sql, aParam);
		return configurationList;
	}

	// get login user organization info by its org_id
	private Vector<Hashtable<String, Object>> getLoginUserByOrgId(DBBean db, String com_sys_id) throws SQLException
	{
		String sql = "select distinct o.org_eng_name,o.org_id,OB.payment_term,o.ORG_PASSID emp_pid,"
			+ " o.contact_person_name,o.org_fax_id,o.org_mail,o.org_tel,o.org_mobil,"
			+ " os.location_name, os.addrl1,os.addrl2,os.city,os.county,os.state,os.country,os.postcode,"
			+ " os.fax,os.telephone,os.contact_firname,os.contact_surname,os.cell_phone,os.e_mail,"
			+ " ob.location_name location_name_b, ob.addrl1 addrl1_b,ob.addrl2 addrl2_b,ob.city city_b,"
			+ "ob.county county_b,ob.state state_b,ob.country country_b,ob.postcode postcode_b,"
			+ " ob.fax fax_b,ob.telephone telephone_b,ob.contact_firname contact_firname_b,"
			+ "ob.contact_surname contact_surname_b,ob.cell_phone cell_phone_b,ob.e_mail e_mail_b "
			+ " ,os.PROVINCE ship_province,ob.PROVINCE bill_province, os.company_name ship_company_name, "
			+ " ob.company_name bill_company_name, o.currency,ob.VAT_NUMBER "
			+ " from org_address os,org_address ob ,organization o"
			+ " where o.org_id=os.org_id(+) and os.addr_type ='1' and o.org_id=ob.org_id(+) and ob.addr_type ='2'  "
			+ " and o.org_id = ? ";
		String[] aParam = { com_sys_id };
		Vector<Hashtable<String, Object>> configurationList = db.getQuery(sql, aParam);
		return configurationList;
	}

	// get TPM Id by customer org id
	private String getDefaultTpmId(DBBean db, String customerOrgId) throws SQLException
	{
		String sql = "select tpm_sys_id from TPM_CUSTOMER_LINK "
			+ " where customer_sys_id=:CUSTOMER_SYS_ID and rma_category='RUG'";
		Map<String, Object> params = new HashMap<>();
		params.put("CUSTOMER_SYS_ID", customerOrgId);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
		String tpmId = null;
		if (CollectionUtils.isNotEmpty(list))
			tpmId = list.get(0).get("TPM_SYS_ID").toString();
		return tpmId;
	}

	// get user info by its emp_sys_id or org_id
	public void setLoginUserInfo(DBBean db) throws SQLException
	{
		Vector<Hashtable<String, Object>> ticket ;
		if (StringUtils.isNotEmpty(m1190Form.getEmp_sys_id()))
		{
			ticket = getLoginUserById(db, m1190Form.getEmp_sys_id());
		}
		else
		{
			ticket = getLoginUserByOrgId(db, m1190Form.getOrg_id());
		}
		if (ticket != null)
		{
			m1190Form.setCustomer_name((ticket.get(0)).get("ORG_ENG_NAME").toString());
			m1190Form.setShiptolocation((ticket.get(0)).get("LOCATION_NAME").toString());
			m1190Form.setBilltolocation((ticket.get(0)).get("LOCATION_NAME_B").toString());
			m1190Form.setShiptoaddr((ticket.get(0)).get("ADDRL1").toString());
			m1190Form.setShiptoaddr2((ticket.get(0)).get("ADDRL2").toString());
			m1190Form.setShiptocity((ticket.get(0)).get("CITY").toString());
			m1190Form.setShiptoCounty((ticket.get(0)).get("COUNTY").toString());
			m1190Form.setShiptocountry((ticket.get(0)).get("COUNTRY").toString());

			m1190Form.setShiptoState((ticket.get(0)).get("STATE").toString());
			m1190Form.setShiptoCompanyName((ticket.get(0)).get("SHIP_COMPANY_NAME").toString());

			m1190Form.setShiptozip((ticket.get(0)).get("POSTCODE").toString());
			m1190Form.setBilltoaddr((ticket.get(0)).get("ADDRL1_B").toString());
			m1190Form.setBilltoaddr2((ticket.get(0)).get("ADDRL2_B").toString());
			m1190Form.setBilltocity((ticket.get(0)).get("CITY_B").toString());
			m1190Form.setBilltoCounty((ticket.get(0)).get("COUNTY_B").toString());
			m1190Form.setBilltocountry((ticket.get(0)).get("COUNTRY_B").toString());

			m1190Form.setBilltoState((ticket.get(0)).get("STATE_B").toString());
			m1190Form.setBilltoCompanyName((ticket.get(0)).get("BILL_COMPANY_NAME").toString());

			m1190Form.setBilltozip((ticket.get(0)).get("POSTCODE_B").toString());
			m1190Form.setUsername((ticket.get(0)).get("EMP_PID").toString());
			m1190Form.setFirstname(NullTranslator.avoidNull(ticket.get(0).get("EMP_ENG_NAME")));
			m1190Form.setPayment_term((ticket.get(0)).get("PAYMENT_TERM").toString().trim());

			m1190Form.setShiptoFirstname((ticket.get(0)).get("CONTACT_FIRNAME").toString());
			m1190Form.setBilltoFirstname((ticket.get(0)).get("CONTACT_FIRNAME_B").toString());
			m1190Form.setShiptoSurname((ticket.get(0)).get("CONTACT_SURNAME").toString());
			m1190Form.setBilltoSurname((ticket.get(0)).get("CONTACT_SURNAME_B").toString());
			m1190Form.setShiptophone((ticket.get(0)).get("TELEPHONE").toString());
			m1190Form.setBilltophone((ticket.get(0)).get("TELEPHONE_B").toString());
			m1190Form.setShiptoFax((ticket.get(0)).get("FAX").toString());
			m1190Form.setBilltoFax((ticket.get(0)).get("FAX_B").toString());
			m1190Form.setShiptoMobile((ticket.get(0)).get("CELL_PHONE").toString());
			m1190Form.setBilltoMobile((ticket.get(0)).get("CELL_PHONE_B").toString());
			m1190Form.setShiptoEmail((ticket.get(0)).get("E_MAIL").toString());
			m1190Form.setBilltoEmail((ticket.get(0)).get("E_MAIL_B").toString());
			m1190Form.setBillVatNumber((ticket.get(0)).get("VAT_NUMBER").toString());
			// set tpm id
			String tpmId = getDefaultTpmId(db, ticket.get(0).get("ORG_ID").toString());
			m1190Form.setTpmId(tpmId);

			// set currency
			m1190Form.setCurrency((String) ticket.get(0).get("CURRENCY"));
		}
	}

	// update user account:
	// 1. update address
	// 2. update login
	// 3. update customer default TPM, and login user default ship address
	public boolean modfiyUser(DBBean db) throws SQLException
	{
		String emp_sys_id = m1190Form.getEmp_sys_id();
		String org_id = m1190Form.getOrg_id();
		String sql  ;

		String shiptoLocation = Translator.EncodeHtml(m1190Form.getShiptolocation());
		String billtoLocation = Translator.EncodeHtml(m1190Form.getBilltolocation());

		String shiptofirstname = Translator.EncodeHtml(m1190Form.getShiptoFirstname());
		String shiptosurname = Translator.EncodeHtml(m1190Form.getShiptoSurname());
		String shiptophone = Translator.EncodeHtml(m1190Form.getShiptophone());
		String shiptofax = Translator.EncodeHtml(m1190Form.getShiptoFax());
		String shiptomobile = Translator.EncodeHtml(m1190Form.getShiptoMobile());
		String shiptoemail = Translator.EncodeHtml(m1190Form.getShiptoEmail());

		String billtofirstname = Translator.EncodeHtml(m1190Form.getBilltoFirstname());
		String billtosurname = Translator.EncodeHtml(m1190Form.getBilltoSurname());
		String billtophone = Translator.EncodeHtml(m1190Form.getBilltophone());
		String billtofax = Translator.EncodeHtml(m1190Form.getBilltoFax());
		String billtomobile = Translator.EncodeHtml(m1190Form.getBilltoMobile());
		String billtoemail = Translator.EncodeHtml(m1190Form.getBilltoEmail());

		String shiptoaddr = Translator.EncodeHtml(m1190Form.getShiptoaddr());
		String billtoaddr = Translator.EncodeHtml(m1190Form.getBilltoaddr());
		String shiptocity = Translator.EncodeHtml(m1190Form.getShiptocity());
		String billtocity = Translator.EncodeHtml(m1190Form.getBilltocity());
		String shiptostate = Translator.EncodeHtml(m1190Form.getShiptoState());
		String billtostate = Translator.EncodeHtml(m1190Form.getBilltoState());
		String shiptoCompany = Translator.EncodeHtml(m1190Form.getShiptoCompanyName());
		String billtoCompany = Translator.EncodeHtml(m1190Form.getBilltoCompanyName());

		String shiptocountry = Translator.EncodeHtml(m1190Form.getShiptocountry());
		String billtocountry = Translator.EncodeHtml(m1190Form.getBilltocountry());
		String shiptozip = Translator.EncodeHtml(m1190Form.getShiptozip());
		String billtozip = Translator.EncodeHtml(m1190Form.getBilltozip());
		String payment_term = Translator.EncodeHtml(m1190Form.getPayment_term());
		String shiptoCounty = Translator.EncodeHtml(m1190Form.getShiptoCounty());
		String billtoCounty = Translator.EncodeHtml(m1190Form.getBilltoCounty());
		String shiptoaddr2 = Translator.EncodeHtml(m1190Form.getShiptoaddr2()); 
		String billtoaddr2 = Translator.EncodeHtml(m1190Form.getBilltoaddr2()); 
		String currency = NullTranslator.avoidNull(m1190Form.getCurrency());
		String addrsysidship = db.getSequence("ADDR", "ADDR_SYS_ID", 10);
		String addrsysidbill = db.getSequence("ADDR", "ADDR_SYS_ID", 10);

		// clear all ship to primary flag
		sql = "update org_address set primary_flag='N' where org_id=:ORG_ID and addr_type='1'";
		Map<String, Object> params = new HashMap<>();
		params.put("ORG_ID", org_id);
		db.executeDMLByNamedParam(sql, params);

		sql = "insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2,"
			+ "DISTRICT,CITY,COUNTY,STATE,COUNTRY,POSTCODE,FAX,TELEPHONE,"
			+ "CONTACT_FIRNAME,CONTACT_SURNAME,BUILDING,ROOM,CELL_PHONE,WEB_ADDR,"
			+ "E_MAIL,TITLE,OE_ADDR_ID,PRIMARY_FLAG,PAYMENT_TERM,VAT_CODE,LOCATION_NAME,company_name)"
			+ " values('" + addrsysidship + "','" + org_id + "','1','" + shiptoaddr + "','" + shiptoaddr2 + "',"
			+ "'','" + shiptocity + "','" + shiptoCounty + "','" + shiptostate + "'";

		sql += ",'" + shiptocountry + "','" + shiptozip + "',"
			+ "'" + shiptofax + "','" + shiptophone + "','" + shiptofirstname + "','" + shiptosurname + "','','','"
			+ shiptomobile + "',"
			+ "'','" + shiptoemail + "','','','Y','','','" + shiptoLocation + "','" + shiptoCompany + "')";
		db.executeDML(sql, null);

		sql = "insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2,"
			+ "DISTRICT,CITY,COUNTY,STATE,COUNTRY,POSTCODE,FAX,TELEPHONE,"
			+ "CONTACT_FIRNAME,CONTACT_SURNAME,BUILDING,ROOM,CELL_PHONE,WEB_ADDR,"
			+ "E_MAIL,TITLE,OE_ADDR_ID,PRIMARY_FLAG,PAYMENT_TERM,VAT_CODE,LOCATION_NAME,company_name)"
			+ " values('" + addrsysidbill + "','" + org_id + "','2','" + billtoaddr + "','" + billtoaddr2 + "',"
			+ "'','" + billtocity + "','" + billtoCounty + "',";

		sql += "'" + billtostate + "'";

		sql += ",'" + billtocountry + "','" + billtozip + "',"
			+ "'" + billtofax + "','" + billtophone + "','" + billtofirstname + "','" + billtosurname + "','','','"
			+ billtomobile + "',"
			+ "'','" + billtoemail + "','','','Y','" + payment_term + "','','" + billtoLocation + "','" + billtoCompany
			+ "')";
		db.executeDML(sql, null);

		// for updating address primary flag
		sql = " UPDATE org_address"
			+ "    SET primary_flag = 'N'"
			+ "  WHERE addr_sys_id IN ("
			+ "        SELECT default_ship_address_id"
			+ "       FROM employee"
			+ "      WHERE emp_sys_id ='" + emp_sys_id + "'"
			+ "     UNION ALL"
			+ "     SELECT default_bill_address_id"
			+ "       FROM employee"
			+ "      WHERE emp_sys_id = '" + emp_sys_id + "')";
		db.executeDML(sql, null);

        String pwd =NullTranslator.avoidNull(m1190Form.getPassword());
		LoginBean loginBean = new LoginBean();
		loginBean.changePassword(db, pwd,emp_sys_id);


		sql = " update employee set DEFAULT_SHIP_ADDRESS_ID='" + addrsysidship + "',DEFAULT_BILL_ADDRESS_ID='"
			+ addrsysidbill + "' where EMP_SYS_ID = '" + emp_sys_id + "'";
		db.executeDML(sql, null);

		// update currency
		sql = "Update organization set currency=:CURRENCY where org_id=:CUSTOMER_SYS_ID";
		params = JavaLangUtil.buildMap("CURRENCY", currency,
			"CUSTOMER_SYS_ID", org_id);
		db.executeDMLByNamedParam(sql, params);

		// delete old links if exists
		// sql ="delete from tpm_customer_link where
		// customer_sys_id=:CUSTOMER_SYS_ID and rma_category='RUG'";
		// params = new HashMap<String,Object>();
		// params.put("CUSTOMER_SYS_ID", org_id);
		// db.executeDMLByNamedParam(sql, params);
		//
		// String tpmId = m1190Form.getTpmId();
		// if(StringUtils.isNotEmpty(tpmId))
		// {
		// //then add new link
		// sql = "insert into tpm_customer_link(sys_id,
		// tpm_sys_id,customer_sys_id, rma_category)"
		// +"values ( (select max(to_number(sys_id))+1 from tpm_customer_link),
		// :TPM_ID,:CUSTOMER_SYS_ID,'RUG')";
		// params.put("TPM_ID", tpmId);
		// db.executeDMLByNamedParam(sql, params);
		// }

		// db.commit();
		return true;
	}

	
	/**
	 * update user profile (username, password and user full name)
	 * @param db
	 * @return true if successful, else false
	 * @throws SQLException
	 * @throws IOException 
	 */
	public boolean modfiyUserProfile(DBBean db) throws SQLException
	{
		String emp_sys_id = NullTranslator.avoidNull(m1190Form.getEmp_sys_id());

		String userFirstname = NullTranslator.avoidNull(m1190Form.getFirstname());
		String userName = NullTranslator.avoidNull(m1190Form.getUsername());
		String newPwd = NullTranslator.avoidNull(m1190Form.getPassword());
		String oldPwd = NullTranslator.avoidNull(m1190Form.getOldPassword());
		// check old pwd [if it is from Admin, old password is empty]
		LoginBean loginBean = new LoginBean();
		if (!loginBean.checkPassword(db, emp_sys_id, oldPwd))
			return false;

		//update password
		loginBean.changePassword(db, newPwd, emp_sys_id);

		String sql = " update employee set emp_eng_name=:EMP_NAME   where EMP_SYS_ID = :EMP_SYS_ID ";
		Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID", emp_sys_id,
				"EMP_NAME", userFirstname);
		db.executeDMLByNamedParam(sql, params);

		try {
			String msg = new SupportWSUtil().sendChangingPassword(userName, oldPwd, newPwd, db);
			if (null != msg) {
				System.out.println(msg);
			}
		}catch (Throwable ex){
			ex.printStackTrace();
		}
		return true;

	}
	
	//check if an address is modified or not
	public boolean isAddressChanged(DBBean db, String addressId,  
		String firstname, String surname, String phone, String mobile, String email,
		String company, String addr, String addr2, String city, String state, String zip, String country,String vatNumber) throws SQLException
	{
    	String sql = "select addr_sys_id from org_address where ADDR_SYS_ID=:ADDR_SYS_ID  "
    		+" AND upper(ADDRL1)=upper(:ADDRL1) "
    		+" AND nvl(upper(ADDRL2),' ')=nvl(upper(:ADDRL2), ' ') "
    		+" AND upper(CITY)=upper(:CITY) "
    		+" AND upper(STATE)=upper(:STATE) "
    		+" AND upper(COUNTRY)=upper(:COUNTRY) "
    		+" AND upper(POSTCODE)=upper(:POSTCODE) "
    		+" AND upper(TELEPHONE)=upper(:TELEPHONE) "
    		+" AND upper(E_MAIL)=upper(:E_MAIL) "
    		+" AND upper(CONTACT_FIRNAME)=upper(:CONTACT_FIRNAME) "
    		+" AND nvl(upper(CONTACT_SURNAME),' ')=nvl(upper(:CONTACT_SURNAME),' ') "
    		+" AND nvl(upper(CELL_PHONE),' ')=nvl(upper(:CELL_PHONE), ' ') "
    		+" AND upper(COMPANY_NAME)=upper(:COMPANY_NAME) "
    		+" AND upper(VAT_NUMBER)=upper(:VAT_NUMBER) ";
    	
    	Map<String, Object> params = JavaLangUtil.buildMap(
    		"ADDR_SYS_ID", addressId,  
    		"ADDRL1",addr,
			"ADDRL2",addr2,
			"CITY", city,
			"STATE",state,
			"COUNTRY",country,
			"POSTCODE",zip,
			"TELEPHONE",phone,
			"E_MAIL", email,
			"CONTACT_FIRNAME",firstname,
			"CONTACT_SURNAME",surname,
			"CELL_PHONE",mobile ,
			"COMPANY_NAME", company,"VAT_NUMBER",vatNumber);
    	List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
    	return null==list;
    	
    }

	/**
	 * modify address
	 * @param db
	 * @throws SQLException
	 */
	public void modfiyUserAddress(DBBean db) throws SQLException
	{
		String emp_sys_id = m1190Form.getEmp_sys_id();
		String org_id = m1190Form.getOrg_id();
		String sql;


		String shiptofirstname = Translator.EncodeHtml(m1190Form.getShiptoFirstname());
		String shiptosurname = Translator.EncodeHtml(m1190Form.getShiptoSurname());
		String shiptophone = Translator.EncodeHtml(m1190Form.getShiptophone());
		String shiptofax = Translator.EncodeHtml(m1190Form.getShiptoFax());
		String shiptomobile = Translator.EncodeHtml(m1190Form.getShiptoMobile());
		String shiptoemail = Translator.EncodeHtml(m1190Form.getShiptoEmail());

		String billtofirstname = Translator.EncodeHtml(m1190Form.getBilltoFirstname());
		String billtosurname = Translator.EncodeHtml(m1190Form.getBilltoSurname());
		String billtophone = Translator.EncodeHtml(m1190Form.getBilltophone());
		String billtofax = Translator.EncodeHtml(m1190Form.getBilltoFax());
		String billtomobile = Translator.EncodeHtml(m1190Form.getBilltoMobile());
		String billtoemail = Translator.EncodeHtml(m1190Form.getBilltoEmail());

		String shiptoaddr = Translator.EncodeHtml(m1190Form.getShiptoaddr());
		String billtoaddr = Translator.EncodeHtml(m1190Form.getBilltoaddr());
		String shiptocity = Translator.EncodeHtml(m1190Form.getShiptocity());
		String billtocity = Translator.EncodeHtml(m1190Form.getBilltocity());
		String shiptostate = Translator.EncodeHtml(m1190Form.getShiptoState());
		String billtostate = Translator.EncodeHtml(m1190Form.getBilltoState());
		String shiptoCompany = Translator.EncodeHtml(m1190Form.getShiptoCompanyName());
		String billtoCompany = Translator.EncodeHtml(m1190Form.getBilltoCompanyName());

		String shiptocountry = Translator.EncodeHtml(m1190Form.getShiptocountry());
		String billtocountry = Translator.EncodeHtml(m1190Form.getBilltocountry());
		String shiptozip = Translator.EncodeHtml(m1190Form.getShiptozip());
		String billtozip = Translator.EncodeHtml(m1190Form.getBilltozip());
		String payment_term = Translator.EncodeHtml(m1190Form.getPayment_term());
		String shiptoCounty = Translator.EncodeHtml(m1190Form.getShiptoCounty());
		String billtoCounty = Translator.EncodeHtml(m1190Form.getBilltoCounty());
		String shiptoaddr2 = Translator.EncodeHtml(m1190Form.getShiptoaddr2()); 
		String billtoaddr2 = Translator.EncodeHtml(m1190Form.getBilltoaddr2());
		
		String billVatNumber = Translator.EncodeHtml(m1190Form.getBillVatNumber());
		
		//get ship to and bill to of the user
		sql ="select e.*   "
			+ "  from employee e   "
			+ "  where e.emp_sys_id=:EMP_SYS_ID ";
		Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID",emp_sys_id);
		List<Map<String, Object>> empList = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isEmpty(empList))
			return;
		String addrsysidship=NullTranslator.avoidNull(empList.get(0).get("DEFAULT_SHIP_ADDRESS_ID"));
		String addrsysidbill=NullTranslator.avoidNull(empList.get(0).get("DEFAULT_BILL_ADDRESS_ID"));
		
		
        if(addrsysidship.isEmpty() || isAddressChanged( db, addrsysidship, 
			shiptofirstname, shiptosurname, shiptophone, shiptomobile, shiptoemail,
			shiptoCompany, shiptoaddr, shiptoaddr2, shiptocity, shiptostate, shiptozip, shiptocountry,null))
        {
        	addrsysidship = db.getSequence("ADDR", "ADDR_SYS_ID", 10);
        	// clear all ship to primary flag
			sql = "update org_address set primary_flag='N' where org_id=:ORG_ID and addr_type='1'";
			params = new HashMap<>();
			params.put("ORG_ID", org_id);
			db.executeDMLByNamedParam(sql, params);
	
			sql = "insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2,"
				+ "DISTRICT,CITY,COUNTY,STATE,COUNTRY,POSTCODE,FAX,TELEPHONE,"
				+ "CONTACT_FIRNAME,CONTACT_SURNAME,BUILDING,ROOM,CELL_PHONE,WEB_ADDR,"
				+ "E_MAIL,TITLE,OE_ADDR_ID,PRIMARY_FLAG,PAYMENT_TERM,VAT_CODE,LOCATION_NAME,company_name)"
				+ " values('" + addrsysidship + "','" + org_id + "','1','" + shiptoaddr + "','" + shiptoaddr2 + "',"
				+ "'','" + shiptocity + "','" + shiptoCounty + "','" + shiptostate + "'";
	
			sql += ",'" + shiptocountry + "','" + shiptozip + "',"
				+ "'" + shiptofax + "','" + shiptophone + "','" + shiptofirstname + "','" + shiptosurname + "','','','"
				+ shiptomobile + "',"
				+ "'','" + shiptoemail + "','','','Y','','','" + shiptocity + "','" + shiptoCompany + "')";
			db.executeDML(sql, null);
        }
        if(addrsysidbill.isEmpty() || isAddressChanged(db,  addrsysidbill,
			billtofirstname, billtosurname, billtophone, billtomobile, billtoemail,
			billtoCompany, billtoaddr, billtoaddr2, billtocity, billtostate, billtozip, billtocountry,billVatNumber))
        {
        	addrsysidbill = db.getSequence("ADDR", "ADDR_SYS_ID", 10);
			sql = "insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2,"
				+ "DISTRICT,CITY,COUNTY,STATE,COUNTRY,POSTCODE,FAX,TELEPHONE,"
				+ "CONTACT_FIRNAME,CONTACT_SURNAME,BUILDING,ROOM,CELL_PHONE,WEB_ADDR,"
				+ "E_MAIL,TITLE,OE_ADDR_ID,PRIMARY_FLAG,PAYMENT_TERM,VAT_CODE,LOCATION_NAME,company_name,VAT_NUMBER)"
				+ " values('" + addrsysidbill + "','" + org_id + "','2','" + billtoaddr + "','" + billtoaddr2 + "',"
				+ "'','" + billtocity + "','" + billtoCounty + "',";
	
			sql += "'" + billtostate + "'";
	
			sql += ",'" + billtocountry + "','" + billtozip + "',"
				+ "'" + billtofax + "','" + billtophone + "','" + billtofirstname + "','" + billtosurname + "','','','"
				+ billtomobile + "',"
				+ "'','" + billtoemail + "','','','Y','" + payment_term + "','','" + billtocity + "','" + billtoCompany
				+ "','"+billVatNumber+"')";
			db.executeDML(sql, null);
        }

		// for updating address primary flag
		sql = " UPDATE org_address"
			+ "    SET primary_flag = 'N'"
			+ "  WHERE addr_sys_id IN ("
			+ "        SELECT default_ship_address_id"
			+ "       FROM employee"
			+ "      WHERE emp_sys_id ='" + emp_sys_id + "'"
			+ "     UNION ALL"
			+ "     SELECT default_bill_address_id"
			+ "       FROM employee"
			+ "      WHERE emp_sys_id = '" + emp_sys_id + "')";
		db.executeDML(sql, null);

		 
		sql = " update employee set DEFAULT_SHIP_ADDRESS_ID='" + addrsysidship + "',DEFAULT_BILL_ADDRESS_ID='"
			+ addrsysidbill + "' where EMP_SYS_ID = '" + emp_sys_id + "'";
		db.executeDML(sql, null);
		
	}

	/**
	 * update a user's default ship address 
	 * @param db
	 * @throws SQLException
	 */
	public void modfiyUserShipAddress(DBBean db) throws SQLException
	{
		String emp_sys_id = m1190Form.getEmp_sys_id();
		String org_id = m1190Form.getOrg_id();
		String sql  ;


		String shiptofirstname = Translator.EncodeHtml(m1190Form.getShiptoFirstname());
		String shiptosurname = Translator.EncodeHtml(m1190Form.getShiptoSurname());
		String shiptophone = Translator.EncodeHtml(m1190Form.getShiptophone());
		String shiptofax = Translator.EncodeHtml(m1190Form.getShiptoFax());
		String shiptomobile = Translator.EncodeHtml(m1190Form.getShiptoMobile());
		String shiptoemail = Translator.EncodeHtml(m1190Form.getShiptoEmail());


		String shiptoaddr = Translator.EncodeHtml(m1190Form.getShiptoaddr());
		String shiptocity = Translator.EncodeHtml(m1190Form.getShiptocity());
		String shiptostate = Translator.EncodeHtml(m1190Form.getShiptoState());
		String shiptoCompany = Translator.EncodeHtml(m1190Form.getShiptoCompanyName());

		String shiptocountry = Translator.EncodeHtml(m1190Form.getShiptocountry());
		String shiptozip = Translator.EncodeHtml(m1190Form.getShiptozip());
		String shiptoCounty = Translator.EncodeHtml(m1190Form.getShiptoCounty());
		String shiptoaddr2 = Translator.EncodeHtml(m1190Form.getShiptoaddr2()); 
		
		//get ship to and bill to of the user
		sql ="select e.*   "
			+ "  from employee e   "
			+ "  where e.emp_sys_id=:EMP_SYS_ID ";
		Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID",emp_sys_id);
		List<Map<String, Object>> empList = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isEmpty(empList))
			return;
		String addrsysidship=NullTranslator.avoidNull(empList.get(0).get("DEFAULT_SHIP_ADDRESS_ID"));
		
		
        if(addrsysidship.isEmpty() || isAddressChanged( db, addrsysidship, 
			shiptofirstname, shiptosurname, shiptophone, shiptomobile, shiptoemail,
			shiptoCompany, shiptoaddr, shiptoaddr2, shiptocity, shiptostate, shiptozip, shiptocountry,null))
        {
        	addrsysidship = db.getSequence("ADDR", "ADDR_SYS_ID", 10);
        	// clear all ship to primary flag
			sql = "update org_address set primary_flag='N' where org_id=:ORG_ID and addr_type='1'";
			params = new HashMap<>();
			params.put("ORG_ID", org_id);
			db.executeDMLByNamedParam(sql, params);
	
			sql = "insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2,  "
				+ "CITY,COUNTY,STATE,COUNTRY,POSTCODE,FAX,TELEPHONE,  "
				+ "CONTACT_FIRNAME,CONTACT_SURNAME,CELL_PHONE,  "
				+ "E_MAIL,PRIMARY_FLAG,PAYMENT_TERM,LOCATION_NAME,COMPANY_NAME)  "
				+ "VALUES(:ADDR_SYS_ID,:ORG_ID,'1',:ADDRL1,:ADDRL2,  "
				+ ":CITY,:COUNTY,:STATE,:COUNTRY,:POSTCODE,:FAX,:TELEPHONE,  "
				+ ":CONTACT_FIRNAME,:CONTACT_SURNAME,:CELL_PHONE,  "
				+ ":E_MAIL,:PRIMARY_FLAG,'',:LOCATION_NAME,:COMPANY_NAME) ";
			params = JavaLangUtil.buildMap("ADDR_SYS_ID",addrsysidship,
				"ORG_ID", org_id,
				"ADDRL1", shiptoaddr,
				"ADDRL2", "",
				"CITY",shiptocity
				,"COUNTY",shiptoCounty
				,"STATE",shiptostate
				,"COUNTRY",shiptocountry
				,"POSTCODE",shiptozip
				,"FAX",shiptofax
				,"TELEPHONE",shiptophone
				,"CONTACT_FIRNAME",shiptofirstname
				,"CONTACT_SURNAME",shiptosurname
				,"CELL_PHONE",shiptophone
				, "E_MAIL",shiptoemail
				,"PRIMARY_FLAG","Y"
				,"LOCATION_NAME",shiptocity
				,"COMPANY_NAME",shiptoCompany);
			db.executeDMLByNamedParam(sql, params); 
        }
         
		sql = " update employee set DEFAULT_SHIP_ADDRESS_ID='" + addrsysidship + "'  where EMP_SYS_ID = '" + emp_sys_id + "'";
		db.executeDML(sql, null);
		
	}
	/**
	 * updae PRS info
	 * 	ORGANIZATION.MAIN_BUSINESS = VERTICAL MARKET
		EMPLOYE.JOB_TITLE_SYS_ID = JOB
		EMPLOYEE.CONTACT_PREF
	 * @param db
	 * @param empSysId
	 * @param verticalMarket
	 * @param job
	 * @param contactPref
	 * @throws SQLException
	 */
	public void modfiyUsePRSInfo(DBBean db,String empSysId, String verticalMarket, String job,String contactPref) throws SQLException
	{
		//update //employee
		String sql = "update employee set JOB_TITLE_SYS_ID=:JOB,CONTACT_PREF=:CONTACT_PREF"
			+ " where emp_sys_id=:EMP_SYS_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("JOB", job,
			"CONTACT_PREF", contactPref,
			"EMP_SYS_ID", empSysId);
		db.executeDMLByNamedParam(sql, params);
		
		//update organization
		sql = "update ORGANIZATION set MAIN_BUSINESS=:MAIN_BUSINESS "
			+ " where org_id in (select com_id from employee where emp_sys_id=:EMP_SYS_ID)";
		params = JavaLangUtil.buildMap("MAIN_BUSINESS", verticalMarket,
			"EMP_SYS_ID", empSysId);
		db.executeDMLByNamedParam(sql, params);
	}
}
