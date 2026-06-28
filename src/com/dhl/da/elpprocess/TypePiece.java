
package com.dhl.da.elpprocess;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypePiece complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypePiece">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;attribute name="PcsId" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_PcsId" />
 *       &lt;attribute name="DclW" type="{http://www.dhl.com/DA/ElpProcess}TypeMeasure" />
 *       &lt;attribute name="DclWgt" type="{http://www.dhl.com/DA/ElpProcess}TypeWeight" />
 *       &lt;attribute name="DclL" type="{http://www.dhl.com/DA/ElpProcess}TypeMeasure" />
 *       &lt;attribute name="DclH" type="{http://www.dhl.com/DA/ElpProcess}TypeMeasure" />
 *       &lt;attribute name="CDUom" type="{http://www.dhl.com/DA/ElpProcess}TypeCode3" />
 *       &lt;attribute name="CWgtUom" type="{http://www.dhl.com/DA/ElpProcess}TypeCode3" />
 *       &lt;attribute name="CaseId" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CaseId" />
 *       &lt;attribute name="OptionalSupplyId" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_OptionalSupplyId" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypePiece")
public class TypePiece {

    @XmlAttribute(name = "PcsId")
    protected String pcsId;
    @XmlAttribute(name = "DclW")
    protected BigDecimal dclW;
    @XmlAttribute(name = "DclWgt")
    protected BigDecimal dclWgt;
    @XmlAttribute(name = "DclL")
    protected BigDecimal dclL;
    @XmlAttribute(name = "DclH")
    protected BigDecimal dclH;
    @XmlAttribute(name = "CDUom")
    protected String cdUom;
    @XmlAttribute(name = "CWgtUom")
    protected String cWgtUom;
    @XmlAttribute(name = "CaseId")
    protected Integer caseId;
    @XmlAttribute(name = "OptionalSupplyId")
    protected String optionalSupplyId;

    /**
     * Gets the value of the pcsId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPcsId() {
        return pcsId;
    }

    /**
     * Sets the value of the pcsId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPcsId(String value) {
        this.pcsId = value;
    }

    /**
     * Gets the value of the dclW property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDclW() {
        return dclW;
    }

    /**
     * Sets the value of the dclW property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDclW(BigDecimal value) {
        this.dclW = value;
    }

    /**
     * Gets the value of the dclWgt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDclWgt() {
        return dclWgt;
    }

    /**
     * Sets the value of the dclWgt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDclWgt(BigDecimal value) {
        this.dclWgt = value;
    }

    /**
     * Gets the value of the dclL property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDclL() {
        return dclL;
    }

    /**
     * Sets the value of the dclL property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDclL(BigDecimal value) {
        this.dclL = value;
    }

    /**
     * Gets the value of the dclH property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getDclH() {
        return dclH;
    }

    /**
     * Sets the value of the dclH property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setDclH(BigDecimal value) {
        this.dclH = value;
    }

    /**
     * Gets the value of the cdUom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCDUom() {
        return cdUom;
    }

    /**
     * Sets the value of the cdUom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCDUom(String value) {
        this.cdUom = value;
    }

    /**
     * Gets the value of the cWgtUom property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCWgtUom() {
        return cWgtUom;
    }

    /**
     * Sets the value of the cWgtUom property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCWgtUom(String value) {
        this.cWgtUom = value;
    }

    /**
     * Gets the value of the caseId property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getCaseId() {
        return caseId;
    }

    /**
     * Sets the value of the caseId property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setCaseId(Integer value) {
        this.caseId = value;
    }

    /**
     * Gets the value of the optionalSupplyId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOptionalSupplyId() {
        return optionalSupplyId;
    }

    /**
     * Sets the value of the optionalSupplyId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOptionalSupplyId(String value) {
        this.optionalSupplyId = value;
    }

}
