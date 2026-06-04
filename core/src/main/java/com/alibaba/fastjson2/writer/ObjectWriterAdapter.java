package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.filter.*;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import static com.alibaba.fastjson2.JSONB.Constants.BC_TYPED_ANY;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;

public class ObjectWriterAdapter<T> implements ObjectWriter<T> {

    boolean hasFilter;

    PropertyPreFilter propertyPreFilter;

    PropertyFilter propertyFilter;

    NameFilter nameFilter;

    ValueFilter valueFilter;

    static final String TYPE = "@type";

    final Class objectClass;

    final List<FieldWriter> fieldWriters;

    protected final FieldWriter[] fieldWriterArray;

    final String typeKey;

    byte[] typeKeyJSONB;

    protected final String typeName;

    protected final long typeNameHash;

    protected long typeNameSymbolCache;

    protected final byte[] typeNameJSONB;

    byte[] nameWithColonUTF8;

    char[] nameWithColonUTF16;

    final long features;

    final long[] hashCodes;

    final short[] mapping;

    final boolean hasValueField;

    final boolean serializable;

    final boolean containsNoneFieldGetter;

    final boolean googleCollection;

    public ObjectWriterAdapter(Class<T> objectClass, List<FieldWriter> fieldWriters) {
        this(objectClass, null, null, 0, fieldWriters);
    }

    public ObjectWriterAdapter(Class<T> objectClass, String typeKey, String typeName, long features, List<FieldWriter> fieldWriters) {
        if (typeName == null && objectClass != null) {
            if (Enum.class.isAssignableFrom(objectClass) && !objectClass.isEnum()) {
                typeName = objectClass.getSuperclass().getName();
            } else {
                typeName = TypeUtils.getTypeName(objectClass);
            }
        }
        this.objectClass = objectClass;
        this.typeKey = typeKey == null || typeKey.isEmpty() ? TYPE : typeKey;
        this.typeName = typeName;
        this.typeNameHash = typeName != null ? Fnv.hashCode64(typeName) : 0;
        this.typeNameJSONB = JSONB.toBytes(typeName);
        this.features = features;
        this.fieldWriters = fieldWriters;
        this.serializable = objectClass == null || java.io.Serializable.class.isAssignableFrom(objectClass);
        this.googleCollection = "com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(typeName) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(typeName);
        this.fieldWriterArray = new FieldWriter[fieldWriters.size()];
        fieldWriters.toArray(fieldWriterArray);
        this.hasValueField = fieldWriterArray.length == 1 && (fieldWriterArray[0].features & FieldInfo.VALUE_MASK) != 0;
        boolean containsNoneFieldGetter = false;
        long[] hashCodes = new long[fieldWriterArray.length];
        for (int i = 0; i < fieldWriterArray.length; i++) {
            FieldWriter fieldWriter = fieldWriterArray[i];
            long hashCode = Fnv.hashCode64(fieldWriter.fieldName);
            hashCodes[i] = hashCode;
            if (fieldWriter.method != null && (fieldWriter.features & FieldInfo.FIELD_MASK) == 0) {
                containsNoneFieldGetter = true;
            }
        }
        this.containsNoneFieldGetter = containsNoneFieldGetter;
        this.hashCodes = Arrays.copyOf(hashCodes, hashCodes.length);
        Arrays.sort(this.hashCodes);
        mapping = new short[this.hashCodes.length];
        for (int i = 0; i < hashCodes.length; i++) {
            long hashCode = hashCodes[i];
            int index = Arrays.binarySearch(this.hashCodes, hashCode);
            mapping[index] = (short) i;
        }
    }

    @Override
    public long getFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FieldWriter getFieldWriter(long hashCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean hasFilter(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final boolean hasFilter0(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPropertyFilter(PropertyFilter propertyFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValueFilter(ValueFilter valueFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNameFilter(NameFilter nameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPropertyPreFilter(PropertyPreFilter propertyPreFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeArrayMappingJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final void writeClassInfo(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean writeClassInfoSymbol(JSONWriter jsonWriter, SymbolTable symbolTable) {
        int symbolTableIdentity = System.identityHashCode(symbolTable);
        int symbol;
        if (typeNameSymbolCache == 0) {
            symbol = symbolTable.getOrdinalByHashCode(typeNameHash);
            if (symbol != -1) {
                typeNameSymbolCache = ((long) symbol << 32) | symbolTableIdentity;
            }
        } else {
            int identity = (int) typeNameSymbolCache;
            if (identity == symbolTableIdentity) {
                symbol = (int) (typeNameSymbolCache >> 32);
            } else {
                symbol = symbolTable.getOrdinalByHashCode(typeNameHash);
                if (symbol != -1) {
                    typeNameSymbolCache = ((long) symbol << 32) | symbolTableIdentity;
                }
            }
        }
        if (symbol != -1) {
            jsonWriter.writeRaw(BC_TYPED_ANY);
            jsonWriter.writeInt32(-symbol);
            return true;
        }
        return false;
    }

    @Override
    public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> toMap(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<FieldWriter> getFieldWriters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    byte[] jsonbClassInfo;

    @Override
    public boolean writeTypeInfo(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeWithFilter(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject toJSONObject(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject toJSONObject(T object, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void errorOnNoneSerializable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
