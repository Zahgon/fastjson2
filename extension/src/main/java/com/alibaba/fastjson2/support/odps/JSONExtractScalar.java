package com.alibaba.fastjson2.support.odps;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.ValueConsumer;
import com.alibaba.fastjson2.util.IOUtils;
import com.aliyun.odps.io.Text;
import com.aliyun.odps.io.Writable;
import com.aliyun.odps.udf.UDF;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public class JSONExtractScalar extends UDF {

    static final byte[] BYTES_TRUE = "true".getBytes(StandardCharsets.UTF_8);

    static final byte[] BYTES_FALSE = "false".getBytes(StandardCharsets.UTF_8);

    static final byte[] BYTES_NULL = "null".getBytes(StandardCharsets.UTF_8);

    final JSONPath path;

    JSONWritable text = new JSONWritable();

    ExtractValueConsumer valueConsumer = new ExtractValueConsumer();

    public JSONExtractScalar(String path) {
        this.path = JSONPath.of(path);
    }

    public Writable eval(Text input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class ExtractValueConsumer implements ValueConsumer {

        @Override
        public void accept(byte[] bytes, int off, int len) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void acceptNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(boolean val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(int val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(long val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(Number val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(String val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(Map object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(List array) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
