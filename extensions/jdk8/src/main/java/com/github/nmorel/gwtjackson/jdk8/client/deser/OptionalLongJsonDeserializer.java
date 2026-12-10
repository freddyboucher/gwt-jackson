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

import java.util.OptionalLong;

import com.github.nmorel.gwtjackson.client.JsonDeserializationContext;
import com.github.nmorel.gwtjackson.client.JsonDeserializer;
import com.github.nmorel.gwtjackson.client.JsonDeserializerParameters;
import com.github.nmorel.gwtjackson.client.stream.JsonReader;

/**
 * Default {@link JsonDeserializer} implementation for {@link OptionalLong}.
 *
 * @author Nicolas Morel
 */
public final class OptionalLongJsonDeserializer extends JsonDeserializer<OptionalLong> {

    private static final OptionalLongJsonDeserializer INSTANCE = new OptionalLongJsonDeserializer();

    public static OptionalLongJsonDeserializer getInstance() {
        return INSTANCE;
    }

    private OptionalLongJsonDeserializer() { }

    @Override
    protected OptionalLong deserializeNullValue( JsonReader reader, JsonDeserializationContext ctx, JsonDeserializerParameters params ) {
        reader.skipValue();
        return OptionalLong.empty();
    }

    @Override
    public OptionalLong doDeserialize( JsonReader reader, JsonDeserializationContext ctx, JsonDeserializerParameters params ) {
        return OptionalLong.of( reader.nextLong() );
    }
}
