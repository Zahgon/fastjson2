package com.alibaba.fastjson2.introspect;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.function.*;
import com.alibaba.fastjson2.internal.Cast;
import com.alibaba.fastjson2.util.BeanUtils;
import java.lang.reflect.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.function.*;
import java.util.function.ObjLongConsumer;
import static com.alibaba.fastjson2.internal.Cast.*;

/**
 * A factory class for creating property accessors that provide efficient
 * getter and setter operations for object properties using reflection,
 * method handles, or functional interfaces.
 *
 * <p>This factory supports different types of property access mechanisms:
 * <ul>
 *   <li>Field-based access - Direct field access using reflection</li>
 *   <li>Method-based access - Getter/setter method invocation</li>
 *   <li>Functional access - Using functional interfaces for custom access logic</li>
 * </ul>
 *
 * <p>The factory creates specialized accessor implementations for different
 * data types (primitives, String, BigInteger, BigDecimal) to optimize
 * performance and avoid boxing/unboxing overhead where possible.
 *
 * @since 2.0
 */
@SuppressWarnings("ALL")
public class PropertyAccessorFactory {

    /**
     * Creates a Supplier that can instantiate objects using the given constructor.
     * This method provides a way to create object instances via constructor reflection
     * in a functional programming style.
     *
     * @param constructor the constructor to use for object instantiation
     * @return a Supplier that creates new instances using the provided constructor
     */
    public Supplier createSupplier(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Function that can instantiate objects using the given constructor.
     * @param constructor the constructor to use for object instantiation
     * @return a Function that creates new instances using the provided constructor
     */
    public Function createFunction(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Function that can instantiate objects using the given constructor.
     * @param constructor the constructor to use for object instantiation
     * @return a Function that creates new instances using the provided constructor
     */
    public IntFunction createIntFunction(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Function that can instantiate objects using the given constructor.
     * @param constructor the constructor to use for object instantiation
     * @return a Function that creates new instances using the provided constructor
     */
    public LongFunction createLongFunction(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Function that can instantiate objects using the given constructor.
     * @param constructor the constructor to use for object instantiation
     * @return a Function that creates new instances using the provided constructor
     */
    public DoubleFunction createDoubleFunction(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a BiFunction that can instantiate objects using the given constructor.
     * @param constructor the constructor to use for object instantiation
     * @return a BiFunction that creates new instances using the provided constructor
     */
    public BiFunction createBiFunction(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Base class for Constructor-based Function implementations.
     * Handles constructor accessibility and instantiation errors.
     */
    abstract static class ConstructorFunctionBase {

        protected final Constructor constructor;

        public ConstructorFunctionBase(Constructor constructor) {
            this.constructor = constructor;
            setAccessible();
        }

        /**
         * Makes the constructor accessible, handling any security exceptions
         * that might occur during the process.
         */
        protected void setAccessible() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Creates a specific JSON exception for constructor accessibility errors.
         *
         * @param e the original exception that occurred
         * @return a JSONException with detailed error information
         */
        protected JSONException errorOnSetAccessible(Exception e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Creates a specific JSON exception for constructor instantiation errors.
         *
         * @param e the original exception that occurred
         * @return a JSONException with detailed error information
         */
        protected JSONException errorOnNewInstance(Exception e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A Supplier implementation that uses reflection to create new instances
     * of a class via its constructor. This class handles constructor accessibility
     * and instantiation errors appropriately.
     */
    static final class ConstructorSupplier extends ConstructorFunctionBase implements Supplier {

        public ConstructorSupplier(Constructor constructor) {
            super(constructor);
        }

        /**
         * Creates a new instance of the class using the constructor.
         *
         * @return a new instance of the class
         * @throws JSONException if instantiation fails
         */
        @Override
        public Object get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ConstructorFunction extends ConstructorFunctionBase implements Function {

        /**
         * Creates a ConstructorSupplier for the given constructor.
         * Automatically makes the constructor accessible.
         *
         * @param constructor the constructor to use for instantiation
         */
        public ConstructorFunction(Constructor constructor) {
            super(constructor);
        }

        @Override
        public Object apply(Object arg) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A Supplier implementation that uses reflection to create new instances
     * of a class via its constructor. This class handles constructor accessibility
     * and instantiation errors appropriately.
     */
    static final class ConstructorIntFunction extends ConstructorFunctionBase implements IntFunction {

        /**
         * Creates a ConstructorSupplier for the given constructor.
         * Automatically makes the constructor accessible.
         *
         * @param constructor the constructor to use for instantiation
         */
        public ConstructorIntFunction(Constructor constructor) {
            super(constructor);
        }

        @Override
        public Object apply(int arg) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A Supplier implementation that uses reflection to create new instances
     * of a class via its constructor. This class handles constructor accessibility
     * and instantiation errors appropriately.
     */
    static final class ConstructorLongFunction extends ConstructorFunctionBase implements LongFunction {

        /**
         * Creates a ConstructorSupplier for the given constructor.
         * Automatically makes the constructor accessible.
         *
         * @param constructor the constructor to use for instantiation
         */
        public ConstructorLongFunction(Constructor constructor) {
            super(constructor);
        }

        @Override
        public Object apply(long arg) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A Supplier implementation that uses reflection to create new instances
     * of a class via its constructor. This class handles constructor accessibility
     * and instantiation errors appropriately.
     */
    static final class ConstructorDoubleFunction extends ConstructorFunctionBase implements DoubleFunction {

        public ConstructorDoubleFunction(Constructor constructor) {
            super(constructor);
        }

        @Override
        public Object apply(double arg) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * A Supplier implementation that uses reflection to create new instances
     * of a class via its constructor. This class handles constructor accessibility
     * and instantiation errors appropriately.
     */
    static final class ConstructorBiFunction extends ConstructorFunctionBase implements BiFunction {

        /**
         * Creates a ConstructorBiFunction for the given constructor.
         * Automatically makes the constructor accessible.
         *
         * @param constructor the constructor to use for instantiation
         */
        public ConstructorBiFunction(Constructor constructor) {
            super(constructor);
        }

        @Override
        public Object apply(Object t, Object u) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Creates a property accessor for the specified field.
     * This method analyzes the field type and returns an appropriate
     * accessor implementation optimized for that type.
     *
     * @param field the field to create an accessor for
     * @return a PropertyAccessor instance for the specified field
     */
    public PropertyAccessor create(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal method to create a field-based property accessor
     * based on the field's type. Returns a specialized accessor
     * implementation depending on the field type (e.g., primitive,
     * String, BigInteger, etc.).
     *
     * @param field the field to create an accessor for
     * @return a specialized FieldAccessor instance for the field type
     */
    protected PropertyAccessor createInternal(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Interface for property accessors that handle boolean-typed properties.
     * Provides methods to get and set boolean values, with conversions to
     * other types as needed.
     */
    protected interface PropertyAccessorBooleanValue extends PropertyAccessor {

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Interface for property accessors that handle byte-typed properties.
     * Provides methods to get and set byte values, with conversions to
     * other types as needed.
     */
    protected interface PropertyAccessorByteValue extends PropertyAccessor {

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Interface for property accessors that handle short-typed properties.
     * Provides methods to get and set short values, with conversions to
     * other types as needed.
     */
    protected interface PropertyAccessorShortValue extends PropertyAccessor {

        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Interface for property accessors that handle int-typed properties.
     * Provides methods to get and set int values, with conversions to
     * other types as needed.
     */
    protected interface PropertyAccessorIntValue extends PropertyAccessor {

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Interface for property accessors that handle long-typed properties.
     * Provides methods to get and set long values, with conversions to
     * other types as needed.
     */
    protected interface PropertyAccessorLongValue extends PropertyAccessor {

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Interface for property accessors that handle float-typed properties.
     * Provides methods to get and set float values, with conversions to
     * other types as needed.
     */
    interface PropertyAccessorFloatValue extends PropertyAccessor {

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Interface for property accessors that handle double-typed properties.
     * Provides methods to get and set double values, with conversions to
     * other types as needed.
     */
    protected interface PropertyAccessorDoubleValue extends PropertyAccessor {

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Interface for property accessors that handle char-typed properties.
     * Provides methods to get and set char values, with conversions to
     * other types as needed.
     */
    protected interface PropertyAccessorCharValue extends PropertyAccessor {

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Interface for property accessors that handle object-typed properties.
     * Provides methods to get and set Object values, with conversions to
     * other types as needed. This is the base interface for non-primitive types.
     */
    protected interface PropertyAccessorObject extends PropertyAccessor {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Interface for property accessors that handle String-typed properties.
     * Provides methods to get and set String values, with conversions to
     * other types as needed.
     */
    protected interface PropertyAccessorString extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the property value as a String.
         *
         * @param object the object to get the property from
         * @return the property value as String
         */
        String getString(Object object);

        /**
         * Sets the property value from a String.
         *
         * @param object the object to set the property on
         * @param value the String value to set
         */
        void setString(Object object, String value);
    }

    /**
     * Interface for property accessors that handle BigInteger-typed properties.
     * Provides methods to get and set BigInteger values, with conversions to
     * other types as needed.
     */
    protected interface PropertyAccessorBigInteger extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the property value as a BigInteger.
         *
         * @param object the object to get the property from
         * @return the property value as BigInteger
         */
        BigInteger getBigInteger(Object object);

        /**
         * Sets the property value from a BigInteger.
         *
         * @param object the object to set the property on
         * @param value the BigInteger value to set
         */
        void setBigInteger(Object object, BigInteger value);
    }

    /**
     * Interface for property accessors that handle BigDecimal-typed properties.
     * Provides methods to get and set BigDecimal values, with conversions to
     * other types as needed.
     */
    protected interface PropertyAccessorBigDecimal extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the property value as a BigDecimal.
         *
         * @param object the object to get the property from
         * @return the property value as BigDecimal
         */
        BigDecimal getBigDecimal(Object object);

        /**
         * Sets the property value from a BigDecimal.
         *
         * @param object the object to set the property on
         * @param value the BigDecimal value to set
         */
        void setBigDecimal(Object object, BigDecimal value);
    }

    protected interface PropertyAccessorBoolean extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setBoolean(Object object, Boolean value);

        Boolean getBoolean(Object object);
    }

    protected interface PropertyAccessorByte extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setByte(Object object, Byte value);

        Byte getByte(Object object);
    }

    protected interface PropertyAccessorCharacter extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default void setString(Object object, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setCharacter(Object object, Character value);

        Character getCharacter(Object object);
    }

    protected interface PropertyAccessorShort extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setShort(Object object, Short value);

        Short getShort(Object object);
    }

    protected interface PropertyAccessorInteger extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setInteger(Object object, Integer value);

        Integer getInteger(Object object);
    }

    protected interface PropertyAccessorLong extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setLong(Object object, Long value);

        Long getLong(Object object);
    }

    protected interface PropertyAccessorFloat extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setFloat(Object object, Float value);

        Float getFloat(Object object);
    }

    protected interface PropertyAccessorDouble extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the property value from a double.
         *
         * @param object the object to set the property on
         * @param value the double value to set
         */
        void setDouble(Object object, Double value);

        /**
         * Gets the property value as a double.
         *
         * @param object the object to get the property from
         * @return the property value as a double
         */
        Double getDouble(Object object);
    }

    protected interface PropertyAccessorNumber extends PropertyAccessorObject {

        @Override
        default byte getByteValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default char getCharValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default short getShortValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default int getIntValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default long getLongValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default float getFloatValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default double getDoubleValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default boolean getBooleanValue(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setByteValue(Object object, byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setCharValue(Object object, char value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setShortValue(Object object, short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setIntValue(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setLongValue(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setFloatValue(Object object, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setDoubleValue(Object object, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default void setBooleanValue(Object object, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setNumber(Object object, Number value);

        Number getNumber(Object object);
    }

    /**
     * Abstract base class for field-based property accessors that use
     * reflection to access field values. Provides common functionality
     * for accessing fields via reflection, including error handling.
     */
    abstract static class FieldAccessorReflect extends FieldAccessor {

        public FieldAccessorReflect(Field field) {
            super(field);
            try {
                field.setAccessible(true);
            } catch (RuntimeException e) {
                throw errorOnSetAccessible(field, e);
            }
        }

        private static JSONException errorOnSetAccessible(Field field, RuntimeException e) {
            return new JSONException(field.toString() + " setAccessible error", e);
        }
    }

    /**
     * Field accessor implementation for boolean-typed properties using reflection.
     * Provides efficient getter and setter operations for boolean fields via reflection.
     */
    static final class FieldAccessorReflectBooleanValue extends FieldAccessorReflect implements PropertyAccessorBooleanValue {

        public FieldAccessorReflectBooleanValue(Field field) {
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
     * Field accessor implementation for byte-typed properties using reflection.
     * Provides efficient getter and setter operations for byte fields via reflection.
     */
    static final class FieldAccessorReflectByteValue extends FieldAccessorReflect implements PropertyAccessorByteValue {

        public FieldAccessorReflectByteValue(Field field) {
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
     * Field accessor implementation for short-typed properties using reflection.
     * Provides efficient getter and setter operations for short fields via reflection.
     */
    static final class FieldAccessorReflectShortValue extends FieldAccessorReflect implements PropertyAccessorShortValue {

        public FieldAccessorReflectShortValue(Field field) {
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
     * Field accessor implementation for int-typed properties using reflection.
     * Provides efficient getter and setter operations for int fields via reflection.
     */
    static final class FieldAccessorReflectIntValue extends FieldAccessorReflect implements PropertyAccessorIntValue {

        public FieldAccessorReflectIntValue(Field field) {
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
     * Field accessor implementation for long-typed properties using reflection.
     * Provides efficient getter and setter operations for long fields via reflection.
     */
    static final class FieldAccessorReflectLongValue extends FieldAccessorReflect implements PropertyAccessorLongValue {

        public FieldAccessorReflectLongValue(Field field) {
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
     * Field accessor implementation for float-typed properties using reflection.
     * Provides efficient getter and setter operations for float fields via reflection.
     */
    static final class FieldAccessorReflectFloatValue extends FieldAccessorReflect implements PropertyAccessorFloatValue {

        public FieldAccessorReflectFloatValue(Field field) {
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
     * Field accessor implementation for double-typed properties using reflection.
     * Provides efficient getter and setter operations for double fields via reflection.
     */
    static final class FieldAccessorReflectDoubleValue extends FieldAccessorReflect implements PropertyAccessorDoubleValue {

        public FieldAccessorReflectDoubleValue(Field field) {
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
     * Field accessor implementation for char-typed properties using reflection.
     * Provides efficient getter and setter operations for char fields via reflection.
     */
    static final class FieldAccessorReflectCharValue extends FieldAccessorReflect implements PropertyAccessorCharValue {

        public FieldAccessorReflectCharValue(Field field) {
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
     * Field accessor implementation for Object-typed properties using reflection.
     * Provides efficient getter and setter operations for Object fields via reflection.
     */
    static final class FieldAccessorReflectObject extends FieldAccessorReflect implements PropertyAccessorObject {

        public FieldAccessorReflectObject(Field field) {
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
    }

    /**
     * Field accessor implementation for String-typed properties using reflection.
     * Provides efficient getter and setter operations for String fields via reflection.
     */
    static final class FieldAccessorReflectString extends FieldAccessorReflect implements PropertyAccessorString {

        public FieldAccessorReflectString(Field field) {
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
     * Field accessor implementation for BigInteger-typed properties using reflection.
     * Provides efficient getter and setter operations for BigInteger fields via reflection.
     */
    static final class FieldAccessorReflectBigInteger extends FieldAccessorReflect implements PropertyAccessorBigInteger {

        public FieldAccessorReflectBigInteger(Field field) {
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
     * Field accessor implementation for BigDecimal-typed properties using reflection.
     * Provides efficient getter and setter operations for BigDecimal fields via reflection.
     */
    static final class FieldAccessorReflectBigDecimal extends FieldAccessorReflect implements PropertyAccessorBigDecimal {

        public FieldAccessorReflectBigDecimal(Field field) {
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

    static final class FieldAccessorReflectBoolean extends FieldAccessorReflect implements PropertyAccessorBoolean {

        public FieldAccessorReflectBoolean(Field field) {
            super(field);
        }

        @Override
        public void setBoolean(Object object, Boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Boolean getBoolean(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FieldAccessorReflectByte extends FieldAccessorReflect implements PropertyAccessorByte {

        public FieldAccessorReflectByte(Field field) {
            super(field);
        }

        @Override
        public void setByte(Object object, Byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Byte getByte(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FieldAccessorReflectCharacter extends FieldAccessorReflect implements PropertyAccessorCharacter {

        public FieldAccessorReflectCharacter(Field field) {
            super(field);
        }

        @Override
        public void setCharacter(Object object, Character value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Character getCharacter(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FieldAccessorReflectShort extends FieldAccessorReflect implements PropertyAccessorShort {

        public FieldAccessorReflectShort(Field field) {
            super(field);
        }

        @Override
        public void setShort(Object object, Short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Short getShort(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FieldAccessorReflectInteger extends FieldAccessorReflect implements PropertyAccessorInteger {

        public FieldAccessorReflectInteger(Field field) {
            super(field);
        }

        @Override
        public void setInteger(Object object, Integer value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Integer getInteger(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FieldAccessorReflectLong extends FieldAccessorReflect implements PropertyAccessorLong {

        public FieldAccessorReflectLong(Field field) {
            super(field);
        }

        @Override
        public void setLong(Object object, Long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Long getLong(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FieldAccessorReflectFloat extends FieldAccessorReflect implements PropertyAccessorFloat {

        public FieldAccessorReflectFloat(Field field) {
            super(field);
        }

        @Override
        public void setFloat(Object object, Float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Float getFloat(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FieldAccessorReflectDouble extends FieldAccessorReflect implements PropertyAccessorDouble {

        public FieldAccessorReflectDouble(Field field) {
            super(field);
        }

        @Override
        public void setDouble(Object object, Double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Double getDouble(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Field accessor implementation for Number-typed properties using reflection.
     * Provides efficient getter and setter operations for Number fields via reflection.
     */
    static final class FieldAccessorReflectNumber extends FieldAccessorReflect implements PropertyAccessorNumber {

        public FieldAccessorReflectNumber(Field field) {
            super(field);
        }

        @Override
        public void setNumber(Object object, Number value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getNumber(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Creates a property accessor for the specified method.
     * This method determines if the method is a getter (no parameters) or setter (one parameter)
     * and creates an appropriate accessor that uses method invocation for property access.
     *
     * @param method the getter or setter method to create an accessor for
     * @return a PropertyAccessor instance for the specified method
     */
    public PropertyAccessor create(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor for the specified method.
     * This method determines if the method is a getter (no parameters) or setter (one parameter)
     * and creates an appropriate accessor that uses method invocation for property access.
     *
     * @param method the getter or setter method to create an accessor for
     * @return a PropertyAccessor instance for the specified method
     */
    public PropertyAccessor create(Method method, BiFunction<PropertyAccessor, Throwable, RuntimeException> exceptionHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using getter and/or setter methods with explicit type information.
     * This method attempts to optimize access by using LambdaMetafactory to create
     * efficient functional interfaces for property access when possible.
     *
     * @param name the property name
     * @param propertyClass the class of the property value
     * @param propertyType the generic type of the property value
     * @param getter the getter method (optional, may be null)
     * @param setter the setter method (optional, may be null)
     * @return a PropertyAccessor instance for the specified getter/setter methods
     */
    public final PropertyAccessor create(String name, Class<?> propertyClass, Type propertyType, Method getter, Method setter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using getter and/or setter methods.
     * Validates that the getter has no parameters and the setter has one parameter.
     * The property type is inferred from the getter's return type or setter's parameter type.
     *
     * @param name the property name
     * @param propertyClass the class of the property value
     * @param propertyType the generic type of the property value
     * @param getter the getter method (optional, may be null)
     * @param setter the setter method (optional, may be null)
     * @return a PropertyAccessor instance for the specified getter/setter methods
     * @throws JSONException if the getter or setter method signatures are invalid
     */
    public PropertyAccessor create(String name, Class<?> propertyClass, Type propertyType, Method getter, Method setter, BiFunction<PropertyAccessor, Throwable, RuntimeException> exceptionHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using functional interfaces for byte property access.
     * Uses ToByteFunction for getting the property value and ObjByteConsumer for setting it.
     *
     * @param name the property name
     * @param getterFunc function to get the byte property value from the object
     * @param setterFunc consumer to set the byte property value on the object
     * @param <T> the type of the object containing the property
     * @return a PropertyAccessor instance using functional interfaces
     */
    public <T> PropertyAccessor create(String name, ToByteFunction<T> getterFunc, ObjByteConsumer<T> setterFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using functional interfaces for short property access.
     * Uses ToShortFunction for getting the property value and ObjShortConsumer for setting it.
     *
     * @param name the property name
     * @param getterFunc function to get the short property value from the object
     * @param setterFunc consumer to set the short property value on the object
     * @param <T> the type of the object containing the property
     * @return a PropertyAccessor instance using functional interfaces
     */
    public <T> PropertyAccessor create(String name, ToShortFunction<T> getterFunc, ObjShortConsumer<T> setterFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using functional interfaces for int property access.
     * Uses ToIntFunction for getting the property value and ObjIntConsumer for setting it.
     *
     * @param name the property name
     * @param getterFunc function to get the int property value from the object
     * @param setterFunc consumer to set the int property value on the object
     * @param <T> the type of the object containing the property
     * @return a PropertyAccessor instance using functional interfaces
     */
    public <T> PropertyAccessor create(String name, ToIntFunction<T> getterFunc, ObjIntConsumer<T> setterFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using functional interfaces for long property access.
     * Uses ToLongFunction for getting the property value and ObjLongConsumer for setting it.
     *
     * @param name the property name
     * @param getterFunc function to get the long property value from the object
     * @param setterFunc consumer to set the long property value on the object
     * @param <T> the type of the object containing the property
     * @return a PropertyAccessor instance using functional interfaces
     */
    public <T> PropertyAccessor create(String name, ToLongFunction<T> getterFunc, ObjLongConsumer<T> setterFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using functional interfaces for float property access.
     * Uses ToFloatFunction for getting the property value and ObjFloatConsumer for setting it.
     *
     * @param name the property name
     * @param getterFunc function to get the float property value from the object
     * @param setterFunc consumer to set the float property value on the object
     * @param <T> the type of the object containing the property
     * @return a PropertyAccessor instance using functional interfaces
     */
    public <T> PropertyAccessor create(String name, ToFloatFunction<T> getterFunc, ObjFloatConsumer<T> setterFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using functional interfaces for double property access.
     * Uses ToDoubleFunction for getting the property value and ObjDoubleConsumer for setting it.
     *
     * @param name the property name
     * @param getterFunc function to get the double property value from the object
     * @param setterFunc consumer to set the double property value on the object
     * @param <T> the type of the object containing the property
     * @return a PropertyAccessor instance using functional interfaces
     */
    public <T> PropertyAccessor create(String name, ToDoubleFunction<T> getterFunc, ObjDoubleConsumer<T> setterFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using functional interfaces for boolean property access.
     * Uses Predicate for getting the property value and ObjBoolConsumer for setting it.
     *
     * @param name the property name
     * @param getterFunc function to get the boolean property value from the object
     * @param setterFunc consumer to set the boolean property value on the object
     * @param <T> the type of the object containing the property
     * @return a PropertyAccessor instance using functional interfaces
     */
    public <T> PropertyAccessor create(String name, Predicate<T> getterFunc, ObjBoolConsumer<T> setterFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using functional interfaces for char property access.
     * Uses ToCharFunction for getting the property value and ObjCharConsumer for setting it.
     *
     * @param name the property name
     * @param getterFunc function to get the char property value from the object
     * @param setterFunc consumer to set the char property value on the object
     * @param <T> the type of the object containing the property
     * @return a PropertyAccessor instance using functional interfaces
     */
    public <T> PropertyAccessor create(String name, ToCharFunction<T> getterFunc, ObjCharConsumer<T> setterFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T, V> PropertyAccessor create(String name, Class<?> propertyClass, Type propertyType, Function<T, V> getterFunc, BiConsumer<T, V> setterFunc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a property accessor using functional interfaces for generic property access.
     * Uses Function for getting the property value and BiConsumer for setting it.
     * Supports String, BigInteger, and BigDecimal types with specialized implementations.
     *
     * @param name the property name
     * @param propertyClass the class of the property value
     * @param propertyType the generic type of the property value
     * @param getterFunc function to get the property value from the object
     * @param setterFunc consumer to set the property value on the object
     * @param <T> the type of the object containing the property
     * @param <V> the type of the property value
     * @return a PropertyAccessor instance using functional interfaces
     */
    public <T, V> PropertyAccessor create(String name, Class<?> propertyClass, Type propertyType, Function<T, V> getterFunc, BiConsumer<T, V> setterFunc, BiFunction<PropertyAccessor, Throwable, RuntimeException> exceptionHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Method accessor implementation for char-typed properties using method invocation.
     * Provides efficient getter and setter operations for char properties via method calls.
     */
    static final class MethodAccessorCharValue extends MethodAccessor implements PropertyAccessorCharValue {

        public MethodAccessorCharValue(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for byte-typed properties using method invocation.
     * Provides efficient getter and setter operations for byte properties via method calls.
     */
    static final class MethodAccessorByteValue extends MethodAccessor implements PropertyAccessorByteValue {

        public MethodAccessorByteValue(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for short-typed properties using method invocation.
     * Provides efficient getter and setter operations for short properties via method calls.
     */
    static final class MethodAccessorShortValue extends MethodAccessor implements PropertyAccessorShortValue {

        public MethodAccessorShortValue(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for int-typed properties using method invocation.
     * Provides efficient getter and setter operations for int properties via method calls.
     */
    static final class MethodAccessorIntValue extends MethodAccessor implements PropertyAccessorIntValue {

        public MethodAccessorIntValue(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for Boolean-typed properties using method invocation.
     * Provides efficient getter and setter operations for Boolean properties via method calls.
     */
    static final class MethodAccessorBoolean extends MethodAccessor implements PropertyAccessorBoolean {

        public MethodAccessorBoolean(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for Byte-typed properties using method invocation.
     * Provides efficient getter and setter operations for Byte properties via method calls.
     */
    static final class MethodAccessorByte extends MethodAccessor implements PropertyAccessorByte {

        public MethodAccessorByte(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for Character-typed properties using method invocation.
     * Provides efficient getter and setter operations for Character properties via method calls.
     */
    static final class MethodAccessorCharacter extends MethodAccessor implements PropertyAccessorCharacter {

        public MethodAccessorCharacter(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for Short-typed properties using method invocation.
     * Provides efficient getter and setter operations for Short properties via method calls.
     */
    static final class MethodAccessorShort extends MethodAccessor implements PropertyAccessorShort {

        public MethodAccessorShort(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for Integer-typed properties using method invocation.
     * Provides efficient getter and setter operations for Integer properties via method calls.
     */
    static final class MethodAccessorInteger extends MethodAccessor implements PropertyAccessorInteger {

        public MethodAccessorInteger(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for Long-typed properties using method invocation.
     * Provides efficient getter and setter operations for Long properties via method calls.
     */
    static final class MethodAccessorLong extends MethodAccessor implements PropertyAccessorLong {

        public MethodAccessorLong(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for Float-typed properties using method invocation.
     * Provides efficient getter and setter operations for Float properties via method calls.
     */
    static final class MethodAccessorFloat extends MethodAccessor implements PropertyAccessorFloat {

        public MethodAccessorFloat(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for Double-typed properties using method invocation.
     * Provides efficient getter and setter operations for Double properties via method calls.
     */
    static final class MethodAccessorDouble extends MethodAccessor implements PropertyAccessorDouble {

        public MethodAccessorDouble(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for long-typed properties using method invocation.
     * Provides efficient getter and setter operations for long properties via method calls.
     */
    static final class MethodAccessorLongValue extends MethodAccessor implements PropertyAccessorLongValue {

        public MethodAccessorLongValue(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for float-typed properties using method invocation.
     * Provides efficient getter and setter operations for float properties via method calls.
     */
    static final class MethodAccessorFloatValue extends MethodAccessor implements PropertyAccessorFloatValue {

        public MethodAccessorFloatValue(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for double-typed properties using method invocation.
     * Provides efficient getter and setter operations for double properties via method calls.
     */
    static final class MethodAccessorDoubleValue extends MethodAccessor implements PropertyAccessorDoubleValue {

        public MethodAccessorDoubleValue(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for boolean-typed properties using method invocation.
     * Provides efficient getter and setter operations for boolean properties via method calls.
     */
    static final class MethodAccessorBooleanValue extends MethodAccessor implements PropertyAccessorBooleanValue {

        public MethodAccessorBooleanValue(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for String-typed properties using method invocation.
     * Provides efficient getter and setter operations for String properties via method calls.
     */
    static final class MethodAccessorString extends MethodAccessor implements PropertyAccessorString {

        public MethodAccessorString(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for BigInteger-typed properties using method invocation.
     * Provides efficient getter and setter operations for BigInteger properties via method calls.
     */
    static final class MethodAccessorBigInteger extends MethodAccessor implements PropertyAccessorBigInteger {

        public MethodAccessorBigInteger(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for BigDecimal-typed properties using method invocation.
     * Provides efficient getter and setter operations for BigDecimal properties via method calls.
     */
    static final class MethodAccessorBigDecimal extends MethodAccessor implements PropertyAccessorBigDecimal {

        public MethodAccessorBigDecimal(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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
     * Method accessor implementation for Object-typed properties using method invocation.
     * Provides efficient getter and setter operations for Object properties via method calls.
     */
    static final class MethodAccessorObject extends MethodAccessor implements PropertyAccessorObject {

        public MethodAccessorObject(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
        }

        @Override
        public Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Method accessor implementation for Number-typed properties using method invocation.
     * Provides efficient getter and setter operations for Number properties via method calls.
     */
    static final class MethodAccessorNumber extends MethodAccessor implements PropertyAccessorNumber {

        public MethodAccessorNumber(String name, Type propertyType, Class<?> propertyClass, Method getter, Method setter) {
            super(name, propertyType, propertyClass, getter, setter);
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

    /**
     * Function accessor implementation for byte-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for byte properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorByteValue<T> extends FunctionAccessor<T> implements PropertyAccessorByteValue {

        private final ToByteFunction<T> getterFunc;

        private final ObjByteConsumer<T> setterFunc;

        public FunctionAccessorByteValue(String name, ToByteFunction<T> getterFunc, ObjByteConsumer<T> setterFunc) {
            super(name, byte.class, byte.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for short-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for short properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorShortValue<T> extends FunctionAccessor<T> implements PropertyAccessorShortValue {

        private final ToShortFunction<T> getterFunc;

        private final ObjShortConsumer<T> setterFunc;

        public FunctionAccessorShortValue(String name, ToShortFunction<T> getterFunc, ObjShortConsumer<T> setterFunc) {
            super(name, short.class, short.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for int-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for int properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorIntValue<T> extends FunctionAccessor<T> implements PropertyAccessorIntValue {

        private final ToIntFunction<T> getterFunc;

        private final ObjIntConsumer<T> setterFunc;

        public FunctionAccessorIntValue(String name, ToIntFunction<T> getterFunc, ObjIntConsumer<T> setterFunc) {
            super(name, int.class, int.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for long-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for long properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorLongValue<T> extends FunctionAccessor<T> implements PropertyAccessorLongValue {

        private final ToLongFunction<T> getterFunc;

        private final ObjLongConsumer<T> setterFunc;

        public FunctionAccessorLongValue(String name, ToLongFunction<T> getterFunc, ObjLongConsumer<T> setterFunc) {
            super(name, long.class, long.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for float-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for float properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorFloatValue<T> extends FunctionAccessor<T> implements PropertyAccessorFloatValue {

        private final ToFloatFunction<T> getterFunc;

        private final ObjFloatConsumer<T> setterFunc;

        public FunctionAccessorFloatValue(String name, ToFloatFunction<T> getterFunc, ObjFloatConsumer<T> setterFunc) {
            super(name, float.class, float.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for double-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for double properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    static final class FunctionAccessorDoubleValue<T> extends FunctionAccessor implements PropertyAccessorDoubleValue {

        private final ToDoubleFunction<T> getterFunc;

        private final ObjDoubleConsumer<T> setterFunc;

        public FunctionAccessorDoubleValue(String name, ToDoubleFunction<T> getterFunc, ObjDoubleConsumer<T> setterFunc) {
            super(name, double.class, double.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for boolean-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for boolean properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    @SuppressWarnings("unchecked")
    static final class FunctionAccessorBooleanValue<T> extends FunctionAccessor<T> implements PropertyAccessorBooleanValue {

        private final Predicate<T> getterFunc;

        private final ObjBoolConsumer<T> setterFunc;

        public FunctionAccessorBooleanValue(String name, Predicate<T> getterFunc, ObjBoolConsumer<T> setterFunc) {
            super(name, boolean.class, boolean.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for Object-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for Object properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     * @param <V> the type of the property value
     */
    static final class FunctionAccessorObject<T, V> extends FunctionAccessor implements PropertyAccessorObject {

        private final Function<T, V> getterFunc;

        private final BiConsumer<T, V> setterFunc;

        public FunctionAccessorObject(String name, Type propertyType, Class<?> propertyClass, Function<T, V> getterFunc, BiConsumer<T, V> setterFunc) {
            super(name, propertyType, propertyClass, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
        }

        @Override
        public Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Function accessor implementation for Boolean-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for Boolean properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorBoolean<T> extends FunctionAccessor<T> implements PropertyAccessorBoolean {

        private final Function<T, Boolean> getterFunc;

        private final BiConsumer<T, Boolean> setterFunc;

        public FunctionAccessorBoolean(String name, Function<T, Boolean> getterFunc, BiConsumer<T, Boolean> setterFunc, BiFunction<PropertyAccessor, Throwable, RuntimeException> exceptionHandler) {
            super(name, Boolean.class, Boolean.class, getterFunc, setterFunc, exceptionHandler);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for Byte-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for Byte properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorByte<T> extends FunctionAccessor<T> implements PropertyAccessorByte {

        private final Function<T, Byte> getterFunc;

        private final BiConsumer<T, Byte> setterFunc;

        public FunctionAccessorByte(String name, Function<T, Byte> getterFunc, BiConsumer<T, Byte> setterFunc) {
            super(name, Byte.class, Byte.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for Character-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for Character properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorCharacter<T> extends FunctionAccessor<T> implements PropertyAccessorCharacter {

        private final Function<T, Character> getterFunc;

        private final BiConsumer<T, Character> setterFunc;

        public FunctionAccessorCharacter(String name, Function<T, Character> getterFunc, BiConsumer<T, Character> setterFunc) {
            super(name, Character.class, Character.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for Short-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for Short properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorShort<T> extends FunctionAccessor<T> implements PropertyAccessorShort {

        private final Function<T, Short> getterFunc;

        private final BiConsumer<T, Short> setterFunc;

        public FunctionAccessorShort(String name, Function<T, Short> getterFunc, BiConsumer<T, Short> setterFunc) {
            super(name, Short.class, Short.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for Integer-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for Integer properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorInteger<T> extends FunctionAccessor<T> implements PropertyAccessorInteger {

        private final Function<T, Integer> getterFunc;

        private final BiConsumer<T, Integer> setterFunc;

        public FunctionAccessorInteger(String name, Function<T, Integer> getterFunc, BiConsumer<T, Integer> setterFunc) {
            super(name, Integer.class, Integer.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for Long-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for Long properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorLong<T> extends FunctionAccessor<T> implements PropertyAccessorLong {

        private final Function<T, Long> getterFunc;

        private final BiConsumer<T, Long> setterFunc;

        public FunctionAccessorLong(String name, Function<T, Long> getterFunc, BiConsumer<T, Long> setterFunc) {
            super(name, Long.class, Long.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for Float-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for Float properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorFloat<T> extends FunctionAccessor<T> implements PropertyAccessorFloat {

        private final Function<T, Float> getterFunc;

        private final BiConsumer<T, Float> setterFunc;

        public FunctionAccessorFloat(String name, Function<T, Float> getterFunc, BiConsumer<T, Float> setterFunc) {
            super(name, Float.class, Float.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for Double-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for Double properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorDouble<T> extends FunctionAccessor<T> implements PropertyAccessorDouble {

        private final Function<T, Double> getterFunc;

        private final BiConsumer<T, Double> setterFunc;

        public FunctionAccessorDouble(String name, Function<T, Double> getterFunc, BiConsumer<T, Double> setterFunc) {
            super(name, Double.class, Double.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for String-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for String properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorString<T> extends FunctionAccessor<T> implements PropertyAccessorString {

        private final Function<T, String> getterFunc;

        private final BiConsumer<T, String> setterFunc;

        public FunctionAccessorString(String name, Function<T, String> getterFunc, BiConsumer<T, String> setterFunc) {
            super(name, String.class, String.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for BigInteger-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for BigInteger properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorBigInteger<T> extends FunctionAccessor<T> implements PropertyAccessorBigInteger {

        private final Function<T, BigInteger> getterFunc;

        private final BiConsumer<T, BigInteger> setterFunc;

        public FunctionAccessorBigInteger(String name, Function<T, BigInteger> getterFunc, BiConsumer<T, BigInteger> setterFunc, BiFunction<PropertyAccessor, Throwable, RuntimeException> exceptionHandler) {
            super(name, BigInteger.class, BigInteger.class, getterFunc, setterFunc, exceptionHandler);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for BigDecimal-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for BigDecimal properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorBigDecimal<T> extends FunctionAccessor<T> implements PropertyAccessorBigDecimal {

        private final Function<T, BigDecimal> getterFunc;

        private final BiConsumer<T, BigDecimal> setterFunc;

        public FunctionAccessorBigDecimal(String name, Function<T, BigDecimal> getterFunc, BiConsumer<T, BigDecimal> setterFunc, BiFunction<PropertyAccessor, Throwable, RuntimeException> exceptionHandler) {
            super(name, BigDecimal.class, BigDecimal.class, getterFunc, setterFunc, exceptionHandler);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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
     * Function accessor implementation for Number-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for Number properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorNumber<T> extends FunctionAccessor<T> implements PropertyAccessorNumber {

        private final Function<T, Number> getterFunc;

        private final BiConsumer<T, Number> setterFunc;

        public FunctionAccessorNumber(String name, Function<T, Number> getterFunc, BiConsumer<T, Number> setterFunc) {
            super(name, Number.class, Number.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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

    /**
     * Function accessor implementation for char-typed properties using functional interfaces.
     * Provides efficient getter and setter operations for char properties via functional interfaces.
     *
     * @param <T> the type of the object containing the property
     */
    static final class FunctionAccessorCharValue<T> extends FunctionAccessor<T> implements PropertyAccessorCharValue {

        private final ToCharFunction<T> getterFunc;

        private final ObjCharConsumer<T> setterFunc;

        public FunctionAccessorCharValue(String name, ToCharFunction<T> getterFunc, ObjCharConsumer<T> setterFunc) {
            super(name, char.class, char.class, getterFunc, setterFunc);
            this.getterFunc = getterFunc;
            this.setterFunc = setterFunc;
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

    public PropertyAccessor create(PropertyAccessor impl, ObjBoolConsumer getterConsumer, ObjBoolConsumer setterConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyAccessor create(PropertyAccessor impl, ObjByteConsumer getterConsumer, ObjByteConsumer setterConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyAccessor create(PropertyAccessor impl, ObjCharConsumer getterConsumer, ObjCharConsumer setterConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyAccessor create(PropertyAccessor impl, ObjShortConsumer getterConsumer, ObjShortConsumer setterConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyAccessor create(PropertyAccessor impl, ObjIntConsumer getterConsumer, ObjIntConsumer setterConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyAccessor create(PropertyAccessor impl, ObjLongConsumer getterConsumer, ObjLongConsumer setterConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyAccessor create(PropertyAccessor impl, ObjFloatConsumer getterConsumer, ObjFloatConsumer setterConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyAccessor create(PropertyAccessor impl, ObjDoubleConsumer getterConsumer, ObjDoubleConsumer setterConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PropertyAccessor create(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract static class PropertyAccessorWrapper implements PropertyAccessor {

        final PropertyAccessor impl;

        public PropertyAccessorWrapper(PropertyAccessor impl) {
            this.impl = impl;
        }

        @Override
        public final String name() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final Class<?> propertyClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final Type propertyType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final boolean supportGet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final boolean supportSet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperBooleanValue extends PropertyAccessorWrapper implements PropertyAccessorBooleanValue {

        private final ObjBoolConsumer getterConsumer;

        private final ObjBoolConsumer setterConsumer;

        public PropertyAccessorWrapperBooleanValue(PropertyAccessor impl, ObjBoolConsumer getterConsumer, ObjBoolConsumer setterConsumer) {
            super(impl);
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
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

    static final class PropertyAccessorWrapperByteValue extends PropertyAccessorWrapper implements PropertyAccessorByteValue {

        private final ObjByteConsumer getterConsumer;

        private final ObjByteConsumer setterConsumer;

        public PropertyAccessorWrapperByteValue(PropertyAccessor impl, ObjByteConsumer getterConsumer, ObjByteConsumer setterConsumer) {
            super(impl);
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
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

    static final class PropertyAccessorWrapperShortValue extends PropertyAccessorWrapper implements PropertyAccessorShortValue {

        private final ObjShortConsumer getterConsumer;

        private final ObjShortConsumer setterConsumer;

        public PropertyAccessorWrapperShortValue(PropertyAccessor impl, ObjShortConsumer getterConsumer, ObjShortConsumer setterConsumer) {
            super(impl);
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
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

    static final class PropertyAccessorWrapperIntValue extends PropertyAccessorWrapper implements PropertyAccessorIntValue {

        private final ObjIntConsumer getterConsumer;

        private final ObjIntConsumer setterConsumer;

        public PropertyAccessorWrapperIntValue(PropertyAccessor impl, ObjIntConsumer getterConsumer, ObjIntConsumer setterConsumer) {
            super(impl);
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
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

    static final class PropertyAccessorWrapperLongValue extends PropertyAccessorWrapper implements PropertyAccessorLongValue {

        private final ObjLongConsumer getterConsumer;

        private final ObjLongConsumer setterConsumer;

        public PropertyAccessorWrapperLongValue(PropertyAccessor impl, ObjLongConsumer getterConsumer, ObjLongConsumer setterConsumer) {
            super(impl);
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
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

    static final class PropertyAccessorWrapperFloatValue extends PropertyAccessorWrapper implements PropertyAccessorFloatValue {

        private final ObjFloatConsumer getterConsumer;

        private final ObjFloatConsumer setterConsumer;

        public PropertyAccessorWrapperFloatValue(PropertyAccessor impl, ObjFloatConsumer getterConsumer, ObjFloatConsumer setterConsumer) {
            super(impl);
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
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

    static final class PropertyAccessorWrapperDoubleValue extends PropertyAccessorWrapper implements PropertyAccessorDoubleValue {

        private final ObjDoubleConsumer getterConsumer;

        private final ObjDoubleConsumer setterConsumer;

        public PropertyAccessorWrapperDoubleValue(PropertyAccessor impl, ObjDoubleConsumer getterConsumer, ObjDoubleConsumer setterConsumer) {
            super(impl);
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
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

    static final class PropertyAccessorWrapperCharValue extends PropertyAccessorWrapper implements PropertyAccessorCharValue {

        private final ObjCharConsumer getterConsumer;

        private final ObjCharConsumer setterConsumer;

        public PropertyAccessorWrapperCharValue(PropertyAccessor impl, ObjCharConsumer getterConsumer, ObjCharConsumer setterConsumer) {
            super(impl);
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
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

    static final class PropertyAccessorWrapperBoolean extends PropertyAccessorWrapper implements PropertyAccessorBoolean {

        private PropertyAccessorBoolean booleanImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperBoolean(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            booleanImpl = (PropertyAccessorBoolean) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setBoolean(Object object, Boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Boolean getBoolean(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperByte extends PropertyAccessorWrapper implements PropertyAccessorByte {

        private PropertyAccessorByte byteImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperByte(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            byteImpl = (PropertyAccessorByte) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setByte(Object object, Byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Byte getByte(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperCharacter extends PropertyAccessorWrapper implements PropertyAccessorCharacter {

        private PropertyAccessorCharacter characterImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperCharacter(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            characterImpl = (PropertyAccessorCharacter) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setCharacter(Object object, Character value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Character getCharacter(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperShort extends PropertyAccessorWrapper implements PropertyAccessorShort {

        private PropertyAccessorShort shortImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperShort(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            shortImpl = (PropertyAccessorShort) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setShort(Object object, Short value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Short getShort(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperInteger extends PropertyAccessorWrapper implements PropertyAccessorInteger {

        private PropertyAccessorInteger integerImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperInteger(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            integerImpl = (PropertyAccessorInteger) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setInteger(Object object, Integer value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Integer getInteger(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperLong extends PropertyAccessorWrapper implements PropertyAccessorLong {

        private PropertyAccessorLong longImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperLong(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            longImpl = (PropertyAccessorLong) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setLong(Object object, Long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Long getLong(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperFloat extends PropertyAccessorWrapper implements PropertyAccessorFloat {

        private PropertyAccessorFloat floatImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperFloat(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            floatImpl = (PropertyAccessorFloat) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setFloat(Object object, Float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Float getFloat(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperDouble extends PropertyAccessorWrapper implements PropertyAccessorDouble {

        private PropertyAccessorDouble doubleImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperDouble(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            doubleImpl = (PropertyAccessorDouble) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setDouble(Object object, Double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Double getDouble(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperString extends PropertyAccessorWrapper implements PropertyAccessorString {

        private PropertyAccessorString stringImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperString(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            stringImpl = (PropertyAccessorString) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setString(Object object, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getString(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperBigInteger extends PropertyAccessorWrapper implements PropertyAccessorBigInteger {

        private PropertyAccessorBigInteger bigIntegerImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperBigInteger(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            bigIntegerImpl = (PropertyAccessorBigInteger) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setBigInteger(Object object, BigInteger value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BigInteger getBigInteger(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperBigDecimal extends PropertyAccessorWrapper implements PropertyAccessorBigDecimal {

        private PropertyAccessorBigDecimal bigDecimalImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperBigDecimal(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            bigDecimalImpl = (PropertyAccessorBigDecimal) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setBigDecimal(Object object, BigDecimal value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BigDecimal getBigDecimal(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperNumber extends PropertyAccessorWrapper implements PropertyAccessorNumber {

        private PropertyAccessorNumber numberImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperNumber(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            numberImpl = (PropertyAccessorNumber) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setNumber(Object object, Number value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Number getNumber(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class PropertyAccessorWrapperObject extends PropertyAccessorWrapper implements PropertyAccessorObject {

        private PropertyAccessorObject objImpl;

        private final BiConsumer getterConsumer;

        private final BiConsumer setterConsumer;

        public PropertyAccessorWrapperObject(PropertyAccessor impl, BiConsumer getterConsumer, BiConsumer setterConsumer) {
            super(impl);
            objImpl = (PropertyAccessorObject) impl;
            this.getterConsumer = getterConsumer;
            this.setterConsumer = setterConsumer;
        }

        @Override
        public void setObject(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getObject(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
