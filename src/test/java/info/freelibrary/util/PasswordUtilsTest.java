
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Base64;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link PasswordUtils}.
 */
public class PasswordUtilsTest {

    /** A test password constant. */
    private static final String TEST_PASSWORD = "correct-horse-battery-staple";

    /**
     * Tests that {@link PasswordUtils#generateSalt()} generates unique 128-bit salts.
     */
    @Test
    public void testGenerateSalt() {
        final String first = PasswordUtils.generateSalt();
        final String second = PasswordUtils.generateSalt();

        assertNotEquals(first, second);
        assertEquals(16, Base64.getDecoder().decode(first).length);
        assertEquals(16, Base64.getDecoder().decode(second).length);
    }

    /**
     * Tests {@link PasswordUtils#hash(String, String)} and {@link PasswordUtils#verify(String, String, String)}.
     */
    @Test
    public void testHashAndVerify() {
        final String salt = PasswordUtils.generateSalt();
        final String hash = PasswordUtils.hash(TEST_PASSWORD, salt);

        assertEquals(32, Base64.getDecoder().decode(hash).length);
        assertTrue(PasswordUtils.verify(TEST_PASSWORD, salt, hash));
        assertFalse(PasswordUtils.verify("wrong-password", salt, hash));
        assertFalse(PasswordUtils.verify(TEST_PASSWORD, PasswordUtils.generateSalt(), hash));
    }

    /**
     * Tests that password and salt are not ambiguously concatenated.
     */
    @Test
    public void testNoConcatenationCollision() {
        assertNotEquals(PasswordUtils.hash("ab", "c"), PasswordUtils.hash("a", "bc"));
    }

    /**
     * Tests that an empty salt is rejected.
     */
    @Test
    public void testEmptySaltRejected() {
        assertThrows(IllegalArgumentException.class, () -> PasswordUtils.hash(TEST_PASSWORD, Constants.EMPTY));
    }

    /**
     * Tests that a null password is rejected.
     */
    @Test
    public void testNullPasswordRejected() {
        assertThrows(NullPointerException.class, () -> PasswordUtils.hash(null, PasswordUtils.generateSalt()));
    }

}
