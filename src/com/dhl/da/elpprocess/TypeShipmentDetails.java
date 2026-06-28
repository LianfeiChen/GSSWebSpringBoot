
package com.dhl.da.elpprocess;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>Java class for TypeShipmentDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeShipmentDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="DangerousGoods" type="{http://www.dhl.com/DA/ElpProcess}TypeDangerousGoods" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *         &lt;element name="CustomsHandling" type="{http://www.dhl.com/DA/ElpProcess}TypeCustomsHandling" minOccurs="0" form="qualified"/>
 *         &lt;element name="PayerAddressSegement" type="{http://www.dhl.com/DA/ElpProcess}TypePayerAddressSegement" minOccurs="0" form="qualified"/>
 *         &lt;element name="Services" type="{http://www.dhl.com/DA/ElpProcess}TypeService" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *         &lt;element name="Paperwork" type="{http://www.dhl.com/DA/ElpProcess}TypePaperworks" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *         &lt;element name="ShipmentAdditionInformation" type="{http://www.dhl.com/DA/ElpProcess}TypeAdditionalInfo" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *         &lt;element name="Pieces" type="{http://www.dhl.com/DA/ElpProcess}TypePiece" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *       &lt;/sequence>
 *       &lt;attribute name="Leg" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Leg" />
 *       &lt;attribute name="MgNProdCd" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_MgNProdCd" />
 *       &lt;attribute name="PlannedPuDt" type="{http://www.dhl.com/DA/ElpProcess}TypeDateString" />
 *       &lt;attribute name="ActualPuDt" type="{http://www.dhl.com/DA/ElpProcess}TypeDateString" />
 *       &lt;attribute name="PlannedDelDtm" type="{http://www.dhl.com/DA/ElpProcess}TypeDateTimeString" />
 *       &lt;attribute name="ActualDlvDtm" type="{http://www.dhl.com/DA/ElpProcess}TypeDateTimeString" />
 *       &lt;attribute name="ReadyTm" type="{http://www.w3.org/2001/XMLSchema}time" />
 *       &lt;attribute name="CloseTm" type="{http://www.w3.org/2001/XMLSchema}time" />
 *       &lt;attribute name="DeliveryTm" type="{http://www.w3.org/2001/XMLSchema}time" />
 *       &lt;attribute name="PuCutOffTm" type="{http://www.w3.org/2001/XMLSchema}time" />
 *       &lt;attribute name="LatestBookingTm" type="{http://www.w3.org/2001/XMLSchema}time" />
 *       &lt;attribute name="TransitDays" type="{http://www.w3.org/2001/XMLSchema}decimal" />
 *       &lt;attribute name="MinBoxDryIceDurationDays" type="{http://www.w3.org/2001/XMLSchema}decimal" />
 *       &lt;attribute name="CalendarViewResponseId" type="{http://www.w3.org/2001/XMLSchema}decimal" />
 *       &lt;attribute name="ShpId" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_ShpId" />
 *       &lt;attribute name="OrgSrvaCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode3" />
 *       &lt;attribute name="OrgFcCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode3" />
 *       &lt;attribute name="DstSrvaCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode3" />
 *       &lt;attribute name="DstFcCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode3" />
 *       &lt;attribute name="PuTourId" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_PuTourId" />
 *       &lt;attribute name="DscGds" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_DscGds" />
 *       &lt;attribute name="InsVal" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_InsVal" />
 *       &lt;attribute name="InsValCurCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode3" />
 *       &lt;attribute name="SendPaperwork_EmailFlag" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *       &lt;attribute name="SendPaperwork_SMSFlag" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *       &lt;attribute name="SendPaperwork_FAXFlag" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *       &lt;attribute name="DangerousGoodsContactNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_DangerousGoodsContactNm" />
 *       &lt;attribute name="DangerousGoodsContactPhone" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_DangerousGoodsContactPhone" />
 *       &lt;attribute name="DoBooking" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *       &lt;attribute name="BookingReference" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_BookingReference" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeShipmentDetails", propOrder = {
    "dangerousGoods",
    "customsHandling",
    "payerAddressSegement",
    "services",
    "paperwork",
    "shipmentAdditionInformation",
    "pieces"
})
public class TypeShipmentDetails {

