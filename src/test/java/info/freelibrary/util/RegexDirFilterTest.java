
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests of {@link RegexDirFilter}.
 */
public class RegexDirFilterTest {

    /** A test regex matching numbered directories. */
    private static final String DIR_PATTERN = "dir-[0-9]+";

    /**
     * Tests that {@link RegexDirFilter} accepts only directories whose names match the regex.
     *
     * @param aTempDir A temporary directory provided by JUnit
     * @throws IOException If creating test files fails
     */
    @Test
    public void testAcceptMatchingDirectories(@TempDir final Path aTempDir) throws IOException {
        final RegexDirFilter filter = new RegexDirFilter(DIR_PATTERN);
        final Path matchingDir = Files.createDirectory(aTempDir.resolve("dir-123"));
        final Path otherDir = Files.createDirectory(aTempDir.resolve("other"));
        final Path matchingFile = Files.createFile(aTempDir.resolve("dir-456"));

        assertTrue(filter.accept(aTempDir.toFile(), matchingDir.getFileName().toString()));
        assertFalse(filter.accept(aTempDir.toFile(), otherDir.getFileName().toString()));
        assertFalse(filter.accept(aTempDir.toFile(), matchingFile.getFileName().toString()));
        assertEquals(DIR_PATTERN, filter.toString());
    }

}
