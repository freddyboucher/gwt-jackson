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

package com.github.nmorel.gwtjackson.jdk8.client.deser;

import java.util.OptionalDouble;

import com.github.nmorel.gwtjackson.client.JsonDeserializationContext;
import com.github.nmorel.gwtjackson.client.JsonDeserializer;
import com.github.nmorel.gwtjackson.client.JsonDeserializerParameters;
import com.github.nmorel.gwtjackson.client.stream.JsonReader;

/**
 * Default {@link JsonDeserializer} implementation for {@link OptionalDouble}.
 *
 * @author Nicolas Morel
 */
public final class OptionalDoubleJsonDeserializer extends JsonDeserializer<OptionalDouble> {

    private static final OptionalDoubleJsonDeserializer INSTANCE = new OptionalDoubleJsonDeserializer();

    public static OptionalDoubleJsonDeserializer getInstance() {
        return INSTANCE;
    }

    private OptionalDoubleJsonDeserializer() { }

    @Override
    protected OptionalDouble deserializeNullValue( JsonReader reader, JsonDeserializationContext ctx, JsonDeserializerParameters params ) {
        reader.skipValue();
        return OptionalDouble.empty();
    }

    @Override
    public OptionalDouble doDeserialize( JsonReader reader, JsonDeserializationContext ctx, JsonDeserializerParameters params ) {
        return OptionalDouble.of( reader.nextDouble() );
    }
}
