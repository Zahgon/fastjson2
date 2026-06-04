package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.function.ToByteFunction;
import com.alibaba.fastjson2.function.ToCharFunction;
import com.alibaba.fastjson2.function.ToFloatFunction;
import com.alibaba.fastjson2.function.ToShortFunction;
import com.alibaba.fastjson2.util.ParameterizedTypeImpl;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.List;
import java.util.function.*;

public class ObjectWriters {

    static final ObjectWriterCreator INSTANCE = ObjectWriterCreator.INSTANCE;

    public static ObjectWriter ofReflect(Class objectType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter objectWriter(Class objectType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter objectWriter(Class objectType, FieldWriter... fieldWriters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter<T> of(Class<T> objectType, FieldWriter... fieldWriters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter objectWriter(Class objectType, long features, FieldWriter... fieldWriters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter objectWriter(FieldWriter... fieldWriters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToString(Function<T, String> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToInt(ToIntFunction function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToLong(ToLongFunction function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToByteArray(Function<Object, byte[]> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToShortArray(Function<Object, short[]> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToIntArray(Function<Object, int[]> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToLongArray(Function<Object, long[]> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToCharArray(Function<Object, char[]> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToFloatArray(Function<Object, float[]> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToDoubleArray(Function<Object, double[]> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToBooleanArray(Function<Object, boolean[]> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToBooleanArray(ToIntFunction functionSize, BiFunction<Object, Integer, Boolean> functionGet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToBigDecimal(Function<Object, BigDecimal> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectWriter ofToBooleanArray(ToLongFunction functionSize, BiFunction<Object, Integer, Boolean> functionGet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldWriter fieldWriter(String fieldName, ToLongFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldWriter fieldWriter(String fieldName, ToIntFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldWriter fieldWriter(String fieldName, ToShortFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldWriter fieldWriter(String fieldName, ToByteFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldWriter fieldWriter(String fieldName, ToFloatFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldWriter fieldWriter(String fieldName, ToDoubleFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldWriter fieldWriter(String fieldName, ToCharFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldWriter fieldWriter(String fieldName, Predicate<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldWriter fieldWriter(String fieldName, Function<T, String> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldWriter fieldWriter(String fieldName, Class<V> fieldClass, Function<T, V> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldWriter fieldWriter(String fieldName, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldWriter fieldWriter(String fieldName, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldWriter fieldWriter(Class objectClass, String fieldName, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldWriter fieldWriter(String fieldName, Type fieldType, Class<V> fieldClass, Function<T, V> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldWriter fieldWriterList(String fieldName, Class<V> itemType, Function<T, List<V>> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldWriter fieldWriterListString(String fieldName, Function<T, List<String>> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
