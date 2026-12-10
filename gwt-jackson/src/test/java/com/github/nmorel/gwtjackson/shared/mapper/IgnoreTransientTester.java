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

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.nmorel.gwtjackson.shared.AbstractTester;
import com.github.nmorel.gwtjackson.shared.ObjectReaderTester;
import com.github.nmorel.gwtjackson.shared.ObjectWriterTester;

/**
 * @author Nicolas Morel
 */
public final class IgnoreTransientTester extends AbstractTester {

    @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
    @JsonPropertyOrder(alphabetic = true)
    public static class IgnoreTransientBean {

        private transient String ignoredTransient;

        @JsonProperty
        private transient String explicitTransient;

        private String string;
    }

    public static final IgnoreTransientTester INSTANCE = new IgnoreTransientTester();

    private IgnoreTransientTester() {
    }

    public void testDeserializeValue( ObjectReaderTester<IgnoreTransientBean> reader ) {

        String input = "{" +
                "\"explicitTransient\":\"anExplicitTransient\"," +
                "\"ignoredTransient\":\"shouldBeIgnored\"," +
                "\"string\":\"aString\"" +
                "}";

        IgnoreTransientBean bean = reader.read( input );
        assertNotNull( bean );

        assertEquals( "aString", bean.string );
        assertEquals( "anExplicitTransient", bean.explicitTransient );
        assertNull( bean.ignoredTransient );
    }

    public void testSerializeValue( ObjectWriterTester<IgnoreTransientBean> writer ) {
        IgnoreTransientBean bean = new IgnoreTransientBean();
        bean.string = "aString";
        bean.explicitTransient = "anExplicitTransient";
        bean.ignoredTransient = "shouldBeIgnored";

        String expected = "{" +
                "\"explicitTransient\":\"anExplicitTransient\"," +
                "\"string\":\"aString\"" +
                "}";

        assertEquals( expected, writer.write( bean ) );
    }
}
