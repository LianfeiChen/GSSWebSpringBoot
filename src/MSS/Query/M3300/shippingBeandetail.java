package MSS.Query.M3300;

import com.mitac.db.DBBean;

import java.sql.SQLException;
import java.util.Hashtable;
import java.util.List;

/* <p>Title:W2100 Register RMA </p>
 * <p>Description: W2100 Web RMA Apply</p>
 * <p>Copyright: Copyright (c) 2004-9-21</p>
 * <p>Company: </p>
 * @author Kelvin
 * @version 1.0
 * 这个Bean是为了得到Shippingaddress的下拉框和处理下拉连动改变的一些字段的内容
 */

public class shippingBeandetail
{
	private String address = "";
	private String address2 = "";
	private String contactName = "";
	private String cusname = "";
	private String orgid = "";
	private String cell = "";
	private String city = "";
	private String email = "";
	private String fax = "";
	private String district = "";
	private String phone = "";
	private String state = "";
	private String province = "";
	private String state1 = "";
	private String zip = "";
	private String country = "";
	private String county = "";
	private String sql = "";
	private String updateship = "";// 用来记录连动时要打印的内容
	private String attention1 = "";
	private String attention2 = "";
	private String ext = "";// sunny

	private String location_name = "";// 用来记录连动时要打印的内容
	private String addressId = "";
	private String comid = "";
	private String firstname = "";
	private String surname = "";
	private String addressType = "";
	private boolean haveAddress = false;

	public void setAddressType(String addressType)
	{
		this.addressType = addressType;
	}

	public String getAddressType()
	{
		return this.addressType;
	}

	public boolean getHaveAddress()
	{
		return this.haveAddress;
	}

	public void setRmaid(String rmaid)
	{
		// this.rmaid = rmaid;
	}

	public void setOrgid(String orgid)
	{
		this.orgid = orgid;
	}

	public String getAddressId()
	{
		return this.addressId;
	}

	public shippingBeandetail()
	{

	}

	public String getRmaid(String rmaid) throws Exception
	{
		DBBean db = DBBean.createInstance();
		db.getConnection();
		String sql = "select customer_sys_id from rma_main where rma_batch_sys_id='" + rmaid + "'";
		List<Hashtable<String, Object>> result = db.getQuery(sql, null);
		db.closeConnection();
		String orgid = (String) result.get(0).get("CUSTOMER_SYS_ID");
		return orgid;
	}

	public void setSqlorgid(String orgid)
	{
		this.sql = "select oen.org_eng_name,oen.Contact_Person_Name,oen.ORG_TEL,oen.ORG_FAX_ID,oa.addrl1,oen.ORG_MOBIL,oa.city,"
			+ "oa.state,oa.POSTCODE,oen.ORG_MAIL,oa.country,oa.CONTACT_FIRNAME,oa.org_id,oa.DISTRICT,oa.STATE,oa.PROVINCE,oa.COUNTY,oa.CONTACT_SURNAME  "
			+ "from org_address oa,organization oen "
			+ "where oa.org_id=oen.org_id and oen.org_id='" + orgid + "'";
		if (addressType.compareTo("ship") == 0)
		{
			// sql +=" AND addr_type in ('1','3')";
			sql += " AND addr_type ='1'";
		}
		else if (addressType.compareTo("bill") == 0)
		{
			sql += " AND addr_type in ('2','4') order by addr_type";
		}
	}

	public void setSqlcomid(String comid)
	{
		this.sql = "select oen.org_eng_name,oen.Contact_Person_Name,oen.ORG_TEL,oen.ORG_FAX_ID,oa.addrl1,oen.ORG_MOBIL,oa.city,"
			+ "oa.state,oa.POSTCODE,oen.ORG_MAIL,oa.country,oa.CONTACT_FIRNAME,oa.org_id,oa.DISTRICT,oa.STATE,oa.PROVINCE,oa.COUNTY,oa.CONTACT_SURNAME  "
			+ "from org_address oa,organization oen "
			+ "where oa.org_id=oen.org_id and oen.org_id='" + comid + "'";
		if (addressType.compareTo("ship") == 0)
		{
			// sql +=" AND addr_type in ('1','3')";
			sql += " AND addr_type ='1'";
		}
		else if (addressType.compareTo("bill") == 0)
		{
			sql += " AND addr_type in ('2','4') order by addr_type";
		}
	}

