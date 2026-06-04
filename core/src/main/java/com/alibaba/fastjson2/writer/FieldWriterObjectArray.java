package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;
import static com.alibaba.fastjson2.JSONWriter.MASK_NOT_WRITE_EMPTY_ARRAY;

final class FieldWriterObjectArray<T> extends FieldWriter<T> {

    final Type itemType;

    final Class itemClass;

    ObjectWriter itemObjectWriter;

    FieldWriterObjectArray(String fieldName, Type itemType, int ordinal, long features, String format, String label, Type fieldType, Class fieldClass, Field field, Method method, Function function) {
        super(fieldName, ordinal, features, format, null, label, fieldType, fieldClass, field, method, function);
        this.itemType = itemType;
        if (itemType instanceof Class) {
            itemClass = (Class) itemType;
        } else {
            itemClass = TypeUtils.getMapping(itemType);
        }
    }

    @Override
    public ObjectWriter getItemWriter(JSONWriter jsonWriter, Type itemType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean write(JSONWriter jsonWriter, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeValue(JSONWriter jsonWriter, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeArray(JSONWriter jsonWriter, boolean writeFieldName, Object[] array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
