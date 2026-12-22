/**
 * General utilities: internationalized logging and exceptions, and helpers for files, strings, XML and more.
 */
module info.freelibrary.util {

    // Logger implements org.slf4j.Logger, and some public methods take or return XML types
    requires transitive org.slf4j;
    requires transitive java.xml;

    exports info.freelibrary.util;
    exports info.freelibrary.util.warnings;
}
