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

package com.github.nmorel.gwtjackson.shared.mapper;

import java.util.OptionalLong;

import com.github.nmorel.gwtjackson.shared.AbstractTester;
import com.github.nmorel.gwtjackson.shared.ObjectReaderTester;
import com.github.nmorel.gwtjackson.shared.ObjectWriterTester;

public final class OptionalLongTester extends AbstractTester {

    public static class BeanWithOptionalLong {
        public String string;
        public OptionalLong emptyOptionalLong;
        public OptionalLong optionalLong;
    }

    public static final OptionalLongTester INSTANCE = new OptionalLongTester();

    private OptionalLongTester() {
    }

    public void testSerialize( ObjectWriterTester<BeanWithOptionalLong> writer ) {
        BeanWithOptionalLong bean = new BeanWithOptionalLong();
        bean.string = null;
        bean.emptyOptionalLong = OptionalLong.empty();
        bean.optionalLong = OptionalLong.of( 1450000000000L );

        String expected = "{" +
                "\"string\":null," +
                "\"emptyOptionalLong\":null," +
                "\"optionalLong\":1450000000000" +
                "}";

        assertEquals( expected, writer.write( bean ) );
    }

    public void testSerializeWithNonNullSerialization( ObjectWriterTester<BeanWithOptionalLong> writer ) {
        BeanWithOptionalLong bean = new BeanWithOptionalLong();
        bean.string = null;
        bean.emptyOptionalLong = OptionalLong.empty();
        bean.optionalLong = OptionalLong.of( 1450000000000L );

        String expected = "{" +
                "\"emptyOptionalLong\":null," +
                "\"optionalLong\":1450000000000" +
                "}";

        assertEquals( expected, writer.write( bean ) );
    }

    public void testDeserialize( ObjectReaderTester<BeanWithOptionalLong> reader ) {
        String input = "{" +
                "\"string\":\"aString\"," +
                "\"emptyOptionalLong\":null," +
                "\"optionalLong\":1450000000000" +
                "}";

        BeanWithOptionalLong bean = reader.read( input );
        assertEquals( "aString", bean.string );
        assertFalse( bean.emptyOptionalLong.isPresent() );
        assertTrue( bean.optionalLong.isPresent() );
        assertEquals( 1450000000000L, bean.optionalLong.getAsLong() );
    }
}