    @XmlElement(name = "DangerousGoods")
    protected List<TypeDangerousGoods> dangerousGoods;
    @XmlElement(name = "CustomsHandling")
    protected TypeCustomsHandling customsHandling;
    @XmlElement(name = "PayerAddressSegement")
    protected TypePayerAddressSegement payerAddressSegement;
    @XmlElement(name = "Services")
    protected List<TypeService> services;
    @XmlElement(name = "Paperwork")
    protected List<TypePaperworks> paperwork;
    @XmlElement(name = "ShipmentAdditionInformation")
    protected List<TypeAdditionalInfo> shipmentAdditionInformation;
    @XmlElement(name = "Pieces")
    protected List<TypePiece> pieces;
    @XmlAttribute(name = "Leg")
    protected Integer leg;
    @XmlAttribute(name = "MgNProdCd")
    protected String mgNProdCd;
    @XmlAttribute(name = "PlannedPuDt")
    protected String plannedPuDt;
    @XmlAttribute(name = "ActualPuDt")
    protected String actualPuDt;
    @XmlAttribute(name = "PlannedDelDtm")
    protected String plannedDelDtm;
    @XmlAttribute(name = "ActualDlvDtm")
    protected String actualDlvDtm;
    @XmlAttribute(name = "ReadyTm")
    @XmlSchemaType(name = "time")
    protected XMLGregorianCalendar readyTm;
    @XmlAttribute(name = "CloseTm")
    @XmlSchemaType(name = "time")
    protected XMLGregorianCalendar closeTm;
    @XmlAttribute(name = "DeliveryTm")
    @XmlSchemaType(name = "time")
    protected XMLGregorianCalendar deliveryTm;
    @XmlAttribute(name = "PuCutOffTm")
    @XmlSchemaType(name = "time")
    protected XMLGregorianCalendar puCutOffTm;
    @XmlAttribute(name = "LatestBookingTm")
    @XmlSchemaType(name = "time")
    protected XMLGregorianCalendar latestBookingTm;
    @XmlAttribute(name = "TransitDays")
    protected BigDecimal transitDays;
    @XmlAttribute(name = "MinBoxDryIceDurationDays")
    protected BigDecimal minBoxDryIceDurationDays;
    @XmlAttribute(name = "CalendarViewResponseId")
    protected BigDecimal calendarViewResponseId;
    @XmlAttribute(name = "ShpId")
    protected String shpId;
    @XmlAttribute(name = "OrgSrvaCd")
    protected String orgSrvaCd;
    @XmlAttribute(name = "OrgFcCd")
    protected String orgFcCd;
    @XmlAttribute(name = "DstSrvaCd")
    protected String dstSrvaCd;
    @XmlAttribute(name = "DstFcCd")
    protected String dstFcCd;
    @XmlAttribute(name = "PuTourId")
    protected String puTourId;
    @XmlAttribute(name = "DscGds")
    protected String dscGds;
    @XmlAttribute(name = "InsVal")
    protected BigDecimal insVal;
    @XmlAttribute(name = "InsValCurCd")
    protected String insValCurCd;
    @XmlAttribute(name = "SendPaperwork_EmailFlag")
    protected String sendPaperworkEmailFlag;
    @XmlAttribute(name = "SendPaperwork_SMSFlag")
    protected String sendPaperworkSMSFlag;
    @XmlAttribute(name = "SendPaperwork_FAXFlag")
    protected String sendPaperworkFAXFlag;
    @XmlAttribute(name = "DangerousGoodsContactNm")
    protected String dangerousGoodsContactNm;
    @XmlAttribute(name = "DangerousGoodsContactPhone")
    protected String dangerousGoodsContactPhone;
    @XmlAttribute(name = "DoBooking")
    protected String doBooking;
    @XmlAttribute(name = "BookingReference")
    protected String bookingReference;

    /**
     * Gets the value of the dangerousGoods property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the dangerousGoods property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDangerousGoods().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypeDangerousGoods }
     * 
     * 
     */
    public List<TypeDangerousGoods> getDangerousGoods() {
        if (dangerousGoods == null) {
            dangerousGoods = new ArrayList<TypeDangerousGoods>();
        }
        return this.dangerousGoods;
    }

    /**
     * Gets the value of the customsHandling property.
     * 
     * @return
     *     possible object is
     *     {@link TypeCustomsHandling }
     *     
     */
    public TypeCustomsHandling getCustomsHandling() {
        return customsHandling;
    }

    /**
     * Sets the value of the customsHandling property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeCustomsHandling }
     *     
     */
    public void setCustomsHandling(TypeCustomsHandling value) {
        this.customsHandling = value;
    }

    /**
     * Gets the value of the payerAddressSegement property.
     * 
     * @return
     *     possible object is
     *     {@link TypePayerAddressSegement }
     *     
     */
    public TypePayerAddressSegement getPayerAddressSegement() {
        return payerAddressSegement;
    }

