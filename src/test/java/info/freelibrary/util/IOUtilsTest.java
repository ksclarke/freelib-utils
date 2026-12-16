
package info.freelibrary.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.UUID;
import java.util.jar.JarFile;

import javax.imageio.stream.FileImageInputStream;
import javax.imageio.stream.FileImageOutputStream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Test of IOUtils.
 */
public class IOUtilsTest {

    /** A test file. */
    private static final File BIN_FILE = new File("src/test/resources/green.gif");

    /** A test file. */
    private static final File TXT_FILE = new File("src/test/resources/80_char_test_1.txt");

    /** A test file. */
    private static final File JAR_FILE = new File("src/test/resources/test_folder.jar");

    /** A constant for 'yes'. */
    private static final String YES = "yes";

    /** A temporary directory, created by JUnit for each test and deleted afterwards. */
    @TempDir
    private File myTmpDir;

    /**
     * Tests closeQuietly(Reader).
     */
    @Test
    public void testCloseQuietlyReader() {
        try {
            IOUtils.closeQuietly(new FileReader(TXT_FILE));
        } catch (final IOException details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests closeQuietly(Writer).
     */
    @Test
    public void testCloseQuietlyWriter() {
        try {
            IOUtils.closeQuietly(new FileWriter(new File(myTmpDir, UUID.randomUUID().toString())));
        } catch (final IOException details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests closeQuietly(InputStream).
     */
    @Test
    public void testCloseQuietlyInputStream() {
        try {
            IOUtils.closeQuietly(new FileInputStream(BIN_FILE));
        } catch (final IOException details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests closeQuietly(ImageInputStream).
     */
    @Test
    public void testCloseQuietlyImageInputStream() {
        try {
            IOUtils.closeQuietly(new FileImageInputStream(BIN_FILE));
        } catch (final IOException details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests closeQuietly(ImageOutputStream).
     */
    @Test
    public void testCloseQuietlyImageOutputStream() {
        try {
            IOUtils.closeQuietly(new FileImageOutputStream(new File(myTmpDir, UUID.randomUUID().toString())));
        } catch (final IOException details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests closeQuietly(OutputStream).
     */
    @Test
    public void testCloseQuietlyOutputStream() {
        try {
            IOUtils.closeQuietly(new FileOutputStream(new File(myTmpDir, UUID.randomUUID().toString())));
        } catch (final IOException details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests closeQuietly(JarFile).
     */
    @Test
    public void testCloseQuietlyJarFile() {
        try {
            IOUtils.closeQuietly(new JarFile(JAR_FILE));
        } catch (final IOException details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests copyStream(InputStream, OutputStream).
     */
    @Test
    public void testCopyStreamInputStreamOutputStream() {
        final ByteArrayInputStream baInStream = new ByteArrayInputStream(YES.getBytes());
        final ByteArrayOutputStream baOutStream = new ByteArrayOutputStream();

        try {
            IOUtils.copyStream(baInStream, baOutStream);
        } catch (final IOException details) {
            Assertions.fail(details.getMessage());
        }

        Assertions.assertEquals(YES, new String(baOutStream.toByteArray()));
    }

    /**
     * Tests copyStream(File, OutputStream).
     */
    @Test
    public void testCopyStreamFileOutputStream() {
        final ByteArrayOutputStream baOutStream = new ByteArrayOutputStream();

        try {
            IOUtils.copyStream(TXT_FILE, baOutStream);
        } catch (final IOException details) {
            Assertions.fail(details.getMessage());
        }

        Assertions.assertEquals("Lorem ipsum", new String(baOutStream.toByteArray()).substring(0, 11));
    }

    /**
     * Tests readBytes(ByteArrayInputStream).
     */
    @Test
    public void testReadBytes() {
        try {
            Assertions.assertEquals(YES, new String(IOUtils.readBytes(new ByteArrayInputStream(YES.getBytes()))));
        } catch (final IOException details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests that {@link IOUtils#copyStream(java.io.InputStream, java.io.OutputStream)} streams data incrementally
     * without buffering the entire stream in memory first.
     *
     * @throws IOException If copying fails
     */
    @Test
    public void testCopyStreamStreamsIncrementally() throws IOException {
        final int[] writesSeenBeforeEof = new int[1];
        final java.io.OutputStream countingOut = new java.io.OutputStream() {

            @Override
            public void write(final int aByte) {
                writesSeenBeforeEof[0]++;
            }

            @Override
            public void write(final byte[] aBytes, final int aOffset, final int aLength) {
                writesSeenBeforeEof[0] += aLength;
            }
        };
        final java.io.InputStream chunkedIn = new java.io.InputStream() {

            private int myChunksRemaining = 4;

            @Override
            public int read() {
                return -1;
            }

            @Override
            public int read(final byte[] aBuffer, final int aOffset, final int aLength) {
                if (myChunksRemaining == 0) {
                    Assertions.assertTrue(writesSeenBeforeEof[0] > 0, "Output should receive bytes before EOF");
                    return -1;
                }

                myChunksRemaining--;
                return Math.min(aLength, 4096);
            }
        };

        IOUtils.copyStream(chunkedIn, countingOut);
        Assertions.assertEquals(4 * 4096, writesSeenBeforeEof[0]);
    }

    /**
     * Tests that {@link IOUtils#readBytes(java.io.InputStream)} closes the stream even if reading throws an
     * {@link IOException}.
     */
    @Test
    public void testReadBytesClosesStreamOnException() {
        final boolean[] closed = new boolean[1];
        final java.io.InputStream failingStream = new java.io.InputStream() {

            @Override
            public int read() throws IOException {
                throw new IOException("read failure");
            }

            @Override
            public void close() {
                closed[0] = true;
            }
        };

        try {
            IOUtils.readBytes(failingStream);
            Assertions.fail("Expected IOException");
        } catch (final IOException expected) {
            Assertions.assertTrue(closed[0], "InputStream must be closed on read failure");
        }
    }

}
