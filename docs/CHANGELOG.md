# Changelog

## [7.0.0] - 2026-12-18

Changes since 6.0.2. This is a major release: it removes deprecated APIs and changes the behavior of some that remain.
[MIGRATION.md](MIGRATION.md) lists each removed class and method with its replacement.

### Removed

- The classes `IOUtils`, `BufferedFileReader`, `BufferedFileWriter`, `ProcessWatcher` and `ProcessListener`.
- Methods in `FileUtils`, `URLUtils`, `StringUtils`, `NumberUtils` and `PasswordUtils`, including
  `PasswordUtils.encrypt`. Most have a direct JDK replacement.
- The message codes `UTIL_029`, `UTIL_030`, `UTIL_031` and `UTIL_044` from the generated `MessageCodes` class.

See [MIGRATION.md](MIGRATION.md) for the full list.

### Added

- **Module path support for resource bundles.** XML and properties bundles now load when freelib-utils is used from
  the module path. Before, every logger, `I18nObject` and I18n exception threw
  `UnsupportedOperationException: ResourceBundle.Control not supported in named modules` there. Bundles at the top of
  a jar work from any module, and a bundle inside a package works if its module opens that package. See
  [I18nBundles.md](I18nBundles.md).
- **A stable module name.** The jar's manifest declares `Automatic-Module-Name: info.freelibrary.util`. Modules that
  used the name derived from the jar's file name (`requires freelib.utils;`) need to change it to
  `requires info.freelibrary.util;`.
- **`PasswordUtils.hash(String, String)` and `PasswordUtils.verify(String, String, String)`**, which hash passwords
  with PBKDF2-HMAC-SHA256 (600,000 iterations) and compare hashes in constant time.
- **Apple Silicon support in `NativeLibraryLoader`**, with a new `Architecture.OSX_ARM` value. An `os.arch` of
  `aarch64` is now recognized as ARM.
- **Constants for every PMD rule and Checkstyle check that can be suppressed with an annotation.** These go in
  `info.freelibrary.util.warnings.PMD` and `info.freelibrary.util.warnings.Checkstyle`. They cover the rules in
  PMD 7.30.0 and Checkstyle 14.5.0 that aren't deprecated, so code can write `@SuppressWarnings(PMD.GOD_CLASS)`
  instead of `@SuppressWarnings("PMD.GOD_CLASS")`. There are now 302 PMD constants (there were 65) and 219 Checkstyle
  constants (there were 6). Rules that an annotation can't suppress are left out, such as Checkstyle's import and
  file-length checks and PMD's `PackageCase`.
- **A guide to resource bundles**, [I18nBundles.md](I18nBundles.md), covering the logger, `I18nObject` and the I18n
  exceptions.
- **A guide to the functional interfaces**, [FunctionalInterfaces.md](FunctionalInterfaces.md), covering
  `ThrowingConsumer`, `ThrowingBiConsumer`, `ThrowingFunction`, `ThrowingBiFunction`, `ThrowingRunnable` and the
  logging consumers.

### Changed

These can change results for existing code.

- **`JarClassLoader`** now delegates to its parent first, like standard class loaders. Before, it tried to find a
  class in its own jars before asking its parent. It's also `final` now, registers as parallel-capable, and closes
  itself if a constructor's main class can't be created.
- **`ByteUtils.asList`** returns a list over a copy of the array, so later changes to the array no longer show up in
  the list. The list's `subList` is now a live view of it, as the `List` contract requires.
- **`ByteUtils` index errors** are all `IndexOutOfBoundsException`, as the `List` contract requires. Before, an end
  index before the start index threw `IllegalArgumentException`. `subList` also now accepts an end index equal to the
  list's size.
- **`ArrayUtils.equals`** compares the arrays' elements. Before, it only returned true for the same array object.
- **`FileUtils.convertToInt` and `FileUtils.convertToPermissionsSet`** use the real octal permission bits, so
  `rw-r--r--` is `0644` (decimal 420). Before, they used decimal values such as 400 and 200 and produced wrong results.
- **`FileUtils.toFile`** decodes percent-encoded characters in every case. It treats `localhost` as no host, keeps a
  `+` as it is, and turns another host into a UNC path on Windows.
- **`FileUtils.copy` and `FileUtils.delete`** no longer follow symbolic links. `copy` skips them, and doesn't copy a
  target directory that's inside the source into itself. `delete` removes links without touching what they point to,
  and it can also delete a single file.
- **`FileUtils.dirIsUseable`** checks every permission in the permission string, and that the path is a directory.
  Before, it checked at most one permission.
- **`FileUtils.listFiles`** applies the ignore list in deep listings too, and returns an empty array for a directory
  it can't read instead of throwing `NullPointerException`.
- **`URLUtils.decode`** decodes once. Before, it decoded repeatedly until the string stopped changing, so an encoded
  `%25` could be decoded twice.
- **`URLUtils.encode`** was rewritten. It leaves letters, digits and `-._~!$&'()*+,;=:` as they are (and slashes, if
  asked), and percent-encodes everything else as UTF-8 after Unicode NFC normalization. Its output differs from 6.0.2
  for some strings.
- **`ZipUtils.zip`** writes entry names with forward slashes and no leading slash, as the ZIP format requires. Before,
  names started with the platform's separator, e.g. `/dir/file`. It also skips symbolic links, and no longer adds the
  zip file to itself if it's inside the directory being zipped.
