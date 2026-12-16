
package info.freelibrary.util;

import static info.freelibrary.util.Constants.EMPTY;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.File;
import java.io.FilenameFilter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * A test of <code>RegexFileFilter</code>.
 */
public class RegexFileFilterTest {

    /** The logger for the tests. */
    private static final Logger LOGGER = LoggerFactory.getLogger(RegexFileFilterTest.class, MessageCodes.BUNDLE);

    /** A test string. */
    private static final String TOTES = "totes";

    /** A constant for carrot. */
    private static final String CARROT = "^";

    /** A constant for a dollar sign. */
    private static final String DOLLAR_SIGN = "$";

    /** A temporary directory, created by JUnit for each test and deleted afterwards. */
    @TempDir
    private File myTmpDir;

    /**
     * Tests RegexFileFilter constructor.
     */
    @Test
    public void testConstructor() {
        try {
            final File tmpFile = File.createTempFile(TOTES, EMPTY, myTmpDir);
            final FilenameFilter filter = new RegexFileFilter(CARROT + tmpFile.getName() + DOLLAR_SIGN);

            if (!filter.accept(tmpFile.getParentFile(), tmpFile.getName())) {
                fail(LOGGER.getMessage(MessageCodes.UTIL_047, tmpFile));
            }
        } catch (final Exception details) {
            fail(details.getMessage());
        }
    }

    /**
     * Tests RegexFileFilter constructor with case insensitive option.
     */
    @Test
    public void testCaseInsensitiveConstructor() {
        try {
            final File file = File.createTempFile(TOTES, EMPTY, myTmpDir);
            final String pattern = CARROT + file.getName().toUpperCase() + DOLLAR_SIGN;
            final FilenameFilter filter = new RegexFileFilter(pattern, true);

            if (!filter.accept(file.getParentFile(), file.getName())) {
                fail("Failed to match supplied file name");
            }
        } catch (final Exception details) {
            fail(details.getMessage());
        }
    }

}
