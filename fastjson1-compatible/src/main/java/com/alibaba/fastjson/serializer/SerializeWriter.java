package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.filter.LabelFilter;
import com.alibaba.fastjson2.filter.PropertyPreFilter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

public class SerializeWriter implements Cloneable {

    SerializeConfig config;

    final JSONWriter raw;

    final ListWrapper<PropertyFilter> propertyFilters;

    final ListWrapper<ValueFilter> valueFilters;

    final ListWrapper<NameFilter> nameFilters;

    final ListWrapper<BeforeFilter> beforeFilters;

    final ListWrapper<AfterFilter> afterFilters;

    public SerializeWriter() {
        this(JSONWriter.of());
    }

    public SerializeWriter(SerializerFeature... features) {
        this(JSONWriter.of(JSON.createWriteContext(SerializeConfig.global, JSON.DEFAULT_GENERATE_FEATURE, features)));
    }

    public SerializeWriter(SerializeConfig config, SerializerFeature... features) {
        this(JSONWriter.of(JSON.createWriteContext(config, JSON.DEFAULT_GENERATE_FEATURE, features)));
        this.config = config;
    }

    public SerializeWriter(JSONWriter raw) {
        this.raw = raw;
        this.propertyFilters = new ListWrapper<>();
        this.valueFilters = new ListWrapper<>();
        this.nameFilters = new ListWrapper<>();
        this.beforeFilters = new ListWrapper<>();
        this.afterFilters = new ListWrapper<>();
    }

    public void writeNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeNull(SerializerFeature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void write(String text) {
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

    class ListWrapper<T> extends ArrayList<T> {

        @Override
        public boolean add(T filter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void write(int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void write(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLong(long i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeFieldName(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] toBytes(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] toBytes(String charsetName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTo(Writer out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnabled(SerializerFeature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SerializeWriter append(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONWriter getJSONWriter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SerializeWriter append(CharSequence csq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SerializeWriter append(CharSequence csq, int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
