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

package com.github.nmorel.gwtjackson.jackson.mapper;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.github.nmorel.gwtjackson.jackson.AbstractJacksonTest;
import com.github.nmorel.gwtjackson.shared.mapper.OptionalLongTester;
import com.github.nmorel.gwtjackson.shared.mapper.OptionalLongTester.BeanWithOptionalLong;
import org.junit.Ignore;
import org.junit.Test;

public class OptionalLongJacksonTest extends AbstractJacksonTest {

    @Test
    public void testSerialize() {
        OptionalLongTester.INSTANCE.testSerialize( createWriter( BeanWithOptionalLong.class ) );
    }

    @Test
    @Ignore( "jackson does not force the null value" )
    public void testSerializeWithNonNullSerialization() {
        objectMapper.setSerializationInclusion( JsonInclude.Include.NON_NULL );
        OptionalLongTester.INSTANCE.testSerializeWithNonNullSerialization( createWriter( BeanWithOptionalLong.class ) );
    }

    @Test
    public void testDeserialize() {
        OptionalLongTester.INSTANCE.testDeserialize( createReader( BeanWithOptionalLong.class ) );
    }
}
