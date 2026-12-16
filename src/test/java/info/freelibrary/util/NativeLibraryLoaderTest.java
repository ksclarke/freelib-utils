
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import info.freelibrary.util.NativeLibraryLoader.Architecture;

/**
 * Test of NativeLibraryLoader.
 */
public class NativeLibraryLoaderTest {

    /** A key for the OS' architecture. */
    private static final String OS_ARCH = "os.arch";

    /** A key for the OS' name. */
    private static final String OS_NAME = "os.name";

    /** The test OS name. */
    private String myOS;

    /** The test OS architecture. */
    private String myArchitecture;

    /**
     * Sets up the test environment.
     */
    @BeforeEach
    public void setUp() {
        myOS = System.getProperty(OS_NAME);
        myArchitecture = System.getProperty(OS_ARCH);
    }

    /**
     * Cleans up the test environment.
     */
    @AfterEach
    public void tearDown() {
        System.setProperty(OS_NAME, myOS);
        System.setProperty(OS_ARCH, myArchitecture);
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureLinux32NotNull() {
        assertNotNull(Architecture.valueOf("LINUX_32"), "Linux 32 should not be null");
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureLinux64NotNull() {
        assertNotNull(Architecture.valueOf("LINUX_64"), "Linux 64 should not be null");
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureUnknownNotNull() {
        assertNotNull(Architecture.valueOf("UNKNOWN"), "Unknown should not be null");
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureLinuxArmNotNull() {
        assertNotNull(Architecture.valueOf("LINUX_ARM"), "Linux ARM should not be null");
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureWindows32NotNull() {
        assertNotNull(Architecture.valueOf("WINDOWS_32"), "Windows 32 should not be null");
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureWindows64NotNull() {
        assertNotNull(Architecture.valueOf("WINDOWS_64"), "Windows 64 should not be null");
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureOsx32NotNull() {
        assertNotNull(Architecture.valueOf("OSX_32"), "OSX 32 should not be null");
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureOsx64NotNull() {
        assertNotNull(Architecture.valueOf("OSX_64"), "OSX 64 should not be null");
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureOsxArmNotNull() {
        assertNotNull(Architecture.valueOf("OSX_ARM"), "OSX ARM should not be null");
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureOsxPpcNotNull() {
        assertNotNull(Architecture.valueOf("OSX_PPC"), "OSX PPC should not be null");
    }

    /**
     * Tests Architecture.
     */
    @Test
    public void testArchitectureEnum() {
        assertEquals(10, NativeLibraryLoader.Architecture.values().length, "Architecture should contain 10 values");
    }

    /**
     * Tests detection of {@code aarch64} processors on Linux and macOS.
     */
    @Test
    public void testAarch64Detection() {
        final String aarch64 = "aarch64";
        final String libName = "foo";

        assertEquals(Architecture.LINUX_ARM, NativeLibraryLoader.detectArchitecture("Linux", aarch64));
        assertEquals(Architecture.OSX_ARM, NativeLibraryLoader.detectArchitecture("Mac OS X", aarch64));
        assertEquals("libfoo.so", NativeLibraryLoader.getPlatformLibraryName(libName, Architecture.LINUX_ARM));
        assertEquals("libfoo.dylib", NativeLibraryLoader.getPlatformLibraryName(libName, Architecture.OSX_ARM));
    }

    /**
     * Tests that {@link NativeLibraryLoader#createPrivateTempFile(String)} creates unique owner-only temp files.
     *
     * @throws IOException If creating or deleting the temp file fails
     */
    @Test
    public void testCreatePrivateTempFile() throws IOException {
        final String fileName = "libtest.so";
        final Path first = NativeLibraryLoader.createPrivateTempFile(fileName);
        final Path second = NativeLibraryLoader.createPrivateTempFile(fileName);

        try {
            assertTrue(Files.exists(first));
            assertTrue(Files.exists(second));
            assertNotEquals(first, second);

            // Owner-only permissions can only be checked on file systems that support POSIX attributes
            if (first.getFileSystem().supportedFileAttributeViews().contains("posix")) {
                final Set<PosixFilePermission> perms = Files.getPosixFilePermissions(first);
                assertEquals(PosixFilePermissions.fromString("rwx------"), perms);
            }
        } finally {
            Files.deleteIfExists(first);
            Files.deleteIfExists(second);
        }
    }

    /**
     * Tests the NativeLibraryLoader constructor.
     *
     * @throws NoSuchMethodException If the constructor cannot be accessed
     * @throws IllegalAccessException If trying to set accessibility is forbidden
     * @throws InvocationTargetException If the target cannot be invoked
     * @throws InstantiationException If the constructor cannot be instantiated
     */
    @Test
    public void testConstructorIsPrivate()
            throws NoSuchMethodException, IllegalAccessException, InvocationTargetException, InstantiationException {
        final Constructor<NativeLibraryLoader> constructor = NativeLibraryLoader.class.getDeclaredConstructor();

        assertTrue(Modifier.isPrivate(constructor.getModifiers()), "Constructor should be private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    /**
     * Tests detecting the architecture from the operating system name and processor architecture.
     *
     * @param aOsName An operating system name
     * @param aOsArch A processor architecture
     * @param aExpected The architecture that should be detected
     */
    @ParameterizedTest
    @CsvSource({ "Linux, i386, LINUX_32", "Linux, amd64, LINUX_64", "Linux, x86_64, LINUX_64",
        "Linux, aarch64, LINUX_ARM", "Linux, arm, LINUX_ARM", "Linux, ppc64, UNKNOWN", "Linux, sparc, UNKNOWN",
        "Windows 11, x86, WINDOWS_32", "Windows 11, amd64, WINDOWS_64", "Windows 11, aarch64, UNKNOWN",
        "Mac OS X, i386, OSX_32", "Mac OS X, x86_64, OSX_64", "Mac OS X, aarch64, OSX_ARM", "Mac OS X, ppc, OSX_PPC",
        "SunOS, amd64, UNKNOWN" })
    public void testDetectArchitecture(final String aOsName, final String aOsArch, final Architecture aExpected) {
        assertEquals(aExpected, NativeLibraryLoader.detectArchitecture(aOsName, aOsArch));
    }

    /**
     * Tests that a missing operating system name or processor architecture gives an unknown architecture.
     */
    @Test
    public void testDetectArchitectureWithNulls() {
        assertEquals(Architecture.UNKNOWN, NativeLibraryLoader.detectArchitecture(null, "amd64"));
        assertEquals(Architecture.UNKNOWN, NativeLibraryLoader.detectArchitecture("GNU/Linux", null));
    }

    /**
     * Tests the platform-specific library file names.
     *
     * @param aArchitecture An architecture
     * @param aExpected The library file name expected for that architecture
     */
    @ParameterizedTest
    @CsvSource({ "LINUX_32, libexample.so", "LINUX_64, libexample.so", "LINUX_ARM, libexample.so",
        "WINDOWS_32, example.dll", "WINDOWS_64, example.dll", "OSX_32, libexample.dylib", "OSX_64, libexample.dylib",
        "OSX_ARM, libexample.dylib", "OSX_PPC, libexample.dylib" })
    public void testGetPlatformLibraryName(final Architecture aArchitecture, final String aExpected) {
        assertEquals(aExpected, NativeLibraryLoader.getPlatformLibraryName("example", aArchitecture));
    }

    /**
     * Tests that an unknown architecture has no library file name, and that a warning is logged.
     */
    @Test
    public void testGetPlatformLibraryNameUnknown() {
        try (LogCapture logs = new LogCapture(NativeLibraryLoader.class)) {
            assertNull(NativeLibraryLoader.getPlatformLibraryName("unknown", Architecture.UNKNOWN));
            assertEquals(List.of("Unexpected architecture value: UNKNOWN"), logs.getMessages());
        }
    }

    /**
     * Tests that loading a library that isn't on the classpath fails with a {@link FileNotFoundException}.
     */
    @Test
    public void testLoadMissingLibrary() {
        assertThrows(FileNotFoundException.class, () -> NativeLibraryLoader.load("no-such-native-library"));
    }

}
