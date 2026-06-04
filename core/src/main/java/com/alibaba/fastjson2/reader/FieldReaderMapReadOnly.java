package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

class FieldReaderMapReadOnly<T> extends FieldReaderMap<T> {

    FieldReaderMapReadOnly(String fieldName, Type fieldType, Class fieldClass, int ordinal, long features, String format, JSONSchema schema, Method method, Field field, String arrayToMapKey, BiConsumer arrayToMapDuplicateHandler) {
        super(fieldName, fieldType, fieldClass, ordinal, features, format, null, null, schema, method, field, null, arrayToMapKey, arrayToMapDuplicateHandler);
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

    protected void acceptAny(T object, Object fieldValue, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map getReadOnlyMap(Object object) {
        Map map;
        try {
            map = (Map) propertyAccessor.getObject(object);
        } catch (Exception e) {
            throw new JSONException("set " + fieldName + " error");
        }
        return map;
    }
}
