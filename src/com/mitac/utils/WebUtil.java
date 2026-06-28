/**
 * Document   : WebUtil.java
 * Description: utilities to process Request etc
 * Created	  : Jan 20, 2016
 * @author    : lianfei.chen
 * 
 */
package com.mitac.utils;


import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.*;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.*;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.AuthCache;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.client.utils.URIUtils;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.auth.BasicScheme;
import org.apache.http.impl.client.BasicAuthCache;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

import com.mitac.mail.DownPage;

/**
 * Class      : WebUtil
 * Description: utilities to process Request etc
 * Created	  : Jan 20, 2016
 * @author    : lianfei.chen
 *
 */
public class WebUtil
{
	/**
     * get url of the context or module
     * @param request
     * @return like "<a href="http://tpm.getacuk.com/MSS">...</a>"
     */
	public static String getModuleUrl(HttpServletRequest request)  
	{
//		return new URL(request.getScheme(), 
//	        request.getServerName(), 
//	        request.getServerPort(), 
//	        request.getContextPath()).toString();
		   return request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() 
		   	+ request.getContextPath();
	}
	/**
     * get string of the root url
     * @param request
     * @return like <a href="http://tpm.getacuk.com">...</a>
     */
	public static String getRootUrl(HttpServletRequest request) 
	{
//		   return request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort();
		String url = "http://127.0.0.1";
		if(8080 == request.getServerPort()) url = url+":8080";
		return  url;
	}
	
	
	//add httpclinet functions
	/**
	 * post http request
	 * @param url : http url
	 * @param bodyItems :post items 
	 * @return
	 * @created on Jan 25, 2019
	 */
	public static int postHttpRequest(String url, Map<String, String> bodyItems ) {
		CloseableHttpClient client = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(url);
        //convert list of Map to list of NameValuePare
        List<NameValuePair> paramList = bodyItems.entrySet().stream()
        	.map(entry->new BasicNameValuePair(entry.getKey(), entry.getValue())).collect(Collectors.toList());
        
        try
        {
        	httpPost.setEntity(new UrlEncodedFormEntity(paramList));
        	CloseableHttpResponse response = client.execute(httpPost);
        	        	
            int statusCode =response.getStatusLine().getStatusCode();
            HttpEntity entity = response.getEntity();
            String ret = EntityUtils.toString(entity);
            
            client.close();
            bodyItems.put("RESULT", ret);
//            System.out.println(ret);
            return statusCode;
        }
		catch (IOException e)
		{
			e.printStackTrace();
			return -1;
		}
        finally
        {
            httpPost.releaseConnection();
        }
	}
	

	/**
	 *   post plain text http request
	 * @param url
	 * @param bodyText : body text
	 * @param contentType : content type
	 * @param result : result holder
	 * @return -1 if exception, else return http code
	 */
	public static int postHttpRequest(String url, String bodyText, String contentType, StringBuilder result) {
		CloseableHttpClient client = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(url);
        
        try
        {
        	//contentType=null==contentType?"application/x-www-form-urlencoded":contentType;
        	ContentType ct = ContentType.create(contentType,Consts.UTF_8);
        	httpPost.setEntity(new StringEntity(bodyText, ct));
        	CloseableHttpResponse response = client.execute(httpPost);
        	        	
            int statusCode =response.getStatusLine().getStatusCode();
            HttpEntity entity = response.getEntity();
            String ret = EntityUtils.toString(entity);
            //System.out.println(ret);
            result.append(ret);
            client.close();
            return statusCode;
        }
		catch (IOException e)
		{
			e.printStackTrace();
			return -1;
		}
        finally
        {
            httpPost.releaseConnection();
            
        }
	}


