
package com.dhl.da.elpprocess;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypePaperworks complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypePaperworks">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;attribute name="Format" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Format2" />
 *       &lt;attribute name="PprwrkData" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_PprwrkData" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypePaperworks")
public class TypePaperworks {

    @XmlAttribute(name = "Format")
    protected String format;
    @XmlAttribute(name = "PprwrkData")
    protected byte[] pprwrkData;

    /**
     * Gets the value of the format property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFormat() {
        return format;
    }

    /**
     * Sets the value of the format property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFormat(String value) {
        this.format = value;
    }

    /**
     * Gets the value of the pprwrkData property.
     * 
     * @return
     *     possible object is
     *     byte[]
     */
    public byte[] getPprwrkData() {
        return pprwrkData;
    }

    /**
     * Sets the value of the pprwrkData property.
     * 
     * @param value
     *     allowed object is
     *     byte[]
     */
    public void setPprwrkData(byte[] value) {
        this.pprwrkData = value;
    }

}
