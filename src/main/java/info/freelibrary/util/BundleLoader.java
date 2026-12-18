
package info.freelibrary.util;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

import info.freelibrary.util.warnings.PMD;

/**
 * Loads the library's XML and properties resource bundles.
 *
 * <p>
 * This is used instead of {@link ResourceBundle#getBundle(String, Locale, ResourceBundle.Control)}, which throws an
 * {@link UnsupportedOperationException} when it's called from a named module, as this library is when it's on the
 * module path. The bundles are read with a {@link ClassLoader}, which can see a bundle that sits outside a package in
 * any module (e.g., {@code my-library_messages.xml} at the top of a jar), because those resources aren't encapsulated.
 * </p>
 *
 * <p>
 * Lookups follow {@link ResourceBundle#getBundle(String, Locale)}: the candidate locales are tried from most to least
 * specific, then the default locale's, and each bundle that's found has the next less specific one as its parent. For
 * each locale, an XML bundle is preferred to a properties bundle.
 * </p>
 *
 * <p>
 * A bundle inside a package of a named module is only visible if that module opens the package. Supporting closed
 * packages would mean looking bundles up on behalf of the caller's {@link Module}, with a
 * {@link java.util.spi.ResourceBundleProvider}; that hasn't been needed so far.
 * </p>
 */
final class BundleLoader {

    /** The XML bundle format. */
    static final String XML = "xml";

    /** The properties bundle format. */
    static final String PROPERTIES = "properties";

    /** The formats that can be read, in the order they're tried. */
    static final List<String> FORMATS = List.of(XML, PROPERTIES);

    /** A control used only for its candidate locales and bundle and resource naming. */
    private static final ResourceBundle.Control CONTROL =
            ResourceBundle.Control.getControl(ResourceBundle.Control.FORMAT_DEFAULT);

    /** Bundles, or their absence, by class loader, then by bundle name and locale. */
    private static final Map<ClassLoader, Map<String, Optional<ResourceBundle>>> CACHE =
            Collections.synchronizedMap(new WeakHashMap<>());

    /**
     * Creates a new bundle loader.
     */
    private BundleLoader() {
        // This is intentionally empty
    }

    /**
     * Gets the resource bundle with the supplied base name and locale.
     *
     * @param aBaseName A bundle's base name
     * @param aLocale A locale
     * @return The resource bundle
     * @throws MissingResourceException If no bundle with the supplied base name can be found
     * @throws NullPointerException If the supplied base name or locale is null
     */
    static AbstractResourceBundle getBundle(final String aBaseName, final Locale aLocale) {
        Objects.requireNonNull(aBaseName);
        Objects.requireNonNull(aLocale);

        final String key = aBaseName + '_' + aLocale;

        for (final ClassLoader loader : getClassLoaders()) {
            final Optional<ResourceBundle> bundle = CACHE.computeIfAbsent(loader, cache -> new ConcurrentHashMap<>())
                    .computeIfAbsent(key, cacheKey -> Optional.ofNullable(load(aBaseName, aLocale, loader)));

            if (bundle.isPresent()) {
                return (AbstractResourceBundle) bundle.get();
            }
        }

        throw missing(aBaseName, aLocale);
    }

    /**
     * Reads a resource bundle in the supplied format from the supplied stream.
     *
     * @param aInStream A bundle's contents
     * @param aFormat A bundle format: {@link #XML} or {@link #PROPERTIES}
     * @return A resource bundle
     * @throws IOException If the bundle can't be read
     */
    static AbstractResourceBundle newBundle(final InputStream aInStream, final String aFormat) throws IOException {
        try (BufferedInputStream bufferedInStream = new BufferedInputStream(aInStream)) {
            if (XML.equalsIgnoreCase(aFormat)) {
                return new XMLResourceBundle(bufferedInStream);
            }

            return new PropertiesResourceBundle(bufferedInStream); // The default is a properties file
        }
    }

