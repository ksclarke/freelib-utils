
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.InvalidPropertiesFormatException;

import org.junit.jupiter.api.Test;

/**
 * Tests of {@link XMLResourceBundle}.
 */
public class XMLResourceBundleTest {

    /** A sample XML properties bundle with UTF-8 and placeholder entries. */
    private static final String SAMPLE_XML = """
            <?xml version="1.0" encoding="UTF-8"?>
            <!DOCTYPE properties SYSTEM "http://java.sun.com/dtd/properties.dtd">
            <properties>
                <entry key="greeting">Hello, {}!</entry>
                <entry key="pair">{} and {}</entry>
                <entry key="utf8">Caf\u00e9 \u2615</entry>
            </properties>
            """;

    /** The greeting bundle key. */
    private static final String GREETING_KEY = "greeting";

    /**
     * Tests loading entries, UTF-8 decoding, key counting, and formatting overloads from XML.
     *
     * @throws IOException If loading the XML fails
     */
    @Test
    public void testLoadAndFormatEntries() throws IOException {
        try (InputStream stream = new ByteArrayInputStream(SAMPLE_XML.getBytes(StandardCharsets.UTF_8))) {
            final XMLResourceBundle bundle = new XMLResourceBundle(stream);
            final File file = new File("sample.txt");

            assertEquals(3, bundle.countKeys());
            assertTrue(bundle.containsKey(GREETING_KEY));
            assertFalse(bundle.containsKey("missing"));
            assertEquals("Caf\u00e9 \u2615", bundle.get("utf8"));
            assertEquals("Hello, world!", bundle.get(GREETING_KEY, "world"));
            assertEquals("one and two", bundle.get("pair", "one", "two"));
            assertEquals("Hello, 42!", bundle.get(GREETING_KEY, Integer.valueOf(42)));
            assertEquals("Hello, " + file.getAbsolutePath() + "!", bundle.get(GREETING_KEY, file));
        }
    }

    /**
     * Tests that malformed XML throws an {@link InvalidPropertiesFormatException}.
     */
    @Test
    public void testInvalidXmlThrows() {
        final byte[] bytes = "<not-a-properties-doc/>".getBytes(StandardCharsets.UTF_8);

        assertThrows(InvalidPropertiesFormatException.class,
                () -> new XMLResourceBundle(new ByteArrayInputStream(bytes)));
    }

}
