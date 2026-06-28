
package com.dhl.da.elpprocess;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeOrderDetails complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeOrderDetails">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;attribute name="RMANo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_RMANo" />
 *       &lt;attribute name="ShipperReferenceNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_ShipperReferenceNo" />
 *       &lt;attribute name="BookingReferenceNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_BookingReferenceNo" />
 *       &lt;attribute name="OrderNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_OrderNo" />
 *       &lt;attribute name="DCNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_DCNo" />
 *       &lt;attribute name="SiteNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_SiteNo" />
 *       &lt;attribute name="ProtocolNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_ProtocolNo" />
 *       &lt;attribute name="ProjectNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_ProjectNo" />
 *       &lt;attribute name="CustomerProgramId" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CustomerProgramId" />
 *       &lt;attribute name="Booking_Language" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Booking_Language" />
 *       &lt;attribute name="EDI_Notification_Email" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_EDI_Notification_Email" />
 *       &lt;attribute name="ProcessType" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_ProcessType" />
 *       &lt;attribute name="ShowAccNoOnLabel" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *       &lt;attribute name="UseSwapScenario" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeOrderDetails")
public class TypeOrderDetails {

    @XmlAttribute(name = "RMANo")
    protected String rmaNo;
    @XmlAttribute(name = "ShipperReferenceNo")
    protected String shipperReferenceNo;
    @XmlAttribute(name = "BookingReferenceNo")
    protected String bookingReferenceNo;
    @XmlAttribute(name = "OrderNo")
    protected BigDecimal orderNo;
    @XmlAttribute(name = "DCNo")
    protected String dcNo;
    @XmlAttribute(name = "SiteNo")
    protected String siteNo;
    @XmlAttribute(name = "ProtocolNo")
    protected String protocolNo;
    @XmlAttribute(name = "ProjectNo")
    protected String projectNo;
    @XmlAttribute(name = "CustomerProgramId")
    protected BigDecimal customerProgramId;
    @XmlAttribute(name = "Booking_Language")
    protected String bookingLanguage;
    @XmlAttribute(name = "EDI_Notification_Email")
    protected String ediNotificationEmail;
    @XmlAttribute(name = "ProcessType")
    protected Integer processType;
    @XmlAttribute(name = "ShowAccNoOnLabel")
    protected String showAccNoOnLabel;
    @XmlAttribute(name = "UseSwapScenario")
    protected String useSwapScenario;

    /**
     * Gets the value of the rmaNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRMANo() {
        return rmaNo;
    }

    /**
     * Sets the value of the rmaNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRMANo(String value) {
        this.rmaNo = value;
    }

    /**
     * Gets the value of the shipperReferenceNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getShipperReferenceNo() {
        return shipperReferenceNo;
    }

    /**
     * Sets the value of the shipperReferenceNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setShipperReferenceNo(String value) {
        this.shipperReferenceNo = value;
    }

    /**
     * Gets the value of the bookingReferenceNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBookingReferenceNo() {
        return bookingReferenceNo;
    }

    /**
     * Sets the value of the bookingReferenceNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBookingReferenceNo(String value) {
        this.bookingReferenceNo = value;
    }

    /**
     * Gets the value of the orderNo property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getOrderNo() {
        return orderNo;
    }

    /**
     * Sets the value of the orderNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setOrderNo(BigDecimal value) {
        this.orderNo = value;
    }

    /**
     * Gets the value of the dcNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDCNo() {
        return dcNo;
    }

    /**
     * Sets the value of the dcNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDCNo(String value) {
        this.dcNo = value;
    }

    /**
     * Gets the value of the siteNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSiteNo() {
        return siteNo;
    }

    /**
     * Sets the value of the siteNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSiteNo(String value) {
        this.siteNo = value;
    }

    /**
     * Gets the value of the protocolNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProtocolNo() {
        return protocolNo;
    }

    /**
     * Sets the value of the protocolNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProtocolNo(String value) {
        this.protocolNo = value;
    }

    /**
     * Gets the value of the projectNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProjectNo() {
        return projectNo;
    }

    /**
     * Sets the value of the projectNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProjectNo(String value) {
        this.projectNo = value;
    }

    /**
     * Gets the value of the customerProgramId property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCustomerProgramId() {
        return customerProgramId;
    }

    /**
     * Sets the value of the customerProgramId property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCustomerProgramId(BigDecimal value) {
        this.customerProgramId = value;
    }

    /**
     * Gets the value of the bookingLanguage property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBookingLanguage() {
        return bookingLanguage;
    }

    /**
     * Sets the value of the bookingLanguage property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBookingLanguage(String value) {
        this.bookingLanguage = value;
    }

    /**
     * Gets the value of the ediNotificationEmail property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEDINotificationEmail() {
        return ediNotificationEmail;
    }

    /**
     * Sets the value of the ediNotificationEmail property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEDINotificationEmail(String value) {
        this.ediNotificationEmail = value;
    }

    /**
     * Gets the value of the processType property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getProcessType() {
        return processType;
    }

    /**
     * Sets the value of the processType property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setProcessType(Integer value) {
        this.processType = value;
    }

    /**
     * Gets the value of the showAccNoOnLabel property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getShowAccNoOnLabel() {
        return showAccNoOnLabel;
    }

    /**
     * Sets the value of the showAccNoOnLabel property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setShowAccNoOnLabel(String value) {
        this.showAccNoOnLabel = value;
    }

    /**
     * Gets the value of the useSwapScenario property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUseSwapScenario() {
        return useSwapScenario;
    }

    /**
     * Sets the value of the useSwapScenario property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUseSwapScenario(String value) {
        this.useSwapScenario = value;
    }

}
