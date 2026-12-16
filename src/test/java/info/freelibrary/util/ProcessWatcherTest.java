
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests for {@link ProcessWatcher}. The test subprocesses are POSIX shell commands, so the tests don't run on Windows;
 * {@link ProcessWatcher} itself has no platform-specific code.
 */
@DisabledOnOs(value = OS.WINDOWS, disabledReason = "Test subprocesses are POSIX shell commands")
public class ProcessWatcherTest {

    /** The shell binary used for test subprocesses. */
    private static final String SH = "/bin/sh";

    /** The shell command flag. */
    private static final String FLAG_C = "-c";

    /** The message of the exception thrown by a failing listener. */
    private static final String LISTENER_FAILURE = "listener failure";

    /** Captures the warnings {@link ProcessWatcher} logs. */
    private LogCapture myLogs;

    /**
     * Starts capturing what {@link ProcessWatcher} logs.
     */
    @BeforeEach
    public void setUp() {
        myLogs = new LogCapture(ProcessWatcher.class);
    }

    /**
     * Stops capturing what {@link ProcessWatcher} logs.
     */
    @AfterEach
    public void tearDown() {
        myLogs.close();
    }

    /**
     * Tests that constructing a {@link ProcessWatcher} does not start the process until {@link Thread#start()} is
     * called.
     *
     * @param aTempDir A temporary directory, created by JUnit and deleted afterwards
     * @throws IOException If creating the watcher fails
     * @throws InterruptedException If waiting for the watcher is interrupted
     */
    @Test
    public void testProcessStartsOnlyOnStart(@TempDir final Path aTempDir) throws IOException, InterruptedException {
        final Path markerFile = aTempDir.resolve("started.txt");
        final ProcessBuilder builder = new ProcessBuilder(SH, FLAG_C, "touch \"" + markerFile + "\"");
        final ProcessWatcher watcher = new ProcessWatcher(builder);
        final CountDownLatch latch = new CountDownLatch(1);

        assertFalse(Files.exists(markerFile), "Process should not be started in constructor");

        watcher.addListener(aProcess -> latch.countDown());
        watcher.start();
        assertTrue(latch.await(5, TimeUnit.SECONDS));
        watcher.join(5000);
        assertTrue(Files.exists(markerFile), "Process should have run after start()");
    }

    /**
     * Tests that a process producing large stdout output (>128 KB) does not deadlock {@link ProcessWatcher}.
     *
     * @throws IOException If creating the watcher fails
     * @throws InterruptedException If waiting for the watcher is interrupted
     */
    @Test
    public void testLargeOutputDoesNotDeadlock() throws IOException, InterruptedException {
        final ProcessBuilder builder = new ProcessBuilder(SH, FLAG_C, "dd if=/dev/zero bs=1024 count=256 2>/dev/null");
        final ProcessWatcher watcher = new ProcessWatcher(builder);
        final AtomicInteger exitCode = new AtomicInteger(-1);

        watcher.addListener(aProcess -> exitCode.set(aProcess.exitValue()));
        watcher.start();
        watcher.join(10_000);

        assertFalse(watcher.isAlive(), "Watcher should finish without deadlocking on large output");
        assertEquals(0, exitCode.get());
    }

    /**
     * Tests that an exception thrown by one listener does not prevent subsequent listeners from running.
     *
     * @throws IOException If creating the watcher fails
     * @throws InterruptedException If waiting for the watcher is interrupted
     */
    @Test
    public void testListenerExceptionIsolation() throws IOException, InterruptedException {
        final ProcessBuilder builder = new ProcessBuilder(SH, FLAG_C, "true");
        final ProcessWatcher watcher = new ProcessWatcher(builder);
        final AtomicBoolean secondCalled = new AtomicBoolean(false);

        watcher.addListener(aProcess -> {
            throw new IllegalStateException(LISTENER_FAILURE);
        });
        watcher.addListener(aProcess -> secondCalled.set(true));

        watcher.start();
        watcher.join(5000);

        assertTrue(secondCalled.get(), "Second listener should still be notified");
        assertEquals(List.of(LISTENER_FAILURE), myLogs.getMessages());
    }

    /**
     * Tests that interrupting {@link ProcessWatcher} restores the thread's interrupt status and terminates cleanly. The
     * interrupt is sent without waiting for the process to start: an interrupt that arrives early leaves the flag set,
     * so the watcher's {@code waitFor()} throws as soon as it is called and takes the same path.
     *
     * @throws IOException If creating the watcher fails
     * @throws InterruptedException If joining the watcher is interrupted
     */
    @Test
    public void testInterruptRestoresFlag() throws IOException, InterruptedException {
        final ProcessBuilder builder = new ProcessBuilder(SH, FLAG_C, "sleep 30");
        final AtomicBoolean wasInterrupted = new AtomicBoolean(false);
        final ProcessWatcher watcher = new ProcessWatcher(builder) {

            @Override
            public void run() {
                super.run();
                wasInterrupted.set(Thread.currentThread().isInterrupted());
            }
        };

        watcher.start();
        watcher.interrupt();
        watcher.join(5000);

        assertFalse(watcher.isAlive(), "Watcher thread should exit after interrupt");
        assertTrue(wasInterrupted.get(), "Interrupt flag should be restored on InterruptedException");
        assertEquals(List.of(InterruptedException.class.getName()), myLogs.getMessages());
    }

}
