package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.function.ToCharFunction;
import com.alibaba.fastjson2.function.ToFloatFunction;
import com.alibaba.fastjson2.introspect.PropertyAccessor;
import com.alibaba.fastjson2.introspect.PropertyAccessorFactory;
import com.alibaba.fastjson2.util.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.zip.GZIPOutputStream;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;
import static com.alibaba.fastjson2.util.JDKUtils.UNSAFE;
import static java.time.temporal.ChronoField.SECOND_OF_DAY;
import static java.time.temporal.ChronoField.YEAR;

public abstract class FieldWriter<T> implements Comparable {

    protected final PropertyAccessor propertyAccessor;

    public final String fieldName;

    public final Type fieldType;

    public final Class fieldClass;

    public final long features;

    public final int ordinal;

    public final String format;

    public final Locale locale;

    public final DecimalFormat decimalFormat;

    public final String label;

    public final Field field;

    public final Method method;

    protected Function function;

    protected final long fieldOffset;

    protected final boolean primitive;

    final long hashCode;

    final byte[] nameWithColonUTF8;

    final char[] nameWithColonUTF16;

    final byte[] nameJSONB;

    long nameSymbolCache;

    final boolean fieldClassSerializable;

    final JSONWriter.Path rootParentPath;

    final boolean symbol;

    final boolean trim;

    final boolean raw;

    final boolean managedReference;

    final boolean backReference;

    transient JSONWriter.Path path;

    volatile ObjectWriter initObjectWriter;

    Object defaultValue;

    static final AtomicReferenceFieldUpdater<FieldWriter, ObjectWriter> initObjectWriterUpdater = AtomicReferenceFieldUpdater.newUpdater(FieldWriter.class, ObjectWriter.class, "initObjectWriter");

    FieldWriter(String name, int ordinal, long features, String format, Locale locale, String label, Type fieldType, Class fieldClass, Field field, Method method) {
        this(name, ordinal, features, format, locale, label, fieldType, fieldClass, field, method, null);
    }

    FieldWriter(String name, int ordinal, long features, String format, Locale locale, String label, Type fieldType, Class fieldClass, Field field, Method method, Object function) {
        if ("string".equals(format) && fieldClass != String.class) {
            features |= WriteNonStringValueAsString.mask;
        }
        this.fieldName = name;
        this.ordinal = ordinal;
        this.format = format;
        this.locale = locale;
        this.label = label;
        this.hashCode = Fnv.hashCode64(name);
        this.features = features;
        this.fieldType = TypeUtils.intern(fieldType);
        this.fieldClass = fieldClass;
        this.fieldClassSerializable = fieldClass != null && (Serializable.class.isAssignableFrom(fieldClass) || !Modifier.isFinal(fieldClass.getModifiers()));
        this.field = field;
        this.method = method;
        this.primitive = fieldClass.isPrimitive();
        this.nameJSONB = JSONB.toBytes(fieldName);
        DecimalFormat decimalFormat = null;
        if (format != null && (fieldClass == float.class || fieldClass == float[].class || fieldClass == Float.class || fieldClass == Float[].class || fieldClass == double.class || fieldClass == double[].class || fieldClass == Double.class || fieldClass == Double[].class || fieldClass == BigDecimal.class || fieldClass == BigDecimal[].class)) {
            decimalFormat = new DecimalFormat(format);
        }
        this.decimalFormat = decimalFormat;
        long fieldOffset = -1L;
        if (field != null) {
            fieldOffset = UNSAFE.objectFieldOffset(field);
        }
        this.fieldOffset = fieldOffset;
        this.symbol = "symbol".equals(format);
        this.trim = "trim".equals(format);
        this.raw = (features & FieldInfo.RAW_VALUE_MASK) != 0;
        this.managedReference = (features & ReferenceDetection.mask) != 0;
        this.backReference = (features & FieldInfo.BACKR_REFERENCE) != 0;
        this.rootParentPath = new JSONWriter.Path(JSONWriter.Path.ROOT, name);
        int nameLength = name.length();
        int utflen = nameLength + 3;
        for (int i = 0; i < nameLength; ++i) {
            char c = name.charAt(i);
            if ((c >= 0x0001) && (c <= 0x007F)) {
                // skip
            } else if (c > 0x07FF) {
                utflen += 2;
            } else {
                utflen += 1;
            }
        }
        byte[] bytes = new byte[utflen];
        int off = 0;
        bytes[off++] = '"';
        for (int i = 0; i < nameLength; ++i) {
            char c = name.charAt(i);
            if ((c >= 0x0001) && (c <= 0x007F)) {
                bytes[off++] = (byte) c;
            } else if (c > 0x07FF) {
                // 2 bytes, 11 bits
                bytes[off++] = (byte) (0xE0 | ((c >> 12) & 0x0F));
                bytes[off++] = (byte) (0x80 | ((c >> 6) & 0x3F));
                bytes[off++] = (byte) (0x80 | ((c) & 0x3F));
            } else {
                bytes[off++] = (byte) (0xC0 | ((c >> 6) & 0x1F));
                bytes[off++] = (byte) (0x80 | ((c) & 0x3F));
            }
        }
        bytes[off++] = '"';
        bytes[off] = ':';
        nameWithColonUTF8 = bytes;
        char[] chars = new char[nameLength + 3];
        chars[0] = '"';
        name.getChars(0, name.length(), chars, 1);
        chars[chars.length - 2] = '"';
        chars[chars.length - 1] = ':';
        nameWithColonUTF16 = chars;
        propertyAccessor = createPropertyAccessor(name, fieldType, fieldClass, field, method, function);
        if (function instanceof Function) {
            this.function = (Function) function;
        }
    }

