package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.support.LambdaMiscCodec;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class GuavaSupport {

    static Class CLASS_IMMUTABLE_MAP;

    static Class CLASS_IMMUTABLE_LIST;

    static Class CLASS_IMMUTABLE_SET;

    static Class CLASS_ARRAYLIST_MULTI_MAP;

    static Supplier FUNC_IMMUTABLE_MAP_OF_0;

    static BiFunction FUNC_IMMUTABLE_MAP_OF_1;

    static Function FUNC_IMMUTABLE_MAP_COPY_OF;

    static Supplier FUNC_IMMUTABLE_LIST_OF_0;

    static Function FUNC_IMMUTABLE_LIST_OF_1;

    static Function FUNC_IMMUTABLE_LIST_COPY_OF;

    static Supplier FUNC_IMMUTABLE_SET_OF_0;

    static Function FUNC_IMMUTABLE_SET_OF_1;

    static Function FUNC_IMMUTABLE_SET_COPY_OF;

    static Supplier FUNC_ARRAYLIST_MULTI_MAP_CREATE;

    static Method METHOD_ARRAYLIST_MULTI_MAP_PUT_ALL;

    static volatile boolean METHOD_ARRAYLIST_MULTI_MAP_ERROR;

    static BiFunction FUNC_SINGLETON_IMMUTABLE_BIMAP;

    public static Function immutableListConverter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function immutableSetConverter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function immutableMapConverter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function singletonBiMapConverter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class ImmutableSetConvertFunction implements Function {

        @Override
        public Object apply(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ImmutableListConvertFunction implements Function {

        @Override
        public Object apply(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static ObjectWriter createAsMapWriter(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class AsMapWriter implements ObjectWriter {

        final Class objectClass;

        final String typeName;

        final long typeNameHash;

        final Function asMap;

        protected byte[] typeNameJSONB;

        public AsMapWriter(Class objectClass) {
            this.objectClass = objectClass;
            this.typeName = TypeUtils.getTypeName(objectClass);
            this.typeNameHash = Fnv.hashCode64(typeName);
            try {
                Method method = objectClass.getMethod("asMap");
                asMap = LambdaMiscCodec.createFunction(method);
            } catch (NoSuchMethodException e) {
                throw new JSONException("create Guava AsMapWriter error", e);
            }
        }

        @Override
        public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Function createConvertFunction(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class ArrayListMultimapConvertFunction implements Function {

        final Supplier method;

        final Method putAllMethod;

        public ArrayListMultimapConvertFunction(Supplier method, Method putAllMethod) {
            this.method = method;
            this.putAllMethod = putAllMethod;
        }

        @Override
        public Object apply(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class SingletonImmutableBiMapConvertFunction implements Function {

        @Override
        public Object apply(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ImmutableSingletonMapConvertFunction implements Function {

        @Override
        public Object apply(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
