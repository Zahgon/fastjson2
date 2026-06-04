package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;
import static com.alibaba.fastjson2.JSONWriter.Feature.BeanToArray;

public class ObjectWriter12<T> extends ObjectWriterAdapter<T> {

    public final FieldWriter fieldWriter0;

    public final FieldWriter fieldWriter1;

    public final FieldWriter fieldWriter2;

    public final FieldWriter fieldWriter3;

    public final FieldWriter fieldWriter4;

    public final FieldWriter fieldWriter5;

    public final FieldWriter fieldWriter6;

    public final FieldWriter fieldWriter7;

    public final FieldWriter fieldWriter8;

    public final FieldWriter fieldWriter9;

    public final FieldWriter fieldWriter10;

    public final FieldWriter fieldWriter11;

    public ObjectWriter12(Class<T> objectClass, String typeKey, String typeName, long features, List<FieldWriter> fieldWriters) {
        super(objectClass, typeKey, typeName, features, fieldWriters);
        this.fieldWriter0 = fieldWriters.get(0);
        this.fieldWriter1 = fieldWriters.get(1);
        this.fieldWriter2 = fieldWriters.get(2);
        this.fieldWriter3 = fieldWriters.get(3);
        this.fieldWriter4 = fieldWriters.get(4);
        this.fieldWriter5 = fieldWriters.get(5);
        this.fieldWriter6 = fieldWriters.get(6);
        this.fieldWriter7 = fieldWriters.get(7);
        this.fieldWriter8 = fieldWriters.get(8);
        this.fieldWriter9 = fieldWriters.get(9);
        this.fieldWriter10 = fieldWriters.get(10);
        this.fieldWriter11 = fieldWriters.get(11);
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
