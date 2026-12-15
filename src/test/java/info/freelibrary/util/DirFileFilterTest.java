
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests of {@link DirFileFilter}.
 */
public class DirFileFilterTest {

    /**
     * Tests that {@link DirFileFilter} accepts directories and rejects regular files and missing paths.
     *
     * @param aTempDir A temporary directory provided by JUnit
     * @throws IOException If creating test files fails
     */
    @Test
    public void testAcceptDirectoriesOnly(@TempDir final Path aTempDir) throws IOException {
        final DirFileFilter filter = new DirFileFilter();
        final Path subDir = Files.createDirectory(aTempDir.resolve("subdir"));
        final Path file = Files.createFile(aTempDir.resolve("file.txt"));

        assertTrue(filter.accept(aTempDir.toFile(), subDir.getFileName().toString()));
        assertFalse(filter.accept(aTempDir.toFile(), file.getFileName().toString()));
        assertFalse(filter.accept(aTempDir.toFile(), "does-not-exist"));
    }

}
