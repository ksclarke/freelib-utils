
package info.freelibrary.util;

import java.io.StringReader;
import java.io.StringWriter;

import javax.xml.XMLConstants;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.sax.SAXSource;
import javax.xml.transform.stream.StreamResult;

import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/**
 * Utilities for working with XML.
 */
public final class XmlUtils {

    /**
     * The default indentation amount.
     */
    private static final int DEFAULT_INDENTATION = 2;

    /**
     * A constant for YES.
     */
    private static final String YES = "yes";

    /**
     * Utility classes have private constructors.
     */
    private XmlUtils() {
    }

    /**
     * Pretty prints the supplied XML string using a supplied indentation.
     *
     * @param aUnformattedXmlString An unformatted XML string
     * @param aIndentation An indentation count
     * @return A pretty printed XML string
     * @throws TransformerConfigurationException If there is trouble configuring the JDK XML transformer
     * @throws TransformerException If there is trouble transforming the supplied XML
     */
    public static String format(final String aUnformattedXmlString, final int aIndentation)
            throws TransformerConfigurationException, TransformerException {
        final Source xmlInput = new SAXSource(getXMLReader(), new InputSource(new StringReader(aUnformattedXmlString)));
        final StringWriter stringWriter = new StringWriter();
        final StreamResult xmlOutput = new StreamResult(stringWriter);
        final TransformerFactory transformerFactory = TransformerFactory.newInstance();
        final Transformer transformer;

        transformerFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        transformerFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, Constants.EMPTY);
        transformerFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_STYLESHEET, Constants.EMPTY);
        transformerFactory.setAttribute("indent-number", aIndentation);
        transformer = transformerFactory.newTransformer();
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, YES);
        transformer.setOutputProperty(OutputKeys.INDENT, YES);
        transformer.transform(xmlInput, xmlOutput);

        return xmlOutput.getWriter().toString();
    }

    /**
     * Gets a secure XML reader for the input. Parsing errors are reported only by the exception that's thrown; the
     * JDK's default error handler would also print them to standard error.
     *
     * @return An XML reader
     * @throws TransformerConfigurationException If there is trouble configuring the JDK XML parser
     */
    private static XMLReader getXMLReader() throws TransformerConfigurationException {
        final SAXParserFactory parserFactory = SAXParserFactory.newInstance();

        try {
            final XMLReader reader;

            parserFactory.setNamespaceAware(true);
            parserFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            reader = parserFactory.newSAXParser().getXMLReader();
            reader.setProperty(XMLConstants.ACCESS_EXTERNAL_DTD, Constants.EMPTY);
            reader.setErrorHandler(new DefaultHandler()); // Throws on fatal errors without printing anything

            return reader;
        } catch (final ParserConfigurationException | SAXException details) {
            throw new TransformerConfigurationException(details);
        }
    }

    /**
     * Pretty prints the supplied XML string using a default indentation of two spaces.
     *
     * @param aUnformattedXmlString An unformatted XML string
     * @return A pretty printed XML string
     * @throws TransformerConfigurationException If there is trouble configuring the JDK XML transformer
     * @throws TransformerException If there is trouble transforming the supplied XML
     */
    public static String format(final String aUnformattedXmlString)
            throws TransformerConfigurationException, TransformerException {
        return format(aUnformattedXmlString, DEFAULT_INDENTATION);
    }
}
