package info.freelibrary.util;

import static info.freelibrary.util.Constants.EMPTY;
import static info.freelibrary.util.Constants.PLUS;
import static info.freelibrary.util.Constants.SLASH;

import info.freelibrary.util.warnings.PMD;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.PosixFilePermission;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Utilities for working with files.
 */
@SuppressWarnings({ PMD.CYCLOMATIC_COMPLEXITY, PMD.GOD_CLASS, PMD.EXCESSIVE_IMPORTS })
public final class FileUtils {

    /**
     * A date format pattern.
     */
    public static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss Z";

    /** A constant for the file extension delimiter. */
    private static final char DOT = '.';

    /** A constant for the EXECUTE permission. */
    private static final String EXECUTE = "x";

    /** A constant for file type. */
    private static final String FILE_TYPE = "file";

    /**
     * The start of a file URL.
     */
    private static final String FILE_PREFIX = FILE_TYPE + ":";

    /**
     * The host name that refers to the local machine.
     */
    private static final String LOCALHOST = "localhost";

    /**
     * A percent-encoded plus sign, which keeps a plus from being decoded as a space.
     */
    private static final String ENCODED_PLUS = "%2B";

    /** A logger for FileUtils. */
    private static final Logger LOGGER = LoggerFactory.getLogger(FileUtils.class, MessageCodes.BUNDLE);

    /** A constant for the READ permission. */
    private static final String READ = "r";

    /** A regex expression for file extensions. */
    private static final String WILDCARD = ".*";

    /** A constant for the WRITE permission. */
    private static final String WRITE = "w";

    /**
     * Constructor for the contained file utilities.
     */
    private FileUtils() {
        // This is intentionally left empty
    }

    /**
     * Convert a PosixFilePermission set to an integer permissions mode.
     *
     * @param aPermSet A PosixFilePermission set
     * @return A permissions mode integer
     */
    @SuppressWarnings(PMD.N_PATH_COMPLEXITY)
    public static int convertToInt(final Set<PosixFilePermission> aPermSet) {
        int result = 0;

        if (aPermSet.contains(PosixFilePermission.OWNER_READ)) {
            result = result | 0x100;
        }

        if (aPermSet.contains(PosixFilePermission.OWNER_WRITE)) {
            result = result | 0x80;
        }

        if (aPermSet.contains(PosixFilePermission.OWNER_EXECUTE)) {
            result = result | 0x40;
        }

        if (aPermSet.contains(PosixFilePermission.GROUP_READ)) {
            result = result | 0x20;
        }

        if (aPermSet.contains(PosixFilePermission.GROUP_WRITE)) {
            result = result | 0x10;
        }

        if (aPermSet.contains(PosixFilePermission.GROUP_EXECUTE)) {
            result = result | 0x08;
        }

        if (aPermSet.contains(PosixFilePermission.OTHERS_READ)) {
            result = result | 0x04;
        }

        if (aPermSet.contains(PosixFilePermission.OTHERS_WRITE)) {
            result = result | 0x02;
        }

        if (aPermSet.contains(PosixFilePermission.OTHERS_EXECUTE)) {
            result = result | 0x01;
        }

        return result;
    }

    /**
     * Converts an file permissions mode integer to a PosixFilePermission set.
     *
     * @param aMode An integer permissions mode.
     * @return A PosixFilePermission set
     */
    @SuppressWarnings(PMD.N_PATH_COMPLEXITY)
    public static Set<PosixFilePermission> convertToPermissionsSet(final int aMode) {
        final Set<PosixFilePermission> result = EnumSet.noneOf(PosixFilePermission.class);

        if (isSet(aMode, 0x100)) {
            result.add(PosixFilePermission.OWNER_READ);
        }

        if (isSet(aMode, 0x80)) {
            result.add(PosixFilePermission.OWNER_WRITE);
        }

        if (isSet(aMode, 0x40)) {
            result.add(PosixFilePermission.OWNER_EXECUTE);
        }

        if (isSet(aMode, 0x20)) {
            result.add(PosixFilePermission.GROUP_READ);
        }

        if (isSet(aMode, 0x10)) {
            result.add(PosixFilePermission.GROUP_WRITE);
        }

        if (isSet(aMode, 0x08)) {
            result.add(PosixFilePermission.GROUP_EXECUTE);
        }

        if (isSet(aMode, 0x04)) {
            result.add(PosixFilePermission.OTHERS_READ);
        }

        if (isSet(aMode, 0x02)) {
            result.add(PosixFilePermission.OTHERS_WRITE);
        }

        if (isSet(aMode, 0x01)) {
            result.add(PosixFilePermission.OTHERS_EXECUTE);
        }

        return result;
    }

