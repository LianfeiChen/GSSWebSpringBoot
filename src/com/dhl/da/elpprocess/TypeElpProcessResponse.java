
package com.dhl.da.elpprocess;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeElpProcessResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeElpProcessResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Security" type="{http://www.dhl.com/DA/ElpProcess}TypeSecurity" form="qualified"/>
 *         &lt;element name="Command" type="{http://www.dhl.com/DA/ElpProcess}TypeCommand" form="qualified"/>
 *         &lt;element name="Data" type="{http://www.dhl.com/DA/ElpProcess}TypeResponse" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeElpProcessResponse", propOrder = {
    "security",
    "command",
    "data"
})
@XmlRootElement(name = "TypeElpProcessResponse")
public class TypeElpProcessResponse {

    @XmlElement(name = "Security", required = true)
    protected TypeSecurity security;
    @XmlElement(name = "Command", required = true)
    protected TypeCommand command;
    @XmlElement(name = "Data")
    protected List<TypeResponse> data;

    /**
     * Gets the value of the security property.
     * 
     * @return
     *     possible object is
     *     {@link TypeSecurity }
     *     
     */
    public TypeSecurity getSecurity() {
        return security;
    }

    /**
     * Sets the value of the security property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeSecurity }
     *     
     */
    public void setSecurity(TypeSecurity value) {
        this.security = value;
    }

    /**
     * Gets the value of the command property.
     * 
     * @return
     *     possible object is
     *     {@link TypeCommand }
     *     
     */
    public TypeCommand getCommand() {
        return command;
    }

    /**
     * Sets the value of the command property.
     * 
     * @param value
     *     allowed object is
     *     {@link TypeCommand }
     *     
     */
    public void setCommand(TypeCommand value) {
        this.command = value;
    }

    /**
     * Gets the value of the data property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the data property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypeResponse }
     * 
     * 
     */
    public List<TypeResponse> getData() {
        if (data == null) {
            data = new ArrayList<TypeResponse>();
        }
        return this.data;
    }

}