    /**
     * Sets the value of the payerAddressSegement property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypePayerAddressSegement }
     *     
     */
    public void setPayerAddressSegement(TypePayerAddressSegement value) {
        this.payerAddressSegement = value;
    }

    /**
     * Gets the value of the services property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the services property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getServices().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypeService }
     * 
     * 
     */
    public List<TypeService> getServices() {
        if (services == null) {
            services = new ArrayList<TypeService>();
        }
        return this.services;
    }

    /**
     * Gets the value of the paperwork property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the paperwork property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPaperwork().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypePaperworks }
     * 
     * 
     */
    public List<TypePaperworks> getPaperwork() {
        if (paperwork == null) {
            paperwork = new ArrayList<TypePaperworks>();
        }
        return this.paperwork;
    }

    /**
     * Gets the value of the shipmentAdditionInformation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the shipmentAdditionInformation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getShipmentAdditionInformation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypeAdditionalInfo }
     * 
     * 
     */
    public List<TypeAdditionalInfo> getShipmentAdditionInformation() {
        if (shipmentAdditionInformation == null) {
            shipmentAdditionInformation = new ArrayList<TypeAdditionalInfo>();
        }
        return this.shipmentAdditionInformation;
    }

    /**
     * Gets the value of the pieces property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the pieces property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPieces().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypePiece }
     * 
     * 
     */
    public List<TypePiece> getPieces() {
        if (pieces == null) {
            pieces = new ArrayList<TypePiece>();
        }
        return this.pieces;
    }

