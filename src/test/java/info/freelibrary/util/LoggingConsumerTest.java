package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link LoggingConsumer} and {@link LoggingBiConsumer}.
 */
public class LoggingConsumerTest {

    /** The input passed to the consumers. */
    private static final String INPUT = "input";

    /**
     * Tests that a {@link LoggingConsumer} passes its input on, and logs exceptions instead of throwing them.
     */
    @Test
    public void testLoggingConsumer() {
        final List<String> accepted = new ArrayList<>();
        final LoggingConsumer<String> consumer = accepted::add;
        final LoggingConsumer<String> failing = input -> {
            throw new IOException("logged, not thrown");
        };
        final LoggingConsumer<String> noMessage = input -> {
            throw new IOException();
        };

        consumer.accept(INPUT);
        assertEquals(List.of(INPUT), accepted);
        assertDoesNotThrow(() -> failing.accept(INPUT));
        assertDoesNotThrow(() -> noMessage.accept(INPUT));
    }

    /**
     * Tests that a {@link LoggingBiConsumer} passes its inputs on, and logs exceptions instead of throwing them.
     */
    @Test
    public void testLoggingBiConsumer() {
        final List<String> accepted = new ArrayList<>();
        final LoggingBiConsumer<String, String> consumer = (first, second) -> accepted.add(first + second);
        final LoggingBiConsumer<String, String> failing = (first, second) -> {
            throw new IOException("also logged, not thrown");
        };
        final LoggingBiConsumer<String, String> noMessage = (first, second) -> {
            throw new IOException();
        };

        consumer.accept(INPUT, INPUT);
        assertEquals(List.of(INPUT + INPUT), accepted);
        assertDoesNotThrow(() -> failing.accept(INPUT, INPUT));
        assertDoesNotThrow(() -> noMessage.accept(INPUT, INPUT));
    }
}
