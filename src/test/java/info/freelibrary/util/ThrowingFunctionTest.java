package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.util.function.Function;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link ThrowingFunction}.
 */
public class ThrowingFunctionTest {

    /**
     * Tests that an unchecked function returns the wrapped function's result.
     */
    @Test
    public void testUncheckReturnsResult() {
        final Function<String, Integer> function = ThrowingFunction.uncheck(String::length);

        assertEquals(3, function.apply("abc"));
    }

    /**
     * Tests that an unchecked function rethrows a checked exception as is, without wrapping it.
     */
    @Test
    public void testUncheckRethrowsCheckedException() {
        final IOException expected = new IOException("checked");
        final Function<String, Integer> function = ThrowingFunction.uncheck(input -> {
            throw expected;
        });

        assertSame(expected, assertThrows(IOException.class, () -> function.apply("input")));
    }
}
