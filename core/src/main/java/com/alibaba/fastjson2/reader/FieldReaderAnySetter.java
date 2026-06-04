package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

class FieldReaderAnySetter<T> extends FieldReaderObject<T> {

    FieldReaderAnySetter(Type fieldType, Class fieldClass, int ordinal, long features, String format, JSONSchema schema, Method method) {
        super("$$any$$", fieldType, fieldClass, ordinal, features, format, null, null, schema, method, null, null);
    }

    @Override
    public ObjectReader getItemObjectReader(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(T object, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void processExtra(JSONReader jsonReader, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void acceptExtra(Object object, String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReadOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readFieldValue(JSONReader jsonReader, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
