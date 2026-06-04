package com.alibaba.fastjson;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.modules.ObjectReaderModule;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;

public class Fastjson1xReaderModule implements ObjectReaderModule {

    final ObjectReaderProvider provider;

    public Fastjson1xReaderModule(ObjectReaderProvider provider) {
        this.provider = provider;
    }

    @Override
    public ObjectReader getObjectReader(ObjectReaderProvider provider, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class JSONImpl implements ObjectReader {

        @Override
        public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object createInstance(Collection collection, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
