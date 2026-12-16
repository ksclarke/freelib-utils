
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Tests of {@link ListUtils}.
 */
public class ListUtilsTest {

    /** A sample element string. */
    private static final String ELEM_A = "a";

    /** Another sample element string. */
    private static final String ELEM_B = "b";

    /**
     * Tests that two null lists are considered equal.
     */
    @Test
    public void testEqualsBothNull() {
        assertTrue(ListUtils.equals(null, null));
    }

    /**
     * Tests that null and empty lists are considered equal.
     */
    @Test
    public void testEqualsNullAndEmpty() {
        assertTrue(ListUtils.equals(null, Collections.emptyList()));
        assertTrue(ListUtils.equals(Collections.emptyList(), null));
    }

    /**
     * Tests that null and non-empty lists are not equal.
     */
    @Test
    public void testEqualsNullAndNonEmpty() {
        final List<String> list = List.of(ELEM_A);

        assertFalse(ListUtils.equals(null, list));
        assertFalse(ListUtils.equals(list, null));
    }

    /**
     * Tests element-wise equality for non-empty lists.
     */
    @Test
    public void testEqualsNonEmpty() {
        final List<String> first = List.of(ELEM_A, ELEM_B);
        final List<String> second = List.of(ELEM_A, ELEM_B);
        final List<String> different = List.of(ELEM_B, ELEM_A);

        assertTrue(ListUtils.equals(first, second));
        assertFalse(ListUtils.equals(first, different));
        assertFalse(ListUtils.equals(first, List.of(ELEM_A)));
    }

}
