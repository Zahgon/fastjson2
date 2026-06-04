package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONObject;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/**
 * @since 2.0.34
 */
public class MapMultiValueType<T extends Map> implements Type {

    private final Class<T> mapType;

    private final Map<String, Type> valueTypes = new HashMap<>();

    MapMultiValueType(Class<T> mapType, String name, Type type) {
        this.mapType = mapType;
        this.valueTypes.put(name, type);
    }

    MapMultiValueType(Class<T> mapType, Map<String, Type> types) {
        this.mapType = mapType;
        this.valueTypes.putAll(types);
    }

    public Class<T> getMapType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getType(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MapMultiValueType<JSONObject> of(String name, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MapMultiValueType<JSONObject> of(Map<String, Type> types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Map> MapMultiValueType<T> of(Class<T> mapType, String name, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Map> MapMultiValueType<T> of(Class<T> mapType, Map<String, Type> types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
