package com.getac.gss.service.pss

import MSS.M3000.M3300.M3347Bean
import MSS.Query.UnitWarrantyInfoBean
import com.getac.gss.constants.PSServiceType
import com.mitac.db.DBBean
import org.apache.commons.collections4.CollectionUtils
import org.apache.commons.lang3.StringUtils
import java.util.*

class PSSUtil {
    /**
     * verify if the specified sn has car service.
     * it checks PSS first, then check oracle premium service detail
     * @param sn
     * @param country
     * @return "YES" if it has Pack & Collect service, else ""
     */
    fun checkCarSevice(db: DBBean, sn: String, country: String): String {
        var returnStr = ""

        val uwib = UnitWarrantyInfoBean()

        //check model
        val list = uwib.getProductInfoList(sn, db)
        var validModel = false
        if (CollectionUtils.isNotEmpty(list)) {
            val modelId = list!![0]!!["COM_MODEL_ID"] as String?
            val strWeight = M3347Bean(db).getModelWeight(modelId)
            if (StringUtils.isNotBlank(strWeight)) validModel = true
        }
        if (!validModel) {
            //remove pack and collect, only RTB left
            return ""
        }


        val CAR_SERVICE_TYPE: String = PSServiceType.PACK_COLLECT.toString()
        val carExpiryDate = uwib.getPremiumExpiryDate(
            sn.uppercase(Locale.getDefault()).trim { it <= ' ' },
            CAR_SERVICE_TYPE,
            db,
            country
        )
        if (null != carExpiryDate) {
            val now = Date()
            if (carExpiryDate.after(now)) returnStr = "YES"
        }

        return returnStr
    }

}