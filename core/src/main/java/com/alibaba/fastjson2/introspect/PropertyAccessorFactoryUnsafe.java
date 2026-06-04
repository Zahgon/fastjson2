package com.alibaba.fastjson2.introspect;

import com.alibaba.fastjson2.JSONException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import static com.alibaba.fastjson2.util.JDKUtils.UNSAFE;

/**
 * A specialized property accessor factory that uses Unsafe operations for field access
 * to provide better performance compared to reflection-based access.
 * This factory creates property accessors that use direct memory access via Unsafe
 * to get and set field values, which is faster than traditional reflection.
 * <p>
 * Note: This factory is named "Unsafe" because it uses sun.misc.Unsafe, which is
 * not part of the standard Java API and may not be available in all JVM implementations.
 * </p>
 * <p>
 * This class extends PropertyAccessorFactory and overrides specific methods to provide
 * Unsafe-based implementations for field access while maintaining compatibility with
 * the parent class's method-based and function-based access patterns.
 * </p>
 */
@SuppressWarnings("ALL")
public final class PropertyAccessorFactoryUnsafe extends PropertyAccessorFactoryLambda {

    /**
     * Creates an Unsafe-based property accessor for the specified field.
     * This method analyzes the field type and returns an appropriate
     * accessor implementation optimized for that type using Unsafe operations.
     *
     * @param field the field to create an accessor for
     * @return a PropertyAccessor instance for the specified field using Unsafe operations
     */
    protected PropertyAccessor createInternal(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Abstract base class for Unsafe-based field accessors.
     * Provides common functionality for accessing fields using Unsafe operations,
     * which are faster than traditional reflection-based access.
     */
    abstract static class FieldAccessorUnsafe extends FieldAccessor {

        final long fieldOffset;

        public FieldAccessorUnsafe(Field field) {
            super(field);
            this.fieldOffset = UNSAFE.objectFieldOffset(field);
        }
    }

    /**
     * Unsafe-based field accessor implementation for boolean-typed properties.
     * Provides efficient getter and setter operations for boolean fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeBooleanValue extends FieldAccessorUnsafe implements PropertyAccessorBooleanValue {

        public FieldAccessorUnsafeBooleanValue(Field field) {
            super(field);
        }

        @Override
        public boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for byte-typed properties.
     * Provides efficient getter and setter operations for byte fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeByteValue extends FieldAccessorUnsafe implements PropertyAccessorByteValue {

        public FieldAccessorUnsafeByteValue(Field field) {
            super(field);
        }

        @Override
        public byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for short-typed properties.
     * Provides efficient getter and setter operations for short fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeShortValue extends FieldAccessorUnsafe implements PropertyAccessorShortValue {

        public FieldAccessorUnsafeShortValue(Field field) {
            super(field);
        }

        @Override
        public short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for int-typed properties.
     * Provides efficient getter and setter operations for int fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeIntValue extends FieldAccessorUnsafe implements PropertyAccessorIntValue {

        public FieldAccessorUnsafeIntValue(Field field) {
            super(field);
        }

        @Override
        public int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for Boolean-typed properties.
     * Provides efficient getter and setter operations for Boolean fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeBoolean extends FieldAccessorUnsafe implements PropertyAccessorBoolean {

        public FieldAccessorUnsafeBoolean(Field field) {
            super(field);
        }

        @Override
        public Boolean getBoolean(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setBoolean(Object object, Boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for Byte-typed properties.
     * Provides efficient getter and setter operations for Byte fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeByte extends FieldAccessorUnsafe implements PropertyAccessorByte {

        public FieldAccessorUnsafeByte(Field field) {
            super(field);
        }

        @Override
        public Byte getByte(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setByte(Object object, Byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for Character-typed properties.
     * Provides efficient getter and setter operations for Character fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeCharacter extends FieldAccessorUnsafe implements PropertyAccessorCharacter {

        public FieldAccessorUnsafeCharacter(Field field) {
            super(field);
        }

        @Override
        public Character getCharacter(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setCharacter(Object object, Character value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for Short-typed properties.
     * Provides efficient getter and setter operations for Short fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeShort extends FieldAccessorUnsafe implements PropertyAccessorShort {

        public FieldAccessorUnsafeShort(Field field) {
            super(field);
        }

        @Override
        public Short getShort(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setShort(Object object, Short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for Integer-typed properties.
     * Provides efficient getter and setter operations for Integer fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeInteger extends FieldAccessorUnsafe implements PropertyAccessorInteger {

        public FieldAccessorUnsafeInteger(Field field) {
            super(field);
        }

        @Override
        public Integer getInteger(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setInteger(Object object, Integer value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for Long-typed properties.
     * Provides efficient getter and setter operations for Long fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeLong extends FieldAccessorUnsafe implements PropertyAccessorLong {

        public FieldAccessorUnsafeLong(Field field) {
            super(field);
        }

        @Override
        public Long getLong(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setLong(Object object, Long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for Float-typed properties.
     * Provides efficient getter and setter operations for Float fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeFloat extends FieldAccessorUnsafe implements PropertyAccessorFloat {

        public FieldAccessorUnsafeFloat(Field field) {
            super(field);
        }

        @Override
        public Float getFloat(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setFloat(Object object, Float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for Double-typed properties.
     * Provides efficient getter and setter operations for Double fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeDouble extends FieldAccessorUnsafe implements PropertyAccessorDouble {

        public FieldAccessorUnsafeDouble(Field field) {
            super(field);
        }

        @Override
        public Double getDouble(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setDouble(Object object, Double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for long-typed properties.
     * Provides efficient getter and setter operations for long fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeLongValue extends FieldAccessorUnsafe implements PropertyAccessorLongValue {

        public FieldAccessorUnsafeLongValue(Field field) {
            super(field);
        }

        @Override
        public long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for float-typed properties.
     * Provides efficient getter and setter operations for float fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeFloatValue extends FieldAccessorUnsafe implements PropertyAccessorFloatValue {

        public FieldAccessorUnsafeFloatValue(Field field) {
            super(field);
        }

        @Override
        public float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for double-typed properties.
     * Provides efficient getter and setter operations for double fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeDoubleValue extends FieldAccessorUnsafe implements PropertyAccessorDoubleValue {

        public FieldAccessorUnsafeDoubleValue(Field field) {
            super(field);
        }

        @Override
        public double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for char-typed properties.
     * Provides efficient getter and setter operations for char fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeCharValue extends FieldAccessorUnsafe implements PropertyAccessorCharValue {

        public FieldAccessorUnsafeCharValue(Field field) {
            super(field);
        }

        @Override
        public char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for Object-typed properties.
     * Provides efficient getter and setter operations for Object fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeObject extends FieldAccessorUnsafe implements PropertyAccessorObject {

        public FieldAccessorUnsafeObject(Field field) {
            super(field);
        }

        @Override
        public Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Object typeCheck(Object value) {
            if (value == null || propertyClass.isAssignableFrom(value.getClass())) {
                return value;
            }
            throw typeCheckError(value);
        }

        private JSONException typeCheckError(Object value) {
            return new JSONException("set " + name() + " error, type not support " + value.getClass());
        }
    }

    /**
     * Unsafe-based field accessor implementation for String-typed properties.
     * Provides efficient getter and setter operations for String fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeString extends FieldAccessorUnsafe implements PropertyAccessorString {

        public FieldAccessorUnsafeString(Field field) {
            super(field);
        }

        @Override
        public String getString(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setString(Object object, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for BigInteger-typed properties.
     * Provides efficient getter and setter operations for BigInteger fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeBigInteger extends FieldAccessorUnsafe implements PropertyAccessorBigInteger {

        public FieldAccessorUnsafeBigInteger(Field field) {
            super(field);
        }

        @Override
        public BigInteger getBigInteger(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setBigInteger(Object object, BigInteger value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for BigDecimal-typed properties.
     * Provides efficient getter and setter operations for BigDecimal fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeBigDecimal extends FieldAccessorUnsafe implements PropertyAccessorBigDecimal {

        public FieldAccessorUnsafeBigDecimal(Field field) {
            super(field);
        }

        @Override
        public BigDecimal getBigDecimal(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setBigDecimal(Object object, BigDecimal value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Unsafe-based field accessor implementation for Number-typed properties.
     * Provides efficient getter and setter operations for Number fields using Unsafe operations.
     */
    static final class FieldAccessorUnsafeNumber extends FieldAccessorUnsafe implements PropertyAccessorNumber {

        public FieldAccessorUnsafeNumber(Field field) {
            super(field);
        }

        @Override
        public Number getNumber(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setNumber(Object object, Number value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
