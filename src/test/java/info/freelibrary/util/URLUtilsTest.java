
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

    /** A string with a space in it. */
    private static final String HELLO_WORLD = "hello world";

    /** The percent-encoded form of {@link #HELLO_WORLD}. */
    private static final String HELLO_WORLD_ENCODED = "hello%20world";

    /** A file URL for the local machine, with no path. */
    private static final String LOCALHOST_URL = "file://localhost";

    /** The percent-encoded form of "café". */
    private static final String CAFE_ENCODED = "caf%C3%A9";

    /**
     * Tests single-pass decoding of percent-encoded strings.
     */
    @Test
    public void testDecodeSinglePass() {
        assertEquals("../", URLUtils.decode(ENCODED_TRAVERSAL));
        assertEquals(HELLO_WORLD, URLUtils.decode(HELLO_WORLD_ENCODED));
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

    /**
     * Tests that {@link URLUtils#encode(String, boolean)} percent-encodes URL delimiters and non-ASCII characters.
     */
    @Test
    public void testEncode() {
        assertEquals("abc%2Fdef%3Fg%23h%5Bi%5D%40j", URLUtils.encode("abc/def?g#h[i]@j", false));
        assertEquals(CAFE_ENCODED, URLUtils.encode("caf\u00e9", true));
        assertEquals("100%25", URLUtils.encode("100%", true));
    }

    /**
     * Tests that {@link URLUtils#encode(String, boolean)} percent-encodes spaces and the other characters that a URI
     * can't contain, and leaves the characters that a URI path allows as they are.
     */
    @Test
    public void testEncodeCharactersNotAllowedInURI() {
        assertEquals(HELLO_WORLD_ENCODED, URLUtils.encode(HELLO_WORLD, true));
        assertEquals("a%22b%3Cc%3Ed%5Ce%5Ef%60g%7Bh%7Ci%7Dj", URLUtils.encode("a\"b<c>d\\e^f`g{h|i}j", true));
        assertEquals("%09%7F", URLUtils.encode("\t\u007f", true));
        final String allowed = "x!$&'()*,;=:-._~y";

        assertEquals(allowed, URLUtils.encode(allowed, true));
        assertEquals("%F0%9F%98%80", URLUtils.encode("\uD83D\uDE00", true));
        assertEquals(CAFE_ENCODED, URLUtils.encode("cafe\u0301", true));
    }

    /**
     * Tests that {@link URLUtils#encode(String, boolean)} can leave slashes unencoded.
     */
    @Test
    public void testEncodeIgnoringSlashes() {
        final String path = "a/b/c";

        assertEquals(path, URLUtils.encode(path, true));
    }

}
