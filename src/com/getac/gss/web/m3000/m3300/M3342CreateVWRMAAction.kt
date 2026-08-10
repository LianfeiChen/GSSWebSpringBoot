package com.getac.gss.web.m3000.m3300

import MSS.M3000.M3300.M3347ActionForm
import MSS.M3000.M3300.M3347Bean
import MSS.Query.InitFormUtilBean
import MSS.Query.M3300.getRMAInfoBean
import MSS.Query.UnitWarrantyInfoBean
import MSS.Query.UploadUtilBean
import com.fedex.ws.ship.v19.ServiceType
import com.getac.gss.constants.AddressType
import com.getac.gss.constants.EMEARMADeliveryOptions
import com.getac.gss.constants.RmaStatus
import com.getac.gss.constants.USARMAShipPackage
import com.getac.gss.service.logistics.CreateFedExShip
import com.getac.gss.service.paypal.PaypalHelper
import com.getac.gss.service.rma.*
import com.getac.gss.service.utils.LogisticsUtil
import com.getac.gss.service.utils.SelectTypeUtil
import com.getac.gss.service.utils.VWUtil
import com.getac.gss.web.GSSBaseController
import com.mitac.db.DBBean
import com.mitac.struts.ActionFormEncoder
import com.mitac.struts.GSSActionForm
import com.mitac.utils.*
import com.mitac.utils.NullChecker.avoidNull
import org.json.JSONObject
import org.apache.commons.collections4.CollectionUtils
import org.apache.commons.lang3.ArrayUtils
import org.apache.commons.lang3.StringUtils
import org.apache.struts.action.ActionForm
import org.apache.struts.util.LabelValueBean
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream
import java.io.UnsupportedEncodingException
import java.net.URLEncoder
import java.sql.SQLException
import java.util.*
import java.util.Locale.getDefault
import javax.servlet.http.HttpServletRequest
import javax.servlet.http.HttpServletResponse
import javax.servlet.http.HttpSession
import javax.xml.bind.JAXBException


/**
 * Create GSS 2.0 RMA action
 * @author LianFei
 */
@Controller
@Suppress( "LocalVariableName", "unused")
class M3342CreateVWRMAAction : GSSBaseController() {
    private   val GUK_ORG_ID=  ConfigSet().getConfig("GUK_SYS_ID")
    private val m3342Map = JavaLangUtil.buildMap(
        "m3342CreateVWRMAProduct", "/GUSAWeb/web/pages/m3342/M3342CreateVWRMAProduct",
        "m3342CreateVWRMAAddress", "/GUSAWeb/web/pages/m3342/M3342CreateVWRMAAddress",
        "m3342CreateVWRMAProblem", "/GUSAWeb/web/pages/m3342/M3342CreateVWRMAProblem",
        "m3342CreateVWRMAShipment", "/GUSAWeb/web/pages/m3342/M3342CreateVWRMAShipment",
        "m3342CreateVWRMAConfirmation", "/GUSAWeb/web/pages/m3342/M3342CreateVWRMAConfirmation",
        "m3342CreateVWRMASuccess", "/GUSAWeb/web/pages/m3342/M3342CreateVWRMASuccess",
        "m3340CreatePACRMASuccess", "/GUSAWeb/web/pages/M3340CreatePACRMASuccess",
        "m3340CreateRMAFailure", "/GUSAWeb/web/pages/M3340CreateRMAFailure",
        "m3342CreateVWQuoteResult", "/GUSAWeb/web/pages/m3342/M3342CreateVWQuoteResult",
        "m3342CreateBankTransferVWRMAResult", "/GUSAWeb/web/pages/m3342/M3342CreateBankTransferVWRMAResult"
    )

    @RequestMapping(
        value = ["/m3342CreateVWRMAAction", "/m3342CreateVWRMAAction.do"],
        method = [RequestMethod.POST, RequestMethod.GET]
    )
    fun execute(
        @ModelAttribute("m3342CreateVWRMAForm") form: M3342CreateVWRMAActionForm,
        request: HttpServletRequest,
        response: HttpServletResponse,
        model: Model
    ): String? {
        val fw = super.execute(form, request, response)
        model.addAttribute("m3342CreateVWRMAForm", form)
        val mapFw = m3342Map[fw]
        return mapFw?.toString() ?: fw
    }

    override fun checkLogin(form: ActionForm): Boolean {
        val m3342Form = form as M3342CreateVWRMAActionForm
        val method = m3342Form.method
        return !"getProblemList".equals(method, ignoreCase = true)
    }

    /**
     * throw error message when sn was not found
     * @param form
     * @param nextPage
     * @return
     */
    private fun throwError(form: M3342CreateVWRMAActionForm, nextPage: String,
                           msg: String?, session: HttpSession): String {
        var msgCopy = msg
        if (msgCopy == null) {
            msgCopy = ("<span>The serial number you entered was not found.</span><br/>"
                + "<span>Please contact Getac Help Desk at " + session.getAttribute("gro_service_contact") + " to submit the RMA.</span>")
        }
        form.setMessage(msgCopy, GSSActionForm.ERROR_MESSAGE)
        return nextPage
    }

    /**
     * reset VAT Rate and VAT number for GUK Customers after finished the RMA
     * @param form
     * @param groId : GRO Id
     * @param empSysId : login user id
     * @param customerSysId : login customer Org id (if it is null, don't update VAT number)
     * @param db
     * @throws SQLException
     * @created on Jun 19, 2018
     */
    @Throws(SQLException::class)
    private fun resetVAT(form: M3342CreateVWRMAActionForm, groId: String, empSysId: String, customerSysId: String?, db: DBBean) {
        if (ConfigSet().getConfig("GUK_SYS_ID") == groId) {
            //set vat
            form.vatRate = form.groVatRate
            if (StringUtils.isNotEmpty(form.vatNumber)) {
                //calc vat for GUK
                val billCountry = form.customerBillCountry
                val groCountry = form.groCountry
                //check if ship or bill country is NOT = GUK country
                if (groCountry == form.country || groCountry == billCountry) {
                    //for GUK customer, no need VAT number, he must pay VAT
                    //form.setVatNumber("");
                } else {
                    form.vatRate = 0.0
                }
                //reset VAT num if not empty
                if (null != customerSysId) AddressBean(db).updateVATNumber(empSysId, customerSysId, form.vatNumber)
            }
        }
    }

    /**
     * get vat rate and calc vat fee by customer and gro (UK customer will have vat fee, while vat Rate is the rate of GUK
     * @param form
     * @param groId
     * @param nTotal
     * @param db
     * @return vat rate (0 for other eu countries) to be charged to customer
     * @throws SQLException
     * @created on May 18, 2018
     */
    @Throws(SQLException::class)
    private fun calcVATRate(form: M3342CreateVWRMAActionForm, groId: String, nTotal: Double, db: DBBean): Double? {
        var vatRate: Double? = null
        form.vatFee = ""
        form.euVATStatus = "N" //optional
        if (ConfigSet().getConfig("GUK_SYS_ID") == groId) {
            //calc vat for GUK
            val initBean = InitFormUtilBean()
            val groInfo = initBean.getOrgInfoByOrgId(db, groId) ?: return null
            //check if ship country is same as GUK country
            vatRate = JavaLangUtil.parseDouble(avoidNull(groInfo["VAT_RATE"]))
            form.groVatRate = vatRate //set GRO Vat rate 

            //calc vat rate and vat fee
            val billCountry = form.customerBillCountry
            val groCountry = form.groCountry
            if (avoidNull(form.country) == groCountry || billCountry == groCountry) {
                //UK customer, vat is required
                form.euVATStatus = "Y" //mandatory
            } else {
                //other country
                vatRate = null
            }
            //calc vat fee
            if (vatRate != null) {
                val vatFee = nTotal * vatRate
                form.vatFee = form.currencyName + " " + String.format("%.2f", vatFee)
            }
            form.vatRate = vatRate
        }
        return vatRate
    }

