# freelib-utils <br>[![Project Status: Active – The project is being actively developed.](https://www.repostatus.org/badges/latest/active.svg)](https://www.repostatus.org/#active) [![Build Status](https://github.com/ksclarke/freelib-utils/actions/workflows/build.yml/badge.svg)](https://github.com/ksclarke/freelib-utils/actions/workflows/build.yml) [![Maven](https://img.shields.io/maven-metadata/v/https/repo1.maven.org/maven2/info/freelibrary/freelib-utils/maven-metadata.xml.svg?colorB=brightgreen)](https://central.sonatype.com/artifact/info.freelibrary/freelib-utils) [![Javadocs](https://javadoc.io/badge2/info.freelibrary/freelib-utils/latest/javadoc.svg)](https://javadoc.io/doc/info.freelibrary/freelib-utils/latest/index.html)

## Introduction

This project is a small collection of convenience and utility classes, mostly used by other FreeLibrary projects. It includes utilities for:

* Files, ZIP files and jar files
* URLs, strings and numbers
* Hashing and verifying passwords
* Logging and resource bundles, with internationalized messages in XML or properties files
* Functional interfaces that let lambdas throw checked exceptions

## Building the Project

To build freelib-utils, you will need JDK 21 or higher and Maven 3.9.0 or higher. Once you have those installed, you can check the project out from GitHub and build it with the following commands:

    git clone https://github.com/ksclarke/freelib-utils.git
    cd freelib-utils
    mvn install

The full build runs the unit and integration tests, Checkstyle and PMD, so it takes a while. If you only want the jar, you can skip them:

    mvn install -DskipTests -Dcheckstyle.skip -Dpmd.skip

## Using the Project

freelib-utils needs Java 21 or higher. If you want to use a pre-built version, it's available from [Maven Central](https://central.sonatype.com/artifact/info.freelibrary/freelib-utils). Add it to your project's `pom.xml`, replacing `${freelib.utils.version}` with the [latest version](https://central.sonatype.com/artifact/info.freelibrary/freelib-utils/versions):

```xml
<dependency>
    <groupId>info.freelibrary</groupId>
    <artifactId>freelib-utils</artifactId>
    <version>${freelib.utils.version}</version>
</dependency>
```

freelib-utils logs through [SLF4J](https://www.slf4j.org/), so your project will also need an SLF4J provider, such as [Logback](https://logback.qos.ch/). Without one, SLF4J prints a warning and discards the library's log messages.

If your project uses Java modules, require freelib-utils by its module name:

```java
module com.example.myproject {
    requires info.freelibrary.util;
}
```

Before 7.0.0, the module name came from the jar's file name, so code that has `requires freelib.utils;` needs to change it.

The API documentation is available on [javadoc.io](https://javadoc.io/doc/info.freelibrary/freelib-utils/latest/index.html).

## Documentation

These guides are in the [docs](docs) folder:

* [Using resource bundles with the logger and I18nObject](docs/I18nBundles.md): writing XML and properties message bundles, and using them through `Logger`, `I18nObject` and the I18n exceptions, including on the module path.
* [Using the throwing and logging functional interfaces](docs/FunctionalInterfaces.md): using lambdas that throw checked exceptions with `forEach`, `map`, `replaceAll` and similar methods.
* [Changelog](docs/CHANGELOG.md): what's changed in each release.
* [Migration guide](docs/MIGRATION.md): the classes and methods removed in 7.0.0, and what to use instead.

## License

freelib-utils is available under the [Mozilla Public License 2.0](LICENSE.txt).

## Contact

If you encounter a problem or have a feature to suggest, submit it to the [issue queue](https://github.com/ksclarke/freelib-utils/issues "GitHub Issue Queue").
