# Using the throwing and logging functional interfaces

Java's `Consumer`, `BiConsumer`, `Function` and `BiFunction` can't throw checked exceptions, so a lambda that calls
something like `Files.readString` can't be passed to `forEach`, `map` or `replaceAll` as it is. freelib-utils has
versions of these interfaces that let such a lambda be used, and that decide what happens to its exceptions:

| Interface | Stands in for | What happens to a checked exception |
|---|---|---|
| `ThrowingConsumer<T, E>` | `Consumer<T>` | Wrapped in an `I18nRuntimeException`, or rethrown unwrapped |
| `ThrowingBiConsumer<T, U, E>` | `BiConsumer<T, U>` | Wrapped in an `I18nRuntimeException`, or rethrown unwrapped |
| `ThrowingFunction<T, R, E>` | `Function<T, R>` | Rethrown unwrapped |
| `ThrowingBiFunction<T, U, R, E>` | `BiFunction<T, U, R>` | Wrapped in an `I18nRuntimeException`, or rethrown unwrapped |
| `LoggingConsumer<T>` | `Consumer<T>` | Logged; processing goes on |
| `LoggingBiConsumer<T, U>` | `BiConsumer<T, U>` | Logged; processing goes on |

`ThrowingRunnable<E>` does the same for `Runnable`. It's covered briefly at the end.

`E` is the checked exception the lambda can throw, e.g. `IOException`. It's normally inferred, so it rarely needs to
be written.

The examples use these two methods:

```java
static String read(final Path aPath) throws IOException {
    return Files.readString(aPath);
}

static void write(final Path aPath, final String aText) throws IOException {
    Files.writeString(aPath, aText);
}
```

## Three ways to handle a checked exception

The throwing interfaces offer three choices for each call.

### 1. Wrap it in an `I18nRuntimeException`

This is the default. The lambda's checked exception is thrown as an `I18nRuntimeException`, with the original
exception as its cause:

```java
try {
    paths.forEach(ThrowingConsumer.wrap(path -> System.out.println(read(path))));
} catch (final I18nRuntimeException details) {
    final Throwable cause = details.getCause(); // e.g. NoSuchFileException
}
```

`wrap` is there to tell the compiler the lambda is a `ThrowingConsumer`. Without it, `forEach` would treat the lambda
as a plain `Consumer` and refuse to compile it. A variable or field of the throwing type works the same way:

```java
final ThrowingConsumer<Path, IOException> printer = path -> System.out.println(read(path));

paths.forEach(printer);
```

### 2. Rethrow it unwrapped

`uncheck` turns the lambda into a standard interface that throws the original checked exception as it is, without
wrapping it:

```java
try {
    paths.forEach(ThrowingConsumer.uncheck(path -> System.out.println(read(path))));
} catch (final Exception details) {
    if (details instanceof final IOException ioException) {
        // Handle the original exception
    }
}
```

The compiler doesn't know the checked exception can be thrown here, so `catch (final IOException details)` won't
compile. Catch `Exception` and check its type, or let the exception propagate out of a method that declares
`throws IOException`.

### 3. Get the checked exception back

Every throwing interface has a method that throws the checked exception as a normal checked exception:
`acceptThrows` for the consumers and `applyThrows` for `ThrowingBiFunction`. The compiler makes the caller handle it:

```java
try {
    printer.acceptThrows(path);
} catch (final IOException details) {
    // Handle it
}
```

`unwrap` does the reverse of option 1. It takes a lambda that wraps its exceptions in an `I18nRuntimeException`,
such as an existing `Consumer` built with `wrap`, and returns a throwing version whose `acceptThrows` throws the
original exception:

```java
final Consumer<Path> consumer = ThrowingConsumer.wrap(path -> System.out.println(read(path)));
final ThrowingConsumer<Path, IOException> unwrapped = ThrowingConsumer.unwrap(consumer::accept);

try {
    unwrapped.acceptThrows(path);
} catch (final IOException details) {
    // The original exception, not the I18nRuntimeException
}
```

The exception that's rethrown is whatever the `I18nRuntimeException` wrapped, even if it isn't the type `E` says. An
`I18nRuntimeException` without an exception as its cause is rethrown as an `IllegalStateException`.

### Runtime exceptions and errors

All three choices let runtime exceptions and errors through as they are. Only checked exceptions are wrapped:

