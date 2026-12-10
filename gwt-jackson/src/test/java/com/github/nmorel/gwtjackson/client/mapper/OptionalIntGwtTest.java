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

package com.github.nmorel.gwtjackson.client.mapper;

import com.github.nmorel.gwtjackson.client.GwtJacksonTestCase;
import com.github.nmorel.gwtjackson.client.JsonSerializationContext;
import com.github.nmorel.gwtjackson.client.ObjectMapper;
import com.github.nmorel.gwtjackson.shared.ObjectMapperTester;
import com.github.nmorel.gwtjackson.shared.mapper.OptionalIntTester;
import com.github.nmorel.gwtjackson.shared.mapper.OptionalIntTester.BeanWithOptionalInt;
import com.google.gwt.core.client.GWT;

public class OptionalIntGwtTest extends GwtJacksonTestCase {

    public interface BeanWithOptionalIntMapper extends ObjectMapper<BeanWithOptionalInt>, ObjectMapperTester<BeanWithOptionalInt> {
        BeanWithOptionalIntMapper INSTANCE = GWT.create( BeanWithOptionalIntMapper.class );
    }

    private OptionalIntTester tester = OptionalIntTester.INSTANCE;

    public void testSerialize() {
        tester.testSerialize( BeanWithOptionalIntMapper.INSTANCE );
    }

    public void testSerializeWithNonNullSerialization() {
        tester.testSerializeWithNonNullSerialization( createWriter( BeanWithOptionalIntMapper.INSTANCE, JsonSerializationContext
                .builder().serializeNulls( false ).build() ) );
    }

    public void testDeserialize() {
        tester.testDeserialize( BeanWithOptionalIntMapper.INSTANCE );
    }
}
