package com.getac.gss.service.paypal

import com.mitac.utils.ConfigSet
import com.mitac.utils.JSONUtil
import com.mitac.utils.JavaLangUtil.round
import com.mitac.utils.NullChecker.avoidNull
import com.paypal.core.PayPalEnvironment
import com.paypal.core.PayPalHttpClient
import com.paypal.http.HttpResponse
import com.paypal.http.exceptions.HttpException
import com.paypal.orders.*
import org.json.JSONArray
import org.json.JSONObject
import org.apache.commons.lang3.StringUtils
import java.io.IOException
import javax.servlet.http.HttpServletResponse

// amount is price, subtotal=amount * quantity
data class PayPalItem(val name: String, val quantity: Int, val amount: Double)
data class Address(val first:String, val last:String, val companyName:String, val addressLine1:String, val addressLine2:String,
                   val city:String, val state:String, val postalCode:String, val country:String, val countryCode:String)

/**
 * Class      : PaypalSDKHelper
 * Description:
 * Created	  : Sep 10, 2016
 * @author    : lianfei.chen
 */
class PaypalSDKHelper(groId: String) {

    private var clientId = "AaOtnGRp86yz7iDbJCOf47I8AIJi4w6a8EmMeswjbxO-c6SlIl7jfebsQBQ-ed6o9H-m_JFvw6sdq5L-"
    private var secret = "EHHLqOrQLevT2tdBZGHq6JfF7DdmtnNKzld0L0uV2xpfPKqUnGxiOGsofmWhl1akLacCAk8TFqCuqt12"
    private var transactionLimit = 0
    // Creating a sandbox environment
    private val environment: PayPalEnvironment
//    {
//        "PAYPAL_CLIENT": "AaOtnGRp86yz7iDbJCOf47I8AIJi4w6a8EmMeswjbxO-c6SlIl7jfebsQBQ-ed6o9H-m_JFvw6sdq5L-",
//        "PAYPAL_SECRET": "EHHLqOrQLevT2tdBZGHq6JfF7DdmtnNKzld0L0uV2xpfPKqUnGxiOGsofmWhl1akLacCAk8TFqCuqt12",
//        "PAYPAL_URL": "https://api.sandbox.paypal.com"
//    }
    private val client: PayPalHttpClient


