package info.freelibrary.util;

import org.slf4j.ILoggerFactory;

import java.util.Objects;
import java.util.ResourceBundle;

/**
 * A facade for SLF4J's {@link org.slf4j.LoggerFactory}.
 *
 * <p>
 * Bundles are found as described in {@link I18nObject}, including when this library is used from the module path.
 * </p>
 */
public final class LoggerFactory {

    /**
     * The default resource bundle name.
     */
    private static final String DEFAULT_BUNDLE = "messages";

    /**
     * Creates a new logger factory.
     */
    private LoggerFactory() {
        // This is intentionally left empty
    }

    /**
     * Gets a {@link ResourceBundle} wrapped SLF4J {@link org.slf4j.Logger}. By default, the resource bundle is
     * "messages".
     *
     * @param aClass A class to use for the logger name
     * @return A resource bundle aware logger
     */
    public static Logger getLogger(final Class<?> aClass) {
        return getLogger(aClass.getName(), DEFAULT_BUNDLE);
    }

    /**
     * Gets a {@link ResourceBundle} wrapped SLF4J {@link org.slf4j.Logger}. By default, the resource bundle is
     * "messages".
     *
     * @param aName A class to use for the logger name
     * @return A resource bundle aware logger
     */
    public static Logger getLogger(final String aName) {
        return getLogger(aName, DEFAULT_BUNDLE);
    }

    /**
     * Gets a {@link ResourceBundle} wrapped SLF4J {@link org.slf4j.Logger}.
     *
     * @param aClass A class to use for the logger name
     * @param aBundleName The name of the resource bundle to use
     * @return A resource bundle aware logger
     */
    public static Logger getLogger(final Class<?> aClass, final String aBundleName) {
        return getLogger(aClass.getName(), aBundleName);
    }

    /**
     * Gets a {@link ResourceBundle} wrapped SLF4J {@link org.slf4j.Logger}.
     *
     * @param aName A class to use for the logger name
     * @param aBundleName The name of the resource bundle to use
     * @return A resource bundle aware logger
     */
    public static Logger getLogger(final String aName, final String aBundleName) {
        final ILoggerFactory factory = org.slf4j.LoggerFactory.getILoggerFactory();
        return new Logger(factory.getLogger(aName), Objects.requireNonNull(aBundleName));
    }

}
