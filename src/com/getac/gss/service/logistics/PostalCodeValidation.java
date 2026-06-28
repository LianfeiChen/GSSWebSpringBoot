package com.getac.gss.service.logistics;

import com.fedex.ws.cnty.v5.*;
import com.mitac.utils.NullTranslator;

import java.util.List;
import java.util.Map;

import javax.xml.ws.BindingProvider;
 

/**
 * use FedEx CountryService to validate postal code/city/state of USA
 * 
 * @author LianFei
 *
 */
public class PostalCodeValidation
{
	// check if the response is Successful
	public boolean isResponseOk(NotificationSeverityType notificationSeverityType)
	{
		if (notificationSeverityType == null)
		{
			return false;
		}
		if (notificationSeverityType.equals(NotificationSeverityType.WARNING)
			|| notificationSeverityType.equals(NotificationSeverityType.NOTE)
			|| notificationSeverityType.equals(NotificationSeverityType.SUCCESS))
		{
			return true;
		}
		return false;
	}

	private ClientDetail createClientDetail(String accountNumber, String meterNumber)
	{
		ClientDetail clientDetail = new ClientDetail();
		clientDetail.setAccountNumber(accountNumber);
		clientDetail.setMeterNumber(meterNumber);
		return clientDetail;
	}

	private WebAuthenticationDetail createWebAuthenticationDetail(String key, String password)
	{

		WebAuthenticationDetail waDetail = new WebAuthenticationDetail();
		WebAuthenticationCredential waCredential = new WebAuthenticationCredential();
		waCredential.setKey(key);
		waCredential.setPassword(password);
		waDetail.setUserCredential(waCredential);
		return waDetail;
	}

	/**
	 * create shipper/recipient contact and address
	 * 
	 * @param addrMap
	 *            : contact/address map
	 * @param accountNumber
	 * @return address object (party)
	 */
	private Address createAddress(Map<String, Object> addrMap)
	{
		Address address = new Address();
		address.setCity(NullTranslator.avoidNull(addrMap.get("CITY")));
		address.setStateOrProvinceCode(NullTranslator.avoidNull(addrMap.get("STATE")));
		address.setCountryCode(NullTranslator.avoidNull(addrMap.get("AREA_ABBR_NAME")));
		address.setPostalCode(NullTranslator.avoidNull(addrMap.get("POSTCODE")));
		return address;
	}

	/**
	 * 
	 * @param addrMap
	 * @param codeType:
	 *            like CarrierCodeType.FDXE
	 * @return
	 */
	private ValidatePostalRequest buildRequest(Map<String, Object> addrMap, CarrierCodeType codeType)
	{
		// Build a  request  object
		ValidatePostalRequest request = new ValidatePostalRequest(); 

		// set client detail and auth detail
		request.setClientDetail(
			createClientDetail(FedExConstants.FEDEX_ACCOUNT_NUMBER, FedExConstants.FEDEX_METER_NUMBER));
		request.setWebAuthenticationDetail(
			createWebAuthenticationDetail(FedExConstants.FEDEX_DEVELOPER_KEY, FedExConstants.FEDEX_DEVELOPER_PASSWORD));

		// set transction id
		TransactionDetail transactionDetail = new TransactionDetail();
		// The client will get the same value back in the response
		transactionDetail.setCustomerTransactionId("GSS Validate PostCode");
		request.setTransactionDetail(transactionDetail);

		// set version Id
		VersionId versionId = new VersionId("cnty", 5, 0, 0);
		request.setVersion(versionId);

		// set address
		Address address = createAddress(addrMap);
		request.setAddress(address);

		// set carrier code
		request.setCarrierCode(codeType);

		//set check mismatch
		request.setCheckForMismatch(true);
		
		return request;
	}
	
	 /**
     * send  FedEx Postal Code Validation Request to FedEx Web Service
     *
     * @param addrMap
     * @return the web service response
     */
    public ValidatePostalReply validateAddress(  Map<String, Object> addrMap, CarrierCodeType codeType )
    {
		// Initialize the service
		CountryService service= new CountryService();
		CountryPortType port=service.getCountryServicePort();	
        BindingProvider bp = (BindingProvider) port;
        bp.getRequestContext().put(
            BindingProvider.ENDPOINT_ADDRESS_PROPERTY, FedExConstants.FEDEX_URL+FedExConstants.FEDEX_COUNTRY_SERVICE_ID);
        
        ValidatePostalRequest request = buildRequest(  addrMap, codeType );
//        try
//		{
//			com.mitac.utils.JavaLangUtil.printXMLObject(request, System.out);
//		}
//		catch (Exception e)
//		{
//			e.printStackTrace();
//		}
        //process result here
        ValidatePostalReply result = port.validatePostal(request);
 
        printNotifications(result.getNotifications());
        return result;
    }
    
    //print notifications
    private   void printNotifications(List<Notification> notifications) {
		System.out.println("Notifications:");
		if (notifications == null || notifications.isEmpty()) {
			System.out.println("  No notifications returned");
            return;
		}
		for (int noteItem=0; noteItem < notifications.size(); noteItem++){
			Notification note = notifications.get(noteItem);
			System.out.print("  Notification no. " + noteItem + ": ");
			if (note == null) {
				System.out.println("null");
				continue;
			} else {
				System.out.println("");
			}
			NotificationSeverityType nst = note.getSeverity();

			System.out.println("    Severity: " + (nst == null ? "null" : nst.value()));
			System.out.println("    Code: " + note.getCode());
			System.out.println("    Message: " + note.getMessage());
			System.out.println("    Source: " + note.getSource());
		}
	}    
}
