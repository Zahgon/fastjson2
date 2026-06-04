package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.*;

final class ObjectWriterImplEnum<E extends Enum<E>> extends ObjectWriterPrimitiveImpl {

    final Member valueField;

    final Class defineClass;

    final Class enumType;

    final long features;

    byte[] typeNameJSONB;

    long typeNameHash;

    final Enum[] enumConstants;

    final String[] names;

    final long[] hashCodes;

    byte[][] jsonbNames;

    final String[] annotationNames;

    public ObjectWriterImplEnum(Class defineClass, Class enumType, Member valueField, String[] annotationNames, long features) {
        this.defineClass = defineClass;
        this.enumType = enumType;
        this.features = features;
        this.valueField = valueField;
        if (valueField instanceof AccessibleObject) {
            try {
                ((AccessibleObject) valueField).setAccessible(true);
            } catch (Throwable ignored) {
                // ignored
            }
        }
        this.enumConstants = (Enum[]) enumType.getEnumConstants();
        this.names = new String[enumConstants.length];
        this.hashCodes = new long[enumConstants.length];
        for (int i = 0; i < enumConstants.length; i++) {
            String name = enumConstants[i].name();
            this.names[i] = name;
            hashCodes[i] = Fnv.hashCode64(name);
        }
        this.annotationNames = annotationNames;
    }

    @Override
    public void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
