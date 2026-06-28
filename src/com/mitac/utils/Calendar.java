package com.mitac.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;

/**
 * Title: Calender Description:Getac Ltd.
 * 
 * @author davis.wang
 * @version 1.0
 */

@SuppressWarnings("serial")
public class Calendar extends GregorianCalendar
{

	private static String getDefaultDateFormat(char separator)
	{
		return "dd"+separator+"MM"+separator+"yyyy";
	}
	
	public Calendar()
	{
	}

 

	/**
	 * get current date, format: yyyy(seperator)MM(seperator)dd
	 * @param separator : like -, /
	 * @return date string
	 */
	public static String getCurDate(char separator)
	{
		
		GregorianCalendar cal = new GregorianCalendar();
		SimpleDateFormat date_format = new SimpleDateFormat(getDefaultDateFormat(separator));
		String date = date_format.format(cal.getTime());
		return date;
	}

	/**
	 * supply the zero if int <10
	 */
	public static String supplyZero(int src)
	{
		return src<10?"0"+src:String.valueOf(src);
	}

	/**
	 * get the current year
	 */
	public static String getCurYear()
	{
		GregorianCalendar cal = new GregorianCalendar();
		String year = String.valueOf(cal.get(java.util.Calendar.YEAR));
		return year;
	}

	/**
	 * get the current month, format MM
	 */
	public static String getCurMonth()
	{
		GregorianCalendar cal = new GregorianCalendar();
		int month = cal.get(java.util.Calendar.MONTH);
		return supplyZero(month + 1);
	}

	 

	/**
	 * get the current day, format dd
	 */
	public static String getCurDay()
	{
		GregorianCalendar cal = new GregorianCalendar();
		int day = cal.get(java.util.Calendar.DAY_OF_MONTH);
		return supplyZero(day);
	}

	public static String getCurHour()
	{
		GregorianCalendar cal = new GregorianCalendar();
		int hour = cal.get(java.util.Calendar.HOUR_OF_DAY);
		return supplyZero(hour);
	}

	public static String getCurMinute()
	{
		GregorianCalendar cal = new GregorianCalendar();
		int hour = cal.get(java.util.Calendar.MINUTE);
		return supplyZero(hour);

	}

 
	/**
	 * get date offset current date
	 * @param offset: offset by days
	 * @param separator: format separator
	 * @return yyyy MM dd
	 */
	public static String getOffsetDate(int offset, char separator)
	{
		
		String	dateFormat =getDefaultDateFormat(separator);
		GregorianCalendar cal = new GregorianCalendar();
		cal.add(java.util.Calendar.DATE, offset);
		SimpleDateFormat date_format = new SimpleDateFormat(dateFormat);
		String offsetDate = date_format.format(cal.getTime());
		return offsetDate;
	}
	
	
	//get next business day (excluding Sat and Sun)
	public static String getNextBusinessDay(char separator)
	{
//        java.util.Calendar calendar = java.util.Calendar.getInstance();
//        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
//
//        if (dayOfWeek == Calendar.FRIDAY) {
//            calendar.add(Calendar.DATE, 3);
//        } else if (dayOfWeek == Calendar.SATURDAY) {
//            calendar.add(Calendar.DATE, 2);
//        } else {
//            calendar.add(Calendar.DATE, 1);
//        }
//
//        Date nextBusinessDay = calendar.getTime();
        //convert to string
        String	dateFormat =getDefaultDateFormat(separator);
    	//SimpleDateFormat date_format = new SimpleDateFormat(dateFormat);
		//return date_format.format(nextBusinessDay);
		return getNextBusinessDay(dateFormat);

	}
	
	/**
	 * get next business day with specified date format
	 * @param dateFormat : date format, like dd-MM-yyyy or yyyy-MM-dd
	 * @return next work day string
	 */
	public static String getNextBusinessDay(String dateFormat)
	{
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);

        if (dayOfWeek == Calendar.FRIDAY) {
            calendar.add(Calendar.DATE, 3);
        } else if (dayOfWeek == Calendar.SATURDAY) {
            calendar.add(Calendar.DATE, 2);
        } else {
            calendar.add(Calendar.DATE, 1);
        }

        Date nextBusinessDay = calendar.getTime();
        //convert to string
    	SimpleDateFormat date_format = new SimpleDateFormat(dateFormat);
		return date_format.format(nextBusinessDay);
	}

 

}