    @Throws(SQLException::class)
    private fun getProblemDescription(form: M3342CreateVWRMAActionForm, db: DBBean): String? {
        var problem = form.problemCode
        var problemDescription: String? = ""
        var selectMap = InitFormUtilBean.getSelectTypeItem(db, "RMA_SYMPTOM", problem, null)
        if (null != selectMap) problemDescription = selectMap["SELECT_NAME"] as String?
        problem = form.secondProblemCode
        if (StringUtils.isNotEmpty(problem)) {
            selectMap = InitFormUtilBean.getSelectTypeItem(db, "RMA_SYMPTOM", problem, null)
            if (null != selectMap) problemDescription += ", " + selectMap["SELECT_NAME"]
        }
        return problemDescription
    }
    /**
     * prepare confirmation page information
     * @param form
     * @param db
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun prepareConfirmInfo(form: M3342CreateVWRMAActionForm, groId: String, db: DBBean, customerOrgId: String, empSysId: String, isFinished: Boolean) {
        val accList = RMAQueryBean().getGUSAAccessoryList(db)
        val lvAccList: List<LabelValueBean> = ListTool.convert2LabelValueList(accList,
            "SELECT_NAME", "SELECT_ID", false)
        form.accList = lvAccList

        //${m3342CreateVWRMAForm.stateName}
        var state = form.state
        val selectMap = InitFormUtilBean.getSelectTypeItem(db, "State", state, null)
        if (null != selectMap) state = selectMap["SELECT_NAME"] as String?
        form.stateName = state

        //${m3342CreateVWRMAForm.problemDescription}
        val problemDescription = getProblemDescription(form, db)
        form.problemDescription = problemDescription

        //${m3342CreateVWRMAForm.shipServiceInfo}
        var shipService = form.shipService
        val currencyId = form.currency
        val shipServiceInfo = VWUtil.getShipServiceInfo(db, avoidNull(currencyId),
            avoidNull(form.warrantyId), avoidNull(shipService), avoidNull(form.country))

        //calc ship fee (total = ship + sr quote + vat)
        var nTotal = 0.0
        if (null != shipServiceInfo) {
            shipService = shipServiceInfo.left
            val shipFee = shipServiceInfo.right
            if (null != shipFee) nTotal += shipFee
        }
        form.shipServiceInfo = shipService


        form.packagingInfo = ""
        nTotal += getQuoteInfo(form,  db)

        //get currency
        val currencyInfo = InitFormUtilBean.getSelectTypeItem(db, "currency", currencyId, null)
        val currencyName = if (null == currencyInfo) "" else (currencyInfo["SELECT_NAME"] as String?)!!
        form.currencyName = currencyName

        //calc vat rate and vat fee
        val nVatRate  = if (isFinished) {
            form.vatRate
        } else {
            calcVATRate(form, groId, nTotal, db)
        }
        if (null != nVatRate) nTotal *= (1.0 + nVatRate)

        //get VAT Number if not finished
        if (!isFinished) {
            val addrBean = AddressBean(db)
            val vatNumber = addrBean.getVATNumber(empSysId, customerOrgId)
            form.vatNumber = vatNumber
        }
        //${m3342CreateVWRMAForm.totalFee}
        if (nTotal > 0) form.totalFee = String.format("%.2f", nTotal)
        //form.setTotalFee(currencyName+" " +String.format("%.2f", nTotal));
    }

    /**
     * get RMA quote info and set it actionForm. Return the Quote Total Price
     * @param form
     * @param db
     * @return Quote Total Price
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun getQuoteInfo(form: M3342CreateVWRMAActionForm,   db: DBBean): Double {
        var nTotal = 0.0
        //${m3342CreateVWRMAForm.quoteInfo}
        var problemCode = form.problemCode
        val warrantyId = form.warrantyId
        var currencyName=""
        if (StringUtils.isNotEmpty(problemCode) && "1" == warrantyId) {
            var priceItem = VWUtil.getOOWPriceItem(db, avoidNull(problemCode), avoidNull(form.pn), avoidNull(form.currency))
            if (null != priceItem) {
                currencyName =  avoidNull(priceItem["CURRENCY_NAME"])
                val oowPrice = JavaLangUtil.parseDouble(priceItem["PRICE"].toString() + "")
                if (null != oowPrice) nTotal += oowPrice
           }
            problemCode = form.secondProblemCode
            if (StringUtils.isNotEmpty(problemCode)) {
                priceItem =  VWUtil.getOOWPriceItem(db, avoidNull(problemCode), avoidNull(form.pn), avoidNull(form.currency))
                if (null != priceItem) {
                    val oowPrice = JavaLangUtil.parseDouble(priceItem["PRICE"].toString() + "")
                    if (null != oowPrice) nTotal += oowPrice
                }
            }
            form.quoteInfo = currencyName+" "+JavaLangUtil.round(nTotal,2)
        }
        return nTotal
    }

    /**
     * search SN warranty and other info and verify the data
     * @param sn
     * @param actionForm
     * @param db
     * @param nextPage
     * @param session
     * @return
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun searchSn(sn: String, actionForm: M3342CreateVWRMAActionForm, db: DBBean, nextPage: String,
                         session: HttpSession ): String? {
        val com_sys_id = session.getAttribute("com_sys_id") as String

        //clear form
        actionForm.model = null
        actionForm.pn = null
        actionForm.modelId = null


        //check if it is already applied RMA
        val m3347Bean = M3347Bean(db)
        val duplicatedRMA = m3347Bean.isDuplicatedRMAApply(db, com_sys_id, sn)
        if (null != duplicatedRMA) {
            val rmaNo = duplicatedRMA[0]["RMA_LINE_SYS_ID"] as String?
            val msg = ("<font color=red size=+1> Error: <br> CANNOT create RMA again "
                + "because RMA [" + rmaNo + "] was already created for SERIAL NUMBER [" + sn + "]</font>")
            actionForm.message = msg
            actionForm.pn = ""
        } else {
            //search SN
            //check if it is a VW unit
            if(!VWUtil.isVWUnit(sn,db)){
                val msg = " Error: <br> Can NOT create RMA  here because this unit is NOT VW Unit. "
                return throwError(actionForm, nextPage, msg, session)
            }

            //check SN starts with "CK"
            val warrantyBean = UnitWarrantyInfoBean()
            var sysSn: String? = null
            var kcPn: String? = null
            if (sn.uppercase(getDefault()).startsWith("CK")) {
                val snInfo = warrantyBean.getSystemSNByKCSN(db, sn)
                if (null != snInfo) {
                    sysSn = snInfo["SN"] as String?
                    kcPn = avoidNull(snInfo["PART_NO"])
                    val kcPnSysId = snInfo["COM_PART_SYS_ID"] as String?
                    if (kcPn.length != 12 || StringUtils.isEmpty(kcPnSysId)) //invalid PN
                        kcPn = null
                }
            }
            if (StringUtils.isEmpty(sysSn)) sysSn = sn
            var warrantyList = warrantyBean.getWarrantyInfoList(sysSn, db)

            //check expiry date or warranty info
            if (CollectionUtils.isEmpty(warrantyList)) {
                return throwError(actionForm, nextPage, null, session)
            }
            var oDate = warrantyList[0]!!["WARRANTY_EXPIRED_DATE"]
            val expiryDate = oDate as? Date ?: return throwError(actionForm, nextPage, null, session)
            val sDate = warrantyList[0]!!["SHIP_DATE"]
            val shipDate = sDate as? Date
            actionForm.warrantyExpiryDate = expiryDate
            oDate = warrantyList[0]!!["SHIP_DATE"]
            actionForm.warrantyStartDate = oDate as? Date

            //search validated pn
            var pn = kcPn
            if (StringUtils.isEmpty(pn)) {
                pn = warrantyList[0]!!["PN"].toString() + ""
                for (warItem in warrantyList) {
                    pn = warItem!!["PN"].toString() + ""
                    if (pn.length == 12) break
                }
            }
            actionForm.pn = pn

            //get Model name and Id
            warrantyList = warrantyBean.getProductInfoList(sysSn, db)
            val modelName  = warrantyList[0]!!["MODEL"].toString() + ""
            actionForm.model = modelName
            actionForm.modelId = warrantyList[0]!!["COM_MODEL_ID"] as String?

            //to normal rma, show warranty and primary fault area
            if (  expiryDate.after(Date())) {
                actionForm.warranty = "In Warranty"
                actionForm.warrantyId = "0"
            } else {
                actionForm.warranty = "Out of Warranty"
                actionForm.warrantyId = "1"

                // add warning by model and date
                if(modelName == "S410") {
                    val curDate =  Date()
                    val dueDate = DateUtils.string2Date("2025-01-01","yyyy-MM-dd")
                    if(curDate.after(dueDate) ){
                        val msg = "The VW device is no longer supported for repair."
                        return throwError(actionForm, nextPage, msg, session)
                    }
                    val warning =  "<span class='error'>Repair services for this VW device will terminate after Dec-31-2024</span>"
                    actionForm.warranty = "Out of Warranty ( $warning )"
                }

                // check EOL Model
                val tagLang = session.getAttribute("TAG_LANG") as String
                val m3340Form = M3340CreateRMAActionForm()
                m3340Form.model = modelName
                val EEA_GROUP = "EEA" // European Economic Area
                val countryGroup = session.getAttribute("country_group") as String?
                val isEEACustomer = EEA_GROUP.equals(countryGroup, ignoreCase = true)

                val msg = RMACreationUtil().checkEOLModel(expiryDate, shipDate, isEEACustomer, m3340Form, tagLang, db)
                if (null != msg) {
                    return throwError(actionForm, nextPage, msg, session)
                }

                //check OOW
                val country = avoidNull(session.getAttribute("org_country"))
                val serviceLevel = VWUtil.getRMAServiceLevel("1", country, db)
                if(serviceLevel.isEmpty()){
                    val msg="""Error: <br> CANNOT create  RMA for this SERIAL NUMBER $sn
                    because it is out of warranty. Please contact Getac Service team 
                    ${ConfigSet().getConfig("GUK_SERVICE_CONTACT")} to create RMA.
                    """
                    return throwError(actionForm, nextPage, msg, session)
                }
            }
        }
        return null
    }

    /**
     * action process, main entrance of the Action
     * @throws Exception
     */
    @Throws(Exception::class)
    override fun processAction(oForm: ActionForm, request: HttpServletRequest,
                               response: HttpServletResponse, db: DBBean): String? {
        val form = oForm as M3342CreateVWRMAActionForm
        val method = form.method
        var nextPage: String? = "m3342CreateVWRMAProduct"
        val queryBean = RMAQueryBean()
        val rmaCreationBean = RMACreationBean()
        val session = request.getSession(true)
        val empSysId = session.getAttribute("emp_sys_id") as String
        val comSysId = session.getAttribute("com_sys_id") as String
        val areaGroId: String = avoidNull(session.getAttribute("gro_id"))
        val groId = GUK_ORG_ID
        //decode action form, don't overwrite not empty fields
        ActionFormEncoder().decodeActionForm(form, form.formEncode, false)
        if ("layoutProduct" == method) {
            //Layout Product page
            //get SN
            val sn = avoidNull(form.sn).uppercase(getDefault()).trim { it <= ' ' }
            if (sn.isNotEmpty()) {
                val nextPageForward = searchSn(sn, form, db, avoidNull(nextPage), session)
                if (null != nextPageForward) return nextPageForward
            }
        }
        else if ("layoutProblem" == method) {
            nextPage = "m3342CreateVWRMAProblem"

            //init accessory list and problem list (RMA_SYMPTOM)
            val accList = RMAQueryBean().getGUSAAccessoryList(db)
            val lvAccList: List<LabelValueBean> = ListTool.convert2LabelValueList(accList,
                "SELECT_NAME", "SELECT_ID", false)
            form.accList = lvAccList

            //get fault area list
            val faultAreaList = InitFormUtilBean.getSelectTypeDetail(db, "RMA_PROBLEM_CATEGORY", true)
            val problemList = VWUtil.getProblemList(db, null, avoidNull(form.pn), avoidNull(form.currency))
            val lvProblemList: MutableList<LabelValueBean> = ArrayList()
            if (CollectionUtils.isEmpty(problemList)) {
                if ("0" == form.warrantyId) {
                    //in warranty without problem list, add OTHER option
                    val otherItem = LabelValueBean("OTHER", "other")
                    faultAreaList.clear()
                    faultAreaList.add(otherItem)
                    lvProblemList.add(otherItem)
                } else {
                    //prompt error message
                    form.setMessage(""" SERIAL NUMBER [${form.sn}] is out of warranty. <br>
                        Getac recommends to contact your relevant route to purchase a replacement.
                        """.trimIndent(), GSSActionForm.ERROR_MESSAGE)
                    nextPage = "m3342CreateVWRMAProduct"
                }
            }
            form.faultAreaList = faultAreaList
            form.problemList = lvProblemList

            //init currency List
            val country = session.getAttribute("org_country") as String
            var currencyList = VWUtil.getCurrencyListByCountry(country, db)
            if(CollectionUtils.isEmpty(currencyList)){
                //set default as USD
                val lvUSD = LabelValueBean("USD","2")
                currencyList  = mutableListOf(lvUSD)
            }
            form.currencyList = currencyList
        } else if ("layoutAddress" == method) {
            //show default ship address of the customer
            if (StringUtils.isEmpty(form.country)) {
                var shipAddr = queryBean.getLastRMAAddress(empSysId,db)
                if(null==shipAddr)
                    shipAddr=queryBean.getDefaultAddress(empSysId, comSysId, "1", db)
                val country = avoidNull(shipAddr["COUNTRY"])
                form.contactName = shipAddr["CONTACT_FIRNAME"] as String?
                form.companyName = shipAddr["COMPANY_NAME"] as String?
                form.country = country
                form.address1 = shipAddr["ADDRL1"] as String?
                form.address2 = shipAddr["ADDRL2"] as String?
                form.city = shipAddr["CITY"] as String?
                form.state = shipAddr["STATE"] as String?
                form.postalcode = shipAddr["POSTCODE"] as String?
                form.shipAddressId = shipAddr["ADDR_SYS_ID"] as String?
                form.phone = shipAddr["TELEPHONE"] as String?
                form.email = shipAddr["E_MAIL"] as String?
            }
            //init country and state list
            val lang = getLang(request, session)
            val lvCountryList = getCountryList(comSysId, db, lang, avoidNull(form.country), queryBean)
            form.countryList = lvCountryList
            var selectType = "State"
            if ("CANADA".equals(form.country, ignoreCase = true)) selectType = "CANADA_PROVINCE"
            val stateList = InitFormUtilBean.getSelectTypeDetailList(db, selectType)
            val lvStateList: List<LabelValueBean> = ListTool.convert2LabelValueList(stateList,
                "SELECT_NAME", "SELECT_ID", true)
            form.stateList = lvStateList
            nextPage = "m3342CreateVWRMAAddress"
        } else if ("layoutShipment" == method) {
            //init shipServiceList 
            //set currency name
            var currencyId = form.currency
            if (StringUtils.isEmpty(currencyId)) {
                //reset currency
                val country = session.getAttribute("org_country") as String
                currencyId = resetCurrency( areaGroId, country)
            }
            val currencyInfo = InitFormUtilBean.getSelectTypeItem(db, "currency", currencyId, null)
            val currencyName = if (null == currencyInfo) "" else avoidNull(currencyInfo["SELECT_NAME"])
            form.currencyName = currencyName

            //init country list
            val lang = getLang(request, session)
            val lvCountryList = getCountryList(comSysId, db, lang, avoidNull(form.country), queryBean)
            form.countryList = lvCountryList

            //layout VW shipment by warranty and country
            val shipList = getVWShipServiceList(db, avoidNull(form.country), avoidNull(form.warrantyId),avoidNull(currencyId))
            form.shipServiceList = shipList

            //copy shipto address to pickup address field
            form.pickupContactName = form.contactName
            form.pickupCompanyName = form.companyName
            form.pickupCountry = form.country
            form.pickupAddress1 = form.address1
            form.pickupAddress2 = form.address2
            form.pickupCity = form.city
            form.pickupState = form.state
            form.pickupPostalcode = form.postalcode
            form.pickupPhone = form.phone
            form.pickupEmail = form.email

            nextPage = "m3342CreateVWRMAShipment"
        } else if ("layoutConfirmation" == method) {
            //initialize bill country and groCountry
            val billAddr = RMAQueryBean().getDefaultAddress(empSysId, comSysId, "2", db)
            val billCountry = billAddr?.get("COUNTRY")?.toString() ?: ""
            form.customerBillCountry = billCountry
            //init groCountry
            val initBean = InitFormUtilBean()
            val groInfo = initBean.getOrgInfoByOrgId(db, groId)
            if (null != groInfo) {
                val groCountry = avoidNull(groInfo["COUNTRY_SYS_ID"])
                form.groCountry = groCountry
            }
            prepareConfirmInfo(form, groId, db, comSysId, empSysId, false)
            //set if it is PO Customer
            val isPOCustomer = queryBean.isPOCustomer(comSysId, db)
            val strIsPOCust = if (isPOCustomer) "1" else "0"
            form.poCustomerFlag = strIsPOCust
            nextPage = "m3342CreateVWRMAConfirmation"
        } else if ("finishRMA" == method) {
            //create an RMA if not created yet
            var rmaId = avoidNull(form.rmaId)
            val m3340Form = M3340CreateRMAActionForm()
            // copy form to m3340Form
            ActionFormEncoder().copyProperties(form, m3340Form)
            m3340Form.customerCategory="VW"
            if (StringUtils.isEmpty(rmaId)) {
                rmaId = rmaCreationBean.createRMA(db, m3340Form, comSysId, empSysId, request)
                // change RMA service type from AES_SWAP to global replacement
                VWUtil.resetGlobalReplaceRMA(db, rmaId)
            }
            form.rmaId = rmaId
            val encode = ActionFormEncoder().encodeActionForm(form, "formEncode")
            //save encode to session
            session.setAttribute("m3340Encode", encode)
            println("start m3340Encode=$encode")

            // reset vat rate by country and vat number
            resetVAT(form, groId, empSysId, comSysId, db)

            //navigate to payment if there's any payment
            val totalFee = form.totalFee
            val isPayByPO = "1" == form.poCustomerFlag &&
                "PO".equals(form.paymentMethod, ignoreCase = true)
            val isPayByBT = "BANK_TRANSFER" == form.paymentMethod

            if (StringUtils.isNotEmpty(totalFee) && !isPayByPO) {
                //pay by credit card
                // disable rma status first
                if (isPayByBT) {
                    // pay by bank transfer, similar to pay by po
                    nextPage = rmaPostAction(request, form, db, rmaId, comSysId,empSysId, "", groId)
                } else {
                    rmaCreationBean.toggleRMAStatus(db, rmaId, false, null, null, null, null)

                    //go to paypal to pay the fee
                    nextPage = placeOrder(form, rmaId, db, request, response, groId)
                    if (null == nextPage) //successfull
                        return null
                    else  //failed, so disable RMA
                        rmaCreationBean.toggleRMAStatus(db, rmaId, false, null, null, null, null)
                }
            } else {
                //No need to pay by credit card, call fedex logistics WS to create leg
                nextPage = rmaPostAction(request, form, db, rmaId,comSysId, empSysId, "", groId)
            }
        } else if ("paySuccess" == method) {
            nextPage = processPaypalSuccess(request, form, db, empSysId, groId)
        } else if ("payFailure" == method) {
            //customer cancelled the payment, go back to previous page
            val encode = session.getAttribute("m3340Encode") as String
            println("failure m3340Encode=$encode")
            ActionFormEncoder().decodeActionForm(form, encode, false)
            //disable RMA
            rmaCreationBean.toggleRMAStatus(db, form.rmaId, false, null, null,
                null, null)
            nextPage = "m3342CreateVWRMAConfirmation"
        } else if ("saveQuote" == method) {
            val quoteBean = PreRMAQuoteBean(form.formEncode)
            //close old quotes
            quoteBean.closeExpiredQuotes(form.sn, comSysId, empSysId, db)
            //search not expired quoes
            var quoteId = quoteBean.findPreRMAQuote(form.sn, comSysId, db)
            var nTotal = 0.0
            var shipFee = 0.0
            //calc ship fee
            val currencyId = form.currency
            val shipServiceInfo = VWUtil.getShipServiceInfo(db, avoidNull(currencyId),
                avoidNull(form.warrantyId), avoidNull(form.shipService),avoidNull(form.country))
            if (null != shipServiceInfo) {
                // shipService = shipServiceInfo.left
                shipFee = shipServiceInfo.right
                nTotal += shipFee
            }
            val quoteFee  = getQuoteInfo(form,  db)
            nTotal+=quoteFee
            resetVAT(form, groId, empSysId, comSysId, db)
            //calc vat rate
            var nVatRate = 0.0
            if (null != form.vatRate) nVatRate = form.vatRate!!
            if (quoteId == null) {
//				Map<String, Object> defaultAddr = queryBean.getDefaultAddress(emp_sys_id, com_sys_id, "1", db);
                val country = avoidNull(form.country)
                quoteId = quoteBean.createPreRMAQuote(form.sn, comSysId, empSysId, country,
                    form.primaryFaultArea, form.problemCode, quoteFee,shipFee,
                    form.currency, nVatRate,"VW", db)
            } else {
                quoteBean.updatePreRMAQuote(quoteId, form.primaryFaultArea,
                    form.problemCode, quoteFee,shipFee, empSysId, comSysId, form.currency, nVatRate, db)
            }
            form.preRMAQuoteId = quoteId

            //${m3342CreateVWRMAForm.problemDescription}
            val problemDescription = getProblemDescription(form, db)
            form.problemDescription=problemDescription
            if (nTotal > 0) form.totalFee = String.format("%.2f", nTotal*(1.0+nVatRate))
            //actionForm.setTotalFee(actionForm.getCurrencyName()+" " +String.format("%.2f", nTotal));
            //get service contact
            val mapContact = InitFormUtilBean.getSelectTypeItem(db, "GRO_SERVICE_CONTACT", GUK_ORG_ID, null)
            if (null != mapContact) {
                request.setAttribute("gro_service_contact", mapContact["SELECT_NAME"])
            }
            nextPage = "m3342CreateVWQuoteResult"
        }
        else if ("getProblemList" == method) {
            val root = JSONObject()
            val problemList = VWUtil.getProblemList(db, form.primaryFaultArea, avoidNull(form.pn), avoidNull(form.currency))
            root.put("success", true)
            root.put("problemList", problemList)
            outputJson(root, response)
            return null
        }
        //encode
        val msg = form.message
        form.message = null //not encode message
        val encode = ActionFormEncoder().encodeActionForm(form, "formEncode")
        form.formEncode = encode
        form.message = msg
        val m3340Form = M3340CreateRMAActionForm()
        // copy form to m3340Form
        ActionFormEncoder().copyProperties(form, m3340Form)
        m3340Form.funcId="M3340"
        request.setAttribute("m3340CreateRMAForm", m3340Form)
        return nextPage
    }



