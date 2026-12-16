
package info.freelibrary.util;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.List;
import java.util.Objects;

/**
 * A parallel-capable {@link URLClassLoader} for Jar files using standard parent-first delegation.
 */
public final class JarClassLoader extends URLClassLoader {

    /**
     * The logger used by the JarClassLoader.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(JarClassLoader.class, MessageCodes.BUNDLE);

    static {
        registerAsParallelCapable();
    }

    /**
     * Constructor for a {@link ClassLoader} for Jar files.
     *
     * @param aListOfURLs A {@link List} of URLs to search
     * @param aMainClassName A main class name to locate
     * @throws IOException If there is trouble reading the main class
     * @throws IllegalAccessException If there is a problem accessing the main class
     * @throws InstantiationException If there is trouble instantiating the main class
     * @throws ClassNotFoundException If the main class cannot be found
     * @throws InvocationTargetException If the main class' constructor cannot be invoked
     * @throws NoSuchMethodException If the class does not have the declared constructor
     */
    public JarClassLoader(final List<URL> aListOfURLs, final String aMainClassName)
            throws IOException, IllegalAccessException, InstantiationException, NoSuchMethodException,
            InvocationTargetException, ClassNotFoundException {
        super(Objects.requireNonNull(aListOfURLs).toArray(new URL[0]));

        instantiateMainClass(aMainClassName);
    }

    /**
     * Constructor for a Jar ClassLoader.
     *
     * @param aMainClassName A main class name to locate
     * @throws IOException If there is trouble reading the main class
     * @throws InstantiationException If there is a problem instantiating the main class
     * @throws IllegalAccessException If there is trouble accessing the main class
     * @throws ClassNotFoundException If the main class cannot be found
     * @throws InvocationTargetException If the main class' constructor cannot be invoked
     * @throws NoSuchMethodException If the class does not have the declared constructor
     */
    public JarClassLoader(final String aMainClassName) throws IOException, IllegalAccessException,
            InstantiationException, NoSuchMethodException, InvocationTargetException, ClassNotFoundException {
        super(JarUtils.getJarURLs());

        LOGGER.debug(MessageCodes.UTIL_001, aMainClassName);
        instantiateMainClass(aMainClassName);
    }

    /**
     * Constructor for a {@link ClassLoader} for Jar files.
     *
     * @param aURLs An array of URLs to search
     * @param aMainClassName A main class name to locate
     * @throws IOException If there is trouble reading the main class
     * @throws IllegalAccessException If there is a problem accessing the main class
     * @throws InstantiationException If there is trouble instantiating the main class
     * @throws ClassNotFoundException If the main class cannot be found
     * @throws InvocationTargetException If the main class' constructor cannot be invoked
     * @throws NoSuchMethodException If the class does not have the declared constructor
     */
    public JarClassLoader(final URL[] aURLs, final String aMainClassName) throws IOException, IllegalAccessException,
            InstantiationException, NoSuchMethodException, InvocationTargetException, ClassNotFoundException {
        super(Objects.requireNonNull(aURLs));

        instantiateMainClass(aMainClassName);
    }

    /**
     * Loads the {@link Class} for the supplied class name using parent-first delegation.
     *
     * @param aName A class name
     * @return The loaded class
     * @throws ClassNotFoundException If the class for the supplied name can't be found
     */
    @Override
    public Class<?> loadClass(final String aName) throws ClassNotFoundException {
        return loadClass(aName, false);
    }

    @Override
    protected Class<?> loadClass(final String aName, final boolean aResolve) throws ClassNotFoundException {
        synchronized (getClassLoadingLock(aName)) {
            Class<?> loadedClass = findLoadedClass(aName);

            if (loadedClass == null) {
                loadedClass = super.loadClass(aName, false);
            }

            if (aResolve) {
                resolveClass(loadedClass);
            }

            return loadedClass;
        }
    }

    /**
     * Loads and instantiates the main class, closing this class loader if instantiation fails.
     *
     * @param aMainClassName The main class name to load and instantiate
     * @throws IllegalAccessException If there is a problem accessing the main class
     * @throws InstantiationException If there is trouble instantiating the main class
     * @throws NoSuchMethodException If the class does not have a no-arg constructor
     * @throws InvocationTargetException If the main class' constructor throws an exception
     * @throws ClassNotFoundException If the main class cannot be found
     */
    private void instantiateMainClass(final String aMainClassName) throws IllegalAccessException,
            InstantiationException, NoSuchMethodException, InvocationTargetException, ClassNotFoundException {
        boolean succeeded = false;

        try {
            Objects.requireNonNull(aMainClassName);
            loadClass(aMainClassName, false).getDeclaredConstructor().newInstance();
            succeeded = true;
        } finally {
            if (!succeeded) {
                try {
                    close();
                } catch (final IOException details) {
                    LOGGER.debug(details.getMessage() != null ? details.getMessage() : details.toString(), details);
                }
            }
        }
    }

}
