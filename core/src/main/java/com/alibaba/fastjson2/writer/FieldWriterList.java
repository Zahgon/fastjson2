package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONWriter.*;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;
import static com.alibaba.fastjson2.JSONWriter.MASK_WRITE_NULL_LIST_AS_EMPTY;

public class FieldWriterList<T> extends FieldWriter<T> {

    private static final Class<?> EMPTY_LIST_CLASS = Collections.emptyList().getClass();

    private static final Class<?> EMPTY_SET_CLASS = Collections.emptySet().getClass();

    final Type itemType;

    final Class itemClass;

    final boolean itemClassNotReferenceDetect;

    ObjectWriter listWriter;

    ObjectWriter itemObjectWriter;

    final boolean writeAsString;

    final Class<?> contentAs;

    public FieldWriterList(String name, Type itemType, int ordinal, long features, String format, Locale locale, String label, Type fieldType, Class fieldClass, Field field, Method method, Function function, Class<?> contentAs) {
        super(name, ordinal, features, format, null, label, fieldType, fieldClass, field, method, function);
        this.contentAs = contentAs;
        writeAsString = (features & WriteNonStringValueAsString.mask) != 0;
        this.itemType = itemType == null ? Object.class : itemType;
        if (this.itemType instanceof Class) {
            itemClass = (Class) itemType;
            if (itemClass != null) {
                if (Enum.class.isAssignableFrom(this.itemClass)) {
                    listWriter = new ObjectWriterImplListEnum(fieldClass, itemClass, features);
                } else if (itemClass == String.class) {
                    listWriter = ObjectWriterImplListStr.INSTANCE;
                } else {
                    listWriter = new ObjectWriterImplList(fieldClass, fieldType, itemClass, itemType, features);
                }
            }
        } else {
            itemClass = TypeUtils.getMapping(itemType);
        }
        this.itemClassNotReferenceDetect = itemClass != null && ObjectWriterProvider.isNotReferenceDetect(itemClass);
        if (format != null) {
            if (itemClass == Date.class) {
                itemObjectWriter = new ObjectWriterImplDate(format, null);
            }
        }
    }

    @Override
    public final Type getItemType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Class getItemClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final ObjectWriter getItemWriter(JSONWriter jsonWriter, Type itemType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final ObjectWriter getObjectWriter(JSONWriter jsonWriter, Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeListValueJSONB(JSONWriter jsonWriter, List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeListValue(JSONWriter jsonWriter, List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeListJSONB(JSONWriter jsonWriter, List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeList(JSONWriter jsonWriter, List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void writeListStr(JSONWriter jsonWriter, boolean writeFieldName, List<String> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean isRefDetect(Object object, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object getFieldValue(T object) {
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
}
