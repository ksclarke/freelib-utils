
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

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

    /**
     * Tests converting file URLs in their different forms to files. The URLs are built from real files so the test
     * uses the platform's own path format (e.g., drive letters on Windows).
     *
     * @param aFileName The name of a file in the temporary directory
     * @param aTempDir A temporary directory
     * @throws MalformedURLException If a test URL is malformed
     */
    @ParameterizedTest
    @ValueSource(strings = { "example", "a b", "a+b" })
    public void testToFile(final String aFileName, @TempDir final File aTempDir) throws MalformedURLException {
        final File file = new File(aTempDir, aFileName).getAbsoluteFile();

        // The file:/path form
        assertEquals(file, URLUtils.toFile(file.toURI().toURL()));
        // The file:///path form
        assertEquals(file, URLUtils.toFile(file.toPath().toUri().toURL()));
        // The file://localhost/path form
        assertEquals(file, URLUtils.toFile(URI.create("file://localhost" + file.toURI().getRawPath()).toURL()));
    }

    /**
     * Tests that {@link URLUtils#toFile(URL)} keeps a URL's host, as in a UNC path (e.g., a Windows network share).
     *
     * @throws MalformedURLException If a test URL is malformed
     */
    @Test
    public void testToFileWithHost() throws MalformedURLException {
        assertEquals(new File("//server/share/a b"), URLUtils.toFile(URI.create("file://server/share/a%20b").toURL()));
        assertEquals(new File("//server"), URLUtils.toFile(URI.create("file://server").toURL()));
    }

    /**
     * Tests that {@link URLUtils#toFile(URL)} rejects null and non-file URLs.
     *
     * @throws MalformedURLException If a test URL is malformed
     */
    @Test
    public void testToFileInvalid() throws MalformedURLException {
        final URL httpURL = URI.create("http://example.com/").toURL();

        assertThrows(NullPointerException.class, () -> URLUtils.toFile(null));
        assertThrows(UnsupportedOperationException.class, () -> URLUtils.toFile(httpURL));
    }

    /**
     * Tests reading a URL's content into a string.
     *
     * @param aTempDir A temporary directory, created by JUnit and deleted afterwards
     * @throws IOException If the test file can't be written or read
     */
    @Test
    public void testToString(@TempDir final Path aTempDir) throws IOException {
        final String content = "line one\nline two\n";
        final Path file = Files.writeString(aTempDir.resolve("content.txt"), content, StandardCharsets.UTF_8);

        assertEquals(content, URLUtils.toString(file.toUri().toURL()));
    }

}
