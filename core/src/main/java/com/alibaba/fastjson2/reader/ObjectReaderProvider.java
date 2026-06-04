package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.JSONReader.AutoTypeBeforeHandler;
import com.alibaba.fastjson2.codec.BeanInfo;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.function.FieldBiConsumer;
import com.alibaba.fastjson2.function.FieldConsumer;
import com.alibaba.fastjson2.modules.ObjectCodecProvider;
import com.alibaba.fastjson2.modules.ObjectReaderAnnotationProcessor;
import com.alibaba.fastjson2.modules.ObjectReaderModule;
import com.alibaba.fastjson2.support.LambdaMiscCodec;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import static com.alibaba.fastjson2.JSONFactory.*;
import static com.alibaba.fastjson2.util.Fnv.MAGIC_HASH_CODE;
import static com.alibaba.fastjson2.util.Fnv.MAGIC_PRIME;
import static com.alibaba.fastjson2.util.TypeUtils.loadClass;

/**
 * ObjectReaderProvider is responsible for providing and managing ObjectReader instances
 * for deserializing JSON data into Java objects. It handles object creation, caching,
 * type conversion, and auto-type support.
 *
 * <p>This provider supports various features including:
 * <ul>
 *   <li>Object reader caching for performance optimization</li>
 *   <li>Auto-type support with security controls</li>
 *   <li>Type conversion between different Java types</li>
 *   <li>Mixin support for modifying serialization behavior</li>
 *   <li>Module-based extensibility</li>
 * </ul>
 *
 * <p>Example usage:
 * <pre>
 * // Get default provider
 * ObjectReaderProvider provider = JSONFactory.getDefaultObjectReaderProvider();
 *
 * // Get object reader for a specific type
 * ObjectReader&lt;User&gt; reader = provider.getObjectReader(User.class);
 *
 * // Parse JSON string using the reader
 * User user = reader.readObject(JSONReader.of(jsonString));
 *
 * // Register custom type converter
 * provider.registerTypeConvert(String.class, Integer.class, Integer::valueOf);
 * </pre>
 *
 * @since 2.0.0
 */
public class ObjectReaderProvider implements ObjectCodecProvider {

    static final ClassLoader FASTJSON2_CLASS_LOADER = JSON.class.getClassLoader();

    public static final boolean SAFE_MODE;

    static final String[] DENYS;

    static final String[] AUTO_TYPE_ACCEPT_LIST;

    static AutoTypeBeforeHandler DEFAULT_AUTO_TYPE_BEFORE_HANDLER;

    static Consumer<Class> DEFAULT_AUTO_TYPE_HANDLER;

    static boolean DEFAULT_AUTO_TYPE_HANDLER_INIT_ERROR;

    static ObjectReaderCachePair readerCache;

    private static final class ObjectReaderCachePair {

        final long hashCode;

        final ObjectReader reader;

        volatile int missCount;

        public ObjectReaderCachePair(long hashCode, ObjectReader reader) {
            this.hashCode = hashCode;
            this.reader = reader;
        }
    }

