package com.alibaba.fastjson2;

import com.alibaba.fastjson2.filter.*;
import com.alibaba.fastjson2.modules.ObjectReaderModule;
import com.alibaba.fastjson2.modules.ObjectWriterModule;
import com.alibaba.fastjson2.reader.*;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.MapMultiValueType;
import com.alibaba.fastjson2.util.MultiType;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONFactory.*;
import static com.alibaba.fastjson2.JSONReader.EOI;
import static com.alibaba.fastjson2.JSONReader.Feature.IgnoreCheckClose;
import static com.alibaba.fastjson2.JSONReader.Feature.UseNativeObject;

/**
 * This is the main entry point for using fastjson2 API.
 * It provides a set of static methods for JSON processing,
 * including parsing and serialization of various data types.
 *
 * <p>Example usage:
 * <pre>
 * // 1. Parse JSON string to Object
 * String jsonString = "{\"id\":1,\"name\":\"John\",\"age\":30}";
 * User user = JSON.parseObject(jsonString, User.class);
 *
 * // 2. Serialize Object to JSON string
 * User user = new User(1L, "John", 30, new Date(), Arrays.asList("reading", "swimming"));
 * String jsonString = JSON.toJSONString(user);
 *
 * // 3. Parse JSON string to JSONObject
 * JSONObject jsonObject = JSON.parseObject(jsonString);
 *
 * // 4. Parse JSON string to JSONArray
 * String jsonArrayString = "[{\"id\":1,\"name\":\"John\"},{\"id\":2,\"name\":\"Jane\"}]";
 * JSONArray jsonArray = JSON.parseArray(jsonArrayString);
 *
 * // 5. Parse JSON string to List
 * List&lt;User&gt; userList = JSON.parseArray(jsonArrayString, User.class);
 *
 * // 6. Parse JSON with features
 * User user = JSON.parseObject(jsonString, User.class, JSONReader.Feature.FieldBased);
 *
 * // 7. Serialize with features
 * String jsonString = JSON.toJSONString(user, JSONWriter.Feature.PrettyFormat);
 *
 * // 8. Parse from byte array
 * byte[] bytes = jsonString.getBytes(StandardCharsets.UTF_8);
 * User user = JSON.parseObject(bytes, User.class);
 *
 * // 9. Serialize to byte array
 * byte[] bytes = JSON.toJSONBytes(user);
 *
 * // 10. Validate JSON string
 * boolean valid = JSON.isValid(jsonString);
 * </pre>
 *
 * <p>For more advanced usage:
 * <pre>
 * // 1. Working with generic types
 * String jsonString = "{\"users\":[{\"id\":1,\"name\":\"John\"}]}";
 * TypeReference&lt;Map&lt;String, List&lt;User&gt;&gt;&gt; typeReference = new TypeReference&lt;Map&lt;String, List&lt;User&gt;&gt;&gt;() {};
 * Map&lt;String, List&lt;User&gt;&gt; map = JSON.parseObject(jsonString, typeReference);
 *
 * // 2. Working with filters
 * SimplePropertyPreFilter filter = new SimplePropertyPreFilter();
 * filter.getExcludes().add("id");
 * String jsonString = JSON.toJSONString(user, filter);
 *
 * // 3. Working with date format
 * String jsonString = JSON.toJSONString(user, "yyyy-MM-dd HH:mm:ss");
 *
 * // 4. Working with custom context
 * JSONReader.Context readerContext = JSONFactory.createReadContext();
 * readerContext.setDateFormat("yyyy-MM-dd");
 * User user = JSON.parseObject(jsonString, User.class, readerContext);
 *
 * // 5. Streaming parsing
 * try (InputStream inputStream = new FileInputStream("data.json")) {
 *     JSON.parseObject(inputStream, User.class, System.out::println);
 * }
 * </pre>
 *
 * @since 2.0.0
 */
public interface JSON {

    /**
     * fastjson2 version name
     */
    String VERSION = "2.0.61";

