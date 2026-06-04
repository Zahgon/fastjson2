package com.alibaba.fastjson2.support.odps;

import com.alibaba.fastjson2.JSONReader;
import com.aliyun.odps.io.Text;
import com.aliyun.odps.io.Writable;
import java.nio.charset.StandardCharsets;

public class JSONExtract extends JSONExtractScalar {

    public JSONExtract(String path) {
        super(path);
        valueConsumer = new ExtractValueConsumer();
    }

    public Writable eval(Text input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class ExtractValueConsumer extends JSONExtractScalar.ExtractValueConsumer {

        @Override
        public void accept(byte[] bytes, int off, int len) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(String str) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
