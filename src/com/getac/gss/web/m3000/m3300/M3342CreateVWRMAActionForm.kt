package com.getac.gss.web.m3000.m3300

import com.mitac.struts.GSSActionForm
import org.apache.struts.util.LabelValueBean
import java.util.*
import org.springframework.web.multipart.MultipartFile

/**
 * M3340 Create USA/Canada RMA Action Form
 * @author LianFei
 */
class M3342CreateVWRMAActionForm : GSSActionForm() {
    //------------product page -------------------------------
    //${m3340CreateRMAForm.model}
    var model: String? = null


    var modelId: String? = null

    //${m3340CreateRMAForm.pn}
    var pn: String? = null

    //${m3340CreateRMAForm.warranty}
    var warranty: String? = null
    var warrantyId: String? = null
    var warrantyExpiryDate: Date? = null
    var warrantyStartDate: Date? = null

    //<html:text styleId="sn" property="sn" />
    var sn: String? = null
    var primaryFaultArea: String? = null
    var secondFaultArea: String? = null

    //<html:optionsCollection property="faultAreaList" />
    var faultAreaList: List<LabelValueBean>? = null

    //-----------------address page -------------------------
    var phone: String? = null
    var email: String? = null

    //<html:text property="contactName" styleId="contactName" maxlength="30"  styleClass="validate[required]"/>
    var contactName: String? = null

    //<html:text property="companyName" styleId="companyName" maxlength="100"  styleClass="validate[required]" />
    var companyName: String? = null

    //<html:select property="country"  styleClass="validate[required] form-control" styleId="country">
    var country: String? = null

    //<html:optionsCollection property="countryList" />
    var countryList: List<LabelValueBean>? = null

    //<html:text property="address1" styleId="address1" maxlength="50"  styleClass="validate[required]" />
    var address1: String? = null

    //<html:text property="address2" styleId="address2" maxlength="50"    />
    var address2: String? = null

    //<html:text property="city" styleId="city" maxlength="30"  styleClass="validate[required]" />
    var city: String? = null

    //<html:select property="state"  styleClass="validate[required] form-control" styleId="state">
    var state: String? = null

    //<html:optionsCollection property="stateList" />
    var stateList: List<LabelValueBean>? = null

    //<html:text property="postalcode" styleId="postalcode" maxlength="10"  styleClass="validate[required]" />
    var postalcode: String? = null
    var shipAddressId: String? = null

    //	private String groId;//calculated by ship to country
    //-----------------problem page -------------------------
    //${m3340CreateRMAForm.accList}
    var accList: List<LabelValueBean>? = null

    //<input type="checkbox" name="accItem" class="form-control" id="accItem${itemIndex.index}" value="${item.SELECT_ID}" />
    var accItem: Array<String>?=null

    //<html:optionsCollection property="problemList" />
    var problemList: List<LabelValueBean>? = null
    var problemCode: String? = null
    var secondProblemCode: String? = null

    //<html:text property="customerRefNo" styleClass=" form-control" />
    var customerRefNo: String? = null

    //<html:textarea styleClass=" form-control" property="problemNotes"/>
    var problemNotes: String? = null
    var windowsUsername: String? = null
    var windowsPassword: String? = null
    var reImage : String? = null //  reiamge
    var reBios : String? = null // update bios, update firmware

    //<html:select property="currency"  styleId="currency">
    var currency: String? = null
    var currencyName: String? = null

    //<html:optionsCollection property="currencyList" />
    var currencyList: List<LabelValueBean>? = null
    var discount = 0.0

    //--------------------shipment page ----------------------
    //${m3340CreateRMAForm.shipServiceList}
    var shipServiceList: List<MutableMap<String, Any>>? = null

    //<input type="radio" name="shipService" id="shipService${itemIndex.index}" value="${item.SELECT_ID}" />
    var shipService: String? = null
    var expressShipCover //express or priority cover
        : String? = null



    //<input type="radio" name="scheduledPickup" id="scheduledPickup0" value="N">
    var scheduledPickup: String? = null

    //add pickup address
    //${m3340CreateRMAForm.shipAddress}
    var shipAddressText: String? = null

    //<input type="checkbox" id="address-incorrect" name="differentAddress" value="1"/>
    var differentAddress: String? = null

    //<input type="text" class="form-control" name="pickupContactName" placeholder="Contact name">
    var pickupContactName: String? = null

    //<input type="text" class="form-control" name="pickupCompanyName" placeholder="Company Name">
    var pickupCompanyName: String? = null

    //<input type="text" class="form-control" name="pickupCountry" placeholder="Country">
    var pickupCountry: String? = null

    //<input type="text" class="form-control" name="pickupAddress1" placeholder="Address 1">
    var pickupAddress1: String? = null

    //<input type="text" class="form-control" name="pickupAddress2" placeholder="Address 2">
    var pickupAddress2: String? = null

    //<input type="text" class="form-control" name="pickupCity" placeholder="City">
    var pickupCity: String? = null

    //<input type="text" class="form-control" name="pickupState" placeholder="State/Province">
    var pickupState: String? = null

    //<input type="text" class="form-control width" name="pickupPostalcode" placeholder="Zip/Postal Code">
    var pickupPostalcode: String? = null

    //<input type="text" class="form-control width" name="pickupPhone" placeholder="Contact Phone">
    var pickupPhone: String? = null

    //<input type="text" class="form-control width" name="pickupEmail" placeholder="Contact Email">
    var pickupEmail: String? = null

    //---------------------confirmation page --------------------------------
    //${m3340CreateRMAForm.stateName}
    var stateName: String? = null

    //${m3340CreateRMAForm.problemDescription}
    var problemDescription: String? = null

    //${m3340CreateRMAForm.shipServiceInfo}
    var shipServiceInfo: String? = null

    //${m3340CreateRMAForm.packagingInfo}
    var packagingInfo: String? = null

    //${m3340CreateRMAForm.quoteInfo}
    var quoteInfo: String? = null

    //tax or vat
    var vatFee: String? = null
    var vatRate //the vat rate applied to customer
        : Double? = null
    var groVatRate //the gro vat rate which is used to calc dynamic vat
        : Double? = null
    var vatNumber: String? = null
    var euVATStatus //=Y means compulsory/mandatory, N means optional
        : String? = null

    //${m3340CreateRMAForm.totalFee}
    var totalFee: String? = null

    //="1" it is a customer can pay by PO, ="0" the customer can only pay by credit card
    var poCustomerFlag: String? = null

    //payment method
    var paymentMethod: String? = null

    //po for the quote
    var po: String? = null

    //PO File
    var poFile: MultipartFile? = null

    //-------------------Save Quote Result Page
    var preRMAQuoteId: String? = null

    //-----------------encode variable
    var formEncode: String? = null
    var rmaId: String? = null
    var quoteId: String? = null

    //----------------------feed back info
    var tpmAddress:  Map<String, Any>? = null
    var labelFileId: Int? = null
    var trackingNumber: String? = null
    var restCountryCARFlag //Y mean rest country CAR, N mean not rest country CAR
        : String? = null

    //variables to be used when check VAT
    var groCountry: String? = null
    var customerBillCountry: String? = null


}