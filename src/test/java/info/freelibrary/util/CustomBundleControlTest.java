package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.Locale;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests of the <code>XMLBundleControl</code> class.
 */
public class CustomBundleControlTest {

    /**
     * The logger for the test.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(CustomBundleControlTest.class, MessageCodes.BUNDLE);

    /**
     * A test bundle name.
     */
    private static final String BUNDLE_NAME = "test_freelib-utils_messages";

    /**
     * A constant for the XML format.
     */
    private static final String XML_FORMAT = "xml";

    /**
     * A custom bundle control.
     */
    private CustomBundleControl myControl;

    /**
     * Sets up the <code>XMLBundleControl</code> used in the tests.
     */
    @BeforeEach
    public void setup() {
        myControl = new CustomBundleControl();
    }

    /**
     * Tests {@link CustomBundleControl#getFormats(String)}.
     */
    @Test
    public void testGetFormatsString() {
        assertEquals(2, myControl.getFormats("yada").size());

        // If we request a null though we should get an exception
        assertThrows(NullPointerException.class, () -> myControl.getFormats(null).get(0),
                LOGGER.getMessage(MessageCodes.UTIL_059));
    }

    /**
     * Tests standard new bundle construction.
     */
    @Test
    public void newBundleStringLocaleStringClassLoaderBoolean() {
        final ClassLoader classLoader = getClass().getClassLoader();

        try {
            if (myControl.newBundle(BUNDLE_NAME, Locale.US, XML_FORMAT, classLoader, true) == null) {
                fail("Failed to get the en_US message bundle");
            }
        } catch (final Exception details) {
            fail(details.getMessage());
        }
    }

    /**
     * Tests newBundle with reload disabled returns the bundle when present and null when absent.
     *
     * @throws Exception If an unexpected error occurs
     */
    @Test
    public void newBundleWithoutReload() throws Exception {
        final ClassLoader classLoader = getClass().getClassLoader();

        assertNotNull(myControl.newBundle(BUNDLE_NAME, Locale.US, XML_FORMAT, classLoader, false));
        assertNull(myControl.newBundle(BUNDLE_NAME, Locale.JAPAN, XML_FORMAT, classLoader, false));
        assertNull(myControl.newBundle("nonexistent_bundle", Locale.US, XML_FORMAT, classLoader, false));
    }

    /**
     * Tests new bundle construction when a null is passed in as a name.
     */
    @Test
    public void newBundleWithNullBundleName() {
        final ClassLoader classLoader = getClass().getClassLoader();

        assertThrows(NullPointerException.class,
                () -> myControl.newBundle(null, Locale.US, XML_FORMAT, classLoader, true),
                LOGGER.getMessage(MessageCodes.UTIL_059));
    }

    /**
     * Tests new bundle construction when a null is passed in as a locale.
     */
    @Test
    public void newBundleWithNullLocale() {
        final ClassLoader classLoader = getClass().getClassLoader();

        assertThrows(NullPointerException.class,
                () -> myControl.newBundle(BUNDLE_NAME, null, XML_FORMAT, classLoader, true),
                LOGGER.getMessage(MessageCodes.UTIL_059));
    }

    /**
     * Tests new bundle construction when a null is passed in as a format.
     */
    @Test
    public void newBundleWithNullFormat() {
        final ClassLoader classLoader = getClass().getClassLoader();

        assertThrows(NullPointerException.class,
                () -> myControl.newBundle(BUNDLE_NAME, Locale.US, null, classLoader, true),
                LOGGER.getMessage(MessageCodes.UTIL_059));
    }

    /**
     * Tests new bundle construction when a null is passed in as a <code>ClassLoader</code>.
     */
    @Test
    public void newBundleWithNullClassLoader() {
        assertThrows(NullPointerException.class,
                () -> myControl.newBundle(BUNDLE_NAME, Locale.US, XML_FORMAT, null, true),
                LOGGER.getMessage(MessageCodes.UTIL_059));
    }

}