    //reset currency id by gro id
    private fun resetCurrency(groId: String, customerCountry: String): String {
        return if (RMAQueryBean().isGUSA(groId)) {
            "2" //USD
        } else {
            when {
                "UK" == customerCountry -> "3" //GBP
                groId==GUK_ORG_ID -> "1" //EUR
                else -> "2"
            } //ROW is USD
        }
    }



    /**
     * create EMEA shipment
     * @param form
     * @param db
     * @param empSysId
     * @return
     * @throws SQLException
     * @throws MSSException
     * @throws JAXBException
     * @throws IOException
     */
    @Throws(SQLException::class, MSSException::class, IOException::class, JAXBException::class)
    private fun createEMEAShipment(form: M3342CreateVWRMAActionForm, db: DBBean, empSysId: String): String? {
        val oBean = M3347Bean(db)
        val rma_Line_sys_id = form.rmaId
        // calculate logistics
        val logisticsCom = oBean.getCARLogistics(db, rma_Line_sys_id)
        val rmaInfo = RMAQueryBean().getRmaInfo(db, rma_Line_sys_id)
            ?: throw MSSException("Unable to find RMA info of :$rma_Line_sys_id")
        val tpm_id = rmaInfo["DEPOT_SYS_ID"] as String?
        //create M3347Form
        val m3347Form = M3347ActionForm()
        m3347Form.model = form.modelId

        //should use pickup address. Changed from ship address to pickup address
        m3347Form.setpCompanyName(form.pickupCompanyName)
        m3347Form.setpAttention1(form.pickupContactName)
        m3347Form.setpPhone(form.pickupPhone)
        m3347Form.setpAddress(form.pickupAddress1)
        m3347Form.setpAddress2(form.pickupAddress2)
        m3347Form.setpCity(form.pickupCity)
        m3347Form.setpZip(form.pickupPostalcode)
        m3347Form.setpCountry(form.pickupCountry)
        m3347Form.setpMobile(form.pickupPhone)
        m3347Form.setpEmail(form.pickupEmail)

        //2. Apply DHL/UPS collection
        val trackingNo: String?
        val carErrorMsg = ("<center><font color=red size=+1> Fail to Apply RMA with CAR Service, Please Contact Account Manager.<br>"
            + "Stephen Shi<br>"
            + "Tel:+44 01952 207223<br/>"
            + "Email:stephen.shi@getac.com</font></center>")
        if ("DHL" == logisticsCom) {
            //DHL CAR
            val dhlResponse = oBean.applyDHL_ELP_Pickup_Service(db, m3347Form, rma_Line_sys_id, tpm_id)
            //String responseCode=dhlResponse.getData().get(0).getResponseData().get(0).getNotification().get(0).getCode();
            val responseCode = LogisticsUtil.getDHLResponseCode(dhlResponse)
            if ("0" == responseCode) {
                //upsReturnValue = upsResponse.RETURN_VALUE;
                trackingNo = dhlResponse.data[0].responseData[0].shipmentDetails[0].shpId
                val pickupDate = dhlResponse.data[0].responseData[0].shipmentDetails[0].plannedPuDt
                val arrayOutputStream = oBean.convertToXML(dhlResponse)
                val inFile: InputStream = ByteArrayInputStream(arrayOutputStream.toByteArray())

                //Save object to Database.
                val arrayList = ArrayList<String>()
                val fileID = UploadUtilBean.UploadFile(db, rma_Line_sys_id, empSysId, arrayList, inFile,
                    arrayOutputStream.size(), "text/xml", "$trackingNo.xml")
                form.labelFileId = fileID
                //3. update ups Return Value to RMA. 
                oBean.upadteTrackingInfoByRMA_NO(db, rma_Line_sys_id, trackingNo, pickupDate, fileID)

                //commit before sending email
                db.commit()
            } else {
                //DHL web service fail.
                throw MSSException(carErrorMsg) //will rollback
            }
        } else {
            //UPS CAR
            val upsResponse = oBean.applyUPS_Pickup_Service(db, m3347Form, rma_Line_sys_id, tpm_id)
            if ("SUCCESS" == upsResponse.status) {
                trackingNo = upsResponse.trackingNumber
                val reqArr = upsResponse.request.toByteArray()
                val inFile: InputStream = ByteArrayInputStream(reqArr)

                //Save object to Database.
                val arrayList = ArrayList<String>()
                val fileID = UploadUtilBean.UploadFile(db, rma_Line_sys_id, empSysId, arrayList, inFile, reqArr.size,
                    "application/json", trackingNo)
                form.labelFileId = fileID
                //3. update ups Return Value to RMA. 
                oBean.upadteUPS_PRNByRMA_NO(db, rma_Line_sys_id, trackingNo, fileID)

                //commit before sending email
                db.commit()
            } else {
                //ups web service fail.
                throw MSSException(carErrorMsg) //will rollback
            }
        }
        return trackingNo
    }

