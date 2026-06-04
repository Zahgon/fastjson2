package com.alibaba.fastjson2;

import com.alibaba.fastjson2.reader.FieldReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.util.function.BiFunction;

public class JSONPathCompilerReflect implements JSONFactory.JSONPathCompiler {

    static final JSONPathCompilerReflect INSTANCE = new JSONPathCompilerReflect();

    @Override
    public JSONPath compile(Class objectClass, JSONPath path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JSONPath compileSingleNamePath(Class objectClass, JSONPathSingleName path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JSONPathSegment compile(Class objectClass, JSONPath path, JSONPathSegment segment, JSONPathSegment parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class TwoNameSegmentTypedPath extends JSONPathTwoSegment {

        final NameSegmentTyped first;

        final NameSegmentTyped second;

        public TwoNameSegmentTypedPath(String path, NameSegmentTyped first, NameSegmentTyped second) {
            super(path, first, second);
            this.first = first;
            this.second = second;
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
        public void setInt(Object root, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setLong(Object root, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setCallback(Object root, BiFunction callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class NameSegmentTyped extends JSONPathSegmentName {

        final Class objectClass;

        final FieldReader fieldReader;

        final FieldWriter fieldWriter;

        public NameSegmentTyped(Class objectClass, ObjectReader objectReader, FieldReader fieldReader, ObjectWriter objectWriter, FieldWriter fieldWriter, String name, long nameHashCode) {
            super(name, nameHashCode);
            this.objectClass = objectClass;
            this.fieldReader = fieldReader;
            this.fieldWriter = fieldWriter;
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class SingleNamePathTyped extends JSONPath {

        final Class objectClass;

        final ObjectReader objectReader;

        final FieldReader fieldReader;

        final ObjectWriter objectWriter;

        final FieldWriter fieldWriter;

        public SingleNamePathTyped(String path, Class objectClass, ObjectReader objectReader, FieldReader fieldReader, ObjectWriter objectWriter, FieldWriter fieldWriter) {
            super(path);
            this.objectClass = objectClass;
            this.objectReader = objectReader;
            this.fieldReader = fieldReader;
            this.objectWriter = objectWriter;
            this.fieldWriter = fieldWriter;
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
        public boolean contains(Object rootObject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object eval(Object object) {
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
        public void set(Object rootObject, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(Object rootObject, Object value, JSONReader.Feature... readerFeatures) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setCallback(Object rootObject, BiFunction callback) {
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
        public boolean remove(Object rootObject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