    /**
     * Loads a bundle and its parents from the supplied class loader.
     *
     * @param aBaseName A bundle's base name
     * @param aLocale A locale
     * @param aLoader A class loader
     * @return The most specific bundle that was found, or null if none was
     * @throws MissingResourceException If a bundle that was found couldn't be read
     */
    private static ResourceBundle load(final String aBaseName, final Locale aLocale, final ClassLoader aLoader) {
        try {
            final ResourceBundle root = read(aBaseName, Locale.ROOT, aLoader);
            final Locale fallback = Locale.getDefault();
            ResourceBundle bundle = link(aBaseName, aLocale, aLoader, root);

            // Like ResourceBundle.getBundle(), use the default locale's bundles before falling back to the root one
            if (bundle == null && !aLocale.equals(fallback)) {
                bundle = link(aBaseName, fallback, aLoader, root);
            }

            return bundle == null ? root : bundle;
        } catch (final IOException details) {
            final MissingResourceException exception = missing(aBaseName, aLocale);

            exception.initCause(details);
            throw exception;
        }
    }

    /**
     * Reads the bundles for the supplied locale's non-root candidate locales, linking each to its parent.
     *
     * @param aBaseName A bundle's base name
     * @param aLocale A locale
     * @param aLoader A class loader
     * @param aRoot The root bundle, or null if there isn't one
     * @return The most specific bundle that was found, or null if none was
     * @throws IOException If a bundle that was found couldn't be read
     */
    private static ResourceBundle link(final String aBaseName, final Locale aLocale, final ClassLoader aLoader,
            final ResourceBundle aRoot) throws IOException {
        final List<Locale> candidates = CONTROL.getCandidateLocales(aBaseName, aLocale);
        ResourceBundle parent = aRoot;
        ResourceBundle found = null;

        for (int index = candidates.size() - 1; index >= 0; index--) {
            final Locale candidate = candidates.get(index);

            if (!Locale.ROOT.equals(candidate)) {
                final AbstractResourceBundle bundle = read(aBaseName, candidate, aLoader);

                if (bundle != null) {
                    bundle.setParentBundle(parent);
                    parent = bundle;
                    found = bundle;
                }
            }
        }

        return found;
    }

    /**
     * Reads the bundle for one locale, trying each format in turn.
     *
     * @param aBaseName A bundle's base name
     * @param aLocale A locale
     * @param aLoader A class loader
     * @return The bundle, or null if the class loader doesn't have one
     * @throws IOException If a bundle that was found couldn't be read
     */
    private static AbstractResourceBundle read(final String aBaseName, final Locale aLocale,
            final ClassLoader aLoader) throws IOException {
        final String bundleName = CONTROL.toBundleName(aBaseName, aLocale);

        for (final String format : FORMATS) {
            try (InputStream inStream = aLoader.getResourceAsStream(CONTROL.toResourceName(bundleName, format))) {
                if (inStream != null) {
                    return newBundle(inStream, format);
                }
            }
        }

        return null;
    }

    /**
     * Gets the class loaders to search: the thread's context class loader, then this library's.
     *
     * @return The class loaders to search
     */
    @SuppressWarnings(PMD.USE_PROPER_CLASS_LOADER) // The context class loader is tried first; this is a fallback
    private static List<ClassLoader> getClassLoaders() {
        final List<ClassLoader> loaders = new ArrayList<>(2);
        final ClassLoader contextLoader = Thread.currentThread().getContextClassLoader();
        final ClassLoader libraryLoader = BundleLoader.class.getClassLoader();

        if (contextLoader != null) {
            loaders.add(contextLoader);
        }

        if (libraryLoader != null && !libraryLoader.equals(contextLoader)) {
            loaders.add(libraryLoader);
        }

        return loaders;
    }

    /**
     * Creates the exception for a bundle that can't be found, worded like the one from {@link ResourceBundle}.
     *
     * @param aBaseName A bundle's base name
     * @param aLocale A locale
     * @return The exception
     */
    private static MissingResourceException missing(final String aBaseName, final Locale aLocale) {
        return new MissingResourceException("Can't find bundle for base name " + aBaseName + ", locale " + aLocale,
                aBaseName + '_' + aLocale, "");
    }
}
