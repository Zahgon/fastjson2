package com.alibaba.fastjson2;

import com.alibaba.fastjson2.reader.FieldReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;

class JSONPathTwoSegment extends JSONPath {

    final JSONPathSegment first;

    final JSONPathSegment second;

    final boolean ref;

    final boolean extractSupport;

    JSONPathTwoSegment(String path, JSONPathSegment first, JSONPathSegment second, Feature... features) {
        super(path, features);
        this.first = first;
        this.second = second;
        this.ref = (first instanceof JSONPathSegmentIndex || first instanceof JSONPathSegmentName) && (second instanceof JSONPathSegmentIndex || second instanceof JSONPathSegmentName);
        boolean extractSupport = true;
        if (first instanceof JSONPathSegment.EvalSegment) {
            extractSupport = false;
        } else if (first instanceof JSONPathSegmentIndex && ((JSONPathSegmentIndex) first).index < 0) {
            extractSupport = false;
        } else if (second instanceof JSONPathSegment.EvalSegment) {
            extractSupport = false;
        } else if (second instanceof JSONPathSegmentIndex && ((JSONPathSegmentIndex) second).index < 0) {
            extractSupport = false;
        }
        this.extractSupport = extractSupport;
        if (first instanceof JSONPathSegment.CycleNameSegment && ((JSONPathSegment.CycleNameSegment) first).shouldRecursive() && second instanceof JSONPathFilter.NameFilter) {
            ((JSONPathFilter.NameFilter) second).excludeArray();
        }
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
    public boolean remove(Object root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(Object root) {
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
    public void setInt(Object root, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLong(Object root, long value) {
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
