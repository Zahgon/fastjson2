package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.filter.ExtraProcessor;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import static com.alibaba.fastjson2.JSONReader.Feature.IgnoreAutoTypeNotMatch;
import static com.alibaba.fastjson2.JSONReader.Feature.SupportAutoType;

public abstract class ObjectReaderBean<T> implements ObjectReader<T> {

    protected final Class objectClass;

    protected final Supplier<T> creator;

    protected final Function buildFunction;

    protected final long features;

    protected final String typeName;

    protected final long typeNameHash;

    protected FieldReader extraFieldReader;

    protected boolean hasDefaultValue;

    protected final boolean serializable;

    protected final JSONSchema schema;

    protected JSONReader.AutoTypeBeforeHandler autoTypeBeforeHandler;

    protected ObjectReaderBean(Class objectClass, Supplier<T> creator, String typeName, long features, JSONSchema schema, Function buildFunction) {
        if (typeName == null) {
            if (objectClass != null) {
                typeName = TypeUtils.getTypeName(objectClass);
            }
        }
        this.objectClass = objectClass;
        this.creator = creator;
        this.buildFunction = buildFunction;
        this.features = features;
        this.typeName = typeName;
        this.typeNameHash = typeName != null ? Fnv.hashCode64(typeName) : 0;
        this.schema = schema;
        this.serializable = objectClass != null && Serializable.class.isAssignableFrom(objectClass);
    }

    @Override
    public Class<T> getObjectClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected T processObjectInputSingleItemArray(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void processExtra(JSONReader jsonReader, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void processExtra(JSONReader jsonReader, Object object, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void acceptExtra(Object object, String fieldName, Object fieldValue, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public final ObjectReader checkAutoType(JSONReader jsonReader, Class expectClass, long features) {
        return checkAutoType(jsonReader, features);
    }

    public final ObjectReader checkAutoType(JSONReader jsonReader, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final ObjectReader checkAutoType0(JSONReader jsonReader, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JSONException notMatchError() {
        return new JSONException("type not match. " + typeName + " -> " + this.objectClass.getName());
    }

    private JSONException auotypeError(JSONReader jsonReader) {
        return new JSONException(jsonReader.info("autoType not support"));
    }

    protected void initDefaultValue(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readObject(JSONReader jsonReader, Object object, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initStringFieldAsEmpty(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONReader.AutoTypeBeforeHandler getAutoTypeBeforeHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAutoTypeBeforeHandler(JSONReader.AutoTypeBeforeHandler autoTypeBeforeHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean readFieldValueWithLCase(JSONReader jsonReader, Object object, long hashCode64, long features2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
