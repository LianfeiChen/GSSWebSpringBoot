package com.dhl.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.xml.bind.JAXBException;
import javax.xml.ws.BindingProvider;

import com.dhl.da.elpprocess.TypeAddress;
import com.dhl.da.elpprocess.TypeCommand;
import com.dhl.da.elpprocess.TypeCustomsHandling;
import com.dhl.da.elpprocess.TypeCustomsItem;
import com.dhl.da.elpprocess.TypeData;
import com.dhl.da.elpprocess.TypeElpProcess;
import com.dhl.da.elpprocess.TypeElpProcessResponse;
import com.dhl.da.elpprocess.TypeOrderDetails;
import com.dhl.da.elpprocess.TypePiece;
import com.dhl.da.elpprocess.TypeSecurity;
import com.dhl.da.elpprocess.TypeShipmentDetails;
import com.dhl.prg_dc.czcholsint080.eudcgframework.bookingelp.services.bookingelpprovider.BookingElpSrvcProvider;
import com.dhl.prg_dc.czcholsint080.eudcgframework.bookingelp.services.bookingelpprovider.BookingElpSrvcProvider_Service;
import com.getac.gss.service.utils.LogisticsUtil;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.StringTranslator;


/**
 * DHL ELP Service
 * 
 * @author Lianfei
 */
public class DHLELPService
{
	//get parameters
	final static int PICKUP_WITH_PACKING = 3;
	final static int PICKUP_WITHOUT_PACKING = 4;
	final static int LEG_COLLECTION = 1;
	final static int LEG_RETURN = 2;
	//box size (cm)
	final static String DIMENSION_UOM="CM";
	final static int DEFAULT_BOX_WIDTH=36;
	final static int DEFAULT_BOX_LENGTH=50;
	final static int DEFAULT_BOX_HEIGHT=12;
	//unit weight (kg)
	final static String WEIGHT_UOM="KG";
	final static int DEFAULT_BOX_WEIGHT=5;
	
	//DHL Product code
	final static String WWW_DHL_PRODUCT_CODE="P";//DHL Express Worldwide dutiable	
	final static String EU_DHL_PRODUCT_CODE="U";//EXPRESS WORLDWIDE within EU
	final static String DOMESTIC_DHL_PRODUCT_CODE="N";//domestic express
	
	//DHL ELP Command
	final static String DHL_ELP_CREATE_COMMAND="CREATE";
	final static String DHL_ELP_REBOOK_COMMAND="REBOOK";
	final private static  Integer DEFAULT_CASE_ID = 0;
	
	final static String DEFAULT_DELIVERY_TERM="DAP";
	final static String LAPTOP_COMMODITY_CODE="8471 3000 00";
	final static int DEFAULT_LAPTOP_VALUE=1000;
	final static String DEFAULT_CURRENCY="EUR";
	final static String COO_CODE="CN";//country of origin
		
	/**
	 * create collection request via DHL ELP Service
	 * @param tpmId : repair center com_id
	 * @param rmaNo : RMA No
	 * @param pickupDate : pick up date, format: yyyy-mm-dd
	 * @param weight: weight of the unit by kg (it shouldn't be null)
	 * @param pickupAddressInfo: data from sql query of Pickup address of the RMA
	 * @return TypeElpProcessResponse
	 * @throws SQLException
	 * @throws IOException
	 * @throws JAXBException
	 * @throws MSSException 
	 */
	public TypeElpProcessResponse createCollection(String tpmId, String tpmCountry, String rmaNo, String pickupDate, String weight,
		Map<String,Object> pickupAddressInfo )
		throws   IOException, JAXBException, MSSException
	{
		//get parameters from config
		ConfigSet config = new ConfigSet();
		String dhlELPUrl;
		if(ConfigSet.IS_LIVE_SERVER)
			dhlELPUrl=config.getConfig(tpmId+"_LIVE_DHL_ELP_URL");
		else
			dhlELPUrl=config.getConfig(tpmId+"_TEST_DHL_ELP_URL");
		String dhlELPUsername = config.getConfig(tpmId+"_DHL_ELP_USERNAME");
		String dhlELPPassword = config.getConfig(tpmId+"_DHL_ELP_PASSWORD");
		String dhlELPProgramId=config.getConfig(tpmId+"_DHL_ELP_PROGRAMID");
		String dhlELPRepairCenterId=config.getConfig(tpmId+"_DHL_ELP_REPAIR_CENTER_ID");
		//check config
		if(null==dhlELPUsername)
			throw new MSSException("DHL ELP Service is NOT setup yet!");
		
		//create ship service and set security in web service
		BookingElpSrvcProvider_Service shipService = new BookingElpSrvcProvider_Service();
		BookingElpSrvcProvider provider = shipService.getBookingElpSrvcProvider();
		BindingProvider bp = (BindingProvider) provider;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, dhlELPUrl);
		bp.getRequestContext().put(BindingProvider.USERNAME_PROPERTY, dhlELPUsername);
		bp.getRequestContext().put(BindingProvider.PASSWORD_PROPERTY, dhlELPPassword);

