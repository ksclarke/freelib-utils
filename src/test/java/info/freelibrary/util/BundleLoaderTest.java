
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Properties;
import java.util.ResourceBundle;
import java.util.function.Supplier;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests of {@link BundleLoader}.
 */
public class BundleLoaderTest {

    /** A message key that's in every test bundle. */
    private static final String GREETING = "greeting";

    /** The root bundle's greeting. */
    private static final String HELLO = "hello";

    /** The French greeting. */
    private static final String BONJOUR = "bonjour";

    /** The German greeting. */
    private static final String HALLO = "hallo";

    /** The XML format. */
    private static final String XML = "xml";

    /** The XML file extension. */
    private static final String XML_EXT = "." + XML;

    /** The properties file extension. */
    private static final String PROPERTIES_EXT = ".properties";

    /** A test bundle's base name. */
    private static final String BUNDLE = "bundle";

    /** The test's temporary directory, which is the context class loader's class path. */
    @TempDir
    private Path myTempDir;

    /** The default locale before the test. */
    private Locale myDefaultLocale;

    /**
     * Sets a known default locale, so the default locale fallback is predictable.
     */
    @BeforeEach
    public void setUp() {
        myDefaultLocale = Locale.getDefault();
        Locale.setDefault(Locale.GERMAN);
    }

    /**
     * Restores the default locale.
     */
    @AfterEach
    public void tearDown() {
        Locale.setDefault(myDefaultLocale);
    }

    /**
     * Tests that a more specific locale falls back to a less specific bundle, which falls back to the root bundle.
     *
     * @throws IOException If a test bundle can't be written
     */
    @Test
    public void testCandidateLocales() throws IOException {
        final String rootOnly = "root.only";

        writeXML(BUNDLE, GREETING, HELLO, rootOnly, rootOnly);
        writeXML(BUNDLE + "_fr", GREETING, BONJOUR);

        final ResourceBundle bundle = load(() -> BundleLoader.getBundle(BUNDLE, Locale.CANADA_FRENCH));

        assertEquals(BONJOUR, bundle.getString(GREETING));
        assertEquals(rootOnly, bundle.getString(rootOnly));
    }

    /**
     * Tests that the default locale's bundle is used before the root bundle.
     *
     * @throws IOException If a test bundle can't be written
     */
    @Test
    public void testDefaultLocaleBeforeRoot() throws IOException {
        writeXML(BUNDLE, GREETING, HELLO);
        writeXML(BUNDLE + "_de", GREETING, HALLO);

        assertEquals(HALLO, load(() -> BundleLoader.getBundle(BUNDLE, Locale.JAPAN)).getString(GREETING));
    }

    /**
     * Tests that the root bundle is used when no locale matches.
     *
     * @throws IOException If a test bundle can't be written
     */
    @Test
    public void testRootBundle() throws IOException {
        writeXML(BUNDLE, GREETING, HELLO);

        assertEquals(HELLO, load(() -> BundleLoader.getBundle(BUNDLE, Locale.JAPAN)).getString(GREETING));
    }

    /**
     * Tests that an XML bundle is preferred to a properties bundle, and that a properties bundle is read when it's the
     * only one.
     *
     * @throws IOException If a test bundle can't be written
     */
    @Test
    public void testFormats() throws IOException {
        final String propertiesOnly = "properties_only";
        final String properties = "properties";

        writeXML(BUNDLE, GREETING, XML);
        Files.writeString(myTempDir.resolve(BUNDLE + PROPERTIES_EXT), GREETING + '=' + properties);
        Files.writeString(myTempDir.resolve(propertiesOnly + PROPERTIES_EXT), GREETING + '=' + properties);

        assertEquals(XML, load(() -> BundleLoader.getBundle(BUNDLE, Locale.ROOT)).getString(GREETING));
        assertEquals(properties, load(() -> BundleLoader.getBundle(propertiesOnly, Locale.ROOT)).getString(GREETING));
    }

    /**
     * Tests that bundles are cached.
     *
     * @throws IOException If a test bundle can't be written
     */
    @Test
    public void testCache() throws IOException {
        writeXML(BUNDLE, GREETING, HELLO);

        load(() -> {
            assertSame(BundleLoader.getBundle(BUNDLE, Locale.ROOT), BundleLoader.getBundle(BUNDLE, Locale.ROOT));
            return null;
        });
    }

    /**
     * Tests that a bundle that can't be found throws the same exception as {@link ResourceBundle#getBundle(String)}.
     */
    @Test
    public void testMissingBundle() {
        final MissingResourceException details = assertThrows(MissingResourceException.class,
                () -> load(() -> BundleLoader.getBundle("no_such_bundle", Locale.ROOT)));

        assertEquals("no_such_bundle_", details.getClassName());
    }

    /**
     * Tests that a bundle that can't be read throws a {@link MissingResourceException} with the reason as its cause.
     *
     * @throws IOException If a test bundle can't be written
     */
    @Test
    public void testUnreadableBundle() throws IOException {
        Files.writeString(myTempDir.resolve(BUNDLE + XML_EXT), "<not-a-properties-file");

        final MissingResourceException details = assertThrows(MissingResourceException.class,
                () -> load(() -> BundleLoader.getBundle(BUNDLE, Locale.ROOT)));

        assertInstanceOf(IOException.class, details.getCause());
    }

    /**
     * Tests that the library's own class loader is used when there isn't a context class loader.
     */
    @Test
    public void testNoContextClassLoader() {
        final Thread thread = Thread.currentThread();
        final ClassLoader contextLoader = thread.getContextClassLoader();

        try {
            thread.setContextClassLoader(null);
            assertEquals("{}", BundleLoader.getBundle(MessageCodes.BUNDLE, Locale.ROOT).getString("UTIL-061"));
        } finally {
            thread.setContextClassLoader(contextLoader);
        }
    }

    /**
     * Runs the supplied code with the test's temporary directory as the context class loader.
     *
     * @param <T> The type of the code's result
     * @param aCode The code to run
     * @return The code's result
     * @throws IOException If the class loader can't be closed
     */
    private <T> T load(final Supplier<T> aCode) throws IOException {
        final Thread thread = Thread.currentThread();
        final ClassLoader contextLoader = thread.getContextClassLoader();

        try (URLClassLoader loader = new URLClassLoader(new URL[] { myTempDir.toUri().toURL() }, null)) {
            thread.setContextClassLoader(loader);
            return aCode.get();
        } finally {
            thread.setContextClassLoader(contextLoader);
        }
    }

    /**
     * Writes an XML bundle to the test's temporary directory.
     *
     * @param aBundleName A bundle name, including any locale
     * @param aEntries Alternating keys and values
     * @throws IOException If the bundle can't be written
     */
    private void writeXML(final String aBundleName, final String... aEntries) throws IOException {
        final Properties properties = new Properties();

        for (int index = 0; index < aEntries.length; index += 2) {
            properties.setProperty(aEntries[index], aEntries[index + 1]);
        }

        try (OutputStream outStream = Files.newOutputStream(myTempDir.resolve(aBundleName + XML_EXT))) {
            properties.storeToXML(outStream, null);
        }
    }
}
