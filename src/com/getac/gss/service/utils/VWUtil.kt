package com.getac.gss.service.utils


import com.getac.gss.constants.ServiceType
import com.mitac.db.DBBean
import com.mitac.utils.*
import org.apache.commons.lang3.StringUtils
import org.apache.struts.util.LabelValueBean
import java.sql.SQLException

object VWUtil {
    private val GUK_SYS_ID = ConfigSet().getConfig("GUK_SYS_ID")
    private const val DEFAULT_CURRENCY_ID = "2"

    //check if the SN is a VW unit
    fun isVWUnit(sn: String, db: DBBean): Boolean {
        val sql = """SELECT wd.serial_number
            FROM   gs_dw_warranty_details wd, PROJECT_PN_MAP ppm
            WHERE  wd.item_number LIKE ppm.pn_prefix || '%' AND ppm.project IN ('VW', 'VWIN') 
                AND wd.serial_number = :sn """
        val params = JavaLangUtil.buildMap("sn", sn)
        return db.queryFirstRecord(sql, params) != null
    }

    //get RMA service level by country
    fun getRMAServiceLevel(iow: String, country: String, db: DBBean): String {
        val sql = "select vw_util.get_vw_service_level(:IOW, :COUNTRY) service_level from dual"
        val params = JavaLangUtil.buildMap("IOW", iow, "COUNTRY", country)
        return NullChecker.avoidNull(db.queryColumnOfFirstRecord(sql, params, "SERVICE_LEVEL"))
    }

    //get RMA logistics fee by country
    fun getOOWVWLogisticsFee(currencyId: String, country: String, db: DBBean): String {
        val sql = "select vw_util.get_oow_logistics_fee(:CURRENCY_ID,  :COUNTRY) price from dual"
        val params = JavaLangUtil.buildMap("CURRENCY_ID", currencyId, "COUNTRY", country)
        return NullChecker.avoidNull(db.queryColumnOfFirstRecord(sql, params, "PRICE"))
    }

    //get VW currency list by country
    @Throws(SQLException::class)
    fun getCurrencyListByCountry(country: String, db: DBBean): List<LabelValueBean> {
        val sql = """SELECT Nvl (currency_id, :DEF_CURRENCY_ID ) currency_id,
                mss_util.get_codename ('currency', Nvl (currency_id, :DEF_CURRENCY_ID)) currency_name
            FROM   project_rma_setup
            WHERE  project = 'VW' AND country = :COUNTRY """
        val params = JavaLangUtil.buildMap("COUNTRY", country, "DEF_CURRENCY_ID", DEFAULT_CURRENCY_ID)
        val listData = db.getQueryByNamedParam(sql, params)
        return ListTool.convert2LabelValueList(listData, "CURRENCY_NAME", "CURRENCY_ID", false)
    }