		//get TPM Country and calc dhl product code
		String dhlProductCode = EU_DHL_PRODUCT_CODE;// EXPRESS WORLDWIDE within EU
		if (tpmCountry.equalsIgnoreCase((String) pickupAddressInfo.get("COUNTRY")))
		{
			dhlProductCode = DOMESTIC_DHL_PRODUCT_CODE;// domestic express
		}
		else if( "UK".equals(tpmCountry) || "UK".equals(pickupAddressInfo.get("COUNTRY")) ) {
			//tpm or customer address is in UK
			dhlProductCode = WWW_DHL_PRODUCT_CODE;//DHL Express Worldwide dutiable
		}
		// create elpProcess
		TypeElpProcess elpProcess = new TypeElpProcess();
		// set security name
		TypeSecurity securityVal = new TypeSecurity();
		securityVal.setUser(dhlELPUsername);
		elpProcess.setSecurity(securityVal);

		// set command
		TypeCommand cmdType = new TypeCommand();
		cmdType.setName(DHL_ELP_CREATE_COMMAND);
		cmdType.setDirectRelease("N");
		cmdType.setNextBusinessDay("Y");
		elpProcess.setCommand(cmdType);

		// set data
		List<TypeData> data = elpProcess.getData();
		TypeData typeData = new TypeData();
		data.add(typeData);

		// order detail OrderDetails
		TypeOrderDetails orderDetails = new TypeOrderDetails();
		orderDetails.setRMANo(rmaNo);
		orderDetails.setCustomerProgramId(new BigDecimal(dhlELPProgramId));
		orderDetails.setProcessType(PICKUP_WITHOUT_PACKING);// PICKUP_WITH_PACKING
		typeData.setOrderDetails(orderDetails);

		// add pieces
		List<TypePiece> pieces = typeData.getPieces();
		TypePiece piece = new TypePiece();
		piece.setDclW(new BigDecimal(DEFAULT_BOX_WIDTH));
		piece.setDclL(new BigDecimal(DEFAULT_BOX_LENGTH));
		piece.setDclH(new BigDecimal(DEFAULT_BOX_HEIGHT));
		if(weight.isEmpty())
			weight = DEFAULT_BOX_WEIGHT+"";
		piece.setDclWgt(new BigDecimal(weight));
		piece.setCDUom(DIMENSION_UOM);
		piece.setCWgtUom(WEIGHT_UOM);
//		piece.setCaseId(DEFAULT_CASE_ID);
		pieces.add(piece);

		// shipment detail
		List<TypeShipmentDetails> shipmentDetailList = typeData.getShipmentDetails();
		TypeShipmentDetails shipDetail = new TypeShipmentDetails();
		shipmentDetailList.add(shipDetail);
		shipDetail.setLeg(LEG_COLLECTION);
		shipDetail.setMgNProdCd(dhlProductCode);
		
				
		shipDetail.setPlannedPuDt(pickupDate);
		shipDetail.setSendPaperworkEmailFlag("Y");
		shipDetail.setSendPaperworkSMSFlag("N");
		if(dhlProductCode.equals(WWW_DHL_PRODUCT_CODE)) {
			//dutiable , need to add custom info
//         <elp1:CustomsHandling ProformaInvoice="Y" TotGWgt="5" TrmTrdCd="DAP" RefNo="R2001A73202" ExprtRsn="U" TypeOfExport="T" CustRmk="return for warranty repair and value not for commercial purpose">
//            <elp1:CustomsItem CntnDsc="Laptop" PtNo="1" CurCd="EUR" COfManCd="CN" CntnVal="1000" CntnQnt="1" CntnNetWgt="5" CmdtCd="8471 3000 00"/>                     
//         </elp1:CustomsHandling>
			
			TypeCustomsHandling customHandlings = new TypeCustomsHandling();
			customHandlings.setProformaInvoice("Y");
			customHandlings.setTotGWgt(new BigDecimal(weight));
			customHandlings.setTrmTrdCd(DEFAULT_DELIVERY_TERM);
			customHandlings.setRefNo(rmaNo);
			customHandlings.setExprtRsn("U");//under warranty
			customHandlings.setTypeOfExport("T");//Temporary
			customHandlings.setCustRmk("return for warranty repair and value not for commercial purpose");
			
			TypeCustomsItem customsItem = new TypeCustomsItem();
			customsItem.setCntnDsc("Laptop");
			customsItem.setPtNo("5262");
			customsItem.setCurCd(DEFAULT_CURRENCY);
			customsItem.setCOfManCd(COO_CODE);
			customsItem.setCntnVal(new BigDecimal(DEFAULT_LAPTOP_VALUE));
			customsItem.setCntnNetWgt(new BigDecimal(weight));
			customsItem.setCmdtCd(LAPTOP_COMMODITY_CODE);//laptop commodity code
			customsItem.setCntnQnt(new BigDecimal(1));//1 qty
			List<TypeCustomsItem> customsItemList = customHandlings.getCustomsItem();
			customsItemList.add(customsItem);
			
			shipDetail.setCustomsHandling(customHandlings);
		}
		// pickup address
		TypeAddress pickupAddress = convert2DHLAddress(pickupAddressInfo,rmaNo);
		typeData.setPickupAddressSegment(pickupAddress);

