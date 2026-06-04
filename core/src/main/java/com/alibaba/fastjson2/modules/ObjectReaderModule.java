package com.alibaba.fastjson2.modules;

import com.alibaba.fastjson2.codec.BeanInfo;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

public interface ObjectReaderModule {

    default void init(ObjectReaderProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ObjectReaderProvider getProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ObjectReaderAnnotationProcessor getAnnotationProcessor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void getBeanInfo(BeanInfo beanInfo, Class<?> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void getFieldInfo(FieldInfo fieldInfo, Class objectClass, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ObjectReader getObjectReader(ObjectReaderProvider provider, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ObjectReader getObjectReader(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
