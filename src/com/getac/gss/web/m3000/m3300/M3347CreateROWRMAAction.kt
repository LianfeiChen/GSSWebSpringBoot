package com.getac.gss.web.m3000.m3300

import MSS.M3000.M3300.M3343MBDWRBean
import MSS.M3000.M3300.M3347Bean
import MSS.Query.InitFormUtilBean
import MSS.Query.M3300.getRMAInfoBean
import MSS.Query.RMAApplyBean
import MSS.Query.UnitWarrantyInfoBean
import com.getac.gss.constants.AddressType
import com.getac.gss.constants.EMEARMADeliveryOptions
import com.getac.gss.service.rma.RMACreationBean
import com.getac.gss.service.rma.RMACreationUtil
import com.getac.gss.service.rma.RMAQueryBean
import com.getac.gss.service.utils.CommonUtil
import com.getac.gss.web.GSSBaseController
import com.mitac.db.DBBean
import com.mitac.mail.DownPage
import com.mitac.struts.ActionFormEncoder
import com.mitac.struts.GSSActionForm
import com.mitac.utils.*
import com.mitac.utils.NullChecker.avoidNull
import org.apache.commons.collections4.CollectionUtils
import org.apache.commons.lang3.StringUtils
import org.apache.struts.action.ActionForm
import org.apache.struts.util.LabelValueBean
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import java.io.IOException
import java.io.UnsupportedEncodingException
import java.net.MalformedURLException
import java.net.URL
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
class M3347CreateROWRMAAction : GSSBaseController() {
    private val m3347Map = JavaLangUtil.buildMap(
        "m3347CreateROWRMAProduct", "/GUSAWeb/web/pages/m3347/M3347CreateROWRMAProduct.jsp",
        "m3347CreateROWRMAAddress", "/GUSAWeb/web/pages/m3347/M3347CreateROWRMAAddress.jsp",
        "m3347CreateROWRMAProblem", "/GUSAWeb/web/pages/m3347/M3347CreateROWRMAProblem.jsp",
        "m3347CreateROWRMAShipment", "/GUSAWeb/web/pages/m3347/M3347CreateROWRMAShipment.jsp",
        "m3347CreateROWRMAConfirmation", "/GUSAWeb/web/pages/m3347/M3347CreateROWRMAConfirmation.jsp",
        "m3347CreateROWRMASuccess", "/GUSAWeb/web/pages/m3347/M3347CreateROWRMASuccess.jsp",
        "m3340CreatePACRMASuccess", "/GUSAWeb/web/pages/M3340CreatePACRMASuccess.jsp",
        "m3340CreateRMASuccessMail", "/M3000/M3300/M3340CreateRMASuccessMail.jsp"
    )

    @RequestMapping(
        value = ["/m3347CreateROWRMAAction", "/m3347CreateROWRMAAction.do"],
        method = [RequestMethod.POST, RequestMethod.GET]
    )
    fun execute(
        @ModelAttribute("m3347CreateROWRMAForm") form: M3347CreateROWRMAActionForm,
        request: HttpServletRequest,
        response: HttpServletResponse,
        model: Model
    ): String {
        val fw = super.execute(form, request, response)
        model.addAttribute("m3347CreateROWRMAForm", form)
        val mapFw = m3347Map[fw]
        return mapFw?.toString() ?: fw
    }

//    companion object {
//        const val USD_CURRENCY_ID = "2"
//    }
    /**
     * for send Email, we don't need to check login
     */
    override fun checkLogin(form: ActionForm): Boolean {
        val m3347Form = form as M3347CreateROWRMAActionForm
        val method = m3347Form.method
        return !("getEmailContent".equals(method, ignoreCase = true))
    }

    /**
     * throw error message when sn was not found
     * @param form
     * @param nextPage
     * @return
     */
    private fun throwError(
        form: M3347CreateROWRMAActionForm, nextPage: String,
        pmsg: String?, session: HttpSession
    ): String {
        var msg = pmsg
        if (msg == null) {
            msg = ("<span>The serial number you entered was not found.</span><br/>"
                + "<span>Please contact Getac Help Desk at " + session.getAttribute("gro_service_contact") + " to submit the RMA or Upgrade.</span>")
        }
        form.setMessage(msg, GSSActionForm.ERROR_MESSAGE)
        return nextPage
    }

