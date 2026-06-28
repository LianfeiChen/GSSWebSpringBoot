
package com.dhl.da.elpprocess;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeData complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeData">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OrderDetails" type="{http://www.dhl.com/DA/ElpProcess}TypeOrderDetails" minOccurs="0" form="qualified"/>
 *         &lt;element name="OrderAdditionInformation" type="{http://www.dhl.com/DA/ElpProcess}TypeAdditionalInfo" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *         &lt;element name="ShipmentDetails" type="{http://www.dhl.com/DA/ElpProcess}TypeShipmentDetails" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *         &lt;element name="Pieces" type="{http://www.dhl.com/DA/ElpProcess}TypePiece" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *         &lt;element name="ShipperAddressSegment" type="{http://www.dhl.com/DA/ElpProcess}TypeAddress" minOccurs="0" form="qualified"/>
 *         &lt;element name="PickupAddressSegment" type="{http://www.dhl.com/DA/ElpProcess}TypeAddress" minOccurs="0" form="qualified"/>
 *         &lt;element name="ReturnLegDeliveryAddressSegment" type="{http://www.dhl.com/DA/ElpProcess}TypeAddress" minOccurs="0" form="qualified"/>
 *         &lt;element name="PackagingLegDeliveryAddressSegment" type="{http://www.dhl.com/DA/ElpProcess}TypeAddress" minOccurs="0" form="qualified"/>
 *         &lt;element name="RepairVendorAddressSegment" type="{http://www.dhl.com/DA/ElpProcess}TypeAddress" minOccurs="0" form="qualified"/>
 *         &lt;element name="PackageSupplierAddressSegment" type="{http://www.dhl.com/DA/ElpProcess}TypeAddress" minOccurs="0" form="qualified"/>
 *         &lt;element name="Notification" type="{http://www.dhl.com/DA/ElpProcess}TypeNotification" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *         &lt;element name="Query" type="{http://www.dhl.com/DA/ElpProcess}TypeQuery" minOccurs="0" form="qualified"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeData", propOrder = {
    "orderDetails",
    "orderAdditionInformation",
    "shipmentDetails",
    "pieces",
    "shipperAddressSegment",
    "pickupAddressSegment",
    "returnLegDeliveryAddressSegment",
    "packagingLegDeliveryAddressSegment",
    "repairVendorAddressSegment",
    "packageSupplierAddressSegment",
    "notification",
    "query"
})
public class TypeData {

    @XmlElement(name = "OrderDetails")
    protected TypeOrderDetails orderDetails;
    @XmlElement(name = "OrderAdditionInformation")
    protected List<TypeAdditionalInfo> orderAdditionInformation;
    @XmlElement(name = "ShipmentDetails")
    protected List<TypeShipmentDetails> shipmentDetails;
    @XmlElement(name = "Pieces")
    protected List<TypePiece> pieces;
    @XmlElement(name = "ShipperAddressSegment")
    protected TypeAddress shipperAddressSegment;
    @XmlElement(name = "PickupAddressSegment")
    protected TypeAddress pickupAddressSegment;
    @XmlElement(name = "ReturnLegDeliveryAddressSegment")
    protected TypeAddress returnLegDeliveryAddressSegment;
    @XmlElement(name = "PackagingLegDeliveryAddressSegment")
    protected TypeAddress packagingLegDeliveryAddressSegment;
    @XmlElement(name = "RepairVendorAddressSegment")
    protected TypeAddress repairVendorAddressSegment;
    @XmlElement(name = "PackageSupplierAddressSegment")
    protected TypeAddress packageSupplierAddressSegment;
    @XmlElement(name = "Notification")
    protected List<TypeNotification> notification;
    @XmlElement(name = "Query")
    protected TypeQuery query;

    /**
     * Gets the value of the orderDetails property.
     * 
     * @return
     *     possible object is
     *     {@link TypeOrderDetails }
     *     
     */
    public TypeOrderDetails getOrderDetails() {
        return orderDetails;
    }

    /**
     * Sets the value of the orderDetails property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeOrderDetails }
     *     
     */
    public void setOrderDetails(TypeOrderDetails value) {
        this.orderDetails = value;
    }

