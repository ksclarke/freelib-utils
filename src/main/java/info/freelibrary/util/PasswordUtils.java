package info.freelibrary.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import java.util.Objects;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Utilities for hashing and verifying passwords.
 */
public final class PasswordUtils {

    /**
     * The password key derivation algorithm.
     */
    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";

    /**
     * The PBKDF2 iteration count.
     */
    private static final int ITERATIONS = 600_000;

    /**
     * The derived key length in bits.
     */
    private static final int KEY_LENGTH = 256;

    /**
     * The salt length in bytes (128 bits).
     */
    private static final int SALT_BYTES = 16;

    /**
     * A shared cryptographically strong random number generator.
     */
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    /**
     * A logger used by the password utilities.
     */
    private static final Logger LOGGER = LoggerFactory.getLogger(PasswordUtils.class, MessageCodes.BUNDLE);

    /**
     * Creates a new password utilities instance.
     */
    private PasswordUtils() {
        // This is intentionally left empty
    }

    /**
     * Hashes the supplied password with a newly generated random salt using PBKDF2-HMAC-SHA256.
     *
     * @param aText The password to be hashed
     * @return The Base64-encoded password hash
     * @deprecated Use {@link #hash(String, String)} with {@link #generateSalt()} so the salt can be stored alongside
     *             the hash for verification. The random salt used here is discarded, so this method's result can never
     *             be verified. It will be removed in a future major release.
     */
    @Deprecated(forRemoval = true)
    public static String encrypt(final String aText) {
        return hash(aText, generateSalt());
    }

    /**
     * Hashes the supplied password using the supplied salt and PBKDF2-HMAC-SHA256.
     *
     * @param aText The password to be hashed
     * @param aSalt The salt to use in the hash
     * @return The Base64-encoded password hash
     * @throws I18nRuntimeException If the PBKDF2 algorithm is unavailable
     * @deprecated Use {@link #hash(String, String)} instead; passwords are hashed, not encrypted. It will be removed
     *             in a future major release.
     */
    @Deprecated(forRemoval = true)
    public static String encrypt(final String aText, final String aSalt) {
        return hash(aText, aSalt);
    }

    /**
     * Hashes the supplied password using the supplied salt with PBKDF2-HMAC-SHA256.
     *
     * @param aPassword The password to hash
     * @param aSalt The non-empty salt to use
     * @return The Base64-encoded derived hash
     * @throws IllegalArgumentException If the salt is empty
     * @throws I18nRuntimeException If the PBKDF2 algorithm or key specification is unavailable
     */
    public static String hash(final String aPassword, final String aSalt) {
        Objects.requireNonNull(aPassword, LOGGER.getI18n(MessageCodes.UTIL_066, "password"));
        Objects.requireNonNull(aSalt, LOGGER.getI18n(MessageCodes.UTIL_066, "salt"));

        if (aSalt.isEmpty()) {
            throw new IllegalArgumentException("Salt must not be empty");
        }

        final PBEKeySpec spec =
                new PBEKeySpec(aPassword.toCharArray(), aSalt.getBytes(StandardCharsets.UTF_8), ITERATIONS, KEY_LENGTH);

        try {
            final SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
            return Base64.getEncoder().encodeToString(factory.generateSecret(spec).getEncoded());
        } catch (final NoSuchAlgorithmException | InvalidKeySpecException details) {
            throw new I18nRuntimeException(details);
        } finally {
            spec.clearPassword();
        }
    }

    /**
     * Verifies a password against an expected hash and salt using constant-time comparison.
     *
     * @param aPassword The candidate password
     * @param aSalt The salt used to produce the expected hash
     * @param aExpectedHash The expected Base64-encoded hash
     * @return True if the password matches the expected hash; otherwise, false
     */
    public static boolean verify(final String aPassword, final String aSalt, final String aExpectedHash) {
        Objects.requireNonNull(aExpectedHash, LOGGER.getI18n(MessageCodes.UTIL_066, "expected hash"));

        final byte[] actual = hash(aPassword, aSalt).getBytes(StandardCharsets.UTF_8);
        final byte[] expected = aExpectedHash.getBytes(StandardCharsets.UTF_8);

        return MessageDigest.isEqual(actual, expected);
    }

    /**
     * Generates a 128-bit cryptographically random Base64-encoded salt for working with passwords.
     *
     * @return A Base64-encoded salt
     */
    public static String generateSalt() {
        final byte[] salt = new byte[SALT_BYTES];

        SECURE_RANDOM.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
}
