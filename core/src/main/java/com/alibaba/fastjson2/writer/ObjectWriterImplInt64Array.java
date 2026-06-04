package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;

final class ObjectWriterImplInt64Array extends ObjectWriterPrimitiveImpl {

    static final ObjectWriterImplInt64Array INSTANCE = new ObjectWriterImplInt64Array();

    static final byte[] JSONB_TYPE_NAME_BYTES = JSONB.toBytes("[Long");

    static final long JSONB_TYPE_HASH = Fnv.hashCode64("[Long");

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
