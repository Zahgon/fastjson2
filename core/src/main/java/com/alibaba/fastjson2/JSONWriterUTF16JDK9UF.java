package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.IOUtils;
import static com.alibaba.fastjson2.JSONWriter.Feature.WriteBooleanAsNumber;
import static com.alibaba.fastjson2.util.JDKUtils.*;

final class JSONWriterUTF16JDK9UF extends JSONWriterUTF16 {

    JSONWriterUTF16JDK9UF(Context ctx) {
        super(ctx);
    }

    @Override
    public void writeString(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBool(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
