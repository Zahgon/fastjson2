package com.alibaba.fastjson2;

import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.filter.NameFilter;
import com.alibaba.fastjson2.filter.ValueFilter;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplEnum;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.*;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.*;
import java.time.temporal.TemporalAccessor;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;
import static com.alibaba.fastjson2.util.BeanUtils.getAnnotations;
import static com.alibaba.fastjson2.util.JDKUtils.ANDROID;
import static com.alibaba.fastjson2.util.JDKUtils.GRAAL;
import static com.alibaba.fastjson2.util.TypeUtils.toBigDecimal;

public class JSONObject extends LinkedHashMap<String, Object> implements InvocationHandler {

    private static final long serialVersionUID = 1L;

    static ObjectReader<JSONArray> arrayReader;

    static final long NONE_DIRECT_FEATURES = ReferenceDetection.mask | PrettyFormat.mask | NotWriteEmptyArray.mask | NotWriteDefaultValue.mask;

    /**
     * default
     */
    public JSONObject() {
        super();
    }

    /**
     * @param initialCapacity the initial capacity = (number of elements to store / load factor) + 1
     * @throws IllegalArgumentException If the initial capacity is negative
     */
    public JSONObject(int initialCapacity) {
        super(initialCapacity);
    }

    /**
     * @param initialCapacity the initial capacity = (number of elements to store / load factor) + 1
     * @param loadFactor the load factor
     * @throws IllegalArgumentException If the initial capacity is negative or the load factor is negative
     * @since 2.0.2
     */
    public JSONObject(int initialCapacity, float loadFactor) {
        super(initialCapacity, loadFactor);
    }

    /**
     * @param initialCapacity the initial capacity = (number of elements to store / load factor) + 1
     * @param loadFactor the load factor
     * @param accessOrder the ordering mode - true for access-order, false for insertion-order
     * @throws IllegalArgumentException If the initial capacity is negative or the load factor is negative
     * @since 2.0.2
     */
    public JSONObject(int initialCapacity, float loadFactor, boolean accessOrder) {
        super(initialCapacity, loadFactor, accessOrder);
    }

    /**
     * @param map the map whose mappings are to be placed in this map
     * @throws NullPointerException If the specified map is null
     */
    @SuppressWarnings("unchecked")
    public JSONObject(Map map) {
        super(map);
    }