    /**
     * prepare confirmation page information
     * @param form
     * @param db
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun prepareConfirmInfo(
        form: M3347CreateROWRMAActionForm,
        groId: String?,
        db: DBBean,
        customerOrgId: String
    ) {
        val accList = RMAQueryBean().getGUSAAccessoryList(db)
        val lvAccList: List<LabelValueBean> = ListTool.convert2LabelValueList(
            accList,
            "SELECT_NAME", "SELECT_ID", false
        )
        form.accList = lvAccList


        //${m3347CreateROWRMAForm.problemDescription}
        var problem = form.problemCode
        val selectMap = InitFormUtilBean.getSelectTypeItem(db, "RMA_SYMPTOM", problem, null)
        if (null != selectMap) problem = selectMap["SELECT_NAME"] as String?
        form.problemDescription = problem

        //${m3347CreateROWRMAForm.shipServiceInfo}
//        var shipService = form.shipService
        val currencyId = form.currency

        //calc ship fee (total = ship + sr quote + vat)
        val nTotal =   getQuoteInfo(form, groId, db)

        //get currency
        val currencyInfo = InitFormUtilBean.getSelectTypeItem(db, "currency", currencyId, null)
        val currencyName = if (null == currencyInfo) "" else (currencyInfo["SELECT_NAME"] as String?)!!
        form.currencyName = currencyName


        //${m3347CreateROWRMAForm.totalFee}
        if (nTotal > 0) form.totalFee = String.format("%.2f", nTotal)
        //form.setTotalFee(currencyName+" " +String.format("%.2f", nTotal));

        //check if it has multiple TPM
        //get TPM list if multiple
        val oBean = M3347Bean(db, null)
        val rmaCategory: String = oBean.getRmaCategory(null, null) //default cateogyr
        val tpmList = RMAApplyBean().getTPMList(
            db, form.country, customerOrgId,
            rmaCategory, form.getSn(), form.shipService, form.pickupCountry
        )
        if(CollectionUtils.isNotEmpty(tpmList) && tpmList.size>=2){
            //set tpm list
            form.tpmList = tpmList
        }
    }

    /**
     * get RMA quote info and set it actionForm. Return the Quote Total Price
     * @param form
     * @param db
     * @return Quote Total Price
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun getQuoteInfo(form: M3347CreateROWRMAActionForm, groId: String?, db: DBBean): Double {
        var nTotal = 0.0
        //${m3347CreateROWRMAForm.quoteInfo}
        val problemCode = form.problemCode
        val warrantyId = form.warrantyId
        if (StringUtils.isNotBlank(problemCode) && "1" == warrantyId) {
            val priceItem = RMAQueryBean().getOOWPriceItem(
                db, problemCode, form.pn,
                groId, form.currency
            )
            if (null != priceItem) {
                val quoteInfo = priceItem["CURRENCY_NAME"].toString() + " " + priceItem["PRICE"]
                form.quoteInfo = quoteInfo
                val oowPrice = JavaLangUtil.parseDouble(priceItem["PRICE"].toString() + "")
                if (null != oowPrice) nTotal += oowPrice
            }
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
    private fun searchSn(
        sn: String,
        actionForm: M3347CreateROWRMAActionForm,
        db: DBBean,
        nextPage: String,
        session: HttpSession
    ): String? {
        val comSysId = session.getAttribute("com_sys_id") as String
        val tagLang = session.getAttribute("TAG_LANG") as String

        //clear form
        actionForm.model = null
        actionForm.pn = null
        actionForm.modelId = null


        //check if it is already applied RMA
        val m3347Bean = M3347Bean(db)
        val duplicatedRMA = m3347Bean.isDuplicatedRMAApply(db, comSysId, sn)
        if (null != duplicatedRMA) {
            val rmaNo = duplicatedRMA[0]["RMA_LINE_SYS_ID"] as String?
            val msg = ("<font color=red size=+1> Error: <br> CANNOT create RMA again "
                + "because RMA [" + rmaNo + "] was already created for SERIAL NUMBER [" + sn + "]</font>")
            actionForm.message = msg
            actionForm.pn = ""
        } else {
            //search SN

            //check if the sn is VR components
            val warrantyBean = UnitWarrantyInfoBean()

            //check if the sn is video serial, then error to create video sr
            var msg = RMACreationUtil().checkVideoSN(sn, db)
            if (null != msg) {
                return throwError(actionForm, nextPage, msg, session)
            }

            //check SN starts with "CK"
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
            //Date expiryDate = warrantyBean.getExpiryDate(sn, db);
            //check expiry date or warranty info
            if (CollectionUtils.isEmpty(warrantyList)) {
                return throwError(actionForm, nextPage, null, session)
            }
            val oDate = warrantyList[0]!!["WARRANTY_EXPIRED_DATE"]
            val expiryDate =
                (oDate as? Date) ?: return throwError(actionForm, nextPage, null, session)
            val sDate = warrantyList[0]!!["SHIP_DATE"]
            val shipDate = sDate as? Date
            actionForm.warrantyExpiryDate = expiryDate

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
            val modelName = warrantyList[0]!!["MODEL"].toString() + ""
            actionForm.model = modelName
            actionForm.modelId = warrantyList[0]!!["COM_MODEL_ID"] as String?

            // check EX80 OOW
            val contact = NullTranslator.avoidNull(session.getAttribute("gro_service_contact"))
            msg = RMACreationUtil().checkUnrepairableOOW(expiryDate, shipDate, modelName, contact, tagLang, db)
            if (null != msg) {
                return throwError(actionForm, nextPage, msg, session)
            }
            // check EOL/EOS Model
            msg = RMACreationUtil().checkROWEOSModel(expiryDate, shipDate,  modelName, tagLang, db)
            if(null!=msg){
                return throwError(actionForm, nextPage,msg,session)
            }


            //to normal rma, show warranty and primary fault area
            if (expiryDate.after(Date())) {
                actionForm.warranty = "In Warranty"
                actionForm.warrantyId = "0"
            } else {
                actionForm.warranty = "Out of Warranty"
                actionForm.warrantyId = "1"
            }
            // check AES
            if ("0" == actionForm.warrantyId) {
                // check IW AES
                val aesInfo = NullTranslator.avoidNull(M3347Bean(db).checkAESLUSWarranty(sn, db))
                if (aesInfo.isNotEmpty()) {
                    // add warning
                    val aesWarning = CommonUtil.getMultiLanguageMsgTag("WEB.CREATERMAPRODUCT.AESWARNING", tagLang, db)
                    actionForm.aesWarningMessage = aesWarning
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
    override fun processAction(
        oForm: ActionForm, request: HttpServletRequest,
        response: HttpServletResponse, db: DBBean
    ): String {
        val form = oForm as M3347CreateROWRMAActionForm
        val method = form.method
        var nextPage = "m3347CreateROWRMAProduct"
        val queryBean = RMAQueryBean()
        val rmaCreationBean = RMACreationBean()
        val session = request.getSession(true)
        val empSysId = session.getAttribute("emp_sys_id") as String
        val comSysId = session.getAttribute("com_sys_id") as String
        var groId: String? = session.getAttribute("gro_id") as String?
        //decode action form, don't overwrite not empty fields
        ActionFormEncoder().decodeActionForm(form, form.formEncode, false)
        if ("layoutProduct" == method) {
            //Layout Product page
            //get SN and trim
            val sn = avoidNull(form.getSn()).uppercase().trim { it <= ' ' }
            if (sn.isNotEmpty()) {
                val errorPage = searchSn(sn, form, db, nextPage, session)
                if (null != errorPage) return errorPage
            }
        }else if ("layoutProblem" == method) {
            nextPage = "m3347CreateROWRMAProblem"

            //init accessory list and problem list (RMA_SYMPTOM)
            val accList = RMAQueryBean().getGUSAAccessoryList(db)
            val lvAccList: List<LabelValueBean> = ListTool.convert2LabelValueList(
                accList,
                "SELECT_NAME", "SELECT_ID", false
            )
            form.accList = lvAccList

            //get fault area list
            val faultAreaList = InitFormUtilBean.getSelectTypeDetail(db, "RMA_PROBLEM_CATEGORY", true)
            val problemList = queryBean.getProblemList(db, null, form.pn, groId)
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
                    form.setMessage(
                        """SERIAL NUMBER [${form.getSn()}] is out of warranty. <br>
Getac recommends to contact your relevant route to purchase a replacement.
""".trimIndent(), GSSActionForm.ERROR_MESSAGE
                    )
                    nextPage = "m3347CreateROWRMAProduct"
                }
            }
            //set currency
            val USD_CURRENCY_ID = "2"
            val USD_CURRENCY_NAME ="USD"

            form.currency =USD_CURRENCY_ID
            form.currencyName = USD_CURRENCY_NAME
            form.faultAreaList = faultAreaList
            form.problemList = lvProblemList

        } else if ("layoutAddress" == method) {
            //show default ship address of the customer
            if (StringUtils.isBlank(form.country)) {
                val shipAddr = queryBean.getDefaultAddress(empSysId, comSysId, "1", db)
                //queryBean.getOrgDefaultAddress(com_sys_id, "1", db);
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
            nextPage = "m3347CreateROWRMAAddress"
        }  else if ("layoutShipment" == method) {
            //init shipServiceList 
            //layout  shipment by warranty and country
            val shipList = getROWShipServiceList( avoidNull(form.getSn()), avoidNull(form.country) )
            //init country list
            val lang = getLang(request, session)
            val lvCountryList = getCountryList(comSysId, db, lang, avoidNull(form.country), queryBean)
            form.countryList=lvCountryList

            form.shipServiceList = shipList
            //copy shipto address to pickup address field
            form.pickupContactName=form.contactName
            form.pickupCompanyName=form.companyName
            form.pickupCountry=form.country
            form.pickupAddress1=form.address1
            form.pickupAddress2=form.address2
            form.pickupCity=form.city
            form.pickupState=form.state
            form.pickupPostalcode=form.postalcode
            form.pickupPhone=form.phone
            form.pickupEmail=form.email
            nextPage = "m3347CreateROWRMAShipment"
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
            prepareConfirmInfo(form, groId, db, comSysId)

            nextPage = "m3347CreateROWRMAConfirmation"
        } else if ("finishRMA" == method) {
            //create an RMA if not created yet
            var rmaId = avoidNull(form.rmaId)
            val m3340Form = M3340CreateRMAActionForm()
            ActionFormEncoder().copyProperties(form, m3340Form)
            if (StringUtils.isEmpty(rmaId)) rmaId =
                rmaCreationBean.createRMA(db, m3340Form, comSysId, empSysId, request)
            form.rmaId = rmaId
            val encode = ActionFormEncoder().encodeActionForm(form, "formEncode")
            //save encode to session
            session.setAttribute("m3340Encode", encode)
            println("start m3340Encode=$encode")
            nextPage = rmaPostAction(request, form, db, rmaId,   groId)

        }else if ("getEmailContent" == method) {
            val recipientAddr = getTpmAddress(avoidNull(form.rmaId), db)
            form.tpmAddress = recipientAddr
            //get label labelFileId
            val rmaInfo = RMAQueryBean().getRmaInfo(db, form.rmaId)
            if (rmaInfo != null) {
                //set service contact
                val rmaAddr = RMAQueryBean().getRMAShippingAddress(form.rmaId, db, AddressType.ORG_SHIPPING_ADDRESS)
                if (null != rmaAddr) {
                    //${m3347CreateROWRMAForm.phone}
                    groId = RMAQueryBean().getGroIdbyCountry(db, rmaAddr["COUNTRY"] as String?)
                    val mapContact = InitFormUtilBean.getSelectTypeItem(db, "GRO_SERVICE_CONTACT", groId, null)
                    if (null != mapContact) {
                        form.phone = mapContact["SELECT_NAME"] as String?
                    }
                }

            }
            nextPage = "m3340CreateRMASuccessMail"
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
    //get ROW Ship serivice list
    private fun getROWShipServiceList(  sn: String,country: String): List<Map<String, Any>> {
        val rtbMap: MutableMap<String, Any> = mutableMapOf("SELECT_ID" to avoidNull("RTB"),
            "SELECT_NAME" to "Return to Repair Center",
            "SELECT_CODE" to "")
        val carMap: MutableMap<String, Any> = mutableMapOf("SELECT_ID" to avoidNull("CAR"),
            "SELECT_NAME" to "Collect and Return",
            "SELECT_CODE" to "")

        val m3343MBDWRBean = M3343MBDWRBean()
        val result = m3343MBDWRBean.checkCarSevice(sn, country)
        return if("YES" == result) listOf(rtbMap,carMap)
            else listOf(rtbMap)
    }


    //reset currency id by gro id
//    private fun resetCurrency( ): String {
//        return USD_CURRENCY_ID
//    }


    /**
     * process rma creation post action, return the next page
     * @param request
     * @param form
     * @param db
     * @param rmaId
     * @return next page
     * @throws SQLException
     * @throws MSSException
     * @throws IOException
     * @throws JAXBException
     */
    @Throws(SQLException::class)
    private fun rmaPostAction(
        request: HttpServletRequest,
        form: M3347CreateROWRMAActionForm,
        db: DBBean,
        rmaId: String,
        groId: String?
    ): String {
        var nextPage = "m3347CreateROWRMASuccess"
        val isRMAEnabled = true
        val rmaCreationBean = RMACreationBean()
        var restCountryCAR = false

        //other countries PAC
        val shipService = form.shipService
        val isPACCAR = EMEARMADeliveryOptions.needLabel(shipService)
        if (isPACCAR) {
            //send auto email to TPM
            restCountryCAR = true
            form.restCountryCARFlag = "Y"
            nextPage = "m3340CreatePACRMASuccess"
        }


        //if approve rma
        val isApproved = true
        rmaCreationBean.toggleRMAStatus(
            db, rmaId, isRMAEnabled, null,
            null, form.shipService, null, isApproved
        )

        //get recipient address (tpm address)
        val recipientAddr = getTpmAddress(avoidNull(form.rmaId), db)
        form.tpmAddress = recipientAddr


        val session = request.getSession(true)
        val comSysId = session.getAttribute("com_sys_id") as String
        //commit db, then send mail
        db.commit()
        //send autoemail
        if (restCountryCAR) sendRMAMail(db, form, request, "M3347_INDEX_APPROVED_CAR_RMA")
        else sendRMAMail(db,form,request,"M3347_APPROVED_RTB_RMA") //use original mail format

        //prepare confirmation  page
        prepareConfirmInfo(form, groId, db, comSysId)
        return nextPage
    }


