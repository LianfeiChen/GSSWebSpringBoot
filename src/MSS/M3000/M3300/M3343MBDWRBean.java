package MSS.M3000.M3300;

import java.sql.SQLException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import com.getac.gss.constants.PSServiceType;
import com.mitac.db.DBBean;

import java.util.Date;
import java.util.Vector;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import MSS.Query.HashCategory;
import MSS.Query.UnitWarrantyInfoBean;

import com.mitac.utils.ListTool;

public class M3343MBDWRBean
{

    public M3343MBDWRBean()
    {
    }

    /**
     * get model by part number
     *
     * @param sn String
     */
    public Map<String,Object>[] getModelList(String category)
    {
        //for multi language.
        DBBean db = DBBean.createInstance();
        try
        {
            db.getConnection();
            String sql = "  select * from com_model where upper(PM_PART_CATEGORY_SYS_ID) ='" + category.toUpperCase() + "' and STATUS = 1 order by COM_MODEL_NAME";
            Vector<Hashtable<String, Object>> vErrorCode = db.getQuery(sql, null);
            
            //convert list to array
            Map<String,Object>[] htErrorCodeType =  ListTool.list2Array(vErrorCode);

            return htErrorCodeType;
        }
        catch (Exception ex)
        {
            return null;
        }
        finally
        {
            db.closeConnection();
        }
    }
    /**
     * check AssetTagNo from  BMW_ORDER_PACK_RECORD
     * @param assetTagNo
     * @return ORDER_PACK list :Hashtable<String,Object>
     */
    public Map<String,Object>[] checkAssetTagNo(String assetTagNo){
    	 //for multi language.
        DBBean db = DBBean.createInstance();
        try
        {
            db.getConnection();
            String sql = "  select * from BMW_ORDER_PACK_RECORD where upper(NOTEBOOK_ASSET_TAG) ='" + assetTagNo.trim().toUpperCase() + "' "
            		+ "or upper(LCD_ASSET_TAG) ='" + assetTagNo.trim().toUpperCase() + "'";
            Vector<Hashtable<String, Object>> vPack = db.getQuery(sql, null);
            
            //convert list to array
            Map<String,Object>[] htPackList =  ListTool.list2Array(vPack);
            return htPackList;
        }
        catch (Exception ex)
        {
            return null;
        }
        finally
        {
            db.closeConnection();
        }
    }
    /**
     * get model by part number
     *
     * @param sn String
     */
    public Hashtable<String, Object> getModelInfo(String sn)
    {
        DBBean db = DBBean.createInstance();
        try
        {
            db.getConnection();

            //get model and pn
            Hashtable<String, Object> modelInfo = null;
            String sql = "   select  c.com_part_sys_id, c.com_model_id, c.com_part_id, to_char(g.ship_date, 'yyyy-mm-dd') ship_date,"
                + "        mss_util.code2name (c.com_model_id, 'model') com_model_name,g.WARRANTY_EXPIRED_DATE"
                + "        ,case when g.WARRANTY_EXPIRED_DATE>sysdate then '0' else '1' end warranty"
                + "         from GS_DW_WARRANTY_DETAILS  g, com_part c where serial_number='" + sn + "' AND g.ITEM_NUMBER = c.com_part_id"
                + "         order by WARRANTY_EXPIRED_DATE desc";
            Vector<Hashtable<String, Object>> vList = db.getQuery(sql, null);
            if (vList != null)
            {
                modelInfo = vList.get(0);
            }
            else
            {
                modelInfo = new Hashtable<String, Object>();
                modelInfo.put("COM_PART_ID", "");
                modelInfo.put("COM_MODEL_ID", "");
                modelInfo.put("WARRANTY", "1");//OOW

            }
            
            //get warranty Date
            UnitWarrantyInfoBean uwib = new UnitWarrantyInfoBean();
            Date expiryDate=uwib.getExpiryDate(sn, db);
            //if expiryDate is not null, then change warrantyDate
            //get warranty
            if (null!=expiryDate)
            {
            	Date now = new Date();
            	String warrantyType = "0";
            	if(now.after(expiryDate))
            		warrantyType = "1";
                modelInfo.put("WARRANTY", warrantyType);
            }
            return modelInfo;
        }
        catch (Exception ex)
        {
            return null;
        }
        finally
        {
            db.closeConnection();
        }
    }

    public Map<String, Object> getAddress(String shippaddressid)
    {
        DBBean db = DBBean.createInstance();
        try
        {
            db.getConnection();
            String sql = "select oa.COMPANY_NAME org_eng_name,oen.Contact_Person_Name,oen.ORG_TEL,oen.ORG_FAX_ID,oa.addrl1,oa.addrl2,oen.ORG_MOBIL,oa.city,oa.TELEPHONE,oa.E_MAIL,oa.FAX,"
                + "NVL(oa.STATE,oa.PROVINCE) state,oa.POSTCODE,oen.ORG_MAIL,oa.country,oa.CONTACT_FIRNAME,oa.org_id,oa.DISTRICT,oa.STATE,oa.PROVINCE,oa.COUNTY,oa.CONTACT_SURNAME, oa.CELL_PHONE  "
                + "from org_address oa,organization oen "
                + " where ADDR_SYS_ID='" + shippaddressid + "' and oa.org_id=oen.org_id";
            Vector<Hashtable<String, Object>> vList = db.getQuery(sql, null);
            //convert list to array
            Map<String,Object>[] shippaddress =  ListTool.list2Array(vList);
            
            return shippaddress[0];
        }
        catch (Exception ex)
        {
            return null;
        }
        finally
        {
            db.closeConnection();
        }

    }

