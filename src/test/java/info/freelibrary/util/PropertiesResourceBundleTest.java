
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link PropertiesResourceBundle}.
 */
public class PropertiesResourceBundleTest {

    /**
     * Tests that {@link PropertiesResourceBundle} decodes UTF-8 properties streams properly.
     *
     * @throws IOException If reading the stream fails
     */
    @Test
    public void testUtf8Decoding() throws IOException {
        final String content = "greeting = caf\u00e9 \u2014 \u65e5\u672c\u8a9e\n";
        final ByteArrayInputStream stream = new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8));
        final PropertiesResourceBundle bundle = new PropertiesResourceBundle(stream);

        assertEquals("caf\u00e9 \u2014 \u65e5\u672c\u8a9e", bundle.getString("greeting"));
    }

}
