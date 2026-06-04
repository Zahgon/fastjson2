package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.function.*;
import com.alibaba.fastjson2.introspect.PropertyAccessor;
import com.alibaba.fastjson2.introspect.PropertyAccessorFactory;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.JdbcSupport;
import com.alibaba.fastjson2.util.TypeUtils;
import java.io.Serializable;
import java.lang.reflect.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.*;
import java.util.*;
import java.util.function.*;
import static com.alibaba.fastjson2.util.JDKUtils.*;

public abstract class FieldReader<T> implements Comparable<FieldReader> {

    public final int ordinal;

    public final String fieldName;

    public final Class fieldClass;

    public final Type fieldType;

    public final long features;

    public final String format;

    public final Method method;

    public final Field field;

    protected final PropertyAccessor propertyAccessor;

    protected final long fieldOffset;

    public final Object defaultValue;

    public final Locale locale;

    public final JSONSchema schema;

    final boolean fieldClassSerializable;

    final long fieldNameHash;

    final long fieldNameHashLCase;

    final Parameter parameter;

    final String paramName;

    final long paramNameHash;

    volatile ObjectReader reader;

    volatile JSONPath referenceCache;

    final boolean noneStaticMemberClass;

    final boolean readOnly;

    Type itemType;

    Class itemClass;

    volatile ObjectReader itemReader;

    final BiConsumer function;

    public FieldReader(String fieldName, Type fieldType, Class fieldClass, int ordinal, long features, String format, Locale locale, Object defaultValue, JSONSchema schema, Method method, Field field) {
        this(fieldName, fieldType, fieldClass, ordinal, features, format, locale, defaultValue, schema, method, field, null, null, null);
    }

    public FieldReader(String fieldName, Type fieldType, Class fieldClass, int ordinal, long features, String format, Locale locale, Object defaultValue, JSONSchema schema, Method method, Field field, Object function, String paramName, Parameter parameter) {
        this.fieldName = fieldName;
        this.fieldType = fieldType;
        this.fieldClass = fieldClass;
        this.fieldClassSerializable = fieldClass != null && (Serializable.class.isAssignableFrom(fieldClass) || Modifier.isInterface(fieldClass.getModifiers()) || BeanUtils.isRecord(fieldClass) || fieldClass.isPrimitive());
        this.features = features;
        this.fieldNameHash = Fnv.hashCode64(fieldName);
        this.fieldNameHashLCase = Fnv.hashCode64LCase(fieldName);
        this.ordinal = ordinal;
        this.format = format;
        this.locale = locale;
        this.defaultValue = defaultValue;
        this.schema = schema;
        this.method = method;
        this.field = field;
        this.paramName = paramName;
        this.paramNameHash = paramName != null ? Fnv.hashCode64(paramName) : 0;
        this.parameter = parameter;
        boolean readOnly = false;
        if (method != null && method.getParameterCount() == 0) {
            readOnly = true;
        } else if (field != null && Modifier.isFinal(field.getModifiers())) {
            readOnly = true;
        }
        this.readOnly = readOnly;
        this.propertyAccessor = createPropertyAccessor(fieldName, fieldType, fieldClass, method, field, function, schema);
        this.function = function instanceof BiConsumer ? (BiConsumer) function : null;
        long fieldOffset = -1L;
        if (field != null && (features & FieldInfo.DISABLE_UNSAFE) == 0) {
            fieldOffset = UNSAFE.objectFieldOffset(field);
        }
        this.fieldOffset = fieldOffset;
        if (fieldOffset == -1 && field != null && method == null) {
            try {
                field.setAccessible(true);
            } catch (Throwable e) {
                JDKUtils.setReflectErrorLast(e);
            }
        }
        Class declaringClass = null;
        if (method != null) {
            declaringClass = method.getDeclaringClass();
        } else if (field != null) {
            declaringClass = field.getDeclaringClass();
        }
        this.noneStaticMemberClass = BeanUtils.isNoneStaticMemberClass(declaringClass, fieldClass);
    }

