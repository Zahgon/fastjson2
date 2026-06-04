package com.alibaba.fastjson2.filter;

import com.alibaba.fastjson2.codec.FieldInfo;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

public class BeanContext {

    private final Class beanClass;

    private final Method method;

    private final Field field;

    private final String name;

    private final String label;

    private final Class fieldClass;

    private final Type fieldType;

    private final long features;

    private final String format;

    public BeanContext(Class beanClass, Method method, Field field, String name, String label, Class fieldClass, Type fieldType, long features, String format) {
        this.beanClass = beanClass;
        this.method = method;
        this.field = field;
        this.name = name;
        this.label = label;
        this.fieldClass = fieldClass;
        this.fieldType = fieldType;
        this.features = features;
        this.format = format;
    }

    public Class<?> getBeanClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Method getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Field getField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getLabel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getFieldClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getFieldType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJsonDirect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Annotation> T getAnnotation(Class<T> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
