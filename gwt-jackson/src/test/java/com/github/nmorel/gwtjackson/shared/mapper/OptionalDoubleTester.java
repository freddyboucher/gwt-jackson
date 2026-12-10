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

import java.util.OptionalDouble;

import com.github.nmorel.gwtjackson.shared.AbstractTester;
import com.github.nmorel.gwtjackson.shared.ObjectReaderTester;
import com.github.nmorel.gwtjackson.shared.ObjectWriterTester;

public final class OptionalDoubleTester extends AbstractTester {

    public static class BeanWithOptionalDouble {
        public String string;
        public OptionalDouble emptyOptionalDouble;
        public OptionalDouble optionalDouble;
    }

    public static final OptionalDoubleTester INSTANCE = new OptionalDoubleTester();

    private OptionalDoubleTester() {
    }

    public void testSerialize( ObjectWriterTester<BeanWithOptionalDouble> writer ) {
        BeanWithOptionalDouble bean = new BeanWithOptionalDouble();
        bean.string = null;
        bean.emptyOptionalDouble = OptionalDouble.empty();
        bean.optionalDouble = OptionalDouble.of( 14.5 );

        String expected = "{" +
                "\"string\":null," +
                "\"emptyOptionalDouble\":null," +
                "\"optionalDouble\":14.5" +
                "}";

        assertEquals( expected, writer.write( bean ) );
    }

    public void testSerializeWithNonNullSerialization( ObjectWriterTester<BeanWithOptionalDouble> writer ) {
        BeanWithOptionalDouble bean = new BeanWithOptionalDouble();
        bean.string = null;
        bean.emptyOptionalDouble = OptionalDouble.empty();
        bean.optionalDouble = OptionalDouble.of( 14.5 );

        String expected = "{" +
                "\"emptyOptionalDouble\":null," +
                "\"optionalDouble\":14.5" +
                "}";

        assertEquals( expected, writer.write( bean ) );
    }

    public void testDeserialize( ObjectReaderTester<BeanWithOptionalDouble> reader ) {
        String input = "{" +
                "\"string\":\"aString\"," +
                "\"emptyOptionalDouble\":null," +
                "\"optionalDouble\":14.5" +
                "}";

        BeanWithOptionalDouble bean = reader.read( input );
        assertEquals( "aString", bean.string );
        assertFalse( bean.emptyOptionalDouble.isPresent() );
        assertTrue( bean.optionalDouble.isPresent() );
        assertEquals( 14.5, bean.optionalDouble.getAsDouble(), 0d );
    }
}
