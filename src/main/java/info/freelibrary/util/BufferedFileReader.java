package info.freelibrary.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.util.Objects;

/**
 * A {@link BufferedReader} that reads from a file.
 */
public class BufferedFileReader extends BufferedReader {

    /**
     * Constructs a reader from the supplied file using a UTF-8 charset.
     *
     * @param aFile A file from which to read
     * @throws NoSuchFileException If the supplied file couldn't be found
     * @throws IOException If the reader cannot be created from the supplied file
     */
    public BufferedFileReader(final File aFile) throws NoSuchFileException, IOException {
        super(getReader(aFile, StandardCharsets.UTF_8));
    }

    /**
     * Constructs a reader from the supplied file using the supplied character encoding.
     *
     * @param aFile A file from which to read
     * @param aEncoding A character encoding to use while reading from the file
     * @throws NoSuchFileException If the supplied file couldn't be found
     * @throws IOException If the reader cannot be created from the supplied file
     * @throws UnsupportedEncodingException If the supplied encoding isn't supported by the JVM
     */
    public BufferedFileReader(final File aFile, final String aEncoding)
            throws NoSuchFileException, IOException, UnsupportedEncodingException {
        super(getReader(aFile, resolveCharset(aEncoding)));
    }

    /**
     * Resolves the supplied encoding name to a {@link Charset} before opening any file stream.
     *
     * @param aEncoding A character encoding name
     * @return The resolved {@link Charset}
     * @throws UnsupportedEncodingException If the supplied encoding isn't supported by the JVM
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
     * Gets a {@link Reader} for the supplied file using the given {@link Charset}.
     *
     * @param aFile The file for which to get a {@link Reader}
     * @param aCharset The {@link Charset} to use while reading
     * @return A {@link Reader} that will read using the supplied charset
     * @throws NoSuchFileException If the supplied file couldn't be found
     * @throws IOException If the reader cannot be created from the supplied file
     */
    private static Reader getReader(final File aFile, final Charset aCharset)
            throws NoSuchFileException, IOException {
        return new InputStreamReader(Files.newInputStream(aFile.toPath()), aCharset);
    }

}
