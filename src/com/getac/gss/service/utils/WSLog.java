package com.getac.gss.service.utils;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
 
import java.sql.SQLException;
import java.util.Map; 
import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;

/**
 *
 * @author LianFei
 */
public class WSLog {

    /**
     * add web service log
     *
     * @param db : DBBean 
     * @param siteId : site id
     * @param requestString : request body
     * @param responseString : response body
     * @param remoteHost: remote host id
     * @throws SQLException
     */
	
    public void addWSClientLog(DBBean db,   String siteId, String requestString, String responseString, String remoteHost )
    	throws SQLException  
    {
        //get log id
        String logId =  db.getSequence(null, "LOG_ID_SEQ", 0);
        String sql = "Insert into MSS.RMA_WS_LOG  "
            + "   (LOG_ID, REMOTE_IP, SESSION_ID, REQUEST_BODY,RESPONSE_BODY,SITE_ID, LOG_DATE, ws_type)  "
            + " Values  "
            + "   (" + logId + ", :REMOTE_IP, :SESSION_ID, :REQUEST_BODY,:RESPONSE_BODY,:SITE_ID, sysdate,'CLIENT') ";
        Map<String, Object> params = JavaLangUtil.buildMap("REMOTE_IP", remoteHost,
            "SESSION_ID", "",
            "REQUEST_BODY", requestString,
            "RESPONSE_BODY", responseString,
            "SITE_ID", siteId);
        db.executeDMLByNamedParam(sql, params);
    }
     
}
