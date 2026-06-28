package com.ups.service.pickup;

import com.ups.wsdl.xoltws.ship.v1.ShipPortType;
import com.ups.wsdl.xoltws.ship.v1.ShipService;
import com.ups.wsdl.xoltws.ship.v1.ShipmentErrorMessage;
import com.ups.xmlschema.xoltws.common.v1.RequestType;
import com.ups.xmlschema.xoltws.common.v1.TransactionReferenceType;
import com.ups.xmlschema.xoltws.error.v1.Errors;
import com.ups.xmlschema.xoltws.ship.v1.*;
import com.ups.xmlschema.xoltws.upss.v1.UPSSecurity;
import org.apache.commons.lang3.StringUtils;


import java.lang.reflect.Field;
import java.util.List;

import javax.xml.ws.BindingProvider;

/**
 *
 * @author Allen
 */
@SuppressWarnings("unused")
public class UPSCollectService
{

	public String ups_url;
    public String ups_username;
    public String ups_password;
    public String ups_accesskey;
    //shipper
    public String shipperName;
    public String shipperAttentionName;
    public String shipperTel;
    public String shipperNumber;
    public String shipperAddrLine1;
    public String shipperAddrLine2;
    public String shipperCity;
    public String shipperPostalCode;
    public String shipperCountryCode;
    //shipTo
    public String shipToName;
    public String shipToAttentionName;
    public String shipToTel;
    public String shipToAddrLine1;
    public String shipToAddrLine2;
    public String shipToCity;
    public String shipToPostalCode;
    public String shipToCountryCode;
    //shipFrom
    public String shipFromName;
    public String shipFromAttentionName;
    public String shipFromTel;
    public String shipFromAddrLine1;
    public String shipFromAddrLine2;
    public String shipFromCity;
    public String shipFromPostalCode;
    public String shipFromCountryCode;
    //payment Type
    public String paymentType;
    //service
    public String serviceCode;
    public String returnServiceCode;
    //packing
    public String packingCode;
    //weight
    public String weight;
    public String MeasurementCode;
    //reference Number
    public String referenceNumber;
    //Pre Alert
//    public String alertPhoneNumber;
//    public String alertEmailAdress;
    
    public String shipCategory = "Laptop";

//add size definition
	public int shipperNameSize=35;
	public int shipperAttentionNameSize=35;
	public int shipperTelSize=15;
	public int shipperNumberSize=6;
	public int shipperAddrLine1Size=35;
	public int shipperAddrLine2Size=35;
	public int shipperCitySize=30;
	public int shipperPostalCodeSize=9;
	public int shipperCountrySize=2;
	public int shipToNameSize=35;
	public int shipToAttentionNameSize=35;
	public int shipToTelSize=15;
	public int shipToAddrLine1Size=35;
	public int shipToAddrLine2Size=35;
	public int shipToCitySize=30;
	public int shipToPostalCodeSize=9;
	public int shipToCountryCodeSize=2;
	public int shipFromNameSize=35;
	public int shipFromAttentionNameSize=35;
	public int shipFromTelSize=15;
	public int shipFromAddrLine1Size=35;
	public int shipFromAddrLine2Size=35;
	public int shipFromCitySize=30;
	public int shipFromPostalCodeSize=9;
	public int shipFromCountryCodeSize=2;
	public int alertPhoneNumberSize=15;
	public int alertEmailAdressSize=50;
	
