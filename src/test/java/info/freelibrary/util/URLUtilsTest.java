
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link URLUtils}.
 */
public class URLUtilsTest {

    /** A single-encoded path traversal sequence. */
    private static final String ENCODED_TRAVERSAL = "%2e%2e%2f";

    /**
     * Tests single-pass decoding of percent-encoded strings.
     */
    @Test
    public void testDecodeSinglePass() {
        assertEquals("../", URLUtils.decode(ENCODED_TRAVERSAL));
        assertEquals("hello world", URLUtils.decode("hello%20world"));
    }

    /**
     * Tests that {@link URLUtils#decode(String)} does not iteratively decode double-encoded sequences.
     */
    @Test
    public void testDecodeDoesNotDoubleDecode() {
        assertEquals(ENCODED_TRAVERSAL, URLUtils.decode("%252e%252e%252f"));
        assertEquals("%23", URLUtils.decode("%2523"));
    }

    /**
     * Tests that literal unescaped percent characters are preserved.
     */
    @Test
    public void testDecodePreservesLiteralPercent() {
        final String literal = "100% pure";

        assertEquals(literal, URLUtils.decode(literal));
    }

    /**
     * Tests that an unsupported encoding throws {@link UnsupportedEncodingI18nException}.
     */
    @Test
    public void testDecodeInvalidEncoding() {
        assertThrows(UnsupportedEncodingI18nException.class, () -> URLUtils.decode("hello", "NO_SUCH_ENCODING"));
    }

}
