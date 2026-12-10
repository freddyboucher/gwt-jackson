gwt-jackson is a JSON parser for [GWT](http://www.gwtproject.org/). It uses [Jackson 2.x annotations](https://github.com/FasterXML/jackson-annotations) to customize the serialization/deserialization process.

Most of the [Jackson 2.x annotations](https://github.com/FasterXML/jackson-annotations) are supported. You can find an up-to-date list [here](#jackson-annotations-support).
You can also find a lot of use cases in the [tests](gwt-jackson/src/test/java/com/github/nmorel/gwtjackson).

Jackson 1.x annotations (`org.codehaus.jackson.*`) are not supported.

This is a fork
-------------
This is a fork of [nmorel/gwt-jackson](https://github.com/nmorel/gwt-jackson), maintained here and published to Maven Central under the `io.github.freddyboucher` namespace (see the release notes below and `RELEASING.md`). The source still identifies internally as `com.github.nmorel.gwtjackson`.

Release notes
-------------

### 0.17.0 - Released on 10 December 2026 [![Maven Central: gwt-jackson](https://img.shields.io/badge/gwt--jackson-0.17.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwt-jackson/0.17.0) [![Maven Central: gwt-jackson-guava](https://img.shields.io/badge/gwt--jackson--guava-0.17.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwt-jackson-guava/0.17.0) [![Maven Central: gwt-jackson-jdk8](https://img.shields.io/badge/gwt--jackson--jdk8-0.17.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwt-jackson-jdk8/0.17.0) [![Maven Central: gwt-jackson-objectify](https://img.shields.io/badge/gwt--jackson--objectify-0.17.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwt-jackson-objectify/0.17.0) [![Maven Central: gwt-jackson-remotelogging](https://img.shields.io/badge/gwt--jackson--remotelogging-0.17.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwt-jackson-remotelogging/0.17.0)
- Fields marked `transient` are now excluded from auto-detection, matching real Jackson's behavior
- **Breaking:** `java.util.Optional` support (added in 0.16.0) has moved out of core `gwt-jackson` into a new `gwt-jackson-jdk8` extension, mirroring how Guava's `Optional` is its own extension. Core no longer serializes/deserializes `java.util.Optional` on its own; add the `gwt-jackson-jdk8` extension (`<inherits name="com.github.nmorel.gwtjackson.jdk8.GwtJacksonJdk8" />`) to keep that support
- The new `gwt-jackson-jdk8` extension also adds support for `java.util.OptionalInt`, `java.util.OptionalLong` and `java.util.OptionalDouble`, matching the full scope of real Jackson's `jackson-datatype-jdk8` module

### 0.16.0 - Released on 10 December 2026 [![Maven Central: gwt-jackson](https://img.shields.io/badge/gwt--jackson-0.16.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwt-jackson/0.16.0) [![Maven Central: gwt-jackson-guava](https://img.shields.io/badge/gwt--jackson--guava-0.16.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwt-jackson-guava/0.16.0) [![Maven Central: gwt-jackson-objectify](https://img.shields.io/badge/gwt--jackson--objectify-0.16.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwt-jackson-objectify/0.16.0) [![Maven Central: gwt-jackson-remotelogging](https://img.shields.io/badge/gwt--jackson--remotelogging-0.16.0-blue)](https://central.sonatype.com/artifact/io.github.freddyboucher/gwt-jackson-remotelogging/0.16.0)
- Migrated the build from the abandoned `org.codehaus.mojo:gwt-maven-plugin` to the actively maintained `net.ltgt.gwt.maven:gwt-maven-plugin`
- GWT upgraded to 2.13.1 (artifacts moved from `com.google.gwt` to `org.gwtproject`) and the build to Java 11
- Added support for `java.util.Optional` (alongside the existing Guava `Optional` extension)
- Updated Jackson to 2.23.0 (2.23 for `jackson-annotations`)
- Updated javapoet, junit, RestyGWT and `javax.ws.rs-api` to their latest stable versions
- Migrated the `rebind` code generator off GWT's internal Guava bundle (`com.google.gwt.thirdparty.guava`) onto plain `java.util` equivalents
- Added super-source overrides for `JsonIncludeProperties` and `SimpleObjectIdResolver` so consumers that unconditionally inherit `GwtJackson` no longer hit GWT's missing `String.format` emulation
- Replaced the external wiki annotation-support link with the up-to-date [Jackson annotations support](#jackson-annotations-support) section below
- Removed unused release/CI boilerplate (Sonatype oss-parent metadata, Travis CI config) and the benchmark, gwtp, profiling and requestor example modules


Quick start
-------------
Add `<inherits name="com.github.nmorel.gwtjackson.GwtJackson" />` to your module descriptor XML file.

Then just create an interface extending `ObjectReader`, `ObjectWriter` or `ObjectMapper` if you want to read JSON, write an object to JSON or both.

Here's an example without annotation :

```java
public class TestEntryPoint implements EntryPoint {

    public static interface PersonMapper extends ObjectMapper<Person> {}

    public static class Person {

        private String firstName;
        private String lastName;

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }
    }

    @Override
    public void onModuleLoad() {
        PersonMapper mapper = GWT.create( PersonMapper.class );

        String json = mapper.write( new Person( "John", "Doe" ) );
        GWT.log( json ); // > {"firstName":"John","lastName":"Doe"}

        Person person = mapper.read( json );
        GWT.log( person.getFirstName() + " " + person.getLastName() ); // > John Doe
    }
}
```

And if you want to make your class immutable for example, you can add some Jackson annotations :

```java
public class TestEntryPoint implements EntryPoint {

    public static interface PersonMapper extends ObjectMapper<Person> {}

    public static class Person {

        private final String firstName;
        private final String lastName;

        @JsonCreator
        public Person( @JsonProperty( "firstName" ) String firstName,
                       @JsonProperty( "lastName" ) String lastName ) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }
    }

    @Override
    public void onModuleLoad() {
        PersonMapper mapper = GWT.create( PersonMapper.class );

        String json = mapper.write( new Person( "John", "Doe" ) );
        GWT.log( json ); // > {"firstName":"John","lastName":"Doe"}

        Person person = mapper.read( json );
        GWT.log( person.getFirstName() + " " + person.getLastName() ); // > John Doe
    }
}
```

With Maven
-------------

```xml
<dependency>
  <groupId>io.github.freddyboucher</groupId>
  <artifactId>gwt-jackson</artifactId>
  <version>VERSION</version>
  <scope>provided</scope>
</dependency>
```

(Starting with release 0.16.0; this fork's source still identifies as `com.github.nmorel.gwtjackson` internally, but Maven Central artifacts are published under `io.github.freddyboucher`. See `RELEASING.md`.)


Server communication
-------------
If you need to communicate with your server using REST/Json payload, you can check these framework which integrates gwt-jackson :

- [RestyGWT](http://resty-gwt.github.io/). Check the [example](examples/restygwt).
- [GWT RequestBuilder](http://www.gwtproject.org/javadoc/latest/com/google/gwt/http/client/RequestBuilder.html). Check
  the [example](examples/hello).

Jackson annotations support
-------------

Some annotations from [jackson-databind](https://github.com/FasterXML/jackson-databind) are also supported, but this dependency is not included by default and must be added to your classpath.

Fields marked `transient` are excluded from auto-detection, same as real Jackson: unless a field is explicitly annotated (e.g. with `@JsonProperty`), or the property is otherwise exposed through an auto-detected getter/setter, it's ignored.

JAXB annotations such as `@XmlTransient` are **not** supported. In real Jackson, these only work when the separate `jackson-module-jaxb-annotations` module is registered on the `ObjectMapper`; plain `jackson-databind` ignores them too, and gwt-jackson has no equivalent of that module.

### jackson-annotations

- `@JsonAutoDetect`
- `@JsonIgnore`
- `@JsonIgnoreProperties`
- `@JsonIgnoreType`
- `@JsonPropertyOrder`
- `@JsonProperty`
- `@JsonManagedReference` and `@JsonBackReference`
- `@JsonTypeInfo`, `@JsonSubTypes` and `@JsonTypeName` *(partial support: of `JsonTypeInfo.As`, only `PROPERTY`, `WRAPPER_OBJECT` and `WRAPPER_ARRAY` are supported, not `EXTERNAL_PROPERTY`, `EXISTING_PROPERTY` or `NOTHING`; of `JsonTypeInfo.Id`, only `CLASS`, `MINIMAL_CLASS` and `NAME` are supported, not `NONE`, `CUSTOM`, `DEDUCTION` or `SIMPLE_NAME`)*
- `@JsonCreator`
- `@JsonIdentityInfo` and `@JsonIdentityReference`
- `@JsonFormat` *(partial support: only supported on date types, and only the `shape`, `pattern` and `timezone` properties; `timezone` is limited to offsets or `Z`)*
- `@JsonValue`
- `@JsonAnyGetter` and `@JsonAnySetter`
- `@JsonUnwrapped` *(partial support: only supported for serialization)*
- `@JsonInclude`
- `@JsonRawValue`
- `@JsonRootName`

### jackson-databind

- `@JsonDeserialize` *(partial support: the `as`, `keyAs` and `contentAs` attributes are supported on properties only, not on classes or constructor parameters; the `builder` attribute is also supported for Builder-pattern deserialization, but the builder's setter methods must be explicitly annotated with `@JsonProperty` and its build method must be named `build()` — `@JsonPOJOBuilder` naming-convention customization is not supported)*

Copyright and license
-------------

Copyright 2014 Nicolas Morel under the [Apache 2.0 license](LICENSE).