    //adjust field string size if it is limited by size
    public void adjustFields() {
    	Field[] fields = this.getClass().getFields();
    	// iterate all the fields of this
    	for(Field field:fields) {
    		if(field.getType()==java.lang.String.class) {
    			// only process string field, now try to find its related size field
    			try {
					Field sizeField = this.getClass().getField(field.getName()+"Size");
					if(null!=sizeField && sizeField.getType().isPrimitive()) {
						// found size field, get its value 
						int fieldSize = sizeField.getInt(this);
						// get the string field value
						String fieldStr = (String) field.get(this);
						//if the string value length > the field size, truncate it
						if(null!=fieldStr && fieldStr.length()>fieldSize) {
							field.set(this, fieldStr.substring(0, fieldSize));
						}
					}
				} catch (NoSuchFieldException | SecurityException | IllegalArgumentException | IllegalAccessException e) {
//					e.printStackTrace();
				}
    		}
    	}
    }
    /**
     * send UPS Shipment Request to UPS Web Service
     * @return the web service response
     */
    public UpsPickupReturnResponse createCollection()
    {
        String statusCode;
        String description;

        //before create collection label, adjust the input field size
        this.adjustFields();
        
        UpsPickupReturnResponse upsReturnResponse = new UpsPickupReturnResponse();
        upsReturnResponse.STATUS ="FAILURE";//init as failed
        try
        {
            ShipService shipService = new ShipService();
            ShipPortType shipPort = shipService.getShipPort();
            BindingProvider bp = (BindingProvider) shipPort;
            bp.getRequestContext().put(
            	BindingProvider.ENDPOINT_ADDRESS_PROPERTY, ups_url);
            ShipmentRequest shipRequest = new ShipmentRequest();

            RequestType requestType = new RequestType();
            TransactionReferenceType transactionReference = new TransactionReferenceType();
            transactionReference.setCustomerContext("JAX-WS GUK Client");
            requestType.setTransactionReference(transactionReference);
            List<String> requestOption = requestType.getRequestOption();
            requestOption.add("nonvalidate");
            shipRequest.setRequest(requestType);

            ShipmentType shpmnt = new ShipmentType();

            /**
             * *******Shipper********************
             */
            ShipperType shipper = new ShipperType();
            shipper.setName(shipperName);
            shipper.setAttentionName(shipperAttentionName);

            ShipPhoneType shipperPhone = new ShipPhoneType();
            shipperPhone.setNumber(shipperTel);
            shipper.setPhone(shipperPhone);

            shipper.setShipperNumber(shipperNumber);

            ShipAddressType shipperAddress = new ShipAddressType();
            List<String> addressLineList = shipperAddress.getAddressLine();
            if (StringUtils.isNotEmpty(shipperAddrLine1))
                addressLineList.add(shipperAddrLine1);
            if (StringUtils.isNotEmpty(shipperAddrLine2))
                addressLineList.add(shipperAddrLine2);

            shipperAddress.setCity(shipperCity);
            shipperAddress.setPostalCode(shipperPostalCode);
            shipperAddress.setCountryCode(shipperCountryCode);
            shipper.setAddress(shipperAddress);


            shpmnt.setShipper(shipper);
            /**
             * ******Shipper*********************
             */
            /**
             * ************ShipTo******************
             */
            ShipToType shipTo = new ShipToType();
            shipTo.setName(shipToName);
            shipTo.setAttentionName(shipToAttentionName);

            ShipPhoneType shipToPhone = new ShipPhoneType();
            shipToPhone.setNumber(shipToTel);
            shipTo.setPhone(shipToPhone);

            ShipToAddressType shipToAddress = new ShipToAddressType();
            List<String> ShipToAddressLineList = shipToAddress.getAddressLine();
            if (StringUtils.isNotEmpty(shipToAddrLine1))
                ShipToAddressLineList.add(shipToAddrLine1);
            if (StringUtils.isNotEmpty(shipToAddrLine2))
                ShipToAddressLineList.add(shipToAddrLine2);
            shipToAddress.setCity(shipToCity);
            shipToAddress.setPostalCode(shipToPostalCode);
            shipToAddress.setCountryCode(shipToCountryCode);
            shipTo.setAddress(shipToAddress);
            shpmnt.setShipTo(shipTo);
            /**
             * ***********ShipTo*********************
             */
            /**
             * ************ShipFrom******************
             */
            ShipFromType shipFrom = new ShipFromType();
            shipFrom.setName(shipFromName);
            shipFrom.setAttentionName(shipFromAttentionName);
            if(null!=shipFromTel && !shipFromTel.isEmpty())
            {
	            ShipPhoneType shipFromPhone = new ShipPhoneType();
	            shipFromPhone.setNumber(shipFromTel);
	            shipFrom.setPhone(shipFromPhone);
            }
            ShipAddressType shipFromAddress = new ShipAddressType();
            List<String> addressLineList_shipFrom = shipFromAddress.getAddressLine();
            if (StringUtils.isNotEmpty(shipFromAddrLine1))
                addressLineList_shipFrom.add(shipFromAddrLine1);
            if (StringUtils.isNotEmpty(shipFromAddrLine2))
                addressLineList_shipFrom.add(shipFromAddrLine2);
            shipFromAddress.setCity(shipFromCity);
            shipFromAddress.setPostalCode(shipFromPostalCode);
            shipFromAddress.setCountryCode(shipFromCountryCode);
            shipFrom.setAddress(shipFromAddress);
            shpmnt.setShipFrom(shipFrom);
            /**
             * ***********ShipFrom*********************
             */
            /**
             * *************Payment Information*****************
             */
            PaymentInfoType payInfo = new PaymentInfoType();
            ShipmentChargeType shpmntCharge = new ShipmentChargeType();
            shpmntCharge.setType(paymentType);//Transportation is required. 
            BillShipperType billShipper = new BillShipperType();
            billShipper.setAccountNumber(shipperNumber);//ISUS01");
            shpmntCharge.setBillShipper(billShipper);
            ShipmentChargeType[] shpmntChargeArray =
            {
                shpmntCharge
            };
            List<ShipmentChargeType> shipmentChargesList = payInfo.getShipmentCharge();
            shipmentChargesList.add(shpmntChargeArray[0]);
            shpmnt.setPaymentInformation(payInfo);
            /**
             * *************Payment Information*****************
             */
            /**
             * ********Service**********************
             */
            ServiceType service = new ServiceType();
            service.setCode(serviceCode); //11 UPS Standard
            shpmnt.setService(service);
            /**
             * ********Service**********************
             */
            /**
             * ******** Return Service**********************
             */
            ReturnServiceType returnService = new ReturnServiceType();
            returnService.setCode(returnServiceCode); //11 UPS Standard
            shpmnt.setReturnService(returnService);
            /**
             * ********Return Service**********************
             */
            /**
             * ******************Package*****************
             */
            PackageType pkg1 = new PackageType();
            PackagingType pkgingType = new PackagingType();
            pkgingType.setCode(packingCode);//Customer Supplied P167
            pkg1.setPackaging(pkgingType);
    
            pkg1.setDescription(shipCategory+" Getac "+referenceNumber);
            PackageType[] pkgArray =
            {
                pkg1
            };
            PackageWeightType packageweight = new PackageWeightType();
            packageweight.setWeight(weight);
            ShipUnitOfMeasurementType shpUnitOfMeas = new ShipUnitOfMeasurementType();
            shpUnitOfMeas.setCode(MeasurementCode);
//            shpUnitOfMeas.setDescription("Kilogram");
            packageweight.setUnitOfMeasurement(shpUnitOfMeas);
            pkg1.setPackageWeight(packageweight);
            List<PackageType> packageList = shpmnt.getPackage();
            packageList.add(pkgArray[0]);

            /**
             * ******************Package*****************
             */
            /**
             * ****************ReferenceNumber**************
             */
            List<ReferenceNumberType> referenceNoList = shpmnt.getReferenceNumber();
            ReferenceNumberType ReferenceNumber = new ReferenceNumberType();
            ReferenceNumber.setValue(referenceNumber);
            referenceNoList.add(ReferenceNumber);
            /**
             * ****************End ReferenceNumber**************
             */
            /**
             * **********Label Specification ********************
             */
            LabelSpecificationType labelSpecType = new LabelSpecificationType();
            LabelImageFormatType labelImageFormat = new LabelImageFormatType();
            labelImageFormat.setCode("GIF");
            labelImageFormat.setDescription("GIF");
            labelSpecType.setLabelImageFormat(labelImageFormat);
            labelSpecType.setHTTPUserAgent("Mozilla/4.5");
            shipRequest.setLabelSpecification(labelSpecType);
            /**
             * ***********Label Specification*********************
             */
            /**
             * ***********Shipment Service Options*********************
             */

            shpmnt.setDescription("Faulty "+shipCategory);	

//            ShipmentType.ShipmentServiceOptions shipServiceOption = new ShipmentType.ShipmentServiceOptions();
//            List<PreAlertNotificationType> perAlertList = shipServiceOption.getPreAlertNotification();
//            PreAlertNotificationType perAlertNoti = new PreAlertNotificationType();
//            LocaleType localeType = new LocaleType();
//            localeType.setLanguage("ENG");
//            localeType.setDialect("GB");
//            perAlertNoti.setLocale(localeType);
//            //text message
//            if (!"".equals(alertPhoneNumber))
//            {
//                PreAlertTextMessageType preAlertTextMessage = new PreAlertTextMessageType();
//                preAlertTextMessage.setPhoneNumber(alertPhoneNumber);
//                perAlertNoti.setTextMessage(preAlertTextMessage);
//            }
//            //Email message
//            if (!"".equals(alertEmailAdress))
//            {
//                PreAlertEMailMessageType preAlertEmail = new PreAlertEMailMessageType();
//                preAlertEmail.setEMailAddress(alertEmailAdress);
//                preAlertEmail.setUndeliverableEMailAddress(alertEmailAdress);
//                perAlertNoti.setEMailMessage(preAlertEmail);
//            }
//
//            perAlertList.add(perAlertNoti);
//            shpmnt.setShipmentServiceOptions(shipServiceOption);
            /**
             * ***********End Shipment Service Options*********************
             */
            shipRequest.setShipment(shpmnt);

            /**
             * ************UPSSE**************************
             */
            UPSSecurity upsSecurity = new UPSSecurity();
            UPSSecurity.UsernameToken usernameToken = new UPSSecurity.UsernameToken();
            usernameToken.setUsername(ups_username);
            usernameToken.setPassword(ups_password);
            upsSecurity.setUsernameToken(usernameToken);
            UPSSecurity.ServiceAccessToken accessToken = new UPSSecurity.ServiceAccessToken();
            accessToken.setAccessLicenseNumber(ups_accesskey);
            upsSecurity.setServiceAccessToken(accessToken);

            /**
             * ************UPSSE*****************************
             */
            //System.out.println(shipRequest);
            upsReturnResponse.shipRequest = shipRequest;//save it before invoke WS
            ShipmentResponse shipResponse = shipPort.processShipment(shipRequest, upsSecurity);

            System.out.println("Transaction Status: "
                + shipResponse.getResponse().getResponseStatus().getDescription());
            System.out.println("Shipment 1Z number: "
                + shipResponse.getShipmentResults().getShipmentIdentificationNumber());

//            statusCode = shipResponse.getResponse().getResponseStatus().getCode();
            description = shipResponse.getResponse().getResponseStatus().getDescription();
            String returnStatus = description.toUpperCase();
            upsReturnResponse.STATUS =returnStatus;
            if ("SUCCESS".equalsIgnoreCase(returnStatus))
            {
                upsReturnResponse.STATUS = "SUCCESS";
                upsReturnResponse.RETURN_VALUE = shipResponse.getShipmentResults()
                    .getShipmentIdentificationNumber();
                upsReturnResponse.shipRequest = shipRequest; //for car log
            }

        }
        catch (Exception e)
        {
            if (e instanceof ShipmentErrorMessage)
            {
                ShipmentErrorMessage err = (ShipmentErrorMessage) e;
                Errors faultMessage = err.getFaultInfo();
                description = faultMessage.getErrorDetail().get(0).getPrimaryErrorCode().getDescription();
                statusCode = faultMessage.getErrorDetail().get(0).getPrimaryErrorCode().getCode();
            }
            else
            {
                statusCode = e.getMessage();
                description = e.toString();
            }
            System.out.println("UPS ERROR: " + statusCode);
            System.out.println("UPS ERROR Description: " + description);
            upsReturnResponse.STATUS =description;
        }
        return upsReturnResponse;
    }
}
