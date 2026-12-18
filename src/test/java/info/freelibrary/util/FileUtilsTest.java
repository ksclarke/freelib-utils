
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.NoSuchAlgorithmException;
import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import info.freelibrary.util.warnings.JDK;

/**
 * Tests for the {@link FileUtils} class.
 */
public class FileUtilsTest {

    /** A "does not exist" string. */
    private static final String DOES_NOT_EXIST = "doesnotexist";

    /** A test file. */
    private static final File TEST_FILE = new File("src/test/resources/test_file");

    /** A test folder. */
    private static final File TEST_FOLDER = new File("src/test/resources/test_folder");

    /** A mapping of the test folder. */
    private static final String TEST_FOLDER_MAP = "target/test-classes/test_folder-map.txt";

    /** A wildcard constant. */
    private static final String WILDCARD = ".*";

    /** A regex for text files. */
    private static final String TXT_REGEX = ".*\\.txt";

    /** A test folder name constant. */
    private static final String TEST_FOLDER_NAME = "test_folder";

    /** A POSIX 0755 permissions string. */
    private static final String PERMS_755 = "rwxr-xr-x";

    /** A POSIX 0644 permissions string. */
    private static final String PERMS_644 = "rw-r--r--";

    /** A read permission flag. */
    private static final String READ_PERM = "r";

    /** A read-write-execute permission flag. */
    private static final String RWX_PERM = "rwx";

    /** A temporary directory, created by JUnit for each test and deleted afterwards. */
    @TempDir
    private File myTmpDir;

    /**
     * Tests using the private constructor.
     *
     * @throws NoSuchMethodException If the test constructor does not exist
     * @throws IllegalAccessException If the constructors accessibility cannot be set
     * @throws InvocationTargetException If the constructor cannot be invoked
     * @throws InstantiationException If the constructor cannot be instantiated
     */
    @Test
    public void testConstructorIsPrivate()
            throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        final Constructor<FileUtils> constructor = FileUtils.class.getDeclaredConstructor();

