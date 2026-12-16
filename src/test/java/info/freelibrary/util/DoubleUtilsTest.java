
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Tests of {@link DoubleUtils}.
 */
public class DoubleUtilsTest {

    /**
     * Tests {@link DoubleUtils#requireValid(double)} with finite values.
     *
     * @param aValue A finite double value
     */
    @ParameterizedTest
    @ValueSource(doubles = { -42.5, -0.0, 0.0, 1.0, Double.MAX_VALUE })
    public void testRequireValidFinite(final double aValue) {
        assertEquals(aValue, DoubleUtils.requireValid(aValue));
    }

    /**
     * Tests {@link DoubleUtils#requireValid(double)} rejects NaN and infinities.
     *
     * @param aInvalid An invalid double value
     */
    @ParameterizedTest
    @ValueSource(doubles = { Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY })
    public void testRequireValidRejectsInvalid(final double aInvalid) {
        assertThrows(IllegalArgumentException.class, () -> DoubleUtils.requireValid(aInvalid));
    }

    /**
     * Tests {@link DoubleUtils#requireValidPositive(double)} with non-negative finite values.
     *
     * @param aValue A non-negative finite double value
     */
    @ParameterizedTest
    @ValueSource(doubles = { 0.0, 0.001, 42.5, Double.MAX_VALUE })
    public void testRequireValidPositiveValid(final double aValue) {
        assertEquals(aValue, DoubleUtils.requireValidPositive(aValue));
    }

    /**
     * Tests {@link DoubleUtils#requireValidPositive(double)} rejects negative values with a formatted message.
     */
    @Test
    public void testRequireValidPositiveRejectsNegative() {
        final IllegalArgumentException error =
                assertThrows(IllegalArgumentException.class, () -> DoubleUtils.requireValidPositive(-3.5));

        assertTrue(error.getMessage().contains("-3.5"));
    }

    /**
     * Tests {@link DoubleUtils#requireValidPositive(double)} rejects NaN and infinities.
     *
     * @param aInvalid An invalid double value
     */
    @ParameterizedTest
    @ValueSource(doubles = { Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY })
    public void testRequireValidPositiveRejectsInvalid(final double aInvalid) {
        assertThrows(IllegalArgumentException.class, () -> DoubleUtils.requireValidPositive(aInvalid));
    }

}
