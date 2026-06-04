package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;

final class ObjectWriterImplCharacter extends ObjectWriterPrimitiveImpl {

    static final ObjectWriterImplCharacter INSTANCE = new ObjectWriterImplCharacter();

    @Override
    public void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