    public Hashtable<?,?>[] getCategory(String buSite, String rmaGroup, String sLang)
    {
        DBBean oDB =   DBBean.createInstance();
        Hashtable<?,?>[] hash = null;
        try
		{
			oDB.getConnection();
		
	        HashCategory oHash = new HashCategory(oDB);
	        if (null == buSite)
	            buSite = "IBU";
	        else
	        {
	            if (buSite.equals("R00029"))
	                buSite = "PBU";
	            else if (buSite.equals("R00035"))
	                buSite = "IBU";
	        }
	        
	        if (!rmaGroup.equals("2"))
	        {
	            hash = oHash.getCategoryList(buSite, rmaGroup, sLang);
	        }
	        else
	        {
	            hash = oHash.getCategoryPartList(rmaGroup, sLang);
	        }

		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}

        oDB.closeConnection();
        return hash;

    }

    public Hashtable<String, Object> getPN(String pn)
    {
    	Vector<Hashtable<String, Object>> vResult = null;
        DBBean db = DBBean.createInstance();

        try
        {
            db.getConnection();

            String strSQL = " select com_part_id from com_part where com_part_id=? and STATUS = '1' ";
            Object[] oParams =
            {
                pn
            };
            vResult = db.getQuery(strSQL, oParams);
        }
        catch (Exception ex)
        {
        }
        finally
        {
            db.closeConnection();
            if (vResult == null)
            {
                return null;
            }
        }
        return   vResult.get(0);
    }

    public String checkUserName(String username)
    {

        DBBean db = DBBean.createInstance();
        String returnStr = "";

        try
        {
            db.getConnection();

            String strSQL = " select ORG_PASSID from organization   where Lower(ORG_PASSID)=Lower(?)";
            Object[] oParams =
            {
                username
            };

            Vector<Hashtable<String, Object>> vResult = db.getQuery(strSQL, oParams);

            strSQL = "select emp_pid from emp_agent   where Lower(emp_pid)=Lower(?)";
            Vector<Hashtable<String, Object>> vResult2 = db.getQuery(strSQL, oParams);


            if (null != vResult || null != vResult2)
            {
                returnStr = "Sorry!This User Name has existed!Please input again!";
            }


        }
        catch (Exception ex)
        {
        }
        finally
        {
            db.closeConnection();
        }
        return returnStr;
    }

    /**
     * verify if the specified sn has car service.
     * it checks PSS first, then check oracle premium service detail
     * @param sn
     * @return "YES" if it has Pack & Collect service, else ""
     */
    public String checkCarSevice(String sn, String country)
    {

        DBBean db = null;
        String returnStr = "";

        try
        {
             
            UnitWarrantyInfoBean uwib = new UnitWarrantyInfoBean();

            db = DBBean.createInstance();
            db.getConnection();
            
            //check model
            List<Map<String, Object>> list = uwib.getProductInfoList(sn, db);
    		boolean validModel = false;
    		if (CollectionUtils.isNotEmpty(list))
    		{
    			String modelId = (String) list.get(0).get("COM_MODEL_ID");
    			String strWeight = new M3347Bean(db).getModelWeight(modelId);
    			if (StringUtils.isNotBlank(strWeight))
    				validModel = true;
    		}
    		if(!validModel){
    			//remove pack and collect, only RTB left
    			return "";
    		}
     
            
            
            final String CAR_SERVICE_TYPE=PSServiceType.PACK_COLLECT.toString();
            Date carExpiryDate = uwib.getPremiumExpiryDate(sn.toUpperCase().trim(), CAR_SERVICE_TYPE, db,country);
            if (null != carExpiryDate)
            {
            	Date now = new Date();
            	if(carExpiryDate.after(now))
            		returnStr = "YES";
            }
        }
        catch (SQLException ex)
        {
        	ex.printStackTrace();
        }
        finally
        {
            if (null != db)
                db.closeConnection();
            db = null;

        }
        return returnStr;
    }
    
    
    /**
     * check if this SN has Advanced Exchange Service or Loan Unit Swap Service
     * @param sn
     * @return string "AES" if it has AES, "LUS" if it has LUS, else return "" 
     */
    public String checkAdvancedExchangeSevice(String sn)
    {
    	 DBBean db = null;
         String isAES = "";

         try
         {
              
             db = DBBean.createInstance();
             db.getConnection();
             isAES=new M3347Bean(db).checkAESLUSWarranty(sn, db);
             if(null==isAES)
            	 isAES="";
             
         }
         catch (SQLException ex)
         {
         	ex.printStackTrace();
         }
         finally
         {
             if (null != db)
                 db.closeConnection();
             db = null;

         }
         return isAES;
    }
}
