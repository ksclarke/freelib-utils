package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.util.Locale;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link I18nRuntimeException}.
 */
public class I18nRuntimeExceptionTest {

    /** The test message bundle. */
    private static final String BUNDLE_NAME = "test_freelib-utils_messages";

    /** The default locale when the tests start, restored afterwards. */
    private static final Locale LOCALE = Locale.getDefault();

    /** A message key whose English value is "one". */
    private static final String TEST_ONE = "test.one";

    /** A message key whose value takes two arguments. */
    private static final String VALUE_TWO = "test.value.two";

    /** The English message for {@link #TEST_ONE}. */
    private static final String ONE = "one";

    /** The French message for {@link #TEST_ONE}. */
    private static final String UN = "un";

    /** The second argument used in the formatting tests. */
    private static final String TWO = "two";

    /** The English message for {@link #VALUE_TWO} with the test arguments. */
    private static final String ONE_AND_TWO = "one and two";

    /** The French message for {@link #VALUE_TWO} with the test arguments. */
    private static final String ONE_ET_TWO = "one et two";

    /** A message key that isn't in the bundle. */
    private static final String MISSING_KEY = "not a key";

    /** The cause used in the tests. */
    private static final IOException CAUSE = new IOException();

    /**
     * Sets a known default locale for the tests.
     */
    @BeforeEach
    public void setUp() {
        Locale.setDefault(Locale.US);
    }

    /**
     * Restores the original default locale.
     */
    @AfterEach
    public void tearDown() {
        Locale.setDefault(LOCALE);
    }

    /**
     * Tests the constructors that take no cause.
     */
    @Test
    public void testMessages() {
        assertNull(new I18nRuntimeException().getMessage());
        assertEquals(ONE, new I18nRuntimeException(BUNDLE_NAME, TEST_ONE).getMessage());
        assertEquals(UN, new I18nRuntimeException(Locale.FRENCH, BUNDLE_NAME, TEST_ONE).getMessage());
        assertEquals(ONE_AND_TWO, new I18nRuntimeException(BUNDLE_NAME, VALUE_TWO, ONE, TWO).getMessage());
        assertEquals(ONE_ET_TWO, new I18nRuntimeException(Locale.FRENCH, BUNDLE_NAME, VALUE_TWO, ONE, TWO)
                .getMessage());
    }

    /**
     * Tests the constructors that take a cause.
     */
    @Test
    public void testMessagesWithCause() {
        final I18nRuntimeException causeOnly = new I18nRuntimeException(CAUSE);
        final I18nRuntimeException simple = new I18nRuntimeException(CAUSE, BUNDLE_NAME, TEST_ONE);
        final I18nRuntimeException localized = new I18nRuntimeException(CAUSE, Locale.FRENCH, BUNDLE_NAME, TEST_ONE);
        final I18nRuntimeException formatted = new I18nRuntimeException(CAUSE, BUNDLE_NAME, VALUE_TWO, ONE, TWO);
        final I18nRuntimeException both =
                new I18nRuntimeException(CAUSE, Locale.FRENCH, BUNDLE_NAME, VALUE_TWO, ONE, TWO);

        assertSame(CAUSE, causeOnly.getCause());
        assertSame(CAUSE, simple.getCause());
        assertEquals(ONE, simple.getMessage());
        assertSame(CAUSE, localized.getCause());
        assertEquals(UN, localized.getMessage());
        assertSame(CAUSE, formatted.getCause());
        assertEquals(ONE_AND_TWO, formatted.getMessage());
        assertSame(CAUSE, both.getCause());
        assertEquals(ONE_ET_TWO, both.getMessage());
    }

    /**
     * Tests that a key that isn't in the bundle is used as the message (or the format pattern) itself.
     */
    @Test
    public void testMissingKey() {
        assertEquals(MISSING_KEY, new I18nRuntimeException(BUNDLE_NAME, MISSING_KEY).getMessage());
        assertEquals("missing value", new I18nRuntimeException(BUNDLE_NAME, "missing {}", "value").getMessage());
    }

    /**
     * Tests that a null bundle name or message key is rejected.
     */
    @Test
    public void testNullArguments() {
        assertThrows(NullPointerException.class, () -> new I18nRuntimeException(null, TEST_ONE));
        assertThrows(NullPointerException.class, () -> new I18nRuntimeException(BUNDLE_NAME, null));
    }
}
