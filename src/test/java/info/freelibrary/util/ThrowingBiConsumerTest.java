package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link ThrowingBiConsumer}.
 */
public class ThrowingBiConsumerTest {

    /** A checked exception thrown by the tests. */
    private static final IOException CHECKED = new IOException("checked");

    /** The key passed to the consumers. */
    private static final String KEY = "key";

    /** The value passed to the consumers. */
    private static final String VALUE = "value";

    /**
     * Tests that {@link ThrowingBiConsumer#accept(Object, Object)} passes its inputs on, wraps checked exceptions,
     * and rethrows unchecked exceptions as is.
     */
    @Test
    public void testAccept() {
        final Map<String, String> map = new HashMap<>();
        final ThrowingBiConsumer<String, String, IOException> put = map::put;
        final ThrowingBiConsumer<String, String, IOException> checked = (key, value) -> {
            throw CHECKED;
        };
        final ThrowingBiConsumer<String, String, IOException> runtime = (key, value) -> {
            throw new IllegalStateException();
        };

        put.accept(KEY, VALUE);
        assertEquals(Map.of(KEY, VALUE), map);
        assertSame(CHECKED, assertThrows(I18nRuntimeException.class, () -> checked.accept(KEY, VALUE)).getCause());
        assertThrows(IllegalStateException.class, () -> runtime.accept(KEY, VALUE));
    }

    /**
     * Tests that an unchecked consumer rethrows exceptions as is.
     */
    @Test
    public void testUncheck() {
        final BiConsumer<String, String> checked = ThrowingBiConsumer.uncheck((key, value) -> {
            throw CHECKED;
        });
        final BiConsumer<String, String> runtime = ThrowingBiConsumer.uncheck((key, value) -> {
            throw new IllegalArgumentException();
        });

        assertSame(CHECKED, assertThrows(IOException.class, () -> checked.accept(KEY, VALUE)));
        assertThrows(IllegalArgumentException.class, () -> runtime.accept(KEY, VALUE));
    }

    /**
     * Tests that {@link ThrowingBiConsumer#wrap(ThrowingBiConsumer)} returns the same consumer.
     */
    @Test
    public void testWrap() {
        final ThrowingBiConsumer<String, String, IOException> consumer = (key, value) -> {
            // Does nothing
        };

        assertSame(consumer, ThrowingBiConsumer.wrap(consumer));
    }

    /**
     * Tests that an unwrapped consumer throws the cause of an {@link I18nRuntimeException}, or an
     * {@link IllegalStateException} when it has no exception cause.
     */
    @Test
    public void testUnwrap() {
        final ThrowingBiConsumer<String, String, IOException> withCause = ThrowingBiConsumer.unwrap((key, value) -> {
            throw new I18nRuntimeException(CHECKED);
        });
        final ThrowingBiConsumer<String, String, IOException> noCause = ThrowingBiConsumer.unwrap((key, value) -> {
            throw new I18nRuntimeException();
        });

        assertSame(CHECKED, assertThrows(IOException.class, () -> withCause.acceptThrows(KEY, VALUE)));
        assertThrows(IllegalStateException.class, () -> noCause.acceptThrows(KEY, VALUE));
    }
}
