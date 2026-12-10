/*
 * Copyright 2013 Nicolas Morel
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.github.nmorel.gwtjackson.jdk8.rebind;

import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;

import com.github.nmorel.gwtjackson.client.AbstractConfiguration;
import com.github.nmorel.gwtjackson.jdk8.client.deser.OptionalDoubleJsonDeserializer;
import com.github.nmorel.gwtjackson.jdk8.client.deser.OptionalIntJsonDeserializer;
import com.github.nmorel.gwtjackson.jdk8.client.deser.OptionalJsonDeserializer;
import com.github.nmorel.gwtjackson.jdk8.client.deser.OptionalLongJsonDeserializer;
import com.github.nmorel.gwtjackson.jdk8.client.ser.OptionalDoubleJsonSerializer;
import com.github.nmorel.gwtjackson.jdk8.client.ser.OptionalIntJsonSerializer;
import com.github.nmorel.gwtjackson.jdk8.client.ser.OptionalJsonSerializer;
import com.github.nmorel.gwtjackson.jdk8.client.ser.OptionalLongJsonSerializer;

/**
 * Configuration for the types of {@code jackson-datatype-jdk8}: {@link Optional}, {@link OptionalInt},
 * {@link OptionalLong} and {@link OptionalDouble}.
 */
public class Jdk8Configuration extends AbstractConfiguration {

    @Override
    protected void configure() {
        type( Optional.class ).serializer( OptionalJsonSerializer.class ).deserializer( OptionalJsonDeserializer.class );
        type( OptionalInt.class ).serializer( OptionalIntJsonSerializer.class ).deserializer( OptionalIntJsonDeserializer.class );
        type( OptionalLong.class ).serializer( OptionalLongJsonSerializer.class ).deserializer( OptionalLongJsonDeserializer.class );
        type( OptionalDouble.class ).serializer( OptionalDoubleJsonSerializer.class ).deserializer( OptionalDoubleJsonDeserializer.class );
    }
}
