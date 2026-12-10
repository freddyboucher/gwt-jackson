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

import java.util.OptionalInt;

import com.github.nmorel.gwtjackson.client.JsonDeserializationContext;
import com.github.nmorel.gwtjackson.client.JsonDeserializer;
import com.github.nmorel.gwtjackson.client.JsonDeserializerParameters;
import com.github.nmorel.gwtjackson.client.stream.JsonReader;
import com.github.nmorel.gwtjackson.client.stream.JsonToken;

/**
 * Default {@link JsonDeserializer} implementation for {@link OptionalInt}.
 *
 * @author Nicolas Morel
 */
public final class OptionalIntJsonDeserializer extends JsonDeserializer<OptionalInt> {

    private static final OptionalIntJsonDeserializer INSTANCE = new OptionalIntJsonDeserializer();

    public static OptionalIntJsonDeserializer getInstance() {
        return INSTANCE;
    }

    private OptionalIntJsonDeserializer() { }

    @Override
    protected OptionalInt deserializeNullValue( JsonReader reader, JsonDeserializationContext ctx, JsonDeserializerParameters params ) {
        reader.skipValue();
        return OptionalInt.empty();
    }

    @Override
    public OptionalInt doDeserialize( JsonReader reader, JsonDeserializationContext ctx, JsonDeserializerParameters params ) {
        if ( JsonToken.NUMBER.equals( reader.peek() ) ) {
            return OptionalInt.of( reader.nextInt() );
        } else {
            return OptionalInt.of( Integer.parseInt( reader.nextString() ) );
        }
    }
}