    /**
     * call carrier shipment via WS
     * @param form
     * @param db
     * @param empSysId
     * @return tracking number
     * @throws SQLException
     * @throws MSSException
     * @throws JAXBException
     * @throws IOException
     */
    @Throws(SQLException::class, MSSException::class, IOException::class, JAXBException::class)
    private fun createShipment(form: M3342CreateVWRMAActionForm, db: DBBean, empSysId: String, groId: String): String? {
        val KG_LB_RATE = 2.20462
        val DEFAULT_WEIGHT = 5.0 //5 Kilo
        val trackingNo: String?
        if (RMAQueryBean().isGUSA(groId)) {
            //GUSA label
            val rmaNo = form.rmaId
            val shipServiceType = avoidNull(form.shipService)
            val serviceType = ServiceType.fromValue(shipServiceType)
            //get shipping address
            val bean = RMAQueryBean()
            val shipperAddr = bean.getRMAShippingAddress(rmaNo, db, AddressType.ORG_SHIPPING_ADDRESS)
                ?: throw MSSException("Unable to find customer Address")
            val rmaBean = getRMAInfoBean(rmaNo)
            //get recipient address (tpm address)
            val rmaInfo = rmaBean.getRMAInfo(db) ?: return null
            val recipientAddr = bean.getOrgDefaultAddress(rmaInfo[0]["DEPOT_SYS_ID"] as String?, "1", db)
            val modelId = rmaInfo[0]["MODEL_SYS_ID"] as String?
            //get weight
            val m3347Bean = M3347Bean(db)
            //if(null!=modelId)
            val weight = m3347Bean.getModelWeight(modelId)
            var nWeight = JavaLangUtil.parseDouble(weight)
            if (null == nWeight) nWeight = DEFAULT_WEIGHT //default 5 Kilo
            nWeight *= KG_LB_RATE //convert to POUND
            val ship = CreateFedExShip(db, empSysId)
            val reply = ship.createShipment(serviceType, nWeight, rmaNo, shipperAddr, recipientAddr)

            //enable RMA
            if (ship.isResponseOk(reply.highestSeverity)) {
                form.labelFileId = ship.fileId
            }
            trackingNo = ship.trackingNumber
        } else {
            //EMEA collection
            trackingNo = createEMEAShipment(form, db, empSysId)
        }
        return trackingNo
    }