    /**
     * get problem list with price by primary faulty and product pn
     * @param db
     * @param primaryFault: can be null, if null it get all the problme list
     * @param pn
     * @return
     * @throws SQLException
     */
    @Throws(SQLException::class)
    fun getProblemList(db: DBBean, primaryFault: String?, pn: String, currencyId: String): List<Map<String, Any>>? {
        //get price_type by PN
        var sql = "select rma_util.get_oow_price_type(:PN, :GRO_ID) price_type from dual"
        var params = JavaLangUtil.buildMap("PN", pn, "GRO_ID", GUK_SYS_ID)
        val priceType = NullTranslator.avoidNull(db.queryColumnOfFirstRecord(sql, params, "PRICE_TYPE"))
        if (priceType.isEmpty()) return null

        //check if local currency exists
        sql = """SELECT rpp.currency_id 
        FROM  RMA_PROBLEM_PRICE_LIST rpp,RMA_PROBLEM_LIST rp
        WHERE  rp.product_type =  :PRICE_TYPE 
            AND rpp.problem_id = rp.problem_id  
            AND rpp.gro_id=:GRO_ID  
            AND rpp.currency_id=:CURRENCY_ID
         """
        params = JavaLangUtil.buildMap("CURRENCY_ID", currencyId, "GRO_ID", GUK_SYS_ID, "PRICE_TYPE", priceType)
        val rec = db.queryFirstRecord(sql, params)

        var sqlCondition = ""
        params = JavaLangUtil.buildMap("PN", pn, "GRO_ID", GUK_SYS_ID, "PRICE_TYPE", priceType)
        if (StringUtils.isNotEmpty(primaryFault)) {
            sqlCondition = " AND rp.primary_fault_category_id = :PRIMARY_FAULT_CATEGORY_ID "
            params["PRIMARY_FAULT_CATEGORY_ID"] = primaryFault
        }
        if (null == rec) {
            sql = ("""SELECT mss_util.get_codename ('RMA_SYMPTOM', rp.symptom_code) symptom, 
                sp_price_util.convert_cost_by_currency_id(rpp.price, :DEF_CURRENCY_ID, :CURRENCY_ID) price    
                , rp.symptom_code,rpp.problem_price_id, :CURRENCY_ID currency_id, mss_util.get_codename('currency', :CURRENCY_ID) currency_name
             FROM  RMA_PROBLEM_PRICE_LIST rpp,RMA_PROBLEM_LIST rp,  com_part cp    
               WHERE  rp.product_type =  :PRICE_TYPE 
                AND rpp.problem_id = rp.problem_id     
                    AND cp.com_part_id = :PN    
                    AND rpp.gro_id=:GRO_ID
                    AND rpp.currency_id=:DEF_CURRENCY_ID """
                    + sqlCondition +
                    " ORDER BY symptom , currency_name ")
            params["DEF_CURRENCY_ID"] = DEFAULT_CURRENCY_ID
            params["CURRENCY_ID"] = currencyId
        } else {
            //query problem list
            sql =
                ("""SELECT mss_util.get_codename ('RMA_SYMPTOM', rp.symptom_code) symptom,   rpp.price, rp.symptom_code,    
            rpp.problem_price_id   , rpp.currency_id, mss_util.get_codename('currency', rpp.currency_id) currency_name  
         FROM  RMA_PROBLEM_PRICE_LIST rpp,RMA_PROBLEM_LIST rp,  com_part cp    
           WHERE  rp.product_type =  :PRICE_TYPE 
            AND rpp.problem_id = rp.problem_id     
                AND cp.com_part_id = :PN    
                AND rpp.gro_id=:GRO_ID  """
                        + sqlCondition +
                        """ ORDER BY symptom , currency_name """)
        }
        return db.getQueryByNamedParam(sql, params)
    }

