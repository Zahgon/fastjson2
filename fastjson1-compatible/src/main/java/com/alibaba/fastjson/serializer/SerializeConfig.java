package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.io.IOException;
import java.lang.reflect.Type;

public class SerializeConfig {

    public static final SerializeConfig global = new SerializeConfig(null);

    public static final SerializeConfig globalInstance = global;

    public static final ObjectWriterProvider DEFAULT_PROVIDER = new ObjectWriterProvider(com.alibaba.fastjson.util.TypeUtils.compatibleWithFieldName ? null : com.alibaba.fastjson2.PropertyNamingStrategy.CamelCase1x);

    public final boolean fieldBased;

    public PropertyNamingStrategy propertyNamingStrategy;

    private ObjectWriterProvider provider;

    public static SerializeConfig getGlobalInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SerializeConfig() {
        this(new ObjectWriterProvider());
    }

    public SerializeConfig(ObjectWriterProvider provider) {
        this.fieldBased = false;
        this.provider = provider;
    }

    public SerializeConfig(boolean fieldBased) {
        this.fieldBased = fieldBased;
    }

    public ObjectWriterProvider getProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean put(Type type, ObjectSerializer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsmEnable(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ObjectSerializerAdapter implements ObjectWriter {

        final ObjectSerializer serializer;

        public ObjectSerializerAdapter(ObjectSerializer serializer) {
            this.serializer = serializer;
        }

        @Override
        public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void addFilter(Class<?> clazz, SerializeFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public boolean put(Object type, Object value) {
        return put((Type) type, (ObjectSerializer) value);
    }

    public ObjectSerializer getObjectWriter(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ObjectSerializer get(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ObjectSerializer createJavaBeanSerializer(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configEnumAsJavaBean(Class<? extends Enum>... enumClasses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
