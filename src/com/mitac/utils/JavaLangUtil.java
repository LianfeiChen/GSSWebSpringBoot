package com.mitac.utils;


import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.servlet.http.HttpServletRequest;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.annotation.XmlRootElement;

import org.apache.commons.lang3.StringUtils;




public class JavaLangUtil
{
	/**
	 * create a generic type array without warning (for List only)
	 * @param obj : first object, will provide class
	 * @param otherObjs : other objects
	 * @return array 
	 */
	@SuppressWarnings("unchecked")
	public static <T> T[] toGenericArray( T obj, Object... otherObjs)
	{
		Class<?> clazz = List.class;
		if(null!=obj)
		{
			clazz = obj.getClass();
		}
		
		T[] aObjs = (T[]) Array.newInstance(clazz, 1+otherObjs.length);
		aObjs[0] = obj;
		for(int iObj=0;iObj<otherObjs.length;iObj++)
		{
			aObjs[iObj+1]= (T) otherObjs[iObj];
		}
		return  aObjs;
	}
	
	/* For JDK 7 or above
	@SafeVarargs 
	public static <T> T[] toGenericArray( T... objs)
	{
		return objs;
	}
	*/
	/**
	 * build a map with key is string, value is object.
	 * Note: objs must have an even number; and the keys are must String type, and not null
	 * Ex: Map<String,Object> params = JavaLangUtil.buildMap("COM_ID", "com0002881","QTY",4);
	 * @param objs: {String, Object} pairs
	 * @return the map if built successfull. else exception is thrown
	 * @throws IllegalArgumentException
	 */
	public static Map<String,Object> buildMap(Object ... objs) throws IllegalArgumentException
	{
		if(objs.length<=0)return null;
		if((objs.length%2)!=0)
			throw new IllegalArgumentException("Not enough paramters!");
		Map<String,Object> params = new HashMap<String,Object>();
		for(int iObj=0;iObj<objs.length;iObj+=2)
		{
			if(! (objs[iObj] instanceof String))
			{
				throw new IllegalArgumentException("key parameter is null or is not String!");
			}
			String key = (String) objs[iObj];
			
			params.put(key, objs[iObj+1]);
		}
		return params;
	}
	/**
	 * build a map with key is string, value is of a generic type.
	 * Note: objs must have an even number; and the keys are must String type, and not null
	 * Ex: Map<String,String> params = JavaLangUtil.buildGenericMap(new String[]{"COM_ID","QTY"}, "com0002881","4");
	 * 
     * @param <T>
     * @param keys : keys
	 * @param values: values
	 * @return the map if built successfull. else exception is thrown
	 * @throws IllegalArgumentException
	 */
	@SafeVarargs
	public static <T> Map<String, T> buildGenericMap(Pair<String,T>... values)
	{
		if (values.length <= 0)
			return null;
		Map<String, T> params = new HashMap<String, T>();
		for (int iObj = 0; iObj < values.length; iObj ++)
		{
			String key = values[iObj].getLeft();
			params.put(key, values[iObj].getRight());
		}
		return params;
	}
	/**
	 *get request schema/protocol + server name+ port , no context 
	 * like http://tpm.getacuk.com:80 or http://tpm.getacuk.com 
	 * @param request
	 * @return schema/protocol + server name+ port
	 */
	public static String getRequestUrl(HttpServletRequest request)
	{
		StringBuffer requestUrl = request.getRequestURL(); 
		int iPtr = requestUrl.lastIndexOf(request.getContextPath()+"/");
		return requestUrl.substring(0, iPtr);
	}
	
	
	//print request info to log
	/**
	 * print XML Object with annotation of @XmlRootElement(name = "xxx" ...)
	 * @param xmlObject : XML Object with annotation of @XmlRootElement(name = "xxx" ...)
	 * @throws IOException
	 * @throws JAXBException
	 * @throws MSSException 
	 */
    public static void printXMLObject(Object xmlObject, OutputStream out) 
    	throws IOException, JAXBException, MSSException
    {
        //print request
        ByteArrayOutputStream arrayOutputStream = convertToXMLStream(xmlObject);
        InputStream inFile = new ByteArrayInputStream(arrayOutputStream.toByteArray());
		//InputStream inFile = null;
		//inFile = inputFile;
		// Buffer to hold chunks of data to being written to the Blob.
		byte[] buffer = new byte[10 * 1024];
		// Read a chunk of data from the sample file input stream, and write the
		// chunk to the Blob column output stream. Repeat till file has been
		// fully read.
		int nread = 0; // Number of bytes read
		while ((nread = inFile.read(buffer)) != -1) // Read from file
		{
			out.write(buffer, 0, nread); // Write to data
		}
		// Close both streams
		inFile.close();            	
    }

