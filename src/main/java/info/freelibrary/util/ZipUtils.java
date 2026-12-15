
package info.freelibrary.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * A utility class for working with Zip files.
 */
public final class ZipUtils {

    /**
     * The forward slash separator required by the ZIP specification.
     */
    private static final String ZIP_SEPARATOR = "/";

    /**
     * The logger used by ZipUtils.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(ZipUtils.class, MessageCodes.BUNDLE);

    /**
     * A wildcard for file extensions.
     */
    private static final String WILDCARD = ".*";

    /**
     * Creates a new zip utilities class.
     */
    private ZipUtils() {
    }

    /**
     * Recursively zip a file system directory.
     *
     * @param aFileSystemDir A directory to be recursively zipped up
     * @param aOutputZipFile An output Zip file
     * @throws FileNotFoundException If a file expected to be there is not found
     * @throws IOException If there is trouble writing to a Zip file
     */
    public static void zip(final File aFileSystemDir, final File aOutputZipFile)
            throws FileNotFoundException, IOException {
        zip(aFileSystemDir, aOutputZipFile, new RegexFileFilter(WILDCARD));
    }

    /**
     * Recursively zip up a file system directory.
     *
     * @param aFileSystemDir A directory to be recursively zipped up
     * @param aOutputZipFile An output Zip file
     * @param aIncludesFileList A varargs of additional files to include in the zipped directory
     * @throws FileNotFoundException If a file expected to be there is not found
     * @throws IOException If there is trouble writing to the Zip file
     */
    public static void zip(final File aFileSystemDir, final File aOutputZipFile, final File... aIncludesFileList)
            throws FileNotFoundException, IOException {
        zip(aFileSystemDir, aOutputZipFile, new RegexFileFilter(WILDCARD), aIncludesFileList);
    }

    /**
     * Recursively zip up a file system directory.
     *
     * @param aFileSystemDir A directory to be recursively zipped up
     * @param aOutputZipFile An output Zip file
     * @param aIncludesFilter A file name filter indicating which files to include
     * @param aIncludesFileList A varargs of additional files to include in the zipped directory
     * @throws FileNotFoundException If a file expected to be there is not found
     * @throws IOException If there is trouble writing to the Zip file
     */
    public static void zip(final File aFileSystemDir, final File aOutputZipFile, final FilenameFilter aIncludesFilter,
            final File... aIncludesFileList) throws FileNotFoundException, IOException {
        final Path sourcePath = aFileSystemDir.toPath().toAbsolutePath().normalize();
        final Path outputZipPath = aOutputZipFile.toPath().toAbsolutePath().normalize();
        final String rootName = sourcePath.getFileName().toString();

        try (ZipOutputStream zipFileStream = new ZipOutputStream(Files.newOutputStream(outputZipPath))) {
            dirToZip(sourcePath, outputZipPath, rootName, aIncludesFilter, zipFileStream);

            // Supplied additional files are written into the root folder of the package
            for (final File file : aIncludesFileList) {
                try (InputStream inFileStream = Files.newInputStream(file.toPath())) {
                    final String path = rootName + ZIP_SEPARATOR + file.getName();

                    zipFileStream.putNextEntry(new ZipEntry(path));
                    IOUtils.copyStream(inFileStream, zipFileStream);
                    zipFileStream.closeEntry();
                }
            }
        }
    }

    /**
     * Zips up a directory without following symbolic links.
     *
     * @param aSourcePath A source directory path
     * @param aOutputZipPath The output zip path to skip if located inside the source directory
     * @param aRootName The root entry name in the zip archive
     * @param aFilter A filter to determine which files should be included
     * @param aZipStream An output stream for the zipped directory
     * @throws IOException If there is trouble zipping up the directory
     */
    private static void dirToZip(final Path aSourcePath, final Path aOutputZipPath, final String aRootName,
            final FilenameFilter aFilter, final ZipOutputStream aZipStream) throws IOException {
        Files.walkFileTree(aSourcePath, new SimpleFileVisitor<>() {

            @Override
            public FileVisitResult preVisitDirectory(final Path aDir, final BasicFileAttributes aAttrs) {
                if (!aDir.equals(aSourcePath)) {
                    LOGGER.debug(MessageCodes.UTIL_027, aDir);
                }

                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(final Path aFile, final BasicFileAttributes aAttrs) throws IOException {
                if (aAttrs.isSymbolicLink() || !aAttrs.isRegularFile()) {
                    return FileVisitResult.CONTINUE;
                }

                if (aFile.toAbsolutePath().normalize().equals(aOutputZipPath)) {
                    return FileVisitResult.CONTINUE;
                }

                final Path parent = aFile.getParent();
                final File parentDir = parent != null ? parent.toFile() : null;

                if (aFilter.accept(parentDir, aFile.getFileName().toString())) {
                    final String relativePath = toZipEntryPath(aSourcePath.relativize(aFile));

                    try (InputStream inFileStream = Files.newInputStream(aFile)) {
                        aZipStream.putNextEntry(new ZipEntry(aRootName + ZIP_SEPARATOR + relativePath));
                        IOUtils.copyStream(inFileStream, aZipStream);
                        aZipStream.closeEntry();
                    }
                }

                return FileVisitResult.CONTINUE;
            }
        });
    }

    /**
     * Converts a relative {@link Path} to a ZIP-compliant forward-slash entry path.
     *
     * @param aRelativePath A relative file path
     * @return A forward-slash delimited path string
     */
    private static String toZipEntryPath(final Path aRelativePath) {
        final StringBuilder builder = new StringBuilder();

        for (final Path segment : aRelativePath) {
            if (builder.length() > 0) {
                builder.append(ZIP_SEPARATOR);
            }

            builder.append(segment.toString());
        }

        return builder.toString();
    }
}
