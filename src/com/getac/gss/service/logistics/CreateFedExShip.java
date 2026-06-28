package com.getac.gss.service.logistics;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import com.fedex.ws.ship.v19.*;
import com.mitac.db.DBBean;
import com.mitac.utils.DateUtils;
import com.mitac.utils.NullTranslator;

import MSS.Query.UploadUtilBean;

 
import java.io.IOException; 
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.SQLException; 
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
 
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.ws.BindingProvider;
import org.apache.commons.lang3.StringUtils;
/**
 *
 * @author LianFei
 */
public class CreateFedExShip {

	private DBBean db=null;
	private String empSysId=null;
	private String trackingNumber=null; 
	private int fileId=0;
	public CreateFedExShip(DBBean db, String empSysId)
	{
		this.db= db;
		this.empSysId = empSysId;
	}
	/**
	 * check if the FEDEX response is successful.
	 * @param notificationSeverityType
	 * @return
	 */
    public  boolean isResponseOk(NotificationSeverityType notificationSeverityType) {
        if (notificationSeverityType == null) {
            return false;
        }
        return notificationSeverityType.equals(NotificationSeverityType.WARNING)
                || notificationSeverityType.equals(NotificationSeverityType.NOTE)
                || notificationSeverityType.equals(NotificationSeverityType.SUCCESS);
    }    
    
    /**
     * create shipper/recipient contact and address
     * @param addrContactMap : contact/address map 
     * @param accountNumber
     * @return address object (party)
     */
    private Party createShipParty(Map<String, Object> addrContactMap, String accountNumber) {
        Party shipper = new Party();
        shipper.setAccountNumber(accountNumber);
        Contact contact = new Contact();
        contact.setCompanyName(NullTranslator.avoidNull(addrContactMap.get("COMPANY_NAME")));
        String personName = NullTranslator.avoidNull(addrContactMap.get("CONTACT_FIRNAME"));
        if (StringUtils.isNotBlank(NullTranslator.avoidNull(addrContactMap.get("CONTACT_SURNAME")))) {
            personName += " " + NullTranslator.avoidNull(addrContactMap.get("CONTACT_SURNAME"));
        }
        contact.setPersonName(personName);
        contact.setPhoneNumber(NullTranslator.avoidNull(addrContactMap.get("TELEPHONE")));
        contact.setEMailAddress(NullTranslator.avoidNull(addrContactMap.get("E_MAIL")));
        shipper.setContact(contact);

        Address address = new Address();
        List<String> streetLines = address.getStreetLines();
        streetLines.add(NullTranslator.avoidNull(addrContactMap.get("ADDRL1")));
        if (StringUtils.isNotBlank(NullTranslator.avoidNull(addrContactMap.get("ADDRL2")))) {
            streetLines.add(NullTranslator.avoidNull(addrContactMap.get("ADDRL2")));
        }
        address.setCity(NullTranslator.avoidNull(addrContactMap.get("CITY")));
        address.setStateOrProvinceCode(NullTranslator.avoidNull(addrContactMap.get("STATE")));
        address.setCountryCode(NullTranslator.avoidNull(addrContactMap.get("AREA_ABBR_NAME")));
        address.setPostalCode(NullTranslator.avoidNull(addrContactMap.get("POSTCODE")));
        shipper.setAddress(address);

        return shipper;
    }

   

    //save a label to DB table UPLOAD_FILE, with trackingNumber as REF
    private  void saveLabelToDB(ShippingDocument shippingDocument, String trackingNumber)
    	throws SQLException, IOException  
    {
        List<ShippingDocumentPart> sdparts = shippingDocument.getParts();
        final String CONTENT_TYPE="application/pdf";
        for (int a = 0; a < sdparts.size(); a++) {
            ShippingDocumentPart sdpart = sdparts.get(a);
            String shippingDocumentType = shippingDocument.getType().value();
            String labelFileName =   shippingDocumentType + "." + trackingNumber + "_" + a + ".pdf";
            fileId=UploadUtilBean.uploadFile(db, trackingNumber, empSysId, sdpart.getImage(), 
            	CONTENT_TYPE, labelFileName);
        }
    }

    /**
     * write reply to DB
     * @param reply
     * @param empSysId
     * @param db
     * @throws SQLException
     * @throws IOException
     */
    private  void writeServiceOutput(ProcessShipmentReply reply) 
    {
        CompletedShipmentDetail csd = reply.getCompletedShipmentDetail();
        List<CompletedPackageDetail> cpd = csd.getCompletedPackageDetails();
        if (null != cpd && !cpd.isEmpty()) {
        	trackingNumber = cpd.get(0).getTrackingIds().get(0).getTrackingNumber();
            try
			{
				saveLabelToDB(cpd.get(0).getLabel(), trackingNumber);
			}
			catch (Exception e)
			{
				e.printStackTrace();
			}
        }
    }

