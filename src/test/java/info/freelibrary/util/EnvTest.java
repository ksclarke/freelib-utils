
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ch.qos.logback.classic.Level;

/**
 * Tests of {@link Env}. The expected warnings are captured and checked instead of being written to the build output.
 */
public class EnvTest {

    /** An environment variable name guaranteed not to exist. */
    private static final String MISSING_VAR = "FREELIB_UTILS_NONEXISTENT_ENV_VAR_987654321";

    /** The standard PATH environment variable name. */
    private static final String PATH_VAR = "PATH";

    /** A default fallback string value. */
    private static final String FALLBACK = "fallback";

    /** An error message used when a required environment variable is missing. */
    private static final String MISSING_MESSAGE = "Missing required env var";

    /** Captures the warnings {@link Env} logs. */
    private LogCapture myLogs;

    /**
     * Starts capturing what {@link Env} logs.
     */
    @BeforeEach
    public void setUp() {
        myLogs = new LogCapture(Env.class);
    }

    /**
     * Stops capturing what {@link Env} logs.
     */
    @AfterEach
    public void tearDown() {
        myLogs.close();
    }

    /**
     * Tests {@link Env#get(String, String)} returns the fallback when the variable is missing.
     */
    @Test
    public void testGetStringFallback() {
        assertEquals(FALLBACK, Env.get(MISSING_VAR, FALLBACK));
    }

    /**
     * Tests {@link Env#get(String, String)} returns the existing environment value when set.
     */
    @Test
    public void testGetStringExisting() {
        final String path = System.getenv(PATH_VAR);

        if (path != null && !path.isBlank()) {
            assertEquals(path.trim(), Env.get(PATH_VAR, FALLBACK));
        }
    }

    /**
     * Tests {@link Env#get(String, int)} returns the fallback when missing or non-numeric.
     */
    @Test
    public void testGetIntFallbackAndNonNumeric() {
        assertEquals(42, Env.get(MISSING_VAR, 42));

        if (System.getenv(PATH_VAR) != null) {
            assertEquals(99, Env.get(PATH_VAR, 99));
            assertWarned();
        }
    }

    /**
     * Tests {@link Env#get(String, float)} returns the fallback when missing or non-numeric.
     */
    @Test
    public void testGetFloatFallbackAndNonNumeric() {
        assertEquals(3.5f, Env.get(MISSING_VAR, 3.5f));

        if (System.getenv(PATH_VAR) != null) {
            assertEquals(7.25f, Env.get(PATH_VAR, 7.25f));
            assertWarned();
        }
    }

    /**
     * Tests {@link Env#getOrFail(String, String)} throws {@link NullPointerException} with the supplied message.
     */
    @Test
    public void testGetOrFailMissing() {
        final NullPointerException error =
                assertThrows(NullPointerException.class, () -> Env.getOrFail(MISSING_VAR, MISSING_MESSAGE));

        assertEquals(MISSING_MESSAGE, error.getMessage());
    }

    /**
     * Tests {@link Env#getOrFail(String, String)} returns the value when present.
     */
    @Test
    public void testGetOrFailExisting() {
        if (System.getenv(PATH_VAR) != null) {
            assertNotNull(Env.getOrFail(PATH_VAR, "PATH must be set"));
        }
    }

    /**
     * Checks that {@link Env} logged a single warning about a value that didn't match the expected type.
     */
    private void assertWarned() {
        assertEquals(List.of(Level.WARN), myLogs.getLevels());
    }
}
