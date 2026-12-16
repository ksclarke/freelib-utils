
package info.freelibrary.util;

import java.util.List;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;

/**
 * Captures what the supplied classes log, so tests can check expected warnings and errors instead of writing them to
 * the build output. Close it to restore the classes' loggers.
 */
final class LogCapture implements AutoCloseable {

    /** The loggers whose events are captured. */
    private final List<Logger> myLoggers;

    /** An appender that collects the captured events. */
    private final ListAppender<ILoggingEvent> myAppender = new ListAppender<>();

    /**
     * Starts capturing what the supplied classes log.
     *
     * @param aClasses The classes whose log events are captured
     */
    LogCapture(final Class<?>... aClasses) {
        myLoggers = List.of(aClasses).stream().map(aClass -> (Logger) org.slf4j.LoggerFactory.getLogger(aClass))
                .toList();
        myAppender.start();

        myLoggers.forEach(logger -> {
            logger.addAppender(myAppender);
            logger.setAdditive(false);
        });
    }

    /**
     * Gets the levels of the captured events, in the order they were logged.
     *
     * @return The levels of the captured events
     */
    List<Level> getLevels() {
        return getEvents().stream().map(ILoggingEvent::getLevel).toList();
    }

    /**
     * Gets the formatted messages of the captured events, in the order they were logged.
     *
     * @return The messages of the captured events
     */
    List<String> getMessages() {
        return getEvents().stream().map(ILoggingEvent::getFormattedMessage).toList();
    }

    /**
     * Stops capturing and restores the loggers.
     */
    @Override
    public void close() {
        myLoggers.forEach(logger -> {
            logger.detachAppender(myAppender);
            logger.setAdditive(true);
        });

        myAppender.stop();
    }

    /**
     * Gets a copy of the captured events. Events can be logged from other threads, and the appender adds them while
     * holding its own lock.
     *
     * @return The captured events
     */
    private List<ILoggingEvent> getEvents() {
        synchronized (myAppender) {
            return List.copyOf(myAppender.list);
        }
    }
}
