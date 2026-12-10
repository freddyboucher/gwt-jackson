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

import java.util.OptionalDouble;

import com.github.nmorel.gwtjackson.client.JsonSerializationContext;
import com.github.nmorel.gwtjackson.client.JsonSerializer;
import com.github.nmorel.gwtjackson.client.JsonSerializerParameters;
import com.github.nmorel.gwtjackson.client.stream.JsonWriter;

/**
 * Default {@link JsonSerializer} implementation for {@link OptionalDouble}.
 *
 * @author Nicolas Morel
 */
public final class OptionalDoubleJsonSerializer extends JsonSerializer<OptionalDouble> {

    private static final OptionalDoubleJsonSerializer INSTANCE = new OptionalDoubleJsonSerializer();

    public static OptionalDoubleJsonSerializer getInstance() {
        return INSTANCE;
    }

    private OptionalDoubleJsonSerializer() { }

    @Override
    protected boolean isAbsent( OptionalDouble value ) {
        return null == value || !value.isPresent();
    }

    @Override
    protected void doSerialize( JsonWriter writer, OptionalDouble value, JsonSerializationContext ctx, JsonSerializerParameters params ) {
        if ( value.isPresent() ) {
            writer.value( value.getAsDouble() );
        } else if ( writer.getSerializeNulls() ) {
            writer.nullValue();
        } else {
            writer.setSerializeNulls( true );
            writer.nullValue();
            writer.setSerializeNulls( false );
        }
    }
}
