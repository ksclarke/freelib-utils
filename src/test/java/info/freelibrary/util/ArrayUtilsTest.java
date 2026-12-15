
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link ArrayUtils}.
 */
public class ArrayUtilsTest {

    /** A test value. */
    private static final String VALUE_A = "a";

    /** A second test value. */
    private static final String VALUE_B = "b";

    /**
     * Tests {@link ArrayUtils#equals(Object[], Object[])} with distinct arrays containing equal elements.
     */
    @Test
    public void testEqualsWithEqualContents() {
        assertTrue(ArrayUtils.equals(new String[]{VALUE_A, VALUE_B}, new String[]{VALUE_A, VALUE_B}));
        assertTrue(ArrayUtils.equals(new Integer[]{1, 2, 3}, new Integer[]{1, 2, 3}));
    }

    /**
     * Tests {@link ArrayUtils#equals(Object[], Object[])} with arrays containing different elements.
     */
    @Test
    public void testEqualsWithDifferentContents() {
        assertFalse(ArrayUtils.equals(new String[]{VALUE_A, VALUE_B}, new String[]{VALUE_A, "c"}));
        assertFalse(ArrayUtils.equals(new String[]{VALUE_A, VALUE_B}, new String[]{VALUE_A}));
    }

    /**
     * Tests {@link ArrayUtils#equals(Object[], Object[])} with null and empty arrays.
     */
    @Test
    public void testEqualsWithNullAndEmpty() {
        assertTrue(ArrayUtils.equals(null, null));
        assertTrue(ArrayUtils.equals(null, new String[0]));
        assertTrue(ArrayUtils.equals(new String[0], null));
        assertTrue(ArrayUtils.equals(new String[0], new String[0]));
        assertFalse(ArrayUtils.equals(null, new String[]{VALUE_A}));
        assertFalse(ArrayUtils.equals(new String[]{VALUE_A}, null));
    }

}