		// set repair vendor segment
		TypeAddress repairVendorAddress = new TypeAddress();
		repairVendorAddress.setId(Integer.parseInt(dhlELPRepairCenterId));
		typeData.setRepairVendorAddressSegment(repairVendorAddress);

		//System.out.println("Request------------------");
		//JavaLangUtil.printXMLObject(elpProcess, System.out);

		TypeElpProcessResponse response = provider.bookingElpEntry(elpProcess);
//		String responseCode=response.getData().get(0).getResponseData().get(0).getNotification().get(0).getCode();
		String responseCode =LogisticsUtil.getDHLResponseCode(response);
		if(!"0".equals(responseCode))
		{
			
			System.out.println("DHL Response with Error-------------------------------------");
			JavaLangUtil.printXMLObject(elpProcess, System.out);
			JavaLangUtil.printXMLObject(response, System.out);
		}
		return response;
	}
	
	/**
	 * convert address Map format to DHL TypeAddress
	 * @param rmaNo : RMA No
	 * @param addressInfo : pickup address info
	 * @return TypeAddress 
	 * @throws SQLException
	 */
	private  TypeAddress convert2DHLAddress(Map<String, Object> addressInfo, String rmaNo)
	{
		final int DHL_ZIP_SIZE=12;
		final int DHL_STREET_NAME_SIZE=45;
		final int DHL_CUSTOMER_NAME_SIZE=100;
		final int DHL_CITY_NAME_SIZE=45;
		final int DHL_CONTACT_NAME_SIZE=35;
		final int DHL_PHONE_SIZE=70;
		final int DHL_EMAIL_SIZE=70;
		TypeAddress address =new TypeAddress() ;
		// <elp1:PickupAddressSegment Zip="53113" StrNo="1" StrNm="TESTTREET" CustNm="TEST01" CtyNm="BONN" Dist="NRW" 
		//CtryCd="DE" CntNm="Herr Wagener" Ref="My Reference" Phone="+49228338875" Fax="+49228342423432" 
		//Mobile="+49176343" Email="geert.schepers@dhl.com"/>

		address.setZip(StringTranslator.truncString(addressInfo.get("POSTCODE"),DHL_ZIP_SIZE));
		address.setStrNo("");
		address.setStrNm(StringTranslator.truncString(addressInfo.get("ADDRL1"),DHL_STREET_NAME_SIZE));
		address.setCustNm(StringTranslator.truncString(addressInfo.get("COMPANY_NAME"),DHL_CUSTOMER_NAME_SIZE));
		address.setCtyNm(StringTranslator.truncString(addressInfo.get("CITY"),DHL_CITY_NAME_SIZE));
		address.setCtryCd(NullTranslator.avoidNull(addressInfo.get("AREA_ABBR_NAME")));
		address.setCntNm(StringTranslator.truncString(addressInfo.get("CONTACT_FIRNAME"),DHL_CONTACT_NAME_SIZE));
		address.setRef(rmaNo+" not restricted");
		address.setPhone(StringTranslator.truncString(addressInfo.get("TELEPHONE"),DHL_PHONE_SIZE));
		address.setMobile(StringTranslator.truncString(addressInfo.get("CELL_PHONE"), DHL_PHONE_SIZE));
		address.setEmail(StringTranslator.truncString(addressInfo.get("E_MAIL"), DHL_EMAIL_SIZE));
		return address;
	}

	
}
