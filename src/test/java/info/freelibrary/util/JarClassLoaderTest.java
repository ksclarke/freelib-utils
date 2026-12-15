package info.freelibrary.util;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Tests for JarClassLoader.
 */
public class JarClassLoaderTest {

    /**
     * Tests JarClassLoader constructor.
     */
    @Test
    public void testJarClassLoaderString() {
        try {
            new JarClassLoader(I18nRuntimeException.class.getCanonicalName()).close();
        } catch (final Exception details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests JarClassLoader constructor.
     */
    @Test
    public void testJarClassLoaderURLArrayString() {
        try {
            new JarClassLoader(JarUtils.getJarURLs(), I18nRuntimeException.class.getCanonicalName()).close();
        } catch (final Exception details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests JarClassLoader constructor.
     */
    @Test
    public void testJarClassLoaderListOfURLString() {
        try {
            new JarClassLoader(Arrays.asList(JarUtils.getJarURLs()),
              I18nRuntimeException.class.getCanonicalName()).close();
        } catch (final Exception details) {
            Assertions.fail(details.getMessage());
        }
    }

    /**
     * Tests concurrent class loading and parent-first delegation in {@link JarClassLoader}.
     *
     * @throws Exception If loading classes fails
     */
    @Test
    public void testConcurrentLoadClassAndParentDelegation() throws Exception {
        final ExecutorService pool = Executors.newFixedThreadPool(4);

        try (JarClassLoader loader = new JarClassLoader(new URL[0], I18nRuntimeException.class.getCanonicalName())) {
            final List<Callable<Class<?>>> tasks = new ArrayList<>();

            for (int index = 0; index < 16; index++) {
                tasks.add(() -> loader.loadClass(String.class.getName()));
            }

            for (final Future<Class<?>> future : pool.invokeAll(tasks)) {
                Assertions.assertSame(String.class, future.get());
            }
        } finally {
            pool.shutdownNow();
        }
    }

}
