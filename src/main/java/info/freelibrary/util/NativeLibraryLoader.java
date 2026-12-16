
package info.freelibrary.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.Locale;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

import info.freelibrary.util.warnings.PMD;

/**
 * Utility class to load a native library that lives in the current classpath.
 */
public final class NativeLibraryLoader {

    /**
     * POSIX owner-only read/write/execute permissions for extracted native libraries.
     */
    private static final String OWNER_ONLY_PERMS = "rwx------";

    /**
     * Prefix for temporary extracted native library files.
     */
    private static final String TEMP_LIB_PREFIX = "freelib-native-";

    /**
     * A constant prefix for libraries.
     */
    private static final String LIB_PREFIX = "lib";

    /**
     * The logger used by the native library loader.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(NativeLibraryLoader.class, MessageCodes.BUNDLE);

    /**
     * An architecture assignment with unknown as the default.
     */
    private static Architecture myArchitecture = Architecture.UNKNOWN;

    /**
     * A constant for OS architecture.
     */
    private static final String OS_ARCH = "os.arch";

    /**
     * A constant for OS name.
     */
    private static final String OS_NAME = "os.name";

    /**
     * Constructor for the NativeLibraryLoader.
     */
    private NativeLibraryLoader() {
        // This is intentionally left empty
    }

    /**
     * Gets the architecture of the machine running the JVM.
     *
     * @return The architecture of the machine running the JVM
     */
    public static Architecture getArchitecture() {
        final String osName = System.getProperty(OS_NAME, Constants.EMPTY).toLowerCase(Locale.ROOT);

        if (Architecture.UNKNOWN == myArchitecture) {
            myArchitecture = detectArchitecture(osName, System.getProperty(OS_ARCH, Constants.EMPTY));
        }

        LOGGER.debug(MessageCodes.UTIL_023, myArchitecture, osName);
        return myArchitecture;
    }

    /**
     * Detects the {@link Architecture} from the supplied OS name and OS architecture strings.
     *
     * @param aOsName The OS name (e.g., from {@code os.name})
     * @param aOsArch The OS architecture (e.g., from {@code os.arch})
     * @return The detected architecture
     */
    @SuppressWarnings({ PMD.CYCLOMATIC_COMPLEXITY, PMD.COGNITIVE_COMPLEXITY, PMD.AVOID_DEEPLY_NESTED_IF_STMTS })
    static Architecture detectArchitecture(final String aOsName, final String aOsArch) {
        final Processor processor = getProcessor(aOsArch);
        Architecture architecture = Architecture.UNKNOWN;

        if (Processor.UNKNOWN != processor && aOsName != null) {
            final String name = aOsName.toLowerCase(Locale.ROOT);

            if (name.contains("nix") || name.contains("nux")) {
                if (Processor.INTEL_32 == processor) {
                    architecture = Architecture.LINUX_32;
                } else if (Processor.INTEL_64 == processor) {
                    architecture = Architecture.LINUX_64;
                } else if (Processor.ARM == processor) {
                    architecture = Architecture.LINUX_ARM;
                }
            } else if (name.contains("win")) {
                if (Processor.INTEL_32 == processor) {
                    architecture = Architecture.WINDOWS_32;
                } else if (Processor.INTEL_64 == processor) {
                    architecture = Architecture.WINDOWS_64;
                }
            } else if (name.contains("mac")) {
                if (Processor.INTEL_32 == processor) {
                    architecture = Architecture.OSX_32;
                } else if (Processor.INTEL_64 == processor) {
                    architecture = Architecture.OSX_64;
                } else if (Processor.ARM == processor) {
                    architecture = Architecture.OSX_ARM;
                } else if (Processor.PPC == processor) {
                    architecture = Architecture.OSX_PPC;
                }
            }
        }

        return architecture;
    }

    /**
     * Gets the library name for the current platform.
     *
     * @param aLibraryName The platform-independent library name
     * @return The library name for the current platform
     */
    public static String getPlatformLibraryName(final String aLibraryName) {
        return getPlatformLibraryName(aLibraryName, getArchitecture());
    }

    /**
     * Gets the library name for the supplied architecture.
     *
     * @param aLibraryName The platform-independent library name
     * @param aArchitecture The target platform architecture
     * @return The library name for the supplied architecture, or {@code null} if unknown
     */
    @SuppressWarnings(PMD.CYCLOMATIC_COMPLEXITY)
    static String getPlatformLibraryName(final String aLibraryName, final Architecture aArchitecture) {
        final String libName = switch (aArchitecture) {
            case LINUX_32, LINUX_64, LINUX_ARM -> LIB_PREFIX + aLibraryName + ".so";
            case WINDOWS_32, WINDOWS_64 -> aLibraryName + ".dll";
            case OSX_32, OSX_64, OSX_ARM, OSX_PPC -> LIB_PREFIX + aLibraryName + ".dylib";
            default -> {
                LOGGER.warn("Unexpected architecture value: {}", aArchitecture);
                yield null;
            }
        };

        LOGGER.debug(MessageCodes.UTIL_025, libName);
        return libName;
    }

    /**
     * Loads a native library from the classpath by extracting it to a private temporary file.
     *
     * @param aNativeLibrary A native library to load from the classpath
     * @throws IOException If there is trouble reading from the Jar file or file system
     * @throws FileNotFoundException If a native library file cannot be found
     */
    public static void load(final String aNativeLibrary) throws IOException {
        final String libFileName = getPlatformLibraryName(aNativeLibrary);

        if (libFileName == null) {
            throw new IOException("Unsupported platform architecture: " + getArchitecture());
        }

        final URL url = ClasspathUtils.findFirst(libFileName);

        if (url == null) {
            throw new FileNotFoundException(LOGGER.getMessage(MessageCodes.UTIL_002, aNativeLibrary));
        }

        final Path libPath = extractToPrivateTempFile(url, libFileName);

        System.load(libPath.toAbsolutePath().toString());
    }

