gwt-jackson is a JSON parser for [GWT](http://www.gwtproject.org/). It uses [Jackson 2.x annotations](https://github.com/FasterXML/jackson-annotations) to customize the serialization/deserialization process.

Most of the [Jackson 2.x annotations](https://github.com/FasterXML/jackson-annotations) are supported. You can find an up-to-date list [here](#jackson-annotations-support).
You can also find a lot of use cases in the [tests](gwt-jackson/src/test/java/com/github/nmorel/gwtjackson).

Jackson 1.x annotations (`org.codehaus.jackson.*`) are not supported.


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
  <groupId>com.github.nmorel.gwtjackson</groupId>
  <artifactId>gwt-jackson</artifactId>
  <version>0.16.0-SNAPSHOT</version>
  <scope>provided</scope>
</dependency>
```


Server communication
-------------
If you need to communicate with your server using REST/Json payload, you can check these framework which integrates gwt-jackson :

- [RestyGWT](http://resty-gwt.github.io/). Check the [example](examples/restygwt).
- [GWT RequestBuilder](http://www.gwtproject.org/javadoc/latest/com/google/gwt/http/client/RequestBuilder.html). Check
  the [example](examples/hello).

Jackson annotations support
-------------

Some annotations from [jackson-databind](https://github.com/FasterXML/jackson-databind) are also supported, but this dependency is not included by default and must be added to your classpath.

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

