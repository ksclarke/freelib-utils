
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link Stopwatch}.
 */
public class StopwatchTest {

    /** The expected milliseconds suffix. */
    private static final String MSECS_SUFFIX = " msecs";

    /**
     * Tests basic start and stop timing.
     */
    @Test
    public void testStartAndStop() {
        final Stopwatch stopwatch = new Stopwatch().start().stop();

        assertTrue(stopwatch.getMilliseconds().endsWith(MSECS_SUFFIX));
        assertTrue(stopwatch.getSeconds().contains(" secs, "));
        assertTrue(stopwatch.toString().startsWith("Stopwatch milliseconds elapsed: "));
    }

    /**
     * Tests {@link Stopwatch#stopAfter(int)} actually waits for the requested duration.
     */
    @Test
    public void testStopAfter() {
        final Stopwatch stopwatch = new Stopwatch().start().stopAfter(1);
        final String millisText = stopwatch.getMilliseconds();
        final long elapsedMillis = Long.parseLong(millisText.substring(0, millisText.indexOf(' ')));

        assertTrue(elapsedMillis >= 900, "Expected at least 900 ms elapsed, but was " + elapsedMillis);
    }

    /**
     * Tests {@link Stopwatch#stopAfter(int)} with zero seconds stops immediately.
     */
    @Test
    public void testStopAfterZero() {
        final Stopwatch stopwatch = new Stopwatch().start().stopAfter(0);

        assertTrue(stopwatch.getMilliseconds().endsWith(MSECS_SUFFIX));
    }

    /**
     * Tests starting an already running stopwatch throws {@link IllegalStateException}.
     */
    @Test
    public void testStartWhileRunning() {
        assertThrows(IllegalStateException.class, () -> new Stopwatch().start().start());
    }

    /**
     * Tests stopping a stopwatch that is not running throws {@link IllegalStateException}.
     */
    @Test
    public void testStopWhenNotRunning() {
        assertThrows(IllegalStateException.class, () -> new Stopwatch().stop());
    }

    /**
     * Tests calling {@link Stopwatch#stopAfter(int)} when not running throws {@link IllegalStateException}.
     */
    @Test
    public void testStopAfterWhenNotRunning() {
        assertThrows(IllegalStateException.class, () -> new Stopwatch().stopAfter(1));
    }

    /**
     * Tests reading elapsed time while running throws {@link IllegalStateException}.
     */
    @Test
    public void testGetMillisecondsWhileRunning() {
        assertThrows(IllegalStateException.class, () -> new Stopwatch().start().getMilliseconds());
    }

}
