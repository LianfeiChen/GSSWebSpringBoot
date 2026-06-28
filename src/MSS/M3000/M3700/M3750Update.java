package MSS.M3000.M3700;


import java.sql.SQLException;

import com.mitac.db.DBBean;
import com.mitac.utils.CharsetTranslator;

public class M3750Update
{
	private M3750ActionForm m3750;

	public M3750Update()
	{

	}

	public void setM3750(M3750ActionForm m3750)
	{
		this.m3750 = m3750;
	}

	public String getM3750(String m3750)
	{
		return m3750;
	}

	public boolean getModify() throws SQLException  
	{

		DBBean db = DBBean.createInstance();
		db.getConnection();

		String addrSysId = db.getSequence("ADDR", "ADDR_SYS_ID", 10); // 获取地址的流水号

		StringBuffer str = new StringBuffer();
		str.append("insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2, ");
		str.append("DISTRICT,CITY,COUNTY,PROVINCE,STATE,COUNTRY,POSTCODE,FAX,TELEPHONE, ");
		str.append("CONTACT_FIRNAME,CONTACT_SURNAME,BUILDING,ROOM,CELL_PHONE,WEB_ADDR, ");
		str.append("E_MAIL,OE_ADDR_ID,PAYMENT_TERM,VAT_CODE,LOCATION_NAME) ");
		str.append(" values('" + addrSysId + "','" + m3750.getCustSysId() + "','3','" +
			CharsetTranslator.signToAscii(m3750.getAddr1()));
		str.append("','" + CharsetTranslator.signToAscii(m3750.getAddr2()) + "',");
		str.append("'','" + CharsetTranslator.signToAscii(m3750.getCity()) + "','','','','" +
			CharsetTranslator.signToAscii(m3750.getCountry()) + "','");
		str.append(CharsetTranslator.signToAscii(m3750.getZip()) + "',");
		str.append("'" + CharsetTranslator.signToAscii(m3750.getFax()) + "','" +
			CharsetTranslator.signToAscii(m3750.getTel()) + "','");
		str.append(CharsetTranslator.signToAscii(m3750.getFirstname()) + "','" +
			CharsetTranslator.signToAscii(m3750.getSurname()) + "','','',");
		str.append("'','','','','','','')");
		db.executeDML(str.toString(), null); // 插入一条新地址
		String sql = "update rma_detail set shipto_sys_id='" + addrSysId + "' where rma_line_sys_id='" +
			m3750.getRmano() + "'";
		db.executeDML(sql, null);

		db.closeConnection();
		return true;
	}

}
