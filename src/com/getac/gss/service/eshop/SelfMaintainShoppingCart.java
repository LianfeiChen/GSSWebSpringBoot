package com.getac.gss.service.eshop;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections4.CollectionUtils;

import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;

import MSS.Query.UnitWarrantyInfoBean;

public class SelfMaintainShoppingCart extends ShoppingCart
{
	private final DBBean db;
	private String errorMessage="";
	final int REPLENISH_RATE=2;//2%
	final String LOW_VALUE_LOWER_LIMIT="0.4";
	final String HIGH_VALUE_LOWER_LIMIT="0.3";
	
	//each item contains field: SN, SELF_MAINTAIN_PART_ID, SELF_MAINTAIN_PART_ID_SN 
	//one by one check
	public SelfMaintainShoppingCart(String keyId, String jsonItems, DBBean db)
	{
		super(keyId, jsonItems, true);
		this.db = db;
	}
	
	/**
	 * add item
	 * @throws SQLException 
	 */
	@Override
	public synchronized boolean addItem(Map<String,Object> product)  
	{
		//check categoryId against property
		String smPartId = NullTranslator.avoidNull(product.get("SELF_MAINTAIN_PART_ID"));
        String sql;
        Map<String, Object> params;
        List<Map<String, Object>> list=null;
        if(!smPartId.isEmpty()) {
            sql = "SELECT std.ischecked  "
                    + "  FROM SELF_MAINTAIN_PARTS smp,   "
                    + "  (SELECT std.*  "
                    + "       FROM select_type_detail std, select_type st  "
                    + "      WHERE st.type_id = std.type_id AND type_name = 'SELF_MAINTAIN_PART_CATEGORY') std  "
                    + " WHERE :SM_PART_ID = smp.SELF_MAINTAIN_PART_ID AND smp.category_id = std.select_id  ";
            params = JavaLangUtil.buildMap("SM_PART_ID", smPartId);
            try {
                list = db.getQueryByNamedParam(sql, params);
                if (CollectionUtils.isEmpty(list)) {
                    System.out.println("Data Error, error sql result:" + sql);
                    errorMessage = "System unable to check the part category!";
                    return false;
                }
            } catch (SQLException e) {
                e.printStackTrace();
                errorMessage = "System error!";
                return false;
            }
        }
		//get sn
		String sn = NullTranslator.avoidNull(product.get("SN"));
		if(sn.isEmpty()){
			return false;
		}

        //check its stock
		String customerId=NullTranslator.avoidNull(product.get("CUSTOMER_ID"));
		String modelSeries = "SELECT     substr(g.model,1,1)  FROM GS_DW_WARRANTY_DETAILS g   "
			+ "WHERE   g.serial_number = :SN and rownum=1";
		sql="SELECT stk.self_maintain_part_id,stk.com_part_sys_id, stk.stock_qty ,  "
			+ "  DECODE (mss_util.get_select_field_by_id ('SELF_MAINTAIN_PART_CATEGORY', stk.category_id, 'ISCHECKED'),"
			+ "      '0', "+LOW_VALUE_LOWER_LIMIT+" * demand_qty,"+HIGH_VALUE_LOWER_LIMIT+"  * demand_qty) low_limit "
			+ "  FROM (  SELECT smp.self_maintain_part_id, smp.com_part_sys_id, COUNT (*) * "+REPLENISH_RATE+" / 100 demand_qty  "
			+ "   FROM ( SELECT s.sn, MAX (cp.com_model_id) com_model_id  "
			+ "       FROM CUSTOMER_SN_REGISTRATION s, GS_DW_WARRANTY_DETAILS g, com_part cp  "
			+ "      WHERE    g.serial_number = s.sn  "
			+ "         AND cp.com_part_id = g.item_number  "
			+ "         AND s.customer_sys_id = :CUSTOMER_ID  "
			+ "         AND s.status = '1'  "
			+ "         AND G.WARRANTY_EXPIRED_DATE > TRUNC (SYSDATE)  "
			+ "         AND SUBSTR (g.model, 1, 1) IN ( "+modelSeries+")  "
			+ "      GROUP BY s.sn) b, SELF_MAINTAIN_PARTS smp  "
			+ "     WHERE b.com_model_id = smp.com_model_id  "
			+ "  GROUP BY smp.self_maintain_part_id, smp.com_part_sys_id) dm,  "
			+ "  (SELECT p.self_maintain_part_id, p.category_id,  "
			+ "     p.com_part_sys_id,  "
			+ "     SUM (t.delta_qty) stock_qty  "
			+ "   FROM sm_stock_transactions t,  "
			+ "     SELF_MAINTAIN_PARTS p  "
			+ "     WHERE p.self_maintain_part_id = t.self_maintain_part_id AND t.customer_org_id = :CUSTOMER_ID  "
			+ "  GROUP BY p.self_maintain_part_id, p.com_part_sys_id, p.category_id) stk  "
			+ " WHERE dm.self_maintain_part_id = stk.self_maintain_part_id AND stk.self_maintain_part_id = :SM_PART_ID";
		params = JavaLangUtil.buildMap("CUSTOMER_ID", customerId,
			"SM_PART_ID",smPartId,
			"SN", sn);
		try
		{
			List<Map<String, Object>> stkList = db.getQueryByNamedParam(sql, params);
			if(CollectionUtils.isNotEmpty(stkList)){
				//compae stock qty and low_limit
				int nStkQty = ((Number)stkList.get(0).get("STOCK_QTY")).intValue();
				int nLowLimit = ((Number)stkList.get(0).get("LOW_LIMIT")).intValue();
				if(nStkQty>nLowLimit){
					errorMessage = "You still have  "+nStkQty+"  items in buffer stock,"
						+ " please use them before placing order.";
					return false;
				}
			}
		}
		catch (SQLException e)
		{
			errorMessage = "System error!";
			e.printStackTrace();
			return false;
		}
			
		//get flag if this part is high value or not
		boolean isHighVal=false;
        if(CollectionUtils.isNotEmpty(list))
            isHighVal = "1".equals(list.get(0).get("ISCHECKED"));
		product.put("IS_HIGHVAL", isHighVal+"");
		
		int orderedQty=0;
		int highOrderedQty=0;
        for (Map<String,Object> scItem : items) {
            if (scItem.get(keyId).equals(product.get(keyId))) {
            	errorMessage = "This part  was already added into cart, can't add it again!";
            	return false;
            }
            if (scItem.get("SN").equals(sn)) {
            	orderedQty++;
            	if(scItem.get("IS_HIGHVAL").equals("true"))
            		highOrderedQty++;
            }
        }
        if(isHighVal&&highOrderedQty>=1)
        {
        	errorMessage = "High value part (HDD/SSD , Memory, Battery etc) can only be ordered 1 item for each serial number!";
        	return false;
        }
        
		//check if the SN has pool warranty
		UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
		final String POOL_SERVICE_TYPE="25";
		Date poolWarDate;
		try {
			poolWarDate = warrantyBean.getPremiumExpiryDate(sn, POOL_SERVICE_TYPE, db, "");
		} catch (SQLException e) {
			errorMessage = "System error!";
			e.printStackTrace();
			return false;
		}
		boolean hasNoPoolWar = poolWarDate==null || poolWarDate.before(new Date());
        
        if(hasNoPoolWar) {
	        if(orderedQty>=2)
	        {
	        	errorMessage = "Maximum 2 items can be ordered for each serial number!";
	        	return false;
	        }
        }
        
        items.add(product);
        return true;
	}

	/**
	 * get error message if exists
	 * @return error message
	 */
	public String getErrorMessage()
	{
		return errorMessage;
	}

}