    /**
     * Gets the value of the leg property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getLeg() {
        return leg;
    }

    /**
     * Sets the value of the leg property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setLeg(Integer value) {
        this.leg = value;
    }

    /**
     * Gets the value of the mgNProdCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMgNProdCd() {
        return mgNProdCd;
    }

    /**
     * Sets the value of the mgNProdCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMgNProdCd(String value) {
        this.mgNProdCd = value;
    }

    /**
     * Gets the value of the plannedPuDt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlannedPuDt() {
        return plannedPuDt;
    }

    /**
     * Sets the value of the plannedPuDt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlannedPuDt(String value) {
        this.plannedPuDt = value;
    }

    /**
     * Gets the value of the actualPuDt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActualPuDt() {
        return actualPuDt;
    }

    /**
     * Sets the value of the actualPuDt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActualPuDt(String value) {
        this.actualPuDt = value;
    }

    /**
     * Gets the value of the plannedDelDtm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPlannedDelDtm() {
        return plannedDelDtm;
    }

    /**
     * Sets the value of the plannedDelDtm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPlannedDelDtm(String value) {
        this.plannedDelDtm = value;
    }

    /**
     * Gets the value of the actualDlvDtm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActualDlvDtm() {
        return actualDlvDtm;
    }

    /**
     * Sets the value of the actualDlvDtm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActualDlvDtm(String value) {
        this.actualDlvDtm = value;
    }

    /**
     * Gets the value of the readyTm property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getReadyTm() {
        return readyTm;
    }

    /**
     * Sets the value of the readyTm property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setReadyTm(XMLGregorianCalendar value) {
        this.readyTm = value;
    }

    /**
     * Gets the value of the closeTm property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCloseTm() {
        return closeTm;
    }

    /**
     * Sets the value of the closeTm property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCloseTm(XMLGregorianCalendar value) {
        this.closeTm = value;
    }

    /**
     * Gets the value of the deliveryTm property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDeliveryTm() {
        return deliveryTm;
    }

    /**
     * Sets the value of the deliveryTm property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDeliveryTm(XMLGregorianCalendar value) {
        this.deliveryTm = value;
    }

    /**
     * Gets the value of the puCutOffTm property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPuCutOffTm() {
        return puCutOffTm;
    }

    /**
     * Sets the value of the puCutOffTm property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPuCutOffTm(XMLGregorianCalendar value) {
        this.puCutOffTm = value;
    }

    /**
     * Gets the value of the latestBookingTm property.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLatestBookingTm() {
        return latestBookingTm;
    }

    /**
     * Sets the value of the latestBookingTm property.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLatestBookingTm(XMLGregorianCalendar value) {
        this.latestBookingTm = value;
    }

    /**
     * Gets the value of the transitDays property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTransitDays() {
        return transitDays;
    }

    /**
     * Sets the value of the transitDays property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTransitDays(BigDecimal value) {
        this.transitDays = value;
    }

    /**
     * Gets the value of the minBoxDryIceDurationDays property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMinBoxDryIceDurationDays() {
        return minBoxDryIceDurationDays;
    }

    /**
     * Sets the value of the minBoxDryIceDurationDays property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMinBoxDryIceDurationDays(BigDecimal value) {
        this.minBoxDryIceDurationDays = value;
    }

    /**
     * Gets the value of the calendarViewResponseId property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCalendarViewResponseId() {
        return calendarViewResponseId;
    }

    /**
     * Sets the value of the calendarViewResponseId property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCalendarViewResponseId(BigDecimal value) {
        this.calendarViewResponseId = value;
    }

    /**
     * Gets the value of the shpId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getShpId() {
        return shpId;
    }

    /**
     * Sets the value of the shpId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setShpId(String value) {
        this.shpId = value;
    }

    /**
     * Gets the value of the orgSrvaCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOrgSrvaCd() {
        return orgSrvaCd;
    }

    /**
     * Sets the value of the orgSrvaCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOrgSrvaCd(String value) {
        this.orgSrvaCd = value;
    }

    /**
     * Gets the value of the orgFcCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOrgFcCd() {
        return orgFcCd;
    }

    /**
     * Sets the value of the orgFcCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOrgFcCd(String value) {
        this.orgFcCd = value;
    }

    /**
     * Gets the value of the dstSrvaCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDstSrvaCd() {
        return dstSrvaCd;
    }

    /**
     * Sets the value of the dstSrvaCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDstSrvaCd(String value) {
        this.dstSrvaCd = value;
    }

    /**
     * Gets the value of the dstFcCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDstFcCd() {
        return dstFcCd;
    }

    /**
     * Sets the value of the dstFcCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDstFcCd(String value) {
        this.dstFcCd = value;
    }

    /**
     * Gets the value of the puTourId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPuTourId() {
        return puTourId;
    }

    /**
     * Sets the value of the puTourId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPuTourId(String value) {
        this.puTourId = value;
    }

    /**
     * Gets the value of the dscGds property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDscGds() {
        return dscGds;
    }

    /**
     * Sets the value of the dscGds property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDscGds(String value) {
        this.dscGds = value;
    }

    /**
     * Gets the value of the insVal property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getInsVal() {
        return insVal;
    }

    /**
     * Sets the value of the insVal property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setInsVal(BigDecimal value) {
        this.insVal = value;
    }

    /**
     * Gets the value of the insValCurCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInsValCurCd() {
        return insValCurCd;
    }

    /**
     * Sets the value of the insValCurCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInsValCurCd(String value) {
        this.insValCurCd = value;
    }

    /**
     * Gets the value of the sendPaperworkEmailFlag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSendPaperworkEmailFlag() {
        return sendPaperworkEmailFlag;
    }

    /**
     * Sets the value of the sendPaperworkEmailFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSendPaperworkEmailFlag(String value) {
        this.sendPaperworkEmailFlag = value;
    }

    /**
     * Gets the value of the sendPaperworkSMSFlag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSendPaperworkSMSFlag() {
        return sendPaperworkSMSFlag;
    }

    /**
     * Sets the value of the sendPaperworkSMSFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSendPaperworkSMSFlag(String value) {
        this.sendPaperworkSMSFlag = value;
    }

    /**
     * Gets the value of the sendPaperworkFAXFlag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSendPaperworkFAXFlag() {
        return sendPaperworkFAXFlag;
    }

    /**
     * Sets the value of the sendPaperworkFAXFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSendPaperworkFAXFlag(String value) {
        this.sendPaperworkFAXFlag = value;
    }

    /**
     * Gets the value of the dangerousGoodsContactNm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDangerousGoodsContactNm() {
        return dangerousGoodsContactNm;
    }

    /**
     * Sets the value of the dangerousGoodsContactNm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDangerousGoodsContactNm(String value) {
        this.dangerousGoodsContactNm = value;
    }

    /**
     * Gets the value of the dangerousGoodsContactPhone property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDangerousGoodsContactPhone() {
        return dangerousGoodsContactPhone;
    }

    /**
     * Sets the value of the dangerousGoodsContactPhone property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDangerousGoodsContactPhone(String value) {
        this.dangerousGoodsContactPhone = value;
    }

    /**
     * Gets the value of the doBooking property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDoBooking() {
        return doBooking;
    }

    /**
     * Sets the value of the doBooking property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDoBooking(String value) {
        this.doBooking = value;
    }

    /**
     * Gets the value of the bookingReference property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBookingReference() {
        return bookingReference;
    }

    /**
     * Sets the value of the bookingReference property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBookingReference(String value) {
        this.bookingReference = value;
    }

}