    static {
        {
            String property = System.getProperty(PROPERTY_DENY_PROPERTY);
            if (property == null) {
                property = JSONFactory.Conf.getProperty(PROPERTY_DENY_PROPERTY);
            }
            if (property != null && property.length() > 0) {
                DENYS = property.split(",");
            } else {
                DENYS = new String[0];
            }
        }
        {
            String property = System.getProperty(PROPERTY_AUTO_TYPE_ACCEPT);
            if (property == null) {
                property = JSONFactory.Conf.getProperty(PROPERTY_AUTO_TYPE_ACCEPT);
            }
            if (property != null && property.length() > 0) {
                AUTO_TYPE_ACCEPT_LIST = property.split(",");
            } else {
                AUTO_TYPE_ACCEPT_LIST = new String[0];
            }
        }
        {
            String property = System.getProperty(PROPERTY_AUTO_TYPE_BEFORE_HANDLER);
            if (property == null || property.isEmpty()) {
                property = JSONFactory.Conf.getProperty(PROPERTY_AUTO_TYPE_BEFORE_HANDLER);
            }
            if (property != null) {
                property = property.trim();
            }
            if (property != null && !property.isEmpty()) {
                Class handlerClass = TypeUtils.loadClass(property);
                if (handlerClass != null) {
                    try {
                        DEFAULT_AUTO_TYPE_BEFORE_HANDLER = (AutoTypeBeforeHandler) handlerClass.newInstance();
                    } catch (Exception ignored) {
                        DEFAULT_AUTO_TYPE_HANDLER_INIT_ERROR = true;
                        // skip
                    }
                }
            }
        }
        {
            String property = System.getProperty(PROPERTY_AUTO_TYPE_HANDLER);
            if (property == null || property.isEmpty()) {
                property = JSONFactory.Conf.getProperty(PROPERTY_AUTO_TYPE_HANDLER);
            }
            if (property != null) {
                property = property.trim();
            }
            if (property != null && !property.isEmpty()) {
                Class handlerClass = TypeUtils.loadClass(property);
                if (handlerClass != null) {
                    try {
                        DEFAULT_AUTO_TYPE_HANDLER = (Consumer<Class>) handlerClass.newInstance();
                    } catch (Exception ignored) {
                        DEFAULT_AUTO_TYPE_HANDLER_INIT_ERROR = true;
                        // skip
                    }
                }
            }
        }
        {
            String property = System.getProperty("fastjson.parser.safeMode");
            if (property == null || property.isEmpty()) {
                property = JSONFactory.Conf.getProperty("fastjson.parser.safeMode");
            }
            if (property == null || property.isEmpty()) {
                property = System.getProperty("fastjson2.parser.safeMode");
            }
            if (property == null || property.isEmpty()) {
                property = JSONFactory.Conf.getProperty("fastjson2.parser.safeMode");
            }
            if (property != null) {
                property = property.trim();
            }
            SAFE_MODE = "true".equals(property);
        }
    }

    final ConcurrentMap<Type, ObjectReader> cache = new ConcurrentHashMap<>();

    final ConcurrentMap<Type, ObjectReader> cacheFieldBased = new ConcurrentHashMap<>();

    final ConcurrentMap<Integer, ConcurrentHashMap<Long, ObjectReader>> tclHashCaches = new ConcurrentHashMap<>();

    final ConcurrentMap<Long, ObjectReader> hashCache = new ConcurrentHashMap<>();

    final ConcurrentMap<Class, Class> mixInCache = new ConcurrentHashMap<>();

    final LRUAutoTypeCache autoTypeList = new LRUAutoTypeCache(1024);

    private final ConcurrentMap<Type, Map<Type, Function>> typeConverts = new ConcurrentHashMap<>();

    final ObjectReaderCreator creator;

    final List<ObjectReaderModule> modules = new CopyOnWriteArrayList<>();

    boolean disableReferenceDetect = JSONFactory.isDisableReferenceDetect();

    boolean disableArrayMapping = JSONFactory.isDisableArrayMapping();

    boolean disableJSONB = JSONFactory.isDisableJSONB();

    boolean disableAutoType = JSONFactory.isDisableAutoType();

    boolean disableSmartMatch = JSONFactory.isDisableSmartMatch();

    private volatile long[] acceptHashCodes;

    private AutoTypeBeforeHandler autoTypeBeforeHandler = DEFAULT_AUTO_TYPE_BEFORE_HANDLER;

    private Consumer<Class> autoTypeHandler = DEFAULT_AUTO_TYPE_HANDLER;

    PropertyNamingStrategy namingStrategy;

    {
        long[] hashCodes;
        if (AUTO_TYPE_ACCEPT_LIST == null) {
            hashCodes = new long[1];
        } else {
            hashCodes = new long[AUTO_TYPE_ACCEPT_LIST.length + 1];
            for (int i = 0; i < AUTO_TYPE_ACCEPT_LIST.length; i++) {
                hashCodes[i] = Fnv.hashCode64(AUTO_TYPE_ACCEPT_LIST[i]);
            }
        }
        hashCodes[hashCodes.length - 1] = -6293031534589903644L;
        Arrays.sort(hashCodes);
        acceptHashCodes = hashCodes;
        hashCache.put(ObjectArrayReader.TYPE_HASH_CODE, ObjectArrayReader.INSTANCE);
        // Fnv.hashCode64(String.class.getName());
        final long STRING_CLASS_NAME_HASH = -4834614249632438472L;
        hashCache.put(STRING_CLASS_NAME_HASH, ObjectReaderImplString.INSTANCE);
        hashCache.put(Fnv.hashCode64(TypeUtils.getTypeName(HashMap.class)), ObjectReaderImplMap.INSTANCE);
    }