    /**
     * get gusa oow quote price by price_book_id
     * @param db
     * @param symptomCode : symptom code (SM001)
     * @return price
     * @throws SQLException
     */
    @Throws(SQLException::class)
    fun getOOWPriceItem(db: DBBean, symptomCode: String, pn: String, currencyId: String): Map<String, Any>? {
        //get price_type by PN
        var sql = "select rma_util.get_oow_price_type(:PN, :GRO_ID) price_type from dual"
        var params = JavaLangUtil.buildMap("PN", pn, "GRO_ID", GUK_SYS_ID)
        val priceType = NullTranslator.avoidNull(db.queryColumnOfFirstRecord(sql, params, "PRICE_TYPE"))
        if (priceType.isEmpty()) return null

        //get price item
        sql = """SELECT   rpp.price,   rpp.problem_price_id,
                 rpp.currency_id, mss_util.get_codename ('currency', rpp.currency_id) currency_name
             FROM RMA_PROBLEM_PRICE_LIST rpp, RMA_PROBLEM_LIST rp,  com_part cp
             WHERE   rp.product_type = :PRICE_TYPE
                 AND rpp.problem_id = rp.problem_id
                 AND cp.com_part_id = :PN
                 AND rpp.gro_id = :GRO_ID
                 AND rp.symptom_code = :SYMPTOM_CODE
                 AND rpp.currency_id=:CURRENCY_ID
        """.trimIndent()
        params = JavaLangUtil.buildMap(
            "SYMPTOM_CODE", symptomCode,
            "PN", pn, "GRO_ID", GUK_SYS_ID, "CURRENCY_ID", currencyId, "PRICE_TYPE", priceType
        )
        var rec = db.queryFirstRecord(sql, params)
        if (null == rec) {
            sql = """SELECT sp_price_util.convert_cost_by_currency_id (rpp.price, :DEF_CURRENCY_ID, :CURRENCY_ID) price,
                rpp.problem_price_id, :CURRENCY_ID currency_id, mss_util.get_codename ('currency', :CURRENCY_ID) currency_name
            FROM   RMA_PROBLEM_PRICE_LIST rpp, RMA_PROBLEM_LIST rp, com_part cp
            WHERE	   rp.product_type = :PRICE_TYPE
               AND rpp.problem_id = rp.problem_id
               AND cp.com_part_id = :PN
               AND rpp.gro_id = :GRO_ID
               AND rp.symptom_code = :SYMPTOM_CODE
               AND rpp.currency_id = :DEF_CURRENCY_ID"""
            params = JavaLangUtil.buildMap(
                "SYMPTOM_CODE", symptomCode, "DEF_CURRENCY_ID", DEFAULT_CURRENCY_ID,
                "PN", pn, "GRO_ID", GUK_SYS_ID, "CURRENCY_ID", currencyId, "PRICE_TYPE", priceType
            )
            rec = db.queryFirstRecord(sql, params)
        }
        return rec
    }


    //get VW RMA ship service Info
    @Throws(SQLException::class)
    fun getShipServiceInfo(
        db: DBBean,
        currencyId: String,
        warrantyId: String,
        shipService: String,
        country: String
    ): Pair<String, Double>? {
        // val serviceLevel = getRMAServiceLevel(warrantyId, country, db)
        val serviceMap = SelectTypeUtil(db).getSelectTypeItem("VW_LOGISTICS_SERVICE_TYPE", shipService)
        var shipFee = "Includes"
        var nShipFee = 0.0
        if (null != serviceMap) {
            if (warrantyId != "0") {
                //OOW
                shipFee = getOOWVWLogisticsFee(currencyId, country, db)
                nShipFee = JavaLangUtil.parseDouble(shipFee)
            }
            //convert currency from id to name
            val sql = "SELECT mss_util.get_codename ('currency',:CURRENCY_ID) CURRENCY FROM DUAL"
            val params = JavaLangUtil.buildMap("CURRENCY_ID", currencyId)
            val currencyName = db.queryColumnOfFirstRecord(sql, params, "CURRENCY")

            val shipServiceInfo = serviceMap["SELECT_NAME"].toString() + " - " + currencyName + " " + shipFee
            return Pair(shipServiceInfo, nShipFee)
        }
        return null
    }

    @Throws(SQLException::class)
    fun resetGlobalReplaceRMA(db: DBBean, rmaId: String) {
        val sql = "UPDATE RMA_DETAIL set REQ_TYPE=:NEW_REQ_TYPE, APPR_REQ_TYPE=:NEW_REQ_TYPE " +
                " WHERE RMA_LINE_SYS_ID=:RMA_ID and req_type=:OLD_REQ_TYPE"
        val params = JavaLangUtil.buildMap(
            "NEW_REQ_TYPE", ServiceType.GLOBAL_REPLACEMENT.toString(),
            "RMA_ID", rmaId,
            "OLD_REQ_TYPE", ServiceType.ADVANCE_EXCHANGE_SWAP.toString()
        )
        db.executeDMLByNamedParam(sql, params)
    }
}
