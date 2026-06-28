package com.mitac.utils;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;


import java.util.Base64;

public class HTTPAgent
{

	private static final String USER_AGENT = "Mozilla/5.0";


//	private static final String POST_URL = "http://localhost:9090/SpringMVCExample/home";

//	private static final String POST_PARAMS = "userName=Pankaj";

 
	/**
	 * send get of http
	 * @param url : url to get
	 * @return response string if successful, else null
	 * @throws IOException
	 */
	public  String sendGET(String url) throws IOException
	{
		URL obj = new URL(url);
		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
		con.setRequestMethod("GET");
		con.setRequestProperty("User-Agent", USER_AGENT);
		int responseCode = con.getResponseCode();
		System.out.println("GET Response Code :: " + responseCode);
		if (responseCode == HttpURLConnection.HTTP_OK)
		{ // success
			BufferedReader in = new BufferedReader(new InputStreamReader(
				con.getInputStream()));
			String inputLine;
			StringBuffer response = new StringBuffer();

			while ((inputLine = in.readLine()) != null)
			{
				response.append(inputLine);
			}
			in.close();

			// print result
			System.out.println(response.toString());
			return response.toString();
		}
		else
		{
			System.out.println("GET request not worked");
			System.out.println("Error:"+con.getResponseMessage());
			return null;
		}

	}

	/**
	 * send post 
	 * @param url
	 * @param postParam
	 * @return
	 * @throws IOException
	 */
	public   String sendPOST(String url, String postParam, String username, String password, String contentType) throws IOException
	{
		System.out.println("post: "+postParam);
		URL obj = new URL(url);
		HttpURLConnection con = (HttpURLConnection) obj.openConnection();
		if(null!=username){
			String userpass = username + ":" + password;
			String basicAuth = "Basic " + new String(  Base64.getEncoder().encode(userpass.getBytes()));
			con.setRequestProperty ("Authorization", basicAuth);
		}
//		if (con instanceof HttpsURLConnection) {
//		    HttpsURLConnection secured = (HttpsURLConnection) con;
//		    
//		    String cipher = secured.getCipherSuite();
//		}
		con.setRequestMethod("POST");
		con.setRequestProperty("User-Agent", USER_AGENT);
	    con.setRequestProperty("Content-Type",contentType);
	    con.setRequestProperty("Accept", "application/json");

		// For POST only - START
		con.setDoOutput(true);
		OutputStream os = con.getOutputStream();
		os.write(postParam.getBytes());
		os.flush();
		os.close();
		// For POST only - END

		int responseCode = con.getResponseCode();

		if (responseCode == HttpURLConnection.HTTP_OK || responseCode==HttpURLConnection.HTTP_CREATED)
		{ //success
			BufferedReader in = new BufferedReader(new InputStreamReader(
				con.getInputStream()));
			String inputLine;
			StringBuffer response = new StringBuffer();

			while ((inputLine = in.readLine()) != null)
			{
				response.append(inputLine);
			}
			in.close();

			// print result
			System.out.println(response);
			return response.toString();
		}
		else
		{
			System.out.println("POST Response Code :: " + responseCode);
			System.out.println("Error:"+con.getResponseMessage());
			return null;
		}
	}
}
