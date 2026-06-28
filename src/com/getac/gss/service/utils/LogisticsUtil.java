package com.getac.gss.service.utils;

import java.util.List;

import org.apache.commons.collections4.CollectionUtils;

import com.dhl.da.elpprocess.TypeData;
import com.dhl.da.elpprocess.TypeElpProcessResponse;
import com.dhl.da.elpprocess.TypeNotification;
import com.dhl.da.elpprocess.TypeResponse;

public class LogisticsUtil
{
	/**
	 * calculate carrier by AWB number
	 * 
	 * @param awb
	 * @return carrier if matched, else null
	 */
	public static String guessCarrier(String awb)
	{
		String[][] aCARRIERS = {
			{ "ups", "^1Z[0-9A-Z]{16}$" },
			{ "ups", "^(H|T|J|K|F|W|M|Q|A)\\d{10}$" },
			{ "amazon", "^1\\d{2}-\\d{7}-\\d{7}:\\d{13}$" },
			{ "fedex", "^\\d{12}$" },
			{ "fedex", "^\\d{15}$" },
			{ "fedex", "^\\d{20}$" },
			{ "usps", "^\\d{20}$" },
			{ "usps", "^02\\d{18}$" },
			{ "fedex", "^02\\d{18}$" },
			{ "fedex", "^DT\\d{12}$" },
			{ "fedex", "^927489\\d{16}$" },
			{ "fedex", "^926129\\d{16}$" },
			{ "upsmi", "^927489\\d{16}$" },
			{ "upsmi", "^926129\\d{16}$" },
			{ "upsmi", "^927489\\d{20}$" },
			{ "fedex", "^96\\d{20}$" },
			{ "usps", "^927489\\d{16}$" },
			{ "usps", "^926129\\d{16}$" },
			{ "fedex", "^7489\\d{16}$" },
			{ "fedex", "^6129\\d{16}$" },
			{ "usps", "^(91|92|93|94|95|96)\\d{20}$" },
			{ "usps", "^\\d{26}$" },
			{ "usps", "^420\\d{27}$" },
			{ "usps", "^420\\d{31}$" },
			{ "dhlgm", "^420\\d{27}$" },
			{ "dhlgm", "^420\\d{31}$" },
			{ "dhlgm", "^94748\\d{17}$" },
			{ "dhlgm", "^93612\\d{17}$" },
			{ "dhlgm", "^GM\\d{16}" },
			{ "usps", "^[A-Z]{2}\\d{9}[A-Z]{2}$" },
			{ "canadapost", "^\\d{16}$" },
			{ "lasership", "^L[A-Z]\\d{8}$" },
			{ "lasership", "^1LS\\d{12}" },
			{ "lasership", "^Q\\d{8}[A-Z]" },
			{ "ontrac", "^(C|D)\\d{14}$" },
			{ "prestige", "^P[A-Z]{1}\\d{8}" },
			{ "a1intl", "^AZ.\\d+" },
			{ "dhl", "^\\d{10}" },
		};
		//start calculate
		for (String[] carrierItem : aCARRIERS)
		{
			String regExp = carrierItem[1];
			if (awb.matches(regExp))
				return carrierItem[0];
		}
		return null;
	}
	
	
	/**
	 * get DHL API Response code
	 * @param response : DHL API Response
	 * @return null if error, else return the code
	 * @created on Mar 7, 2019
	 */
	public static String getDHLResponseCode(TypeElpProcessResponse response) {
		//TypeNotification noti =response.getData().get(0).getResponseData().get(0).getNotification().get(0);
		/*
		List<String> funcs = Arrays.asList("getData","get","getResponseData","get","getNotification","get");
		List<Object[]> args = Arrays.asList(new Object[0], new Integer[] {0},
			new Object[0], new Integer[] {0},
			new Object[0], new Integer[] {0});
		Object notiObj= JavaLangUtil.nullSafeInvoke(response, funcs, args);
		if(null==notiObj || !(notiObj instanceof TypeNotification)) {
			return null;
		}
		*/
		List<TypeResponse> data = response.getData();
		if(CollectionUtils.isEmpty(data))
			return null;
		TypeResponse typeResponse = data.get(0);
		if(null==typeResponse)
			return null;
		List<TypeData> resList = typeResponse.getResponseData();
		if(CollectionUtils.isEmpty(resList))
			return null;
		TypeData typeItem = resList.get(0);
		if(null==typeItem)
			return null;
		List<TypeNotification> notiList = typeItem.getNotification();
		if(CollectionUtils.isEmpty(notiList))
			return null;
		TypeNotification noti= notiList.get(0);
		String responseCode = noti.getCode();
		return responseCode;
	}
}
