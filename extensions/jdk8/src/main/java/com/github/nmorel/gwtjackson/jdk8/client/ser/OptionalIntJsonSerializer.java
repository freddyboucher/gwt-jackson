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

package com.github.nmorel.gwtjackson.jdk8.client.ser;

import java.util.OptionalInt;

import com.github.nmorel.gwtjackson.client.JsonSerializationContext;
import com.github.nmorel.gwtjackson.client.JsonSerializer;
import com.github.nmorel.gwtjackson.client.JsonSerializerParameters;
import com.github.nmorel.gwtjackson.client.stream.JsonWriter;

/**
 * Default {@link JsonSerializer} implementation for {@link OptionalInt}.
 *
 * @author Nicolas Morel
 */
public final class OptionalIntJsonSerializer extends JsonSerializer<OptionalInt> {

    private static final OptionalIntJsonSerializer INSTANCE = new OptionalIntJsonSerializer();

    public static OptionalIntJsonSerializer getInstance() {
        return INSTANCE;
    }

    private OptionalIntJsonSerializer() { }

    @Override
    protected boolean isAbsent( OptionalInt value ) {
        return null == value || !value.isPresent();
    }

    @Override
    protected void doSerialize( JsonWriter writer, OptionalInt value, JsonSerializationContext ctx, JsonSerializerParameters params ) {
        if ( value.isPresent() ) {
            writer.value( (long) value.getAsInt() );
        } else if ( writer.getSerializeNulls() ) {
            writer.nullValue();
        } else {
            writer.setSerializeNulls( true );
            writer.nullValue();
            writer.setSerializeNulls( false );
        }
    }
}