    /**
     * Parses the json string as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified text to be parsed
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     */
    static Object parse(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified text to be parsed
     * @param features the specified features is applied to parsing
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     */
    static Object parse(String text, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received {@link String} is {@code null} or empty or length is 0.
     *
     * @param text the specified text to be parsed
     * @param offset the starting index of string
     * @param length the specified length of string
     * @param features the specified features is applied to parsing
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     */
    static Object parse(String text, int offset, int length, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified text to be parsed
     * @param context the specified custom context
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     * @throws NullPointerException If received context is null
     */
    static Object parse(String text, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param features the specified features is applied to parsing
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     */
    static Object parse(byte[] bytes, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param context the specified custom context
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     * @since 2.0.51
     */
    static Object parse(byte[] bytes, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param context the specified custom context
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     * @since 2.0.51
     */
    static Object parse(byte[] bytes, int offset, int length, Charset charset, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json char array as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received char array is {@code null} or empty.
     *
     * @param chars the specified char array to be parsed
     * @param features the specified features is applied to parsing
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     */
    static Object parse(char[] chars, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json char array as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received char array is {@code null} or empty.
     *
     * @param chars the specified char array to be parsed
     * @param context the specified custom context
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     * @since 2.0.51
     */
    static Object parse(char[] chars, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received {@link InputStream} is {@code null} or empty.
     *
     * @param in the specified stream to be parsed
     * @param features the specified features is applied to parsing
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     * @throws NullPointerException If received context is null
     * @since 2.0.61
     */
    static Object parse(InputStream in, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received {@link InputStream} is {@code null} or empty.
     *
     * @param in the specified stream to be parsed
     * @param context the specified custom context
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     * @throws NullPointerException If received context is null
     * @since 2.0.47
     */
    static Object parse(InputStream in, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received {@link InputStream} is {@code null} or empty.
     *
     * @param in the specified stream to be parsed
     * @param charset the specified charset of the stream
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     * @throws NullPointerException If received context is null
     * @since 2.0.61
     */
    static Object parse(InputStream in, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link JSONArray} or {@link JSONObject}.
     * Returns {@code null} if received {@link InputStream} is {@code null} or empty.
     *
     * @param in the specified stream to be parsed
     * @param charset the specified charset of the stream
     * @param context the specified custom context
     * @return either {@link JSONArray} or {@link JSONObject} or null
     * @throws JSONException If a parsing error occurs
     * @throws NullPointerException If received context is null
     * @since 2.0.61
     */
    static Object parse(InputStream in, Charset charset, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a {@link JSONObject}. Returns {@code null}
     * if received {@link String} is {@code null} or empty or its content is null.
     *
     * @param text the specified string to be parsed
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a {@link JSONObject}. Returns {@code null}
     * if received {@link String} is {@code null} or empty or its content is null.
     *
     * @param text the specified string to be parsed
     * @param features the specified features is applied to parsing
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(String text, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a {@link JSONObject}. Returns {@code null} if received
     * {@link String} is {@code null} or empty or length is 0 or its content is null.
     *
     * @param text the specified text to be parsed
     * @param offset the starting index of string
     * @param length the specified length of string
     * @param features the specified features is applied to parsing
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(String text, int offset, int length, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a {@link JSONObject}. Returns {@code null} if received
     * {@link String} is {@code null} or empty or length is 0 or its content is null.
     *
     * @param text the specified text to be parsed
     * @param offset the starting index of string
     * @param length the specified length of string
     * @param context the specified custom context
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @throws NullPointerException If received context is null
     * @since 2.0.30
     */
    static JSONObject parseObject(String text, int offset, int length, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a {@link JSONObject}. Returns {@code null} if
     * received {@link String} is {@code null} or empty or its content is null.
     *
     * @param text the specified string to be parsed
     * @param context the specified custom context
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @throws NullPointerException If received context is null
     */
    static JSONObject parseObject(String text, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json reader as a {@link JSONObject}. Returns {@code null}
     * if received {@link Reader} is {@code null} or its content is null.
     *
     * @param input the specified reader to be parsed
     * @param features the specified features is applied to parsing
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(Reader input, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link JSONObject}. Returns {@code null} if
     * received {@link InputStream} is {@code null} or closed or its content is null.
     *
     * @param input the specified stream to be parsed
     * @param features the specified features is applied to parsing
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(InputStream input, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a {@link JSONObject}. Returns {@code null}
     * if received byte array is {@code null} or empty or its content is null.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json char array as a {@link JSONObject}. Returns {@code null}
     * if received char array is {@code null} or empty or its content is null.
     *
     * @param chars the specified char array to be parsed
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(char[] chars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link JSONObject}. Returns {@code null}
     * if received {@link InputStream} is {@code null} or its content is null.
     *
     * @param in the specified stream to be parsed
     * @param charset the specified charset of the stream
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(InputStream in, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link JSONObject}. Returns {@code null} if
     * received {@link InputStream} is {@code null} or closed or its content is null.
     *
     * @param input the specified stream to be parsed
     * @param charset the specified charset of the stream
     * @param context the specified custom context
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     *
     * @since 2.0.47
     */
    static JSONObject parseObject(InputStream input, Charset charset, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream of the url as a {@link JSONObject}.
     * Returns {@code null} if received {@link URL} is {@code null}.
     *
     * @param url the specified url to be parsed
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If an I/O error or parsing error occurs
     * @see URL#openStream()
     * @see JSON#parseObject(InputStream, Charset)
     */
    static JSONObject parseObject(URL url) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a {@link JSONObject}. Returns {@code null}
     * if received byte array is {@code null} or empty or its content is null.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param features the specified features is applied to parsing
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(byte[] bytes, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a {@link JSONObject}. Returns {@code null} if
     * received byte array is {@code null} or empty or length is 0 or its content is null.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param features the specified features is applied to parsing
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(byte[] bytes, int offset, int length, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json chars array as a {@link JSONObject}. Returns {@code null} if
     * received chars array is {@code null} or empty or length is 0 or its content is null.
     *
     * @param chars the specified chars array to be parsed
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param features the specified features is applied to parsing
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONObject parseObject(char[] chars, int offset, int length, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a {@link JSONObject}. Returns {@code null} if
     * received byte array is {@code null} or empty or length is 0 or its content is null.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param charset the specified charset of the stream
     * @param features the specified features is applied to parsing
     * @return {@link JSONObject} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @see JSON#parseObject(byte[], int, int, JSONReader.Feature...)
     */
    static JSONObject parseObject(byte[] bytes, int offset, int length, Charset charset, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param clazz the specified class of {@link T}
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns {@code null}
     * if received {@link String} is {@code null} or empty or its content is null.
     *
     * @param text the specified string to be parsed
     * @param clazz the specified class of {@link T}
     * @param filter the specified filter is applied to parsing
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Class<T> clazz, Filter filter, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns {@code null}
     * if received {@link String} is {@code null} or empty or its content is null.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual type of {@link T}
     * @param format the specified date format
     * @param filters the specified filters is applied to parsing
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Type type, String format, Filter[] filters, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual type of {@link T}
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns {@code null}
     * if received {@link String} is {@code null} or empty or its content is null.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual type of {@link T}
     * @param context the specified custom context
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @since 2.0.52
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Type type, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual type of {@link T}
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @since 2.0.34
     */
    static <T extends Map<String, Object>> T parseObject(String text, MapMultiValueType<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param types the specified actual parameter types
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @see MultiType
     * @see JSON#parseObject(String, Type)
     */
    static <T> T parseObject(String text, Type... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param typeReference the specified actual type
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, TypeReference<T> typeReference, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param typeReference the specified actual type
     * @param filter the specified filter is applied to parsing
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, TypeReference<T> typeReference, Filter filter, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param clazz the specified class of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Class<T> clazz, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns {@code null}
     * if received {@link String} is {@code null} or empty or length is 0.
     *
     * @param text the specified string to be parsed
     * @param offset the starting index of string
     * @param length the specified length of string
     * @param clazz the specified class of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, int offset, int length, Class<T> clazz, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param clazz the specified class of {@link T}
     * @param context the specified custom context
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @throws NullPointerException If received context is null
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Class<T> clazz, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param clazz the specified class of {@link T}
     * @param format the specified date format
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Class<T> clazz, String format, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual type
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual type
     * @param filter the specified filter is applied to parsing
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Type type, Filter filter, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual type
     * @param format the specified date format
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(String text, Type type, String format, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json char array as {@link T}. Returns {@code null}
     * if received char array is {@code null} or empty or length is 0.
     *
     * @param chars the specified char array to be parsed
     * @param type the specified actual type
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @since 2.0.13
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(char[] chars, int offset, int length, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json char array as {@link T}. Returns
     * {@code null} if received char array is {@code null} or empty.
     *
     * @param chars the specified char array to be parsed
     * @param clazz the specified class of {@link T}
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(char[] chars, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns {@code null}
     * if received byte array is {@code null} or empty or length is 0.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param type the specified actual type
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @since 2.0.13
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, int offset, int length, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param type the specified actual type of {@link T}
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param clazz the specified class of {@link T}
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param clazz the specified class of {@link T}
     * @param filter the specified filter is applied to parsing
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, Class<T> clazz, Filter filter, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param clazz the specified class of {@link T}
     * @param context the specified custom context
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @throws NullPointerException If received context is null
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, Class<T> clazz, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param type the specified actual type
     * @param format the specified date format
     * @param filters the specified filters is applied to parsing
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static <T> T parseObject(byte[] bytes, Type type, String format, Filter[] filters, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param type the specified actual type
     * @param context the specified custom context
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     * @throws NullPointerException If received context is null
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, Type type, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param clazz the specified class of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, Class<T> clazz, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param type the specified actual type of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param chars the specified chars
     * @param objectClass the specified actual type of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(char[] chars, Class<T> objectClass, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param chars the specified chars
     * @param type the specified actual type of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(char[] chars, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param type the specified actual type of {@link T}
     * @param filter the specified filter is applied to parsing
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, Type type, Filter filter, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param type the specified actual type of {@link T}
     * @param format the specified date format
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, Type type, String format, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte buffer as a {@link T}. Returns
     * {@code null} if received {@link ByteBuffer} is {@code null}.
     *
     * @param buffer the specified buffer to be parsed
     * @param objectClass the specified class of {@link T}
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(ByteBuffer buffer, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json reader as a {@link T}. Returns {@code null}
     * if received {@link Reader} is {@code null} or its content is null.
     *
     * @param input the specified reader to be parsed
     * @param type the specified actual type of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(Reader input, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link T}. Returns {@code null}
     * if received {@link InputStream} is {@code null} or its content is null.
     *
     * @param input the specified stream to be parsed
     * @param type the specified actual type of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(InputStream input, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link T}. Returns {@code null}
     * if received {@link InputStream} is {@code null} or its content is null.
     *
     * @param input the specified stream to be parsed
     * @param type the specified actual type of {@link T}
     * @param context the specified custom context
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(InputStream input, Charset charset, Type type, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link T}. Returns {@code null}
     * if received {@link InputStream} is {@code null} or its content is null.
     *
     * @param input the specified stream to be parsed
     * @param type the specified actual type of {@link T}
     * @param context the specified custom context
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(InputStream input, Charset charset, Class<T> type, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream of the url as {@link T}.
     * Returns {@code null} if received {@link URL} is {@code null}.
     *
     * @param url the specified url to be parsed
     * @param type the specified actual type of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If an I/O error or parsing error occurs
     * @see URL#openStream()
     * @see JSON#parseObject(InputStream, Type, JSONReader.Feature...)
     * @since 2.0.4
     */
    static <T> T parseObject(URL url, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream of the url as {@link T}.
     * Returns {@code null} if received {@link URL} is {@code null}.
     *
     * @param url the specified url to be parsed
     * @param objectClass the specified class of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If an I/O error or parsing error occurs
     * @see URL#openStream()
     * @see JSON#parseObject(InputStream, Type, JSONReader.Feature...)
     * @since 2.0.9
     */
    static <T> T parseObject(URL url, Class<T> objectClass, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream of the url as a {@link JSONObject} and call the function
     * to convert it to {@link T}. Returns {@code null} if received {@link URL} is {@code null}.
     *
     * @param url the specified url to be parsed
     * @param function the specified converter
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If an I/O error or parsing error occurs
     * @see URL#openStream()
     * @see JSON#parseObject(InputStream, JSONReader.Feature...)
     * @since 2.0.4
     */
    static <T> T parseObject(URL url, Function<JSONObject, T> function, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link T}. Returns {@code null}
     * if received {@link InputStream} is {@code null} or its content is null.
     *
     * @param input the specified stream to be parsed
     * @param type the specified actual type of {@link T}
     * @param format the specified date format
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(InputStream input, Type type, String format, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link T}. Returns {@code null}
     * if received {@link InputStream} is {@code null} or its content is null.
     *
     * @param input the specified stream to be parsed
     * @param charset the specified charset of the stream
     * @param type the specified actual type of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(InputStream input, Charset charset, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns {@code null}
     * if received byte array is {@code null} or empty or length is 0.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param charset the specified charset of the stream
     * @param type the specified actual type of {@link T}
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, int offset, int length, Charset charset, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns {@code null}
     * if received byte array is {@code null} or empty or length is 0.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param charset the specified charset of the stream
     * @param type the specified actual type of {@link T}
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, int offset, int length, Charset charset, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as {@link T}. Returns {@code null}
     * if received byte array is {@code null} or empty or length is 0.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param charset the specified charset of the stream
     * @param type the specified actual class of {@link T}
     * @return {@link T} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> T parseObject(byte[] bytes, int offset, int length, Charset charset, Class<T> type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream through the specified delimiter as
     * {@link T} objects and call the specified consumer to consume it
     *
     * @param input the specified stream to be parsed
     * @param type the specified actual class of {@link T}
     * @param consumer the specified consumer is called multiple times
     * @param features the specified features is applied to parsing
     * @throws JSONException If an I/O error or parsing error occurs
     * @throws NullPointerException If the specified stream is null
     * @since 2.0.2
     */
    static <T> void parseObject(InputStream input, Type type, Consumer<T> consumer, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream through the specified delimiter as
     * {@link T} objects and call the specified consumer to consume it
     *
     * @param input the specified stream to be parsed
     * @param charset the specified charset of the stream
     * @param type the specified actual class of {@link T}
     * @param delimiter the specified delimiter for the stream
     * @param consumer the specified consumer is called multiple times
     * @param features the specified features is applied to parsing
     * @throws JSONException If an I/O error or parsing error occurs
     * @throws NullPointerException If the specified stream is null
     * @since 2.0.2
     */
    @SuppressWarnings("unchecked")
    static <T> void parseObject(InputStream input, Charset charset, char delimiter, Type type, Consumer<T> consumer, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json reader through the specified delimiter as
     * {@link T} objects and call the specified consumer to consume it
     *
     * @param input the specified reader to be parsed
     * @param type the specified actual class of {@link T}
     * @param delimiter the specified delimiter for the stream
     * @param consumer the specified consumer is called multiple times
     * @throws JSONException If an I/O error or parsing error occurs
     * @throws NullPointerException If the specified reader is null
     * @since 2.0.2
     */
    @SuppressWarnings("unchecked")
    static <T> void parseObject(Reader input, char delimiter, Type type, Consumer<T> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a {@link JSONArray}. Returns {@code null} if
     * received {@link String} is {@code null} or empty or its content is null.
     *
     * @param text the specified string to be parsed
     * @return {@link JSONArray} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONArray parseArray(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a {@link JSONArray}. Returns {@code null}
     * if received byte array is {@code null} or empty or its content is null.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @return {@link JSONArray} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONArray parseArray(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a {@link JSONArray}. Returns {@code null}
     * if received byte array is {@code null} or empty or length is 0 or its content is null.
     *
     * @param bytes the specified byte array to be parsed
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param charset the specified charset of the stream
     * @throws JSONException If a parsing error occurs
     * @since 2.0.13
     */
    static JSONArray parseArray(byte[] bytes, int offset, int length, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json char array as a {@link JSONArray}. Returns {@code null}
     * if received byte array is {@code null} or empty or its content is null.
     *
     * @param chars the specified char array to be parsed
     * @return {@link JSONArray} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONArray parseArray(char[] chars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a {@link JSONArray}. Returns {@code null}
     * if received {@link String} is {@code null} or empty or its content is null.
     *
     * @param text the specified string to be parsed
     * @param features the specified features is applied to parsing
     * @return {@link JSONArray} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static JSONArray parseArray(String text, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream of the url as a {@link JSONArray}.
     * Returns {@code null} if received {@link URL} is {@code null}.
     *
     * @param url the specified url to be parsed
     * @param features the specified features is applied to parsing
     * @return {@link JSONArray} or {@code null}
     * @throws JSONException If an I/O error or parsing error occurs
     * @see URL#openStream()
     * @see JSON#parseArray(InputStream, JSONReader.Feature...)
     */
    static JSONArray parseArray(URL url, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json reader as a {@link JSONArray}. Returns {@code null}
     * if received {@link Reader} is {@code null} or its content is null.
     *
     * @param input the specified reader to be parsed
     * @param features the specified features is applied to parsing
     * @return {@link JSONArray} or {@code null}
     * @throws JSONException If an I/O error or parsing error occurs
     */
    static JSONArray parseArray(Reader input, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link JSONArray}. Returns {@code null}
     * if received {@link InputStream} is {@code null} or its content is null.
     *
     * @param in the specified stream to be parsed
     * @param features the specified features is applied to parsing
     * @return {@link JSONArray} or {@code null}
     * @throws JSONException If an I/O error or parsing error occurs
     */
    static JSONArray parseArray(InputStream in, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json stream as a {@link JSONArray}. Returns {@code null}
     * if received {@link InputStream} is {@code null} or its content is null.
     *
     * @param in the specified stream to be parsed
     * @param charset the specified charset of the stream
     * @param context the specified custom context
     * @return {@link JSONArray} or {@code null}
     * @throws JSONException If an I/O error or parsing error occurs
     */
    static JSONArray parseArray(InputStream in, Charset charset, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a list of {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual type of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> List<T> parseArray(String text, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a list of {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual type of {@link T}
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> List<T> parseArray(String text, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a list of {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual class of {@link T}
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> List<T> parseArray(String text, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a list of {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param types the specified actual parameter type
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> List<T> parseArray(String text, Type... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a list of {@link T}. Returns
     * {@code null} if received {@link String} is {@code null} or empty.
     *
     * @param text the specified string to be parsed
     * @param type the specified actual class of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> List<T> parseArray(String text, Class<T> type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json char array as a list of {@link T}. Returns
     * {@code null} if received char array is {@code null} or empty.
     *
     * @param chars the specified char array to be parsed
     * @param type the specified actual class of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> List<T> parseArray(char[] chars, Class<T> type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json string as a list of {@link T}. Returns {@code null}
     * if received {@link String} is {@code null} or empty or its content is null.
     *
     * @param text the specified string to be parsed
     * @param types the specified actual parameter type
     * @param features the specified features is applied to parsing
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    static <T> List<T> parseArray(String text, Type[] types, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json reader as a list of {@link T}. Returns
     * {@code null} if received {@link Reader} is {@code null} or empty.
     *
     * @param input the specified reader to be parsed
     * @param type the specified actual type of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> List<T> parseArray(Reader input, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a list of {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param type the specified actual type of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> List<T> parseArray(byte[] bytes, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a list of {@link T}. Returns
     * {@code null} if received byte array is {@code null} or empty.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param type the specified actual class of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> List<T> parseArray(byte[] bytes, Class<T> type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses the json byte array as a list of {@link T}. Returns {@code null}
     * if received byte array is {@code null} or empty or the specified length is 0.
     *
     * @param bytes the specified UTF8 text to be parsed
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param charset the specified charset of the stream
     * @param type the specified actual class of {@link T}
     * @param features the specified features is applied to parsing
     * @return {@link List} or {@code null}
     * @throws JSONException If a parsing error occurs
     */
    @SuppressWarnings("unchecked")
    static <T> List<T> parseArray(byte[] bytes, int offset, int length, Charset charset, Class<T> type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json string
     *
     * @param object the specified object will be serialized
     * @return {@link String} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static String toJSONString(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json string
     *
     * @param object the specified object will be serialized
     * @param context the specified custom context
     * @return {@link String} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static String toJSONString(Object object, JSONWriter.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json string
     *
     * @param object the specified object will be serialized
     * @param features the specified features is applied to serialization
     * @return {@link String} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static String toJSONString(Object object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json string
     *
     * @param object the specified object will be serialized
     * @param filter the specified filter is applied to serialization
     * @param features the specified features is applied to serialization
     * @return {@link String} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static String toJSONString(Object object, Filter filter, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json string
     *
     * @param object the specified object will be serialized
     * @param filters the specified filters is applied to serialization
     * @param features the specified features is applied to serialization
     * @return {@link String} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static String toJSONString(Object object, Filter[] filters, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json string
     *
     * @param object the specified object will be serialized
     * @param format the specified date format
     * @param features the specified features is applied to serialization
     * @return {@link String} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static String toJSONString(Object object, String format, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json string
     *
     * @param object the specified object will be serialized
     * @param format the specified date format
     * @param filters the specified filters is applied to serialization
     * @param features the specified features is applied to serialization
     * @return {@link String} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static String toJSONString(Object object, String format, Filter[] filters, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array
     *
     * @param object the specified object will be serialized
     * @return {@code byte[]} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static byte[] toJSONBytes(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array
     *
     * @param object the specified object will be serialized
     * @param charset the specified charset of the bytes
     * @return {@code byte[]} that is not null
     * @throws JSONException If a serialization error occurs
     * @since 2.0.47
     */
    static byte[] toJSONBytes(Object object, Charset charset, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array
     *
     * @param object the specified object will be serialized
     * @param charset the specified charset of the bytes
     * @param context the specified custom context
     * @return {@code byte[]} that is not null
     * @throws JSONException If a serialization error occurs
     * @since 2.0.47
     */
    static byte[] toJSONBytes(Object object, Charset charset, JSONWriter.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array
     *
     * @param object the specified object will be serialized
     * @param format the specified date format
     * @param features the specified features is applied to serialization
     * @return {@code byte[]} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static byte[] toJSONBytes(Object object, String format, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array
     *
     * @param object the specified object will be serialized
     * @param filters the specified filters is applied to serialization
     * @return {@code byte[]} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static byte[] toJSONBytes(Object object, Filter... filters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array
     *
     * @param object the specified object will be serialized
     * @param features the specified features is applied to serialization
     * @return {@code byte[]} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static byte[] toJSONBytes(Object object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array
     *
     * @param object the specified object will be serialized
     * @param filters the specified filters is applied to serialization
     * @param features the specified features is applied to serialization
     * @return {@code byte[]} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static byte[] toJSONBytes(Object object, Filter[] filters, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array
     *
     * @param object the specified object will be serialized
     * @param format the specified date format
     * @param filters the specified filters is applied to serialization
     * @param features the specified features is applied to serialization
     * @return {@code byte[]} that is not null
     * @throws JSONException If a serialization error occurs
     */
    static byte[] toJSONBytes(Object object, String format, Filter[] filters, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array and write it to {@link OutputStream}
     *
     * @param out the specified output stream to be written
     * @param object the specified object will be serialized
     * @return the length of byte stream
     * @throws JSONException If an I/O error or serialization error occurs
     */
    static int writeTo(OutputStream out, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array and write it to {@link OutputStream}
     *
     * @param out the specified output stream to be written
     * @param object the specified object will be serialized
     * @param context the specified custom context
     * @return the length of byte stream
     * @throws JSONException If an I/O error or serialization error occurs
     * @since 2.0.51
     */
    static int writeTo(OutputStream out, Object object, JSONWriter.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array and write it to {@link OutputStream}
     *
     * @param out the specified output stream to be written
     * @param object the specified object will be serialized
     * @param features the specified features is applied to serialization
     * @return the length of byte stream
     * @throws JSONException If an I/O error or serialization error occurs
     * @since 2.0.2
     */
    static int writeTo(OutputStream out, Object object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array and write it to {@link OutputStream}
     *
     * @param out the specified output stream to be written
     * @param object the specified object will be serialized
     * @param filters the specified filters is applied to serialization
     * @param features the specified features is applied to serialization
     * @return the length of byte stream
     * @throws JSONException If an I/O error or serialization error occurs
     * @since 2.0.2
     */
    static int writeTo(OutputStream out, Object object, Filter[] filters, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Serializes the specified object to the json byte array and write it to {@link OutputStream}
     *
     * @param out the specified output stream to be written
     * @param object the specified object will be serialized
     * @param format the specified date format
     * @param filters the specified filters is applied to serialization
     * @param features the specified features is applied to serialization
     * @return the length of byte stream
     * @throws JSONException If an I/O error or serialization error occurs
     * @since 2.0.2
     */
    static int writeTo(OutputStream out, Object object, String format, Filter[] filters, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify that the json string is legal json text
     *
     * @param text the specified string will be validated
     * @return {@code true} or {@code false}
     * @since 2.0.2
     */
    static boolean isValid(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify that the json string is legal json text
     *
     * @param text the specified string will be validated
     * @param features the specified features is applied to parsing
     * @return {@code true} or {@code false}
     * @since 2.0.2
     */
    static boolean isValid(String text, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify that the json char array is legal json text
     *
     * @param chars the specified array will be validated
     * @return {@code true} or {@code false}
     * @since 2.0.2
     */
    static boolean isValid(char[] chars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify that the json string is a legal JsonObject
     *
     * @param text the specified string will be validated
     * @return {@code true} or {@code false}
     * @since 2.0.2
     */
    static boolean isValidObject(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify that the json byte array is a legal JsonObject
     *
     * @param bytes the specified array will be validated
     * @return {@code true} or {@code false}
     * @since 2.0.2
     */
    static boolean isValidObject(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify the {@link String} is JSON Array
     *
     * @param text the {@link String} to validate
     * @return {@code true} or {@code false}
     * @since 2.0.2
     */
    static boolean isValidArray(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify that the json byte array is legal json text
     *
     * @param bytes the specified array will be validated
     * @return {@code true} or {@code false}
     * @since 2.0.2
     */
    static boolean isValid(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify that the json byte array is legal json text
     *
     * @param bytes the specified array will be validated
     * @param charset the specified charset of the bytes
     * @return {@code true} or {@code false}
     * @since 2.0.2
     */
    static boolean isValid(byte[] bytes, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify that the json byte array is a legal JsonArray
     *
     * @param bytes the specified array will be validated
     * @return {@code true} or {@code false}
     */
    static boolean isValidArray(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify that the json byte array is legal json text
     *
     * @param bytes the specified array will be validated
     * @param offset the starting index of array
     * @param length the specified length of array
     * @param charset the specified charset of the bytes
     * @return {@code true} or {@code false}
     */
    static boolean isValid(byte[] bytes, int offset, int length, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts the specified object to a {@link JSONArray} or
     * {@link JSONObject}. Returns {@code null} if received object is {@code null}
     *
     * @param object the specified object to be converted
     * @return {@link JSONArray} or {@link JSONObject} or {@code null}
     */
    static Object toJSON(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts the specified object to a {@link JSONArray} or
     * {@link JSONObject}. Returns {@code null} if received object is {@code null}
     *
     * @param object the specified object to be converted
     * @param features the specified features is applied to serialization
     * @return {@link JSONArray} or {@link JSONObject} or {@code null}
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    static Object toJSON(Object object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts the specified object to an object of the specified goal type
     *
     * @param <T> the target type
     * @param clazz the specified goal class
     * @param object the specified object to be converted
     * @return the converted object of type T, or null if the input object is null
     * @since 2.0.4
     */
    static <T> T to(Class<T> clazz, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts the specified object to an object of the specified goal type
     *
     * @param <T> the target type
     * @param object the specified object to be converted
     * @param clazz the specified goal class
     * @return the converted object of type T, or null if the input object is null
     * @deprecated since 2.0.4, please use {@link #to(Class, Object)}
     */
    static <T> T toJavaObject(Object object, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Mixes in the properties of the mixinSource class into the target class
     *
     * @param target the target class to mix into
     * @param mixinSource the source class to mix from
     * @since 2.0.2
     */
    static void mixIn(Class<?> target, Class<?> mixinSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register an {@link ObjectReader} for {@link Type} in default {@link com.alibaba.fastjson2.reader.ObjectReaderProvider}
     *
     * @param type the type to register an ObjectReader for
     * @param objectReader the ObjectReader to register
     * @return the previously registered ObjectReader, or null if there was none
     * @see JSONFactory#getDefaultObjectReaderProvider()
     * @see com.alibaba.fastjson2.reader.ObjectReaderProvider#register(Type, ObjectReader)
     * @since 2.0.2
     */
    static ObjectReader<?> register(Type type, ObjectReader<?> objectReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register an {@link ObjectReader} for {@link Type} in default {@link com.alibaba.fastjson2.reader.ObjectReaderProvider}
     *
     * @param type the type to register an ObjectReader for
     * @param objectReader the ObjectReader to register
     * @param fieldBased whether to use field-based reading
     * @return the previously registered ObjectReader, or null if there was none
     * @see JSONFactory#getDefaultObjectReaderProvider()
     * @see com.alibaba.fastjson2.reader.ObjectReaderProvider#register(Type, ObjectReader)
     * @since 2.0.38
     */
    static ObjectReader<?> register(Type type, ObjectReader<?> objectReader, boolean fieldBased) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register if absent an {@link ObjectReader} for {@link Type} in default {@link com.alibaba.fastjson2.reader.ObjectReaderProvider}
     *
     * @param type the type to register an ObjectReader for
     * @param objectReader the ObjectReader to register
     * @return the previously registered ObjectReader, or null if there was none
     * @see JSONFactory#getDefaultObjectReaderProvider()
     * @see com.alibaba.fastjson2.reader.ObjectReaderProvider#registerIfAbsent(Type, ObjectReader)
     * @since 2.0.6
     */
    static ObjectReader<?> registerIfAbsent(Type type, ObjectReader<?> objectReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register if absent an {@link ObjectReader} for {@link Type} in default {@link com.alibaba.fastjson2.reader.ObjectReaderProvider}
     *
     * @param type the type to register an ObjectReader for
     * @param objectReader the ObjectReader to register
     * @param fieldBased whether to use field-based reading
     * @return the previously registered ObjectReader, or null if there was none
     * @see JSONFactory#getDefaultObjectReaderProvider()
     * @see com.alibaba.fastjson2.reader.ObjectReaderProvider#registerIfAbsent(Type, ObjectReader)
     * @since 2.0.38
     */
    static ObjectReader<?> registerIfAbsent(Type type, ObjectReader<?> objectReader, boolean fieldBased) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register an {@link ObjectReaderModule} in default {@link com.alibaba.fastjson2.reader.ObjectReaderProvider}
     *
     * @param objectReaderModule the ObjectReaderModule to register
     * @return true if the module was registered successfully, false otherwise
     * @see JSONFactory#getDefaultObjectReaderProvider()
     * @see com.alibaba.fastjson2.reader.ObjectReaderProvider#register(ObjectReaderModule)
     * @since 2.0.2
     */
    static boolean register(ObjectReaderModule objectReaderModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register a see-also sub type
     *
     * @param subTypeClass the sub type class to register
     * @since 2.0.2
     */
    static void registerSeeAlsoSubType(Class subTypeClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register a see-also sub type with a specific class name
     *
     * @param subTypeClass the sub type class to register
     * @param subTypeClassName the class name for the sub type
     * @since 2.0.2
     */
    static void registerSeeAlsoSubType(Class subTypeClass, String subTypeClassName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register an {@link ObjectWriterModule} in default {@link  com.alibaba.fastjson2.writer.ObjectWriterProvider}
     *
     * @param objectWriterModule the ObjectWriterModule to register
     * @return true if the module was registered successfully, false otherwise
     * @see JSONFactory#getDefaultObjectWriterProvider()
     * @see com.alibaba.fastjson2.writer.ObjectWriterProvider#register(ObjectWriterModule)
     * @since 2.0.2
     */
    static boolean register(ObjectWriterModule objectWriterModule) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register an {@link ObjectWriter} for {@link Type} in default {@link  com.alibaba.fastjson2.writer.ObjectWriterProvider}
     *
     * @param type the type to register an ObjectWriter for
     * @param objectWriter the ObjectWriter to register
     * @return the previously registered ObjectWriter, or null if there was none
     * @see JSONFactory#getDefaultObjectWriterProvider()
     * @see com.alibaba.fastjson2.writer.ObjectWriterProvider#register(Type, ObjectWriter)
     * @since 2.0.2
     */
    static ObjectWriter<?> register(Type type, ObjectWriter<?> objectWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register an {@link ObjectWriter} for {@link Type} in default {@link  com.alibaba.fastjson2.writer.ObjectWriterProvider}
     *
     * @param type the type to register an ObjectWriter for
     * @param objectWriter the ObjectWriter to register
     * @param fieldBased whether to use field-based writing
     * @return the previously registered ObjectWriter, or null if there was none
     * @see JSONFactory#getDefaultObjectWriterProvider()
     * @see com.alibaba.fastjson2.writer.ObjectWriterProvider#register(Type, ObjectWriter)
     * @since 2.0.38
     */
    static ObjectWriter<?> register(Type type, ObjectWriter<?> objectWriter, boolean fieldBased) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register if absent an {@link ObjectWriter} for {@link Type} in default {@link  com.alibaba.fastjson2.writer.ObjectWriterProvider}
     *
     * @param type the type to register an ObjectWriter for
     * @param objectWriter the ObjectWriter to register
     * @return the previously registered ObjectWriter, or null if there was none
     * @see JSONFactory#getDefaultObjectWriterProvider()
     * @see com.alibaba.fastjson2.writer.ObjectWriterProvider#registerIfAbsent(Type, ObjectWriter)
     * @since 2.0.6
     */
    static ObjectWriter<?> registerIfAbsent(Type type, ObjectWriter<?> objectWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register if absent an {@link ObjectWriter} for {@link Type} in default {@link  com.alibaba.fastjson2.writer.ObjectWriterProvider}
     *
     * @param type the type to register an ObjectWriter for
     * @param objectWriter the ObjectWriter to register
     * @param fieldBased whether to use field-based writing
     * @return the previously registered ObjectWriter, or null if there was none
     * @see JSONFactory#getDefaultObjectWriterProvider()
     * @see com.alibaba.fastjson2.writer.ObjectWriterProvider#registerIfAbsent(Type, ObjectWriter)
     * @since 2.0.6
     */
    static ObjectWriter<?> registerIfAbsent(Type type, ObjectWriter<?> objectWriter, boolean fieldBased) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register ObjectWriterFilter
     *
     * @param type the class type to register filter for
     * @param filter the filter to apply to the specified type
     * @since 2.0.19
     */
    static void register(Class type, Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable the specified features in default reader
     *
     * @param features the specified features to be used
     * @since 2.0.6
     */
    static void config(JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable or disable the specified features in default reader
     *
     * @param feature the specified feature to be used
     * @param state enable this feature if and only if {@code state} is {@code true}, disable otherwise
     * @since 2.0.6
     */
    static void config(JSONReader.Feature feature, boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the default reader enables the specified feature
     *
     * @param feature the specified feature
     * @since 2.0.6
     */
    static boolean isEnabled(JSONReader.Feature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Config default reader dateFormat
     *
     * @param dateFormat the date format to use for reading
     * @since 2.0.30
     */
    static void configReaderDateFormat(String dateFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Config default writer dateFormat
     *
     * @param dateFormat the date format to use for writing
     * @since 2.0.30
     */
    static void configWriterDateFormat(String dateFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Config default reader zoneId
     *
     * @param zoneId the zone ID to use for reading
     * @since 2.0.36
     */
    static void configReaderZoneId(ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Config default writer zoneId
     *
     * @param zoneId the zone ID to use for writing
     * @since 2.0.36
     */
    static void configWriterZoneId(ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable the specified features in default writer
     *
     * @param features the specified features to be used
     * @since 2.0.6
     */
    static void config(JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enable or disable the specified features in default writer
     *
     * @param feature the specified feature to be used
     * @param state enable this feature if and only if {@code state} is {@code true}, disable otherwise
     * @since 2.0.6
     */
    static void config(JSONWriter.Feature feature, boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the default writer enables the specified feature
     *
     * @param feature the specified feature
     * @since 2.0.6
     */
    static boolean isEnabled(JSONWriter.Feature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds a new {@link T} using the properties of the specified object
     *
     * @param <T> the type of the object to copy
     * @param object the specified object will be copied
     * @param features the specified features is applied to serialization
     * @return a new instance of T with the same properties as the input object, or null if the input is null
     * @since 2.0.12
     */
    static <T> T copy(T object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds a new instance of targetClass using the properties of the specified object
     *
     * @param <T> the target type
     * @param object the specified object will be copied
     * @param targetClass the specified target class
     * @param features the specified features is applied to serialization
     * @return a new instance of targetClass with properties copied from the input object, or null if the input is null
     * @since 2.0.16
     */
    static <T> T copyTo(Object object, Class<T> targetClass, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Configure the Enum classes as a JavaBean
     *
     * @param enumClasses the enum classes to configure as JavaBeans
     * @since 2.0.55
     */
    @SuppressWarnings("rawtypes")
    @SafeVarargs
    static void configEnumAsJavaBean(Class<? extends Enum>... enumClasses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
