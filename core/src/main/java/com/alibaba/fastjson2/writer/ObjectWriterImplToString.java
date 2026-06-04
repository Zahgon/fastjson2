package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;

public class ObjectWriterImplToString extends ObjectWriterPrimitiveImpl {

    public static final ObjectWriterImplToString INSTANCE = new ObjectWriterImplToString(false);

    public static final ObjectWriterImplToString DIRECT = new ObjectWriterImplToString(true);

    private final boolean direct;

    public ObjectWriterImplToString() {
        this(false);
    }

    public ObjectWriterImplToString(boolean direct) {
        this.direct = direct;
    }

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
