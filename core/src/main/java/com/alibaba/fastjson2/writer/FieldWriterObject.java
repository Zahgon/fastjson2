package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.util.BeanUtils;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;
import static com.alibaba.fastjson2.util.BeanUtils.SUPER;

public class FieldWriterObject<T> extends FieldWriter<T> {

    volatile Class initValueClass;

    final boolean unwrapped;

    final boolean array;

    final boolean number;

    protected boolean writeUsing;

    static final AtomicReferenceFieldUpdater<FieldWriterObject, Class> initValueClassUpdater = AtomicReferenceFieldUpdater.newUpdater(FieldWriterObject.class, Class.class, "initValueClass");

    public FieldWriterObject(String name, int ordinal, long features, String format, Locale locale, String label, Type fieldType, Class fieldClass, Field field, Method method, Function function) {
        super(name, ordinal, features, format, locale, label, fieldType, fieldClass, field, method, function);
        this.unwrapped = (features & FieldInfo.UNWRAPPED_MASK) != 0;
        if (fieldClass == Currency.class) {
            this.initValueClass = fieldClass;
            this.initObjectWriter = ObjectWriterImplCurrency.INSTANCE_FOR_FIELD;
        }
        array = fieldClass.isArray() || Collection.class.isAssignableFrom(fieldClass) || fieldClass == AtomicLongArray.class || fieldClass == AtomicIntegerArray.class;
        number = Number.class.isAssignableFrom(fieldClass);
    }

