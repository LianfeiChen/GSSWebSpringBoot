package com.mitac.utils;

import java.io.UnsupportedEncodingException;

/**
 * Title: CharsetTranslator Description: Translating String from a Charset into another Charset Copyright: Copyright (c)
 * 2002 Company: MiTAC Research (Shanghai) LTD.
 * 
 * @author jeff.du
 * @version 1.0
 */
public class CharsetTranslator
{

	protected CharsetTranslator()
	{
	}

	/**
	 * translate GBK into Unicode
	 */
	public static String dealCharset2Charset(String str, String newCharset, String oldCharset)
	{
		String tempStr = NullTranslator.convertNullIntoString(str, "");
		try
		{
			if (oldCharset.length() > 2)
			{
				tempStr = new String(tempStr.getBytes(newCharset), oldCharset);
			}
			else
			{
				tempStr = new String(tempStr.getBytes(newCharset));
			}
		}
		catch (UnsupportedEncodingException ex)
		{
		}
		;
		return tempStr;
	}

	/**
	 * translate GBK into Unicode
	 */
	public static String dealGBK2Uni(String str)
	{
		String tempStr = NullTranslator.convertNullIntoString(str, "");
		tempStr = dealCharset2Charset(tempStr, "8859_1", "GBK");
		return tempStr;
	}

	/**
	 * translate UTF-8 into Unicode
	 */
	public static String dealUTF2Uni(String str)
	{
		String tempStr = NullTranslator.convertNullIntoString(str, "");
		tempStr = dealCharset2Charset(tempStr, "8859_1", "UTF-8");
		return tempStr;
	}

	public static String dealUni2UTF(String str)
	{
		String tempStr = NullTranslator.convertNullIntoString(str, "");
		tempStr = dealCharset2Charset(tempStr, "UTF-8", "");
		return tempStr;
	}

	/**
	 * translate Unicode into GBK
	 */
	public static String dealUni2GBK(String str)
	{
		String tempStr = NullTranslator.convertNullIntoString(str, "");
		tempStr = dealCharset2Charset(tempStr, "GBK", "");
		return tempStr;
	}

	public static String dealRequestChange(String str)
	{
		String tempStr = StringTranslator.replaceStringWithString(str, "'", "''");
		tempStr = EncodeHtml(tempStr);
		// return dealGBK2Uni(tempStr);
		return dealUTF2Uni(tempStr);
	}

	public static String dealRequest(String str)
	{
		// return dealGBK2Uni(tempStr);
		return dealUTF2Uni(str);
	}

	public static String dealRequestAll(String str)
	{
		// return dealGBK2Uni(tempStr);
		return dealUTF2Uni(str);
	}

	public static String dealRequestAllChange(String str)
	{
		String tempStr = StringTranslator.replaceStringWithString(str, "'", "''");
		tempStr = EncodeHtml(tempStr);
		// return dealGBK2Uni(tempStr);
		return dealUTF2Uni(tempStr);
	}

	public static String dealResponse(String str)
	{
		String temp = DecodeHtml(str);
		temp = ReturnTranslator.addBreak(temp);
		return dealBlank(temp);
	}

	/**
	 * еΪASCII
	 * 
	 * @author Daniel Chen
	 * @param str
	 * @return
	 */
	public static String signToAscii(String str)
	{
		str = StringTranslator.replaceStringWithString(str, "'", "'||chr(39)||'");
		str = StringTranslator.replaceStringWithString(str, ",", "'||chr(44)||'");
		str = StringTranslator.replaceStringWithString(str, "\"", "'||chr(34)||'");
		str = StringTranslator.replaceStringWithString(str, "+", "'||chr(43)||'");
		str = StringTranslator.replaceStringWithString(str, ";", "'||chr(59)||'");
		// str = StringTranslator.replaceStringWithString(str,"\r\n","'||chr(13)||'");
		str = str.replaceAll("--", "- -");
		str = str.replaceAll("\r\n", "<br>");
		str = str.replaceAll("\n", "<br>");
		return str;
	}

