package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link ThrowingConsumer}.
 */
public class ThrowingConsumerTest {

    /** A checked exception thrown by the tests. */
    private static final IOException CHECKED = new IOException("checked");

    /** The input passed to the consumers. */
    private static final String INPUT = "input";

    /**
     * Tests that {@link ThrowingConsumer#accept(Object)} passes its input on, wraps checked exceptions, and rethrows
     * unchecked exceptions as is.
     */
    @Test
    public void testAccept() {
        final List<String> accepted = new ArrayList<>();
        final IllegalStateException unchecked = new IllegalStateException();
        final ThrowingConsumer<String, IOException> consumer = accepted::add;
        final ThrowingConsumer<String, IOException> failing = input -> {
            throw CHECKED;
        };
        final ThrowingConsumer<String, IOException> failingUnchecked = input -> {
            throw unchecked;
        };

        consumer.accept(INPUT);
        assertEquals(List.of(INPUT), accepted);
        assertSame(CHECKED, assertThrows(I18nRuntimeException.class, () -> failing.accept(INPUT)).getCause());
        assertSame(unchecked, assertThrows(IllegalStateException.class, () -> failingUnchecked.accept(INPUT)));
    }

    /**
     * Tests that an unchecked consumer rethrows checked and unchecked exceptions as is.
     */
    @Test
    public void testUncheck() {
        final IllegalStateException unchecked = new IllegalStateException();
        final Consumer<String> checkedConsumer = ThrowingConsumer.uncheck(input -> {
            throw CHECKED;
        });
        final Consumer<String> uncheckedConsumer = ThrowingConsumer.uncheck(input -> {
            throw unchecked;
        });

        assertSame(CHECKED, assertThrows(IOException.class, () -> checkedConsumer.accept(INPUT)));
        assertSame(unchecked, assertThrows(IllegalStateException.class, () -> uncheckedConsumer.accept(INPUT)));
    }

    /**
     * Tests that {@link ThrowingConsumer#wrap(ThrowingConsumer)} returns a consumer that wraps checked exceptions.
     */
    @Test
    public void testWrap() {
        final Consumer<String> consumer = ThrowingConsumer.wrap(input -> {
            throw CHECKED;
        });

        assertSame(CHECKED, assertThrows(I18nRuntimeException.class, () -> consumer.accept(INPUT)).getCause());
    }

    /**
     * Tests that an unwrapped consumer throws the original checked exception, or an {@link IllegalStateException} when
     * an {@link I18nRuntimeException} has no exception cause.
     */
    @Test
    public void testUnwrap() {
        final ThrowingConsumer<String, IOException> consumer = ThrowingConsumer.unwrap(input -> {
            throw CHECKED;
        });
        final ThrowingConsumer<String, IOException> noCause = ThrowingConsumer.unwrap(input -> {
            throw new I18nRuntimeException();
        });

        assertSame(CHECKED, assertThrows(IOException.class, () -> consumer.acceptThrows(INPUT)));
        assertThrows(IllegalStateException.class, () -> noCause.acceptThrows(INPUT));
    }
}