    /**
     * send auto email to customer and TPM Admin
     * @param db
     * @param actionForm
     * @param request
     * @throws SQLException
     */
    @Throws(SQLException::class)
    private fun sendRMAMail(
        db: DBBean,
        actionForm: M3347CreateROWRMAActionForm,
        request: HttpServletRequest,
        funcId: String
    ) {
        val rmaLineSysId = actionForm.rmaId
        //String funcId = "M3340_APPROVED_GUSA_RMA";
        val rmaInfo = RMAQueryBean().getRmaInfo(db, rmaLineSysId)
        val tpmId = rmaInfo["DEPOT_SYS_ID"] as String?
        var customerRef = avoidNull(rmaInfo["CUSTOMER_DEF_RMA"])
        //		System.out.println("customerRef"+customerRef);
        try {
            val DEFAULT_ENCODE = "UTF-8"
            if (customerRef.isNotEmpty()) customerRef = ", Your reference=$customerRef"
            customerRef = URLEncoder.encode(customerRef, DEFAULT_ENCODE)
        } catch (e1: UnsupportedEncodingException) {
            e1.printStackTrace()
        }
        //get language
        val addr = RMAQueryBean().getRMAShippingAddress(
            rmaLineSysId, db,
            AddressType.ORG_SHIPPING_ADDRESS
        )
        val lang = if (null == addr) "en" else (addr["LANG"] as String?)!!
        val url = ("/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId
            + "&lang=" + lang
            + "&RMA_LINE_SYS_ID=" + rmaLineSysId + "&SN=" + actionForm.getSn() + "&TPM_ID=" + tpmId
            + "&customerRefNo=" + customerRef)
        //		System.out.println(url);
        val moduleURL = WebUtil.getRootUrl(request)

        // send auto mail to SAM
        val downPage = DownPage()
        try {
            val oUrl = URL(moduleURL + url)
//            println(oUrl.toString())
            downPage.url = oUrl
            // send mail by invoking web url
            downPage.download()
//            println(res)
        } catch (e: MalformedURLException) {
            e.printStackTrace()
//            print(e)
        }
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
    private fun getCountryList(
        customrSysId: String,
        db: DBBean,
        lang: String,
        country: String,
        queryBean: RMAQueryBean
    ): List<LabelValueBean> {
        val globalCustomers = avoidNull(ConfigSet().getConfig("GLOBAL_CUSTOMERS"))
        val lvCountryList: List<LabelValueBean> = if (globalCustomers.contains(customrSysId)) {
            //get all countries
            val countryList= InitFormUtilBean().getCountryList(lang, db, country)
            ListTool.convert2LabelValueList(
                countryList,
                "LABEL", "VALUE", false
            )
        } else {
            val countryList = queryBean.getGRORMACountry(db, country)
            ListTool.convert2LabelValueList(
                countryList,
                "COUNTRY", "COUNTRY", false
            )
        }
        return lvCountryList
    }
}