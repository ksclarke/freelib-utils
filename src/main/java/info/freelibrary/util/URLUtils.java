
package info.freelibrary.util;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.regex.Pattern;

/**
 * Utilities to assist with working with URLs.
 */
public final class URLUtils {

    /**
     * The logger used by URLUtils.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(URLUtils.class, MessageCodes.BUNDLE);

    /**
     * The digits used in percent-encoding.
     */
    private static final String HEX_DIGITS = "0123456789ABCDEF";

    /**
     * The ASCII characters that {@link #encode(String, boolean)} leaves as they are: the unreserved characters, and the
     * delimiters that are allowed in a URI path, except for '@'.
     */
    private static final String UNENCODED =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-._~!$&'()*+,;=:";

    /**
     * An encoded percent constant.
     */
    private static final String PERCENT = "%25";

    /**
     * A pattern matching literal '%' characters not followed by two hex digits.
     */
    private static final Pattern UNESCAPED_PERCENT = Pattern.compile("%(?![0-9a-fA-F]{2})");

    /**
     * Creates a new URL utilities instance.
     */
    private URLUtils() {
        // This intentionally left empty.
    }

    /**
     * Decodes a percent-encoded path in a single pass.
     *
     * @param aString An encoded path
     * @return A decoded path
     */
    public static String decode(final String aString) {
        return decode(aString, StandardCharsets.UTF_8.name());
    }

    /**
     * Decodes a percent-encoded path in a single pass.
     *
     * @param aURL An encoded URL String
     * @param aEncoding A character encoding to use for the string decoding
     * @return A decoded URL String
     * @throws UnsupportedEncodingI18nException If the JVM doesn't support the supplied encoding
     */
    public static String decode(final String aURL, final String aEncoding) {
        final String sanitized = UNESCAPED_PERCENT.matcher(aURL).replaceAll(PERCENT);
        final String decodedString;

        try {
            // Java's URLDecoder needs a little help with occurrences of '%' that aren't percent escaped values
            decodedString = URLDecoder.decode(sanitized, aEncoding);
        } catch (final UnsupportedEncodingException details) {
            throw new UnsupportedEncodingI18nException(details, aEncoding);
        }

        if (LOGGER.isDebugEnabled() && !aURL.equals(decodedString)) {
            LOGGER.debug(MessageCodes.UTIL_048, aURL, decodedString);
        }

        return decodedString;
    }

    /**
     * Percent-encodes supplied string after decoding it once first. Letters, digits, and the characters
     * <code>-._~!$&amp;'()*+,;=:</code> are left as they are; slashes are too if <code>aIgnoreSlashFlag</code> is
     * true. Every other character (including spaces, other delimiters, and non-ASCII characters) is percent-encoded
     * as UTF-8, after the string is normalized to Unicode Normalization Form C.
     *
     * @param aString The string to encode
     * @param aIgnoreSlashFlag Whether slashes should be left unencoded
     * @return The percent-encoded string
     */
    public static String encode(final String aString, final boolean aIgnoreSlashFlag) {
        final String decoded = Normalizer.normalize(decode(aString), Normalizer.Form.NFC);
        final StringBuilder builder = new StringBuilder(decoded.length());

        decoded.codePoints().forEach(codePoint -> {
            if (codePoint < 128 && UNENCODED.indexOf(codePoint) != -1 || aIgnoreSlashFlag && codePoint == '/') {
                builder.append((char) codePoint);
            } else {
                for (final byte octet : Character.toString(codePoint).getBytes(StandardCharsets.UTF_8)) {
                    builder.append('%').append(HEX_DIGITS.charAt(octet >> 4 & 0xF))
                            .append(HEX_DIGITS.charAt(octet & 0xF));
                }
            }
        });

        return builder.toString();
    }

}
