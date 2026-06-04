package com.alibaba.fastjson2;

import com.alibaba.fastjson2.reader.FieldReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;

final class JSONPathMulti extends JSONPath {

    final List<JSONPathSegment> segments;

    final boolean ref;

    final boolean extractSupport;

    JSONPathMulti(String path, List<JSONPathSegment> segments, Feature... features) {
        super(path, features);
        this.segments = segments;
        boolean extractSupport = true;
        boolean ref = true;
        int size = segments.size();
        for (int i = 0; i < size - 1; i++) {
            JSONPathSegment segment = segments.get(i);
            if (segment instanceof JSONPathSegmentIndex) {
                if (((JSONPathSegmentIndex) segment).index < 0) {
                    extractSupport = false;
                }
                continue;
            }
            if (segment instanceof JSONPathSegmentName) {
                continue;
            }
            ref = false;
            if (i > 0) {
                JSONPathSegment prev = segments.get(i - 1);
                if (prev instanceof JSONPathSegment.CycleNameSegment && ((JSONPathSegment.CycleNameSegment) prev).shouldRecursive() && segment instanceof JSONPathFilter.NameFilter) {
                    ((JSONPathFilter.NameFilter) segment).excludeArray();
                }
            }
            break;
        }
        this.extractSupport = extractSupport;
        this.ref = ref;
    }

    @Override
    public boolean remove(Object root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(Object root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean endsWithFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONPath getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(Object root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(Object root, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(Object root, Object value, JSONReader.Feature... readerFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCallback(Object root, BiFunction callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInt(Object rootObject, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLong(Object rootObject, long value) {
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
    public boolean equals(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
