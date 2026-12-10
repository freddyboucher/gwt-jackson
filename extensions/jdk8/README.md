gwt-jackson-jdk8
=====
This extension contains serializer and deserializer for jdk8 types like Optional, OptionalInt, OptionalLong and OptionalDouble, matching
real Jackson's `jackson-datatype-jdk8` module. For a complete support list, check [the configuration class](src/main/java/com/github/nmorel/gwtjackson/jdk8/rebind/Jdk8Configuration.java).

To use it, add the library to your classpath (for maven, the artifactId is `gwt-jackson-jdk8`) and add `<inherits name="com.github.nmorel.gwtjackson.jdk8.GwtJacksonJdk8" />` to your module descriptor XML file.


Copyright and license
-------------

Copyright 2013 Nicolas Morel under the [Apache 2.0 license](LICENSE).
