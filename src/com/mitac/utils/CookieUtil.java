package com.mitac.utils;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class CookieUtil
{
	private final HttpServletResponse response;
	private final HttpServletRequest request;

	public CookieUtil(HttpServletRequest request, HttpServletResponse response)
	{
		this.request=request;
		this.response = response;
	}
	//find the cookie by
	/**
	 * find the cookie by cookie name
	 * @param request
	 * @param cookieName
	 * @return cookie if found, else return null
	 */
	public Cookie getCookie(String cookieName)
	{
		if (request.getCookies() != null)
		{
			for (Cookie cookie : request.getCookies())
			{
//                System.out.println(cookie.getName() +"="+cookie.getValue());
				if (cookie.getName().equals(cookieName))
				{
					return cookie;
				}
			}
		}
		return null;
	}

	/**
	 * update an existed cookie or add new cookie if not existed
	 * @param cookieName
	 * @param newValue
	 */
	public void saveCookie(String cookieName, String newValue)
	{
		Cookie cookie = getCookie( cookieName);
		if (cookie != null) 
		    cookie.setValue(newValue);
		else
			cookie = new Cookie(cookieName,newValue);
		response.addCookie(cookie);
	}
	
	/**
	 * delete an existed cookie
	 * @param cookieName
	 */
	public void deleteCookie(String cookieName)
	{
		Cookie cookie =  getCookie(cookieName);

		if (cookie != null) {
		    cookie.setMaxAge(0);
		    cookie.setValue(null);
		    response.addCookie(cookie);
		}
	}
}