    /**
     * process rma creation post action, return the next page
     * @param request
     * @param form
     * @param db
     * @param rmaId
     * @param empSysId
     * @param paypalTransactionId : optional.
     * @return next page
     * @throws SQLException
     * @throws MSSException
     * @throws IOException
     * @throws JAXBException
     */
    @Throws(SQLException::class, MSSException::class, IOException::class, JAXBException::class)
    private fun rmaPostAction(request: HttpServletRequest, form: M3342CreateVWRMAActionForm, db: DBBean, rmaId: String,
                             comSysId: String, empSysId: String, paypalTransactionId: String, groId: String): String {
        var nextPage = "m3342CreateVWRMASuccess"
        val isRMAEnabled = true
        val shiPackage: USARMAShipPackage? = null
        val rmaCreationBean = RMACreationBean()
        var labelFailed = false
        var restCountryCAR = false
        val isCAR: Boolean
        if (needLabel(form, groId, db, rmaId)) {
            isCAR = true
            //only create labels for EEA or US/CANADA
            var trackingNo: String? = null
            try {
                trackingNo = createShipment(form, db, empSysId, groId)
            } catch (ex: Exception) {
                ex.printStackTrace()
            }
            if (null == trackingNo) {
                //mark flag to Send auto email to stephen to create label
                labelFailed = true
            }
            form.trackingNumber = trackingNo

            if (!RMAQueryBean().isGUSA(groId)) {
                //EMEA CAR
                nextPage = "m3340CreatePACRMASuccess"
            }
        } else {
            //other countries PAC
            val shipService = form.shipService
            isCAR = EMEARMADeliveryOptions.needLabel(shipService)
            if (isCAR) {
                //send auto email to TPM
                restCountryCAR = true
                form.restCountryCARFlag = "Y"
                nextPage = "m3340CreatePACRMASuccess"
            }
        }

        //if it's bank transfer payment, pending for approval, other case, approve it
        val newRmaStatus =
            if ("BANK_TRANSFER" == form.paymentMethod) RmaStatus.WAITING_FOR_BANK_TRANSFER_CONFIRMATION.toString()
            else  RmaStatus.RMA_APPROVED.toString()

        //  approve RMA
        rmaCreationBean.toggleRMAStatus(db, rmaId, isRMAEnabled, form.trackingNumber,
            form.labelFileId, form.shipService, shiPackage, newRmaStatus, null)
        if ("BANK_TRANSFER" == form.paymentMethod) nextPage = "m3342CreateBankTransferVWRMAResult"
        //get recipient address (tpm address)
        val recipientAddr = getTpmAddress(avoidNull(form.rmaId), db)
        form.tpmAddress = recipientAddr

        //create quote for pay by PO
        val totalFee = form.totalFee
        if (StringUtils.isNotEmpty(totalFee)) {
            createQuote(db, form, paypalTransactionId, empSysId)
        }
        //close prerma quote
        PreRMAQuoteBean().approvePreRMAQuote(form.sn, comSysId, empSysId, rmaId, db)

        //commit db, then send mail
        db.commit()
        //send autoemail
        if (restCountryCAR)
            sendRMAMail(db, form, request, "M3347_INDEX_APPROVED_CAR_RMA")
        else if ("BANK_TRANSFER" == form.paymentMethod) {
            //bank transfer
            sendRMAMail(db, form, request, "M3340_BANK_TRANSFER_RMA_MAIL")
        }else if (isCAR)
            sendRMAMail(db, form,request,"M3347_APPROVED_CAR_RMA")
        else if (EMEARMADeliveryOptions.AES_SWAP.toString() == form.shipService) // replacement
            sendRMAMail(db, form,request,"M3340_APPROVED_GUSA_RMA")
        else
            sendRMAMail(db, form,request,"M3347_APPROVED_RTB_RMA")

        //then send label failed mail
        if (labelFailed) {
            sendRMAMail(db, form, request, "M3340_CAR_RMA_WAITING_LABEL")
        }


        //prepare confirmation  page
        val session = request.getSession(true)
        val com_sys_id = session.getAttribute("com_sys_id") as String
        prepareConfirmInfo(form, groId, db, com_sys_id, empSysId, true)
        return nextPage
    }

