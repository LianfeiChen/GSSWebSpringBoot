
package com.dhl.prg_dc.czcholsint080.eudcgframework.bookingelp.services.bookingelpprovider;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.dhl.da.elpprocess.TypeElpProcess;


/**
 * <p>Java class for BookingElpEntry complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="BookingElpEntry">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element ref="{http://www.dhl.com/DHLExpressEurope/ELP/ElpProcessing.wsdl}ElpProcess" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BookingElpEntry", propOrder = {
    "elpProcess"
})
public class BookingElpEntry {

    @XmlElement(name = "ElpProcess", namespace = "http://www.dhl.com/DHLExpressEurope/ELP/ElpProcessing.wsdl")
    protected TypeElpProcess elpProcess;

    /**
     * Gets the value of the elpProcess property.
     * 
     * @return
     *     possible object is
     *     {@link TypeElpProcess }
     *     
     */
    public TypeElpProcess getElpProcess() {
        return elpProcess;
    }

    /**
     * Sets the value of the elpProcess property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeElpProcess }
     *     
     */
    public void setElpProcess(TypeElpProcess value) {
        this.elpProcess = value;
    }

}