    /**
     * Gets the value of the orderAdditionInformation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the orderAdditionInformation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOrderAdditionInformation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypeAdditionalInfo }
     * 
     * 
     */
    public List<TypeAdditionalInfo> getOrderAdditionInformation() {
        if (orderAdditionInformation == null) {
            orderAdditionInformation = new ArrayList<TypeAdditionalInfo>();
        }
        return this.orderAdditionInformation;
    }

    /**
     * Gets the value of the shipmentDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the shipmentDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getShipmentDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypeShipmentDetails }
     * 
     * 
     */
    public List<TypeShipmentDetails> getShipmentDetails() {
        if (shipmentDetails == null) {
            shipmentDetails = new ArrayList<TypeShipmentDetails>();
        }
        return this.shipmentDetails;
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
     * Gets the value of the shipperAddressSegment property.
     * 
     * @return
     *     possible object is
     *     {@link TypeAddress }
     *     
     */
    public TypeAddress getShipperAddressSegment() {
        return shipperAddressSegment;
    }

    /**
     * Sets the value of the shipperAddressSegment property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeAddress }
     *     
     */
    public void setShipperAddressSegment(TypeAddress value) {
        this.shipperAddressSegment = value;
    }

    /**
     * Gets the value of the pickupAddressSegment property.
     * 
     * @return
     *     possible object is
     *     {@link TypeAddress }
     *     
     */
    public TypeAddress getPickupAddressSegment() {
        return pickupAddressSegment;
    }

    /**
     * Sets the value of the pickupAddressSegment property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeAddress }
     *     
     */
    public void setPickupAddressSegment(TypeAddress value) {
        this.pickupAddressSegment = value;
    }

    /**
     * Gets the value of the returnLegDeliveryAddressSegment property.
     * 
     * @return
     *     possible object is
     *     {@link TypeAddress }
     *     
     */
    public TypeAddress getReturnLegDeliveryAddressSegment() {
        return returnLegDeliveryAddressSegment;
    }

    /**
     * Sets the value of the returnLegDeliveryAddressSegment property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeAddress }
     *     
     */
    public void setReturnLegDeliveryAddressSegment(TypeAddress value) {
        this.returnLegDeliveryAddressSegment = value;
    }

    /**
     * Gets the value of the packagingLegDeliveryAddressSegment property.
     * 
     * @return
     *     possible object is
     *     {@link TypeAddress }
     *     
     */
    public TypeAddress getPackagingLegDeliveryAddressSegment() {
        return packagingLegDeliveryAddressSegment;
    }

    /**
     * Sets the value of the packagingLegDeliveryAddressSegment property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeAddress }
     *     
     */
    public void setPackagingLegDeliveryAddressSegment(TypeAddress value) {
        this.packagingLegDeliveryAddressSegment = value;
    }

    /**
     * Gets the value of the repairVendorAddressSegment property.
     * 
     * @return
     *     possible object is
     *     {@link TypeAddress }
     *     
     */
    public TypeAddress getRepairVendorAddressSegment() {
        return repairVendorAddressSegment;
    }

    /**
     * Sets the value of the repairVendorAddressSegment property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeAddress }
     *     
     */
    public void setRepairVendorAddressSegment(TypeAddress value) {
        this.repairVendorAddressSegment = value;
    }

    /**
     * Gets the value of the packageSupplierAddressSegment property.
     * 
     * @return
     *     possible object is
     *     {@link TypeAddress }
     *     
     */
    public TypeAddress getPackageSupplierAddressSegment() {
        return packageSupplierAddressSegment;
    }

    /**
     * Sets the value of the packageSupplierAddressSegment property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeAddress }
     *     
     */
    public void setPackageSupplierAddressSegment(TypeAddress value) {
        this.packageSupplierAddressSegment = value;
    }

    /**
     * Gets the value of the notification property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the notification property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getNotification().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypeNotification }
     * 
     * 
     */
    public List<TypeNotification> getNotification() {
        if (notification == null) {
            notification = new ArrayList<TypeNotification>();
        }
        return this.notification;
    }

    /**
     * Gets the value of the query property.
     * 
     * @return
     *     possible object is
     *     {@link TypeQuery }
     *     
     */
    public TypeQuery getQuery() {
        return query;
    }

    /**
     * Sets the value of the query property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeQuery }
     *     
     */
    public void setQuery(TypeQuery value) {
        this.query = value;
    }

}
