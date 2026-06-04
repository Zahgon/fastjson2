package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.*;
import java.util.Arrays;
import java.util.List;
import static com.alibaba.fastjson2.JSONB.Constants.*;

public final class ObjectReaderImplEnum implements ObjectReader {

    final Method createMethod;

    final Type createMethodParamType;

    final Member valueField;

    final Type valueFieldType;

    final Class enumClass;

    final long typeNameHash;

    private final Enum[] enums;

    private final Enum[] ordinalEnums;

    private final long[] enumNameHashCodes;

    private String[] stringValues;

    private long[] intValues;

    public ObjectReaderImplEnum(Class enumClass, Method createMethod, Member valueField, Enum[] enums, Enum[] ordinalEnums, long[] enumNameHashCodes) {
        this.enumClass = enumClass;
        this.createMethod = createMethod;
        if (valueField instanceof AccessibleObject) {
            ((AccessibleObject) valueField).setAccessible(true);
        }
        this.valueField = valueField;
        Type valueFieldType = null;
        if (valueField instanceof Field) {
            valueFieldType = ((Field) valueField).getType();
        } else if (valueField instanceof Method) {
            valueFieldType = ((Method) valueField).getReturnType();
        }
        this.valueFieldType = valueFieldType;
        if (valueFieldType != null) {
            stringValues = new String[enums.length];
            if (valueFieldType != String.class) {
                intValues = new long[enums.length];
            }
            for (int i = 0; i < enums.length; i++) {
                Enum e = enums[i];
                try {
                    Object fieldValue;
                    if (valueField instanceof Field) {
                        fieldValue = ((Field) valueField).get(e);
                    } else {
                        fieldValue = ((Method) valueField).invoke(e);
                    }
                    if (valueFieldType == String.class) {
                        stringValues[i] = (String) fieldValue;
                    } else {
                        stringValues[i] = fieldValue == null ? null : fieldValue.toString();
                        if (fieldValue instanceof Number) {
                            intValues[i] = ((Number) fieldValue).longValue();
                        }
                    }
                } catch (Exception ignored) {
                    // ignored
                }
            }
        }
        Type createMethodParamType = null;
        if (createMethod != null && createMethod.getParameterCount() == 1) {
            createMethodParamType = createMethod.getParameterTypes()[0];
        }
        this.createMethodParamType = createMethodParamType;
        this.typeNameHash = Fnv.hashCode64(TypeUtils.getTypeName(enumClass));
        this.enums = enums;
        this.ordinalEnums = ordinalEnums;
        this.enumNameHashCodes = enumNameHashCodes;
    }

    @Override
    public Class getObjectClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Enum getEnumByHashCode(long hashCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Enum getEnum(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Enum getEnumByOrdinal(int ordinal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Enum of(int intValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void oomCheck(Type fieldType) {
        if (fieldType instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) fieldType).getRawType();
            if (List.class.isAssignableFrom((Class<?>) rawType)) {
                throw new JSONException(this.getClass().getSimpleName() + " parses error, JSONReader not forward when field type belongs to collection to avoid OOM");
            }
        }
    }

    @Override
    public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
