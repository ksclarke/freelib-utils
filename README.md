# freelib-utils <br>[![Project Status: Active – The project is being actively developed.](https://www.repostatus.org/badges/latest/active.svg)](https://www.repostatus.org/#active) [![Build Status](https://github.com/ksclarke/freelib-utils/actions/workflows/build.yml/badge.svg)](https://github.com/ksclarke/freelib-utils/actions/workflows/build.yml) [![Maven](https://img.shields.io/maven-metadata/v/https/repo1.maven.org/maven2/info/freelibrary/freelib-utils/maven-metadata.xml.svg?colorB=brightgreen)](https://search.maven.org/artifact/info.freelibrary/freelib-utils) [![Javadocs](https://javadoc.io/badge2/info.freelibrary/freelib-utils/latest/javadoc.svg)](https://javadoc.io/doc/info.freelibrary/freelib-utils/latest/index.html)

## Introduction

This project is a small collection of convenience and utility classes (mostly used by other FreeLibrary projects). It includes utilities related to I/O, resource bundles, string manipulation, and class loaders. It used to contain a set of Maven plugins, but those have been moved to a new project, [freelib-maven-plugins](https://github.com/ksclarke/freelib-maven-plugins).

## Building the Project

To build freelib-utils, you will need JDK 21 or higher and Maven 3.9.0 or higher. Once you have those installed, you can check the project out from GitHub and build it with the following commands:

    git clone https://github.com/ksclarke/freelib-utils.git
    cd freelib-utils
    mvn install

If you want to use a pre-built version, it's available from [Maven Central](https://central.sonatype.com/artifact/info.freelibrary/freelib-utils). Add it to your project's `pom.xml`, replacing `${freelib.utils.version}` with the [latest version](https://central.sonatype.com/artifact/info.freelibrary/freelib-utils/versions):

```xml
<dependency>
    <groupId>info.freelibrary</groupId>
    <artifactId>freelib-utils</artifactId>
    <version>${freelib.utils.version}</version>
</dependency>
```

The API documentation is available on [javadoc.io](https://javadoc.io/doc/info.freelibrary/freelib-utils/latest/index.html).

## Contact

If you encounter a problem or have a feature to suggest, submit it to the [issue queue](https://github.com/ksclarke/freelib-utils/issues "GitHub Issue Queue").
