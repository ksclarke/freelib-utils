package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.util.function.BiFunction;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link ThrowingBiFunction}.
 */
public class ThrowingBiFunctionTest {

    /** A checked exception thrown by the tests. */
    private static final IOException CHECKED = new IOException("checked");

    /** The first input passed to the functions. */
    private static final String FIRST = "first";

    /** The second input passed to the functions. */
    private static final String SECOND = "second";

    /**
     * Tests that {@link ThrowingBiFunction#apply(Object, Object)} returns the result, wraps checked exceptions, and
     * rethrows unchecked exceptions as is.
     */
    @Test
    public void testApply() {
        final IllegalStateException unchecked = new IllegalStateException();
        final ThrowingBiFunction<String, String, String, IOException> concat = String::concat;
        final ThrowingBiFunction<String, String, String, IOException> checked = (first, second) -> {
            throw CHECKED;
        };
        final ThrowingBiFunction<String, String, String, IOException> runtime = (first, second) -> {
            throw unchecked;
        };

        assertEquals(FIRST + SECOND, concat.apply(FIRST, SECOND));
        assertSame(CHECKED, assertThrows(I18nRuntimeException.class, () -> checked.apply(FIRST, SECOND)).getCause());
        assertSame(unchecked, assertThrows(IllegalStateException.class, () -> runtime.apply(FIRST, SECOND)));
    }

    /**
     * Tests that an unchecked function returns the result and rethrows exceptions as is.
     */
    @Test
    public void testUncheck() {
        final BiFunction<String, String, String> concat = ThrowingBiFunction.uncheck(String::concat);
        final BiFunction<String, String, String> checked = ThrowingBiFunction.uncheck((first, second) -> {
            throw CHECKED;
        });
        final BiFunction<String, String, String> runtime = ThrowingBiFunction.uncheck((first, second) -> {
            throw new IllegalArgumentException();
        });

        assertEquals(FIRST + SECOND, concat.apply(FIRST, SECOND));
        assertSame(CHECKED, assertThrows(IOException.class, () -> checked.apply(FIRST, SECOND)));
        assertThrows(IllegalArgumentException.class, () -> runtime.apply(FIRST, SECOND));
    }

    /**
     * Tests that {@link ThrowingBiFunction#wrap(ThrowingBiFunction)} returns the same function.
     */
    @Test
    public void testWrap() {
        final ThrowingBiFunction<String, String, String, IOException> concat = String::concat;

        assertSame(concat, ThrowingBiFunction.wrap(concat));
    }

    /**
     * Tests that an unwrapped function throws the cause of an {@link I18nRuntimeException}, or an
     * {@link IllegalStateException} when it has no exception cause.
     */
    @Test
    public void testUnwrap() {
        final ThrowingBiFunction<String, String, String, IOException> withCause =
                ThrowingBiFunction.unwrap((first, second) -> {
                    throw new I18nRuntimeException(CHECKED);
                });
        final ThrowingBiFunction<String, String, String, IOException> noCause =
                ThrowingBiFunction.unwrap((first, second) -> {
                    throw new I18nRuntimeException();
                });

        assertSame(CHECKED, assertThrows(IOException.class, () -> withCause.applyThrows(FIRST, SECOND)));
        assertThrows(IllegalStateException.class, () -> noCause.applyThrows(FIRST, SECOND));
    }
}
