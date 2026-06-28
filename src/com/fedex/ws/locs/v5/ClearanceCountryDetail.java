
package com.fedex.ws.locs.v5;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * Specifies the special services supported at the clearance location for an individual destination country.
 * 
 * <p>Java class for ClearanceCountryDetail complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ClearanceCountryDetail">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ClearanceCountry" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SpecialServicesSupported" type="{http://fedex.com/ws/locs/v5}PackageSpecialServiceType" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClearanceCountryDetail", propOrder = {
    "clearanceCountry",
    "specialServicesSupported"
})
public class ClearanceCountryDetail {

    @XmlElement(name = "ClearanceCountry")
    protected String clearanceCountry;
    @XmlElement(name = "SpecialServicesSupported")
    protected List<PackageSpecialServiceType> specialServicesSupported;

    /**
     * Gets the value of the clearanceCountry property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClearanceCountry() {
        return clearanceCountry;
    }

    /**
     * Sets the value of the clearanceCountry property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClearanceCountry(String value) {
        this.clearanceCountry = value;
    }

    /**
     * Gets the value of the specialServicesSupported property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the specialServicesSupported property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSpecialServicesSupported().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PackageSpecialServiceType }
     * 
     * 
     */
    public List<PackageSpecialServiceType> getSpecialServicesSupported() {
        if (specialServicesSupported == null) {
            specialServicesSupported = new ArrayList<PackageSpecialServiceType>();
        }
        return this.specialServicesSupported;
    }

}