    // create paypal request
    private fun createRequest(
        reference: String,
        currency: String = DEFAULT_CURRENCY_CODE,
        @Suppress("UNUSED_PARAMETER") phone: String,
        emailAddress: String,
        billingAddress: Address,
        shippingAddress: Address,
        items: List<PayPalItem>,
        subtotal: Double = 0.0,
        freight: Double = 0.0,
        tax: Double = 0.0,
        freightDiscount: Double = 0.0, //negative
        returnURL: String,
        cancelURL: String
    ): OrderRequest {
        // println("clientId=${this.clientId}")
        // println("secret=${this.secret}")
        // Construct a request object and set desired parameters
        // Here, OrdersCreateRequest() creates a POST request to /v2/checkout/orders
        val request = OrdersCreateRequest()
        request.prefer("return=representation")
        val nSubtotal = round(subtotal,2)
        val nFreight = round(freight,2)
        val nTax = round(tax,2)
        val nFreightDiscount = round(freightDiscount,2) // negative or 0
        val amount =  round(nSubtotal + nFreight + nTax + nFreightDiscount,2)

        val orderRequest = OrderRequest()
        orderRequest.checkoutPaymentIntent("CAPTURE")

        // set applicationContexxt
        val applicationContext = ApplicationContext().brandName("Getac") // .landingPage("BILLING")
            .cancelUrl(cancelURL).returnUrl(returnURL).userAction("CONTINUE")
            .shippingPreference("SET_PROVIDED_ADDRESS")
        orderRequest.applicationContext(applicationContext)
        // set Payer
        orderRequest.payer(Payer().name(Name().givenName(billingAddress.first).surname(billingAddress.last))
            .email(emailAddress)
            // .phoneWithType( PhoneWithType().phoneNumber(Phone().nationalNumber(phone)))
            .addressPortable( AddressPortable().addressLine1(billingAddress.addressLine1)
                .addressLine2(billingAddress.addressLine2)
                .adminArea2(billingAddress.city)
                .adminArea1(billingAddress.state)
                .postalCode(billingAddress.postalCode)
                .countryCode(billingAddress.countryCode)))

        // set Purchase Unit List
        val purchaseUnitRequests: MutableList<PurchaseUnitRequest> = ArrayList()

        val listItems = items.map {
            val newItem = Item()
            newItem.name(it.name)
            newItem.quantity(it.quantity.toString())
            newItem.unitAmount(Money().currencyCode(currency).value(it.amount.toString()))
            newItem
        }
        val purchaseUnitRequest = PurchaseUnitRequest().referenceId(reference)
            .description("RMA Repair $reference") //.customId("CUST-HighFashions").softDescriptor("HighFashions")
            .amountWithBreakdown(
                AmountWithBreakdown().currencyCode(currency).value(amount.toString())
                    .amountBreakdown(
                        AmountBreakdown().itemTotal(Money().currencyCode(currency).value(nSubtotal.toString()))
                            .shipping(Money().currencyCode(currency).value(nFreight.toString()))
                            .handling(Money().currencyCode(currency).value("0.00"))
                            .taxTotal(Money().currencyCode(currency).value(nTax.toString()))
                            .shippingDiscount(Money().currencyCode(currency).value(nFreightDiscount.toString()))
                    )
            )
            .items(listItems)
            .shippingDetail(
                ShippingDetail().name(Name().fullName("""${shippingAddress.first} ${shippingAddress.last}"""))
                    .addressPortable(
                        AddressPortable().addressLine1(shippingAddress.addressLine1)
                            .addressLine2(shippingAddress.addressLine2)
                            .adminArea2(shippingAddress.city)
                            .adminArea1(shippingAddress.state)
                            .postalCode(shippingAddress.postalCode)
                            .countryCode(billingAddress.countryCode)
                    )
            )
        purchaseUnitRequests.add(purchaseUnitRequest)
        orderRequest.purchaseUnits(purchaseUnitRequests)

        return orderRequest
    }
    private fun createRequest(
        reference: String,
        currency: String = DEFAULT_CURRENCY_CODE,
        items: List<PayPalItem>,
        subtotal: Double = 0.0,
        freight: Double = 0.0,
        tax: Double = 0.0,
        freightDiscount: Double = 0.0, //negative
        returnURL: String,
        cancelURL: String
    ): OrderRequest {
        // println("clientId=${this.clientId}")
        // println("secret=${this.secret}")
        // Construct a request object and set desired parameters
        // Here, OrdersCreateRequest() creates a POST request to /v2/checkout/orders
        val request = OrdersCreateRequest()
        request.prefer("return=representation")
        val nSubtotal = round(subtotal,2)
        val nFreight = round(freight,2)
        val nTax = round(tax,2)
        val nFreightDiscount = round(freightDiscount,2) // negative or 0
        val amount =  round(nSubtotal + nFreight + nTax + nFreightDiscount,2)

        val orderRequest = OrderRequest()
        orderRequest.checkoutPaymentIntent("CAPTURE")

        // set applicationContexxt
        val applicationContext = ApplicationContext().brandName("Getac") // .landingPage("BILLING")
            .cancelUrl(cancelURL).returnUrl(returnURL).userAction("CONTINUE")
            .shippingPreference("NO_SHIPPING")
        orderRequest.applicationContext(applicationContext)
        // set Payer
        orderRequest.payer(Payer())

        // set Purchase Unit List
        val purchaseUnitRequests: MutableList<PurchaseUnitRequest> = ArrayList()

        val listItems = items.map {
            val newItem = Item()
            newItem.name(it.name)
            newItem.quantity(it.quantity.toString())
            newItem.unitAmount(Money().currencyCode(currency).value(it.amount.toString()))
            newItem
        }
        val purchaseUnitRequest = PurchaseUnitRequest().referenceId(reference)
            .description("RMA Repair $reference") //.customId("CUST-HighFashions").softDescriptor("HighFashions")
            .amountWithBreakdown(
                AmountWithBreakdown().currencyCode(currency).value(amount.toString())
                    .amountBreakdown(
                        AmountBreakdown().itemTotal(Money().currencyCode(currency).value(nSubtotal.toString()))
                            .shipping(Money().currencyCode(currency).value(nFreight.toString()))
                            .handling(Money().currencyCode(currency).value("0.00"))
                            .taxTotal(Money().currencyCode(currency).value(nTax.toString()))
                            .shippingDiscount(Money().currencyCode(currency).value(nFreightDiscount.toString()))
                    )
            )
            .items(listItems)
            .shippingDetail(ShippingDetail())
        purchaseUnitRequests.add(purchaseUnitRequest)
        orderRequest.purchaseUnits(purchaseUnitRequests)

        return orderRequest
    }

