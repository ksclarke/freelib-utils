
package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Tests that the library's resource bundles work when it's used from the module path, where it's a named module.
 *
 * <p>
 * This compiles a small module that requires the packaged library, then runs it in a new JVM with only the module
 * path. That module looks up messages in the library's own bundle and in an XML bundle of its own.
 * </p>
 */
public class ModulePathIT {

    /** The system property with the path to the packaged library. */
    private static final String JAR_PROPERTY = "freelib.utils.jar";

    /** The java and javac option for the module path. */
    private static final String MODULE_PATH = "--module-path";

    /** The test module's name. */
    private static final String MODULE = "demo";

    /** The test module's declaration. */
    private static final String MODULE_INFO = """
            module demo {
                // Not org.slf4j: the library has to bring it in itself, or its logging fails at runtime
                requires info.freelibrary.util;
            }
            """;

    /** The test module's main class. */
    private static final String MAIN = """
            package demo;

            import java.util.Locale;

            import info.freelibrary.util.I18nException;
            import info.freelibrary.util.LoggerFactory;

            public class Main {
                public static void main(final String[] aArgs) {
                    System.out.println("library: " + LoggerFactory.getLogger(Main.class, "freelib-utils_messages")
                            .getMessage("UTIL-036", "x"));
                    System.out.println("module: " + LoggerFactory.getLogger(Main.class, "demo_messages")
                            .getMessage("DEMO-001"));
                    System.out.println("exception: "
                            + new I18nException(Locale.FRENCH, "demo_messages", "DEMO-001").getMessage());
                }
            }
            """;

    /** An XML bundle template, with a placeholder for the message. */
    private static final String BUNDLE = """
            <?xml version="1.0" encoding="UTF-8"?>
            <!DOCTYPE properties SYSTEM "http://java.sun.com/dtd/properties.dtd">
            <properties>
              <entry key="DEMO-001">%s</entry>
            </properties>
            """;

    /**
     * Tests the library's bundle lookups from a named module.
     *
     * @param aTempDir A temporary directory for the test module
     * @throws IOException If the test module can't be written or its output can't be read
     * @throws InterruptedException If the test is interrupted while waiting for the test module
     * @throws URISyntaxException If the location of the SLF4J jar can't be read
     */
    @Test
    public void testBundlesOnModulePath(@TempDir final Path aTempDir)
            throws IOException, InterruptedException, URISyntaxException {
        final String jar = System.getProperty(JAR_PROPERTY);

        assertNotNull(jar, JAR_PROPERTY + " should be set to the packaged library's path");

        final Path slf4j = Path.of(org.slf4j.Logger.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        final Path classes = compile(aTempDir, String.join(File.pathSeparator, jar, slf4j.toString()));
        // A fixed locale, so the default locale doesn't change which bundle is used
        final Process process = new ProcessBuilder(javaCommand(), "-Duser.language=en", "-Duser.country=US",
                MODULE_PATH,
                String.join(File.pathSeparator, jar, slf4j.toString(), classes.toString()), "-m",
                MODULE + "/demo.Main").redirectErrorStream(true).start();

        assertTrue(process.waitFor(1, TimeUnit.MINUTES), "The test module didn't finish");

        final String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

        assertEquals(0, process.exitValue(), output);
        assertTrue(output.contains("library: Not a file URL: x"), output);
        assertTrue(output.contains("module: Hello"), output);
        assertTrue(output.contains("exception: Bonjour"), output);
    }

    /**
     * Writes and compiles the test module, with its bundles.
     *
     * @param aTempDir A temporary directory
     * @param aModulePath The module path to compile against
     * @return The directory with the compiled module
     * @throws IOException If the module can't be written or compiled
     * @throws InterruptedException If the test is interrupted while waiting for javac
     */
    private static Path compile(final Path aTempDir, final String aModulePath)
            throws IOException, InterruptedException {
        final Path sources = Files.createDirectories(aTempDir.resolve("src").resolve(MODULE));
        final Path classes = Files.createDirectories(aTempDir.resolve("classes"));
        final Path moduleInfo = Files.writeString(sources.resolve("module-info.java"), MODULE_INFO);
        final Path main = Files.writeString(Files.createDirectories(sources.resolve(MODULE)).resolve("Main.java"),
                MAIN);
        // javac runs in its own process: this test is part of the library's module, which doesn't read java.compiler
        final Process javac = new ProcessBuilder(jdkCommand("javac"), "-d", classes.toString(), MODULE_PATH,
                aModulePath, moduleInfo.toString(), main.toString()).redirectErrorStream(true).start();
        final String output = new String(javac.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

        assertTrue(javac.waitFor(1, TimeUnit.MINUTES), "javac didn't finish");
        assertEquals(0, javac.exitValue(), "The test module didn't compile: " + output);

        // The bundles sit outside any package, like the library's own
        Files.writeString(classes.resolve("demo_messages.xml"), BUNDLE.formatted("Hello"));
        Files.writeString(classes.resolve("demo_messages_fr.xml"), BUNDLE.formatted("Bonjour"));

        return classes;
    }

    /**
     * Gets the command that started this JVM, to start the test module with the same Java.
     *
     * @return The path to the java command
     */
    private static String javaCommand() {
        return ProcessHandle.current().info().command().orElse(jdkCommand("java"));
    }

    /**
     * Gets a command from the JDK that's running this test.
     *
     * @param aName The command's name, like java or javac
     * @return The path to the command
     */
    private static String jdkCommand(final String aName) {
        return String.join(File.separator, System.getProperty("java.home"), "bin", aName);
    }
}
