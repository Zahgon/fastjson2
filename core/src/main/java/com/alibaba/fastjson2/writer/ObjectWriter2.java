package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;
import static com.alibaba.fastjson2.JSONWriter.Feature.BeanToArray;

public class ObjectWriter2<T> extends ObjectWriterAdapter<T> {

    public final FieldWriter fieldWriter0;

    public final FieldWriter fieldWriter1;

    public ObjectWriter2(Class<T> objectClass, String typeKey, String typeName, long features, List<FieldWriter> fieldWriters) {
        super(objectClass, typeKey, typeName, features, fieldWriters);
        this.fieldWriter0 = fieldWriters.get(0);
        this.fieldWriter1 = fieldWriters.get(1);
    }

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final FieldWriter getFieldWriter(long hashCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
