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

import java.util.OptionalInt;

import com.github.nmorel.gwtjackson.shared.AbstractTester;
import com.github.nmorel.gwtjackson.shared.ObjectReaderTester;
import com.github.nmorel.gwtjackson.shared.ObjectWriterTester;

public final class OptionalIntTester extends AbstractTester {

    public static class BeanWithOptionalInt {
        public String string;
        public OptionalInt emptyOptionalInt;
        public OptionalInt optionalInt;
    }

    public static final OptionalIntTester INSTANCE = new OptionalIntTester();

    private OptionalIntTester() {
    }

    public void testSerialize( ObjectWriterTester<BeanWithOptionalInt> writer ) {
        BeanWithOptionalInt bean = new BeanWithOptionalInt();
        bean.string = null;
        bean.emptyOptionalInt = OptionalInt.empty();
        bean.optionalInt = OptionalInt.of( 145 );

        String expected = "{" +
                "\"string\":null," +
                "\"emptyOptionalInt\":null," +
                "\"optionalInt\":145" +
                "}";

        assertEquals( expected, writer.write( bean ) );
    }

    public void testSerializeWithNonNullSerialization( ObjectWriterTester<BeanWithOptionalInt> writer ) {
        BeanWithOptionalInt bean = new BeanWithOptionalInt();
        bean.string = null;
        bean.emptyOptionalInt = OptionalInt.empty();
        bean.optionalInt = OptionalInt.of( 145 );

        String expected = "{" +
                "\"emptyOptionalInt\":null," +
                "\"optionalInt\":145" +
                "}";

        assertEquals( expected, writer.write( bean ) );
    }

    public void testDeserialize( ObjectReaderTester<BeanWithOptionalInt> reader ) {
        String input = "{" +
                "\"string\":\"aString\"," +
                "\"emptyOptionalInt\":null," +
                "\"optionalInt\":145" +
                "}";

        BeanWithOptionalInt bean = reader.read( input );
        assertEquals( "aString", bean.string );
        assertFalse( bean.emptyOptionalInt.isPresent() );
        assertTrue( bean.optionalInt.isPresent() );
        assertEquals( 145, bean.optionalInt.getAsInt() );
    }
}
