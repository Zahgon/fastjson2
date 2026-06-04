package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.PropertyNamingStrategy;
import com.alibaba.fastjson2.TypeReference;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.codec.BeanInfo;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.function.ObjBoolConsumer;
import com.alibaba.fastjson2.function.ObjByteConsumer;
import com.alibaba.fastjson2.function.ObjCharConsumer;
import com.alibaba.fastjson2.function.ObjFloatConsumer;
import com.alibaba.fastjson2.function.ObjShortConsumer;
import com.alibaba.fastjson2.internal.asm.ASMUtils;
import com.alibaba.fastjson2.modules.ObjectReaderAnnotationProcessor;
import com.alibaba.fastjson2.modules.ObjectReaderModule;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.support.LambdaMiscCodec;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.*;
import java.util.stream.Collectors;
import static com.alibaba.fastjson2.util.BeanUtils.*;
import static com.alibaba.fastjson2.util.TypeUtils.*;

/**
 * ObjectReaderCreator is responsible for creating ObjectReader instances for
 * deserializing JSON data into Java objects. It provides factory methods for
 * creating ObjectReaders for various types of objects and fields.
 *
 * <p>This class supports various features including:
 * <ul>
 *   <li>Creation of ObjectReaders for different object types</li>
 *   <li>Creation of FieldReaders for different field types</li>
 *   <li>Lambda expression support for setter methods</li>
 *   <li>Custom field reader creation with various configurations</li>
 *   <li>JIT compilation support for improved performance</li>
 * </ul>
 *
 * <p>Example usage:
 * <pre>
 * // Get default creator
 * ObjectReaderCreator creator = JSONFactory.getDefaultObjectReaderCreator();
 *
 * // Create ObjectReader for a class
 * ObjectReader&lt;User&gt; reader = creator.createObjectReader(User.class);
 *
 * // Create FieldReader for a field
 * Field field = User.class.getDeclaredField("name");
 * FieldReader&lt;User&gt; fieldReader = creator.createFieldReader("name", String.class, field);
 * </pre>
 *
 * @since 2.0.0
 */
public class ObjectReaderCreator {

    public static final boolean JIT = !JDKUtils.ANDROID && !JDKUtils.GRAAL;

    public static final ObjectReaderCreator INSTANCE = new ObjectReaderCreator();

    protected final AtomicInteger jitErrorCount = new AtomicInteger();

    protected volatile Throwable jitErrorLast;

    protected static final Map<Class, LambdaSetterInfo> methodTypeMapping = new HashMap<>();

    static class LambdaSetterInfo {

        final Class fieldClass;

        final MethodType sameMethodMethod;

        final MethodType methodType;

        final MethodType invokedType;

        LambdaSetterInfo(Class fieldClass, Class functionClass) {
            this.fieldClass = fieldClass;
            this.sameMethodMethod = MethodType.methodType(void.class, Object.class, fieldClass);
            this.methodType = MethodType.methodType(void.class, fieldClass);
            this.invokedType = MethodType.methodType(functionClass);
        }
    }

    static {
        methodTypeMapping.put(boolean.class, new LambdaSetterInfo(boolean.class, ObjBoolConsumer.class));
        methodTypeMapping.put(byte.class, new LambdaSetterInfo(byte.class, ObjByteConsumer.class));
        methodTypeMapping.put(short.class, new LambdaSetterInfo(short.class, ObjShortConsumer.class));
        methodTypeMapping.put(int.class, new LambdaSetterInfo(int.class, ObjIntConsumer.class));
        methodTypeMapping.put(long.class, new LambdaSetterInfo(long.class, ObjLongConsumer.class));
        methodTypeMapping.put(char.class, new LambdaSetterInfo(char.class, ObjCharConsumer.class));
        methodTypeMapping.put(float.class, new LambdaSetterInfo(float.class, ObjFloatConsumer.class));
        methodTypeMapping.put(double.class, new LambdaSetterInfo(double.class, ObjDoubleConsumer.class));
    }

