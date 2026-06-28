
package com.dhl.da.elpprocess;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeService complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeService">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;attribute name="SrvCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode2" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeService")
public class TypeService {

    @XmlAttribute(name = "SrvCd")
    protected String srvCd;

    /**
     * Gets the value of the srvCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSrvCd() {
        return srvCd;
    }

    /**
     * Sets the value of the srvCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSrvCd(String value) {
        this.srvCd = value;
    }

}
