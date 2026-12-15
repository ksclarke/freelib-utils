
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link LoggerFactory}.
 */
public class LoggerFactoryTest {

    /** A test message key in the default messages bundle. */
    private static final String DEFAULT_KEY = "test.default.key";

    /** The expected test message value. */
    private static final String DEFAULT_VALUE = "Default messages bundle works";

    /**
     * Tests {@link LoggerFactory#getLogger(Class)} uses the default "messages" bundle.
     */
    @Test
    public void testGetLoggerByClassDefaultBundle() {
        final Logger logger = LoggerFactory.getLogger(LoggerFactoryTest.class);

        assertNotNull(logger);
        assertEquals(DEFAULT_VALUE, logger.getMessage(DEFAULT_KEY));
    }

    /**
     * Tests {@link LoggerFactory#getLogger(String)} uses the default "messages" bundle.
     */
    @Test
    public void testGetLoggerByNameDefaultBundle() {
        final Logger logger = LoggerFactory.getLogger("info.freelibrary.util.LoggerFactoryTest");

        assertNotNull(logger);
        assertEquals(DEFAULT_VALUE, logger.getMessage(DEFAULT_KEY));
    }

    /**
     * Tests {@link LoggerFactory#getLogger(Class, String)} with an explicit bundle name.
     */
    @Test
    public void testGetLoggerByClassWithBundle() {
        final Logger logger = LoggerFactory.getLogger(LoggerFactoryTest.class, MessageCodes.BUNDLE);

        assertNotNull(logger);
    }

}