- **`NumberUtils.createNumber` and `NumberUtils.createBigInteger`** reject a second sign, as in `"--1"` or `"-+1"`.
- **`ThrowingConsumer` and `ThrowingRunnable`** let runtime exceptions and errors through as they are. Before, they
  wrapped them in an `I18nRuntimeException`. Checked exceptions are still wrapped.
- **`PasswordUtils.generateSalt`** returns 16 random bytes encoded as Base64. Before, it returned a shorter base-32
  string.
- **`LoggerFactory.getLogger(Class)` and `LoggerFactory.getLogger(String)`** use a bundle named `messages`. Before,
  they threw `NullPointerException`. They now throw `MissingResourceException` if there's no `messages` bundle.
- **`PropertiesResourceBundle`** reads properties files as UTF-8.
- **Resource bundle lookups** search the thread's context class loader before freelib-utils' own class loader. On a
  plain class path they're the same loader. In an application server, an application's bundle now takes precedence
  over a library's bundle with the same name. Bundles are kept for the life of their class loader instead of being
  reloaded.
- **`StringUtils.addLineNumbers`** accepts `\n`, `\r\n` and `\r` line endings.
- **`Stopwatch`** measures time with `System.nanoTime()`, which isn't affected by changes to the system clock.
  `stopAfter` sleeps instead of busy-waiting, and stops early if the thread is interrupted.

### Fixed

- **`Logger` markers:** the end-of-line markers (`EOL_TO_CRLF`, `EOL_TO_CR` and `EOL_TO_LF`) no longer stay in effect
  for later log calls. A `\r\n` line ending is now replaced once instead of twice.
- **`Logger` line numbers:** the line number recorded for a log call is the caller's, whichever logging method was used.
- **Warnings constants Javadoc:**
  - The `PMD` class no longer says its constants don't work in `@SuppressWarnings`; they do.
  - The links for `PMD.AVOID_CATCHING_GENERIC_EXCEPTION` and `PMD.IMPLICIT_SWITCH_FALL_THROUGH` point to the right
    rule categories.
  - `PMD.EXCESSIVE_CLASS_LENGTH` and `PMD.EXCESSIVE_METHOD_LENGTH` linked to PMD's Apex rules. PMD 7 removed the Java
    rules, so they now link to the PMD 6.55.0 documentation and say to use `PMD.NCSS_COUNT` instead.
  - `PMD.AVOID_CATCHING_NPE` says its rule is deprecated in favor of `PMD.AVOID_CATCHING_GENERIC_EXCEPTION`.
  - `Checkstyle.AVOID_STAR_IMPORT` says an annotation can't suppress that check.
- **`CustomBundleControl.newBundle`** returns `null` when a bundle isn't found, as `ResourceBundle.Control`
  requires, instead of failing.
- **`ClasspathUtils`** splits the class path with the platform's path separator, so it works on Windows.
- **`JarUtils`:**
  - It reads Jar URLs whose paths contain encoded characters, such as spaces.
  - `getJarURLs` builds valid `jar:` URLs.
  - `extract` creates directory entries as directories.
- **`NativeLibraryLoader`** can load a library from a class path directory as well as from a jar.
- **`DoubleUtils.requireValidPositive`** includes the rejected value in its message. Before, the message contained a
  literal `{}`.
- **`XmlUtils.format`** no longer prints parsing errors to standard error. They're still reported by the exception it
  throws.
- **`ByteUtils`:** `reverse(byte[])` accepts an empty array, and an empty list from `asList` reports itself as empty
  and prints as `[]`.

### Security

- **XML processing:** `XmlUtils.format` and `DOMUtils.toXML` turn on secure processing and block external DTDs and
  stylesheets. This prevents XML external entity (XXE) attacks.
- **Jar extraction:** `JarUtils.extract` refuses entries whose paths would land outside the target directory, such as
  `../../file`.
- **Native libraries:** `NativeLibraryLoader` extracts each library to a new temporary file that only its owner can
  read, write or run, where the file system supports that. Before, it used a fixed file name in the shared temporary
  directory and reused a file that was already there, which another user could have replaced.
- **Passwords:** `PasswordUtils` hashes passwords with PBKDF2 instead of a single salted SHA-1 digest. The old
  `encrypt` methods have been removed.
- **Symbolic links:** `FileUtils.copy`, `FileUtils.delete` and `ZipUtils.zip` no longer follow symbolic links, so a
  link can't make them read, copy or delete files outside the directory they were given.

### Build and project

- The build uses version 14.4.0 of the FreeLibrary parent POM and needs Maven 3.9 or later. JDK 21 is still the
  minimum.
- Tests use JUnit 5 instead of JUnit 4, and many classes have new or expanded tests. A new integration test runs the
  packaged jar from the module path.
- CI also builds on Windows, and GitHub Actions are pinned to specific commits and kept up to date by Dependabot.
- CI builds each merge to `main` as well as each pull request, and the README's build badge shows the result of the
  latest merge.
- The README has been updated:
  - It covers getting the library from Maven Central, the SLF4J provider it needs, and its module name.
  - It links to the guides in `docs`, and gives the license.
  - The project URL in the POM points to GitHub.