    @Override
    public ObjectWriter getInitWriter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean unwrapped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjectWriter getObjectWriter(JSONWriter jsonWriter, Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final ObjectWriter getObjectWriterVoid(JSONWriter jsonWriter, Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean typeMatch(Class initValueClass, Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ObjectWriter getObjectWriterTypeNotMatch(JSONWriter jsonWriter, Class valueClass) {
        if (Map.class.isAssignableFrom(valueClass)) {
            if (fieldClass.isAssignableFrom(valueClass)) {
                return ObjectWriterImplMap.of(fieldType, valueClass);
            } else {
                return ObjectWriterImplMap.of(valueClass);
            }
        } else {
            ObjectWriter objectWriter = null;
            if (format != null) {
                objectWriter = FieldWriter.getObjectWriter(fieldType, fieldClass, format, null, valueClass);
            }
            if (objectWriter == null) {
                objectWriter = jsonWriter.getObjectWriter(valueClass);
            }
            return objectWriter;
        }
    }

    private ObjectWriter getObjectWriterTypeMatch(JSONWriter jsonWriter, Class valueClass) {
        ObjectWriter objectWriter;
        if (Map.class.isAssignableFrom(valueClass)) {
            if (fieldClass.isAssignableFrom(valueClass)) {
                objectWriter = ObjectWriterImplMap.of(fieldType, valueClass);
            } else {
                objectWriter = ObjectWriterImplMap.of(valueClass);
            }
        } else {
            objectWriter = jsonWriter.getObjectWriter(valueClass);
        }
        initObjectWriterUpdater.compareAndSet(this, null, objectWriter);
        return objectWriter;
    }

    @Override
    public void writeEnumJSONB(JSONWriter jsonWriter, Enum e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean write(JSONWriter jsonWriter, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean writeInternal(JSONWriter jsonWriter, T object) {
        long features = jsonWriter.getFeatures();
        if (!fieldClassSerializable && (features & JSONWriter.Feature.IgnoreNoneSerializable.mask) != 0) {
            return false;
        }
        if (backReference && jsonWriter.containsReference(object)) {
            return false;
        }
        Object value;
        try {
            value = getFieldValue(object);
        } catch (RuntimeException error) {
            if (jsonWriter.isIgnoreErrorGetter()) {
                return false;
            }
            throw error;
        }
        // (features & JSONWriter.Feature.WriteNullNumberAsZero.mask) != 0
        if (value == null) {
            long nullFeatures = JSONWriter.Feature.WriteNulls.mask;
            if (array) {
                nullFeatures |= WriteNullListAsEmpty.mask;
                nullFeatures |= NullAsDefaultValue.mask;
            } else if (number) {
                nullFeatures |= WriteNullNumberAsZero.mask;
                nullFeatures |= NullAsDefaultValue.mask;
            } else if (fieldClass == Boolean.class) {
                nullFeatures |= WriteNullBooleanAsFalse.mask;
                nullFeatures |= NullAsDefaultValue.mask;
            } else if (fieldClass == String.class) {
                nullFeatures |= WriteNullStringAsEmpty.mask;
                nullFeatures |= NullAsDefaultValue.mask;
            } else {
                nullFeatures |= NullAsDefaultValue.mask;
            }
            if ((features & nullFeatures) == 0) {
                return false;
            }
            writeFieldName(jsonWriter);
            if (array) {
                jsonWriter.writeArrayNull();
            } else if (number) {
                if (fieldClass == Float.class || fieldClass == Double.class || fieldClass == BigDecimal.class) {
                    jsonWriter.writeDecimalNull();
                } else if (fieldClass == Long.class) {
                    jsonWriter.writeInt64Null(features);
                } else {
                    jsonWriter.writeNumberNull();
                }
            } else if (fieldClass == Appendable.class || fieldClass == StringBuffer.class || fieldClass == StringBuilder.class) {
                jsonWriter.writeStringNull();
            } else if ((fieldClass == Boolean.class || fieldClass == AtomicBoolean.class)) {
                jsonWriter.writeBooleanNull();
            } else {
                jsonWriter.writeObjectNull(fieldClass);
            }
            return true;
        }
        if (value == object) {
            if (fieldClass == Throwable.class && field != null && field.getDeclaringClass() == Throwable.class) {
                return false;
            }
        }
        if ((features & JSONWriter.Feature.IgnoreNoneSerializable.mask) != 0 && !(value instanceof Serializable)) {
            return false;
        }
        if ((features & JSONWriter.Feature.IgnoreEmpty.mask) != 0) {
            if ((value instanceof Collection) && ((Collection<?>) value).isEmpty()) {
                return false;
            }
            if ((value instanceof Map) && ((Map<?, ?>) value).isEmpty()) {
                return false;
            }
        }
        boolean refDetect = jsonWriter.isRefDetect(value);
        if (refDetect) {
            if (value == object) {
                writeFieldName(jsonWriter);
                jsonWriter.writeReference("..");
                return true;
            }
            String refPath = jsonWriter.setPath(this, value);
            if (refPath != null) {
                writeFieldName(jsonWriter);
                jsonWriter.writeReference(refPath);
                jsonWriter.popPath(value);
                return true;
            }
        } else if (fieldName.startsWith("this$")) {
            return false;
        }
        Class<?> valueClass = value.getClass();
        if (valueClass == byte[].class) {
            writeBinary(jsonWriter, (byte[]) value);
            return true;
        }
        ObjectWriter valueWriter = getObjectWriter(jsonWriter, valueClass);
        if (valueWriter == null) {
            throw new JSONException("get objectWriter error : " + valueClass);
        }
        if (unwrapped && writeWithUnwrapped(jsonWriter, value, features, refDetect, valueWriter)) {
            return true;
        }
        writeFieldName(jsonWriter);
        boolean jsonb = jsonWriter.jsonb;
        if ((this.features & JSONWriter.Feature.BeanToArray.mask) != 0) {
            if (jsonb) {
                valueWriter.writeArrayMappingJSONB(jsonWriter, value, fieldName, fieldType, this.features);
            } else {
                valueWriter.writeArrayMapping(jsonWriter, value, fieldName, fieldType, this.features);
            }
        } else {
            if (jsonb) {
                valueWriter.writeJSONB(jsonWriter, value, fieldName, fieldType, this.features);
            } else {
                valueWriter.write(jsonWriter, value, fieldName, fieldType, this.features);
            }
        }
        if (refDetect) {
            jsonWriter.popPath(value);
        }
        return true;
    }

    protected final boolean writeWithUnwrapped(JSONWriter jsonWriter, Object value, long features, boolean refDetect, ObjectWriter valueWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeValue(JSONWriter jsonWriter, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
