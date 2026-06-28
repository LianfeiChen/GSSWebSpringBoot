package com.getac.gss.service.logistics;

import com.mitac.utils.ConfigSet;

/**
 *
 * @author LianFei
 */
public class FedExConstants {

    public final static String FEDEX_URL;//="https://wsbeta.fedex.com:443/web-services/";
    public final static String FEDEX_DEVELOPER_KEY;//="DvyFXnOvU3lZ0uDC--"; 5rgkcHvFVavDOn5p
    public final static String FEDEX_DEVELOPER_PASSWORD;//="4Kmu663w2hewbaC7EkUbTahyV--";vkJSGf8L0kYvotlCIyFyqOxA9
    public final static String FEDEX_ACCOUNT_NUMBER ;//= "510087305--";510087801 
    public final static String FEDEX_METER_NUMBER ;//= "118740414"--; 118751302
    static {
    	//init fedex account
    	ConfigSet cs = new ConfigSet();
    	System.out.println("Is Live Server="+ConfigSet.IS_LIVE_SERVER);
    	if(ConfigSet.IS_LIVE_SERVER)
    	{
    		FEDEX_URL = cs.getConfig("LIVE_FEDEX_URL");
    		FEDEX_DEVELOPER_KEY = cs.getConfig("LIVE_FEDEX_GUSA_DEVELOPER_KEY");
    		FEDEX_DEVELOPER_PASSWORD = cs.getConfig("LIVE_FEDEX_GUSA_DEVELOPER_PASSWORD");
    		FEDEX_ACCOUNT_NUMBER = cs.getConfig("LIVE_FEDEX_GUSA_ACCOUNT_NUMBER");
    		FEDEX_METER_NUMBER = cs.getConfig("LIVE_FEDEX_GUSA_METER_NUMBER");
    	}
    	else
    	{
    		FEDEX_URL = cs.getConfig("TEST_FEDEX_URL");
    		FEDEX_DEVELOPER_KEY = cs.getConfig("TEST_FEDEX_GUSA_DEVELOPER_KEY");
    		FEDEX_DEVELOPER_PASSWORD = cs.getConfig("TEST_FEDEX_GUSA_DEVELOPER_PASSWORD");
    		FEDEX_ACCOUNT_NUMBER = cs.getConfig("TEST_FEDEX_GUSA_ACCOUNT_NUMBER");
    		FEDEX_METER_NUMBER = cs.getConfig("TEST_FEDEX_GUSA_METER_NUMBER");
    	}
    }
    
    //public final static String FEDEX_CUSTOMER_TRANSACTION_ID="Ship_International_basic";
    
    //version
    public final static String FEDEX_SHIP_SERVICE_ID="ship";
    public final static String FEDEX_COUNTRY_SERVICE_ID="cnty";
    public static final String FEDEX_LOCS_SERVICE_ID = "locs";
    
    public final static int FEDEX_VERSION_MAJOR=19;
    public final static int FEDEX_VERSION_MINOR=0;
    public final static int FEDEX_VERSION_INTERMEDIATE=0;
    
    //BOX Size
    public final static int DEFAULT_BOX_LENGTH=20;//INCH
    public final static int DEFAULT_BOX_WIDTH=16;
    public final static int DEFAULT_BOX_HEIGHT=4;
	
}
