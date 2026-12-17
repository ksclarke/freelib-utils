
package info.freelibrary.util;

import static info.freelibrary.util.Constants.PLUS;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;
import java.util.regex.Pattern;

import info.freelibrary.util.warnings.PMD;

/**
 * Utilities to assist with working with URLs.
 */
public final class URLUtils {

    /**
     * A file protocol constant.
     */
    private static final String FILE_PROTOCOL = "file";

    /**
     * The logger used by URLUtils.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(URLUtils.class, MessageCodes.BUNDLE);

    /**
     * The OS name from its system property.
     */
    private static final String OS = System.getProperty("os.name");

    /**
     * The host name that refers to the local machine.
     */
    private static final String LOCALHOST = "localhost";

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
     * A simple URL protocol delimiter.
     */
    private static final String SIMPLE_PREFIX = FILE_PROTOCOL + ":/";

    /**
     * A full URL protocol delimiter.
     */
    private static final String STANDARD_PREFIX = SIMPLE_PREFIX + "/";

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

    /**
     * Takes a URL and converts it to a File. This attempts to deal with Windows UNC format specific problems,
     * specifically files located on network shares and different drives. If the URL has no host, or its host is
     * <code>localhost</code>, only the URL's path is used to construct the file. Otherwise, the host is prefixed
     * before the path, as in a UNC path: <code>file://server/share/file</code> becomes <code>//server/share/file</code>
     * (<code>\\server\share\file</code> on Windows). Platforms without UNC paths reduce the leading slashes to one.
     *
     * @param aURL a URL object that uses protocol "file"
     * @return A File that corresponds to the URL's location
     * @throws UnsupportedEncodingI18nException If the JVM doesn't support UTF-8
     * @throws UnsupportedOperationException If the supplied URL doesn't use the file protocol
     */
    @SuppressWarnings(PMD.CYCLOMATIC_COMPLEXITY)
    public static File toFile(final URL aURL) {
        Objects.requireNonNull(aURL, LOGGER.getI18n(MessageCodes.UTIL_031));

        if (!FILE_PROTOCOL.equals(aURL.getProtocol())) {
            throw new UnsupportedOperationException(LOGGER.getI18n(MessageCodes.UTIL_030));
        }

        String string = aURL.toExternalForm();

        // An invalid URL created using file.toURL() or file.toURI().toURL() on a specific version of Java 5 on Mac
        if (string.contains(PLUS)) {
            string = string.replace(PLUS, "%2B");
        }

        try {
            string = URLDecoder.decode(string, StandardCharsets.UTF_8.name());
        } catch (final UnsupportedEncodingException details) {
            throw new UnsupportedEncodingI18nException(details, MessageCodes.UTIL_029);
        }

        final String authority = aURL.getAuthority();
        final String path3;

        if (authority != null && !authority.isEmpty() && string.startsWith(STANDARD_PREFIX)) {
            path3 = getHostPath(string);
        } else if (OS.toUpperCase(Locale.US).contains("WINDOWS") && string.startsWith(STANDARD_PREFIX)) {
            path3 = string.substring(STANDARD_PREFIX.length() - 2);
        } else if (string.startsWith(STANDARD_PREFIX)) {
            path3 = string.substring(STANDARD_PREFIX.length());
        } else if (string.startsWith(SIMPLE_PREFIX)) {
            path3 = string.substring(SIMPLE_PREFIX.length() - 1);
        } else { // A relative path, which can't have a host
            path3 = aURL.getPath().replace("%20", " ");
        }

        return new File(path3);
    }

    /**
     * Returns the contents of the supplied URL as a string.
     *
     * @param aURL A URL
     * @return The contents of the supplied URL as a string
     * @throws IOException If there is a problem reading the URL's contents
     */
    public static String toString(final URL aURL) throws IOException {
        try (Scanner scanner = new Scanner(aURL.openStream(), StandardCharsets.UTF_8.name())) {
            return scanner.useDelimiter("\\A").next();
        }
    }

    /**
     * Gets the path of a decoded file URL that has a host (e.g., <code>file://server/share/file</code>). A network
     * share's host stays in the path, as in a UNC path (<code>//server/share/file</code>); <code>localhost</code> is
     * the same as no host at all.
     *
     * @param aDecodedURL A decoded file URL that starts with <code>file://</code> and a host
     * @return The path for the URL's file
     */
    private static String getHostPath(final String aDecodedURL) {
        final int pathStart = aDecodedURL.indexOf('/', STANDARD_PREFIX.length());
        final int hostEnd = pathStart == -1 ? aDecodedURL.length() : pathStart;
        final String host = aDecodedURL.substring(STANDARD_PREFIX.length(), hostEnd);
        final String path = aDecodedURL.substring(hostEnd);

        return LOCALHOST.equalsIgnoreCase(host) ? path : "//" + host + path;
    }
}
