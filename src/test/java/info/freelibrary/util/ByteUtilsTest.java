
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests of ByteUtils.
 */
public class ByteUtilsTest {

    /** A reversed array of bytes. */
    private byte[] myReversedArrayOfBytes;

    /** A list of bytes. */
    private List<Byte> myListOfBytes;

    /** An array of bytes. */
    private byte[] myArrayOfBytes;

    /**
     * Sets up the testing environment.
     */
    @BeforeEach
    public void setUp() {
        myListOfBytes = Arrays.asList(getByte("a"), getByte("s"), getByte("d"), getByte("f"));
        myReversedArrayOfBytes = "fdsa".getBytes();
        myArrayOfBytes = "asdf".getBytes();
    }

    /**
     * Tests ByteUtils.asList().
     */
    @Test
    public void testAsList() {
        assertEquals(myListOfBytes, ByteUtils.asList(myArrayOfBytes));
    }

    /**
     * Tests ByteUtils.asArray().
     */
    @Test
    public void testAsArray() {
        assertArrayEquals(myArrayOfBytes, ByteUtils.asArray(myListOfBytes));
    }

    /**
     * Tests ByteUtils.reverse(byte[]).
     */
    @Test
    public void testReverseByteArray() {
        ByteUtils.reverse(myArrayOfBytes);
        assertArrayEquals(myReversedArrayOfBytes, myArrayOfBytes);
    }

    /**
     * Tests ByteUtils.reverse(byte[], int, int).
     */
    @Test
    public void testReverseByteArrayIntInt() {
        ByteUtils.reverse(myArrayOfBytes, 0, myArrayOfBytes.length - 1);
        assertArrayEquals(myReversedArrayOfBytes, myArrayOfBytes);
    }

    /**
     * Tests ByteUtils.reverse(byte[]) on empty and single-element arrays.
     */
    @Test
    public void testReverseEmptyAndSingleElementArray() {
        final byte[] empty = new byte[0];
        final byte[] single = new byte[]{42};

        ByteUtils.reverse(empty);
        ByteUtils.reverse(single);

        assertArrayEquals(new byte[0], empty);
        assertArrayEquals(new byte[]{42}, single);
    }

    /**
     * Tests ByteUtils.asList(byte[]).subList(int, int) including full-range and empty sublists.
     */
    @Test
    public void testSubList() {
        final List<Byte> list = ByteUtils.asList(myArrayOfBytes);

        assertFalse(list.isEmpty());
        assertEquals(myListOfBytes, list.subList(0, list.size()));
        assertEquals(myListOfBytes.subList(1, 3), list.subList(1, 3));
        assertTrue(list.subList(2, 2).isEmpty());
        assertTrue(list.subList(list.size(), list.size()).isEmpty());
    }

    /**
     * Tests ByteUtils.asList(byte[]).subList(int, int) with out-of-bounds end index.
     */
    @Test
    public void testSubListEndOutOfBounds() {
        final List<Byte> list = ByteUtils.asList(myArrayOfBytes);

        assertThrows(IndexOutOfBoundsException.class, () -> list.subList(0, list.size() + 1));
    }

    /**
     * Tests ByteUtils.asList(byte[]).subList(int, int) with start greater than end.
     */
    @Test
    public void testSubListStartGreaterThanEnd() {
        final List<Byte> list = ByteUtils.asList(myArrayOfBytes);

        assertThrows(IllegalArgumentException.class, () -> list.subList(3, 1));
    }

    /**
     * Gets a byte from the supplied character value.
     *
     * @param aCharValue A character value
     * @return A byte
     */
    private Byte getByte(final String aCharValue) {
        return aCharValue.getBytes(StandardCharsets.UTF_8)[0];
    }
}
