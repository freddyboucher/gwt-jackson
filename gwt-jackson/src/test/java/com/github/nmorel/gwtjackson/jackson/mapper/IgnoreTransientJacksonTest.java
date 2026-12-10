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

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.github.nmorel.gwtjackson.jackson.AbstractJacksonTest;
import com.github.nmorel.gwtjackson.shared.mapper.IgnoreTransientTester;
import com.github.nmorel.gwtjackson.shared.mapper.IgnoreTransientTester.IgnoreTransientBean;
import org.junit.Test;

/**
 * @author Nicolas Morel
 */
public class IgnoreTransientJacksonTest extends AbstractJacksonTest {

    @Test
    public void testDeserializeValue() {
        objectMapper.configure( DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false );
        IgnoreTransientTester.INSTANCE.testDeserializeValue( createReader( IgnoreTransientBean.class ) );
    }

    @Test
    public void testSerializeValue() {
        IgnoreTransientTester.INSTANCE.testSerializeValue( createWriter( IgnoreTransientBean.class ) );
    }
}
