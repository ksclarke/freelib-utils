
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests for {@link BufferedFileReader}.
 */
public class BufferedFileReaderTest {

    /** Test UTF-8 content. */
    private static final String UTF8_TEXT = "héllo world";

    /** An invalid character encoding name. */
    private static final String INVALID_ENCODING = "NOT-A-REAL-ENCODING";

    /**
     * Tests reading a UTF-8 file using the default constructor.
     *
     * @param aTempDir A temporary directory for the test file
     * @throws IOException If creating or reading the test file fails
     */
    @Test
    public void testReadUtf8(@TempDir final Path aTempDir) throws IOException {
        final Path tempFile = aTempDir.resolve("freelib-reader.txt");

        Files.writeString(tempFile, UTF8_TEXT, StandardCharsets.UTF_8);

        try (BufferedFileReader reader = new BufferedFileReader(tempFile.toFile())) {
            assertEquals(UTF8_TEXT, reader.readLine());
        }
    }

    /**
     * Tests that an invalid encoding is rejected before opening the file stream.
     */
    @Test
    public void testInvalidEncodingValidatedBeforeOpeningFile() {
        final File nonexistent = new File("nonexistent-dir/nonexistent-file-for-encoding-check.txt");
        final UnsupportedEncodingException expected = assertThrows(UnsupportedEncodingException.class,
                () -> new BufferedFileReader(nonexistent, INVALID_ENCODING).close());

        assertEquals(INVALID_ENCODING, expected.getMessage());
    }

}
