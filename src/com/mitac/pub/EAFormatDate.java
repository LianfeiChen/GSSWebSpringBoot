package com.mitac.pub;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

// Referenced classes of package com.mitac.pub:
//            EAFunc

public class EAFormatDate
{

	public EAFormatDate()
	{
	}

	public static String CalendarToStr(Calendar cal)
	{
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		if(cal != null)
		{
			Date date = cal.getTime();
			return format.format(date);
		} else
		{
			return "";
		}
	}

	public static String DateToStr(Date d)
	{
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		if(d != null)
			return format.format(d);
		else
			return "";
	}

	public static String DateToStr(Date d, String pattern)
	{
		SimpleDateFormat format = new SimpleDateFormat(pattern);
		if(d != null)
			return format.format(d);
		else
			return "";
	}

	public static Calendar starCalOfWeek(Calendar day)
	{
		int temp = day.get(7);
		switch(temp)
		{
		case 1: // '\001'
			return day;

		case 2: // '\002'
			day.add(5, -1);
			return day;

		case 3: // '\003'
			day.add(5, -2);
			return day;

		case 4: // '\004'
			day.add(5, -3);
			return day;

		case 5: // '\005'
			day.add(5, -4);
			return day;

		case 6: // '\006'
			day.add(5, -5);
			return day;

		case 7: // '\007'
			day.add(5, -6);
			return day;
		}
		return day;
	}

	public static Calendar endCalOfWeek(Calendar day)
	{
		int temp = day.get(7);
		switch(temp)
		{
		case 1: // '\001'
			day.add(5, 6);
			return day;

		case 2: // '\002'
			day.add(5, 5);
			return day;

		case 3: // '\003'
			day.add(5, 4);
			return day;

		case 4: // '\004'
			day.add(5, 3);
			return day;

		case 5: // '\005'
			day.add(5, 2);
			return day;

		case 6: // '\006'
			day.add(5, 1);
			return day;

		case 7: // '\007'
			return day;
		}
		return day;
	}

	public static Date StrToDate(String str)
	{
		if(str.length() == 0)
		{
			return null;
		} else
		{
			int start = str.indexOf('-');
			String year = str.substring(0, start);
			start++;
			int start1 = str.indexOf('-', start);
			String month = str.substring(start, start1);
			String day = str.substring(start1 + 1);
			Date date = new Date();
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			cal.set(1, Integer.parseInt(year));
			cal.set(2, Integer.parseInt(month) - 1);
			cal.set(5, Integer.parseInt(day));
//			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			return cal.getTime();
		}
	}

	public static Date StrToEuDate(String str)
	{
		if(str.length() == 0)
		{
			return null;
		} else
		{
			int start = str.indexOf('-');
			String day = str.substring(0, start);
			start++;
			int start1 = str.indexOf('-', start);
			String month = str.substring(start, start1);
			String year = str.substring(start1 + 1);
			Date date = new Date();
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			cal.set(1, Integer.parseInt(year));
			cal.set(2, Integer.parseInt(month) - 1);
			cal.set(5, Integer.parseInt(day));
//			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			return cal.getTime();
		}
	}

	public static Calendar StrToCalendar(String str)
	{
		if(str.length() == 0)
		{
			return null;
		} else
		{
			int start = str.indexOf('-');
//			String year = str.substring(0, start);
			start++;
			int start1 = str.indexOf('-', start);
			String month = str.substring(start, start1);
			String day = str.substring(start1 + 1);
			Date date = new Date();
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			cal.set(2, Integer.parseInt(month) - 1);
			cal.set(5, Integer.parseInt(day));
			return cal;
		}
	}

	public static String dayOfWeek(Calendar day)
	{
		int temp = day.get(7);
		switch(temp)
		{
		case 1: // '\001'
			return "Sun";

		case 2: // '\002'
			return "Mon";

		case 3: // '\003'
			return "Tue";

		case 4: // '\004'
			return "Wed";

		case 5: // '\005'
			return "Thu";

		case 6: // '\006'
			return "Fri";

		case 7: // '\007'
			return "Sat";
		}
		return "";
	}

	public static String dayOfWeek(String inDay)
	{
		Calendar cal = Calendar.getInstance();
		cal.setTime(StrToDate(inDay));
		int temp = cal.get(7);
		switch(temp)
		{
		case 1: // '\001'
			return "Sun";

		case 2: // '\002'
			return "Mon";

		case 3: // '\003'
			return "Tue";

		case 4: // '\004'
			return "Wed";

		case 5: // '\005'
			return "Thu";

		case 6: // '\006'
			return "Fri";

		case 7: // '\007'
			return "Sat";
		}
		return "";
	}

	public static Timestamp StrToTimestamp(String timestampStr, String pattern)
		throws ParseException
	{
		Date date = null;
		SimpleDateFormat format = new SimpleDateFormat(pattern);
		try
		{
			date = format.parse(timestampStr);
		}
		catch(ParseException e)
		{
			throw e;
		}
		return date != null ? new Timestamp(date.getTime()) : null;
	}

	public static String europeToChinaDate(String strEuropeDate)
	{
		StringBuffer sb = new StringBuffer();
		if(strEuropeDate==null)
			return sb.toString();
		if(  strEuropeDate.length() == 10)
		{
			sb.append(strEuropeDate.substring(6));
			sb.append("-");
			sb.append(strEuropeDate.substring(3, 5));
			sb.append("-");
			sb.append(strEuropeDate.substring(0, 2));
			sb.append(" 00:00:00");
		} else
		if(strEuropeDate.length() > 10)
		{
			sb.append(strEuropeDate.substring(6, 10));
			sb.append("-");
			sb.append(strEuropeDate.substring(3, 5));
			sb.append("-");
			sb.append(strEuropeDate.substring(0, 2));
			sb.append(strEuropeDate.substring(10));
		}
		return sb.toString();
	}

	public static String saveDate(String strDate)
	{
		return europeToChinaDate(strDate);
	}

	public static String displayDate(String strDate)
	{
		return chinaToEuropeDate(strDate);
	}

	public static String chinaToEuropeDate(String strChinaDate)
	{
		StringBuffer sb = new StringBuffer();
		if(strChinaDate == null )
			return sb.toString();
		if(strChinaDate.length() == 10)
		{
			sb.append(strChinaDate.substring(8));
			sb.append("-");
			sb.append(strChinaDate.substring(5, 7));
			sb.append("-");
			sb.append(strChinaDate.substring(0, 4));
			sb.append(" 00:00:00");
		} else
		if(strChinaDate.length() > 10)
		{
			sb.append(strChinaDate.substring(8, 10));
			sb.append("-");
			sb.append(strChinaDate.substring(5, 7));
			sb.append("-");
			sb.append(strChinaDate.substring(0, 4));
			sb.append(strChinaDate.substring(10));
		}
		return sb.toString();
	}

	public static String formatDate(String str)
	{
		str = EAFunc.NVL(str, "");
		if(str.length() > 12)
			str = str.substring(0, 10);
		return str;
	}
}