    // calcualte amount by subtotal, freight, tax and freight discount
    private fun calcAmount( subtotal: Double, freight: Double, tax: Double, freightDiscount: Double): Double {
        val nSubtotal = round(subtotal,2)
        val nFreight = round(freight,2)
        val nTax = round(tax,2)
        val nFreightDiscount = round(freightDiscount,2) // negative or 0
        return  round(nSubtotal + nFreight + nTax + nFreightDiscount,2)
    }

    fun callShortcutExpressCheckout(referenceId: String, // RMA ID
        paypalItems: List<PayPalItem>, currencyCodeType: String,  returnURL: String, cancelURL: String,
        billAddress: Address, shipAddress: Address, email: String, phone:String, freight: Double, tax: Double
    ): Map<String, Any>{
        val request = OrdersCreateRequest()
        request.header("prefer", "return=representation")
//        val billAddress = Address(
//            "Andy", "Geske", "AAA Ambulance Service",
//            "102 Rawls Springs Loop Rd,", "",
//            "Hattiesburg", "MS", "39402", "USA", "US"
//        )
//        val shipAddress =  Address(
//            "Ben", "Smith", "AAA Ambulance Service",
//            "102 Rawls Springs Loop Rd,", "",
//            "Hattiesburg", "MS", "39402", "USA", "US"
//        )

        // calcualte subtotal, freight, tax
        val subtotal = round( paypalItems.fold(0.0) { acc: Double, item: PayPalItem ->  acc+ round(item.amount,2)*item.quantity  },2)

        // check amount against transaction limit
        if(this.transactionLimit>0) {
            val amount = calcAmount(subtotal, freight, tax, 0.0)
            if(amount>transactionLimit) {
                return mapOf("message" to "Cannot process payments $amount over transaction limit $transactionLimit")
            }
        }
        val reqBody=if(billAddress.countryCode.isEmpty())
            this.createRequest(
                referenceId,
                currencyCodeType,

                paypalItems,
                subtotal,
                freight,
                tax,
                0.0,
                returnURL,
                cancelURL
            )
        else
            this.createRequest(
                referenceId,
                currencyCodeType,
                phone,
                email,
                billAddress,
                shipAddress,
                paypalItems,
                subtotal,
                freight,
                tax,
                0.0,
                returnURL,
                cancelURL
            )
        request.requestBody(reqBody)
        try {
            val response: HttpResponse<Order> = this.client.execute(request)
            if (response.statusCode() == 201) {

                println("Order with Complete Payload: ")
                println("Status Code: " + response.statusCode())
                println("Status: " + response.result().status())
                val orderId = response.result().id()
                println("Order ID: $orderId")
                // get approve link
                var approveLink = ""
                for (link: LinkDescription in response.result().links()) {
                    if ("approve" == link.rel())
                        approveLink = link.href()
                }
// all the links from response.result().links(), we only use approve link
//        self: https://api.sandbox.paypal.com/v2/checkout/orders/0UW59349M1077554G	Call Type: GET
//        approve: https://www.sandbox.paypal.com/checkoutnow?token=0UW59349M1077554G	Call Type: GET
//        update: https://api.sandbox.paypal.com/v2/checkout/orders/0UW59349M1077554G	Call Type: PATCH
//        capture: https://api.sandbox.paypal.com/v2/checkout/orders/0UW59349M1077554G/capture	Call Type: POST
//                println(response.result())

                return mapOf(
                    "statusCode" to response.statusCode(),
                    "status" to response.result().status(),
                    "order" to response.result(),
                    "approveLink" to approveLink
                )
            }
            else{
                return mapOf(
                    "statusCode" to response.statusCode(),
                    "order" to response.result(),
                    "message" to "PayPal Error:"+response.result()
                )
            }
        }
        catch(ex: IOException ){
            return mapOf("message" to avoidNull(ex.message))
        }
    }

