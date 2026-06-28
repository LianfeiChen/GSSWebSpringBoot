package com.mitac.utils;


import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Calendar;
import java.util.TimeZone;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import com.mitac.db.DBBean;

import oracle.sql.TIMESTAMPTZ;
import oracle.sql.ZONEIDMAP;

public class DateUtils
{
	/**
	 * get current date of specified time zone
	 * @param timeZone: timezone string, format is: +hh:mm or -hh:mm
	 * @return return Calendar
	 */
	public static java.util.Calendar getCurrentDate(String timeZone)
	{
		TimeZone tz =null;
		if (timeZone == null || timeZone.equals(""))
		{
			timeZone = "0";
		}
		tz = TimeZone.getTimeZone("GMT"+timeZone);//add prefix GMT
		return new GregorianCalendar(tz);
	}
	
	/**
	 * get time zone from db connection
	 * @param db : db connection
	 * @return time zone
	 * @throws SQLException
	 */
	public static String getSessionTimeZone(DBBean db) throws SQLException
	{
		String strSQL = "select TZ_OFFSET (SESSIONTIMEZONE) timezone from dual";
		String timeZone = (String) db.queryColumnOfFirstRecord(strSQL, null, "TIMEZONE");
		return timeZone;
	}
	/**
	 * get current date of specified time zone (which is from DB session)
	 * @param db
	 * @return current date with time zone
	 * @throws SQLException
	 */
	public static java.util.Calendar getCurrentDate(DBBean db) throws SQLException
	{
		String timeZone = getSessionTimeZone(db);
		return getCurrentDate(timeZone);
	}
	/**
	 * convert TIMESTAMPTZ to calendar
	 * @param bytes
	 * @return
	 * @throws SQLException 
	 */
	public static java.util.Calendar convert2Calendar(Connection con,TIMESTAMPTZ ts) throws SQLException
	{
		TimeZone tz = extractTimeZone(ts.getBytes());
		GregorianCalendar cal = new GregorianCalendar(tz);
		Date date = ts.timestampValue(con);
		cal.setTime(date);
		return cal;
	}
	
	/**
	 * convert a string to a date according to the date format
	 * @param strDate : date value in string
	 * @param dateFmt : date format
	 * @return date object if successful, else retur null
	 */
	public static Date string2Date(String strDate, String dateFormat)
	{
		//change date format (convert mm to MM)
		SimpleDateFormat formatter = new SimpleDateFormat(dateFormat.replaceAll("mm", "MM"));
		Date date;
		try
		{
			date = formatter.parse(strDate);
			return date;
		}
		catch (ParseException e)
		{
			return null;
		}
	}
	/**
	 * convert a date to a string using given format
	 * @param date
	 * @param dateFormat
	 * @return
	 */
	public static String formatDate(Date date, String dateFormat)
	{
		if(null==date)
			return "";
		SimpleDateFormat formatter = new SimpleDateFormat(dateFormat.replaceAll("mm", "MM"));
		return formatter.format(date);
	}
	
	/**
	 * Extract TimeZone from TIMESTAMPTZ.
	 * @param bytes : ref TIMESTAMPTZ.getBytes()
	 * @return TimeZone
	 */
    private static TimeZone extractTimeZone(byte[] bytes) {
        String regionName = null;
        if ((bytes[11] & -128) != 0) {
            int regionCode = (bytes[11] & 127) << 6;
            regionCode += ((bytes[12] & 252) >> 2);
            regionName = new String(ZONEIDMAP.getRegion(regionCode));
        } else {
            int hourOffset = bytes[11] - 20;
            int minuteOffset = bytes[12] - 60;
			regionName=String.format("%02d:%02d", Math.abs(hourOffset),minuteOffset);
			regionName = "GMT"+(hourOffset>=0?"+":"-")+regionName;//format: GMT:+HH:MM
        }
        return TimeZone.getTimeZone(regionName);
    }
    
    //convert a calendar to XML Calendar
    public static XMLGregorianCalendar convert2XMLCalendar(Calendar cal)
    {
        //GregorianCalendar gcal = new GregorianCalendar();
        XMLGregorianCalendar msgTime=null;
        try {
            GregorianCalendar gcal=null;
            if(cal instanceof GregorianCalendar)
                gcal = (GregorianCalendar) cal;
            else 
            {
                gcal = new GregorianCalendar();
                gcal.setTime(cal.getTime());
            }
            msgTime = DatatypeFactory.newInstance().newXMLGregorianCalendar(gcal);
        } catch (DatatypeConfigurationException ex) {
            ex.printStackTrace();
        }
        return msgTime;
    }    
}