
package com.dhl.da.elpprocess;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeAdditionalInfo complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeAdditionalInfo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;attribute name="AtNm" use="required" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_AtNm" />
 *       &lt;attribute name="AtVal" use="required" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_AtVal" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeAdditionalInfo")
public class TypeAdditionalInfo {

    @XmlAttribute(name = "AtNm", required = true)
    protected String atNm;
    @XmlAttribute(name = "AtVal", required = true)
    protected String atVal;

    /**
     * Gets the value of the atNm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAtNm() {
        return atNm;
    }

    /**
     * Sets the value of the atNm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAtNm(String value) {
        this.atNm = value;
    }

    /**
     * Gets the value of the atVal property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAtVal() {
        return atVal;
    }

    /**
     * Sets the value of the atVal property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAtVal(String value) {
        this.atVal = value;
    }

}
