package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.filter.*;
import com.alibaba.fastjson2.util.*;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.temporal.Temporal;
import java.util.*;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;
import static com.alibaba.fastjson2.util.JDKUtils.UNSAFE;
import static com.alibaba.fastjson2.util.TypeUtils.CLASS_JSON_OBJECT_1x;

public final class ObjectWriterImplMap extends ObjectWriterPrimitiveImpl {

    static final byte[] TYPE_NAME_JSONObject1O = JSONB.toBytes("JO10");

    static final long TYPE_HASH_JSONObject1O = Fnv.hashCode64("JO10");

    static final ObjectWriterImplMap INSTANCE = new ObjectWriterImplMap(String.class, Object.class, JSONObject.class, JSONObject.class, 0);

    static final ObjectWriterImplMap INSTANCE_1x;

    static {
        if (CLASS_JSON_OBJECT_1x == null) {
            INSTANCE_1x = null;
        } else {
            INSTANCE_1x = new ObjectWriterImplMap(String.class, Object.class, CLASS_JSON_OBJECT_1x, CLASS_JSON_OBJECT_1x, 0);
        }
    }

    final Type objectType;

    final Class objectClass;

    final Type keyType;

    final Type valueType;

    final String format;

    final boolean valueTypeRefDetect;

    volatile ObjectWriter keyWriter;

    volatile ObjectWriter valueWriter;

    final byte[] jsonbTypeInfo;

    final long typeNameHash;

    final long features;

    // fastjson 1 JSONObject
    final boolean jsonObject1;

    final Field jsonObject1InnerMap;

    final long jsonObject1InnerMapOffset;

    final char[] typeInfoUTF16;

    final byte[] typeInfoUTF8;

    final boolean contentAs;

    public ObjectWriterImplMap(Class objectClass, long features) {
        this(null, null, objectClass, objectClass, features);
    }

    public ObjectWriterImplMap(Type keyType, Type valueType, Class objectClass, Type objectType, long features) {
        this(keyType, valueType, null, objectClass, objectType, features);
    }

    public ObjectWriterImplMap(Type keyType, Type valueType, String format, Class objectClass, Type objectType, long features) {
        this.keyType = keyType;
        this.valueType = valueType;
        this.format = format;
        this.objectClass = objectClass;
        this.objectType = objectType;
        this.features = features;
        if (valueType == null) {
            this.valueTypeRefDetect = true;
        } else {
            this.valueTypeRefDetect = !ObjectWriterProvider.isNotReferenceDetect(TypeUtils.getClass(valueType));
        }
        contentAs = (features & FieldInfo.CONTENT_AS) != 0;
        String typeName = TypeUtils.getTypeName(objectClass);
        String typeInfoStr = "\"@type\":\"" + objectClass.getName() + "\"";
        this.typeInfoUTF16 = typeInfoStr.toCharArray();
        this.typeInfoUTF8 = typeInfoStr.getBytes(StandardCharsets.UTF_8);
        jsonObject1 = "JO1".equals(typeName);
        this.jsonbTypeInfo = JSONB.toBytes(typeName);
        this.typeNameHash = Fnv.hashCode64(typeName);
        long jsonObject1InnerMapOffset = -1;
        if (jsonObject1) {
            jsonObject1InnerMap = BeanUtils.getDeclaredField(objectClass, "map");
            if (jsonObject1InnerMap != null) {
                jsonObject1InnerMap.setAccessible(true);
                jsonObject1InnerMapOffset = UNSAFE.objectFieldOffset(jsonObject1InnerMap);
            }
        } else {
            jsonObject1InnerMap = null;
        }
        this.jsonObject1InnerMapOffset = jsonObject1InnerMapOffset;
    }

    public static ObjectWriterImplMap of(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriterImplMap of(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriterImplMap of(Type type, Class defineClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriterImplMap of(Type type, String format, Class defineClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeArrayMappingJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isWriteAsString(Object val, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String mapKeyToString(Object key, JSONWriter jsonWriter, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String writeMapKey(Object key, JSONWriter jsonWriter, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean writeTypeInfo(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeWithFilter(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