    private PropertyAccessor createPropertyAccessor(String fieldName, Type fieldType, Class fieldClass, Method method, Field field, Object function, JSONSchema schema) {
        PropertyAccessorFactory factory = JSONFactory.PROPERTY_ACCESSOR_FACTORY;
        BiFunction<PropertyAccessor, Throwable, RuntimeException> exceptionHandler = (p, e) -> new JSONException("set PropertyAccessor failed: " + p.name() + ", " + e);
        PropertyAccessor propertyAccessor;
        if (function instanceof BiConsumer) {
            propertyAccessor = factory.create(fieldName, fieldClass, fieldType, null, (BiConsumer) function, exceptionHandler);
        } else if (function instanceof ObjDoubleConsumer) {
            propertyAccessor = factory.create(fieldName, null, (ObjDoubleConsumer) function);
        } else if (function instanceof ObjBoolConsumer) {
            propertyAccessor = factory.create(fieldName, null, (ObjBoolConsumer) function);
        } else if (function instanceof ObjFloatConsumer) {
            propertyAccessor = factory.create(fieldName, null, (ObjFloatConsumer) function);
        } else if (function instanceof ObjByteConsumer) {
            propertyAccessor = factory.create(fieldName, null, (ObjByteConsumer) function);
        } else if (function instanceof ObjIntConsumer) {
            propertyAccessor = factory.create(fieldName, null, (ObjIntConsumer) function);
        } else if (function instanceof ObjLongConsumer) {
            propertyAccessor = factory.create(fieldName, null, (ObjLongConsumer) function);
        } else if (function instanceof ObjCharConsumer) {
            propertyAccessor = factory.create(fieldName, null, (ObjCharConsumer) function);
        } else if (function instanceof ObjShortConsumer) {
            propertyAccessor = factory.create(fieldName, null, (ObjShortConsumer) function);
        } else if (function instanceof Function) {
            // readOnly
            propertyAccessor = factory.create(fieldName, fieldClass, fieldType, (Function) function, null);
        } else if (method != null) {
            propertyAccessor = factory.create(method, exceptionHandler);
        } else {
            propertyAccessor = field != null ? factory.create(field) : null;
        }
        if (schema != null) {
            propertyAccessor = schema(propertyAccessor, schema);
        }
        return propertyAccessor;
    }

    private static PropertyAccessor schema(PropertyAccessor propertyAccessor, JSONSchema schema) {
        PropertyAccessorFactory factory = JSONFactory.PROPERTY_ACCESSOR_FACTORY;
        Class fieldClass = propertyAccessor.propertyClass();
        if (fieldClass == boolean.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (ObjBoolConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == Boolean.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == byte.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (ObjByteConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == Byte.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == char.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (ObjCharConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == Character.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == short.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (ObjShortConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == Short.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == int.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (ObjIntConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == Integer.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == long.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (ObjLongConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == Long.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == float.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (ObjFloatConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == Float.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == double.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (ObjDoubleConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == Double.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == String.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == BigInteger.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else if (fieldClass == BigDecimal.class) {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        } else {
            propertyAccessor = factory.create(propertyAccessor, null, (BiConsumer) (o, v) -> schema.assertValidate(v));
        }
        return propertyAccessor;
    }

    public void acceptDefaultValue(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectReader getObjectReader(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectReader getObjectReader(JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectReader getObjectReader(ObjectReaderProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getItemType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class getItemClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getItemClassHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addResolveTask(JSONReader jsonReader, Object object, String reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(FieldReader o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUnwrapped() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addResolveTask(JSONReader jsonReader, List object, int i, String reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readFieldValueJSONB(JSONReader jsonReader, T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract Object readFieldValue(JSONReader jsonReader);

    public void accept(T object, boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean supportAcceptType(Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accept(T object, byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accept(T object, short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accept(T object, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accept(T object, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accept(T object, char value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accept(T object, float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accept(T object, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void accept(T object, Object value);

    protected void acceptAny(T object, Object fieldValue, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void readFieldValue(JSONReader jsonReader, T object);

    public ObjectReader checkObjectAutoType(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReadOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectReader getInitReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void processExtra(JSONReader jsonReader, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void acceptExtra(Object object, String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectReader getItemObjectReader(JSONReader.Context ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectReader getItemObjectReader(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ObjectReader createFormattedObjectReader(Type fieldType, Class fieldClass, String format, Locale locale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BiConsumer getFunction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean sameTo(FieldReader other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean belongTo(Class clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getActualFieldName(FieldReader fieldReader) {
        String name = fieldReader.method.getName();
        return fieldReader.isReadOnly() ? BeanUtils.getterName(name, PropertyNamingStrategy.CamelCase.name()) : BeanUtils.setterName(name, PropertyNamingStrategy.CamelCase.name());
    }

    private boolean needCompareToActualFieldClass(Class clazz) {
        return clazz.isEnum() || clazz.isInterface();
    }

    public final boolean isParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