	public static String signToHtml(String str)
	{
		str = StringTranslator.replaceStringWithString(str, "&", "&amp;");
		str = StringTranslator.replaceStringWithString(str, "\"", "&quot;");
		str = StringTranslator.replaceStringWithString(str, "'", "&#39;");
		str = StringTranslator.replaceStringWithString(str, "&amp;lt;", "&lt;");
		str = StringTranslator.replaceStringWithString(str, "<", "&lt;");
		str = StringTranslator.replaceStringWithString(str, "&amp;gt;", "&gt;");
		str = StringTranslator.replaceStringWithString(str, ">", "&gt;");
		str = StringTranslator.replaceStringWithString(str, "&amp;nbsp;", "&nbsp;");
		str = StringTranslator.replaceStringWithString(str, " ", "&nbsp;");
		return str;
	}

	public static String signToHtml2(String str)
	{
		str = str.replaceAll("<br>", "\r\n");
		return str;
	}

	public static String signToAscii2(String str)
	{
		str = str.replaceAll("\r\n", "<br>");
		str = str.replaceAll("\n", "<br>");
		return str;
	}

	/**
	 * public static String EncodeHtml(String str){ str = StringTranslator.replaceStringWithString(str,"&","&amp;"); str
	 * = StringTranslator.replaceStringWithString(str,"&amp;amp;","&amp;"); str =
	 * StringTranslator.replaceStringWithString(str,"&amp;quot;","&quot;"); // str =
	 * StringTranslator.replaceStringWithString(str,"\"","&quot;"); str =
	 * StringTranslator.replaceStringWithString(str,"\"","``"); str =
	 * StringTranslator.replaceStringWithString(str,"'","`"); str =
	 * StringTranslator.replaceStringWithString(str,"&amp;lt;","&lt;"); // str =
	 * StringTranslator.replaceStringWithString(str,"<","&lt;"); str =
	 * StringTranslator.replaceStringWithString(str,"&amp;gt;","&gt;"); // str =
	 * StringTranslator.replaceStringWithString(str,">","&gt;"); str =
	 * StringTranslator.replaceStringWithString(str,"&amp;nbsp;","&nbsp;"); //str =
	 * StringTranslator.replaceStringWithString(str," ","&nbsp;"); return str; }
	 */

	public static String EncodeHtml(String str)
	{
		return signToAscii(str);
	}

	public static String DecodeHtml(String str)
	{
		str = StringTranslator.replaceStringWithString(str, "&amp;", "&");
		str = StringTranslator.replaceStringWithString(str, "&quot;", "\"");
		str = StringTranslator.replaceStringWithString(str, "&lt;", "<");
		str = StringTranslator.replaceStringWithString(str, "&gt;", ">");
		// str = StringTranslator.replaceStringWithString(str,"&nbsp;"," ");
		return str;
	}

	public static String DecodeHtmlJs(String str)
	{
		str = StringTranslator.replaceStringWithString(str, "\"", "\\\"");
		str = StringTranslator.replaceStringWithString(str, "'", "\\'");
		// str = StringTranslator.replaceStringWithString(str,"\"","&quot;");
		// str = StringTranslator.replaceStringWithString(str,"'","&#39;");
		str = str.replaceAll("\n", "");
		str = str.replaceAll("\r\n", "<br>");
		return str;
	}

	public static String dealBlank(String str)
	{
		str = NullTranslator.convertNullIntoString(str, "");
		if (str.compareTo("") == 0)
		{
			return "&nbsp";
		}
		else
		{
			return str;
		}
	}

}
/**
 * 1）servlet2.3 HttpServletRequest.setCharacterEncoding() 在request.getParameter之前設置 2）jsp use <%@ page
 * contentType="text/html;charset = big5" %> 3) servlet use private static final String CONTENT_TYPE =
 * "text/html;charset = big5"; response.setContentType(CONTENT_TYPE); 4) ISO8859-1 ISO-8859-1 8859-1(8bit)ASCII ascii7
 * GBK gb2312 GB2312-80 UTF-8 UTF8 5) Unicode-->Byte, 如果目标代码集不存在对应的代码，则得到的结果�\uFFFD?0x3f 6) Byte-->Unicode,
 * 如果Byte标识的字符在源代码集不存在，则得到的结果�\uFFFD?0xfffd.
 */
