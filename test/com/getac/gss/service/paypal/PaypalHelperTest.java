package com.getac.gss.service.paypal;

import org.junit.Test;

import java.util.Map;


public class PaypalHelperTest {

    @Test
    public void getExpressCheckoutDetails() {
        String groId="com0002884";
        PaypalHelper paypal = new PaypalHelper(groId);
        String token = "EC-9AM73620DP517482B";
        String payerId = "GNGU85V96BCJS";
        Map<String, Object> nvp = paypal.GetExpressCheckoutDetails(token);
        System.out.println(nvp);
        String paymentAmount=(String)nvp.get("AMT");
        String currencyCodeType=(String)nvp.get("CURRENCYCODE");

        String serverName="rma.getac.com";
        Map<String, Object> nvp2 = paypal.ConfirmPayment( paymentAmount,
                token, currencyCodeType,   PaypalHelper.PAYMENT_TYPE,  payerId,   serverName);
        System.out.println(nvp2);
    }
}