package com.alibaba.fastjson2;

import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplEnum;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.*;
import java.time.temporal.TemporalAccessor;
import java.util.*;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONObject.NONE_DIRECT_FEATURES;
import static com.alibaba.fastjson2.util.TypeUtils.toBigDecimal;

public class JSONArray extends ArrayList<Object> {

    private static final long serialVersionUID = 1L;

    static ObjectWriter<JSONArray> arrayWriter;

    /**
     * default
     */
    public JSONArray() {
        super();
    }

    /**
     * @param initialCapacity the initial capacity of the {@link JSONArray}
     * @throws IllegalArgumentException If the specified initial capacity is negative
     */
    public JSONArray(int initialCapacity) {
        super(initialCapacity);
    }

    /**
     * @param collection the collection whose elements are to be placed into this {@link JSONArray}
     * @throws NullPointerException If the specified collection is null
     */
    public JSONArray(Collection<?> collection) {
        super(collection);
    }

    /**
     * @param items the array whose elements are to be placed into this {@link JSONArray}
     * @throws NullPointerException If the specified items is null
     */
    public JSONArray(Object... items) {
        super(items.length);
        super.addAll(Arrays.asList(items));
    }

    /**
     * Replaces the element at the specified position with the specified element
     *
     * <pre>{@code
     *    JSONArray array = new JSONArray();
     *    array.add(-1); // [-1]
     *    array.add(2); // [-1,2]
     *    array.set(0, 1); // [1,2]
     *    array.set(4, 3); // [1,2,null,null,3]
     *    array.set(-1, -1); // [1,2,null,null,-1]
     *    array.set(-2, -2); // [1,2,null,-2,-1]
     *    array.set(-6, -6); // [-6,1,2,null,-2,-1]
     * }</pre>
     *
     * @param index index of the element to replace
     * @param element element to be stored at the specified position
     * @return the element previously at the specified position
     * @since 2.0.3
     */
    @Override
    public Object set(int index, Object element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link JSONArray} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link JSONArray} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public JSONArray getJSONArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link JSONObject} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link JSONObject} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public JSONObject getJSONObject(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link String} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link String} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public String getString(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link String} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @param defaultValue the default mapping of the index
     * @return {@link String} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public String getString(int index, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Double} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link Double} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable double
     * @throws JSONException Unsupported type conversion to {@link Double}
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public Double getDouble(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a double value at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return double
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable double
     * @throws JSONException Unsupported type conversion to double value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public double getDoubleValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Float} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link Float} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable float
     * @throws JSONException Unsupported type conversion to {@link Float}
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public Float getFloat(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a float value at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return float
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable float
     * @throws JSONException Unsupported type conversion to float value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public float getFloatValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Long} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link Long} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable long
     * @throws JSONException Unsupported type conversion to {@link Long}
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public Long getLong(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a long value at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return long
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable long
     * @throws JSONException Unsupported type conversion to long value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public long getLongValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Integer} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link Integer} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable int
     * @throws JSONException Unsupported type conversion to {@link Integer}
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public Integer getInteger(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an int value at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return int
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable int
     * @throws JSONException Unsupported type conversion to int value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public int getIntValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Short} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link Short} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable short
     * @throws JSONException Unsupported type conversion to {@link Short}
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public Short getShort(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a short value at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return short
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable short
     * @throws JSONException Unsupported type conversion to short value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public short getShortValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Byte} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link Byte} or null
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable byte
     * @throws JSONException Unsupported type conversion to {@link Byte}
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public Byte getByte(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a byte value at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return byte
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable byte
     * @throws JSONException Unsupported type conversion to byte value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public byte getByteValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Boolean} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link Boolean} or null
     * @throws JSONException Unsupported type conversion to {@link Boolean}
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public Boolean getBoolean(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a boolean value at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return boolean
     * @throws JSONException Unsupported type conversion to boolean value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public boolean getBooleanValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link BigInteger} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link BigInteger} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @throws JSONException Unsupported type conversion to {@link BigInteger}
     * @throws NumberFormatException If the value of get is {@link String} and it is not a valid representation of {@link BigInteger}
     */
    public BigInteger getBigInteger(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link BigDecimal} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link BigDecimal} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @throws JSONException Unsupported type conversion to {@link BigDecimal}
     * @throws NumberFormatException If the value of get is {@link String} and it is not a valid representation of {@link BigDecimal}
     */
    public BigDecimal getBigDecimal(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Date} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link Date} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public Date getDate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Date} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @param defaultValue default value to return if the element is null
     * @return {@link Date} or defaultValue
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.27
     */
    public Date getDate(int index, Date defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link Instant} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link Instant} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public Instant getInstant(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link LocalDate} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link LocalDate} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public LocalDate getLocalDate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link LocalDate} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @param defaultValue default value to return if the element is null
     * @return {@link LocalDate} or defaultValue
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public LocalDate getLocalDate(int index, LocalDate defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link LocalTime} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link LocalTime} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public LocalTime getLocalTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link LocalTime} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @param defaultValue default value to return if the element is null
     * @return {@link LocalTime} or defaultValue
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public LocalTime getLocalTime(int index, LocalTime defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link OffsetTime} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link OffsetTime} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public OffsetTime getOffsetTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link OffsetTime} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @param defaultValue default value to return if the element is null
     * @return {@link OffsetTime} or defaultValue
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public OffsetTime getOffsetTime(int index, OffsetTime defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link LocalDateTime} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link LocalDateTime} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public LocalDateTime getLocalDateTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link LocalDateTime} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @param defaultValue default value to return if the element is null
     * @return {@link LocalDateTime} or defaultValue
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public LocalDateTime getLocalDateTime(int index, LocalDateTime defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link OffsetDateTime} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link OffsetDateTime} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public OffsetDateTime getOffsetDateTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link OffsetDateTime} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @param defaultValue default value to return if the element is null
     * @return {@link OffsetDateTime} or defaultValue
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public OffsetDateTime getOffsetDateTime(int index, OffsetDateTime defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link ZonedDateTime} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @return {@link ZonedDateTime} or null
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public ZonedDateTime getZonedDateTime(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the {@link ZonedDateTime} at the specified location in this {@link JSONArray}.
     *
     * @param index index of the element to return
     * @param defaultValue default value to return if the element is null
     * @return {@link ZonedDateTime} or defaultValue
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     * @since 2.0.57
     */
    public ZonedDateTime getZonedDateTime(int index, ZonedDateTime defaultValue) {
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
    @SuppressWarnings("unchecked")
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
     * @since 2.0.15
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
     * Convert this {@link JSONArray} to the specified Object
     *
     * <pre>{@code
     * JSONArray array = ...
     * List<User> users = array.to(new TypeReference<ArrayList<User>>(){}.getType());
     * }</pre>
     *
     * @param type specify the {@link Type} to be converted
     * @since 2.0.4
     */
    public <T> T to(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert this {@link JSONArray} to the specified Object
     *
     * <pre>{@code
     * JSONArray array = ...
     * List<User> users = array.to(new TypeReference<ArrayList<User>>(){}.getType());
     * }</pre>
     *
     * @param type specify the {@link Type} to be converted
     * @since 2.0.51
     */
    @SuppressWarnings("unchecked")
    public <T> T to(Type type, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.9
     */
    @SuppressWarnings("unchecked")
    public <T> T to(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert this {@link JSONArray} to the specified Object
     *
     * @param type specify the {@link Type} to be converted
     * @deprecated since 2.0.4, please use {@link #to(Type)}
     */
    @Deprecated
    public <T> T toJavaObject(Type type) {
        return to(type);
    }

    /**
     * Convert all the members of this {@link JSONArray} into the specified Object.
     *
     * <pre>{@code
     * String json = "[{\"id\": 1, \"name\": \"fastjson\"}, {\"id\": 2, \"name\": \"fastjson2\"}]";
     * JSONArray array = JSON.parseArray(json);
     * List<User> users = array.toList(User.class);
     * }</pre>
     *
     * @param itemClass specify the {@code Class<T>} to be converted
     * @param features features to be enabled in parsing
     * @since 2.0.4
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public <T> List<T> toList(Class<T> itemClass, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert all the members of this {@link JSONArray} into the specified Object.
     *
     * <pre>{@code
     * String json = "[{\"id\": 1, \"name\": \"fastjson\"}, {\"id\": 2, \"name\": \"fastjson2\"}]";
     * JSONArray array = JSON.parseArray(json);
     * List<User> users = array.toList(User.class);
     * }</pre>
     *
     * @param itemClass specify the {@code Class<T>} to be converted
     * @param features features to be enabled in parsing
     * @since 2.0.4
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public <T> T[] toArray(Class<T> itemClass, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert all the members of this {@link JSONArray} into the specified Object.
     *
     * @param clazz specify the {@code Class<T>} to be converted
     * @param features features to be enabled in parsing
     * please use {@link #toList(Class, JSONReader.Feature...)}
     */
    public <T> List<T> toJavaList(Class<T> clazz, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the result of the {@link Type} converter conversion of the element at the specified position in this {@link JSONArray}.
     *
     * <pre>{@code
     * JSONArray array = ...
     * User user = array.getObject(0, TypeReference<HashMap<String ,User>>(){}.getType());
     * }</pre>
     *
     * @param index index of the element to return
     * @param type specify the {@link Type} to be converted
     * @return {@code <T>} or null
     * @throws JSONException If no suitable conversion method is found
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public <T> T getObject(int index, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the result of the {@link Type} converter conversion of the element at the specified position in this {@link JSONArray}.
     * <p>
     * {@code User user = jsonArray.getObject(0, User.class);}
     *
     * @param index index of the element to return
     * @param type specify the {@link Class} to be converted
     * @return {@code <T>} or null
     * @throws JSONException If no suitable conversion method is found
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    public <T> T getObject(int index, Class<T> type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.3
     */
    public <T> T getObject(int index, Function<JSONObject, T> creator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a new {@link JSONObject} to the end of this {@link JSONArray}.
     *
     * @return the newly created {@link JSONObject}
     * @since 2.0.3
     */
    public JSONObject addObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a new {@link JSONArray} to the end of this {@link JSONArray}.
     *
     * @return the newly created {@link JSONArray}
     * @since 2.0.3
     */
    public JSONArray addArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Chained addition of elements
     *
     * <pre>
     * JSONArray array = new JSONArray().fluentAdd(1).fluentAdd(2).fluentAdd(3);
     * </pre>
     *
     * @param element element to be appended to this list
     * @return this {@link JSONArray} instance
     * @since 2.0.3
     */
    public JSONArray fluentAdd(Object element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Chained clear operation that removes all elements from this {@link JSONArray}.
     *
     * @return this {@link JSONArray} instance
     * @since 2.0.3
     */
    public JSONArray fluentClear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Chained remove operation that removes the element at the specified position.
     *
     * @param index the index of the element to be removed
     * @return this {@link JSONArray} instance
     * @since 2.0.3
     */
    public JSONArray fluentRemove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Chained set operation that replaces the element at the specified position.
     *
     * @param index index of the element to replace
     * @param element element to be stored at the specified position
     * @return this {@link JSONArray} instance
     * @since 2.0.3
     */
    public JSONArray fluentSet(int index, Object element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Chained remove operation that removes the first occurrence of the specified element.
     *
     * @param o element to be removed from this list, if present
     * @return this {@link JSONArray} instance
     * @since 2.0.3
     */
    public JSONArray fluentRemove(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Chained remove operation that removes from this list all of its elements that are contained in the specified collection.
     *
     * @param c collection containing elements to be removed from this list
     * @return this {@link JSONArray} instance
     * @since 2.0.3
     */
    public JSONArray fluentRemoveAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Chained add operation that appends all of the elements in the specified collection to the end of this list.
     *
     * @param c collection containing elements to be added to this list
     * @return this {@link JSONArray} instance
     * @since 2.0.3
     */
    public JSONArray fluentAddAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if this {@link JSONArray} is valid against the specified {@link JSONSchema}.
     *
     * @param schema the {@link JSONSchema} to validate against
     * @return true if this {@link JSONArray} is valid against the schema, false otherwise
     * @since 2.0.3
     */
    public boolean isValid(JSONSchema schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and returns a copy of this {@link JSONArray}.
     *
     * @return a clone of this instance
     */
    @Override
    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack multiple elements as {@link JSONArray}
     *
     * <pre>
     * JSONArray array = JSONArray.of(1, 2, "3", 4F, 5L, 6D, true);
     * </pre>
     *
     * @param items element set
     */
    public static JSONArray of(Object... items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack an element as {@link JSONArray}
     *
     * <pre>
     * JSONArray array = JSONArray.of("fastjson");
     * </pre>
     *
     * @param item target element
     */
    public static JSONArray of(Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an {@link JSONArray} containing the elements of the given Collection, in its iteration order.
     *
     * <pre>
     * JSONArray array = JSONArray.copyOf(List.of("fastjson"));
     * </pre>
     * @since 2.0.22
     */
    public static JSONArray copyOf(Collection collection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack two elements as {@link JSONArray}
     *
     * <pre>
     * JSONArray array = JSONArray.of("fastjson", 2);
     * </pre>
     *
     * @param first first element
     * @param second second element
     */
    public static JSONArray of(Object first, Object second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pack three elements as {@link JSONArray}
     *
     * <pre>
     * JSONArray array = JSONArray.of("fastjson", 2, true);
     * </pre>
     *
     * @param first first element
     * @param second second element
     * @param third third element
     */
    public static JSONArray of(Object first, Object second, Object third) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse JSON {@link String} into {@link JSONArray}
     *
     * @param text the JSON {@link String} to be parsed
     * @param features features to be enabled in parsing
     */
    public static JSONArray parseArray(String text, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse JSON {@link String} into {@link List}
     *
     * @param text the JSON {@link String} to be parsed
     * @param type specify the {@link Class} to be converted
     * @param features features to be enabled in parsing
     */
    public static <T> List<T> parseArray(String text, Class<T> type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse JSON {@link String} into {@link JSONArray}
     *
     * @param text the JSON {@link String} to be parsed
     * @param features features to be enabled in parsing
     * @since 2.0.13
     */
    public static JSONArray parse(String text, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse JSON {@link String} into {@link List}
     *
     * @param input the JSON {@link String} to be parsed
     * @param type specify the {@link Class} to be converted
     * @since 2.0.24
     */
    public static <T> List<T> parseArray(String input, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See {@link JSON#toJSON} for details
     */
    public static JSONArray from(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See {@link JSON#toJSON} for details
     */
    public static JSONArray from(Object obj, JSONWriter.Feature... writeFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
