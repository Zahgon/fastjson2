package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Type;
import java.time.ZoneId;
import java.util.function.BiFunction;
import static com.alibaba.fastjson2.util.DateUtils.DEFAULT_ZONE_ID;

class JSONPathTypedMulti extends JSONPath {

    final JSONPath[] paths;

    final Type[] types;

    final String[] formats;

    final long[] pathFeatures;

    final ZoneId zoneId;

    protected JSONPathTypedMulti(JSONPath[] paths, Type[] types, String[] formats, long[] pathFeatures, ZoneId zoneId, long features) {
        super(JSON.toJSONString(paths), features);
        this.types = types;
        this.paths = paths;
        this.formats = formats;
        this.pathFeatures = pathFeatures;
        this.zoneId = zoneId;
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
    public boolean contains(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final boolean ignoreError(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object eval(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JSONReader.Context createContext() {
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
    public void set(Object object, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(Object object, Object value, JSONReader.Feature... readerFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCallback(Object object, BiFunction callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInt(Object object, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLong(Object object, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
