package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link ThrowingRunnable}.
 */
public class ThrowingRunnableTest {

    /** A checked exception thrown by the tests. */
    private static final IOException CHECKED = new IOException("checked");

    /** An unchecked exception thrown by the tests. */
    private static final IllegalStateException UNCHECKED = new IllegalStateException("unchecked");

    /**
     * Tests that an unchecked runnable runs the wrapped code.
     */
    @Test
    public void testUncheckRuns() {
        final AtomicBoolean ran = new AtomicBoolean();

        ThrowingRunnable.uncheck(() -> ran.set(true)).run();
        assertTrue(ran.get());
    }

    /**
     * Tests that an unchecked runnable rethrows checked and unchecked exceptions as is.
     */
    @Test
    public void testUncheckRethrows() {
        final Runnable checked = ThrowingRunnable.uncheck(() -> {
            throw CHECKED;
        });
        final Runnable unchecked = ThrowingRunnable.uncheck(() -> {
            throw UNCHECKED;
        });

        assertSame(CHECKED, assertThrows(IOException.class, checked::run));
        assertSame(UNCHECKED, assertThrows(IllegalStateException.class, unchecked::run));
    }

    /**
     * Tests that a wrapped runnable wraps checked exceptions in an {@link I18nRuntimeException} and rethrows unchecked
     * exceptions as is.
     */
    @Test
    public void testWrap() {
        final Runnable checked = ThrowingRunnable.wrap(() -> {
            throw CHECKED;
        });
        final Runnable unchecked = ThrowingRunnable.wrap(() -> {
            throw UNCHECKED;
        });

        assertSame(CHECKED, assertThrows(I18nRuntimeException.class, checked::run).getCause());
        assertSame(UNCHECKED, assertThrows(IllegalStateException.class, unchecked::run));
    }

    /**
     * Tests that unwrapping a wrapped runnable recovers the original checked exception.
     */
    @Test
    public void testUnwrapRecoversCause() {
        final ThrowingRunnable<IOException> runnable = ThrowingRunnable.unwrap(ThrowingRunnable.wrap(() -> {
            throw CHECKED;
        }));

        assertSame(CHECKED, assertThrows(IOException.class, runnable::run));
    }

    /**
     * Tests that unwrapping an {@link I18nRuntimeException} without an exception cause throws an
     * {@link IllegalStateException}.
     */
    @Test
    public void testUnwrapWithoutCause() {
        final ThrowingRunnable<IOException> runnable = ThrowingRunnable.unwrap(() -> {
            throw new I18nRuntimeException();
        });

        assertNull(assertThrows(IllegalStateException.class, runnable::run).getCause());
    }

    /**
     * Tests that unwrapping leaves a runnable that doesn't throw unchanged.
     *
     * @throws IOException If the runnable throws an exception
     */
    @Test
    public void testUnwrapRuns() throws IOException {
        final StringBuilder builder = new StringBuilder();

        ThrowingRunnable.<IOException>unwrap(() -> builder.append('x')).run();
        assertEquals("x", builder.toString());
    }
}
