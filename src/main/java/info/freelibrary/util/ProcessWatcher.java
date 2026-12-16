
package info.freelibrary.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

import info.freelibrary.util.warnings.PMD;

/**
 * Watcher that can register listeners that will fire when the process has finished.
 */
public class ProcessWatcher extends Thread {

    /**
     * A logger for the process watcher.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(ProcessWatcher.class, MessageCodes.BUNDLE);

    /**
     * Registered process listeners.
     */
    private final List<ProcessListener> myListeners = new CopyOnWriteArrayList<>();

    /**
     * The builder used to start the watched process when this watcher runs.
     */
    private final ProcessBuilder myProcessBuilder;

    /**
     * Creates a watcher for a {@link Process} to be started by the supplied {@link ProcessBuilder} when
     * {@link #start()} is invoked.
     *
     * @param aProcessBuilder A builder that will spawn the process to watch
     * @throws IOException Kept for backwards compatibility; starting is deferred until {@link #run()}
     */
    public ProcessWatcher(final ProcessBuilder aProcessBuilder) throws IOException {
        super();
        myProcessBuilder = Objects.requireNonNull(aProcessBuilder);
    }

    /**
     * Add a {@link info.freelibrary.util.ProcessListener} to this watcher.
     *
     * @param aListener A process listener to add to this watcher
     * @return The process watcher to which the listener has been attached
     */
    public ProcessWatcher addListener(final ProcessListener aListener) {
        myListeners.add(Objects.requireNonNull(aListener));
        return this;
    }

    /**
     * Remove a {@link info.freelibrary.util.ProcessListener} from this watcher.
     *
     * @param aListener A process listener to remove from this watcher
     * @return The process watcher from which the listener has been removed
     */
    public ProcessWatcher removeListener(final ProcessListener aListener) {
        myListeners.remove(aListener);
        return this;
    }

    @Override
    @SuppressWarnings(PMD.USE_TRY_WITH_RESOURCES)
    public void run() {
        final Process process;

        try {
            process = myProcessBuilder.start();
        } catch (final IOException details) {
            LOGGER.error(details.getMessage() != null ? details.getMessage() : details.toString(), details);
            return;
        }

        final Thread stdoutDrainer = startStreamDrainer(process.getInputStream(),
                myProcessBuilder.redirectOutput() == ProcessBuilder.Redirect.PIPE);
        final Thread stderrDrainer = startStreamDrainer(process.getErrorStream(),
                !myProcessBuilder.redirectErrorStream()
                        && myProcessBuilder.redirectError() == ProcessBuilder.Redirect.PIPE);

        try {
            process.waitFor();
            joinQuietly(stdoutDrainer);
            joinQuietly(stderrDrainer);
            notifyListeners(process);
        } catch (final InterruptedException details) {
            currentThread().interrupt();
            process.descendants().forEach(ProcessHandle::destroy);
            process.destroy();
            LOGGER.warn(details.getMessage() != null ? details.getMessage() : details.toString(), details);
        } finally {
            IOUtils.closeQuietly(process.getInputStream());
            IOUtils.closeQuietly(process.getOutputStream());
            IOUtils.closeQuietly(process.getErrorStream());
        }
    }

    /**
     * Starts a virtual thread to drain a piped process stream so the child process cannot deadlock on full pipe
     * buffers.
     *
     * @param aStream The process stream to drain
     * @param aShouldDrain Whether the stream is piped and needs draining
     * @return The drainer thread, or {@code null} if draining is not required
     */
    private Thread startStreamDrainer(final InputStream aStream, final boolean aShouldDrain) {
        if (!aShouldDrain) {
            return null;
        }

        return ofVirtual().start(() -> {
            try {
                aStream.transferTo(OutputStream.nullOutputStream());
            } catch (final IOException details) {
                LOGGER.debug(details.getMessage() != null ? details.getMessage() : details.toString(), details);
            }
        });
    }

    /**
     * Joins a drainer thread if non-null.
     *
     * @param aThread A thread to join, or {@code null}
     * @throws InterruptedException If interrupted while waiting for the drainer thread
     */
    private void joinQuietly(final Thread aThread) throws InterruptedException {
        if (aThread != null) {
            aThread.join();
        }
    }

    /**
     * Notifies all registered listeners that the process has finished, isolating listener runtime exceptions.
     *
     * @param aProcess The finished process
     */
    @SuppressWarnings(PMD.AVOID_CATCHING_GENERIC_EXCEPTION)
    private void notifyListeners(final Process aProcess) {
        for (final ProcessListener listener : myListeners) {
            try {
                listener.processFinished(aProcess);
            } catch (final RuntimeException details) {
                LOGGER.warn(details.getMessage() != null ? details.getMessage() : details.toString(), details);
            }
        }
    }

}