    /**
     * Extracts a native library to a newly created private temporary file and verifies it is non-empty.
     *
     * @param aUrl The URL pointing to the Jar file or library file
     * @param aLibFileName The platform library file name
     * @return The path to the extracted temporary file
     * @throws IOException If extracting or validating the file fails
     */
    private static Path extractToPrivateTempFile(final URL aUrl, final String aLibFileName) throws IOException {
        final Path libPath = createPrivateTempFile(aLibFileName);

        try {
            extractLibrary(aUrl, aLibFileName, libPath);
        } catch (final IOException details) {
            Files.deleteIfExists(libPath);
            throw details;
        }

        if (!Files.exists(libPath) || Files.size(libPath) <= 0) {
            Files.deleteIfExists(libPath);
            throw new IOException(LOGGER.getI18n(MessageCodes.UTIL_039, libPath));
        }

        return libPath;
    }

    /**
     * Creates a private temporary file with owner-only permissions on POSIX file systems.
     *
     * @param aLibFileName The platform library file name used as a suffix
     * @return The path to the newly created temporary file
     * @throws IOException If the temporary file cannot be created
     */
    static Path createPrivateTempFile(final String aLibFileName) throws IOException {
        final String suffix = Constants.DASH + aLibFileName;
        Path tempFile;

        try {
            final Set<PosixFilePermission> perms = PosixFilePermissions.fromString(OWNER_ONLY_PERMS);
            tempFile = Files.createTempFile(TEMP_LIB_PREFIX, suffix, PosixFilePermissions.asFileAttribute(perms));
        } catch (final UnsupportedOperationException details) {
            tempFile = Files.createTempFile(TEMP_LIB_PREFIX, suffix);
            final File file = tempFile.toFile();
            file.setReadable(true, true);
            file.setWritable(true, true);
            file.setExecutable(true, true);
        }

        tempFile.toFile().deleteOnExit();
        return tempFile;
    }

    /**
     * Extracts a native library from a Jar or classpath file URL to the target path.
     *
     * @param aUrl The URL pointing to the Jar file or library file
     * @param aLibFileName The library entry name inside the Jar file
     * @param aTargetPath The destination path to write the extracted library
     * @throws FileNotFoundException If the library entry cannot be found in the Jar file
     * @throws IOException If reading or writing the library fails
     */
    private static void extractLibrary(final URL aUrl, final String aLibFileName, final Path aTargetPath)
            throws IOException {
        final File sourceFile;

        try {
            sourceFile = new File(aUrl.toURI());
        } catch (final URISyntaxException details) {
            throw new IOException(details);
        }

        if (sourceFile.getName().endsWith(".jar")) {
            try (JarFile jarFile = new JarFile(sourceFile)) {
                final JarEntry entry = jarFile.getJarEntry(aLibFileName);

                if (entry == null) {
                    throw new FileNotFoundException(LOGGER.getMessage(MessageCodes.UTIL_002, aLibFileName));
                }

                try (InputStream inStream = jarFile.getInputStream(entry);
                        OutputStream outStream = Files.newOutputStream(aTargetPath)) {
                    IOUtils.copyStream(inStream, outStream);
                }
            }
        } else {
            try (InputStream inStream = Files.newInputStream(sourceFile.toPath());
                    OutputStream outStream = Files.newOutputStream(aTargetPath)) {
                IOUtils.copyStream(inStream, outStream);
            }
        }
    }

    /**
     * Gets the system processor type from the supplied OS architecture string.
     *
     * @param aOsArch The OS architecture string
     * @return A system processor type
     */
    private static Processor getProcessor(final String aOsArch) {
        Processor processor = Processor.UNKNOWN;

        if (aOsArch != null) {
            final String arch = aOsArch.toLowerCase(Locale.ROOT);

            if (arch.contains("arm") || arch.contains("aarch64")) {
                processor = Processor.ARM;
            } else if (arch.contains("ppc")) {
                processor = Processor.PPC;
            } else if (arch.contains("86") || arch.contains("amd")) {
                processor = arch.contains("64") ? Processor.INTEL_64 : Processor.INTEL_32;
            }

            LOGGER.debug(MessageCodes.UTIL_024, processor, arch);
        }

        return processor;
    }

    /**
     * Possible architectures of native libraries.
     */
    public enum Architecture {

        /** A 32 bit Linux architecture. */
        LINUX_32,

        /** A 64 bit Linux architecture. */
        LINUX_64,

        /** A Linux ARM architecture. */
        LINUX_ARM,

        /** A 32 bit OSX architecture. */
        OSX_32,

        /** A 64 bit OSX architecture. */
        OSX_64,

        /** An OSX ARM (Apple Silicon) architecture. */
        OSX_ARM,

        /** An OSX PPC architecture. */
        OSX_PPC,

        /** An unknown architecture. */
        UNKNOWN,

        /** A 32 bit Windows architecture. */
        WINDOWS_32,

        /** A 64 bit Windows architecture. */
        WINDOWS_64
    }

    /**
     * Possible processors for native libraries.
     */
    private enum Processor {

        /** An ARM processor. */
        ARM,

        /** A 32 bit Intel processor. */
        INTEL_32,

        /** A 64 bit Intel processor. */
        INTEL_64,

        /** A PPC processor. */
        PPC,

        /** An unknown processor type. */
        UNKNOWN
    }

}