    /**
     * convert XML Object by byte array stream
     * @param obj : XML Object with annotation of @XmlRootElement(name = "xxx" ...)
     * @return byte array stream
     * @throws JAXBException
     * @throws IOException
     * @throws MSSException 
     */
    public static ByteArrayOutputStream convertToXMLStream(Object obj) throws JAXBException, IOException, MSSException 
    {
    	//check input obj
    	if(null==obj)
    		throw new MSSException ("Can't convert Null Object to XML!");
    	if(!obj.getClass().isAnnotationPresent(XmlRootElement.class))
    		throw new MSSException ("Invalid XML Object to convert!");
    	
    	//use jaxb to convert xml object
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        JAXBContext jaxbContext = JAXBContext.newInstance(obj.getClass());
        Marshaller jaxbMarshaller = jaxbContext.createMarshaller();

        // output pretty printed
        jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        jaxbMarshaller.marshal(obj, bos);
        return bos;
    }

	/**
	 * convert a string to integer number if converted successfully.
	 * 
	 * @param value : the string value
	 * @return number if converted successfully, else return null
	 */
	public static Integer parseInt(String value)
	{
		if (null == value)
			return null;

		try
		{
			return Integer.parseInt(value);
		}
		catch (NumberFormatException ex)
		{
			return null;
		}
	}
	
	/**
	 * get an integer number as a string if it is an integer number
	 * @param objVal
	 * @return non-null string
	 */
	public static String getIntString(Object objVal){
		
		if(objVal instanceof Number)
			return String.format("%.0f", ((Number)objVal).doubleValue());
		else if(null==objVal)
			return "";
		else 
			return objVal.toString();
	}

	/**
	 * convert a string to a double value if converted successfully
	 * 
	 * @param strValue : string value
	 * @return number if converted successfully, else return null
	 */
	public static Double parseDouble(String strValue)
	{
		Double ret = null;
		if (null == strValue)
			return null;
		try
		{
			ret = Double.valueOf(strValue);
		}
		catch (NumberFormatException ex)
		{
		}
		return ret;
	}
	
	/**
	 * round a double value to certain number of decimal places
	 * @param val
	 * @param decimalPlaces
	 * @return rounded double
	 */
	public static double round(double val, int decimalPlaces)
	{
		double nFactor = Math.pow(10.0, decimalPlaces);
		return Math.round(val*nFactor)/nFactor;
	}

	/**
	 * convert a string to a date with given date format (Ref:SimpleDateFormat)
	 * 
	 * @param strValue : date string value
	 * @param dateFmt : date format
	 * @return date if converted successfuly, else return null
	 */
	public static Date parseDate(String strValue, String dateFmt)
	{
		SimpleDateFormat formatter = new SimpleDateFormat(dateFmt);
		try
		{
			Date date = formatter.parse(strValue);
			return date;
		}
		catch (ParseException e)
		{
			return null;
		}
	}
	
	/**
	 * check if a string contains regex
	 * @param str: string to be checked
	 * @param regExp: regular expression
	 * @return false if str null
	 */
	public static boolean containsRegEx(String str,String regExp, boolean isCaseSensitive){
		if(null==str)
			return false;
		Pattern pattern =isCaseSensitive? Pattern.compile(regExp):Pattern.compile(regExp, Pattern.CASE_INSENSITIVE);
		Matcher matcher = pattern.matcher(str);
		return matcher.find();
	}
	/**
	 * find the nth Occurrence of the regular expression
	 * @param str : the string to search
	 * @param regExp : regular expression
	 * @param nthOccurrence : nth occurrent item 
	 * @param nGroup : group pointer, 0 for the entire match
	 * @param isCaseSensitive
	 * @return the found sub string if found, else null
	 */
	public static String findRegEx(String str, String regExp, int nthOccurrence, int nGroup, boolean isCaseSensitive)
	{
		if(null==str)
			return null;
		Pattern pattern =isCaseSensitive? Pattern.compile(regExp):Pattern.compile(regExp, Pattern.CASE_INSENSITIVE);
		Matcher matcher = pattern.matcher(str);
		int nCounter=1;
		while (matcher.find()) {
			if(nCounter==nthOccurrence)
				return matcher.group(nGroup);
			nCounter++;
            matcher.find();
		}
		return null;
	}
	
