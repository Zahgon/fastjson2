package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class ObjectReaderAdapter<T> extends ObjectReaderBean<T> {

    protected final String typeKey;

    protected final long typeKeyHashCode;

    protected final FieldReader[] fieldReaders;

    final long[] hashCodes;

    final short[] mapping;

    final long[] hashCodesLCase;

    final short[] mappingLCase;

    final Constructor constructor;

    final int parameterCount;

    volatile boolean instantiationError;

    // seeAlso
    final Class[] seeAlso;

    final String[] seeAlsoNames;

    final Class seeAlsoDefault;

    final Map<Long, Class> seeAlsoMapping;

    public ObjectReaderAdapter(Class objectClass, Supplier<T> creator, FieldReader... fieldReaders) {
        this(objectClass, null, null, 0, null, creator, null, fieldReaders);
    }

    public ObjectReaderAdapter(Class objectClass, String typeKey, String typeName, long features, JSONSchema schema, Supplier<T> creator, Function buildFunction, FieldReader... fieldReaders) {
        this(objectClass, typeKey, typeName, features, schema, creator, buildFunction, null, null, null, fieldReaders);
    }

    public ObjectReaderAdapter(Class objectClass, String typeKey, String typeName, long features, Supplier<T> creator, Function buildFunction, FieldReader... fieldReaders) {
        this(objectClass, typeKey, typeName, features, null, creator, buildFunction, fieldReaders);
    }

    public ObjectReaderAdapter(Class objectClass, String typeKey, String typeName, long features, JSONSchema schema, Supplier<T> creator, Function buildFunction, Class[] seeAlso, String[] seeAlsoNames, FieldReader... fieldReaders) {
        this(objectClass, typeKey, typeName, features, schema, creator, buildFunction, seeAlso, seeAlsoNames, null, fieldReaders);
    }

    public ObjectReaderAdapter(Class objectClass, String typeKey, String typeName, long features, JSONSchema schema, Supplier<T> creator, Function buildFunction, Class[] seeAlso, String[] seeAlsoNames, Class seeAlsoDefault, FieldReader... fieldReaders) {
        super(objectClass, creator, typeName, features, schema, buildFunction);
        this.constructor = objectClass == null ? null : BeanUtils.getDefaultConstructor(objectClass, true);
        if (constructor != null) {
            constructor.setAccessible(true);
            parameterCount = constructor.getParameterCount();
        } else {
            parameterCount = -1;
        }
        if (typeKey == null || typeKey.isEmpty()) {
            this.typeKey = "@type";
            typeKeyHashCode = HASH_TYPE;
        } else {
            this.typeKey = typeKey;
            typeKeyHashCode = Fnv.hashCode64(typeKey);
        }
        this.fieldReaders = fieldReaders;
        long[] hashCodes = new long[fieldReaders.length];
        long[] hashCodesLCase = new long[fieldReaders.length];
        for (int i = 0; i < fieldReaders.length; i++) {
            FieldReader fieldReader = fieldReaders[i];
            hashCodes[i] = fieldReader.fieldNameHash;
            hashCodesLCase[i] = fieldReader.fieldNameHashLCase;
            if (fieldReader.isUnwrapped()) {
                if (this.extraFieldReader == null || !(this.extraFieldReader instanceof FieldReaderAnySetter)) {
                    this.extraFieldReader = fieldReader;
                }
            }
            if (fieldReader.defaultValue != null) {
                this.hasDefaultValue = true;
            }
        }
        this.hashCodes = Arrays.copyOf(hashCodes, hashCodes.length);
        Arrays.sort(this.hashCodes);
        mapping = new short[this.hashCodes.length];
        for (int i = 0; i < hashCodes.length; i++) {
            long hashCode = hashCodes[i];
            int index = Arrays.binarySearch(this.hashCodes, hashCode);
            mapping[index] = (short) i;
        }
        this.hashCodesLCase = Arrays.copyOf(hashCodesLCase, hashCodesLCase.length);
        Arrays.sort(this.hashCodesLCase);
        mappingLCase = new short[this.hashCodesLCase.length];
        for (int i = 0; i < hashCodesLCase.length; i++) {
            long hashCode = hashCodesLCase[i];
            int index = Arrays.binarySearch(this.hashCodesLCase, hashCode);
            mappingLCase[index] = (short) i;
        }
        this.seeAlso = seeAlso;
        if (seeAlso != null) {
            this.seeAlsoMapping = new HashMap<>(seeAlso.length, 1F);
            this.seeAlsoNames = new String[seeAlso.length];
            for (int i = 0; i < seeAlso.length; i++) {
                Class seeAlsoClass = seeAlso[i];
                String seeAlsoTypeName = null;
                if (seeAlsoNames != null && seeAlsoNames.length >= i + 1) {
                    seeAlsoTypeName = seeAlsoNames[i];
                }
                if (seeAlsoTypeName == null || seeAlsoTypeName.isEmpty()) {
                    seeAlsoTypeName = seeAlsoClass.getSimpleName();
                }
                long hashCode = Fnv.hashCode64(seeAlsoTypeName);
                seeAlsoMapping.put(hashCode, seeAlsoClass);
                this.seeAlsoNames[i] = seeAlsoTypeName;
            }
        } else {
            this.seeAlsoMapping = null;
            this.seeAlsoNames = null;
        }
        this.seeAlsoDefault = seeAlsoDefault;
        int min = 0, max = 0;
        for (FieldReader fieldReader : fieldReaders) {
            int length = fieldReader.fieldName.length();
            min = Math.min(min, length);
            max = Math.max(max, length);
        }
    }

    @Override
    public final String getTypeKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getTypeKeyHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final long getFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FieldReader[] getFieldReaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(Consumer<FieldReader> fieldReaderConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object autoType(JSONReader jsonReader, Class expectClass, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Function getBuildFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readArrayMappingObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readArrayMappingJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void readArrayMappingJSONBObject0(JSONReader jsonReader, Object object, int entryCnt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object createInstance0(long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void initDefaultValue(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T createInstance(Collection collection, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T createInstance(long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final boolean ignoreError(FieldReader fieldReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldReader getFieldReader(long hashCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFieldOrdinal(long hashCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final FieldReader getFieldReaderUL(long hashCode, JSONReader jsonReader, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final Map<Long, Object> readFieldValue(long hashCode, JSONReader jsonReader, long features, Map<Long, Object> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void readFieldValue(long hashCode, JSONReader jsonReader, long features, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldReader getFieldReaderLCase(long hashCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected T autoType(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjectReader autoType(ObjectReaderProvider provider, long typeHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjectReader autoType(JSONReader.Context context, long typeHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void initStringFieldAsEmpty(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T createInstance(Map map, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
