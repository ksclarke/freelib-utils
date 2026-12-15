
package info.freelibrary.util;

import static info.freelibrary.util.Constants.EMPTY;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import java.util.regex.Pattern;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

/**
 * Test for {@link info.freelibrary.util.JarUtils}.
 */
public class JarUtilsTest {

    /**
     * A test Jar file.
     */
    private static final File JAR_FILE = new File("src/test/resources/test_folder.jar");

    /**
     * A pattern to check that a Jar on the classpath exists.
     */
    private static final Pattern JAR_PATTERN =
            Pattern.compile("jar:file://.*/.m2/repository/org/slf4j/slf4j-api/[0-9\\.]*/slf4j-api-[0-9\\.]*.jar!/");

    /**
     * The path to the test file.
     */
    private static final String TEST_FILE_PATH = "test_folder/test_folder2/test_file1.txt";

    /** A destination directory name used in extraction tests. */
    private static final String DEST_DIR_NAME = "dest";

    /**
     * The JDK's temporary directory.
     */
    private static final File TMP_DIR = new File(System.getProperty("java.io.tmpdir"));

    /**
     * Test clean-up performed after test has run.
     */
    @AfterEach
    public void afterTest() {
        FileUtils.delete(new File(TMP_DIR, "test_folder"));
    }

    /**
     * Tests the JarUtils contains method.
     *
     * @throws IOException If there is trouble reading the Jar file
     */
    @Test
    public void testContains() throws IOException {
        assertTrue(JarUtils.contains(new JarFile(JAR_FILE), TEST_FILE_PATH));
    }

    /**
     * Tests the {@link info.freelibrary.util.JarUtils#extract(File, String, File)} method.
     */
    @Test
    public void testExtractFileStringFile() throws IOException {
        JarUtils.extract(JAR_FILE, TEST_FILE_PATH, TMP_DIR);
        assertTrue(new File(TMP_DIR, TEST_FILE_PATH).exists());
    }

    /**
     * Tests that supplied a file that doesn't exist.
     */
    @Test
    public void testExtractNoSuchFile() {
        assertThrows(NoSuchFileException.class, () -> JarUtils.extract("test_folder.jar", EMPTY, TMP_DIR));
    }

    /**
     * Tests the {@link info.freelibrary.util.JarUtils#extract(URL, String, File)} method.
     */
    @Test
    public void testExtractStringStringFile() throws IOException {
        JarUtils.extract(JarUtils.JAR_URL_PROTOCOL + JAR_FILE.getAbsolutePath(), TEST_FILE_PATH, TMP_DIR);
        assertTrue(new File(TMP_DIR, TEST_FILE_PATH).exists());
    }

    /**
     * Tests extracting a Jar subfile from the supplied Jar URL.
     *
     * @throws IOException If there is trouble reading from the Jar file
     */
    @Test
    public void testExtractURLStringFile() throws IOException {
        JarUtils.extract(URI.create(
                JarUtils.JAR_URL_PROTOCOL + JAR_FILE.getAbsolutePath() + JarUtils.JAR_URL_DELIMITER + TEST_FILE_PATH)
                .toURL(), TMP_DIR);
        assertTrue(new File(TMP_DIR, TEST_FILE_PATH).exists());
    }

    /**
     * Tests getting the Jars on the classpath.
     */
    @Test
    public void testGetJarURLs() throws IOException {
        assertTrue(Arrays.stream(JarUtils.getJarURLs()).map(URL::toExternalForm)
                .anyMatch(url -> JAR_PATTERN.matcher(url).matches()));
    }

    /**
     * Tests that {@link JarUtils#extract(File, String, File)} rejects Zip Slip path traversal entries.
     *
     * @throws IOException If creating the test archive fails
     */
    @Test
    public void testExtractRejectsZipSlipTraversal() throws IOException {
        final Path tempRoot = Files.createTempDirectory("freelib-jar-zipslip-");
        final Path destDir = Files.createDirectories(tempRoot.resolve(DEST_DIR_NAME));
        final Path maliciousJar = tempRoot.resolve("malicious.jar");
        final String traversalEntry = "../escaped.txt";

        try {
            try (JarOutputStream jos = new JarOutputStream(Files.newOutputStream(maliciousJar))) {
                jos.putNextEntry(new JarEntry(traversalEntry));
                jos.write("pwned".getBytes(StandardCharsets.UTF_8));
                jos.closeEntry();
            }

            try {
                JarUtils.extract(maliciousJar.toFile(), traversalEntry, destDir.toFile());
                fail("Expected IOException for Zip Slip entry");
            } catch (final IOException expected) {
                assertFalse(Files.exists(tempRoot.resolve("escaped.txt")));
            }
        } finally {
            FileUtils.delete(tempRoot.toFile());
        }
    }

    /**
     * Tests that {@link JarUtils#extract(File, String, File)} rejects absolute path entries.
     *
     * @throws IOException If creating the test archive fails
     */
    @Test
    public void testExtractRejectsAbsolutePathEntry() throws IOException {
        final Path tempRoot = Files.createTempDirectory("freelib-jar-abs-");
        final Path destDir = Files.createDirectories(tempRoot.resolve(DEST_DIR_NAME));
        final Path maliciousJar = tempRoot.resolve("abs.jar");
        final String absEntry = "/tmp/freelib-abs-escaped.txt";

        try {
            try (JarOutputStream jos = new JarOutputStream(Files.newOutputStream(maliciousJar))) {
                jos.putNextEntry(new JarEntry(absEntry));
                jos.write("data".getBytes(StandardCharsets.UTF_8));
                jos.closeEntry();
            }

            try {
                JarUtils.extract(maliciousJar.toFile(), absEntry, destDir.toFile());
                fail("Expected IOException for absolute path entry");
            } catch (final IOException expected) {
                assertTrue(expected.getMessage().contains(absEntry));
            }
        } finally {
            FileUtils.delete(tempRoot.toFile());
        }
    }
}