        assertTrue(Modifier.isPrivate(constructor.getModifiers()), "Constructor should be private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    /**
     * Tests copy(File, File).
     *
     * @throws IOException If there is trouble copying.
     */
    @Test
    public void testCopyFileDir() throws IOException {
        final File newDir = new File(myTmpDir, UUID.randomUUID().toString());

        FileUtils.copy(TEST_FOLDER, newDir);
    }

    /**
     * Tests copy(File, File).
     *
     * @throws IOException If there is trouble copying files
     */
    @Test
    public void testCopyFileFile() throws IOException {
        final File newFile = new File(myTmpDir, UUID.randomUUID().toString());

        FileUtils.copy(TEST_FILE, newFile);

        assertTrue(newFile.exists());
    }

    /**
     * Tests copy(File, File).
     */
    @Test
    public void testCopyFileFileDir() {
        assertThrows(IOException.class, () -> FileUtils.copy(TEST_FILE, myTmpDir));
    }

    /**
     * Test method for {@link FileUtils#delete(File)}.
     */
    @Test
    public void testDeleteOfEmptyDir() {
        final File dir = new File("target/test-classes/test_folder");

        try {
            if (!dir.exists()) {
                FileUtils.copy(TEST_FOLDER, dir);
            }
        } catch (final IOException details) {
            fail(details.getMessage());
        }

        assertTrue(FileUtils.delete(dir));
    }

    /**
     * Tests getExt(String).
     */
    @Test
    public void testGetExtString() {
        assertEquals("txt", FileUtils.getExt(TEST_FOLDER_MAP));
    }

    /**
     * Tests getExt(String).
     */
    @Test
    public void testGetExtStringNoExt() {
        assertEquals("", FileUtils.getExt(TEST_FILE.getName()));
    }

    /**
     * Test method for {@link FileUtils#getSize(File)}.
     */
    @Test
    public void testGetSize() {
        assertEquals(25403, FileUtils.getSize(TEST_FOLDER));
    }

    /**
     * Tests getSize().
     */
    @Test
    public void testGetSizeEmpty() {
        assertEquals(0, FileUtils.getSize(new File(DOES_NOT_EXIST)));
    }

    /**
     * Tests getSize().
     */
    @Test
    public void testGetSizeNull() {
        assertEquals(0, FileUtils.getSize((File) null));
    }

    /**
     * Tests listFiles(File, FilenameFilter, Boolean, String).
     */
    @Test
    public void testListFilesFileFilenameFilterBooleanString() {
        assertThrows(FileNotFoundException.class, () -> FileUtils.listFiles(new File(DOES_NOT_EXIST),
                new RegexFileFilter(WILDCARD), true, new String[] {}));
    }

    /**
     * Tests listFiles(File, FilenameFilter, Boolean, String array).
     *
     * @throws FileNotFoundException If the file isn't found
     */
    @Test
    public void testListFilesFileFilenameFilterBooleanStringFileTarget() throws FileNotFoundException {
        assertEquals(1, FileUtils.listFiles(new File(TEST_FOLDER_MAP), new RegexFileFilter(WILDCARD), false,
                new String[] {}).length);
    }

    /**
     * Tests listFiles(File, FilenameFilter, Boolean, String array) ignores matching directories recursively.
     *
     * @throws FileNotFoundException If the file isn't found
     */
    @Test
    public void testListFilesFileFilenameFilterBooleanStringFileTargetIgnored() throws FileNotFoundException {
        assertEquals(2, FileUtils.listFiles(TEST_FOLDER, new RegexFileFilter(TXT_REGEX), true,
                TEST_FOLDER_NAME).length);
    }

    /**
     * Tests listFiles(File, FilenameFilter, Boolean, String...) with an unsorted ignore list.
     *
     * @throws FileNotFoundException If the file isn't found
     */
    @Test
    public void testListFilesUnsortedIgnoreList() throws FileNotFoundException {
        assertEquals(1, FileUtils.listFiles(TEST_FOLDER, new RegexFileFilter(TXT_REGEX), true, "test_folder2",
                TEST_FOLDER_NAME).length);
    }

    /**
     * Tests {@link FileUtils#convertToInt(Set)} and {@link FileUtils#convertToPermissionsSet(int)}.
     */
    @Test
    public void testConvertPermissionsRoundTrip() {
        assertEquals(0755, FileUtils.convertToInt(PosixFilePermissions.fromString(PERMS_755)));
        assertEquals(0644, FileUtils.convertToInt(PosixFilePermissions.fromString(PERMS_644)));
        assertEquals(0700, FileUtils.convertToInt(PosixFilePermissions.fromString("rwx------")));
        assertEquals(PosixFilePermissions.fromString(PERMS_755), FileUtils.convertToPermissionsSet(0755));
        assertEquals(PosixFilePermissions.fromString(PERMS_644), FileUtils.convertToPermissionsSet(0644));

        for (int mode = 0; mode <= 0777; mode++) {
            final Set<PosixFilePermission> perms = FileUtils.convertToPermissionsSet(mode);
            assertEquals(mode, FileUtils.convertToInt(perms));
        }
    }

    /**
     * Tests {@link FileUtils#dirIsUseable(String, String)}.
     *
     * @throws IOException If creating the temporary directory fails
     */
    @Test
    public void testDirIsUseable() throws IOException {
        final File tempDir = Files.createTempDirectory("freelib-dir-useable-").toFile();

        try {
            assertTrue(FileUtils.dirIsUseable(tempDir.getAbsolutePath(), READ_PERM));
            assertTrue(FileUtils.dirIsUseable(tempDir.getAbsolutePath(), "rw"));
            assertTrue(FileUtils.dirIsUseable(tempDir.getAbsolutePath(), RWX_PERM));
            assertFalse(FileUtils.dirIsUseable(TEST_FILE.getAbsolutePath(), READ_PERM));

            if (tempDir.setWritable(false) && !tempDir.canWrite()) {
                assertTrue(FileUtils.dirIsUseable(tempDir.getAbsolutePath(), READ_PERM));
                assertFalse(FileUtils.dirIsUseable(tempDir.getAbsolutePath(), "w"));
                assertFalse(FileUtils.dirIsUseable(tempDir.getAbsolutePath(), RWX_PERM));
            }
        } finally {
            tempDir.setWritable(true);
            FileUtils.delete(tempDir);
        }
    }

    /**
     * Tests listFiles(File, FilenameFilter, Boolean, String array).
     *
     * @throws FileNotFoundException If the file isn't found
     */
    @Test
    public void testListFilesFileFilenameFilterBooleanStringFileTargetJpg() throws FileNotFoundException {
        assertEquals(0, FileUtils.listFiles(new File(TEST_FOLDER_MAP), new RegexFileFilter(".*\\.jpg"), false,
                new String[] {}).length);
    }

    /**
     * Test method for {@link FileUtils#sizeFromBytes(long)}.
     */
    @Test
    public void testSizeFromBytes() {
        assertEquals("40 kilobytes", FileUtils.sizeFromBytes(41787));
    }

    /**
     * Tests stripExt(File).
     */
    @Test
    public void testStripExtFile() {
        assertEquals("test_folder-map", FileUtils.stripExt(new File(TEST_FOLDER_MAP)));
    }

    /**
     * Tests stripExt(File).
     */
    @Test
    public void testStripExtFileNoDot() {
        assertEquals("test_file", FileUtils.stripExt(TEST_FILE));
    }

    /**
     * Tests {@link FileUtils#hash(File, String)} against the standard test vectors for "abc".
     *
     * @param aTempDir A temporary directory
     * @throws IOException If the test file can't be written or read
     * @throws NoSuchAlgorithmException If a digest algorithm isn't available
     */
    @Test
    public void testHash(@TempDir final Path aTempDir) throws IOException, NoSuchAlgorithmException {
        final File file = Files.writeString(aTempDir.resolve("abc.txt"), "abc").toFile();

        assertEquals("900150983cd24fb0d6963f7d28e17f72", FileUtils.hash(file, "MD5"));
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
                FileUtils.hash(file, "SHA-256"));
        assertThrows(NoSuchAlgorithmException.class, () -> FileUtils.hash(file, "NO-SUCH-DIGEST"));
    }

