
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Tests for {@link NumberUtils}.
 */
public class NumberUtilsTest {

    /** A hexadecimal number with a 0x prefix. */
    private static final String HEX = "0x1F";

    /** An octal number. */
    private static final String OCTAL = "017";

    /** A decimal number with a fractional part. */
    private static final String DECIMAL = "1.5";

    /** A decimal number that needs rounding at two decimal places. */
    private static final String ROUNDABLE = "1.555";

    /** A whole number one larger than {@link Long#MAX_VALUE}. */
    private static final String OVER_LONG = "9223372036854775808";

    /** A whole number. */
    private static final String WHOLE = "123";

    /** A string that isn't a number. */
    private static final String NOT_A_NUMBER = "abc";

    /** A blank (whitespace-only) string. */
    private static final String BLANK = "  ";

    /** A long value with a type suffix. */
    private static final String LONG_SUFFIX = "123L";

    /** A float value with a type suffix. */
    private static final String FLOAT_SUFFIX = "1.5f";

    /** A number in exponential notation. */
    private static final String EXPONENT = "1e3";

    /** The value 31, which is 0x1F in hexadecimal. */
    private static final int THIRTY_ONE = 31;

    /** The value 15, which is 017 in octal. */
    private static final int FIFTEEN = 15;

    /** A whole number value. */
    private static final int ONE_TWENTY_THREE = 123;

    /** A default value used in the conversion tests. */
    private static final int DEFAULT = 5;

    /** A default floating point value used in the conversion tests. */
    private static final double DEFAULT_DOUBLE = 2.5d;

    /** The delta used when comparing floating point values. */
    private static final double DELTA = 0.0d;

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

    /**
     * Tests that {@link NumberUtils#createNumber(String)} picks the smallest type that holds a whole number.
     */
    @Test
    public void testCreateNumberWholeNumbers() {
        assertEquals(ONE_TWENTY_THREE, NumberUtils.createNumber(WHOLE));
        assertEquals(-ONE_TWENTY_THREE, NumberUtils.createNumber("-123"));
        assertEquals(12, NumberUtils.createNumber("+12"));
        assertEquals(2_147_483_648L, NumberUtils.createNumber("2147483648"));
        assertEquals(new BigInteger(OVER_LONG), NumberUtils.createNumber(OVER_LONG));
        assertEquals(Long.valueOf(ONE_TWENTY_THREE), NumberUtils.createNumber(LONG_SUFFIX));
        assertEquals(Long.valueOf(ONE_TWENTY_THREE), NumberUtils.createNumber("123l"));
    }

    /**
     * Tests that {@link NumberUtils#createNumber(String)} understands hexadecimal and octal prefixes.
     */
    @Test
    public void testCreateNumberHexAndOctal() {
        assertEquals(THIRTY_ONE, NumberUtils.createNumber(HEX));
        assertEquals(-THIRTY_ONE, NumberUtils.createNumber("-0x1F"));
        assertEquals(THIRTY_ONE, NumberUtils.createNumber("#1F"));
        assertEquals(FIFTEEN, NumberUtils.createNumber(OCTAL));
    }

    /**
     * Tests that {@link NumberUtils#createNumber(String)} creates floating point types from decimals and suffixes.
     */
    @Test
    public void testCreateNumberDecimals() {
        assertEquals(1.5f, NumberUtils.createNumber(DECIMAL));
        assertEquals(1.5f, NumberUtils.createNumber(FLOAT_SUFFIX));
        assertEquals(1.5d, NumberUtils.createNumber("1.5d"));
        assertEquals(1.5d, NumberUtils.createNumber("1.5D"));
        assertEquals(1000.0f, NumberUtils.createNumber(EXPONENT));
        assertEquals(-0.5f, NumberUtils.createNumber("-.5"));
        assertInstanceOf(BigDecimal.class, NumberUtils.createNumber("1.0E400"));
    }