	public void setSqladdr(String addr)
	{
		addressId = addr;// change
		this.sql = "select oa.COMPANY_NAME,oen.Contact_Person_Name,oen.ORG_TEL,oen.ORG_FAX_ID,oa.addrl1,oen.ORG_MOBIL,oa.city,"
			+ "oa.state,oa.POSTCODE,oen.ORG_MAIL,oa.country,oa.CONTACT_FIRNAME,oa.org_id,oa.DISTRICT,oa.STATE,oa.PROVINCE,oa.COUNTY,oa.CONTACT_SURNAME,oa.ADDRL2  "
			+ "from org_address oa,organization oen "
			+ " where ADDR_SYS_ID='" + addr + "' and oa.org_id=oen.org_id";
	}

	public void setSqladdr(String addr, String sLang)
	{
		addressId = addr;// change
		this.sql = "select oa.COMPANY_NAME,oen.Contact_Person_Name,oen.ORG_TEL,oen.ORG_FAX_ID,oa.addrl1,oen.ORG_MOBIL,oa.city,"
			+ "oa.state,oa.POSTCODE,oen.ORG_MAIL,"
			+ " mss_util.translate_category(oa.country,'AREA','" + sLang + "') country ,oa.CONTACT_FIRNAME,oa.org_id,oa.DISTRICT,oa.STATE,oa.PROVINCE,oa.COUNTY,oa.CONTACT_SURNAME,oa.ADDRL2  "
			+ "from org_address oa,organization oen "
			+ " where ADDR_SYS_ID='" + addr + "' and oa.org_id=oen.org_id";
	}