```java
try {
    names.forEach(ThrowingConsumer.wrap(name -> {
        throw new IllegalArgumentException(name);
    }));
} catch (final IllegalArgumentException details) {
    // Not wrapped in an I18nRuntimeException
}
```

## Consumers

`ThrowingConsumer` extends `Consumer`, so it can be passed anywhere a `Consumer` is expected: `Iterable.forEach`,
`Stream.forEach`, `Optional.ifPresent` and so on.

```java
paths.forEach(ThrowingConsumer.wrap(path -> System.out.println(read(path))));    // Wraps
paths.forEach(ThrowingConsumer.uncheck(path -> System.out.println(read(path)))); // Rethrows unwrapped
```

## BiConsumers

`ThrowingBiConsumer` extends `BiConsumer`. It's useful with `Map.forEach`:

```java
final Map<Path, String> files = Map.of(Path.of("a.txt"), "first", Path.of("b.txt"), "second");

files.forEach(ThrowingBiConsumer.wrap(Main::write));    // Wraps
files.forEach(ThrowingBiConsumer.uncheck(Main::write)); // Rethrows unwrapped
```

It has the same `acceptThrows` and `unwrap` methods as `ThrowingConsumer`.

## Functions

`ThrowingFunction` is the simplest of the interfaces. Use `uncheck` to get a standard `Function` that rethrows the
original exception unwrapped:

```java
final List<String> texts = paths.stream()
        .map(ThrowingFunction.uncheck(Main::read))
        .toList();
```

`ThrowingFunction` works differently from the other interfaces:

- It doesn't extend `Function`, so it can't be passed to `map` or similar methods directly. Always go through
  `uncheck`.
- It has no `wrap`, `unwrap` or `applyThrows`. Its own `apply` method throws the checked exception, the way
  `applyThrows` does on `ThrowingBiFunction`.
- `uncheck` is its only way of handling exceptions. To get an `I18nRuntimeException` instead, catch the exception and
  wrap it yourself.

## BiFunctions

`ThrowingBiFunction` extends `BiFunction`. It's useful with `Map.replaceAll`, `Map.compute` and `Map.merge`:

```java
final Map<String, String> texts = new HashMap<>(Map.of("a.txt", ""));

texts.replaceAll(ThrowingBiFunction.wrap((name, oldText) -> read(Path.of(name))));    // Wraps
texts.replaceAll(ThrowingBiFunction.uncheck((name, oldText) -> read(Path.of(name)))); // Rethrows unwrapped
```

It has `applyThrows` and `unwrap`, which work like the consumers' `acceptThrows` and `unwrap`.

## Logging consumers

`LoggingConsumer` and `LoggingBiConsumer` are for work that should carry on when one item fails. An exception from
the lambda, checked or not, is logged at the error level with its stack trace, and isn't rethrown:

```java
paths.forEach((LoggingConsumer<Path>) path -> System.out.println(read(path)));
files.forEach((LoggingBiConsumer<Path, String>) Main::write);
```

If `b.txt` can't be read, the error is logged and the other paths are still printed.

The cast tells the compiler which interface the lambda is, as `wrap` does for the throwing interfaces. A variable of
the logging type works too. The lambda's method is `acceptLogs`, which can throw any `Exception`.

Errors such as `OutOfMemoryError` aren't caught, and the messages are logged through a logger named after the
logging interface, not your class. If you need your own logger or log level, use a throwing consumer and catch the
exception yourself.

## ThrowingRunnable

`ThrowingRunnable` does the same for `Runnable`, e.g. for a thread or an executor task:

```java
executor.execute(ThrowingRunnable.wrap(() -> write(path, text)));    // Wraps
executor.execute(ThrowingRunnable.uncheck(() -> write(path, text))); // Rethrows unwrapped
```

It doesn't extend `Runnable`, so `wrap` and `uncheck` are needed to get one. Its own `run` method throws the checked
exception, and `unwrap(Runnable)` turns a wrapping `Runnable` back into a `ThrowingRunnable`.

## Choosing one

- **The caller should handle the failure, and an unchecked exception is fine:** use `wrap`. The cause holds the
  original exception, and the `I18nRuntimeException` makes clear it came from a wrapped lambda.
- **The original exception should propagate unchanged,** e.g. out of a method that declares `throws IOException`:
  use `uncheck`.
- **The compiler should force the caller to handle it:** call `acceptThrows` or `applyThrows` directly.
- **One failure shouldn't stop the rest:** use `LoggingConsumer` or `LoggingBiConsumer`.