    // capture the order
    fun captureOrder(orderId: String): Map<String, Any> {

        val request = OrdersCaptureRequest(orderId) // "APPROVED-ORDER-ID"

        try {
            // Call API with your client and get a response for your call
            val response: HttpResponse<Order> = this.client.execute(request)

            // If call returns body in response, you can get the de-serialized version by
            // calling result() on the response
            val order = response.result()
            val captureId = order.purchaseUnits()[0].payments().captures()[0].id()
            println("Capture ID: $captureId")

//            order.purchaseUnits()[0].payments().captures()[0].links()
//                .forEach { link -> println(link.rel().toString() + " => " + link.method() + ":" + link.href()) }
//            println(order)
            return mapOf(
                "captureId" to captureId,
                "order" to order
            )
        } catch (ioe: IOException) {
            return if (ioe is HttpException) {
                // Something went wrong server-side
                println(ioe.message)
                val message = JSONObject(ioe.message ?: "{}")
                val prettyMsg = JSONUtil.findItemValue(message, "details.0.description")
                mapOf(
                    "message" to (prettyMsg?:message)
                )
            } else {
                mapOf(
                    "message" to avoidNull(ioe.message)
                )
            }
        } catch(ex: Exception){
            return mapOf(
                "message" to avoidNull(ex.message)
            )
        }

    }


    /**
     * Method to pretty print a response
     *
     * @param jo  JSONObject
     * @param pre prefix (default="")
     * @return String pretty printed JSON
     */
    @Suppress("unused")
    private fun prettyPrint(jo: JSONObject, pre: String): String {
        val keys = jo.keys()
        val pretty = StringBuilder()
        while (keys.hasNext()) {
            val key = keys.next() as String
            pretty.append(java.lang.String.format("%s%s: ", pre, StringUtils.capitalize(key)))
            if (jo[key] is JSONObject) {
                pretty.append(prettyPrint(jo.getJSONObject(key), pre + "\t"))
            } else if (jo[key] is JSONArray) {
                var sno = 1
                val jsonArray = jo.getJSONArray(key)
                for (i in 0 until jsonArray.length()) {
                    val jsonObject = jsonArray.getJSONObject(i)
                    pretty.append(String.format("\n%s\t%d:\n", pre, sno++))
                    pretty.append(prettyPrint(jsonObject, pre + "\t\t"))
                }
            } else {
                pretty.append(String.format("%s\n", jo.getString(key)))
            }
        }
        return pretty.toString()
    }

    /*********************************************************************************
     * RedirectURL: Function to redirect the user to the PayPal site
     * token is the parameter that was returned by PayPal
     * returns a HashMap<String></String>,Object> object containing all the name value pairs of the string.
     */
    fun redirectURL(payPalURL: String, response: HttpServletResponse) {
        //response.sendRedirect( payPalURL );
        response.setStatus(302)
        response.setHeader("Location", payPalURL)
        response.setHeader("Connection", "close")
    }
    companion object {
        //paypal default transaction parament
        const val DEFAULT_CURRENCY_CODE = "USD"
//        const val DEfAULT_VAT = 0.0
    }

    init {
        val cs = ConfigSet()
        if (!ConfigSet.IS_LIVE_SERVER) {
            //sandbox environment
            clientId = cs.getConfig("TEST_PAYPAL_GUSA_API_CLIENTID")
            secret = cs.getConfig("TEST_PAYPAL_GUSA_API_SECRET")
            environment  = PayPalEnvironment.Sandbox(clientId, secret)
        } else {
            //product/live environment
            when (groId) {
                ConfigSet().getConfig("gusa_sys_id") -> {
                    clientId = cs.getConfig("LIVE_PAYPAL_GUSA_API_CLIENTID")
                    secret = cs.getConfig("LIVE_PAYPAL_GUSA_API_SECRET")
                }
                ConfigSet().getConfig("GUK_SYS_ID") -> {
                    clientId = cs.getConfig("LIVE_PAYPAL_GUK_API_CLIENTID")
                    secret = cs.getConfig("LIVE_PAYPAL_GUK_API_SECRET")
                }
                ConfigSet().getConfig("GVS_SYS_ID") -> {
                    clientId = cs.getConfig("LIVE_PAYPAL_GVS_API_CLIENTID")
                    secret = cs.getConfig("LIVE_PAYPAL_GVS_API_SECRET")
                }
            }
            environment  = PayPalEnvironment.Live(clientId, secret)
        }
        if(groId == cs.getConfig("gusa_sys_id"))
            this.transactionLimit = Integer.parseInt(cs.getConfig("GUSA_PAYPAL_TRANSACTION_LIMIT"))
        // Creating a client for the environment
        client = PayPalHttpClient(environment)
    }
}