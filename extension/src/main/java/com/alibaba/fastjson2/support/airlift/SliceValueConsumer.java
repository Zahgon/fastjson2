package com.alibaba.fastjson2.support.airlift;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.ValueConsumer;
import com.alibaba.fastjson2.util.IOUtils;
import io.airlift.slice.Slice;
import io.airlift.slice.Slices;
import java.util.List;
import java.util.Map;

public class SliceValueConsumer implements ValueConsumer {

    public Slice slice;

    @Override
    public void accept(byte[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void acceptNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(boolean val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(long value) {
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
