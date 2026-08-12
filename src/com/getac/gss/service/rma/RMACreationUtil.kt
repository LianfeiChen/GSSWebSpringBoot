package com.getac.gss.service.rma

import MSS.Query.UnitWarrantyInfoBean
import com.getac.gss.service.utils.CommonUtil
import com.getac.gss.web.m3000.m3300.M3340CreateRMAActionForm
import com.mitac.db.DBBean
import com.mitac.utils.ConfigSet
import com.mitac.utils.NullChecker
import org.apache.commons.collections4.CollectionUtils
import org.apache.commons.lang3.StringUtils
import org.apache.commons.lang3.Strings
import java.util.*

class RMACreationUtil {
    fun checkEOLModel(
        expiryDate: Date?,
        shipDate: Date?,
        isEEACustomer: Boolean,
        actionForm: M3340CreateRMAActionForm,
        tagLang: String,
        db: DBBean
    ): String? {
        val EOL_MODEL_FUZZY_MATCH_FLAG = "%"
        // get EOL model list
        val eolModelList =  NullChecker.avoidNull(ConfigSet().getConfig("M3340_UPGRADE_DEVICE_EOL_MODEL")).split(",")

        // 0 check if it is OOW
        // 1.Check if this customer is a EMEA customer
        // 2.Check if the model of this serial number belongs to the EOL list

        if (expiryDate != null && expiryDate.before(Date()) && isEEACustomer && shipDate != null ){
            val recs = eolModelList.filter { item ->
                if (item.endsWith( EOL_MODEL_FUZZY_MATCH_FLAG))
                    NullChecker.avoidNull(actionForm.model)
                    .startsWith(item.replace(EOL_MODEL_FUZZY_MATCH_FLAG.toRegex(), ""))
                else item.equals( actionForm.model, ignoreCase = true   )
            }


            if(CollectionUtils.isNotEmpty(recs)){
                return CommonUtil.getMultiLanguageMsgTag(
                    "WEB.M3340.THE_DEVICE_HAS_BEEN_EOL", tagLang, db
                )
            }
        }
        return null
    }

    fun checkROWEOSModel(
        expiryDate: Date?,
        shipDate: Date?,
        model: String?,
        tagLang: String,
        db: DBBean
    ): String? {
        val EOL_MODEL_FUZZY_MATCH_FLAG = "%"
        // get EOL model list
        val eolModelList =  NullChecker.avoidNull(ConfigSet().getConfig("ROW_EOS_MODELS")).split(",")

        // 1 check if it is OOW
        // 2.Check if the model of this serial number belongs to the EOS list

        if (expiryDate != null && expiryDate.before(Date()) && shipDate != null ){
            val recs = eolModelList.filter { item ->
                if (item.endsWith( EOL_MODEL_FUZZY_MATCH_FLAG))
                    NullChecker.avoidNull(model)
                        .startsWith(item.replace(EOL_MODEL_FUZZY_MATCH_FLAG.toRegex(), ""))
                else item.equals( model, ignoreCase = true   )
            }


            if(CollectionUtils.isNotEmpty(recs)){
                return CommonUtil.getMultiLanguageMsgTag(
                    "WEB.M3347.THE_DEVICE_HAS_BEEN_EOL", tagLang, db
                )
            }
        }
        return null
    }


    // check if the model is repairable model and if it is OOW
    fun checkUnrepairableOOW(
        expiryDate: Date?,
        shipDate: Date?,
        modelName: String,
        groServiceContact: String,
        tagLang: String,
        db: DBBean
    ): String? {
        if (expiryDate != null && expiryDate.before(Date())   && shipDate != null ){
            val oowForbidModels =  NullChecker.avoidNull(ConfigSet().getConfig("UNREPAIRABLE_MODELS")).split(",")
            if(oowForbidModels.contains(modelName) ){

                var msg = CommonUtil.getMultiLanguageMsgTag("WEB.M3340.EX80_OOW_WARNING", tagLang, db)
                // change ${gro_service_contact} to real gro_service_contact
                msg = Strings.CS.replace(msg, "\${gro_service_contact}", groServiceContact)
                return msg
            }
        }
        return null
    }

    // check video serial
    fun checkVideoSN(sn: String,db: DBBean): String? {
        //check if the sn is Video Serial
        val warrantyBean = UnitWarrantyInfoBean()
        val isVR = warrantyBean.isVideoSN(sn, db)
        if (isVR) {
            return """ Error: <br> Can NOT create Video Solution RMA here,
                please use menu item <b>Create Video Service Request</b> to create its RMA. """
        }
        return null
    }

    // check the charger OOW
    fun checkChargerOOW(
        expiryDate: Date,
        productType: String,
        sn: String,
        tagLang: String,
        db: DBBean
    ): String? {

        if (expiryDate.before(Date()) && "CHARGER" == productType) {
            // we don't process RMA for OOW charger
            var msg = CommonUtil.getMultiLanguageMsgTag("WEB.M3340CREATERMAPRODUCT.OOW_CHARGER_MSG", tagLang, db)
            // change ${sn} to real sn
            msg = Strings.CS.replace(msg, "\${sn}", sn)
            return msg
        }
        return null
    }
}