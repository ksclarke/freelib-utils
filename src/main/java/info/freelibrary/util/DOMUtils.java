
package info.freelibrary.util;

import java.io.StringWriter;

import javax.xml.XMLConstants;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Node;

/**
 * Utilities for working with W3C DOMs.
 */
public final class DOMUtils {

    /**
     * Creates a new DOM utilities class.
     */
    private DOMUtils() {
        // This is intentionally left empty
    }

    /**
     * Returns an XML string representation of the supplied node.
     *
     * @param aNode A W3C node
     * @return An XML string representation of the supplied node
     * @throws TransformerException If there is trouble with the XSL transformation
     * @throws I18nRuntimeException If the node transformation isn't configured correctly
     */
    public static String toXML(final Node aNode) throws TransformerException {
        try {
            final TransformerFactory transFactory = TransformerFactory.newInstance();

            transFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            transFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, Constants.EMPTY);
            transFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_STYLESHEET, Constants.EMPTY);

            final Transformer transformer = transFactory.newTransformer();
            final StringWriter buffer = new StringWriter();
            final DOMSource domSource = new DOMSource(aNode);
            final StreamResult streamResult = new StreamResult(buffer);
            final String omitDeclaration = OutputKeys.OMIT_XML_DECLARATION;

            transformer.setOutputProperty(omitDeclaration, "yes");
            transformer.transform(domSource, streamResult);

            return buffer.toString();
        } catch (final TransformerConfigurationException details) {
            throw new I18nRuntimeException(details);
        }
    }

}
