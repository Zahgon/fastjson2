package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.util.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.function.Function;
import java.util.function.Supplier;
import static com.alibaba.fastjson2.JSONB.Constants.*;
import static com.alibaba.fastjson2.util.JDKUtils.UNSAFE;
import static com.alibaba.fastjson2.util.TypeUtils.CLASS_JSON_OBJECT_1x;

public final class ObjectReaderImplMap implements ObjectReader {

    static final Function ENUM_MAP_BUILDER = e -> new EnumMap((Map) e);

    static Function UNSAFE_OBJECT_CREATOR;

    static final Class CLASS_SINGLETON_MAP = Collections.singletonMap(1, 1).getClass();

    static final Class CLASS_EMPTY_MAP = Collections.EMPTY_MAP.getClass();

    static final Class CLASS_EMPTY_SORTED_MAP = Collections.emptySortedMap().getClass();

    static final Class CLASS_EMPTY_NAVIGABLE_MAP = Collections.emptyNavigableMap().getClass();

    static final Class CLASS_UNMODIFIABLE_MAP = Collections.unmodifiableMap(Collections.emptyMap()).getClass();

    static final Class CLASS_UNMODIFIABLE_SORTED_MAP = Collections.unmodifiableSortedMap(Collections.emptySortedMap()).getClass();

    static final Class CLASS_UNMODIFIABLE_NAVIGABLE_MAP = Collections.unmodifiableNavigableMap(Collections.emptyNavigableMap()).getClass();

    public static final ObjectReaderImplMap INSTANCE = new ObjectReaderImplMap(null, HashMap.class, HashMap.class, 0, null);

    public static final ObjectReaderImplMap INSTANCE_OBJECT = new ObjectReaderImplMap(null, JSONObject.class, JSONObject.class, 0, null);

    final Type fieldType;

    final Class mapType;

    final long mapTypeHash;

    final Class instanceType;

    final long features;

    final Function builder;

    Object mapSingleton;

    volatile boolean instanceError;

    public static ObjectReader of(Type fieldType, Class mapType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ObjectReaderImplMap(Class mapClass, long features, Object mapSingleton) {
        this(mapClass, mapClass, mapClass, features, null);
        this.mapSingleton = mapSingleton;
    }

    ObjectReaderImplMap(Type fieldType, Class mapType, Class instanceType, long features, Function builder) {
        this.fieldType = fieldType;
        this.mapType = mapType;
        this.mapTypeHash = Fnv.hashCode64(TypeUtils.getTypeName(mapType));
        this.instanceType = instanceType;
        this.features = features;
        this.builder = builder;
    }

    @Override
    public Class getObjectClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Function getBuildFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object createInstance(long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object createInstance(Map map, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName1, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Function createObjectSupplier(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class ObjectCreatorUF implements Function {

        final Class objectClass;

        final Field map;

        final long mapOffset;

        ObjectCreatorUF(Class objectClass) {
            this.objectClass = objectClass;
            try {
                map = objectClass.getDeclaredField("map");
            } catch (NoSuchFieldException e) {
                throw new JSONException("field map not found", e);
            }
            mapOffset = UNSAFE.objectFieldOffset(map);
        }

        @Override
        public Object apply(Object map) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