    /**
     * Tests that {@link NumberUtils#createNumber(String)} and {@link NumberUtils#createBigInteger(String)} reject a
     * second sign, whether right after the first one or after a hex or octal prefix.
     *
     * @param aNumber A number with a misplaced sign
     */
    @ParameterizedTest
    @ValueSource(strings = { "--1", "-+1", "+-1", "++1", "0x-1F", "-0x-1F", "#-1F", "0-7" })
    public void testCreateNumberRejectsSecondSign(final String aNumber) {
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber(aNumber));
        assertThrows(NumberFormatException.class, () -> NumberUtils.createBigInteger(aNumber));
    }

    /**
     * Tests how {@link NumberUtils#createNumber(String)} handles null, blank, and invalid input.
     */
    @Test
    public void testCreateNumberInvalid() {
        assertNull(NumberUtils.createNumber(null));
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber(BLANK));
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber(NOT_A_NUMBER));
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("1.2.3"));
        assertThrows(NumberFormatException.class, () -> NumberUtils.createNumber("1e"));
    }

    /**
     * Tests the type-specific create methods, including their null handling.
     */
    @Test
    public void testCreateTypedNumbers() {
        assertEquals(new BigDecimal(DECIMAL), NumberUtils.createBigDecimal(DECIMAL));
        assertNull(NumberUtils.createBigDecimal(null));
        assertThrows(NumberFormatException.class, () -> NumberUtils.createBigDecimal(BLANK));
        assertEquals(BigInteger.valueOf(THIRTY_ONE), NumberUtils.createBigInteger(HEX));
        assertEquals(BigInteger.valueOf(-THIRTY_ONE), NumberUtils.createBigInteger("-#1F"));
        assertEquals(BigInteger.valueOf(FIFTEEN), NumberUtils.createBigInteger(OCTAL));
        assertEquals(BigInteger.valueOf(DEFAULT), NumberUtils.createBigInteger("+5"));
        assertNull(NumberUtils.createBigInteger(null));
        assertEquals(1.5d, NumberUtils.createDouble(DECIMAL));
        assertNull(NumberUtils.createDouble(null));
        assertEquals(1.5f, NumberUtils.createFloat(DECIMAL));
        assertNull(NumberUtils.createFloat(null));
        assertEquals(THIRTY_ONE, NumberUtils.createInteger(HEX));
        assertNull(NumberUtils.createInteger(null));
        assertEquals(Long.valueOf(THIRTY_ONE), NumberUtils.createLong(HEX));
        assertNull(NumberUtils.createLong(null));
    }

    /**
     * Tests {@link NumberUtils#isCreatable(String)}.
     */
    @Test
    public void testIsCreatable() {
        assertTrue(NumberUtils.isCreatable(WHOLE));
        assertTrue(NumberUtils.isCreatable("+123"));
        assertTrue(NumberUtils.isCreatable(EXPONENT));
        assertTrue(NumberUtils.isCreatable(HEX));
        assertTrue(NumberUtils.isCreatable(FLOAT_SUFFIX));
        assertTrue(NumberUtils.isCreatable(LONG_SUFFIX));
        assertFalse(NumberUtils.isCreatable(null));
        assertFalse(NumberUtils.isCreatable(""));
        assertFalse(NumberUtils.isCreatable(NOT_A_NUMBER));
        assertFalse(NumberUtils.isCreatable(" 1"));
        assertFalse(NumberUtils.isCreatable("."));
    }

    /**
     * Tests {@link NumberUtils#isParsable(String)}, which accepts only what Java's own parse methods accept.
     */
    @Test
    public void testIsParsable() {
        assertTrue(NumberUtils.isParsable(WHOLE));
        assertTrue(NumberUtils.isParsable("-12"));
        assertTrue(NumberUtils.isParsable(DECIMAL));
        assertFalse(NumberUtils.isParsable("+7"));
        assertFalse(NumberUtils.isParsable("2e3"));
        assertFalse(NumberUtils.isParsable("0x2F"));
        assertFalse(NumberUtils.isParsable("1."));
        assertFalse(NumberUtils.isParsable(null));
    }

    /**
     * Tests {@link NumberUtils#isNumeric(CharSequence)}, which accepts only Unicode digits.
     */
    @Test
    public void testIsNumeric() {
        assertTrue(NumberUtils.isNumeric("456"));
        assertTrue(NumberUtils.isNumeric("\u0661\u0662"));
        assertFalse(NumberUtils.isNumeric("-456"));
        assertFalse(NumberUtils.isNumeric("12.3"));
        assertFalse(NumberUtils.isNumeric("1 2"));
        assertFalse(NumberUtils.isNumeric(""));
        assertFalse(NumberUtils.isNumeric(null));
    }

    /**
     * Tests the to-primitive conversions and their default values.
     */
    @Test
    public void testToPrimitives() {
        assertEquals(12, NumberUtils.toInt("12"));
        assertEquals(0, NumberUtils.toInt(NOT_A_NUMBER));
        assertEquals(DEFAULT, NumberUtils.toInt(null, DEFAULT));
        assertEquals(34L, NumberUtils.toLong("34"));
        assertEquals(0L, NumberUtils.toLong(null));
        assertEquals((short) 56, NumberUtils.toShort("56"));
        assertEquals((short) DEFAULT, NumberUtils.toShort(NOT_A_NUMBER, (short) DEFAULT));
        assertEquals((byte) 78, NumberUtils.toByte("78"));
        assertEquals((byte) 0, NumberUtils.toByte("300"));
        assertEquals((byte) DEFAULT, NumberUtils.toByte(null, (byte) DEFAULT));
        assertEquals(1.5f, NumberUtils.toFloat(DECIMAL), DELTA);
        assertEquals((float) DEFAULT_DOUBLE, NumberUtils.toFloat(NOT_A_NUMBER, (float) DEFAULT_DOUBLE), DELTA);
        assertEquals(1.5d, NumberUtils.toDouble("+1.5"), DELTA);
        assertEquals(DEFAULT_DOUBLE, NumberUtils.toDouble((String) null, DEFAULT_DOUBLE), DELTA);
        assertEquals(1.5d, NumberUtils.toDouble(new BigDecimal(DECIMAL)), DELTA);
        assertEquals(0.0d, NumberUtils.toDouble((BigDecimal) null), DELTA);
        assertEquals(DEFAULT_DOUBLE, NumberUtils.toDouble((BigDecimal) null, DEFAULT_DOUBLE), DELTA);
    }

    /**
     * Tests the {@code toScaledBigDecimal} methods, which default to two decimal places rounded half-even.
     */
    @Test
    public void testToScaledBigDecimal() {
        assertEquals(new BigDecimal("1.56"), NumberUtils.toScaledBigDecimal(new BigDecimal(ROUNDABLE)));
        assertEquals(new BigDecimal(DECIMAL),
                NumberUtils.toScaledBigDecimal(new BigDecimal(ROUNDABLE), 1, RoundingMode.DOWN));
        assertEquals(BigDecimal.ZERO, NumberUtils.toScaledBigDecimal((BigDecimal) null));
        assertEquals(new BigDecimal("1.6"), NumberUtils.toScaledBigDecimal(Double.valueOf(1.555d), 1, RoundingMode.UP));
        assertEquals(BigDecimal.ZERO, NumberUtils.toScaledBigDecimal((Double) null));
        assertEquals(new BigDecimal("1.50"), NumberUtils.toScaledBigDecimal(Float.valueOf(1.5f)));
        assertEquals(new BigDecimal("1.3"),
                NumberUtils.toScaledBigDecimal(Float.valueOf(1.25f), 1, RoundingMode.HALF_UP));
        assertEquals(BigDecimal.ZERO, NumberUtils.toScaledBigDecimal((Float) null));
        assertEquals(BigDecimal.ONE, NumberUtils.toScaledBigDecimal(ROUNDABLE, 0, RoundingMode.FLOOR));
        assertEquals(BigDecimal.ZERO, NumberUtils.toScaledBigDecimal((String) null));
    }

    /**
     * Tests the three-argument {@code min} and {@code max} methods for each primitive type.
     */
    @Test
    public void testMinMaxThreeValues() {
        assertEquals(3, NumberUtils.max(1, 3, 2));
        assertEquals(1, NumberUtils.min(1, 3, 2));
        assertEquals(3L, NumberUtils.max(1L, 3L, 2L));
        assertEquals(1L, NumberUtils.min(1L, 3L, 2L));
        assertEquals((short) 3, NumberUtils.max((short) 1, (short) 3, (short) 2));
        assertEquals((short) 1, NumberUtils.min((short) 1, (short) 3, (short) 2));
        assertEquals((byte) 3, NumberUtils.max((byte) 1, (byte) 3, (byte) 2));
        assertEquals((byte) 1, NumberUtils.min((byte) 1, (byte) 3, (byte) 2));
        assertEquals(3.0d, NumberUtils.max(1.0d, 3.0d, 2.0d), DELTA);
        assertEquals(1.0d, NumberUtils.min(1.0d, 3.0d, 2.0d), DELTA);
        assertEquals(3.0f, NumberUtils.max(1.0f, 3.0f, 2.0f), DELTA);
        assertEquals(1.0f, NumberUtils.min(1.0f, 3.0f, 2.0f), DELTA);
    }

    /**
     * Tests that {@code min} and {@code max} of floating point arrays return NaN when any value is NaN.
     */
    @Test
    public void testMinMaxNaN() {
        assertTrue(Double.isNaN(NumberUtils.max(new double[]{1.0d, Double.NaN, 2.0d})));
        assertTrue(Double.isNaN(NumberUtils.min(new double[]{1.0d, Double.NaN, 2.0d})));
        assertTrue(Float.isNaN(NumberUtils.max(new float[]{1.0f, Float.NaN})));
        assertTrue(Float.isNaN(NumberUtils.min(new float[]{1.0f, Float.NaN})));
    }

}