    /**
     * check if this RMA need to print label or collection
     * @return
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun needLabel(form: M3342CreateVWRMAActionForm, groId: String, db: DBBean, rmaId: String): Boolean {
        //check by GRO
        return if (RMAQueryBean().isGUSA(groId)) {
            //GUSA always need label
            true
        } else {
            val queryBean = RMAQueryBean()
            val pickupAddr = queryBean.getRMAShippingAddress(rmaId, db, AddressType.PICKUP_ADDRESS)
            if (null != pickupAddr) {
                val country = avoidNull(pickupAddr["COUNTRY"])
                val isEEA = !M3347Bean(db).isNotEEACountry(db, country)
                val shipService = form.shipService
                isEEA && EMEARMADeliveryOptions.needLabel(shipService)
            } else {
                //EMEA, for collection, need label
                val shipService = form.shipService
                EMEARMADeliveryOptions.needLabel(shipService)
            }
        }
    }

    /**
     * Paypal direct page when pay request is successful.
     * GSSWeb will send a confirmation message to complete payment
     * if confirm successfully, create logistics and direct to m3340CreateRMASuccess
     * else direct to m3342CreateVWRMAConfirmation
     * @param request
     * @param actionForm
     * @return next page
     * @throws MSSException
     * @throws SQLException
     * @throws JAXBException
     * @throws IOException
     */
    @Throws(SQLException::class, MSSException::class, IOException::class, JAXBException::class)
    private fun processPaypalSuccess(request: HttpServletRequest, actionForm: M3342CreateVWRMAActionForm,
                                     db: DBBean, empSysId: String, groId: String): String {
        //http://gsstest.getac.com:8080/m3340CreateRMAAction.do?
        //token=EC-52039933BF222754K&PayerID=4BHY843H2X7B2&method=paySuccess&rmaId=xxx
        //get groId
        //decode
        val session = request.getSession(true)
        val encode = session.getAttribute("m3340Encode") as String
        ActionFormEncoder().decodeActionForm(actionForm, encode, false)
        //reset vat rate by country and vat number
        val comSysId = session.getAttribute("com_sys_id") as String
        resetVAT(actionForm, groId, empSysId, comSysId, db)
        val paypal = PaypalHelper(groId)
        val token = request.getParameter("token")
        val payerId = request.getParameter("PayerID")
        var nvp = paypal.GetExpressCheckoutDetails(token)
        val rmaCreationBean = RMACreationBean()

        //then call DoExpressCheckOut
        val paymentAmount = nvp["AMT"] as String?
        val currencyCodeType = nvp["CURRENCYCODE"] as String?
        //out.println("Currency="+currencyCodeType+",<br>Amount="+paymentAmount);
        val serverName = request.serverName
        val nvp2 = paypal.ConfirmPayment(paymentAmount,
            token, currencyCodeType, PaypalHelper.PAYMENT_TYPE, payerId, serverName)
        if (null != nvp2) nvp = nvp2
        val strAck = avoidNull(nvp["ACK"])
        if (!(strAck == "Success" || strAck == "SuccessWithWarning")) {
            //disable RMA
            rmaCreationBean.toggleRMAStatus(db, actionForm.rmaId, false, null, null, null, null)
            //go back to confirmation page
            var msg = avoidNull(nvp["L_LONGMESSAGE0"])
            if (msg.isNotEmpty()) {
                msg = "PayPal Error: $msg"
            }
            actionForm.setMessage(msg, GSSActionForm.ERROR_MESSAGE)
            return "m3342CreateVWRMAConfirmation"
        }
        //get transaction id
        val paypalTransactionId = avoidNull(nvp["PAYMENTINFO_0_TRANSACTIONID"])
        actionForm.setMessage("Thank you for your payment!", GSSActionForm.SUCCESS_MESSAGE)
        return rmaPostAction(request, actionForm, db, avoidNull(actionForm.rmaId), comSysId, empSysId,
            paypalTransactionId, groId)
        //return "m3342CreateVWRMASuccess";
    }

