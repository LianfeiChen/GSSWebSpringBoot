package com.mitac.utils;


import org.apache.commons.lang3.StringUtils;

import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.servlet.http.HttpServletRequest;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.annotation.XmlRootElement;
import java.io.*;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class NumberUtil {
	/**
	 * convert an object to double
	 * if object is null or invalid, it returns 0, else return the double value
	 * @param obj object to be converted
	 * @return double value
	 */
	public static double toDouble(Object obj){
		double ret = 0;
		if (null == obj)
			return 0;
		try
		{
			if(obj instanceof  Number)
				ret = ((Number) obj).doubleValue();
			else ret = Double.parseDouble(obj.toString());
		}
		catch (NumberFormatException ignored)
		{
		}
		return ret;
	}
}

