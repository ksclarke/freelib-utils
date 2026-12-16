
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests for {@link BufferedFileWriter}.
 */
public class BufferedFileWriterTest {

    /** Test UTF-8 content. */
    private static final String UTF8_TEXT = "café";

    /** An invalid character encoding name. */
    private static final String INVALID_ENCODING = "INVALID-CHARSET";

    /**
     * Tests writing UTF-8 content using the default constructor.
     *
     * @param aTempDir A temporary directory for the test file
     * @throws IOException If creating or writing the test file fails
     */
    @Test
    public void testWriteUtf8(@TempDir final Path aTempDir) throws IOException {
        final Path tempFile = aTempDir.resolve("freelib-writer.txt");

        try (BufferedFileWriter writer = new BufferedFileWriter(tempFile.toFile())) {
            writer.write(UTF8_TEXT);
        }

        assertEquals(UTF8_TEXT, Files.readString(tempFile, StandardCharsets.UTF_8));
    }

    /**
     * Tests that an invalid encoding is rejected before opening or creating the output file.
     *
     * @param aTempDir A temporary directory for the test file
     */
    @Test
    public void testInvalidEncodingDoesNotCreateFile(@TempDir final Path aTempDir) {
        final Path targetFile = aTempDir.resolve("should-not-exist.txt");
        final UnsupportedEncodingException expected = assertThrows(UnsupportedEncodingException.class,
                () -> new BufferedFileWriter(targetFile.toFile(), INVALID_ENCODING).close());

        assertEquals(INVALID_ENCODING, expected.getMessage());
        assertFalse(Files.exists(targetFile), "Output file must not be created when encoding is invalid");
    }

}
