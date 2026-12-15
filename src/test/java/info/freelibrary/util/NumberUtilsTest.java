
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link NumberUtils}.
 */
public class NumberUtilsTest {

    /**
     * Tests {@link NumberUtils#min(int...)} and {@link NumberUtils#max(int...)} with non-empty arrays.
     */
    @Test
    public void testMinMaxIntArray() {
        assertEquals(1, NumberUtils.min(new int[]{3, 1, 4, 2}));
        assertEquals(4, NumberUtils.max(new int[]{3, 1, 4, 2}));
    }

    /**
     * Tests {@link NumberUtils#min(long...)} and {@link NumberUtils#max(long...)} with non-empty arrays.
     */
    @Test
    public void testMinMaxLongArray() {
        assertEquals(1L, NumberUtils.min(new long[]{3L, 1L, 4L, 2L}));
        assertEquals(4L, NumberUtils.max(new long[]{3L, 1L, 4L, 2L}));
    }

    /**
     * Tests {@link NumberUtils#min(short...)} and {@link NumberUtils#max(short...)} with non-empty arrays.
     */
    @Test
    public void testMinMaxShortArray() {
        assertEquals((short) 1, NumberUtils.min(new short[]{3, 1, 4, 2}));
        assertEquals((short) 4, NumberUtils.max(new short[]{3, 1, 4, 2}));
    }

    /**
     * Tests {@link NumberUtils#min(byte...)} and {@link NumberUtils#max(byte...)} with non-empty arrays.
     */
    @Test
    public void testMinMaxByteArray() {
        assertEquals((byte) 1, NumberUtils.min(new byte[]{3, 1, 4, 2}));
        assertEquals((byte) 4, NumberUtils.max(new byte[]{3, 1, 4, 2}));
    }

    /**
     * Tests {@link NumberUtils#min(double...)} and {@link NumberUtils#max(double...)} with non-empty arrays.
     */
    @Test
    public void testMinMaxDoubleArray() {
        assertEquals(1.5, NumberUtils.min(new double[]{3.5, 1.5, 4.5}), 0.0);
        assertEquals(4.5, NumberUtils.max(new double[]{3.5, 1.5, 4.5}), 0.0);
    }

    /**
     * Tests {@link NumberUtils#min(float...)} and {@link NumberUtils#max(float...)} with non-empty arrays.
     */
    @Test
    public void testMinMaxFloatArray() {
        assertEquals(1.5f, NumberUtils.min(new float[]{3.5f, 1.5f, 4.5f}), 0.0f);
        assertEquals(4.5f, NumberUtils.max(new float[]{3.5f, 1.5f, 4.5f}), 0.0f);
    }

    /**
     * Tests {@link NumberUtils#min(int...)} with an empty array.
     */
    @Test
    public void testMinEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> NumberUtils.min(new int[0]));
    }

    /**
     * Tests {@link NumberUtils#max(int...)} with an empty array.
     */
    @Test
    public void testMaxEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> NumberUtils.max(new int[0]));
    }

    /**
     * Tests {@link NumberUtils#min(int...)} with a null array.
     */
    @Test
    public void testMinNullArray() {
        assertThrows(NullPointerException.class, () -> NumberUtils.min((int[]) null));
    }

}
