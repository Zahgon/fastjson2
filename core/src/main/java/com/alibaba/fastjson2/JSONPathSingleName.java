package com.alibaba.fastjson2;

import com.alibaba.fastjson2.reader.*;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;

final class JSONPathSingleName extends JSONPathSingle {

    final long nameHashCode;

    final String name;

    public JSONPathSingleName(String path, JSONPathSegmentName segment, Feature... features) {
        super(segment, path, features);
        this.name = segment.name;
        this.nameHashCode = segment.nameHashCode;
    }

    @Override
    public Object eval(Object root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(Object root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(Object root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(Object rootObject, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(Object rootObject, Object value, JSONReader.Feature... readerFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCallback(Object object, BiFunction callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInt(Object obejct, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLong(Object object, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object extract(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String extractScalar(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long extractInt64Value(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int extractInt32Value(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void extractScalar(JSONReader jsonReader, ValueConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void extract(JSONReader jsonReader, ValueConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