    /**
     * Tests converting file URLs in their different forms to files. The URLs are built from real files so the test
     * uses the platform's own path format (e.g., drive letters on Windows).
     *
     * @param aFileName The name of a file in the temporary directory
     * @param aTempDir A temporary directory
     * @throws MalformedURLException If a test URL is malformed
     */
    @ParameterizedTest
    @ValueSource(strings = { "example", "a b", "a+b" })
    public void testToFileForms(final String aFileName, @TempDir final File aTempDir) throws MalformedURLException {
        final File file = new File(aTempDir, aFileName).getAbsoluteFile();

        // The file:/path form
        assertEquals(file, FileUtils.toFile(file.toURI().toURL()));
        // The file:///path form
        assertEquals(file, FileUtils.toFile(file.toPath().toUri().toURL()));
        // The file://localhost/path form
        assertEquals(file, FileUtils.toFile(URI.create("file://localhost" + file.toURI().getRawPath()).toURL()));
    }

    /**
     * Tests that {@link FileUtils#toFile(URL)} keeps a URL's host, as in a UNC path (e.g., a Windows network share),
     * and that a URL with just <code>localhost</code> is the root directory.
     *
     * @throws MalformedURLException If a test URL is malformed
     */
    @Test
    public void testToFileWithHost() throws MalformedURLException {
        assertEquals(new File("//server/share/a b"), FileUtils.toFile(URI.create("file://server/share/a%20b").toURL()));
        assertEquals(new File("//server"), FileUtils.toFile(URI.create("file://server").toURL()));
        assertEquals(new File("/"), FileUtils.toFile(URI.create("file://LOCALHOST").toURL()));
    }

