
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ch.qos.logback.classic.Level;

/**
 * Tests for {@link LoggingConsumer} and {@link LoggingBiConsumer}. The expected errors are captured and checked
 * instead of being written to the build output.
 */
public class LoggingConsumerTest {

    /** The input passed to the consumers. */
    private static final String INPUT = "input";

    /** The message of an exception that's logged by a consumer. */
    private static final String MESSAGE = "logged, not thrown";

    /** Captures the errors the consumers log. */
    private LogCapture myLogs;

    /**
     * Starts capturing what the consumers log.
     */
    @BeforeEach
    public void setUp() {
        myLogs = new LogCapture(LoggingConsumer.class, LoggingBiConsumer.class);
    }

    /**
     * Stops capturing what the consumers log.
     */
    @AfterEach
    public void tearDown() {
        myLogs.close();
    }

    /**
     * Tests that a {@link LoggingConsumer} passes its input on, and logs exceptions instead of throwing them.
     */
    @Test
    public void testLoggingConsumer() {
        final List<String> accepted = new ArrayList<>();
        final LoggingConsumer<String> consumer = accepted::add;
        final LoggingConsumer<String> failing = input -> {
            throw new IOException(MESSAGE);
        };
        final LoggingConsumer<String> noMessage = input -> {
            throw new IOException();
        };

        consumer.accept(INPUT);
        assertEquals(List.of(INPUT), accepted);
        assertDoesNotThrow(() -> failing.accept(INPUT));
        assertDoesNotThrow(() -> noMessage.accept(INPUT));
        assertLogged();
    }

    /**
     * Tests that a {@link LoggingBiConsumer} passes its inputs on, and logs exceptions instead of throwing them.
     */
    @Test
    public void testLoggingBiConsumer() {
        final List<String> accepted = new ArrayList<>();
        final LoggingBiConsumer<String, String> consumer = (first, second) -> accepted.add(first + second);
        final LoggingBiConsumer<String, String> failing = (first, second) -> {
            throw new IOException(MESSAGE);
        };
        final LoggingBiConsumer<String, String> noMessage = (first, second) -> {
            throw new IOException();
        };

        consumer.accept(INPUT, INPUT);
        assertEquals(List.of(INPUT + INPUT), accepted);
        assertDoesNotThrow(() -> failing.accept(INPUT, INPUT));
        assertDoesNotThrow(() -> noMessage.accept(INPUT, INPUT));
        assertLogged();
    }

    /**
     * Checks that the two failing consumers each logged an error: the first with its exception's message and the
     * second, whose exception has no message, with an empty one.
     */
    private void assertLogged() {
        assertEquals(List.of(Level.ERROR, Level.ERROR), myLogs.getLevels());
        assertEquals(List.of(MESSAGE, Constants.EMPTY), myLogs.getMessages());
    }
}
