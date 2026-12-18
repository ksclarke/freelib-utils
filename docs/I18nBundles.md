# Using resource bundles with the logger and I18nObject

freelib-utils keeps log messages and other user-facing text in resource bundles: XML or properties files of keyed
messages. Code refers to a message by its key, and the library looks up the text for the current locale and fills in
any details. This guide covers writing the bundle files and using them through `Logger`, `I18nObject` and the I18n
exceptions.

## Writing a bundle

A bundle is a file of keyed messages in the [Java properties XML format][props-xml]:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE properties SYSTEM "http://java.sun.com/dtd/properties.dtd">
<properties>
  <entry key="MYLIB-001">Starting the importer</entry>
  <entry key="MYLIB-002">Imported {} records from {}</entry>
  <entry key="MYLIB-003">Couldn't read {}</entry>
</properties>
```

A `{}` is replaced by a detail when the message is used, in order, the same way SLF4J does it.

A plain properties file works too. It's read as UTF-8:

```properties
MYLIB-001=Starting the importer
MYLIB-002=Imported {} records from {}
```

### Naming the files

The file name is the bundle name, optionally followed by a locale, then `.xml` or `.properties`:

| File | Used for |
|---|---|
| `mylib_messages.xml` | The root bundle, used when no locale-specific bundle matches |
| `mylib_messages_fr.xml` | French |
| `mylib_messages_fr_CA.xml` | French as used in Canada |

For each locale, an XML file is preferred to a properties file with the same name.

Keep bundle names in lowercase. `Logger` and `I18nObject` lowercase the name they're given before looking it up, but
the I18n exceptions use the name as it's given, so a lowercase name works everywhere.

### Where to put the files

Put bundles in `src/main/resources`, so they end up at the top of your jar, outside any package. This matters if your
code runs on the module path. A module's packages are hidden from other modules, but files at the top of a jar aren't,
so freelib-utils can find them there.

If a bundle has to live inside a package, its module must open that package in its `module-info.java`:

```java
module com.example.mylib {
    requires info.freelibrary.util;

    opens com.example.mylib.i18n;
}
```

On the class path, a bundle can go anywhere, but the top of the jar still works best if the code might later run on
the module path.

Bundles are found with the thread's context class loader first, then with freelib-utils' own class loader.

## Logging with a bundle

Get a logger for your bundle from `info.freelibrary.util.LoggerFactory`, then log message keys instead of message text:

```java
import info.freelibrary.util.Logger;
import info.freelibrary.util.LoggerFactory;

public class Importer {

    private static final Logger LOGGER = LoggerFactory.getLogger(Importer.class, "mylib_messages");

    public void run(final File aFile) {
        LOGGER.info("MYLIB-001");
        LOGGER.info("MYLIB-002", 42, aFile);
    }
}
```

This logs `Starting the importer` and `Imported 42 records from /data/records.csv`.

`Logger` implements SLF4J's `org.slf4j.Logger`, so it has the usual `trace`, `debug`, `info`, `warn` and `error`
methods, with and without a `Marker`, and logs through whatever SLF4J provider is on the class path.

### Messages that aren't keys

If the string passed to the logger isn't a key in its bundle, it's logged as it is, with any `{}` replaced by the
details. Messages from a bundle and plain messages can be mixed:

```java
LOGGER.debug("Cache size is {}", cache.size()); // Not a key, so it's logged as is
```

### Getting a message without logging it

`getMessage` returns the text that would be logged, which is useful for exception messages or output:

```java
final String message = LOGGER.getMessage("MYLIB-003", aFile); // "Couldn't read /data/records.csv"
```

### Whitespace

The logger and `I18nObject` collapse runs of whitespace in a message, including line breaks, to single spaces. That
lets long messages be wrapped across lines in the XML file. The whitespace isn't trimmed, though, so start and end the
text right next to the tags:

```xml
<entry key="MYLIB-004">The importer stopped because the input file's header
  didn't match any known format</entry>
```

The I18n exceptions don't collapse whitespace, so a message that's used in both places should be on one line.

### The bundle is required

`LoggerFactory.getLogger(Class)` and `LoggerFactory.getLogger(String)`, which don't take a bundle name, use a bundle
named `messages`. If there's no `messages.xml` or `messages.properties`, they throw a `MissingResourceException`. Pass
your bundle's name, as in the examples above, unless you provide a `messages` bundle.

A bundle that's named but can't be found throws a `MissingResourceException` too, when the logger is created.

### Locale

A logger uses the default locale at the time it's created. To get a message in another locale, use `I18nObject`, as
shown next.

## Using I18nObject

`I18nObject` is what gives `Logger` its bundle support, and it can be used directly for other localized text.

### Creating one

```java
final I18nObject messages = new I18nObject("mylib_messages");                 // The default locale
final I18nObject frenchMessages = new I18nObject("mylib_messages", Locale.FRENCH);
```

### Getting messages for any locale

These methods take the locale for each call:

```java
messages.getI18n(Locale.FRENCH, "MYLIB-002", 42, aFile);        // From the object's bundle
messages.getI18n("other_messages", Locale.FRENCH, "OTHER-001"); // From another bundle
I18nObject.getI18n("mylib_messages", Locale.FRENCH, "MYLIB-001"); // Static; no details
```

### Extending it

The methods that use the object's own bundle and locale are `protected`, for subclasses:

```java
public class ImportReport extends I18nObject {

    public ImportReport() {
        super("mylib_messages");
    }

    public String summarize(final int aCount, final File aFile) {
        return getI18n("MYLIB-002", aCount, aFile);
    }
}
```

There are `getI18n` overloads for details that are a `String`, `int`, `long`, `File`, `Exception` (its message is
used) or any `Object`. `hasI18nKey(String)`, `countKeys()` and `getKeys()` describe the bundle.

## Using the I18n exceptions

`I18nException` and `I18nRuntimeException` take their messages from a bundle:

```java
throw new I18nRuntimeException("mylib_messages", "MYLIB-003", aFile);
throw new I18nException(Locale.FRENCH, "mylib_messages", "MYLIB-003", aFile);
throw new I18nException(cause, "mylib_messages", "MYLIB-003", aFile);
```

If the key isn't in the bundle, it's used as the message, with any `{}` replaced by the details.

## Generating constants for the keys

FreeLibrary projects built with the FreeLibrary parent POM can generate a class of constants for the keys, so code
uses `MessageCodes.MYLIB_001` instead of the string `"MYLIB-001"`. The `generate-codes` goal of
`freelib-maven-plugins`, which runs during `process-resources`, reads the project's `*_messages.xml` file in
`src/main/resources`. The class's name comes from a `message-class-name` entry in that file:

```xml
<properties>
  <!-- Define message codes class name -->
  <entry key="message-class-name">com.example.mylib.MessageCodes</entry>
  <entry key="MYLIB-001">Starting the importer</entry>
</properties>
```

The generated class has a constant for each key, with the message in its Javadoc, and a `BUNDLE` constant with the
bundle's name:

```java
private static final Logger LOGGER = LoggerFactory.getLogger(Importer.class, MessageCodes.BUNDLE);

LOGGER.info(MessageCodes.MYLIB_001);
```

The constants are a convenience. The logger, `I18nObject` and the exceptions work just as well with string keys.

[props-xml]: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Properties.html#loadFromXML(java.io.InputStream)
