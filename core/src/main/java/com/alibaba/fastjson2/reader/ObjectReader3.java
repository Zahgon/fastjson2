package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import java.lang.reflect.Type;
import java.util.function.Function;
import java.util.function.Supplier;
import static com.alibaba.fastjson2.JSONB.Constants.BC_OBJECT;
import static com.alibaba.fastjson2.JSONB.Constants.BC_OBJECT_END;
import static com.alibaba.fastjson2.util.JDKUtils.UNSAFE;

public class ObjectReader3<T> extends ObjectReaderAdapter<T> {

    protected final FieldReader fieldReader0;

    protected final FieldReader fieldReader1;

    protected final FieldReader fieldReader2;

    final long hashCode0;

    final long hashCode1;

    final long hashCode2;

    final long hashCode0LCase;

    final long hashCode1LCase;

    final long hashCode2LCase;

    protected ObjectReader objectReader0;

    protected ObjectReader objectReader1;

    protected ObjectReader objectReader2;

    ObjectReader3(Class objectClass, Supplier<T> creator, long features, JSONSchema schema, Function buildFunction, FieldReader fieldReader0, FieldReader fieldReader1, FieldReader fieldReader2) {
        this(objectClass, null, null, features, schema, creator, buildFunction, fieldReader0, fieldReader1, fieldReader2);
    }

    public ObjectReader3(Class objectClass, String typeKey, String typeName, long features, Supplier<T> creator, Function buildFunction, FieldReader... fieldReaders) {
        this(objectClass, typeKey, typeName, features, null, creator, buildFunction, fieldReaders);
    }

    public ObjectReader3(Class objectClass, String typeKey, String typeName, long features, JSONSchema schema, Supplier<T> creator, Function buildFunction, FieldReader... fieldReaders) {
        super(objectClass, typeKey, typeName, features, schema, creator, buildFunction, fieldReaders);
        this.fieldReader0 = fieldReaders[0];
        this.fieldReader1 = fieldReaders[1];
        this.fieldReader2 = fieldReaders[2];
        this.hashCode0 = fieldReader0.fieldNameHash;
        this.hashCode1 = fieldReader1.fieldNameHash;
        this.hashCode2 = fieldReader2.fieldNameHash;
        this.hashCode0LCase = fieldReader0.fieldNameHashLCase;
        this.hashCode1LCase = fieldReader1.fieldNameHashLCase;
        this.hashCode2LCase = fieldReader2.fieldNameHashLCase;
        hasDefaultValue = fieldReader0.defaultValue != null || fieldReader1.defaultValue != null || fieldReader2.defaultValue != null;
    }

    @Override
    protected void initDefaultValue(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readArrayMappingJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldReader getFieldReader(long hashCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldReader getFieldReaderLCase(long hashCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
