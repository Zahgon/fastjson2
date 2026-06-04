package com.alibaba.fastjson2;

import com.alibaba.fastjson2.reader.FieldReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import static com.alibaba.fastjson2.JSONB.Constants.BC_OBJECT;
import static com.alibaba.fastjson2.JSONB.Constants.BC_OBJECT_END;
import static com.alibaba.fastjson2.JSONReader.EOI;

class JSONPathSegmentName extends JSONPathSegment {

    static final long HASH_NAME = Fnv.hashCode64("name");

    static final long HASH_ORDINAL = Fnv.hashCode64("ordinal");

    final String name;

    final long nameHashCode;

    public JSONPathSegmentName(String name, long nameHashCode) {
        this.name = name;
        this.nameHashCode = nameHashCode;
    }

    @Override
    public boolean remove(JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eval(JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(JSONPath.Context context, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCallback(JSONPath.Context context, BiFunction callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(JSONReader jsonReader, JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
