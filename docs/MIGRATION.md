# Removed APIs and their replacements

## Removed classes

| Removed | Use instead | Caveat |
|---|---|---|
| `BufferedFileReader` | `Files.newBufferedReader(Path, Charset)` | It throws on bytes that aren't valid in the character set; the old class didn't. |
| `BufferedFileWriter` | `Files.newBufferedWriter(Path, Charset, OpenOption...)` | It throws on characters the character set can't encode. |
| `ProcessWatcher`, `ProcessListener` | `process.onExit().thenAccept(...)`, with `ProcessBuilder.Redirect.DISCARD` for output you don't read | Interrupting a wait no longer destroys the process. |
| `IOUtils` (whole class) | See the `IOUtils` methods below | |

## Removed methods

### IOUtils

| Removed | Use instead |
|---|---|
| `closeQuietly(...)` (all 7 versions) | A try-with-resources statement |
| `copyStream(File, OutputStream)` | `Files.copy(Path, OutputStream)` |
| `copyStream(InputStream, OutputStream)` | `in.transferTo(out)` |
| `readBytes(InputStream)` | `in.readAllBytes()`, in try-with-resources if the stream should be closed |

### FileUtils

| Removed | Use instead |
|---|---|
| `getMimeType(String)` | `URLConnection.guessContentTypeFromName(String)`, which is what it called, or `Files.probeContentType(Path)` |

### URLUtils

| Removed | Use instead | Caveat |
|---|---|---|
| `toFile(URL)` | `FileUtils.toFile(URL)` (in this library, not the JDK) | It throws the checked `MalformedURLException` for a URL that isn't a `file:` URL, instead of `UnsupportedOperationException`. |
| `toString(URL)` | `new String(stream.readAllBytes(), StandardCharsets.UTF_8)` on `url.openStream()`, in try-with-resources | It returns `""` for empty content, where the old method threw `NoSuchElementException`. |

### StringUtils

| Removed | Use instead | Caveat |
|---|---|---|
| `isEmpty(String)` | `s == null \|\| s.isBlank()` | The old method meant "null or blank", not what `String.isEmpty()` checks. |
| `reverse(String)` | `new StringBuilder(s).reverse().toString()` | |
| `toStrings(Object...)` | `Arrays.stream(a).map(Object::toString).toArray(String[]::new)` | |
| `joinKeys(Map, char)` | `String.join(String.valueOf(sep), map.keySet())` | |
| `padStart(String, String, int)` | `padding.repeat(n) + s` | It throws on a negative count. |
| `padEnd(String, String, int)` | `s + padding.repeat(n)` | It throws on a negative count. |
| `repeat(String, int)` | `s.repeat(n)` | It throws on a negative count. |
| `repeat(char, int)` | `String.valueOf(c).repeat(n)` | It throws on a negative count. |
| `read(File)` | `Files.readString(Path)` | It keeps the file's final line ending; `read` stripped one. |
| `read(File, Charset)` | `Files.readString(Path, Charset)` | Same as above. |
| `read(File, String)` | `Files.readString(Path, Charset.forName(name))` | Same as above. |

### NumberUtils

| Removed | Use instead | Caveat |
|---|---|---|
| `createInteger(String)` | `Integer.decode(String)` | It throws `NullPointerException` for null; the old methods returned null. |
| `createLong(String)` | `Long.decode(String)` | Same. |
| `createFloat(String)` | `Float.valueOf(String)` | Same. |
| `createDouble(String)` | `Double.valueOf(String)` | Same. |
| `createBigDecimal(String)` | `new BigDecimal(String)` | Same. |
| `min`/`max(int...)` | `IntStream.of(a).min().getAsInt()` / `.max()` | It throws `NoSuchElementException` on an empty array instead of `IllegalArgumentException`. |
| `min`/`max(long...)` | `LongStream.of(a).min().getAsLong()` / `.max()` | Same. |
| `min`/`max(double...)` | `DoubleStream.of(a).min().getAsDouble()` / `.max()` | Same; NaN behaves the same. |
| `min`/`max(a, b, c)` for `int`, `long`, `float`, `double` | `Math.min(a, Math.min(b, c))` / `Math.max(...)` | |
| `min`/`max(a, b, c)` for `byte`, `short` | `(byte) Math.min(a, Math.min(b, c))`, or `(short)` | |

The `byte`, `short` and `float` array versions of `min`/`max` were kept, because the JDK has no equivalent.

### PasswordUtils

| Removed | Use instead |
|---|---|
| `encrypt(String)`, `encrypt(String, String)` | `PasswordUtils.hash(String, String)` with `PasswordUtils.generateSalt()` (in this library, not the JDK). Store the salt with the hash, and check passwords with `verify`. |

## Message codes

`MessageCodes.UTIL_029`, `UTIL_030`, `UTIL_031` and `UTIL_044` are gone. They're generated constants, so code outside the library that referenced them will no longer compile.