    /**
     * print notification for debug
     * @param notifications
     */
    private  void printNotifications(List<Notification> notifications) {
        System.out.println("Notifications:");
        if (notifications == null || notifications.isEmpty()) {
            System.out.println("  No notifications returned");
            return;
        }
        for (int i = 0; i < notifications.size(); i++) {
            Notification n = notifications.get(i);
            System.out.print("  Notification no. " + i + ": ");
            if (n == null) {
                System.out.println("null");
                continue;
            } else {
                System.out.println("");
            }
            NotificationSeverityType nst = n.getSeverity();

            System.out.println("    Severity: " + (nst == null ? "null" : nst.value()));
            System.out.println("    Code: " + n.getCode());
            System.out.println("    Message: " + n.getMessage());
            System.out.println("    Source: " + n.getSource());
        }
    }
    
    /**
     * prepare ClientDetail
     * @param accountNumber
     * @param meterNumber
     * @return
     */
    private   ClientDetail createClientDetail(String accountNumber, String meterNumber) {
        ClientDetail clientDetail = new ClientDetail();
        clientDetail.setAccountNumber(accountNumber);
        clientDetail.setMeterNumber(meterNumber);
        return clientDetail;
    }

    /**
     * prepare WebAuthenticationDetail
     * @param key
     * @param password
     * @return
     */
    private   WebAuthenticationDetail createWebAuthenticationDetail(String key , String password) {
 

        WebAuthenticationDetail waDetail = new WebAuthenticationDetail();
        WebAuthenticationCredential waCredential = new WebAuthenticationCredential();
        waCredential.setKey(key);
        waCredential.setPassword(password);
        waDetail.setUserCredential(waCredential);
        return waDetail;
    }
    
    /**
     * prepare shipping charges
     * @param payorAccountNumber
     * @return
     */
    private  Payment addShippingChargesPayment(String payorAccountNumber) {
        Payment payment = new Payment(); // Payment information
        payment.setPaymentType(PaymentType.SENDER);
        Payor payor = new Payor();
        Party responsibleParty = new Party();
        responsibleParty.setAccountNumber(payorAccountNumber);
        Address responsiblePartyAddress = new Address();
        responsiblePartyAddress.setCountryCode("US");
        responsibleParty.setAddress(responsiblePartyAddress);
        responsibleParty.setContact(new Contact());
        payor.setResponsibleParty(responsibleParty);
        payment.setPayor(payor);
        return payment;
    }
    /**
     * add Label Specification
     * @return
     */
    private   LabelSpecification addLabelSpecification() {
        LabelSpecification labelSpecification = new LabelSpecification(); // Label specification	    
        labelSpecification.setImageType(ShippingDocumentImageType.PDF);// Image types PDF, PNG, DPL, ...	
        labelSpecification.setLabelFormatType(LabelFormatType.COMMON_2_D); //LABEL_DATA_ONLY, COMMON2D
        //labelSpecification.setLabelStockType(LabelStockType.value2); // STOCK_4X6.75_LEADING_DOC_TAB	    
        //labelSpecification.setLabelPrintingOrientation(LabelPrintingOrientationType.TOP_EDGE_OF_TEXT_FIRST);
        return labelSpecification;
    }
    
    /**
     * add Package Line
     * @param rmaNo
     * @param nWeight
     * @return
     */
    private   RequestedPackageLineItem addRequestedPackageLineItem(String rmaNo,double nWeight) {
        RequestedPackageLineItem requestedPackageLineItem = new RequestedPackageLineItem();
        requestedPackageLineItem.setSequenceNumber(BigInteger.ONE);
        //requestedPackageLineItem.setGroupPackageCount( BigInteger.ONE);
        //add weight
        Weight weight = new Weight();
        weight.setUnits(WeightUnits.LB);
        weight.setValue(new BigDecimal(nWeight));
        requestedPackageLineItem.setWeight(weight);
        requestedPackageLineItem.setPhysicalPackaging(PhysicalPackagingType.BOX);
        requestedPackageLineItem.setItemDescription("LAPTOP");
        
        //add dimension
        Dimensions dimensions = new Dimensions();
        dimensions.setLength( BigInteger.valueOf(FedExConstants.DEFAULT_BOX_LENGTH ));
        dimensions.setWidth( BigInteger.valueOf(FedExConstants.DEFAULT_BOX_WIDTH ));
        dimensions.setHeight( BigInteger.valueOf(FedExConstants.DEFAULT_BOX_HEIGHT ));
        dimensions.setUnits( LinearUnits.IN);        
        requestedPackageLineItem.setDimensions(dimensions);

        List<CustomerReference> customerRefs = requestedPackageLineItem.getCustomerReferences();
        CustomerReference ref = new CustomerReference();
        ref.setCustomerReferenceType(CustomerReferenceType.CUSTOMER_REFERENCE);
        ref.setValue(rmaNo);
        customerRefs.add(ref);
        
        return requestedPackageLineItem;
    }
 
