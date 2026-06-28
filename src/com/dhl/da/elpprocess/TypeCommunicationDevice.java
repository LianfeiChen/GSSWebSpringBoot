
package com.dhl.da.elpprocess;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeCommunicationDevice complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeCommunicationDevice">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;attribute name="DevTyCd" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_DevTyCd" />
 *       &lt;attribute name="DevNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_DevNo" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeCommunicationDevice")
public class TypeCommunicationDevice {

    @XmlAttribute(name = "DevTyCd")
    protected String devTyCd;
    @XmlAttribute(name = "DevNo")
    protected String devNo;

    /**
     * Gets the value of the devTyCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDevTyCd() {
        return devTyCd;
    }

    /**
     * Sets the value of the devTyCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDevTyCd(String value) {
        this.devTyCd = value;
    }

    /**
     * Gets the value of the devNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDevNo() {
        return devNo;
    }

    /**
     * Sets the value of the devNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDevNo(String value) {
        this.devNo = value;
    }

}
