
package com.dhl.da.elpprocess;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeQuery complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeQuery">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;attribute name="createDT_From" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_createDT_From" />
 *       &lt;attribute name="createDT_To" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_createDT_To" />
 *       &lt;attribute name="PuDT_From" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_PuDT_From" />
 *       &lt;attribute name="PuDT_To" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_PuDT_To" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeQuery")
public class TypeQuery {

    @XmlAttribute(name = "createDT_From")
    protected String createDTFrom;
    @XmlAttribute(name = "createDT_To")
    protected String createDTTo;
    @XmlAttribute(name = "PuDT_From")
    protected String puDTFrom;
    @XmlAttribute(name = "PuDT_To")
    protected String puDTTo;

    /**
     * Gets the value of the createDTFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreateDTFrom() {
        return createDTFrom;
    }

    /**
     * Sets the value of the createDTFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreateDTFrom(String value) {
        this.createDTFrom = value;
    }

    /**
     * Gets the value of the createDTTo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreateDTTo() {
        return createDTTo;
    }

    /**
     * Sets the value of the createDTTo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreateDTTo(String value) {
        this.createDTTo = value;
    }

    /**
     * Gets the value of the puDTFrom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPuDTFrom() {
        return puDTFrom;
    }

    /**
     * Sets the value of the puDTFrom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPuDTFrom(String value) {
        this.puDTFrom = value;
    }

    /**
     * Gets the value of the puDTTo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPuDTTo() {
        return puDTTo;
    }

    /**
     * Sets the value of the puDTTo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPuDTTo(String value) {
        this.puDTTo = value;
    }

}