	/**
	 * post http request
	 * @param url : http url
	 * @param bodyItems : post items and return "RESULT"
	 * @param username : if not null, means UserPassword Authentication
	 * @param password : password of authentication
	 * @return status code
	 * @created on Nov 14, 2020
	 */
	public static int postHttpRequest(String url,  Map<String,String> headerItems,Map<String, String> bodyItems, String username, String password) {
		CloseableHttpClient client = HttpClients.createDefault();
		HttpClientContext localContext=null;
		HttpHost target=null;
		if(null!=username){
			try {
				target= URIUtils.extractHost(new URI(url));
			} catch (URISyntaxException e) {
				//noinspection CallToPrintStackTrace
				e.printStackTrace();
				return -1;
			}
			CredentialsProvider credsProvider = new BasicCredentialsProvider();
			credsProvider.setCredentials(
					new AuthScope(target.getHostName(), target.getPort()) ,//AuthScope.ANY,
					new UsernamePasswordCredentials(username, password));
			AuthCache authCache = new BasicAuthCache();
			authCache.put(target, new BasicScheme());
			localContext = HttpClientContext.create();
			localContext.setAuthCache(authCache);

			client = HttpClients.custom()
					.setDefaultCredentialsProvider(credsProvider)
					.build();
		}
		HttpPost httpPost = new HttpPost(url);
		if(headerItems!=null){
			//set headers
			Header[] headers = headerItems.entrySet().stream().map(entry -> new BasicHeader(entry.getKey(), entry.getValue())).toArray(Header[]::new);
			httpPost.setHeaders(headers);
		}

		//convert list of Map to list of NameValuePare
		List<NameValuePair> paramList = bodyItems.entrySet().stream()
				.map(entry -> new BasicNameValuePair(entry.getKey(), entry.getValue())).collect(Collectors.toList());

		try {
			httpPost.setEntity(new UrlEncodedFormEntity(paramList));

			CloseableHttpResponse response = null!=target?client.execute(target, httpPost, localContext): client.execute(httpPost);

			int statusCode = response.getStatusLine().getStatusCode();
			HttpEntity entity = response.getEntity();
			String ret = EntityUtils.toString(entity);
			response.close();

			client.close();
			bodyItems.put("RESULT", ret);
//            System.out.println(ret);
			return statusCode;
		} catch (IOException e) {
			e.printStackTrace();
			return -1;
		} finally {
			httpPost.releaseConnection();

		}
	}

	public static int postHttpRequest(String url,  Map<String,String> headerItems, String body, String contentType, Map<String, String> result) throws UnsupportedEncodingException {
		CloseableHttpClient client = HttpClients.createDefault();
		HttpPost httpPost = new HttpPost(url);
		if(headerItems!=null){
			//set headers
			Header[] headers = headerItems.entrySet().stream().map(entry -> new BasicHeader(entry.getKey(), entry.getValue())).toArray(Header[]::new);
			httpPost.setHeaders(headers);
		}

		//convert list of Map to list of NameValuePare
		StringEntity requestEntity = new StringEntity(body,contentType, "UTF-8");
		try {
			httpPost.setEntity(requestEntity);

			CloseableHttpResponse response =  client.execute(httpPost);

			int statusCode = response.getStatusLine().getStatusCode();
			HttpEntity entity = response.getEntity();
			String ret = EntityUtils.toString(entity);
			response.close();

			client.close();
			result.put("RESULT", ret);
//            System.out.println(ret);
			return statusCode;
		} catch (IOException e) {
			e.printStackTrace();
			return -1;
		} finally {
			httpPost.releaseConnection();
		}
	}
	/**
	 * send mail via sendMailAction.do
	 * @param mailFuncId : the mail func_id, ex:M6760_PAID_REQUOTE 
	 * @param lang : language, default value is "en"
	 * @param request
	 * @return if exception return null, else return the result json string
	 */
	public static String sendMail(String mailFuncId, String lang, Map<String,Object> params, HttpServletRequest request)  
	{
		String DEFAULT_ENCODE = "UTF-8";
		lang = StringUtils.isEmpty(lang)? "en":lang;
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + mailFuncId 
			+ "&lang="+lang;
		if(null!=params) {
			for(Entry<String, Object> entry: params.entrySet()) {
				try {
					url=url+ "&"+ entry.getKey()+"=" +
					URLEncoder.encode(NullTranslator.avoidNull(entry.getValue()),DEFAULT_ENCODE);
				} catch (UnsupportedEncodingException e) {
				}
			}
		}
		
		String moduleURL = WebUtil.getRootUrl(request);

		// send auto mail to SAM
		DownPage downPage = new DownPage();
		try
		{
			URL oUrl = new URL(moduleURL + url);
			downPage.setUrl(oUrl);
			// send mail by invoking web url
			return downPage.download();
		}
		catch (MalformedURLException e)
		{
			e.printStackTrace();
			return null;
		}
			
	}
}
