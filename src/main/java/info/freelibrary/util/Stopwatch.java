
package info.freelibrary.util;

import java.util.concurrent.TimeUnit;

/**
 * Allows timing of the execution of any block of code.
 */
public final class Stopwatch {

    /**
     * The logger of the stopwatch.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(Stopwatch.class, MessageCodes.BUNDLE);

    /**
     * A start time in nanoseconds.
     */
    private long myStart;

    /**
     * A stop time in nanoseconds.
     */
    private long myStop;

    /**
     * A flag indicating if the timer is running.
     */
    private boolean myTimerIsRunning;

    /**
     * Express the "reading" on the stopwatch in milliseconds.
     *
     * @return Time elapsed in stopwatch in milliseconds
     * @throws IllegalStateException if the Stopwatch has never been used, or if the stopwatch is still running.
     */
    public String getMilliseconds() {
        if (myTimerIsRunning) {
            throw new IllegalStateException(LOGGER.getI18n(MessageCodes.UTIL_042));
        }

        return new StringBuilder().append(TimeUnit.NANOSECONDS.toMillis(myStop - myStart)).append(" msecs").toString();
    }

    /**
     * Express the "reading" on the stopwatch in seconds.
     *
     * @return Time elapsed in stopwatch in seconds
     * @throws IllegalStateException if the Stopwatch has never been used, or if the stopwatch is still running.
     */
    public String getSeconds() {
        if (myTimerIsRunning) {
            throw new IllegalStateException(LOGGER.getI18n(MessageCodes.UTIL_042));
        }

        final StringBuilder result = new StringBuilder(22);
        final long timeGap = TimeUnit.NANOSECONDS.toMillis(myStop - myStart);

        return result.append(timeGap / 1000).append(" secs, ").append(timeGap % 1000).append(" msecs ").toString();
    }

    /**
     * Start the stopwatch.
     *
     * @throws IllegalStateException if the stopwatch is already running.
     * @return The stopwatch
     */
    public Stopwatch start() {
        if (myTimerIsRunning) {
            throw new IllegalStateException(LOGGER.getI18n(MessageCodes.UTIL_040));
        }

        myStart = System.nanoTime();
        myTimerIsRunning = true;

        return this;
    }

    /**
     * Stop the stopwatch.
     *
     * @throws IllegalStateException if the stopwatch is not already running.
     * @return The stopwatch
     */
    public Stopwatch stop() {
        if (!myTimerIsRunning) {
            throw new IllegalStateException(LOGGER.getI18n(MessageCodes.UTIL_041));
        }

        myStop = System.nanoTime();
        myTimerIsRunning = false;

        return this;
    }

    /**
     * Stop the stopwatch (as soon as possible) after a certain number of seconds.
     *
     * @param aSecondsCount A number of seconds after which to stop the stopwatch
     * @throws IllegalStateException if the stopwatch is not already running.
     * @return The stopwatch
     */
    public Stopwatch stopAfter(final int aSecondsCount) {
        if (!myTimerIsRunning) {
            throw new IllegalStateException(LOGGER.getI18n(MessageCodes.UTIL_041));
        }

        final long targetNanos = myStart + TimeUnit.SECONDS.toNanos(aSecondsCount);
        long remainingNanos = targetNanos - System.nanoTime();

        while (remainingNanos > 0) {
            try {
                TimeUnit.NANOSECONDS.sleep(remainingNanos);
            } catch (final InterruptedException details) {
                Thread.currentThread().interrupt();
                break;
            }

            remainingNanos = targetNanos - System.nanoTime();
        }

        myStop = System.nanoTime();
        myTimerIsRunning = false;

        return this;
    }

    /**
     * Returns a string representation of the time elapsed in milliseconds.
     *
     * @return Number of milliseconds elapsed in stopwatch
     */
    @Override
    public String toString() {
        return "Stopwatch milliseconds elapsed: " + getMilliseconds();
    }

}
