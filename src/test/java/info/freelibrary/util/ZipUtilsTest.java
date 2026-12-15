
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests of ZipUtils.
 */
public class ZipUtilsTest {

    /** The logger for the tests. */
    private static final Logger LOGGER = LoggerFactory.getLogger(ZipUtilsTest.class, MessageCodes.BUNDLE);

    /** A temporary directory used in testing. */
    private static final File TMP_DIR = new File(System.getProperty("java.io.tmpdir"));

    /** A test file name. */
    private static final String FILE_NAME = "80_char_test_1.txt";

    /** A test folder name. */
    private static final String FOLDER_NAME = "test_folder";

    /** The resources directory used in testing. */
    private static final File RESOURCES_DIR = new File("src/test/resources");

    /** A Zip file extension. */
    private static final String ZIP_EXT = ".zip";

    /** A forward-slash ZIP separator. */
    private static final String SLASH = "/";

    /** A name pattern used in testing. */
    private static final String ZIP_TEST = "ziptest-";

    /** The set of test files. */
    private final Set<String> myFiles = new HashSet<>();

    /**
     * Set up the testing environment.
     */
    @BeforeEach
    public void beforeTest() {
        final String[] files = { "test_folder/test_folder2/test_file1.txt",
            "test_folder/test_folder2/test_folder/test_file1.txt", "test_folder/test_file1.txt",
            "test_folder/test_folder/test_file1.txt", "test_folder/test_folder/test_file2.txt" };

        Collections.addAll(myFiles, files);
    }

    /**
     * Tests ZipUtils.
     *
     * @throws IOException If there is trouble using ZipUtils
     */
    @Test
    public void testZipFileFile() throws IOException {
        final File zipFile = new File(TMP_DIR, ZIP_TEST + UUID.randomUUID().toString() + ZIP_EXT);
        final File dir = new File(RESOURCES_DIR, FOLDER_NAME);
        final ZipInputStream zipStream;

        zipFile.deleteOnExit();

        ZipEntry zipEntry;
        ZipUtils.zip(dir, zipFile);

        zipStream = new ZipInputStream(new FileInputStream(zipFile));

        while ((zipEntry = zipStream.getNextEntry()) != null) {
            final String name = zipEntry.getName();

            if (!myFiles.remove(name)) {
                fail(LOGGER.getMessage(MessageCodes.UTIL_063, name));
            }
        }

        IOUtils.closeQuietly(zipStream);

        if (myFiles.size() != 0) {
            fail(LOGGER.getMessage(MessageCodes.UTIL_064));
        }
    }

    /**
     * Tests ZipUtils.
     *
     * @throws IOException If there is trouble using ZipUtils
     */
    @Test
    public void testZipFileFileFileArray() throws IOException {
        final File zipFile = new File(TMP_DIR, ZIP_TEST + UUID.randomUUID().toString() + ZIP_EXT);
        final File dir = new File(RESOURCES_DIR, FOLDER_NAME);
        final File other = new File(RESOURCES_DIR, FILE_NAME);
        final ZipInputStream zipStream;

        zipFile.deleteOnExit();

        ZipEntry zipEntry;
        ZipUtils.zip(dir, zipFile, other);

        zipStream = new ZipInputStream(new FileInputStream(zipFile));
        myFiles.add(FOLDER_NAME + SLASH + FILE_NAME);

        while ((zipEntry = zipStream.getNextEntry()) != null) {
            final String name = zipEntry.getName();

            if (!myFiles.remove(name)) {
                fail(LOGGER.getMessage(MessageCodes.UTIL_063, name));
            }
        }

        IOUtils.closeQuietly(zipStream);

        if (myFiles.size() != 0) {
            fail(LOGGER.getMessage(MessageCodes.UTIL_064));
        }
    }

    /**
     * Tests ZipUtils.
     *
     * @throws IOException If there is trouble using ZipUtils
     */
    @Test
    public void testZipFileFileFilenameFilterFileArray() throws IOException {
        final File zipFile = new File(TMP_DIR, ZIP_TEST + UUID.randomUUID().toString() + ZIP_EXT);
        final File dir = new File(RESOURCES_DIR, FOLDER_NAME);
        final File other = new File(RESOURCES_DIR, FILE_NAME);
        final ZipInputStream zipStream;

        zipFile.deleteOnExit();

        ZipEntry zipEntry;
        ZipUtils.zip(dir, zipFile, new FileExtFileFilter("txt"), other);

        zipStream = new ZipInputStream(new FileInputStream(zipFile));
        myFiles.add(FOLDER_NAME + SLASH + FILE_NAME);

        while ((zipEntry = zipStream.getNextEntry()) != null) {
            final String name = zipEntry.getName();

            if (!myFiles.remove(name)) {
                fail("Found an unexpected zip entry: " + name);
            }
        }

        IOUtils.closeQuietly(zipStream);

        if (myFiles.size() != 0) {
            fail("Failed to find all the zip entries");
        }
    }

    /**
     * Tests that {@link ZipUtils#zip(File, File)} does not follow symlinks or emit leading slashes/backslashes.
     *
     * @throws IOException If creating test files or zipping fails
     */
    @Test
    public void testZipDoesNotFollowSymlinks() throws IOException {
        final Path tempRoot = Files.createTempDirectory("freelib-zip-symlink-");
        final Path srcDir = Files.createDirectories(tempRoot.resolve("src"));
        final Path externalDir = Files.createDirectories(tempRoot.resolve("external"));
        final Path zipFile = tempRoot.resolve("out.zip");

        final String secretFile = "secret.txt";

        try {
            Files.write(srcDir.resolve("inside.txt"), "inside".getBytes(StandardCharsets.UTF_8));
            Files.write(externalDir.resolve(secretFile), "secret".getBytes(StandardCharsets.UTF_8));
            Files.createSymbolicLink(srcDir.resolve("ext-link"), externalDir);
            Files.createSymbolicLink(srcDir.resolve("cycle-link"), srcDir);

            ZipUtils.zip(srcDir.toFile(), zipFile.toFile());

            final Set<String> entries = new HashSet<>();

            try (ZipInputStream zis = new ZipInputStream(Files.newInputStream(zipFile))) {
                ZipEntry entry;

                while ((entry = zis.getNextEntry()) != null) {
                    final String name = entry.getName();

                    assertFalse(name.startsWith(SLASH), "Zip entry must not start with /");
                    assertFalse(name.contains("\\"), "Zip entry must not contain backslash");
                    entries.add(name);
                }
            }

            assertTrue(entries.contains("src/inside.txt"));
            assertFalse(entries.stream().anyMatch(name -> name.contains(secretFile)));
        } finally {
            FileUtils.delete(tempRoot.toFile());
        }
    }

}