    /**
     * Copies a file or directory from one place to another without following symbolic links. This copies a file to a
     * file or a directory to a directory. It does not copy a file to a directory.
     *
     * @param aFromFile A file or directory source
     * @param aToFile A file or directory destination
     * @throws IOException If there is an exception copying the files or directories
     */
    public static void copy(final File aFromFile, final File aToFile) throws IOException {
        final Path source = aFromFile.toPath();
        final Path target = aToFile.toPath();
        final boolean srcIsDir = Files.isDirectory(source, LinkOption.NOFOLLOW_LINKS);
        final boolean dstIsDir = Files.isDirectory(target, LinkOption.NOFOLLOW_LINKS);
        final boolean srcIsFile = Files.isRegularFile(source, LinkOption.NOFOLLOW_LINKS);
        final boolean dstIsFile = Files.isRegularFile(target, LinkOption.NOFOLLOW_LINKS);

        if (srcIsDir && dstIsFile || srcIsFile && dstIsDir) {
            throw new IOException(LOGGER.getI18n(MessageCodes.UTIL_037, aFromFile, aToFile));
        }

        if (srcIsDir) {
            final Path normalizedTarget = target.toAbsolutePath().normalize();

            Files.walkFileTree(source, new SimpleFileVisitor<>() {

                @Override
                public FileVisitResult preVisitDirectory(final Path aDir, final BasicFileAttributes aAttrs)
                        throws IOException {
                    if (aDir.toAbsolutePath().normalize().equals(normalizedTarget)) {
                        return FileVisitResult.SKIP_SUBTREE;
                    }

                    Files.createDirectories(target.resolve(source.relativize(aDir)));
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFile(final Path aFile, final BasicFileAttributes aAttrs)
                        throws IOException {
                    if (!aAttrs.isSymbolicLink() && aAttrs.isRegularFile()) {
                        copyFile(aFile.toFile(), target.resolve(source.relativize(aFile)).toFile());
                    }

                    return FileVisitResult.CONTINUE;
                }
            });
        } else if (!Files.isSymbolicLink(source)) {
            copyFile(aFromFile, aToFile);
        }
    }

    /**
     * Deletes a file or directory and all its children without following symbolic links.
     *
     * @param aDir A file or directory to delete
     * @return True if file was successfully deleted; else, false
     */
    public static boolean delete(final File aDir) {
        final Path rootPath = aDir.toPath();

        if (!Files.exists(rootPath, LinkOption.NOFOLLOW_LINKS)) {
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug(MessageCodes.UTIL_013, aDir);
            }

            return false;
        }

        try {
            Files.walkFileTree(rootPath, new SimpleFileVisitor<>() {

                @Override
                public FileVisitResult visitFile(final Path aFile, final BasicFileAttributes aAttrs)
                        throws IOException {
                    Files.delete(aFile);
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult postVisitDirectory(final Path aDirectory, final IOException aException)
                        throws IOException {
                    if (aException != null) {
                        throw aException;
                    }

                    Files.delete(aDirectory);
                    return FileVisitResult.CONTINUE;
                }
            });
        } catch (final IOException details) {
            LOGGER.error(MessageCodes.UTIL_012, aDir);
            return false;
        }

        return !Files.exists(rootPath, LinkOption.NOFOLLOW_LINKS);
    }

    /**
     * Tests that the supplied directory exists and can be used according to the supplied permissions string (e.g.,
     * 'rwx').
     *
     * @param aDirName A name of a directory on the file system
     * @param aPermString A string representing the desired permissions of the directory
     * @return True if the directory is okay to be used; else, false
     */
    public static boolean dirIsUseable(final String aDirName, final String aPermString) {
        final File dir = new File(aDirName);

        if (!dir.exists() && !dir.mkdirs() || !dir.isDirectory()) {
            return false;
        }

        if (aPermString.contains(READ) && !dir.canRead()) {
            return false;
        }

        if (aPermString.contains(WRITE) && !dir.canWrite()) {
            return false;
        }

        if (aPermString.contains(EXECUTE) && !dir.canExecute()) {
            return false;
        }

        return true;
    }

    /**
     * Returns a file extension (as delimited by a period).
     *
     * @param aFileName A file name from which to get the extension
     * @return The extension or an empty string if the file doesn't have an extension
     */
    public static String getExt(final String aFileName) {
        final int index = aFileName.lastIndexOf(DOT);

        if (index != -1) {
            return aFileName.substring(index + 1);
        }

        return EMPTY;
    }

    /**
     * Gets the calculated size of a directory of files.
     *
     * @param aFile A file or directory from which to calculate size
     * @return The calculated size of the supplied directory or file
     */
    public static long getSize(final File aFile) {
        long size = 0;

        if (aFile != null && aFile.exists()) {
            if (aFile.isDirectory()) {
                for (final File file : aFile.listFiles()) {
                    size += getSize(file);
                }
            } else {
                size += aFile.length();
            }
        }

        return size;
    }

    /**
     * Get a hash for a supplied file.
     *
     * @param aFile A file to get a hash for
     * @param aAlgorithm A hash algorithm supported by <code>MessageDigest</code>
     * @return A hash string
     * @throws NoSuchAlgorithmException If the supplied algorithm isn't supported
     * @throws IOException If there is trouble reading the file
     */
    public static String hash(final File aFile, final String aAlgorithm) throws NoSuchAlgorithmException, IOException {
        final MessageDigest md = MessageDigest.getInstance(aAlgorithm);
        final Path filePath = Paths.get(aFile.getAbsolutePath());

        try (InputStream inStream = Files.newInputStream(filePath);
             DigestInputStream mdStream = new DigestInputStream(inStream, md)) {
            mdStream.transferTo(OutputStream.nullOutputStream()); // Drains the stream so we can get the digest
            return HexFormat.of().formatHex(md.digest());
        }
    }

    /**
     * An array of all the files in the supplied directory that match the supplied <code>FilenameFilter</code>.
     *
     * @param aDir A directory from which a file listing should be returned
     * @param aFilter A file name filter which returned files should match
     * @return An array of matching files
     * @throws FileNotFoundException If the supplied directory doesn't exist
     */
    public static File[] listFiles(final File aDir, final FilenameFilter aFilter) throws FileNotFoundException {
        return listFiles(aDir, aFilter, false, (String[]) null);
    }

    /**
     * An array of all the files in the supplied directory that match the supplied <code>FilenameFilter</code>.
     *
     * @param aDir A directory from which a file listing should be returned
     * @param aFilter A file name filter which returned files should match
     * @param aDeepListing Whether we should descend through subdirectories
     * @return An array of matching files
     * @throws FileNotFoundException If the supplied directory doesn't exist
     */
    public static File[] listFiles(final File aDir, final FilenameFilter aFilter, final boolean aDeepListing)
    throws FileNotFoundException {
        return listFiles(aDir, aFilter, aDeepListing, (String[]) null);
    }

    /**
     * An array of all the files in the supplied directory that match the supplied <code>FilenameFilter</code>.
     * Directories that match the supplied ignore list will not be included in the result.
     *
     * @param aDir A directory from which a file listing should be returned
     * @param aFilter A file name filter which returned files should match
     * @param aDeepListing Whether we should descend through subdirectories
     * @param aIgnoreList Directory names that should be ignored in the list.
     * @return An array of matching files
     * @throws FileNotFoundException If the supplied directory doesn't exist
     */
    @SuppressWarnings({PMD.CYCLOMATIC_COMPLEXITY})
    public static File[] listFiles(final File aDir, final FilenameFilter aFilter, final boolean aDeepListing,
      final String... aIgnoreList) throws FileNotFoundException {
        if (!aDir.exists()) {
            throw new FileNotFoundException(aDir.getAbsolutePath());
        }

        if (aDir.isFile()) {
            return aFilter.accept(aDir.getParentFile(), aDir.getName()) ? new File[]{aDir} : new File[0];
        }

        if (!aDeepListing) {
            return aDir.listFiles(aFilter);
        }

        final File[] dirFiles = aDir.listFiles();

        if (dirFiles == null) {
            return new File[0];
        }

        final List<File> fileList = new ArrayList<>();
        final String[] ignoreList = aIgnoreList == null ? new String[0] : aIgnoreList.clone();

        Arrays.sort(ignoreList);

        for (final File file : dirFiles) {
            final String fileName = file.getName();

            if (aFilter.accept(aDir, fileName)) {
                LOGGER.debug(MessageCodes.UTIL_010, file);
                fileList.add(file);
            }

            if (file.isDirectory() && Arrays.binarySearch(ignoreList, fileName) < 0) {
                LOGGER.debug(MessageCodes.UTIL_011, file);
                fileList.addAll(Arrays.asList(listFiles(file, aFilter, aDeepListing, ignoreList)));
            }
        }

        return fileList.toArray(new File[0]);
    }

    /**
     * Returns a human-readable size from a large number of bytes.
     *
     * @param aByteCount A large number of bytes
     * @return A human-readable size
     */
    public static String sizeFromBytes(final long aByteCount) {
        return sizeFromBytes(aByteCount, false);
    }

    /**
     * Returns a human-readable size from a large number of bytes. You can specify that the human readable size use an
     * abbreviated label (e.g., GB or MB).
     *
     * @param aByteCount A large number of bytes
     * @param aAbbreviatedLabel Whether the label should be abbreviated
     * @return A human-readable size
     */
    public static String sizeFromBytes(final long aByteCount, final boolean aAbbreviatedLabel) {
        long count;

        if ((count = aByteCount / 1_073_741_824) > 0) {
            return count + (aAbbreviatedLabel ? " GB" : " gigabytes");
        }

        if ((count = aByteCount / 1_048_576) > 0) {
            return count + (aAbbreviatedLabel ? " MB" : " megabytes");
        }

        if ((count = aByteCount / 1024) > 0) {
            return count + (aAbbreviatedLabel ? " KB" : " kilobytes");
        }

        return count + (aAbbreviatedLabel ? " B" : " bytes");
    }

    /**
     * Return a file name without the dot extension.
     *
     * @param aFile The file name
     * @return The file name without the extension
     */
    public static String stripExt(final File aFile) {
        return stripExt(aFile.getName());
    }

    /**
     * Return a file name without the dot extension.
     *
     * @param aFileName The file name from which we want to strip the extension
     * @return The file name without the extension
     */
    public static String stripExt(final String aFileName) {
        final int index = aFileName.lastIndexOf(DOT);

        if (index != -1) {
            return aFileName.substring(0, index);
        }

        return aFileName;
    }

    /**
     * Returns a Java <code>File</code> for the supplied file-based URL. Percent-encoded characters in the URL's path
     * (e.g., <code>%20</code>) are decoded; a <code>+</code> is kept as is. A host of <code>localhost</code> is the
     * same as no host. Another host is kept as the start of the path, as in a UNC path:
     * <code>file://server/share/file</code> becomes <code>\\server\share\file</code> on Windows, and
     * <code>/server/share/file</code> on platforms without UNC paths. A URL that can't be converted to a platform path
     * (e.g., a relative <code>file:</code> URL) has its <code>file:</code> prefix removed and the remainder decoded.
     *
     * @param aURL A URL that has a file protocol
     * @return A Java <code>File</code> for the supplied URL
     * @throws MalformedURLException If the supplied URL doesn't have a file protocol
     */
    public static File toFile(final URL aURL) throws MalformedURLException {
        if (FILE_TYPE.equals(aURL.getProtocol())) {
            final String url;

            if (LOCALHOST.equalsIgnoreCase(aURL.getHost())) { // The same as no host; on its own, the root directory
                url = FILE_PREFIX + (aURL.getPath().isEmpty() ? SLASH : aURL.getPath());
            } else {
                url = aURL.toString();
            }

            try {
                return Paths.get(new URI(url)).toFile();
            } catch (final URISyntaxException | IllegalArgumentException details) {
                // A relative URL, unencoded characters, or a host on a platform without UNC paths
                return new File(URLUtils.decode(url.substring(FILE_PREFIX.length()).replace(PLUS, ENCODED_PLUS)));
            }
        }

        throw new MalformedURLException(LOGGER.getI18n(MessageCodes.UTIL_036, aURL));
    }

    /**
     * Returns a Map representation of the supplied directory's structure. The map contains the file name as the key and
     * its path as the value. If a file with a name occurs more than once, multiple path values are returned for that
     * file name key. The map that is returned is unmodifiable.
     *
     * @param aFilePath The directory of which you'd like a file listing
     * @return An unmodifiable map representing the files in the file structure
     * @throws FileNotFoundException If the directory for the supplied file path does not exist
     */
    public static Map<String, List<String>> toHashMap(final String aFilePath) throws FileNotFoundException {
        return toHashMap(aFilePath, null, (String[]) null);
    }

    /**
     * Returns a Map representation of the supplied directory's structure. The map contains the file name as the key and
     * its path as the value. If a file with a name occurs more than once, multiple path values are returned for that
     * file name key. The map that is returned is unmodifiable.
     *
     * @param aFilePath The directory of which you'd like a file listing
     * @param aPattern A regular expression pattern which the files must match to be returned
     * @return An unmodifiable map representing the files in the file structure
     * @throws FileNotFoundException If the directory for the supplied file path does not exist
     */
    public static Map<String, List<String>> toHashMap(final String aFilePath, final String aPattern)
    throws FileNotFoundException {
        return toHashMap(aFilePath, aPattern, (String[]) null);
    }

    /**
     * Returns a Map representation of the supplied directory's structure. The map contains the file name as the key and
     * its path as the value. If a file with a name occurs more than once, multiple path values are returned for that
     * file name key. The map that is returned is unmodifiable.
     *
     * @param aFilePath The directory of which you'd like a file listing
     * @param aPattern A regular expression pattern which the files must match to be returned
     * @param aIgnoreList A list of directories into which we shouldn't descend
     * @return An unmodifiable map representing the files in the file structure
     * @throws FileNotFoundException If the directory for the supplied file path does not exist
     * @throws I18nRuntimeException If a duplicate file path name is discovered
     */
    public static Map<String, List<String>> toHashMap(final String aFilePath, final String aPattern,
      final String... aIgnoreList) throws FileNotFoundException {
        final String filePattern = aPattern != null ? aPattern : WILDCARD;
        final RegexFileFilter filter = new RegexFileFilter(filePattern);
        final Map<String, List<String>> fileMap = new HashMap<>();
        final File source = new File(aFilePath);

        for (final File file : listFiles(source, filter, true, aIgnoreList)) {
            final String fileName = file.getName();
            final String filePath = file.getAbsolutePath();

            if (fileMap.containsKey(fileName)) {
                final List<String> paths = fileMap.get(fileName);

                if (paths.contains(filePath)) {
                    throw new I18nRuntimeException(MessageCodes.BUNDLE, MessageCodes.UTIL_034);
                }

                paths.add(filePath);
            } else {
                final List<String> pathList = new ArrayList<>();

                pathList.add(filePath);
                fileMap.put(fileName, pathList);
            }
        }

        return Collections.unmodifiableMap(fileMap);
    }

    /**
     * Copies a non-directory file from one location to another.
     *
     * @param aSourceFile A file to copy
     * @param aDestFile A destination location for the copied file
     * @return True if the copy was successful; else, false
     * @throws IOException If there is a problem copying the file
     */
    @SuppressWarnings({PMD.N_PATH_COMPLEXITY, PMD.AVOID_FILE_STREAM})
    private static boolean copyFile(final File aSourceFile, final File aDestFile) throws IOException {
        boolean success = true;

        // destructive copy
        if (aDestFile.exists() && !aDestFile.delete()) {
            success = false;
        }

        if (success && !aDestFile.createNewFile()) {
            LOGGER.warn(MessageCodes.UTIL_014, aDestFile.getAbsolutePath());
            success = false;
        }

        if (success) {
            try (FileOutputStream outputStream = new FileOutputStream(aDestFile);
                 FileInputStream inputStream = new FileInputStream(aSourceFile);
                 FileChannel source = inputStream.getChannel()) {
                outputStream.getChannel().transferFrom(source, 0, source.size());
            }
        }

        if (success && aDestFile.exists() && aSourceFile.canRead()) {
            success = aDestFile.setReadable(true, true);
        }

        if (success && aDestFile.exists() && aSourceFile.canWrite()) {
            success = aDestFile.setWritable(true, true);
        }

        if (success && aDestFile.exists() && aSourceFile.canExecute()) {
            success = aDestFile.setExecutable(true, true);
        }

        if (!success && !aDestFile.delete() && LOGGER.isWarnEnabled()) {
            LOGGER.warn(MessageCodes.UTIL_015, aDestFile);
        }

        return success;
    }

    /**
     * Tests whether the test bit is set in the mode.
     *
     * @param aMode A file mode
     * @param aTestbit A test bit
     * @return True if testbit is set; else, false
     */
    private static boolean isSet(final int aMode, final int aTestbit) {
        return (aMode & aTestbit) == aTestbit;
    }

}