	/**
	 * generate a MD5 string
	 * @param input the input string
	 * @return MD5 String if successful. If NoSuchAlgorithmException, return input string
	 */
	public static String getMD5(String input) 
	{
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes());
            BigInteger number = new BigInteger(1, messageDigest);
            String hashtext = number.toString(16);
            // Now we need to zero pad it if you actually want the full 32 chars.
            while (hashtext.length() < 32) {
                hashtext = "0" + hashtext;
            }
            return hashtext;
        }
        catch (NoSuchAlgorithmException e) {
            //throw new RuntimeException(e);
        	return input;
        }
    }
	/**
	 * check if the email address is valid or not
	 * @param email : email address string
	 * @return true if valid, else false
	 * @created on Oct 8, 2018
	 */
	public static boolean isValidEmailAddress(String email) {
		boolean result = true;
		try {
			InternetAddress emailAddr = new InternetAddress(email);
			emailAddr.validate();
		} catch (AddressException ex) {
			result = false;
		}
		return result;
	}

	
	/**
	 * search method by name and arg size
	 * @param clazz : the class
	 * @param methodName : the method name
	 * @param args : argument count
	 * @return method if found, else null
	 * @created on Mar 5, 2019
	 */
	public static Method searchMethod(Class<?> clazz, String methodName, int args)
	{
		Method[] methods = clazz.getMethods();
		// iterate the methods of (get or is)
		for (Method method : methods)
		{
			if (method.getName().equals(methodName) && method.getParameterTypes().length==args) {
				return method;
			}

		}
		return null;
	}
	/**
	 * safely invoke methods. if fail return null;
	 * Ex: dhlRes.getData().get(0).getResponseData().get(0).getNotification().get(0); 
	 * @param root
	 * @param funcList
	 * @param argList
	 * @return
	 * @created on Mar 5, 2019
	 */
	public static Object nullSafeInvoke(Object root, List<String> funcList, List<Object[]> argList) {
		if(null==root||null==funcList||null==argList)
			return null;
		if(funcList.size()!=argList.size())
			return null;
		Object obj = root;
		for(int iPtr=0;iPtr<funcList.size();iPtr++) {
			String funcName= funcList.get(iPtr);
			if(StringUtils.isEmpty(funcName))
				return null;
			Class<?> clazz = obj.getClass();
			//get method
			Method method = searchMethod( clazz, funcName, argList.get(iPtr).length);
			if(null==method)
				return null;
			//invoke method
			try {
				obj=method.invoke(obj, argList.get(iPtr));
			} catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
				return null;
			}
			if(null==obj)
				return null;
		}
		return obj;
	}

	/**
	 * convert parameters from HttpRequest parameter map to sql parameter map
	 * @param srcSql : sql with params
	 * @param sqlParams : sql params values, it will be updated 
	 * @return udpated sql 
	 */
	public static String convertParams(String srcSql, Map<String,Object> sqlParams) {
		//build sql params
		String sql =srcSql;
		
		//replace option string ${\w+} with parameter, if not found, replace with empty
		String regExp = "\\$\\{\\w+\\}";
		Pattern pattern = Pattern.compile(regExp);
		Matcher matcher = pattern.matcher(sql);
		while (matcher.find())
		{
			//get this option string
			String optionStr = matcher.group();
			///check if this param exists in sqlParams.keySet
			String key = optionStr.substring(2, optionStr.length()-1);
			String replacement= NullTranslator.avoidNull(sqlParams.get(key));
			sql=StringUtils.replace(sql, optionStr, replacement);
		}
		
		//revise sql for item "{xxx}" where xxx contains ":"
		//String reg = "\\{[^:\\}]*:[^\\}]*\\}";
		regExp = "\\{[^\\}]*\\}";
		pattern = Pattern.compile(regExp);
		matcher = pattern.matcher(sql);
		while (matcher.find())
		{
			//get this option string
			String optionStr = matcher.group();
			//search :xxx in this option string
			String innerRegExp = "\\:(\\w+)";
			Pattern innerPattern = Pattern.compile(innerRegExp);
			Matcher innerMatcher = innerPattern.matcher(optionStr);
			while(innerMatcher.find())
			{
				String paramItem = innerMatcher.group(1);
				///check if this param exists in sqlParams.keySet
				if(!sqlParams.keySet().contains(paramItem))
				{
					//this option Str should be removed from sql
					sql = StringUtils.remove(sql, optionStr);
					break;//go to next option String
				}
			}
			//all params exists in sqlParams, so just remove { and }
			sql = StringUtils.replace(sql, optionStr, optionStr.substring(1,optionStr.length()-1));
		}
		
        //remove useless sql params by sql
        HashSet<String> paramKeys = new HashSet<>(sqlParams.keySet());
        for(String key: paramKeys) {
        	if(!sql.contains(":"+key))
        		sqlParams.remove(key);
        }
		return sql;
	}
}

