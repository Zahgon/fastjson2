package com.alibaba.fastjson2.internal.asm;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.annotation.JSONType;
import com.alibaba.fastjson2.function.*;
import com.alibaba.fastjson2.reader.*;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.*;
import com.alibaba.fastjson2.writer.*;
import com.alibaba.fastjson2.writer.FieldWriter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.*;
import java.util.function.ObjLongConsumer;

public final class ASMUtils {

    public static final String TYPE_UNSAFE_UTILS = JDKUtils.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_ADAPTER = ObjectWriterAdapter.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_1 = ObjectWriter1.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_2 = ObjectWriter2.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_3 = ObjectWriter3.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_4 = ObjectWriter4.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_5 = ObjectWriter5.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_6 = ObjectWriter6.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_7 = ObjectWriter7.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_8 = ObjectWriter8.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_9 = ObjectWriter9.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_10 = ObjectWriter10.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_11 = ObjectWriter11.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER_12 = ObjectWriter12.class.getName().replace('.', '/');

    public static final String TYPE_FIELD_READE = FieldReader.class.getName().replace('.', '/');

    public static final String TYPE_JSON_READER = JSONReader.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER = ObjectReader.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_ADAPTER = ObjectReaderAdapter.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_1 = ObjectReader1.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_2 = ObjectReader2.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_3 = ObjectReader3.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_4 = ObjectReader4.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_5 = ObjectReader5.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_6 = ObjectReader6.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_7 = ObjectReader7.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_8 = ObjectReader8.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_9 = ObjectReader9.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_10 = ObjectReader10.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_11 = ObjectReader11.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_12 = ObjectReader12.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_READER_NONE_DEFAULT_CONSTRUCTOR = ObjectReaderNoneDefaultConstructor.class.getName().replace('.', '/');

    public static final String TYPE_BYTE_ARRAY_VALUE_CONSUMER = ByteArrayValueConsumer.class.getName().replace('.', '/');

    public static final String TYPE_CHAR_ARRAY_VALUE_CONSUMER = CharArrayValueConsumer.class.getName().replace('.', '/');

    public static final String TYPE_TYPE_UTILS = TypeUtils.class.getName().replace('.', '/');

    public static final String TYPE_DATE_UTILS = DateUtils.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT_WRITER = ObjectWriter.class.getName().replace('.', '/');

    public static final String TYPE_JSON_WRITER = JSONWriter.class.getName().replace('.', '/');

    public static final String TYPE_JSONB_IO = JSONB.IO.class.getName().replace('.', '/');

    public static final String TYPE_FIELD_WRITER = FieldWriter.class.getName().replace('.', '/');

    public static final String TYPE_IO_UTILS = IOUtils.class.getName().replace('.', '/');

    public static final String TYPE_OBJECT = "java/lang/Object";

    public static final String DESC_FIELD_WRITER = 'L' + FieldWriter.class.getName().replace('.', '/') + ';';

    public static final String DESC_FIELD_WRITER_ARRAY = "[" + DESC_FIELD_WRITER;

    public static final String DESC_FIELD_READER = 'L' + FieldReader.class.getName().replace('.', '/') + ';';

    public static final String DESC_FIELD_READER_ARRAY = "[" + DESC_FIELD_READER;

    public static final String DESC_JSON_READER = 'L' + TYPE_JSON_READER + ';';

    public static final String DESC_JSON_WRITER = 'L' + TYPE_JSON_WRITER + ';';

    public static final String DESC_OBJECT_READER = 'L' + TYPE_OBJECT_READER + ';';

    public static final String DESC_OBJECT_READER_ADAPTER = 'L' + TYPE_OBJECT_READER_ADAPTER + ';';

    public static final String DESC_OBJECT_WRITER = 'L' + TYPE_OBJECT_WRITER + ';';

    public static final String DESC_SUPPLIER = "Ljava/util/function/Supplier;";

    public static final String DESC_JSONSCHEMA = 'L' + JSONSchema.class.getName().replace('.', '/') + ';';

    static final Map<MethodInfo, String[]> paramMapping = new HashMap<>();

    static final Map<Class, String> descMapping = new HashMap<>();

    static final Map<Class, String> typeMapping = new HashMap<>();

