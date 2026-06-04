package com.alibaba.fastjson2.modules;

import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterCreator;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.lang.reflect.Type;
import java.util.List;

public interface ObjectWriterModule {

    default void init(ObjectWriterProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ObjectWriter getObjectWriter(Type objectType, Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean createFieldWriters(ObjectWriterCreator creator, Class objectType, List<FieldWriter> fieldWriters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ObjectWriterAnnotationProcessor getAnnotationProcessor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ObjectWriterProvider getProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
