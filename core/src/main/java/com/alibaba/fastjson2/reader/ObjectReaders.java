package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.TypeReference;
import com.alibaba.fastjson2.function.*;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.*;

public class ObjectReaders {

    public static <T> ObjectReader<T> of(Supplier<T> defaultCreator, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> of(Class<T> objectClass, Supplier<T> defaultCreator, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> ofString(Function<String, T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> ofInt(IntFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> ofLong(LongFunction<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> fromCharArray(Function<char[], Object> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> fromByteArray(Function<byte[], Object> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> fromShortArray(Function<short[], Object> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> fromIntArray(Function<int[], Object> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> fromLongArray(Function<long[], Object> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> fromFloatArray(Function<float[], Object> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> fromDoubleArray(Function<double[], Object> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> fromBigDecimal(Function<BigDecimal, Object> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> objectReader(Class<T> objectClass, Supplier<T> defaultCreator, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> ofReflect(Class<T> objectType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> of(Class<T> objectType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> ObjectReader<T> objectReader(Function<Map<Long, Object>, T> creator, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FieldReader fieldReader(String fieldName, Class fieldClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FieldReader fieldReader(String fieldName, Type fieldType, Class fieldClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldReader fieldReaderBool(String fieldName, ObjBoolConsumer<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldReader fieldReaderByte(String fieldName, ObjByteConsumer<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldReader fieldReaderShort(String fieldName, ObjShortConsumer<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldReader fieldReaderInt(String fieldName, ObjIntConsumer<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldReader fieldReaderLong(String fieldName, ObjLongConsumer<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldReader fieldReaderChar(String fieldName, ObjCharConsumer<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldReader fieldReaderFloat(String fieldName, ObjFloatConsumer<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldReader fieldReaderDouble(String fieldName, ObjDoubleConsumer<T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldReader fieldReaderString(String fieldName, BiConsumer<T, String> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldReader fieldReader(String fieldName, Class<V> fieldClass, BiConsumer<T, V> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldReader fieldReader(String fieldName, Type fieldType, Class<V> fieldClass, BiConsumer<T, V> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldReader fieldReader(String fieldName, Type fieldType, BiConsumer<T, V> consumer, ObjectReader<V> fieldObjectReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldReader fieldReaderList(String fieldName, Type itemType, Supplier<List<V>> listCreator, BiConsumer<T, List<V>> function, ObjectReader<V> itemObjectReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldReader fieldReaderList(String fieldName, Type itemType, Supplier<List<V>> listCreator, BiConsumer<T, List<V>> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> FieldReader fieldReaderListStr(String fieldName, BiConsumer<T, List<String>> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T, V> FieldReader fieldReaderList(String fieldName, Type itemType, BiConsumer<T, List<V>> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.34
     */
    public static <T, M extends Map> FieldReader fieldReaderMap(String fieldName, Class<M> mapClass, Type keyType, Type valueType, BiConsumer<T, M> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FieldReader fieldReaderWithField(String fieldName, Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FieldReader fieldReaderWithField(String name, Class objectClass, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FieldReader fieldReaderWithMethod(String name, Class objectClass, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