    public <T> ObjectReader<T> createObjectReaderNoneDefaultConstructor(Constructor constructor, String... paramNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> ObjectReader<T> createObjectReaderNoneDefaultConstructor(Class objectClass, Function<Map<Long, Object>, T> creator, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> ObjectReader<T> createObjectReaderFactoryMethod(Method factoryMethod, String... paramNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FieldReader[] createFieldReaders(ObjectReaderProvider provider, Class objectClass, Type objectType, Executable owner, Parameter[] parameters, String... paramNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Function that can instantiate objects using the specified factory method and parameter names.
     *
     * @param <T> the type of objects that the Function can create
     * @param factoryMethod the factory method to use for creating instances
     * @param paramNames the parameter names to use for the factory method
     * @return a Function that can create new instances of the specified type using the factory method
     */
    public <T> Function<Map<Long, Object>, T> createFactoryFunction(Method factoryMethod, String... paramNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Function that can instantiate objects using the specified constructor and parameter names.
     *
     * @param <T> the type of objects that the Function can create
     * @param constructor the constructor to use for creating instances
     * @param paramNames the parameter names to use for the constructor
     * @return a Function that can create new instances of the specified type
     */
    public <T> Function<Map<Long, Object>, T> createFunction(Constructor constructor, String... paramNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Function that can instantiate objects using the specified constructor, marker constructor, and parameter names.
     *
     * @param <T> the type of objects that the Function can create
     * @param constructor the constructor to use for creating instances
     * @param markerConstructor the marker constructor to use
     * @param paramNames the parameter names to use for the constructor
     * @return a Function that can create new instances of the specified type
     */
    public <T> Function<Map<Long, Object>, T> createFunction(Constructor constructor, Constructor markerConstructor, String... paramNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for the specified object type with the given field readers.
     *
     * @param <T> the type of objects that the ObjectReader can deserialize
     * @param objectClass the class of objects to deserialize
     * @param fieldReaders the field readers to use for deserialization
     * @return an ObjectReader instance for the specified type
     */
    public <T> ObjectReader<T> createObjectReader(Class<T> objectClass, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for the specified object type with a default creator and field readers.
     *
     * @param <T> the type of objects that the ObjectReader can deserialize
     * @param objectClass the class of objects to deserialize
     * @param defaultCreator the supplier function to create new instances of the object
     * @param fieldReaders the field readers to use for deserialization
     * @return an ObjectReader instance for the specified type
     */
    public <T> ObjectReader<T> createObjectReader(Class<T> objectClass, Supplier<T> defaultCreator, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for the specified object type with see-also support.
     *
     * @param <T> the type of objects that the ObjectReader can deserialize
     * @param objectType the class of objects to deserialize
     * @param seeAlso the see-also classes
     * @param fieldReaders the field readers to use for deserialization
     * @return an ObjectReader instance for the specified type
     */
    public <T> ObjectReader<T> createObjectReaderSeeAlso(Class<T> objectType, Class[] seeAlso, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for the specified object type with see-also support and custom type key.
     *
     * @param <T> the type of objects that the ObjectReader can deserialize
     * @param objectClass the class of objects to deserialize
     * @param typeKey the type key to use
     * @param seeAlso the see-also classes
     * @param seeAlsoNames the see-also class names
     * @param fieldReaders the field readers to use for deserialization
     * @return an ObjectReader instance for the specified type
     */
    public <T> ObjectReader<T> createObjectReaderSeeAlso(Class<T> objectClass, String typeKey, Class[] seeAlso, String[] seeAlsoNames, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for the specified object type with see-also support, custom type key, and default class.
     *
     * @param <T> the type of objects that the ObjectReader can deserialize
     * @param objectClass the class of objects to deserialize
     * @param typeKey the type key to use
     * @param seeAlso the see-also classes
     * @param seeAlsoNames the see-also class names
     * @param seeAlsoDefault the default see-also class
     * @param fieldReaders the field readers to use for deserialization
     * @return an ObjectReader instance for the specified type
     * @since 2.0.24
     */
    public <T> ObjectReader<T> createObjectReaderSeeAlso(Class<T> objectClass, String typeKey, Class[] seeAlso, String[] seeAlsoNames, Class seeAlsoDefault, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for the specified object type with see-also support, custom creator, and type key.
     *
     * @param <T> the type of objects that the ObjectReader can deserialize
     * @param objectType the class of objects to deserialize
     * @param defaultCreator the supplier function to create new instances of the object
     * @param typeKey the type key to use
     * @param seeAlso the see-also classes
     * @param seeAlsoNames the see-also class names
     * @param fieldReaders the field readers to use for deserialization
     * @return an ObjectReader instance for the specified type
     */
    public <T> ObjectReader<T> createObjectReaderSeeAlso(Class<T> objectType, Supplier<T> defaultCreator, String typeKey, Class[] seeAlso, String[] seeAlsoNames, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> ObjectReader<T> createObjectReaderWithBuilder(Class<T> objectClass, Type objectType, ObjectReaderProvider provider, BeanInfo beanInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> ObjectReader<T> createObjectReaderWithCreator(Class<T> objectClass, Type objectType, ObjectReaderProvider provider, BeanInfo beanInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for the specified object type with comprehensive configuration.
     *
     * @param <T> the type of objects that the ObjectReader can deserialize
     * @param objectClass the class of objects to deserialize
     * @param features the features to use for deserialization
     * @param defaultCreator the supplier function to create new instances of the object
     * @param buildFunction the build function to use
     * @param fieldReaders the field readers to use for deserialization
     * @return an ObjectReader instance for the specified type
     */
    public <T> ObjectReader<T> createObjectReader(Class<T> objectClass, long features, Supplier<T> defaultCreator, Function buildFunction, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for the specified object type with type key, features, schema, and comprehensive configuration.
     *
     * @param <T> the type of objects that the ObjectReader can deserialize
     * @param objectClass the class of objects to deserialize
     * @param typeKey the type key to use
     * @param features the features to use for deserialization
     * @param schema the JSON schema to use
     * @param defaultCreator the supplier function to create new instances of the object
     * @param buildFunction the build function to use
     * @param fieldReaders the field readers to use for deserialization
     * @return an ObjectReader instance for the specified type
     */
    public <T> ObjectReader<T> createObjectReader(Class<T> objectClass, String typeKey, long features, JSONSchema schema, Supplier<T> defaultCreator, Function buildFunction, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for the specified object type with comprehensive configuration including root name.
     *
     * @param <T> the type of objects that the ObjectReader can deserialize
     * @param objectClass the class of objects to deserialize
     * @param typeKey the type key to use
     * @param rootName the root name to use
     * @param features the features to use for deserialization
     * @param schema the JSON schema to use
     * @param defaultCreator the supplier function to create new instances of the object
     * @param buildFunction the build function to use
     * @param fieldReaders the field readers to use for deserialization
     * @return an ObjectReader instance for the specified type
     */
    public <T> ObjectReader<T> createObjectReader(Class<T> objectClass, String typeKey, String rootName, long features, JSONSchema schema, Supplier<T> defaultCreator, Function buildFunction, FieldReader... fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> ObjectReader<T> createObjectReader(Type objectType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> ObjectReader<T> createObjectReader(Class<T> objectType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> ObjectReader<T> createObjectReader(Class<T> objectType, boolean fieldBased) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> ObjectReader<T> createObjectReader(Class<T> objectClass, Type objectType, boolean fieldBased, ObjectReaderProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> ObjectReaderNoneDefaultConstructor createNoneDefaultConstructorObjectReader(Class objectClass, BeanInfo beanInfo, Function<Map<Long, Object>, T> constructorFunction, List<Constructor> alternateConstructors, String[] parameterNames, FieldReader[] paramFieldReaders, FieldReader[] fieldReaderArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> FieldReader[] createFieldReaders(Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> FieldReader[] createFieldReaders(Class<T> objectClass, Type objectType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createFieldReader(Class objectClass, Type objectType, String namingStrategy, String[] orders, FieldInfo fieldInfo, Field field, Map<String, List<FieldReader>> fieldReaders, ObjectReaderProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void createFieldReader(Class objectClass, Type objectType, String namingStrategy, String[] orders, BeanInfo beanInfo, FieldInfo fieldInfo, Method method, Map<String, List<FieldReader>> fieldReaders, ObjectReaderProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> FieldReader[] createFieldReaders(Class<T> objectClass, Type objectType, BeanInfo beanInfo, boolean fieldBased, ObjectReaderProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Supplier function for the specified object class that can create new instances.
     *
     * @param <T> the type of objects that the Supplier can create
     * @param objectClass the class of objects to create
     * @return a Supplier function that can create new instances of the specified class, or null if creation is not possible
     */
    public <T> Supplier<T> createSupplier(Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Supplier function for the specified constructor that can create new instances.
     *
     * @param <T> the type of objects that the Supplier can create
     * @param constructor the constructor to use for creating instances
     * @return a Supplier function that can create new instances using the specified constructor
     */
    public <T> Supplier<T> createSupplier(Constructor<T> constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Supplier function for the specified constructor with JIT compilation option.
     *
     * @param <T> the type of objects that the Supplier can create
     * @param constructor the constructor to use for creating instances
     * @param jit whether to use JIT compilation for improved performance
     * @return a Supplier function that can create new instances using the specified constructor
     */
    public <T> Supplier<T> createSupplier(Constructor constructor, boolean jit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> IntFunction<T> createIntFunction(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> IntFunction<T> createIntFunction(Method factoryMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Function<String, T> createStringFunction(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Function<String, T> createStringFunction(Method factoryMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <I, T> Function<I, T> createValueFunction(Constructor<T> constructor, Class<I> valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <I, T> Function<I, T> createValueFunction(Method factoryMethod, Class valueClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Function that can build objects using the specified builder method.
     *
     * @param <T> the type of objects that the Function can build
     * @param <R> the return type of the builder method
     * @param builderMethod the builder method to use for building objects
     * @return a Function that can build objects using the specified builder method
     */
    public <T, R> Function<T, R> createBuildFunction(Method builderMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Function that can build objects using the specified builder method with lambda optimization.
     *
     * @param <T> the type of objects that the Function can build
     * @param <R> the return type of the builder method
     * @param builderMethod the builder method to use for building objects
     * @return a Function that can build objects using the specified builder method
     * @throws Throwable if an error occurs during lambda creation
     */
    <T, R> Function<T, R> createBuildFunctionLambda(Method builderMethod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader for the specified field with default configuration.
     *
     * @param <T> the type of objects that contain the field
     * @param objectType the class containing the field
     * @param fieldName the name of the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param method the method to use for reading the field
     * @return a FieldReader instance for the specified field
     */
    public <T> FieldReader createFieldReader(Class<T> objectType, String fieldName, Type fieldType, Class fieldClass, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader for the specified field with format configuration.
     *
     * @param <T> the type of objects that contain the field
     * @param objectType the class containing the field
     * @param fieldName the name of the field
     * @param format the date format to use for the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param method the method to use for reading the field
     * @return a FieldReader instance for the specified field
     */
    public <T> FieldReader createFieldReader(Class<T> objectType, String fieldName, String format, Type fieldType, Class fieldClass, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader for the specified method with default configuration.
     *
     * @param <T> the type of objects that contain the field
     * @param objectType the class containing the field
     * @param fieldName the name of the field
     * @param format the date format to use for the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param method the method to use for reading the field
     * @return a FieldReader instance for the specified field
     */
    public <T> FieldReader createFieldReaderMethod(Class<T> objectType, String fieldName, String format, Type fieldType, Class fieldClass, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader for the specified parameter with default configuration.
     *
     * @param <T> the type of objects that contain the field
     * @param objectClass the class containing the field
     * @param objectType the type of the object
     * @param fieldName the name of the field
     * @param ordinal the ordinal position of the field
     * @param features the features to use for the field
     * @param format the date format to use for the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param paramName the name of the parameter
     * @param declaringClass the declaring class of the parameter
     * @param parameter the parameter to create a reader for
     * @param schema the JSON schema to use
     * @return a FieldReader instance for the specified parameter
     */
    public <T> FieldReader createFieldReaderParam(Class<T> objectClass, Type objectType, String fieldName, int ordinal, long features, String format, Type fieldType, Class fieldClass, String paramName, Class declaringClass, Parameter parameter, JSONSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader for the specified parameter with initialization reader.
     *
     * @param <T> the type of objects that contain the field
     * @param objectClass the class containing the field
     * @param objectType the type of the object
     * @param fieldName the name of the field
     * @param ordinal the ordinal position of the field
     * @param features the features to use for the field
     * @param format the date format to use for the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param paramName the name of the parameter
     * @param declaringClass the declaring class of the parameter
     * @param parameter the parameter to create a reader for
     * @param schema the JSON schema to use
     * @param initReader the initialization reader to use
     * @return a FieldReader instance for the specified parameter
     */
    public <T> FieldReader createFieldReaderParam(Class<T> objectClass, Type objectType, String fieldName, int ordinal, long features, String format, Type fieldType, Class fieldClass, String paramName, Class declaringClass, Parameter parameter, JSONSchema schema, ObjectReader initReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader for the specified parameter with comprehensive configuration.
     *
     * @param <T> the type of objects that contain the field
     * @param objectClass the class containing the field
     * @param objectType the type of the object
     * @param fieldName the name of the field
     * @param ordinal the ordinal position of the field
     * @param features the features to use for the field
     * @param format the date format to use for the field
     * @param locale the locale to use for the field
     * @param defaultValue the default value for the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param paramName the name of the parameter
     * @param declaringClass the declaring class of the parameter
     * @param parameter the parameter to create a reader for
     * @param schema the JSON schema to use
     * @param initReader the initialization reader to use
     * @return a FieldReader instance for the specified parameter
     */
    /**
     * Creates a FieldReader for the specified parameter with comprehensive configuration including locale, default value, and initialization reader.
     *
     * @param <T> the type of objects that contain the field
     * @param objectClass the class containing the field
     * @param objectType the type of the object
     * @param fieldName the name of the field
     * @param ordinal the ordinal position of the field
     * @param features the features to use for the field
     * @param format the date format to use for the field
     * @param locale the locale to use for the field
     * @param defaultValue the default value for the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param paramName the name of the parameter
     * @param declaringClass the declaring class of the parameter
     * @param parameter the parameter to create a reader for
     * @param schema the JSON schema to use for the field
     * @param initReader the initialization reader to use
     * @return a FieldReader instance for the specified parameter
     */
    /**
     * Creates a FieldReader for the specified parameter with comprehensive configuration.
     *
     * @param <T> the type of objects that contain the field
     * @param objectClass the class containing the field
     * @param objectType the type of the object
     * @param fieldName the name of the field
     * @param ordinal the ordinal position of the field
     * @param features the features to use for the field
     * @param format the date format to use for the field
     * @param locale the locale to use for the field
     * @param defaultValue the default value for the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param paramName the name of the parameter
     * @param declaringClass the declaring class of the parameter
     * @param parameter the parameter to create a reader for
     * @param schema the JSON schema to use for the field
     * @param initReader the initialization reader to use
     * @return a FieldReader instance for the specified parameter
     */
    public <T> FieldReader createFieldReaderParam(Class<T> objectClass, Type objectType, String fieldName, int ordinal, long features, String format, Locale locale, Object defaultValue, Type fieldType, Class fieldClass, String paramName, Class declaringClass, Parameter parameter, JSONSchema schema, ObjectReader initReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader for the specified method with comprehensive configuration.
     *
     * @param <T> the type of objects that contain the field
     * @param objectClass the class containing the field
     * @param objectType the type of the object
     * @param fieldName the name of the field
     * @param ordinal the ordinal position of the field
     * @param features the features to use for the field
     * @param format the date format to use for the field
     * @param locale the locale to use for the field
     * @param defaultValue the default value for the field
     * @param schema the schema to use for the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param method the method to use for reading the field
     * @param initReader the initialization reader to use
     * @return a FieldReader instance for the specified method
     */
    public <T> FieldReader createFieldReaderMethod(Class<T> objectClass, Type objectType, String fieldName, int ordinal, long features, String format, Locale locale, Object defaultValue, String schema, Type fieldType, Class fieldClass, Method method, ObjectReader initReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader for the specified method with comprehensive configuration including array-to-map options.
     *
     * @param <T> the type of objects that contain the field
     * @param objectClass the class containing the field
     * @param objectType the type of the object
     * @param fieldName the name of the field
     * @param ordinal the ordinal position of the field
     * @param features the features to use for the field
     * @param format the date format to use for the field
     * @param locale the locale to use for the field
     * @param defaultValue the default value for the field
     * @param schema the schema to use for the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param method the method to use for reading the field
     * @param initReader the initialization reader to use
     * @param keyName the key name for array-to-map conversion
     * @param arrayToMapDuplicateHandler the duplicate handler for array-to-map conversion
     * @return a FieldReader instance for the specified method
     */
    public <T> FieldReader createFieldReaderMethod(Class<T> objectClass, Type objectType, String fieldName, int ordinal, long features, String format, Locale locale, Object defaultValue, String schema, Type fieldType, Class fieldClass, Method method, ObjectReader initReader, String keyName, BiConsumer arrayToMapDuplicateHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> FieldReader<T> createFieldReader(String fieldName, Type fieldType, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> FieldReader<T> createFieldReader(String fieldName, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader for the specified method with minimal configuration.
     *
     * @param fieldName the name of the field
     * @param method the method to create a reader for
     * @param <T> the type of objects that the FieldReader can deserialize
     * @return a FieldReader instance for the specified method
     * @throws JSONException if the method has an illegal number of parameters
     */
    public <T> FieldReader createFieldReader(String fieldName, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> FieldReader<T> createFieldReader(String fieldName, String format, Type fieldType, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> FieldReader<T> createFieldReader(Class objectClass, Type objectType, String fieldName, long features, String format, Type fieldType, Class fieldClass, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> FieldReader<T> createFieldReader(Class objectClass, Type objectType, String fieldName, int ordinal, long features, String format, Locale locale, Object defaultValue, String schema, Type fieldType, Class fieldClass, Field field, ObjectReader initReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> FieldReader<T> createFieldReader(Class objectClass, Type objectType, String fieldName, int ordinal, long features, String format, Locale locale, Object defaultValue, String schema, Type fieldType, Class fieldClass, Field field, ObjectReader initReader, String keyName, BiConsumer arrayToMapDuplicateHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T, V> FieldReader createFieldReader(String fieldName, Type fieldType, Class<V> fieldClass, long features, BiConsumer<T, V> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T, V> FieldReader createFieldReader(String fieldName, Type fieldType, Class<V> fieldClass, Method method, BiConsumer<T, V> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T, V> FieldReader createFieldReader(Class objectClass, Type objectType, String fieldName, Type fieldType, Class<V> fieldClass, int ordinal, long features, String format, Locale locale, Object defaultValue, JSONSchema schema, Method method, BiConsumer<T, V> function, ObjectReader initReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ObjectReader createEnumReader(Class objectClass, Method createMethod, ObjectReaderProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ObjectReader getInitReader(ObjectReaderProvider provider, Type fieldType, Class fieldClass, FieldInfo fieldInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader using lambda expressions for improved performance.
     *
     * @param <T> the type of objects that the FieldReader can deserialize
     * @param objectClass the class containing the field
     * @param objectType the type of the object
     * @param fieldName the name of the field
     * @param ordinal the ordinal position of the field
     * @param features the features to use for deserialization
     * @param format the date format to use for the field
     * @param locale the locale to use for the field
     * @param defaultValue the default value for the field
     * @param schema the JSON schema to use for the field
     * @param fieldType the type of the field
     * @param fieldClass the class of the field
     * @param method the method to use for reading the field
     * @param initReader the initialization reader to use
     * @return a FieldReader instance for the specified field
     */
    protected <T> FieldReader createFieldReaderLambda(Class<T> objectClass, Type objectType, String fieldName, int ordinal, long features, String format, Locale locale, Object defaultValue, String schema, Type fieldType, Class fieldClass, Method method, ObjectReader initReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object lambdaSetter(Class objectClass, Class fieldClass, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Function<Consumer, ByteArrayValueConsumer> createByteArrayValueConsumerCreator(Class objectClass, FieldReader[] fieldReaderArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Function<Consumer, CharArrayValueConsumer> createCharArrayValueConsumerCreator(Class objectClass, FieldReader[] fieldReaderArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<FieldReader> listOf(FieldReader fieldReader) {
        List<FieldReader> list = new ArrayList<>();
        list.add(fieldReader);
        return list;
    }

    private void putIfAbsent(Map<String, List<FieldReader>> fieldReaders, String fieldName, FieldReader fieldReader, Class objectClass) {
        List<FieldReader> origin = fieldReaders.get(fieldName);
        if (origin == null) {
            fieldReaders.put(fieldName, listOf(fieldReader));
            return;
        }
        if (!fieldReader.isReadOnly()) {
            FieldReader sameReader = null;
            for (int i = 0; i < origin.size(); i++) {
                FieldReader tempReader = origin.get(i);
                if (tempReader.sameTo(fieldReader)) {
                    sameReader = tempReader;
                    break;
                }
            }
            if (sameReader != null) {
                if (sameReader.compareTo(fieldReader) > 0 || !sameReader.belongTo(objectClass)) {
                    origin.set(origin.indexOf(sameReader), fieldReader);
                }
            } else {
                origin.add(fieldReader);
            }
        }
    }

    private FieldReader[] toFieldReaderArray(Map<String, List<FieldReader>> fieldReaders) {
        int size = fieldReaders.values().stream().mapToInt(Collection::size).sum();
        FieldReader[] fieldReaderArray = new FieldReader[size];
        fieldReaders.values().stream().flatMap(Collection::stream).collect(Collectors.toList()).toArray(fieldReaderArray);
        Arrays.sort(fieldReaderArray);
        return fieldReaderArray;
    }
}