    /**
     * build shipment request by shiper/recipient
     * @param rmaNo
     * @param serviceType
     * @param nWeight
     * @param shipperAddrMap
     * @param recipientAddrMap
     * @return
     */
    private ProcessShipmentRequest buildRequest(String rmaNo, ServiceType serviceType,double nWeight, 
    	Map<String, Object> shipperAddrMap, Map<String, Object> recipientAddrMap) 
    {
        ProcessShipmentRequest request = new ProcessShipmentRequest(); // Build a request object

        request.setClientDetail(createClientDetail(FedExConstants.FEDEX_ACCOUNT_NUMBER, FedExConstants.FEDEX_METER_NUMBER));
        request.setWebAuthenticationDetail(createWebAuthenticationDetail(FedExConstants.FEDEX_DEVELOPER_KEY, FedExConstants.FEDEX_DEVELOPER_PASSWORD));
        // set transction id
        TransactionDetail transactionDetail = new TransactionDetail();
        transactionDetail.setCustomerTransactionId("RMA NO "+rmaNo); // The client will get the same value back in the response
        request.setTransactionDetail(transactionDetail);

        //set version Id
        VersionId versionId = new VersionId("ship", 19, 0, 0);
        request.setVersion(versionId);
        
        //
        RequestedShipment requestedShipment = new RequestedShipment();
        GregorianCalendar calCur = new GregorianCalendar();
        XMLGregorianCalendar msgTime =DateUtils.convert2XMLCalendar(calCur);
        requestedShipment.setShipTimestamp(msgTime); // Ship date and time
        requestedShipment.setDropoffType(DropoffType.REGULAR_PICKUP); // Dropoff Types are BUSINESS_SERVICE_CENTER, DROP_BOX, REGULAR_PICKUP, REQUEST_COURIER, STATION
        requestedShipment.setServiceType(serviceType); // Service types are STANDARD_OVERNIGHT, PRIORITY_OVERNIGHT, FEDEX_GROUND ...
        requestedShipment.setPackagingType(PackagingType.YOUR_PACKAGING); // Packaging type FEDEX_BOX, FEDEX_PAK, FEDEX_TUBE, YOUR_PACKAGING, ...
        
        //create shipper (ship from)
        Party shipper = createShipParty(shipperAddrMap, FedExConstants.FEDEX_ACCOUNT_NUMBER);
        requestedShipment.setShipper(shipper);
        //create recipient (ship to)
        Party recipient = createShipParty(recipientAddrMap, FedExConstants.FEDEX_ACCOUNT_NUMBER);
        requestedShipment.setRecipient(recipient);
        //set ship charges
        requestedShipment.setShippingChargesPayment(addShippingChargesPayment(FedExConstants.FEDEX_ACCOUNT_NUMBER));
        //Example Shipment special service (Express COD).
        //requestedShipment.setSpecialServicesRequested(addShipmentSpecialServicesRequested());
        requestedShipment.setLabelSpecification(addLabelSpecification());
        //
        requestedShipment.setPackageCount( BigInteger.ONE);
        List<RequestedPackageLineItem> packageItems = requestedShipment.getRequestedPackageLineItems();
        packageItems.add(addRequestedPackageLineItem(rmaNo,nWeight));
        //
        request.setRequestedShipment(requestedShipment);
        //
        return request;
    }
    /**
     * send FedEx Shipment Request to FedEx Web Service
     *
     * @param serviceType
     * @param nWeight : weight of the device. unit is LB (Pounds)
     * @param refNo : RMA No
     * @param shipperAddrMap
     * @param recipientAddrMap
     * @return the web service response
     */
     
    public ProcessShipmentReply createShipment(ServiceType serviceType, double nWeight, String refNo,
            Map<String, Object> shipperAddrMap, Map<String, Object> recipientAddrMap)
    {
        ShipService shipService = new ShipService();
        ShipPortType shipPort = shipService.getShipServicePort();
        BindingProvider bp = (BindingProvider) shipPort;
        bp.getRequestContext().put(
                BindingProvider.ENDPOINT_ADDRESS_PROPERTY, FedExConstants.FEDEX_URL+FedExConstants.FEDEX_SHIP_SERVICE_ID);
        ProcessShipmentRequest shipRequest = buildRequest(refNo, serviceType, nWeight, shipperAddrMap, recipientAddrMap);
        //start to processhipment
        //process result here
        ProcessShipmentReply result = shipPort.processShipment(shipRequest);
        System.out.println("Result = " + result);

        if ( isResponseOk(result.getHighestSeverity())) {
            writeServiceOutput(result);
        }
        printNotifications(result.getNotifications());
        return result;
    }
	public String getTrackingNumber()
	{
		return trackingNumber;
	}
	public int getFileId()
	{
		return fileId;
	}
 
}
