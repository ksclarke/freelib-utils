
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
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
     * Tests that ByteUtils.reverse(byte[], int, int) rejects an end that precedes the start, and leaves the array
     * as is.
     */
    @Test
    public void testReverseStartGreaterThanEnd() {
        final byte[] array = { 1, 2, 3 };

        assertThrows(IndexOutOfBoundsException.class, () -> ByteUtils.reverse(array, 2, 0));
        assertArrayEquals(new byte[] { 1, 2, 3 }, array);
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
     * Tests ByteUtils.asList(byte[]).subList(int, int) with start greater than end, which
     * {@link List#subList(int, int)} says is an {@link IndexOutOfBoundsException}.
     */
    @Test
    public void testSubListStartGreaterThanEnd() {
        final List<Byte> list = ByteUtils.asList(myArrayOfBytes);

        assertThrows(IndexOutOfBoundsException.class, () -> list.subList(3, 1));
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

    /**
     * Tests the list's search methods.
     */
    @Test
    public void testListSearch() {
        final List<Byte> list = ByteUtils.asList(new byte[] { 1, 2, 3, 2 });
        final Byte two = (byte) 2;
        final String notAByte = "2";

        assertTrue(list.contains(two));
        assertFalse(list.contains((byte) 9));
        assertFalse(list.contains(notAByte));
        assertEquals(1, list.indexOf(two));
        assertEquals(3, list.lastIndexOf(two));
        assertEquals(-1, list.indexOf((byte) 9));
        assertEquals(-1, list.lastIndexOf((byte) 9));
        assertEquals(-1, list.indexOf(notAByte));
        assertEquals(-1, list.lastIndexOf(notAByte));
    }

    /**
     * Tests that searching a sublist only looks at the sublist's range and reports indexes relative to it.
     */
    @Test
    public void testSubListSearch() {
        final List<Byte> subList = ByteUtils.asList(new byte[] { 1, 2, 3, 2, 1 }).subList(1, 4);

        assertFalse(subList.contains((byte) 1));
        assertEquals(0, subList.indexOf((byte) 2));
        assertEquals(2, subList.lastIndexOf((byte) 2));
        assertEquals(List.of((byte) 2, (byte) 3, (byte) 2), subList);
    }

    /**
     * Tests that a sublist is a view of its list: a change made through either one shows up in the other, including
     * through a sublist of a sublist.
     */
    @Test
    public void testSubListIsView() {
        final List<Byte> list = ByteUtils.asList(new byte[] { 1, 2, 3, 4, 5 });
        final List<Byte> subList = list.subList(1, 4);
        final List<Byte> subSubList = subList.subList(1, 2);

        subList.set(0, (byte) 20);
        assertEquals(List.of((byte) 1, (byte) 20, (byte) 3, (byte) 4, (byte) 5), list);

        list.set(3, (byte) 40);
        assertEquals(List.of((byte) 20, (byte) 3, (byte) 40), subList);

        subSubList.set(0, (byte) 30);
        assertEquals(List.of((byte) 1, (byte) 20, (byte) 30, (byte) 40, (byte) 5), list);
        assertEquals(List.of((byte) 20, (byte) 30, (byte) 40), subList);
    }

    /**
     * Tests getting and setting list values, including out-of-range indexes and null values.
     */
    @Test
    public void testListGetAndSet() {
        final List<Byte> list = ByteUtils.asList(new byte[] { 1, 2, 3 });

        assertEquals((byte) 2, list.set(1, (byte) 5));
        assertEquals((byte) 5, list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(3));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(3, (byte) 1));
        assertThrows(NullPointerException.class, () -> list.set(0, null));
    }

    /**
     * Tests that the list is a copy, so the list and the original array can be changed independently.
     */
    @Test
    public void testListCopiesArray() {
        final byte[] array = { 1, 2, 3 };
        final List<Byte> list = ByteUtils.asList(array);

        list.set(0, (byte) 7);
        assertEquals((byte) 1, array[0]);

        array[1] = 9;
        assertEquals((byte) 2, list.get(1));
    }

    /**
     * Tests that the list's {@code equals} and {@code hashCode} follow the {@link List} contract.
     */
    @Test
    public void testListEqualsAndHashCode() {
        final List<Byte> list = ByteUtils.asList(new byte[] { 1, 2, 3 });
        final List<Byte> copy = new ArrayList<>(list);

        assertEquals(list, list);
        assertEquals(list, ByteUtils.asList(new byte[] { 1, 2, 3 }));
        assertEquals(list, copy);
        assertEquals(copy, list);
        assertEquals(copy.hashCode(), list.hashCode());
        assertNotEquals(list, ByteUtils.asList(new byte[] { 1, 2 }));
        assertNotEquals(list, ByteUtils.asList(new byte[] { 1, 2, 4 }));
        assertEquals(ByteUtils.asList(new byte[] { 2, 3 }), ByteUtils.asList(new byte[] { 1, 2, 3 }).subList(1, 3));
    }

    /**
     * Tests the list's string form and emptiness.
     */
    @Test
    public void testListToStringAndIsEmpty() {
        final List<Byte> list = ByteUtils.asList(new byte[] { 1, -2, 3 });

        assertEquals("[1, -2, 3]", list.toString());
        assertEquals("[-2]", list.subList(1, 2).toString());
        assertFalse(list.isEmpty());
        assertTrue(list.subList(1, 1).isEmpty());
        assertTrue(ByteUtils.asList(new byte[0]).isEmpty());
    }

}