    /**
     * Registers an ObjectReader for the specified hash code if it is not already registered.
     * This method handles both thread-local and global caching.
     *
     * @param hashCode the hash code for which to register the ObjectReader
     * @param objectReader the ObjectReader to register
     */
    public void registerIfAbsent(long hashCode, ObjectReader objectReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a type name to the auto-type accept list. Types in this list are allowed
     * for auto-type deserialization.
     *
     * @param name the type name to add to the accept list
     */
    public synchronized void addAutoTypeAccept(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public void addAutoTypeDeny(String name) {
    }

    /**
     * Gets the auto-type handler that is invoked when a type is auto-resolved.
     *
     * @return the auto-type handler, or null if none is set
     */
    public Consumer<Class> getAutoTypeHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the auto-type handler that will be invoked when a type is auto-resolved.
     *
     * @param autoTypeHandler the auto-type handler to set
     */
    public void setAutoTypeHandler(Consumer<Class> autoTypeHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the mixin source class for the specified target class.
     *
     * @param target the target class
     * @return the mixin source class, or null if no mixin is registered for the target
     */
    public Class getMixIn(Class target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clears all mixin mappings.
     */
    public void cleanupMixIn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registers a mixin mapping between a target class and a mixin source class.
     * Mixin allows modifying the serialization/deserialization behavior of a class
     * by applying annotations from another class.
     *
     * @param target the target class to which the mixin will be applied
     * @param mixinSource the source class from which annotations will be copied, or null to remove the mixin
     */
    public void mixIn(Class target, Class mixinSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registers a subtype class for see-also support. This allows the provider to
     * recognize and handle subtypes of the specified superclass.
     *
     * @param subTypeClass the subtype class to register
     */
    public void registerSeeAlsoSubType(Class subTypeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registers a subtype class with a specific name for see-also support.
     *
     * @param subTypeClass the subtype class to register
     * @param subTypeClassName the name of the subtype class, or null to use the class's simple name
     * @throws JSONException if the superclass is null
     */
    public void registerSeeAlsoSubType(Class subTypeClass, String subTypeClassName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registers an ObjectReader for the specified type. If an ObjectReader is already
     * registered for the type, it will be replaced.
     *
     * @param type the type for which to register the ObjectReader
     * @param objectReader the ObjectReader to register, or null to unregister
     * @param fieldBased whether the ObjectReader is field-based
     * @return the previous ObjectReader for the type, or null if there was no previous ObjectReader
     */
    public ObjectReader register(Type type, ObjectReader objectReader, boolean fieldBased) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registers an ObjectReader for the specified type using method-based reading.
     * If an ObjectReader is already registered for the type, it will be replaced.
     *
     * @param type the type for which to register the ObjectReader
     * @param objectReader the ObjectReader to register, or null to unregister
     * @return the previous ObjectReader for the type, or null if there was no previous ObjectReader
     */
    public ObjectReader register(Type type, ObjectReader objectReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registers an ObjectReader for the specified type using method-based reading
     * if it is not already registered.
     *
     * @param type the type for which to register the ObjectReader
     * @param objectReader the ObjectReader to register
     * @return the previous ObjectReader for the type, or null if there was no previous ObjectReader
     */
    public ObjectReader registerIfAbsent(Type type, ObjectReader objectReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registers an ObjectReader for the specified type if it is not already registered.
     *
     * @param type the type for which to register the ObjectReader
     * @param objectReader the ObjectReader to register
     * @param fieldBased whether the ObjectReader is field-based
     * @return the previous ObjectReader for the type, or null if there was no previous ObjectReader
     */
    public ObjectReader registerIfAbsent(Type type, ObjectReader objectReader, boolean fieldBased) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unregisters the ObjectReader for the specified type using method-based reading.
     *
     * @param type the type for which to unregister the ObjectReader
     * @return the unregistered ObjectReader, or null if there was no ObjectReader for the type
     */
    public ObjectReader unregisterObjectReader(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unregisters the ObjectReader for the specified type.
     *
     * @param type the type for which to unregister the ObjectReader
     * @param fieldBased whether the ObjectReader is field-based
     * @return the unregistered ObjectReader, or null if there was no ObjectReader for the type
     */
    public ObjectReader unregisterObjectReader(Type type, boolean fieldBased) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unregisters the specified ObjectReader for the given type using method-based reading,
     * but only if the currently registered reader matches the specified reader.
     *
     * @param type the type for which to unregister the ObjectReader
     * @param reader the ObjectReader to unregister
     * @return true if the ObjectReader was unregistered, false otherwise
     */
    public boolean unregisterObjectReader(Type type, ObjectReader reader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unregisters the specified ObjectReader for the given type, but only if the currently
     * registered reader matches the specified reader.
     *
     * @param type the type for which to unregister the ObjectReader
     * @param reader the ObjectReader to unregister
     * @param fieldBased whether the ObjectReader is field-based
     * @return true if the ObjectReader was unregistered, false otherwise
     */
    public boolean unregisterObjectReader(Type type, ObjectReader reader, boolean fieldBased) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registers an ObjectReaderModule. If the module is already registered, this method
     * does nothing and returns false.
     *
     * @param module the module to register
     * @return true if the module was registered, false if it was already registered
     */
    public boolean register(ObjectReaderModule module) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unregisters an ObjectReaderModule.
     *
     * @param module the module to unregister
     * @return true if the module was unregistered, false if it was not registered
     */
    public boolean unregister(ObjectReaderModule module) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Cleans up cached ObjectReaders and mixin mappings associated with the specified class.
     *
     * @param objectClass the class for which to clean up cached ObjectReaders
     */
    public void cleanup(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clears all cached ObjectReaders and mixin mappings.
     *
     * @since 2.0.53
     */
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean match(Type objectType, ObjectReader objectReader, ClassLoader classLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Cleans up cached ObjectReaders associated with the specified ClassLoader.
     * This method removes all cached readers that are related to classes loaded
     * by the given ClassLoader.
     *
     * @param classLoader the ClassLoader for which to clean up cached ObjectReaders
     */
    public void cleanup(ClassLoader classLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the ObjectReaderCreator used by this provider. If a context-specific creator
     * is available, it will be returned; otherwise, the default creator for this provider
     * will be returned.
     *
     * @return the ObjectReaderCreator
     */
    public ObjectReaderCreator getCreator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constructs an ObjectReaderProvider with the default ObjectReaderCreator based on
     * system configuration. The creator selection follows this priority:
     * 1. ASM creator (default, if not Android or GraalVM)
     * 2. Reflection/Lambda creator (fallback)
     *
     * <p>The provider is initialized with the base module and all registered modules.
     */
    public ObjectReaderProvider() {
        ObjectReaderCreator creator = null;
        switch(JSONFactory.CREATOR) {
            case "reflect":
            case "lambda":
                creator = ObjectReaderCreator.INSTANCE;
                break;
            case "asm":
            default:
                try {
                    if (!JDKUtils.ANDROID && !JDKUtils.GRAAL) {
                        creator = ObjectReaderCreatorASM.INSTANCE;
                    }
                } catch (Throwable ignored) {
                    // ignored
                }
                if (creator == null) {
                    creator = ObjectReaderCreator.INSTANCE;
                }
                break;
        }
        this.creator = creator;
        modules.add(new ObjectReaderBaseModule(this));
        init();
    }

    /**
     * Constructs an ObjectReaderProvider with the specified ObjectReaderCreator.
     *
     * @param creator the ObjectReaderCreator to use for creating ObjectReader instances
     */
    public ObjectReaderProvider(ObjectReaderCreator creator) {
        this.creator = creator;
        modules.add(new ObjectReaderBaseModule(this));
        init();
    }

    void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the type converter function that can convert values from one type to another.
     *
     * @param from the source type
     * @param to the target type
     * @return the converter function for the type pair, or null if no converter is registered
     */
    public Function getTypeConvert(Type from, Type to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Registers a type converter function that can convert values from one type to another.
     *
     * @param from the source type
     * @param to the target type
     * @param typeConvert the function to convert from source type to target type
     * @return the previous converter function for the type pair, or null if there was no previous converter
     */
    public Function registerTypeConvert(Type from, Type to, Function typeConvert) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an ObjectReader by its hash code. This method first checks thread-local cache,
     * then global cache for performance optimization.
     *
     * @param hashCode the hash code of the ObjectReader to retrieve
     * @return the ObjectReader associated with the hash code, or null if not found
     */
    public ObjectReader getObjectReader(long hashCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an ObjectReader for the specified type name, expected class, and features.
     * This method handles auto-type resolution and ObjectReader caching.
     *
     * @param typeName the name of the type
     * @param expectClass the expected class type
     * @param features the JSON reader features
     * @return the ObjectReader for the specified type, or null if the type cannot be resolved
     */
    public ObjectReader getObjectReader(String typeName, Class<?> expectClass, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final void afterAutoType(String typeName, Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks and resolves the class for auto-type support. This method handles security
     * validation and class loading for auto-type deserialization.
     *
     * @param typeName the name of the type to check
     * @param expectClass the expected class type
     * @param features the JSON reader features
     * @return the resolved Class, or null if the type cannot be resolved or is not allowed
     * @throws JSONException if the type is not supported or security checks fail
     */
    public Class<?> checkAutoType(String typeName, Class<?> expectClass, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the list of registered ObjectReader modules.
     *
     * @return the list of modules
     */
    public List<ObjectReaderModule> getModules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets bean information for the specified class by delegating to registered modules.
     *
     * @param beanInfo the BeanInfo object to populate with bean information
     * @param objectClass the class for which to get bean information
     */
    public void getBeanInfo(BeanInfo beanInfo, Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets field information for the specified field of a class.
     *
     * @param fieldInfo the FieldInfo object to populate with field information
     * @param objectClass the class containing the field
     * @param field the field for which to get information
     */
    public void getFieldInfo(FieldInfo fieldInfo, Class objectClass, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets field information for the specified constructor parameter.
     *
     * @param fieldInfo the FieldInfo object to populate with field information
     * @param objectClass the class containing the constructor
     * @param constructor the constructor containing the parameter
     * @param paramIndex the index of the parameter in the constructor
     * @param parameter the parameter for which to get information
     */
    public void getFieldInfo(FieldInfo fieldInfo, Class objectClass, Constructor constructor, int paramIndex, Parameter parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets field information for the specified method parameter.
     *
     * @param fieldInfo the FieldInfo object to populate with field information
     * @param objectClass the class containing the method
     * @param method the method containing the parameter
     * @param paramIndex the index of the parameter in the method
     * @param parameter the parameter for which to get information
     */
    public void getFieldInfo(FieldInfo fieldInfo, Class objectClass, Method method, int paramIndex, Parameter parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an ObjectReader for the specified type. If an ObjectReader for the type
     * is already cached, it will be returned directly. Otherwise, a new ObjectReader
     * will be created and cached.
     *
     * @param objectType the type for which to get an ObjectReader
     * @return the ObjectReader for the specified type
     */
    public ObjectReader getObjectReader(Type objectType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a value consumer creator for byte array values.
     *
     * @param objectClass the class for which to create the value consumer creator
     * @param fieldReaderArray the field readers to use
     * @return a function that creates ByteArrayValueConsumer instances
     */
    public Function<Consumer, ByteArrayValueConsumer> createValueConsumerCreator(Class objectClass, FieldReader[] fieldReaderArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a value consumer creator for char array values.
     *
     * @param objectClass the class for which to create the value consumer creator
     * @param fieldReaderArray the field readers to use
     * @return a function that creates CharArrayValueConsumer instances
     */
    public Function<Consumer, CharArrayValueConsumer> createCharArrayValueConsumerCreator(Class objectClass, FieldReader[] fieldReaderArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an ObjectReader for the specified type with field-based option.
     * If an ObjectReader for the type is already cached, it will be returned directly.
     * Otherwise, a new ObjectReader will be created and cached.
     *
     * @param objectType the type for which to get an ObjectReader
     * @param fieldBased whether to use field-based reading (true) or method-based reading (false)
     * @return the ObjectReader for the specified type
     */
    public ObjectReader getObjectReader(Type objectType, boolean fieldBased) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ObjectReader getObjectReaderInternal(Type objectType, boolean fieldBased) {
        ObjectReader objectReader = null;
        for (ObjectReaderModule module : modules) {
            objectReader = module.getObjectReader(this, objectType);
            if (objectReader != null) {
                ObjectReader previous = fieldBased ? cacheFieldBased.putIfAbsent(objectType, objectReader) : cache.putIfAbsent(objectType, objectReader);
                if (previous != null) {
                    objectReader = previous;
                }
                return objectReader;
            }
        }
        if (objectType instanceof TypeVariable) {
            Type[] bounds = ((TypeVariable<?>) objectType).getBounds();
            if (bounds.length > 0) {
                Type bound = bounds[0];
                if (bound instanceof Class) {
                    ObjectReader boundObjectReader = getObjectReader(bound, fieldBased);
                    if (boundObjectReader != null) {
                        ObjectReader previous = getPreviousObjectReader(fieldBased, objectType, boundObjectReader);
                        if (previous != null) {
                            boundObjectReader = previous;
                        }
                        return boundObjectReader;
                    }
                }
            }
        }
        if (objectType instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) objectType;
            Type rawType = parameterizedType.getRawType();
            Type[] typeArguments = parameterizedType.getActualTypeArguments();
            if (rawType instanceof Class) {
                Class rawClass = (Class) rawType;
                boolean generic = false;
                for (Class clazz = rawClass; clazz != Object.class; clazz = clazz.getSuperclass()) {
                    if (clazz.getTypeParameters().length > 0) {
                        generic = true;
                        break;
                    }
                }
                if (typeArguments.length == 0 || !generic) {
                    ObjectReader rawClassReader = getObjectReader(rawClass, fieldBased);
                    if (rawClassReader != null) {
                        ObjectReader previous = getPreviousObjectReader(fieldBased, objectType, rawClassReader);
                        if (previous != null) {
                            rawClassReader = previous;
                        }
                        return rawClassReader;
                    }
                }
                if (typeArguments.length == 1 && ArrayList.class.isAssignableFrom(rawClass)) {
                    return ObjectReaderImplList.of(objectType, rawClass, 0);
                }
                if (typeArguments.length == 2 && Map.class.isAssignableFrom(rawClass)) {
                    return ObjectReaderImplMap.of(objectType, (Class) rawType, 0);
                }
            }
        }
        Class<?> objectClass = TypeUtils.getMapping(objectType);
        String className = objectClass.getName();
        if (!fieldBased) {
            if ("com.google.common.collect.ArrayListMultimap".equals(className)) {
                objectReader = ObjectReaderImplMap.of(null, objectClass, 0);
            }
        }
        if (objectReader == null) {
            ObjectReaderCreator creator = getCreator();
            objectReader = creator.createObjectReader(objectClass, objectType, fieldBased, this);
        }
        ObjectReader previous = getPreviousObjectReader(fieldBased, objectType, objectReader);
        if (previous != null) {
            objectReader = previous;
        }
        return objectReader;
    }

    private ObjectReader getPreviousObjectReader(boolean fieldBased, Type objectType, ObjectReader boundObjectReader) {
        return fieldBased ? cacheFieldBased.putIfAbsent(objectType, boundObjectReader) : cache.putIfAbsent(objectType, boundObjectReader);
    }

    /**
     * Gets the auto-type before handler that is invoked before type resolution.
     *
     * @return the auto-type before handler, or null if none is set
     */
    public AutoTypeBeforeHandler getAutoTypeBeforeHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the auto-type before handler that will be invoked before type resolution.
     *
     * @param autoTypeBeforeHandler the auto-type before handler to set
     */
    public void setAutoTypeBeforeHandler(AutoTypeBeforeHandler autoTypeBeforeHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Date> getAutoTypeList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class LRUAutoTypeCache extends LinkedHashMap<String, Date> {

        private final int maxSize;

        public LRUAutoTypeCache(int maxSize) {
            super(16, 0.75f, false);
            this.maxSize = maxSize;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<String, Date> eldest) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Gets field information for the specified method of a class. This method also
     * handles setter methods by attempting to find corresponding fields.
     *
     * @param fieldInfo the FieldInfo object to populate with field information
     * @param objectClass the class containing the method
     * @param method the method for which to get information
     */
    public void getFieldInfo(FieldInfo fieldInfo, Class objectClass, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an object creator (supplier) for the specified class and reader features.
     *
     * @param objectClass the class for which to create an object creator
     * @param readerFeatures the reader features to use
     * @param <T> the type of the object
     * @return a supplier function that creates new instances of the object
     * @throws JSONException if no default constructor is found for the class
     */
    public <T> Supplier<T> createObjectCreator(Class<T> objectClass, long readerFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a FieldReader for the specified class, field name, and reader features.
     *
     * @param objectClass the class containing the field
     * @param fieldName the name of the field
     * @param readerFeatures the reader features to use
     * @return a FieldReader for the specified field, or null if the field is not found
     */
    public FieldReader createFieldReader(Class objectClass, String fieldName, long readerFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for a custom object with specified field names, types, and consumer.
     *
     * @param names the field names
     * @param types the field types
     * @param supplier the supplier function to create new instances of the object
     * @param c the field consumer to set field values
     * @param <T> the type of the object
     * @return the created ObjectReader
     */
    public <T> ObjectReader<T> createObjectReader(String[] names, Type[] types, Supplier<T> supplier, FieldConsumer<T> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an ObjectReader for a custom object with specified field names, types, features, and consumer.
     *
     * @param names the field names
     * @param types the field types
     * @param features the field features (can be null)
     * @param supplier the supplier function to create new instances of the object
     * @param c the field consumer to set field values
     * @param <T> the type of the object
     * @return the created ObjectReader
     */
    public <T> ObjectReader<T> createObjectReader(String[] names, Type[] types, long[] features, Supplier<T> supplier, FieldConsumer<T> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if reference detection is disabled.
     *
     * @return true if reference detection is disabled, false otherwise
     */
    public boolean isDisableReferenceDetect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if auto-type support is disabled.
     *
     * @return true if auto-type support is disabled, false otherwise
     */
    public boolean isDisableAutoType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if JSONB support is disabled.
     *
     * @return true if JSONB support is disabled, false otherwise
     */
    public boolean isDisableJSONB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if array mapping is disabled.
     *
     * @return true if array mapping is disabled, false otherwise
     */
    public boolean isDisableArrayMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets whether reference detection is disabled.
     *
     * @param disableReferenceDetect true to disable reference detection, false to enable it
     */
    public void setDisableReferenceDetect(boolean disableReferenceDetect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets whether array mapping is disabled.
     *
     * @param disableArrayMapping true to disable array mapping, false to enable it
     */
    public void setDisableArrayMapping(boolean disableArrayMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets whether JSONB support is disabled.
     *
     * @param disableJSONB true to disable JSONB support, false to enable it
     */
    public void setDisableJSONB(boolean disableJSONB) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets whether auto-type support is disabled.
     *
     * @param disableAutoType true to disable auto-type support, false to enable it
     */
    public void setDisableAutoType(boolean disableAutoType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if smart match is disabled.
     *
     * @return true if smart match is disabled, false otherwise
     */
    public boolean isDisableSmartMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets whether smart match is disabled.
     *
     * @param disableSmartMatch true to disable smart match, false to enable it
     */
    public void setDisableSmartMatch(boolean disableSmartMatch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the property naming strategy used by this provider.
     *
     * @return the property naming strategy, or null if none is set
     * @since 2.0.52
     */
    public PropertyNamingStrategy getNamingStrategy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the property naming strategy used by this provider.
     *
     * @param namingStrategy the property naming strategy to set
     * @since 2.0.52
     */
    public void setNamingStrategy(PropertyNamingStrategy namingStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
