
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import javax.xml.transform.TransformerException;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link XmlUtils}.
 */
public class XmlUtilsTest {

    /**
     * Tests normal XML formatting.
     *
     * @throws TransformerException If transforming valid XML fails
     */
    @Test
    public void testFormatValidXml() throws TransformerException {
        final String formatted = XmlUtils.format("<root><child>hello</child></root>");

        assertTrue(formatted.contains("<root>"));
        assertTrue(formatted.contains("<child>hello</child>"));
    }

    /**
     * Tests that {@link XmlUtils#format(String)} blocks external entity (XXE) resolution.
     */
    @Test
    public void testFormatRejectsExternalEntity() {
        final String xxeXml =
                "<!DOCTYPE root [<!ENTITY xxe SYSTEM \"file:///etc/passwd\">]><root>&xxe;</root>";

        try {
            XmlUtils.format(xxeXml);
            fail("Expected TransformerException when resolving external entity");
        } catch (final TransformerException expected) {
            assertTrue(expected.getMessage() != null);
        }
    }

}