    /**
     * create RMA Quote data if customer has paid
     * @param db
     * @param form
     * @param paypalTransactionId
     * @param empSysId
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun createQuote(db: DBBean, form: M3342CreateVWRMAActionForm, paypalTransactionId: String, empSysId: String) {
        val shipMethod = avoidNull(form.shipService)
        val currencyId = form.currency
        val shipServiceInfo = VWUtil.getShipServiceInfo(db, avoidNull(currencyId),
            avoidNull(form.warrantyId), avoidNull(shipMethod),avoidNull(form.country))
        val shipFee = if (null != shipServiceInfo) shipServiceInfo.right else 0.0
        //get quotefee
        var oowPrice = 0.0
        var problemPriceId: String? = ""
        var secondProblemPriceId = ""
        var problemCode = form.problemCode
        val warrantyId = form.warrantyId
        if (StringUtils.isNotEmpty(problemCode) && "1" == warrantyId) {
            var priceItem = VWUtil.getOOWPriceItem(db, avoidNull(problemCode), avoidNull(form.pn), avoidNull(form.currency))
            if (null != priceItem) {
                oowPrice = JavaLangUtil.parseDouble(priceItem["PRICE"].toString() + "")
                problemPriceId = avoidNull(priceItem["PROBLEM_PRICE_ID"])
            }
            problemCode = form.secondProblemCode
            if (StringUtils.isNotEmpty(problemCode)) {
                priceItem = VWUtil.getOOWPriceItem(db, avoidNull(problemCode), avoidNull(form.pn), avoidNull(form.currency))
                if (null != priceItem) {
                    val newOowPrice = JavaLangUtil.parseDouble(priceItem["PRICE"].toString() + "")
                    secondProblemPriceId = avoidNull(priceItem["PROBLEM_PRICE_ID"])
                    if (null != newOowPrice) oowPrice += newOowPrice
                }
            }
        }

        val customerPo = avoidNull(form.po).trim { it <= ' ' }
        val creationBean = RMACreationBean()
        if (form.poFile != null) {
            creationBean.setPoFile(form.poFile)
        }
        val nVatRate = form.vatRate
        val vatRate = if (null == nVatRate) 0.0 else nVatRate * 100
        //		String currencyId = new SelectTypeUtil(db).getSelectIdByName("currency", PaypalHelper.DEFAULT_CURRENCY_CODE);
        form.quoteId = creationBean.createQuote(
            db, form.rmaId, shipMethod, problemPriceId, shipFee, oowPrice,
            currencyId, vatRate, paypalTransactionId, customerPo, form.vatNumber, empSysId,
            "BANK_TRANSFER" == form.paymentMethod, secondProblemPriceId
        )
    }

    /**
     * send auto email to customer and TPM Admin
     * @param db
     * @param actionForm
     * @param request
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun sendRMAMail(db: DBBean, actionForm: M3342CreateVWRMAActionForm, request: HttpServletRequest, funcId: String) {
        val rma_Line_sys_id = actionForm.rmaId
        val rmaInfo = RMAQueryBean().getRmaInfo(db, rma_Line_sys_id)
        val tpmId = rmaInfo["DEPOT_SYS_ID"] as String?
        var customerRef = avoidNull(rmaInfo["CUSTOMER_DEF_RMA"])
        val customerName = avoidNull(rmaInfo["RMA_CUSTOMER_NAME"])
        try {
            val DEFAULT_ENCODE = "UTF-8"
            if (customerRef.isNotEmpty()) customerRef = ", Your reference=$customerRef"
            customerRef = URLEncoder.encode(customerRef, DEFAULT_ENCODE)
        } catch (e1: UnsupportedEncodingException) {
            e1.printStackTrace()
        }
        //get language
        val addr = RMAQueryBean().getRMAShippingAddress(rma_Line_sys_id, db,
            AddressType.ORG_SHIPPING_ADDRESS)
        var lang = if (null == addr) "en" else (addr["LANG"] as String?)!!
        if(StringUtils.isEmpty(lang))
            lang = "en"
        val mailParams = JavaLangUtil.buildMap(
            "RMA_LINE_SYS_ID", rma_Line_sys_id,
            "lang", lang,
            "SN", actionForm.sn,
            "TPM_ID", tpmId,
            "CUSTOMER_NAME",customerName,
            "customerRefNo", customerRef
        )
        WebUtil.sendMail(funcId, lang, mailParams, request)
    }
    /**
     * get EMEA shipping service list
     * @param db dbbean
     * @param country ship to country
     * @param warrantyId rma warranty
     * @return shipping list (only PAC or CAR for IW, RTB for OOW)
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun getVWShipServiceList(db: DBBean, country: String, warrantyId: String, currencyId: String): List<MutableMap<String, Any>>? {
        val serviceLevel = VWUtil.getRMAServiceLevel(warrantyId, country, db)
        val serviceMap = SelectTypeUtil(db).getSelectTypeItem("VW_LOGISTICS_SERVICE_TYPE", serviceLevel)
        if (null != serviceMap) {
            var fee = "Includes"
            if(warrantyId!="0")  {
                //OOW
                fee = VWUtil.getOOWVWLogisticsFee( currencyId,country, db)
            }
            val newServiceMap: MutableMap<String, Any> = mutableMapOf("SELECT_ID" to avoidNull(serviceMap["SELECT_CODE"]),
                "SELECT_NAME" to avoidNull(serviceMap["SELECT_NAME"]),
                "SELECT_CODE" to fee)
            return listOf(newServiceMap)
        }
        return null
    }
    /**
     * get TPM Address of an RMA
     * @param rmaId
     * @param db
     * @return
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun getTpmAddress(rmaId: String, db: DBBean): Map<String, Any>? {
        val rmaBean = getRMAInfoBean()
        rmaBean.setRmaBatchSysId(rmaId)
        val rmaInfo = rmaBean.getRMAInfo(db) ?: return null
        val depotAddressId = rmaInfo[0]["DEPOT_SYS_ID"] as String?
        return RMAQueryBean().getOrgDefaultAddress(depotAddressId, "1", db)
    }

    /**
     * use Paypal to charge customer
     * @param form
     * @param rmaId
     * @param db
     * @param request
     * @param response
     * @return next page if failed. null if successfully call the PayPal API
     * @throws SQLException
     * @throws MSSException
     */
    @Throws(SQLException::class, MSSException::class)
    private fun placeOrder(  form: M3342CreateVWRMAActionForm, rmaId: String, db: DBBean,
                           request: HttpServletRequest, response: HttpServletResponse, groId: String): String? {


        //get fee
        val feeList: MutableList<Double> = ArrayList()
        val itemList: MutableList<String> = ArrayList()
        //get ship item name and fee
        val currencyId = form.currency
        //check    shipment fee for customer
        val shipServiceInfo = VWUtil.getShipServiceInfo(db, avoidNull(currencyId),
            avoidNull(form.warrantyId), avoidNull(form.shipService), avoidNull(form.country))
        if (null != shipServiceInfo) {
            feeList.add(shipServiceInfo.right)
            itemList.add(avoidNull(shipServiceInfo.left))
        }


        //get oow quote name and fee
        var problemCode = form.problemCode //.getPrimaryFaultArea();
        val warrantyId = form.warrantyId
        if (StringUtils.isNotEmpty(problemCode) && "1" == warrantyId) {
            var repairFee = 0.0
            var priceItem = VWUtil.getOOWPriceItem(db, avoidNull(problemCode), avoidNull(form.pn), avoidNull(form.currency))
            if (null != priceItem) {
                val oowPrice = JavaLangUtil.parseDouble(priceItem["PRICE"].toString() + "")
                if (null != oowPrice) {
                    repairFee+=oowPrice
                }
            }
            problemCode = form.secondProblemCode
            if (StringUtils.isNotEmpty(problemCode)) {
                priceItem = VWUtil.getOOWPriceItem(db, avoidNull(problemCode), avoidNull(form.pn), avoidNull(form.currency))
                if (null != priceItem) {
                    val oowPrice = JavaLangUtil.parseDouble(priceItem["PRICE"].toString() + "")
                    if (null != oowPrice) repairFee += oowPrice
                }
            }
            feeList.add(repairFee)
            itemList.add("RMA Repair Fee")

        }
        //add vat/tax for GUK
        val nVatRate = form.vatRate
        if (null != nVatRate && nVatRate > 0) {
            itemList.add("VAT/TAX")
            val aFee = ArrayUtils.toPrimitive(feeList.toTypedArray())
            var nTotal = 0.0
            for (nFee in aFee) nTotal += nFee
            feeList.add(nTotal * nVatRate)
        }

        //String groId =new RMAQueryBean().getRMAGroId(db, rmaId);
        val paypal = PaypalHelper(groId)
        var webRoot = WebUtil.getModuleUrl(request)
        if (webRoot.contains("localhost:8080")) //debug
            webRoot = webRoot.replace("localhost:8080".toRegex(), "gsstest.getac.com:8080")
        val returnURL = "$webRoot/m3342CreateVWRMAAction.do?method=paySuccess&rmaId=$rmaId"
        val cancelURL = "$webRoot/m3342CreateVWRMAAction.do?method=payFailure&rmaId=$rmaId"
        val aAmount = ArrayUtils.toPrimitive(feeList.toTypedArray())
        val aItemName = itemList.toTypedArray()
        val currencyName = form.currencyName
        val nvp = paypal.CallShortcutExpressCheckout(aAmount, "RMA $rmaId", aItemName,
            currencyName, PaypalHelper.PAYMENT_TYPE, returnURL, cancelURL)
        val strAck = nvp["ACK"].toString()
        val nextPage  =
            if (strAck == "Success" || strAck == "SuccessWithWarning") {
                val token = nvp["TOKEN"].toString()
                // Redirect to paypal.com
                paypal.RedirectURL(token, response)
                null
            } else {
                // Display a user friendly Error on the page using any of the following error information returned by PayPal
    //			String ErrorCode = nvp.get("L_ERRORCODE0").toString();
                val ErrorShortMsg = nvp["L_SHORTMESSAGE0"].toString()
                val ErrorLongMsg = nvp["L_LONGMESSAGE0"].toString()
                //			String ErrorSeverityCode = nvp.get("L_SEVERITYCODE0").toString();
                form.setMessage("<br>Paypal Error Summary: " + ErrorShortMsg + "<br/>"
                    + "Detail: " + ErrorLongMsg, GSSActionForm.ERROR_MESSAGE)
                "m3340CreateRMAFailure"
            }
        return nextPage
    }

    /**
     * get country list by customer country and customer itself
     * @param customrSysId : customer id
     * @param db : DBBean
     * @param lang : language
     * @param country : ship or pickup country
     * @param queryBean : rma query bean
     * @return country list
     * @throws SQLException
     * @created on Feb 26, 2019
     */
    @Throws(SQLException::class)
    private fun getCountryList(customrSysId: String, db: DBBean, lang: String, country: String, queryBean: RMAQueryBean): List<LabelValueBean>? {
        val globalCustomers = avoidNull(ConfigSet().getConfig("GLOBAL_CUSTOMERS"))
        val lvCountryList  = if (globalCustomers.contains(customrSysId)) {
            //get all countries
            val countryList: List<Map<String, Any>> = InitFormUtilBean().getCountryList(lang, db, country)
            ListTool.convert2LabelValueList(countryList,
                "LABEL", "VALUE", false)
        } else {
            val countryList = queryBean.getGRORMACountry(db, country)
            ListTool.convert2LabelValueList(countryList,
                "COUNTRY", "COUNTRY", false)
        }
        return lvCountryList
    }
}