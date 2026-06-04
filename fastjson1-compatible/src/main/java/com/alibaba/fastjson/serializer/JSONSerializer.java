package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.util.List;

public class JSONSerializer {

    public final SerializeWriter out;

    final JSONWriter raw;

    SerialContext context;

    public JSONSerializer() {
        this(new SerializeWriter());
    }

    public JSONSerializer(SerializeConfig config) {
        this(new SerializeWriter(config));
    }

    public JSONSerializer(JSONWriter raw) {
        this(new SerializeWriter(raw));
    }

    public JSONSerializer(SerializeWriter out) {
        this.out = out;
        this.raw = out.raw;
    }

    public JSONSerializer(SerializeWriter out, SerializeConfig config) {
        this.out = out;
        this.raw = out.raw;
    }

    public static JSONSerializer getJSONSerializer(JSONWriter writer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void config(SerializerFeature feature, boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void write(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void write(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLong(long i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void write(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeAs(Object object, Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<PropertyFilter> getPropertyFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ValueFilter> getValueFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<NameFilter> getNameFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<BeforeFilter> getBeforeFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<AfterFilter> getAfterFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SerializeConfig getMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SerializeWriter getWriter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectSerializer getObjectWriter(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void write(SerializeWriter out, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SerialContext getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContext(SerialContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final boolean containsReference(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeReference(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void incrementIndent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void decrementIdent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void println() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContext(SerialContext parent, Object object, Object fieldName, int features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContext(SerialContext parent, Object object, Object fieldName, int features, int fieldFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
