package com.alibaba.fastjson2.support.odps;

import com.aliyun.odps.io.Writable;
import com.aliyun.odps.io.WritableUtils;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class JSONWritable implements Writable {

    private static final byte[] EMPTY_BYTES = new byte[0];

    byte[] bytes;

    int off;

    int length;

    public JSONWritable() {
        bytes = EMPTY_BYTES;
    }

    public JSONWritable(byte[] bytes) {
        this.bytes = bytes;
        this.off = 0;
        this.length = bytes.length;
    }

    @Override
    public void write(DataOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setCapacity(int len, boolean keepData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(byte[] utf8) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(byte[] utf8, int start, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
