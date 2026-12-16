
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/**
 * Tests for {@link DOMUtils}.
 */
public class DOMUtilsTest {

    /**
     * Tests {@link DOMUtils#toXML(org.w3c.dom.Node)}.
     *
     * @throws ParserConfigurationException If creating a DOM builder fails
     * @throws TransformerException If serializing the DOM fails
     */
    @Test
    public void testToXml() throws ParserConfigurationException, TransformerException {
        final DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        final Document doc = builder.newDocument();
        final Element root = doc.createElement("root");

        root.setTextContent("value");
        doc.appendChild(root);

        final String xml = DOMUtils.toXML(doc);

        assertTrue(xml.contains("<root>value</root>"));
    }

}