    private static PropertyAccessor createPropertyAccessor(String name, Type fieldType, Class fieldClass, Field field, Method method, Object function) {
        PropertyAccessor propertyAccessor;
        PropertyAccessorFactory factory = JSONFactory.PROPERTY_ACCESSOR_FACTORY;
        if (function instanceof Function) {
            propertyAccessor = factory.create(name, fieldClass, fieldType, (Function) function, null);
        } else if (function instanceof Predicate) {
            propertyAccessor = factory.create(name, (Predicate) function, null);
        } else if (function instanceof ToFloatFunction) {
            propertyAccessor = factory.create(name, (ToFloatFunction) function, null);
        } else if (function instanceof ToDoubleFunction) {
            propertyAccessor = factory.create(name, (ToDoubleFunction) function, null);
        } else if (function instanceof ToCharFunction) {
            propertyAccessor = factory.create(name, (ToCharFunction) function, null);
        } else if (function instanceof java.util.function.ToIntFunction) {
            propertyAccessor = factory.create(name, (java.util.function.ToIntFunction) function, null);
        } else if (function instanceof com.alibaba.fastjson2.function.ToByteFunction) {
            propertyAccessor = factory.create(name, (com.alibaba.fastjson2.function.ToByteFunction) function, null);
        } else if (function instanceof com.alibaba.fastjson2.function.ToShortFunction) {
            propertyAccessor = factory.create(name, (com.alibaba.fastjson2.function.ToShortFunction) function, null);
        } else if (function instanceof java.util.function.ToLongFunction) {
            propertyAccessor = factory.create(name, (java.util.function.ToLongFunction) function, null);
        } else if (method != null) {
            propertyAccessor = factory.create(method);
        } else {
            propertyAccessor = field != null ? factory.create(field) : null;
        }
        return propertyAccessor;
    }

    public boolean isFieldClassSerializable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDateFormatMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDateFormatISO8601() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int writeEnumValueJSONB(byte[] bytes, int off, Enum e, SymbolTable symbolTable, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeEnumJSONB(JSONWriter jsonWriter, Enum e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectWriter getInitWriter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean unwrapped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeFieldNameJSONB(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int writeFieldNameJSONB(byte[] bytes, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int writeFieldNameJSONB(byte[] bytes, int off, JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void writeFieldName(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean writeFieldNameSymbol(JSONWriter jsonWriter, SymbolTable symbolTable) {
        int symbolTableIdentity = System.identityHashCode(symbolTable);
        int symbol;
        if (nameSymbolCache == 0) {
            symbol = symbolTable.getOrdinalByHashCode(hashCode);
            nameSymbolCache = ((long) symbol << 32) | symbolTableIdentity;
        } else {
            if ((int) nameSymbolCache == symbolTableIdentity) {
                symbol = (int) (nameSymbolCache >> 32);
            } else {
                symbol = symbolTable.getOrdinalByHashCode(hashCode);
                nameSymbolCache = ((long) symbol << 32) | symbolTableIdentity;
            }
        }
        if (symbol != -1) {
            jsonWriter.writeSymbol(-symbol);
            return true;
        }
        return false;
    }

    public int writeFieldNameSymbol(SymbolTable symbolTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRefDetect(Object object, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final JSONWriter.Path getRootParentPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final JSONWriter.Path getPath(JSONWriter.Path parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getItemType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class getItemClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setDefaultValue(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JSONException errorOnGet(Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getFieldValue(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeEnum(JSONWriter jsonWriter, Enum e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBinary(JSONWriter jsonWriter, byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt16(JSONWriter jsonWriter, short[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt32(JSONWriter jsonWriter, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInt64(JSONWriter jsonWriter, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeString(JSONWriter jsonWriter, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeString(JSONWriter jsonWriter, char[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeFloat(JSONWriter jsonWriter, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDouble(JSONWriter jsonWriter, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBool(JSONWriter jsonWriter, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBool(JSONWriter jsonWriter, boolean[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeFloat(JSONWriter jsonWriter, float[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDouble(JSONWriter jsonWriter, double[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDouble(JSONWriter jsonWriter, Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDate(JSONWriter jsonWriter, boolean writeFieldName, Date value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDate(JSONWriter jsonWriter, long millis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDate(JSONWriter jsonWriter, boolean writeFieldName, long millis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectWriter getItemWriter(JSONWriter writer, Type itemType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void writeValue(JSONWriter jsonWriter, T object);

    public abstract boolean write(JSONWriter jsonWriter, T o);

    public ObjectWriter getObjectWriter(JSONWriter jsonWriter, Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeListValueJSONB(JSONWriter jsonWriter, List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeListValue(JSONWriter jsonWriter, List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeListJSONB(JSONWriter jsonWriter, List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeList(JSONWriter jsonWriter, List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeListStr(JSONWriter jsonWriter, boolean writeFieldName, List<String> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ObjectWriter getObjectWriter(Type fieldType, Class fieldClass, String format, Locale locale, Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Function getFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final boolean writeFloatNull(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final boolean writeIntNull(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