    /**
     * Returns the Object of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     */
    public Object get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the Object of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @since 2.0.2
     */
    @Override
    public Object get(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getByPath(String jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if this map contains a mapping for the specified key
     *
     * @param key the key whose presence in this map is to be tested
     */
    public boolean containsKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if this map contains a mapping for the specified key
     *
     * @param key the key whose presence in this map is to be tested
     */
    @Override
    public boolean containsKey(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param key the key whose associated value is to be returned
     * @param defaultValue the default mapping of the key
     */
    public Object getOrDefault(String key, Object defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param key the key whose associated value is to be returned
     * @param defaultValue the default mapping of the key
     * @since 2.0.2
     */
    @Override
    public Object getOrDefault(Object key, Object defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Iterates over the JSONArray elements associated with the given key.
     *
     * @param key the key whose associated JSONArray is to be iterated
     * @param action the action to be performed for each JSONObject element
     * @since 2.0.52
     * @deprecated Typo in the method name. Use {@link #forEachArrayObject(String, Consumer) forEachArrayObject} instead
     */
    @Deprecated
    public void forEchArrayObject(String key, Consumer<JSONObject> action) {
        forEachArrayObject(key, action);
    }

    /**
     * Iterates over the JSONArray elements associated with the given key.
     *
     * @param key the key whose associated JSONArray is to be iterated
     * @param action the action to be performed for each JSONObject element
     */
    public void forEachArrayObject(String key, Consumer<JSONObject> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link JSONArray} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link JSONArray} or null
     */
    @SuppressWarnings("unchecked")
    public JSONArray getJSONArray(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a list of objects of the specified type from the associated JSONArray in this {@link JSONObject}.
     *
     * @param <T> the type of elements in the list
     * @param key the key whose associated value is to be returned
     * @param itemClass the class of the items in the list
     * @param features features to be enabled in parsing
     * @return a list of objects or null
     */
    public <T> List<T> getList(String key, Class<T> itemClass, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link JSONObject} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link JSONObject} or null
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public JSONObject getJSONObject(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link String} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link String} or null
     */
    public String getString(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link String} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @param defaultValue the default mapping of the key
     * @return {@link String} or null
     */
    public String getString(String key, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Double} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link Double} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable double
     * @throws JSONException Unsupported type conversion to {@link Double}
     */
    public Double getDouble(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a double value of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return double
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable double
     * @throws JSONException Unsupported type conversion to double value
     */
    public double getDoubleValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Float} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link Float} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable float
     * @throws JSONException Unsupported type conversion to {@link Float}
     */
    public Float getFloat(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a float value of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return float
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable float
     * @throws JSONException Unsupported type conversion to float value
     */
    public float getFloatValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Long} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link Long} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable long
     * @throws JSONException Unsupported type conversion to {@link Long}
     */
    public Long getLong(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a long value of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return long
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable long
     * @throws JSONException Unsupported type conversion to long value
     */
    public long getLongValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a long value of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @param defaultValue the default mapping of the key
     * @return long
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable long
     * @throws JSONException Unsupported type conversion to long value
     */
    public long getLongValue(String key, long defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Integer} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link Integer} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable int
     * @throws JSONException Unsupported type conversion to {@link Integer}
     */
    public Integer getInteger(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an int value of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return int
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable int
     * @throws JSONException Unsupported type conversion to int value
     */
    public int getIntValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an int value of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @param defaultValue the default mapping of the key
     * @return int
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable int
     * @throws JSONException Unsupported type conversion to int value
     */
    public int getIntValue(String key, int defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Short} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link Short} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable short
     * @throws JSONException Unsupported type conversion to {@link Short}
     */
    public Short getShort(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a short value of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return short
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable short
     * @throws JSONException Unsupported type conversion to short value
     */
    public short getShortValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Byte} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link Byte} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable byte
     * @throws JSONException Unsupported type conversion to {@link Byte}
     */
    public Byte getByte(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a byte value of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return byte
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable byte
     * @throws JSONException Unsupported type conversion to byte value
     */
    public byte getByteValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBytes(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Boolean} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link Boolean} or null
     * @throws JSONException Unsupported type conversion to {@link Boolean}
     */
    public Boolean getBoolean(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a boolean value of the associated key in this object.
     *
     * @param key the key whose associated value is to be returned
     * @return boolean
     * @throws JSONException Unsupported type conversion to boolean value
     */
    public boolean getBooleanValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a boolean value of the associated key in this object.
     *
     * @param key the key whose associated value is to be returned
     * @param defaultValue the default mapping of the key
     * @return boolean
     * @throws JSONException Unsupported type conversion to boolean value
     */
    public boolean getBooleanValue(String key, boolean defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link BigInteger} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link BigInteger} or null
     * @throws JSONException Unsupported type conversion to {@link BigInteger}
     * @throws NumberFormatException If the value of get is {@link String} and it is not a valid representation of {@link BigInteger}
     */
    public BigInteger getBigInteger(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link BigDecimal} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link BigDecimal} or null
     * @throws JSONException Unsupported type conversion to {@link BigDecimal}
     * @throws NumberFormatException If the value of get is {@link String} and it is not a valid representation of {@link BigDecimal}
     */
    public BigDecimal getBigDecimal(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Date} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link Date} or null
     */
    public Date getDate(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.27
     */
    public Date getDate(String key, Date defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link BigInteger} of the associated keys in this {@link JSONObject}.
     *
     * @param key the key whose associated value is to be returned
     * @return {@link BigInteger} or null
     */
    public Instant getInstant(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public LocalDate getLocalDate(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public LocalDate getLocalDate(String key, LocalDate defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public LocalTime getLocalTime(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public LocalTime getLocalTime(String key, LocalTime defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public OffsetTime getOffsetTime(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public OffsetTime getOffsetTime(String key, OffsetTime defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public LocalDateTime getLocalDateTime(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public LocalDateTime getLocalDateTime(String key, LocalDateTime defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public OffsetDateTime getOffsetDateTime(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public OffsetDateTime getOffsetDateTime(String key, OffsetDateTime defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public ZonedDateTime getZonedDateTime(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.57
     */
    public ZonedDateTime getZonedDateTime(String key, ZonedDateTime defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serialize to JSON {@link String}
     *
     * @return JSON {@link String}
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serialize to JSON {@link String}
     *
     * @param features features to be enabled in serialization
     * @return JSON {@link String}
     */
    public String toString(JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serialize to JSON {@link String}
     *
     * @param features features to be enabled in serialization
     * @return JSON {@link String}
     */
    public String toJSONString(JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serialize Java Object to JSON {@link String} with specified {@link JSONReader.Feature}s enabled
     *
     * @param object Java Object to be serialized into JSON {@link String}
     * @param features features to be enabled in serialization
     * @since 2.0.6
     */
    public static String toJSONString(Object object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serialize to JSONB bytes
     *
     * @param features features to be enabled in serialization
     * @return JSONB bytes
     */
    public byte[] toJSONBBytes(JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.4
     */
    public <T> T to(Function<JSONObject, T> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert this {@link JSONObject} to the specified Object
     *
     * <pre>{@code
     * JSONObject obj = ...
     * Map<String, User> users = obj.to(new TypeReference<HashMap<String, User>>(){}.getType());
     * }</pre>
     *
     * @param type specify the {@link Type} to be converted
     * @param features features to be enabled in parsing
     * @since 2.0.4
     */
    @SuppressWarnings("unchecked")
    public <T> T to(Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert this {@link JSONObject} to the specified Object
     *
     * <pre>{@code
     * JSONObject obj = ...
     * Map<String, User> users = obj.to(new TypeReference<HashMap<String, User>>(){});
     * }</pre>
     *
     * @param typeReference specify the {@link TypeReference} to be converted
     * @param features features to be enabled in parsing
     * @since 2.0.7
     */
    public <T> T to(TypeReference<T> typeReference, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert this {@link JSONObject} to the specified Object
     *
     * <pre>{@code
     * JSONObject obj = ...
     * User user = obj.to(User.class);
     * }</pre>
     *
     * @param clazz specify the {@code Class<T>} to be converted
     * @param features features to be enabled in parsing
     * @since 2.0.4
     */
    @SuppressWarnings("unchecked")
    public <T> T to(Class<T> clazz, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void copyTo(Object object, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert this {@link JSONObject} to the specified Object
     *
     * @param clazz specify the {@code Class<T>} to be converted
     * @param features features to be enabled in parsing
     */
    public <T> T toJavaObject(Class<T> clazz, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert this {@link JSONObject} to the specified Object
     *
     * @param type specify the {@link Type} to be converted
     * @param features features to be enabled in parsing
     * @deprecated since 2.0.4, please use {@link #to(Type, JSONReader.Feature...)}
     */
    public <T> T toJavaObject(Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert this {@link JSONObject} to the specified Object
     *
     * @param typeReference specify the {@link TypeReference} to be converted
     * @param features features to be enabled in parsing
     * @deprecated since 2.0.4, please use {@link #to(Type, JSONReader.Feature...)}
     */
    public <T> T toJavaObject(TypeReference<T> typeReference, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the result of the {@link Type} converter conversion of the associated value in this {@link JSONObject}.
     * <p>
     * {@code User user = jsonObject.getObject("user", User.class);}
     *
     * @param key the key whose associated value is to be returned
     * @param type specify the {@link Class} to be converted
     * @return {@code <T>} or null
     * @throws JSONException If no suitable conversion method is found
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public <T> T getObject(String key, Class<T> type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the result of the {@link Type} converter conversion of the associated value in this {@link JSONObject}.
     * <p>
     * {@code User user = jsonObject.getObject("user", User.class);}
     *
     * @param key the key whose associated value is to be returned
     * @param type specify the {@link Type} to be converted
     * @param features features to be enabled in parsing
     * @return {@code <T>} or {@code null}
     * @throws JSONException If no suitable conversion method is found
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public <T> T getObject(String key, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the result of the {@link Type} converter conversion of the associated value in this {@link JSONObject}.
     * <p>
     * {@code User user = jsonObject.getObject("user", User.class);}
     *
     * @param key the key whose associated value is to be returned
     * @param typeReference specify the {@link TypeReference} to be converted
     * @param features features to be enabled in parsing
     * @return {@code <T>} or {@code null}
     * @throws JSONException If no suitable conversion method is found
     * @since 2.0.3
     */
    public <T> T getObject(String key, TypeReference<T> typeReference, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.4
     */
    public <T> T getObject(String key, Function<JSONObject, T> creator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Handles method invocations on a proxy instance.
     *
     * @param proxy proxy object, currently useless
     * @param method methods that need reflection
     * @param args parameters of invoke
     * @return the result of the method invocation
     * @throws Throwable if an error occurs during method invocation
     * @throws UnsupportedOperationException If reflection for this method is not supported
     * @throws ArrayIndexOutOfBoundsException If the length of args does not match the length of the method parameter
     */
    @Override
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the JSON field name from the method's annotations.
     *
     * @param method the method to get the JSON field name from
     * @return the JSON field name, or null if not found
     * @since 2.0.4
     */
    private String getJSONFieldName(Method method) {
        String name = null;
        Annotation[] annotations = getAnnotations(method);
        for (Annotation annotation : annotations) {
            Class<? extends Annotation> annotationType = annotation.annotationType();
            JSONField jsonField = BeanUtils.findAnnotation(annotation, JSONField.class);
            if (Objects.nonNull(jsonField)) {
                name = jsonField.name();
                if (name.isEmpty()) {
                    name = null;
                }
            } else if ("com.alibaba.fastjson.annotation.JSONField".equals(annotationType.getName())) {
                NameConsumer nameConsumer = new NameConsumer(annotation);
                BeanUtils.annotationMethods(annotationType, nameConsumer);
                if (nameConsumer.name != null) {
                    name = nameConsumer.name;
                }
            }
        }
        return name;
    }

    /**
     * Creates and puts a new JSONArray with the specified name.
     *
     * @param name the name for the new JSONArray
     * @return the created JSONArray
     */
    public JSONArray putArray(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and puts a new JSONObject with the specified name.
     *
     * @param name the name for the new JSONObject
     * @return the created JSONObject
     */
    public JSONObject putObject(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Consumer for processing method names.
     *
     * @since 2.0.3
     */
    static class NameConsumer implements Consumer<Method> {

        final Annotation annotation;

        String name;

        NameConsumer(Annotation annotation) {
            this.annotation = annotation;
        }

        @Override
        public void accept(Method method) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Chained addition of elements
     *
     * <pre>
     * JSONObject object = new JSONObject().fluentPut("a", 1).fluentPut("b", 2).fluentPut("c", 3);
     * </pre>
     *
     * @param key key with which the specified value is to be associated
     * @param value value to be associated with the specified key
     */
    public JSONObject fluentPut(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if this JSONObject is valid according to the specified JSON schema.
     *
     * @param schema the JSON schema to validate against
     * @return true if this JSONObject is valid according to the schema, false otherwise
     * @since 2.0.4
     */
    public boolean isValid(JSONSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies a name filter to an iterable collection.
     *
     * @param iterable the iterable collection to apply the filter to
     * @param nameFilter the name filter to apply
     * @since 2.0.3
     */
    static void nameFilter(Iterable<?> iterable, NameFilter nameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies a name filter to a map.
     *
     * @param map the map to apply the filter to
     * @param nameFilter the name filter to apply
     * @since 2.0.3
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    static void nameFilter(Map map, NameFilter nameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies a value filter to an iterable collection.
     *
     * @param iterable the iterable collection to apply the filter to
     * @param valueFilter the value filter to apply
     * @since 2.0.3
     */
    @SuppressWarnings("rawtypes")
    static void valueFilter(Iterable<?> iterable, ValueFilter valueFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies a value filter to a map.
     *
     * @param map the map to apply the filter to
     * @param valueFilter the value filter to apply
     * @since 2.0.3
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    static void valueFilter(Map map, ValueFilter valueFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies a value filter to this JSONObject.
     *
     * @param valueFilter the value filter to apply
     * @since 2.0.3
     */
    public void valueFilter(ValueFilter valueFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies a name filter to this JSONObject.
     *
     * @param nameFilter the name filter to apply
     * @since 2.0.3
     */
    public void nameFilter(NameFilter nameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @see JSONObject#JSONObject(Map)
     */
    @Override
    public JSONObject clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Evaluates a JSONPath expression against this JSONObject.
     *
     * @param path the JSONPath expression to evaluate
     * @return the result of evaluating the JSONPath expression
     * @see JSONPath#paths(Object)
     */
    public Object eval(JSONPath path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the size of the value associated with the given key if it is a Map or Collection.
     * For other types, returns 0.
     *
     * @param key the key whose associated value's size is to be returned
     * @return the size of the value if it is a Map or Collection, otherwise 0
     * @since 2.0.24
     */
    public int getSize(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <pre>
     * JSONObject jsonObject = JSONObject.of();
     * </pre>
     */
    public static JSONObject of() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack a pair of key-values as {@link JSONObject}
     *
     * <pre>
     * JSONObject jsonObject = JSONObject.of("name", "fastjson2");
     * </pre>
     *
     * @param key the key of the element
     * @param value the value of the element
     */
    public static JSONObject of(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack two key-value pairs as {@link JSONObject}
     *
     * <pre>
     * JSONObject jsonObject = JSONObject.of("key1", "value1", "key2", "value2");
     * </pre>
     *
     * @param k1 first key
     * @param v1 first value
     * @param k2 second key
     * @param v2 second value
     * @since 2.0.2
     */
    public static JSONObject of(String k1, Object v1, String k2, Object v2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack three key-value pairs as {@link JSONObject}
     *
     * <pre>
     * JSONObject jsonObject = JSONObject.of("key1", "value1", "key2", "value2", "key3", "value3");
     * </pre>
     *
     * @param k1 first key
     * @param v1 first value
     * @param k2 second key
     * @param v2 second value
     * @param k3 third key
     * @param v3 third value
     * @since 2.0.2
     */
    public static JSONObject of(String k1, Object v1, String k2, Object v2, String k3, Object v3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack three key-value pairs as {@link JSONObject}
     *
     * <pre>
     * JSONObject jsonObject = JSONObject.of("key1", "value1", "key2", "value2", "key3", "value3", "key4", "value4");
     * </pre>
     *
     * @param k1 first key
     * @param v1 first value
     * @param k2 second key
     * @param v2 second value
     * @param k3 third key
     * @param v3 third value
     * @param k4 four key
     * @param v4 four value
     * @since 2.0.8
     */
    public static JSONObject of(String k1, Object v1, String k2, Object v2, String k3, Object v3, String k4, Object v4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack three key-value pairs as {@link JSONObject}
     *
     * <pre>
     * JSONObject jsonObject = JSONObject.of("key1", "value1", "key2", "value2", "key3", "value3", "key4", "value4", "key5", "value5");
     * </pre>
     *
     * @param k1 first key
     * @param v1 first value
     * @param k2 second key
     * @param v2 second value
     * @param k3 third key
     * @param v3 third value
     * @param k4 four key
     * @param v4 four value
     * @param k5 five key
     * @param v5 five value
     * @since 2.0.21
     */
    public static JSONObject of(String k1, Object v1, String k2, Object v2, String k3, Object v3, String k4, Object v4, String k5, Object v5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack multiple key-value pairs as {@link JSONObject}
     *
     * <pre>
     * JSONObject jsonObject = JSONObject.of("key1", "value1", "key2", "value2", "key3", "value3", "key4", "value4", "key5", "value5", kvArray);
     * </pre>
     *
     * @param k1 first key
     * @param v1 first value
     * @param k2 second key
     * @param v2 second value
     * @param k3 third key
     * @param v3 third value
     * @param k4 four key
     * @param v4 four value
     * @param k5 five key
     * @param v5 five value
     * @param kvArray multiple key-value
     * @since 2.0.53
     */
    public static JSONObject of(String k1, Object v1, String k2, Object v2, String k3, Object v3, String k4, Object v4, String k5, Object v5, Object... kvArray) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack multiple key-value pairs as {@link JSONObject}
     *
     * <pre>
     * JSONObject jsonObject = JSONObject.of(Object... kvArray);
     * </pre>
     *
     * @param kvArray key-value
     * @since 2.0.53
     */
    private static JSONObject of(JSONObject jsonObject, Object... kvArray) {
        if (kvArray == null || kvArray.length == 0) {
            throw new JSONException("The kvArray cannot be empty");
        }
        final int kvArrayLength = kvArray.length;
        if ((kvArrayLength & 1) == 1) {
            throw new JSONException("The length of kvArray cannot be odd");
        }
        boolean valueMaybeNull = false;
        for (int i = 0; i < kvArrayLength; i++) {
            Object keyObj = kvArray[i++];
            if (!(keyObj instanceof String)) {
                throw new JSONException("The value corresponding to the even bit index of kvArray is key, which cannot be null and must be of type string");
            }
            String key = (String) keyObj;
            if (valueMaybeNull) {
                if (jsonObject.containsKey(key)) {
                    throw new JSONException("The value corresponding to the even bit index of kvArray is key and cannot be duplicated");
                }
                jsonObject.put(key, kvArray[i]);
            } else {
                Object old = jsonObject.put(key, kvArray[i]);
                if (old != null) {
                    throw new JSONException("The value corresponding to the even bit index of kvArray is key and cannot be duplicated");
                }
                valueMaybeNull = kvArray[i] == null;
            }
        }
        return jsonObject;
    }

    /**
     * See {@link JSON#parseObject} for details
     */
    public static <T> T parseObject(String text, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See {@link JSON#parseObject} for details
     */
    public static <T> T parseObject(String text, Class<T> objectClass, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See {@link JSON#parseObject} for details
     */
    public static <T> T parseObject(String text, Type objectType, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See {@link JSON#parseObject} for details
     */
    public static <T> T parseObject(String text, TypeReference<T> typeReference, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See {@link JSON#parseObject} for details
     */
    public static JSONObject parseObject(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See {@link JSON#parse} for details
     *
     * @since 2.0.13
     */
    public static JSONObject parse(String text, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See {@link JSON#toJSON} for details
     */
    public static JSONObject from(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See {@link JSON#toJSON} for details
     */
    public static JSONObject from(Object obj, JSONWriter.Feature... writeFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isArray(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