    /**
     * Tests that {@link FileUtils#toFile(URL)} decodes relative file URLs, keeps a plus sign, and keeps a percent sign
     * that isn't part of an escape.
     *
     * @throws MalformedURLException If a test URL is malformed
     */
    @Test
    @SuppressWarnings(JDK.DEPRECATION)
    public void testToFileRelative() throws MalformedURLException {
        assertEquals(new File("a b"), FileUtils.toFile(URI.create("file:a%20b").toURL()));
        assertEquals(new File("a+b"), FileUtils.toFile(URI.create("file:a%2Bb").toURL()));
        assertEquals(new File("c+d"), FileUtils.toFile(URI.create("file:c+d").toURL()));
        assertEquals(new File("100%"), FileUtils.toFile(new URL("file:100%")));
    }

    /**
     * Tests toFileURL.
     *
     * @throws MalformedURLException If the supplied URL is malformed
     */
    @Test
    public void testToFileURL() throws MalformedURLException {
        final URL url = new File(TEST_FOLDER_MAP).toPath().toAbsolutePath().toUri().toURL();
        final File testFile = FileUtils.toFile(url);

        assertTrue(testFile.exists(), "Failed to test: " + url);
    }

    /**
     * Tests toFileURL.
     */
    @Test
    public void testToFileURLBad() {
        assertThrows(MalformedURLException.class, () -> FileUtils.toFile(URI.create("http://example.org").toURL()));
    }

    /**
     * Tests that {@link FileUtils#delete(File)} does not follow directory symlinks into external targets.
     *
     * @throws IOException If creating test files fails
     */
    @Test
    public void testDeleteDoesNotFollowSymlink() throws IOException {
        final Path tempRoot = Files.createTempDirectory("freelib-del-symlink-");
        final Path dirToDelete = Files.createDirectories(tempRoot.resolve("victim"));
        final Path externalDir = Files.createDirectories(tempRoot.resolve("external"));
        final Path externalFile = externalDir.resolve("keep.txt");

        try {
            Files.write(externalFile, "keep".getBytes(StandardCharsets.UTF_8));
            Files.createSymbolicLink(dirToDelete.resolve("link"), externalDir);

            assertTrue(FileUtils.delete(dirToDelete.toFile()));
            assertFalse(Files.exists(dirToDelete));
            assertTrue(Files.exists(externalFile));
        } finally {
            FileUtils.delete(tempRoot.toFile());
        }
    }

    /**
     * Tests that {@link FileUtils#copy(File, File)} does not follow symlinks or loop on symlink cycles.
     *
     * @throws IOException If creating test files fails
     */
    @Test
    public void testCopyDoesNotFollowSymlink() throws IOException {
        final Path tempRoot = Files.createTempDirectory("freelib-copy-symlink-");
        final Path srcDir = Files.createDirectories(tempRoot.resolve("src"));
        final Path dstDir = tempRoot.resolve("dst");
        final Path externalDir = Files.createDirectories(tempRoot.resolve("ext"));
        final String regularFile = "regular.txt";
        final String extLink = "ext-link";
        final String cycleLink = "cycle-link";

        try {
            Files.write(srcDir.resolve(regularFile), "regular".getBytes(StandardCharsets.UTF_8));
            Files.write(externalDir.resolve("secret.txt"), "secret".getBytes(StandardCharsets.UTF_8));
            Files.createSymbolicLink(srcDir.resolve(extLink), externalDir);
            Files.createSymbolicLink(srcDir.resolve(cycleLink), srcDir);

            FileUtils.copy(srcDir.toFile(), dstDir.toFile());

            assertTrue(Files.exists(dstDir.resolve(regularFile)));
            assertFalse(Files.exists(dstDir.resolve(extLink)));
            assertFalse(Files.exists(dstDir.resolve(cycleLink)));
        } finally {
            FileUtils.delete(tempRoot.toFile());
        }
    }

}
