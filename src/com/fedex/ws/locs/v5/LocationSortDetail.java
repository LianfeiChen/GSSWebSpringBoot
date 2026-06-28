
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * Specifies the criterion and order to be used to sort the location details.
 * 
 * <p>Java class for LocationSortDetail complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="LocationSortDetail">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Criterion" type="{http://fedex.com/ws/locs/v5}LocationSortCriteriaType" minOccurs="0"/>
 *         &lt;element name="Order" type="{http://fedex.com/ws/locs/v5}LocationSortOrderType" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LocationSortDetail", propOrder = {
    "criterion",
    "order"
})
public class LocationSortDetail {

    @XmlElement(name = "Criterion")
    protected LocationSortCriteriaType criterion;
    @XmlElement(name = "Order")
    protected LocationSortOrderType order;

    /**
     * Gets the value of the criterion property.
     * 
     * @return
     *     possible object is
     *     {@link LocationSortCriteriaType }
     *     
     */
    public LocationSortCriteriaType getCriterion() {
        return criterion;
    }

    /**
     * Sets the value of the criterion property.
     * 
     * @param value
     *     allowed object is
     *     {@link LocationSortCriteriaType }
     *     
     */
    public void setCriterion(LocationSortCriteriaType value) {
        this.criterion = value;
    }

    /**
     * Gets the value of the order property.
     * 
     * @return
     *     possible object is
     *     {@link LocationSortOrderType }
     *     
     */
    public LocationSortOrderType getOrder() {
        return order;
    }

    /**
     * Sets the value of the order property.
     * 
     * @param value
     *     allowed object is
     *     {@link LocationSortOrderType }
     *     
     */
    public void setOrder(LocationSortOrderType value) {
        this.order = value;
    }

}
