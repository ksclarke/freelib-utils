
package info.freelibrary.util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.util.Objects;

/**
 * A {@link BufferedWriter} that writes to a file.
 */
public final class BufferedFileWriter extends BufferedWriter {

    /**
     * Constructs a writer to the supplied file using a UTF-8 charset.
     *
     * @param aFile A file to which to write
     * @throws NoSuchFileException If the supplied file couldn't be found
     * @throws IOException If there is trouble getting the writer
     */
    public BufferedFileWriter(final File aFile) throws NoSuchFileException, IOException {
        super(getWriter(aFile, StandardCharsets.UTF_8));
    }

    /**
     * Constructs a writer to the supplied file using the supplied character encoding.
     *
     * @param aFile A file to which to write
     * @param aEncoding A character encoding to use to write to the supplied file
     * @throws NoSuchFileException If the supplied file cannot be found
     * @throws UnsupportedEncodingException If the supplied character encoding isn't supported by the JVM
     * @throws IOException If the writer cannot be created
     */
    public BufferedFileWriter(final File aFile, final String aEncoding)
            throws NoSuchFileException, IOException, UnsupportedEncodingException {
        super(getWriter(aFile, resolveCharset(aEncoding)));
    }

    /**
     * Resolves the supplied encoding name to a {@link Charset} before opening any file stream.
     *
     * @param aEncoding A character encoding name
     * @return The resolved {@link Charset}
     * @throws UnsupportedEncodingException If the supplied character encoding isn't supported by the JVM
     */
    private static Charset resolveCharset(final String aEncoding) throws UnsupportedEncodingException {
        Objects.requireNonNull(aEncoding);

        try {
            return Charset.forName(aEncoding);
        } catch (final IllegalArgumentException details) {
            final UnsupportedEncodingException exception = new UnsupportedEncodingException(aEncoding);

            exception.initCause(details);
            throw exception;
        }
    }

    /**
     * Gets a writer that can write to the supplied file using the supplied {@link Charset}.
     *
     * @param aFile A file to which to write
     * @param aCharset The {@link Charset} to use while writing
     * @return A writer that writes to the supplied file
     * @throws NoSuchFileException If the supplied file cannot be found
     * @throws IOException If a writer for the supplied file cannot be created
     */
    private static Writer getWriter(final File aFile, final Charset aCharset)
            throws NoSuchFileException, IOException {
        return new OutputStreamWriter(Files.newOutputStream(aFile.toPath()), aCharset);
    }

}
