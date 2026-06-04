package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.JDKUtils;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;

final class JSONWriterUTF16JDK8 extends JSONWriterUTF16 {

    JSONWriterUTF16JDK8(Context ctx) {
        super(ctx);
    }

    @Override
    public void writeString(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