    static {
        paramMapping.put(new MethodInfo(ParameterizedTypeImpl.class.getName(), "<init>", new String[] { "[Ljava.lang.reflect.Type;", "java.lang.reflect.Type", "java.lang.reflect.Type" }), new String[] { "actualTypeArguments", "ownerType", "rawType" });
        paramMapping.put(new MethodInfo("org.apache.commons.lang3.tuple.Triple", "of", new String[] { "java.lang.Object", "java.lang.Object", "java.lang.Object" }), new String[] { "left", "middle", "right" });
        paramMapping.put(new MethodInfo("org.apache.commons.lang3.tuple.MutableTriple", "<init>", new String[] { "java.lang.Object", "java.lang.Object", "java.lang.Object" }), new String[] { "left", "middle", "right" });
        paramMapping.put(new MethodInfo("org.javamoney.moneta.Money", "<init>", new String[] { "java.math.BigDecimal", "javax.money.CurrencyUnit", "javax.money.MonetaryContext" }), new String[] { "number", "currency", "monetaryContext" });
        paramMapping.put(new MethodInfo("org.javamoney.moneta.Money", "<init>", new String[] { "java.math.BigDecimal", "javax.money.CurrencyUnit" }), new String[] { "number", "currency" });
        descMapping.put(int.class, "I");
        descMapping.put(void.class, "V");
        descMapping.put(boolean.class, "Z");
        descMapping.put(char.class, "C");
        descMapping.put(byte.class, "B");
        descMapping.put(short.class, "S");
        descMapping.put(float.class, "F");
        descMapping.put(long.class, "J");
        descMapping.put(double.class, "D");
        typeMapping.put(int.class, "I");
        typeMapping.put(void.class, "V");
        typeMapping.put(boolean.class, "Z");
        typeMapping.put(char.class, "C");
        typeMapping.put(byte.class, "B");
        typeMapping.put(short.class, "S");
        typeMapping.put(float.class, "F");
        typeMapping.put(long.class, "J");
        typeMapping.put(double.class, "D");
        Class[] classes = new Class[] { String.class, java.util.List.class, java.util.Collection.class, ObjectReader.class, ObjectReader1.class, ObjectReader2.class, ObjectReader3.class, ObjectReader4.class, ObjectReader5.class, ObjectReader6.class, ObjectReader7.class, ObjectReader8.class, ObjectReader9.class, ObjectReader10.class, ObjectReader11.class, ObjectReader12.class, ObjectReaderAdapter.class, FieldReader.class, JSONReader.class, ObjBoolConsumer.class, ObjCharConsumer.class, ObjByteConsumer.class, ObjShortConsumer.class, ObjIntConsumer.class, ObjLongConsumer.class, ObjFloatConsumer.class, ObjDoubleConsumer.class, BiConsumer.class, JDKUtils.class, ObjectWriterAdapter.class, ObjectWriter1.class, ObjectWriter2.class, ObjectWriter3.class, ObjectWriter4.class, ObjectWriter5.class, ObjectWriter6.class, ObjectWriter7.class, ObjectWriter8.class, ObjectWriter9.class, ObjectWriter10.class, ObjectWriter11.class, ObjectWriter12.class, com.alibaba.fastjson2.writer.FieldWriter.class, JSONPathCompilerReflect.SingleNamePathTyped.class, JSONWriter.Context.class, JSONB.class, JSONSchema.class, JSONType.class, java.util.Date.class, java.util.function.Supplier.class };
        for (Class objectType : classes) {
            String type = objectType.getName().replace('.', '/');
            typeMapping.put(objectType, type);
            String desc = 'L' + type + ';';
            descMapping.put(objectType, desc);
        }
        typeMapping.put(JSONWriter.class, TYPE_JSON_WRITER);
        descMapping.put(JSONWriter.class, DESC_JSON_WRITER);
        typeMapping.put(ObjectWriter.class, TYPE_OBJECT_WRITER);
        descMapping.put(ObjectWriter.class, DESC_OBJECT_WRITER);
        descMapping.put(FieldWriter[].class, DESC_FIELD_WRITER_ARRAY);
        descMapping.put(FieldReader[].class, DESC_FIELD_READER_ARRAY);
    }

    public static String type(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final AtomicReference<char[]> descCacheRef = new AtomicReference<>();

    public static String desc(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] lookupParameterNames(AccessibleObject methodOrCtor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class MethodInfo {

        final String className;

        final String methodName;

        final String[] paramTypeNames;

        int hash;

        public MethodInfo(String className, String methodName, String[] paramTypeNames) {
            this.className = className;
            this.methodName = methodName;
            this.paramTypeNames = paramTypeNames;
        }

        public MethodInfo(String className, String methodName, Class[] paramTypes) {
            this.className = className;
            this.methodName = methodName;
            this.paramTypeNames = new String[paramTypes.length];
            for (int i = 0; i < paramTypes.length; i++) {
                paramTypeNames[i] = paramTypes[i].getName();
            }
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
