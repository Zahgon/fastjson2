package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.function.BiFunction;

class JSONPathTyped extends JSONPath {

    final JSONPath jsonPath;

    final Type type;

    protected JSONPathTyped(JSONPath jsonPath, Type type) {
        super(jsonPath.path, jsonPath.features);
        this.type = type;
        this.jsonPath = jsonPath;
    }

    @Override
    public JSONPath getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object extract(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String extractScalar(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(Object object, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(Object object, Object value, JSONReader.Feature... readerFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCallback(Object object, BiFunction callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInt(Object object, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLong(Object object, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONPath of(JSONPath jsonPath, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
