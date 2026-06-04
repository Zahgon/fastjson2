package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;

final class ObjectWriterMisc implements ObjectWriter {

    static final ObjectWriterMisc INSTANCE = new ObjectWriterMisc();

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