	public void setshippindetail()
	{
		DBBean db = DBBean.createInstance();
		try
		{
			db.getConnection();

			List<Hashtable<String, Object>> rmaList = db.getQuery(sql, null);
			if (rmaList != null && rmaList.size() > 0)
			{
				this.haveAddress = true;
				Hashtable<String, Object> hash = rmaList.get(0);
				this.cusname = (String) hash.get("COMPANY_NAME");
				this.contactName = (String) hash.get("CONTACT_PERSON_NAME");
				this.phone = (String) hash.get("ORG_TEL");
				this.fax = (String) hash.get("ORG_FAX_ID");
				this.address = (String) hash.get("ADDRL1");
				this.cell = (String) hash.get("ORG_MOBIL");
				this.city = (String) hash.get("CITY");
				this.state = (String) hash.get("STATE");
				this.state1 = (String) hash.get("STATE");
				this.zip = (String) hash.get("POSTCODE");
				this.email = (String) hash.get("ORG_MAIL");
				this.country = (String) hash.get("COUNTRY");
				this.firstname = (String) hash.get("CONTACT_FIRNAME");
				this.comid = (String) hash.get("ORG_ID");
				this.district = (String) hash.get("DISTRICT");
				// this.state = (String)hash.get(14);
				this.province = (String) hash.get("PROVINCE");
				this.county = (String) hash.get("COUNTY");
				this.surname = (String) hash.get("CONTACT_SURNAME");
				this.attention1 = (String) hash.get("CONTACT_PERSON_NAME");
				this.attention2 = (String) hash.get("ORG_TEL");
				// this.ext=(String)hash.get(14);//sunny
				this.address2 = (String) hash.get("ADDRL2");

			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		db.closeConnection();
	}

	public String getContact_name()
	{
		return attention1 + " " + attention2;
	}

	public String getExt()
	{
		// System.out.println("the ext is:"+ext);
		return ext;
	}// sunny

	public String getAttention1()
	{
		return attention1;
	}

	public String getAttention2()
	{
		return attention2;
	}

	public String getCusname()
	{
		return cusname;
	}

	public String getCounty()
	{
		return county;
	}

	public String getProvince()
	{
		return province;
	}

	public String getState()
	{
		return state;
	}

	public String getAddress()
	{
		return address;
	}

	public String getAddress2()
	{
		return address2;
	}

	public String getDistrict()
	{
		return district;
	}

	public String getCell()
	{
		return cell;
	}

	public String getCity()
	{
		return city;
	}

	public String getComid()
	{
		return comid;
	}

	public String getOrgid()
	{
		return orgid;
	}

	public String getEmail()
	{
		return email;
	}

	public String getFax()
	{
		return fax;
	}

	public String getFirstname()
	{
		return firstname;
	}

	public String getSurname()
	{
		return surname;
	}

	public String getPhone()
	{
		return this.phone;
	}

	public String getState1()
	{
		return state1;
	}

	public String getZip()
	{
		return zip;
	}

	public String getContactName()
	{
		return contactName;
	}

	public String getCountry()
	{
		return country;
	}

	public String getSql()
	{
		return sql;
	}

	public String getLocation_name()
	{
		return location_name;
	}

	public String getUpdateship() throws SQLException
	{
		StringBuffer str1 = new StringBuffer();
		str1.append("parent.document.forms[0].address.value=\"" + this.address + "\";\n");
		str1.append("parent.document.forms[0].city.value=\"" + this.city + "\";\n");
		str1.append("parent.document.forms[0].attention1.value=\"" +
			this.attention1 + "\";\n");
		str1.append("parent.document.forms[0].attention2.value=\"" +
			this.attention2 + "\";\n");
		if (this.state == "")
		{
			this.state = "0";
		}
		str1.append("parent.document.forms[0].state.value=\"" + this.state + "\";\n");
		str1.append("parent.document.forms[0].state1.value=\"" + this.state1 + "\";\n");
		str1.append("parent.document.forms[0].zip.value=\"" + this.zip + "\";\n");
		str1.append("parent.document.forms[0].ext.value=\"" + this.ext +
			"\";\n");// sunny
		DBBean db = DBBean.createInstance();
		db.getConnection();
		String sql = "select distinct area_en_name from area where area_en_name='" + this.country + "'";
		List<?> vCountry = db.getQuery(sql, null);
		if (vCountry != null)
		{
			str1.append("for (i=0;i<parent.document.forms[0].country.options.length;i++){\n");
			str1.append("  if(parent.document.forms[0].country.options[i].text==\"" + this.country + "\"){\n");
			str1.append("    parent.document.forms[0].country.options[i].selected=\"true\";\n");
			str1.append("  }\n");
			str1.append("}\n");
		}
		else
		{
			str1.append("parent.document.forms[0].country.value=\"\";\n");
		}
		if (this.country.compareTo("USA") == 0)
		{
			str1.append("parent.document.all.state.style.display=\"\";");
			str1.append("parent.document.all.state1.style.display=\"none\";");
		}
		else
		{
			str1.append("parent.document.all.state1.style.display=\"\";");
			str1.append("parent.document.all.state.style.display=\"none\";");
		}

		db.closeConnection();
		updateship = str1.toString();
		return updateship;
	}

	public String getUpdatebill() throws SQLException
	{
		StringBuffer str1 = new StringBuffer();
		/*
		 * str1.append("parent.document.forms[0].phone.value=\""+this.phone+"\";\n");
		 * str1.append("parent.document.forms[0].attention1.value=\""+this.attention1+"\";\n");
		 * str1.append("parent.document.forms[0].attention2.value=\""+this.attention2+"\";\n");
		 * str1.append("parent.document.forms[0].fax.value=\""+this.fax+"\";\n");
		 */
		str1.append("parent.document.forms[0].billAddress.value=\"" + this.address + "\";\n");
		// str1.append("parent.document.forms[0].cell.value=\""+this.cell+"\";\n");
		str1.append("parent.document.forms[0].billCity.value=\"" + this.city + "\";\n");
		str1.append("parent.document.forms[0].billattention1.value=\"" +
			this.attention1 + "\";\n");
		str1.append("parent.document.forms[0].billattention2.value=\"" +
			this.attention2 + "\";\n");
		if (this.state == "")
		{
			this.state = "0";
		}
		str1.append("parent.document.forms[0].billState.value=\"" + this.state + "\";\n");
		str1.append("parent.document.forms[0].billState1.value=\"" + this.state1 + "\";\n");
		str1.append("parent.document.forms[0].billZip.value=\"" + this.zip + "\";\n");
		// str1.append("parent.document.forms[0].email.value=\""+this.email+"\";\n");
		DBBean db = DBBean.createInstance();
		db.getConnection();
		String sql = "select distinct area_en_name from area where area_en_name='" + this.country + "'";
		List<?> vCountry = db.getQuery(sql, null);
		if (vCountry != null)
		{
			str1.append("for (i=0;i<parent.document.forms[0].billCountry.options.length;i++){\n");
			str1.append("  if(parent.document.forms[0].billCountry.options[i].text==\"" + this.country + "\"){\n");
			str1.append("    parent.document.forms[0].billCountry.options[i].selected=\"true\";\n");
			str1.append("  }\n");
			str1.append("}\n");
		}
		else
		{
			str1.append("parent.document.forms[0].billCountry.value=\"\";\n");
		}
		if (this.country.compareTo("USA") == 0)
		{
			str1.append("parent.document.all.billState.style.display=\"\";");
			str1.append("parent.document.all.billState1.style.display=\"none\";");
		}
		else
		{
			str1.append("parent.document.all.billState1.style.display=\"\";");
			str1.append("parent.document.all.billState.style.display=\"none\";");
		}

		db.closeConnection();
		updateship = str1.toString();
		return updateship;
	}

}
