
package com.dhl.dhlexpresseurope.elp.elpprocessing;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;
import com.dhl.da.elpprocess.TypeElpProcess;
import com.dhl.da.elpprocess.TypeElpProcessResponse;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.dhl.dhlexpresseurope.elp.elpprocessing package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _ElpProcessResponse_QNAME = new QName("http://www.dhl.com/DHLExpressEurope/ELP/ElpProcessing.wsdl", "ElpProcessResponse");
    private final static QName _ElpProcess_QNAME = new QName("http://www.dhl.com/DHLExpressEurope/ELP/ElpProcessing.wsdl", "ElpProcess");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.dhl.dhlexpresseurope.elp.elpprocessing
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TypeElpProcessResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.dhl.com/DHLExpressEurope/ELP/ElpProcessing.wsdl", name = "ElpProcessResponse")
    public JAXBElement<TypeElpProcessResponse> createElpProcessResponse(TypeElpProcessResponse value) {
        return new JAXBElement<TypeElpProcessResponse>(_ElpProcessResponse_QNAME, TypeElpProcessResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TypeElpProcess }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.dhl.com/DHLExpressEurope/ELP/ElpProcessing.wsdl", name = "ElpProcess")
    public JAXBElement<TypeElpProcess> createElpProcess(TypeElpProcess value) {
        return new JAXBElement<TypeElpProcess>(_ElpProcess_QNAME, TypeElpProcess.class, null, value);
    }

}
