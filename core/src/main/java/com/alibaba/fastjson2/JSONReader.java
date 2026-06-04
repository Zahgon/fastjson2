package com.alibaba.fastjson2;

import com.alibaba.fastjson2.filter.ContextAutoTypeBeforeHandler;
import com.alibaba.fastjson2.filter.ExtraProcessor;
import com.alibaba.fastjson2.filter.Filter;
import com.alibaba.fastjson2.reader.*;
import com.alibaba.fastjson2.util.*;
import java.io.*;
import java.lang.invoke.*;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import static com.alibaba.fastjson2.JSONFactory.*;
import static com.alibaba.fastjson2.JSONReader.BigIntegerCreator.BIG_INTEGER_CREATOR;
import static com.alibaba.fastjson2.util.JDKUtils.*;
import static com.alibaba.fastjson2.util.TypeUtils.*;

/**
 * JSONReader is the core class for reading and parsing JSON data in FASTJSON2.
 * It provides methods to read various data types from JSON including primitives,
 * objects, arrays, dates, and custom types.
 *
 * <p>JSONReader supports multiple input sources including strings, byte arrays,
 * streams, and readers. It also supports different character encodings such as
 * UTF-8, UTF-16, and ASCII.</p>
 *
 * <p>Example usage:
 * <pre>
 * String json = "{\"name\":\"John\", \"age\":30}";
 * try (JSONReader reader = JSONReader.of(json)) {
 *     JSONObject obj = reader.readObject();
 *     String name = (String) obj.get("name");
 *     Integer age = (Integer) obj.get("age");
 * }
 * </pre>
 *
 * @since 2.0.0
 */
public abstract class JSONReader implements Closeable {

    static final int MAX_EXP = 2047;

    static final byte JSON_TYPE_INT = 1, JSON_TYPE_DEC = 2, JSON_TYPE_STRING = 3, JSON_TYPE_BOOL = 4, JSON_TYPE_NULL = 5, JSON_TYPE_OBJECT = 6, JSON_TYPE_ARRAY = 7, JSON_TYPE_BIG_DEC = 8, JSON_TYPE_INT8 = 9, JSON_TYPE_INT16 = 10, JSON_TYPE_INT64 = 11, JSON_TYPE_FLOAT = 12, JSON_TYPE_DOUBLE = 13, JSON_TYPE_NaN = 14;

    static final char EOI = 0x1A;

    static final long SPACE = 1L | (1L << ' ') | (1L << '\n') | (1L << '\r') | (1L << '\f') | (1L << '\t') | (1L << '\b');

    static final boolean[] INT_VALUE_END = new boolean[256];

    static {
        Arrays.fill(INT_VALUE_END, true);
        char[] chars = { '.', 'e', 'E', 't', 'f', 'n', '{', '[', '0', '1', '2', '2', '3', '4', '5', '6', '7', '8', '9' };
        for (char ch : chars) {
            INT_VALUE_END[ch] = false;
        }
    }

    static final byte[] CHAR1_ESCAPED;

    static {
        byte[] char1_escaped = new byte[128];
        Arrays.fill(char1_escaped, (byte) -1);
        byte[] mapping = new byte[] { '0', '\0', '1', '\1', '2', '\2', '3', '\3', '4', '\4', '5', '\5', '6', '\6', '7', '\7', 'b', '\b', 't', '\t', 'n', '\n', 'v', '\u000b', 'f', '\f', 'F', '\f', 'r', '\r', '"', '"', '\'', '\'', '/', '/', '.', '.', '\\', '\\', '#', '#', '&', '&', '[', '[', ']', ']', '@', '@', '(', '(', ')', ')', '_', '_', ',', ',', '~', '~', ' ', ' ' };
        for (int i = 0; i < mapping.length; i += 2) {
            char1_escaped[mapping[i]] = mapping[i + 1];
        }
        CHAR1_ESCAPED = char1_escaped;
    }

    protected static int newCapacity(int minCapacity, int oldCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final Context context;

    public final boolean jsonb;

    public final boolean utf8;

    List<ResolveTask> resolveTasks;

    protected int offset;

    protected char ch;

    protected boolean comma;

    protected int nameBegin;

    protected boolean nameEscape;

    protected boolean valueEscape;

    protected boolean wasNull;

    protected boolean boolValue;

    protected boolean negative;

    protected byte valueType;

    protected short exponent;

    protected short scale;

    protected int mag0;

    protected int mag1;

    protected int mag2;

    protected int mag3;

    protected int level;

    protected String stringValue;

    // Map | List
    protected Object complex;

    // redirect for {"@type":"xxx"",...
    protected boolean typeRedirect;

    protected byte[] doubleChars;

    /**
     * Gets the current character being processed by the reader.
     *
     * @return The current character
     */
    /**
     * Gets the current character being processed by the reader.
     *
     * @return The current character
     */
    public final char current() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the reader has reached the end of the input.
     *
     * @return true if at the end of input, false otherwise
     */
    public boolean isEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the type of the current JSON value.
     * This method returns a byte value representing the type of the current JSON value
     * being processed by the reader.
     *
     * @return The type of the current JSON value, or -128 if not applicable
     * @since 2.0.51
     */
    public byte getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current character represents the start of an integer value.
     *
     * @return true if the current character is '-', '+', or a digit, false otherwise
     */
    public boolean isInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current JSON value is null.
     *
     * @return true if the current value is null, false otherwise
     */
    public abstract boolean isNull();

    /**
     * Checks if the reader has encountered a comma.
     *
     * @return true if a comma was encountered, false otherwise
     */
    public final boolean hasComma() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a Date value from JSON data, returning null if the value is null.
     *
     * @return The Date value, or null if the value is null in JSON
     */
    public abstract Date readNullOrNewDate();

    /**
     * Checks if the current JSON value is null and advances the reader if it is.
     *
     * @return true if the current value is null, false otherwise
     */
    public abstract boolean nextIfNull();

    /**
     * Constructs a new JSONReader with the specified context and configuration.
     *
     * @param context the reading context to use
     * @param jsonb whether to use JSONB binary format
     * @param utf8 whether to use UTF-8 encoding
     * @since 2.0.51
     */
    public JSONReader(Context context, boolean jsonb, boolean utf8) {
        this.context = context;
        this.jsonb = jsonb;
        this.utf8 = utf8;
    }

    /**
     * Gets the reading context for this JSONReader.
     *
     * @return The Context object
     */
    public final Context getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Throws a JSONException if the specified class is not serializable and the
     * ErrorOnNoneSerializable feature is enabled.
     *
     * @param objectClass The class to check for serializability
     * @throws JSONException if the class is not serializable and the feature is enabled
     */
    public final void errorOnNoneSerializable(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if a specific feature is enabled in the reading context.
     *
     * @param feature The feature to check
     * @return true if the feature is enabled, false otherwise
     */
    public final boolean isEnabled(Feature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the locale used for parsing in this JSONReader.
     *
     * @return The Locale object
     */
    public final Locale getLocale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the zone ID used for date/time parsing in this JSONReader.
     *
     * @return The ZoneId object
     */
    public final ZoneId getZoneId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Combines the context features with the specified additional features.
     *
     * @param features Additional features to combine with context features
     * @return The combined features bitmask
     */
    public final long features(long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the raw integer value from the current position in the JSON data.
     *
     * @return The raw integer value
     */
    public abstract int getRawInt();

    /**
     * Gets the raw long value from the current position in the JSON data.
     *
     * @return The raw long value
     */
    public abstract long getRawLong();

    /**
     * Checks if the next field name matches a 2-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @return true if the field name matches the 2-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match2();

    /**
     * Checks if the next value matches a 2-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @return true if the value matches the 2-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfValue4Match2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 3-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @return true if the field name matches the 3-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match3();

    /**
     * Checks if the next value matches a 3-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @return true if the value matches the 3-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfValue4Match3() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 4-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param c4 the fourth character to match
     * @return true if the field name matches the 4-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match4(byte c4);

    /**
     * Checks if the next value matches a 4-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param c4 the fourth character to match
     * @return true if the value matches the 4-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfValue4Match4(byte c4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 5-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @return true if the field name matches the 5-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match5(int name1);

    /**
     * Checks if the next value matches a 5-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param c4 the fourth character to match
     * @param c5 the fifth character to match
     * @return true if the value matches the 5-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next value matches a 5-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param c4 the fourth character to match
     * @param c5 the fifth character to match
     * @return true if the value matches the 5-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfValue4Match5(byte c4, byte c5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 6-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @return true if the field name matches the 6-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match6(int name1);

    /**
     * Checks if the next value matches a 6-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @return true if the value matches the 6-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next value matches a 6-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @return true if the value matches the 6-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfValue4Match6(int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 7-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @return true if the field name matches the 7-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match7(int name1);

    /**
     * Checks if the next value matches a 7-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @return true if the value matches the 7-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next value matches a 7-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @return true if the value matches the 7-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfValue4Match7(int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches an 8-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @param c8 the eighth character to match
     * @return true if the field name matches the 8-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match8(int name1, byte c8);

    /**
     * Checks if the next value matches an 8-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @param c8 the eighth character to match
     * @return true if the value matches the 8-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next value matches an 8-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @param c8 the eighth character to match
     * @return true if the value matches the 8-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfValue4Match8(int name1, byte c8) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 9-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @return true if the field name matches the 9-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match9(long name1);

    /**
     * Checks if the next value matches a 9-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @param c8 the eighth character to match
     * @param c9 the ninth character to match
     * @return true if the value matches the 9-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next value matches a 9-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 4 bytes of the name to match
     * @param c8 the eighth character to match
     * @param c9 the ninth character to match
     * @return true if the value matches the 9-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfValue4Match9(int name1, byte c8, byte c9) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 10-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @return true if the field name matches the 10-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match10(long name1);

    /**
     * Checks if the next value matches a 10-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @return true if the value matches the 10-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next value matches a 10-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @return true if the value matches the 10-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfValue4Match10(long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches an 11-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @return true if the field name matches the 11-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match11(long name1);

    /**
     * Checks if the next value matches an 11-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @return true if the value matches the 11-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next value matches an 11-character pattern.
     * This method is used for optimized value matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @return true if the value matches the 11-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfValue4Match11(long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 12-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the last 4 bytes of the name to match
     * @return true if the field name matches the 12-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match12(long name1, byte name2);

    /**
     * Checks if the next field name matches a 13-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the last 4 bytes of the name to match
     * @return true if the field name matches the 13-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match13(long name1, int name2);

    /**
     * Checks if the next field name matches a 14-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the last 4 bytes of the name to match
     * @return true if the field name matches the 14-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next field name matches a 14-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the last 4 bytes of the name to match
     * @return true if the field name matches the 14-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfName4Match14(long name1, int name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 15-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the last 4 bytes of the name to match
     * @return true if the field name matches the 15-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next field name matches a 15-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the last 4 bytes of the name to match
     * @return true if the field name matches the 15-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfName4Match15(long name1, int name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 16-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 4 bytes of the name to match
     * @param name3 the last byte of the name to match
     * @return true if the field name matches the 16-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match16(long name1, int name2, byte name3);

    /**
     * Checks if the next field name matches a 17-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the last 8 bytes of the name to match
     * @return true if the field name matches the 17-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match17(long name1, long name2);

    /**
     * Checks if the next field name matches an 18-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the last 8 bytes of the name to match
     * @return true if the field name matches the 18-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match18(long name1, long name2);

    /**
     * Checks if the next field name matches a 19-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the last 8 bytes of the name to match
     * @return true if the field name matches the 19-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next field name matches a 19-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the last 8 bytes of the name to match
     * @return true if the field name matches the 19-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfName4Match19(long name1, long name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 20-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the last byte of the name to match
     * @return true if the field name matches the 20-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match20(long name1, long name2, byte name3);

    /**
     * Checks if the next field name matches a 21-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the last 4 bytes of the name to match
     * @return true if the field name matches the 21-character pattern, false otherwise
     * @since 2.0.51
     */
    /**
     * Checks if the next field name matches a 21-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the last 4 bytes of the name to match
     * @return true if the field name matches the 21-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfName4Match21(long name1, long name2, int name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches a 22-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the last 4 bytes of the name to match
     * @return true if the field name matches the 22-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match22(long name1, long name2, int name3);

    /**
     * Checks if the next field name matches a 23-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the last 4 bytes of the name to match
     * @return true if the field name matches the 23-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match23(long name1, long name2, int name3);

    /**
     * Checks if the next field name matches a 24-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second to last 4 bytes of the name to match
     * @param name4 the last byte of the name to match
     * @return true if the field name matches the 24-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match24(long name1, long name2, int name3, byte name4);

    /**
     * Checks if the next field name matches a 25-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the last 8 bytes of the name to match
     * @return true if the field name matches the 25-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match25(long name1, long name2, long name3);

    /**
     * Checks if the next field name matches a 26-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the last 8 bytes of the name to match
     * @return true if the field name matches the 26-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match26(long name1, long name2, long name3);

    /**
     * Checks if the next field name matches a 27-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the last 8 bytes of the name to match
     * @return true if the field name matches the 27-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match27(long name1, long name2, long name3);

    /**
     * Checks if the next field name matches a 28-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second to last 8 bytes of the name to match
     * @param c28 the last byte of the name to match
     * @return true if the field name matches the 28-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match28(long name1, long name2, long name3, byte c28);

    /**
     * Checks if the next field name matches a 29-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second to last 8 bytes of the name to match
     * @param name4 the last 4 bytes of the name to match
     * @return true if the field name matches the 29-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match29(long name1, long name2, long name3, int name4);

    /**
     * Checks if the next field name matches a 30-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second to last 8 bytes of the name to match
     * @param name4 the last 4 bytes of the name to match
     * @return true if the field name matches the 30-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match30(long name1, long name2, long name3, int name4);

    /**
     * Checks if the next field name matches a 31-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second to last 8 bytes of the name to match
     * @param name4 the last 4 bytes of the name to match
     * @return true if the field name matches the 31-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match31(long name1, long name2, long name3, int name4);

    /**
     * Checks if the next field name matches a 32-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second to last 8 bytes of the name to match
     * @param name4 the second to last 4 bytes of the name to match
     * @param c32 the last byte of the name to match
     * @return true if the field name matches the 32-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match32(long name1, long name2, long name3, int name4, byte c32);

    /**
     * Checks if the next field name matches a 33-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the last 8 bytes of the name to match
     * @return true if the field name matches the 33-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match33(long name1, long name2, long name3, long name4);

    /**
     * Checks if the next field name matches a 34-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the last 8 bytes of the name to match
     * @return true if the field name matches the 34-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match34(long name1, long name2, long name3, long name4);

    /**
     * Checks if the next field name matches a 35-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the last 8 bytes of the name to match
     * @return true if the field name matches the 35-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match35(long name1, long name2, long name3, long name4);

    /**
     * Checks if the next field name matches a 36-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the second to last 8 bytes of the name to match
     * @param c35 the last byte of the name to match
     * @return true if the field name matches the 36-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match36(long name1, long name2, long name3, long name4, byte c35);

    /**
     * Checks if the next field name matches a 37-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the third to last 8 bytes of the name to match
     * @param name5 the last 4 bytes of the name to match
     * @return true if the field name matches the 37-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match37(long name1, long name2, long name3, long name4, int name5);

    /**
     * Checks if the next field name matches a 38-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the third to last 8 bytes of the name to match
     * @param name5 the last 4 bytes of the name to match
     * @return true if the field name matches the 38-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match38(long name1, long name2, long name3, long name4, int name5);

    /**
     * Checks if the next field name matches a 39-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the third to last 8 bytes of the name to match
     * @param name5 the last 4 bytes of the name to match
     * @return true if the field name matches the 39-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match39(long name1, long name2, long name3, long name4, int name5);

    /**
     * Checks if the next field name matches a 40-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the third to last 8 bytes of the name to match
     * @param name5 the second to last 4 bytes of the name to match
     * @param c40 the last byte of the name to match
     * @return true if the field name matches the 40-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match40(long name1, long name2, long name3, long name4, int name5, byte c40);

    /**
     * Checks if the next field name matches a 41-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the third middle 8 bytes of the name to match
     * @param name5 the last 8 bytes of the name to match
     * @return true if the field name matches the 41-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match41(long name1, long name2, long name3, long name4, long name5);

    /**
     * Checks if the next field name matches a 42-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the third middle 8 bytes of the name to match
     * @param name5 the last 8 bytes of the name to match
     * @return true if the field name matches the 42-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match42(long name1, long name2, long name3, long name4, long name5);

    /**
     * Checks if the next field name matches a 43-character pattern.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @param name1 the first 8 bytes of the name to match
     * @param name2 the middle 8 bytes of the name to match
     * @param name3 the second middle 8 bytes of the name to match
     * @param name4 the third middle 8 bytes of the name to match
     * @param name5 the last 8 bytes of the name to match
     * @return true if the field name matches the 43-character pattern, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfName4Match43(long name1, long name2, long name3, long name4, long name5);

    /**
     * Checks if the next field name matches an 8-character pattern with no additional characters.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @return true if the field name matches the 8-character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfName8Match0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches an 8-character pattern with 1 additional character.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @return true if the field name matches the 8+1 character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfName8Match1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next field name matches an 8-character pattern with 2 additional characters.
     * This method is used for optimized field name matching in JSONB format.
     *
     * @return true if the field name matches the 8+2 character pattern, false otherwise
     * @since 2.0.51
     */
    public boolean nextIfName8Match2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Handles resolve tasks for circular references in the JSON data.
     * This method processes all pending reference resolution tasks after the main
     * parsing is complete, resolving circular references and updating the object graph.
     *
     * @param root The root object of the parsed JSON structure
     */
    public final void handleResolveTasks(Object root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an ObjectReader for the specified type from the context's provider.
     *
     * @param type The type for which to get an ObjectReader
     * @return An ObjectReader for the specified type
     */
    public final ObjectReader getObjectReader(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the SmartMatch feature is enabled in the context.
     *
     * @return true if SmartMatch is enabled, false otherwise
     */
    public final boolean isSupportSmartMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the InitStringFieldAsEmpty feature is enabled in the context.
     *
     * @return true if InitStringFieldAsEmpty is enabled, false otherwise
     */
    public final boolean isInitStringFieldAsEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the SmartMatch feature is enabled, considering additional features.
     *
     * @param features Additional features to consider
     * @return true if SmartMatch is enabled with the given features, false otherwise
     */
    public final boolean isSupportSmartMatch(long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the SupportArrayToBean feature is enabled in the context.
     *
     * @return true if SupportArrayToBean is enabled, false otherwise
     */
    public final boolean isSupportBeanArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the SupportArrayToBean feature is enabled, considering additional features.
     *
     * @param features Additional features to consider
     * @return true if SupportArrayToBean is enabled with the given features, false otherwise
     */
    public final boolean isSupportBeanArray(long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the SupportAutoType feature is enabled, considering additional features.
     *
     * @param features Additional features to consider
     * @return true if SupportAutoType is enabled with the given features, false otherwise
     */
    public final boolean isSupportAutoType(long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the SupportAutoType feature or handler is enabled, considering additional features.
     *
     * @param features Additional features to consider
     * @return true if SupportAutoType or a handler is enabled with the given features, false otherwise
     */
    public final boolean isSupportAutoTypeOrHandler(long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if this reader is using JSONB binary format.
     *
     * @return true if using JSONB format, false otherwise
     */
    public final boolean isJSONB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the IgnoreNoneSerializable feature is enabled in the context.
     *
     * @return true if IgnoreNoneSerializable is enabled, false otherwise
     */
    public final boolean isIgnoreNoneSerializable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if there is an auto-type before handler configured in the context.
     *
     * @return true if there is an auto-type before handler, false otherwise
     */
    public boolean hasAutoTypeBeforeHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks the auto type for the specified class and hash, considering additional features.
     *
     * @param expectClass The expected class
     * @param expectClassHash The expected class hash
     * @param features Additional features to consider
     * @return An ObjectReader for the auto-detected type, or null if not found
     */
    public ObjectReader checkAutoType(Class expectClass, long expectClassHash, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final char char1(int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JSONException char1Error(int c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static char char2(int c1, int c2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current character is the start of a JSON object ('{') and advances the reader if it is.
     *
     * @return true if the current character is '{', false otherwise
     */
    public abstract boolean nextIfObjectStart();

    /**
     * Checks if the current value is a null or empty string and advances the reader if it is.
     *
     * @return true if the current value is null or an empty string, false otherwise
     */
    public abstract boolean nextIfNullOrEmptyString();

    /**
     * Checks if the current character is the end of a JSON object ('}') and advances the reader if it is.
     *
     * @return true if the current character is '}', false otherwise
     */
    public abstract boolean nextIfObjectEnd();

    /**
     * Starts reading a JSON array, advancing the reader to the first element.
     *
     * @return The maximum integer value as a placeholder
     * @throws JSONException if the current character is not the start of an array ('[')
     */
    public int startArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current value represents a reference.
     *
     * @return true if the current value represents a reference, false otherwise
     */
    public abstract boolean isReference();

    /**
     * Reads a reference value from JSON data.
     *
     * @return The reference value as a string
     */
    public abstract String readReference();

    /**
     * Reads a reference value from JSON data and adds it to the specified list at the given index.
     *
     * @param list The list to which the reference should be added
     * @param i The index at which to add the reference in the list
     * @return true if a reference was read and added, false otherwise
     */
    public final boolean readReference(List list, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a reference value from JSON data and adds it to the specified collection at the given index.
     *
     * @param list The collection to which the reference should be added
     * @param i The index at which to add the reference in the collection
     * @return true if a reference was read and added, false otherwise
     */
    public boolean readReference(Collection list, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean readReference0(Collection list, int i) {
        String path = readReference();
        if ("..".equals(path)) {
            list.add(list);
        } else {
            addResolveTask(list, i, JSONPath.of(path));
        }
        return true;
    }

    public final void addResolveTask(FieldReader fieldReader, Object object, JSONPath path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void addResolveTask(Map object, Object key, JSONPath reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void addResolveTask(Collection object, int i, JSONPath reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void addResolveTask(Object[] object, int i, JSONPath reference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current character represents the start of a JSON array.
     *
     * @return true if the current character is '[', false otherwise
     */
    /**
     * Checks if the current character represents the start of a JSON array.
     *
     * @return true if the current character is '[', false otherwise
     */
    public boolean isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current character represents the start of a JSON object.
     *
     * @return true if the current character is '{', false otherwise
     */
    public boolean isObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current character represents the start of a JSON number.
     *
     * @return true if the current character is a digit or sign, false otherwise
     */
    public boolean isNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current character represents the start of a JSON string.
     *
     * @return true if the current character is a quote, false otherwise
     */
    public boolean isString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current character represents the start of a JSON boolean.
     *
     * @return true if the current character is 't' (true) or 'f' (false), false otherwise
     */
    public boolean isBool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Advances the reader to the end of the current JSON array.
     */
    public void endArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current character matches the specified character and advances the reader if it does.
     *
     * @param ch The character to match
     * @return true if the current character matches the specified character, false otherwise
     */
    public abstract boolean nextIfMatch(char ch);

    /**
     * Checks if the current character is a comma (',') and advances the reader if it is.
     *
     * @return true if the current character is a comma, false otherwise
     */
    public abstract boolean nextIfComma();

    /**
     * Checks if the current character is the start of a JSON array ('[') and advances the reader if it is.
     *
     * @return true if the current character is '[', false otherwise
     */
    public abstract boolean nextIfArrayStart();

    /**
     * Checks if the current character is the end of a JSON array (']') and advances the reader if it is.
     *
     * @return true if the current character is ']', false otherwise
     */
    public abstract boolean nextIfArrayEnd();

    /**
     * Checks if the current value represents a Set and advances the reader if it is.
     * This method is used to detect Set-type collections during JSON parsing.
     *
     * @return true if the current value represents a Set, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfSet();

    /**
     * Checks if the current value represents infinity and advances the reader if it is.
     * This method is used to detect infinity values during JSON parsing.
     *
     * @return true if the current value represents infinity, false otherwise
     * @since 2.0.51
     */
    public abstract boolean nextIfInfinity();

    /**
     * Reads a pattern string from the JSON data.
     * This method is used to read regular expression patterns or other pattern strings.
     *
     * @return The pattern string read from the JSON data
     * @since 2.0.51
     */
    public abstract String readPattern();

    public final int getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Advances the reader to the next character in the JSON data.
     */
    public abstract void next();

    /**
     * Advances the reader to the next character in the JSON data, skipping comment processing.
     */
    public void nextWithoutComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads the hash code of the current JSON value.
     *
     * @return The hash code of the current value
     */
    public abstract long readValueHashCode();

    /**
     * Reads the hash code of the current type in the JSON data.
     *
     * @return The hash code of the current type
     */
    public long readTypeHashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads the hash code of the current field name in a JSON object.
     *
     * @return The hash code of the current field name
     */
    public abstract long readFieldNameHashCode();

    public long readFieldNameHashCode(int keySie, int min, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long readFieldNameHashCodeE(int size0, int size1, int size3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads the hash code of the current field name in lowercase.
     *
     * @return The hash code of the current field name in lowercase
     */
    public abstract long getNameHashCodeLCase();

    /**
     * Reads the current field name in a JSON object.
     *
     * @return The current field name
     */
    public abstract String readFieldName();

    /**
     * Gets the current field name in a JSON object.
     *
     * @return The current field name
     */
    public abstract String getFieldName();

    /**
     * Sets the type redirect flag for this reader.
     *
     * @param typeRedirect true to enable type redirection, false to disable
     */
    public final void setTypeRedirect(boolean typeRedirect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if type redirection is enabled for this reader.
     *
     * @return true if type redirection is enabled, false otherwise
     */
    public final boolean isTypeRedirect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads the hash code of the current field name in a JSON object without requiring quotes.
     *
     * @return The hash code of the current field name
     */
    public abstract long readFieldNameHashCodeUnquote();

    /**
     * Reads the current field name in a JSON object without requiring quotes.
     *
     * @return The current field name
     * @throws JSONException if the field name is null or empty
     */
    public final String readFieldNameUnquote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Skips the current field name in a JSON object.
     *
     * @return true if the field name was successfully skipped, false otherwise
     */
    public abstract boolean skipName();

    /**
     * Skips the current JSON value, advancing the reader to the next value or end of the current structure.
     */
    public abstract void skipValue();

    /**
     * Checks if the current value represents binary data.
     *
     * @return true if the current value is binary data, false otherwise
     */
    public boolean isBinary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a hexadecimal string from JSON data and converts it to a byte array.
     *
     * @return The byte array representation of the hexadecimal string
     */
    public abstract byte[] readHex();

    /**
     * Reads binary data from JSON data.
     *
     * @return The byte array representation of the binary data
     * @throws JSONException if there is an error parsing the binary data
     */
    public byte[] readBinary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a 32-bit integer value from JSON data.
     *
     * @return The 32-bit integer value
     */
    public abstract int readInt32Value();

    /**
     * Reads an array of 32-bit integer values from JSON data.
     *
     * @return The array of 32-bit integer values
     * @throws JSONException if there is an error parsing the JSON
     */
    public int[] readInt32ValueArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next value matches the specified type and advances the reader if it does.
     *
     * @param type The type to match
     * @return true if the next value matches the specified type, false otherwise
     * @throws JSONException as this operation is not supported
     */
    public boolean nextIfMatch(byte type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the next value matches any type and advances the reader if it does.
     *
     * @return true if the next value matches any type, false otherwise
     * @throws JSONException as this operation is not supported
     */
    public boolean nextIfMatchTypedAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract boolean nextIfMatchIdent(char c0, char c1);

    public abstract boolean nextIfMatchIdent(char c0, char c1, char c2);

    public abstract boolean nextIfMatchIdent(char c0, char c1, char c2, char c3);

    public abstract boolean nextIfMatchIdent(char c0, char c1, char c2, char c3, char c4);

    public abstract boolean nextIfMatchIdent(char c0, char c1, char c2, char c3, char c4, char c5);

    /**
     * Reads a Byte object from JSON data.
     *
     * @return The Byte object, or null if the value is null in JSON
     */
    public final Byte readInt8() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a byte value from JSON data.
     *
     * @return The byte value
     */
    public byte readInt8Value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a Short object from JSON data.
     *
     * @return The Short object, or null if the value is null in JSON
     */
    public final Short readInt16() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a short value from JSON data.
     *
     * @return The short value
     */
    public short readInt16Value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads an Integer object from JSON data.
     *
     * @return The Integer object, or null if the value is null in JSON
     */
    public abstract Integer readInt32();

    /**
     * Reads a 32-bit integer value from JSON data, handling overflow conditions.
     *
     * @return The 32-bit integer value
     */
    protected final int readInt32ValueOverflow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a 64-bit long value from JSON data, handling overflow conditions.
     *
     * @return The 64-bit long value
     */
    protected final long readInt64ValueOverflow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final int getInt32Value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final long getInt64Value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final double getDoubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final float getFloatValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads an array of 64-bit long values from JSON data.
     *
     * @return The array of 64-bit long values
     * @throws JSONException if there is an error parsing the JSON
     */
    public long[] readInt64ValueArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a 64-bit long value from JSON data.
     *
     * @return The 64-bit long value
     */
    public abstract long readInt64Value();

    /**
     * Reads a Long object from JSON data.
     *
     * @return The Long object, or null if the value is null in JSON
     */
    public abstract Long readInt64();

    /**
     * Reads a float value from JSON data.
     *
     * @return The float value
     */
    public abstract float readFloatValue();

    /**
     * Reads a Float object from JSON data.
     *
     * @return The Float object, or null if the value is null in JSON
     */
    public Float readFloat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a double value from JSON data.
     *
     * @return The double value
     */
    public abstract double readDoubleValue();

    /**
     * Reads a Double object from JSON data.
     *
     * @return The Double object, or null if the value is null in JSON
     */
    public final Double readDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a Number value from JSON data.
     *
     * @return The Number value
     */
    public Number readNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a BigInteger value from JSON data.
     *
     * @return The BigInteger value
     */
    public BigInteger readBigInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a BigDecimal value from JSON data.
     *
     * @return The BigDecimal value
     */
    public abstract BigDecimal readBigDecimal();

    /**
     * Reads a UUID value from JSON data.
     *
     * @return The UUID value
     */
    public abstract UUID readUUID();

    /**
     * Reads a LocalDate value from JSON data.
     *
     * @return The LocalDate value, or null if the value is null in JSON
     * @throws JSONException if there is an error parsing the date
     */
    public LocalDate readLocalDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a LocalDateTime value from JSON data.
     *
     * @return The LocalDateTime value, or null if the value is null in JSON
     * @throws JSONException if there is an error parsing the date/time
     */
    public LocalDateTime readLocalDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract OffsetDateTime readOffsetDateTime();

    /**
     * Reads a ZonedDateTime value from JSON data.
     *
     * @return The ZonedDateTime value, or null if the value is null in JSON
     * @throws JSONException if there is an error parsing the date/time
     */
    public ZonedDateTime readZonedDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract OffsetTime readOffsetTime();

    /**
     * Reads a Calendar value from JSON data.
     *
     * @return The Calendar value, or null if the value is null in JSON
     * @throws JSONException if there is an error parsing the date
     */
    public Calendar readCalendar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a Date value from JSON data.
     *
     * @return The Date value, or null if the value is null in JSON
     * @throws JSONException if there is an error parsing the date
     */
    public Date readDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a LocalTime value from JSON data.
     *
     * @return The LocalTime value, or null if the value is null in JSON
     * @throws JSONException if there is an error parsing the time
     */
    public LocalTime readLocalTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the length of the current string value in the JSON data.
     *
     * @return The length of the current string value
     */
    protected abstract int getStringLength();

    /**
     * Checks if the current value represents a date.
     *
     * @return true if the current value represents a date, false otherwise
     */
    public boolean isDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads an Instant value from JSON data.
     *
     * @return The Instant value, or null if the value is null in JSON
     * @throws JSONException if there is an error parsing the instant
     */
    public Instant readInstant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads milliseconds from a string value in JSON data.
     *
     * @return The milliseconds value
     * @throws JSONException if there is an error parsing the string
     */
    public final long readMillisFromString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract LocalDateTime readLocalDateTime12();

    protected abstract LocalDateTime readLocalDateTime14();

    protected abstract LocalDateTime readLocalDateTime16();

    protected abstract LocalDateTime readLocalDateTime17();

    protected abstract LocalDateTime readLocalDateTime18();

    protected abstract LocalDateTime readLocalDateTime19();

    protected abstract LocalDateTime readLocalDateTime20();

    /**
     * Reads milliseconds from a 19-character date string in JSON data.
     *
     * @return The milliseconds value
     */
    public abstract long readMillis19();

    protected abstract LocalDateTime readLocalDateTimeX(int len);

    protected abstract LocalTime readLocalTime5();

    protected abstract LocalTime readLocalTime6();

    protected abstract LocalTime readLocalTime7();

    protected abstract LocalTime readLocalTime8();

    protected abstract LocalTime readLocalTime9();

    protected abstract LocalTime readLocalTime10();

    protected abstract LocalTime readLocalTime11();

    protected abstract LocalTime readLocalTime12();

    protected abstract LocalTime readLocalTime15();

    protected abstract LocalTime readLocalTime18();

    protected abstract LocalDate readLocalDate8();

    protected abstract LocalDate readLocalDate9();

    protected abstract LocalDate readLocalDate10();

    protected abstract LocalDate readLocalDate11();

    protected abstract ZonedDateTime readZonedDateTimeX(int len);

    /**
     * Reads a number value from JSON data and passes it to a consumer.
     *
     * @param consumer The consumer to accept the number value
     * @param quoted Whether the number should be quoted in the output
     */
    public void readNumber(ValueConsumer consumer, boolean quoted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a string value from JSON data and passes it to a consumer.
     *
     * @param consumer The consumer to accept the string value
     * @param quoted Whether the string should be quoted in the output
     */
    public void readString(ValueConsumer consumer, boolean quoted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a string value from JSON data.
     *
     * @return The string value
     */
    public abstract String readString();

    /**
     * Reads a number value from JSON data and stores it in internal fields.
     * This is a low-level method used by other number reading methods.
     */
    protected abstract void readNumber0();

    /**
     * Reads a Base64 encoded string from JSON data and decodes it to bytes.
     *
     * @return The decoded byte array
     */
    /**
     * Reads a Base64 encoded string from JSON data and decodes it to bytes.
     *
     * @return The decoded byte array
     */
    public byte[] readBase64() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a JSON array of strings and returns it as a String array.
     *
     * @return The String array
     */
    /**
     * Reads a JSON array of strings and returns it as a String array.
     *
     * @return The String array, or null if the value is null in JSON
     * @throws JSONException if there is an error parsing the JSON
     */
    public String[] readStringArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a character value from JSON data.
     *
     * @return The character value
     */
    public char readCharValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a Character object from JSON data.
     *
     * @return The Character object, or null if the value is null in JSON
     */
    public Character readCharacter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a null value from JSON data and advances the reader.
     */
    public abstract void readNull();

    protected double readNaN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the current JSON value is null and advances the reader if it is.
     *
     * @return true if the current value is null, false otherwise
     */
    public abstract boolean readIfNull();

    /**
     * Gets the current string value from the JSON data.
     *
     * @return The current string value
     */
    public abstract String getString();

    public boolean wasNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T read(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void read(List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void read(Collection list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void readObject(Object object, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void readObject(Object object, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads JSON data into a Map using a specified ObjectReader for the values.
     *
     * @param object The Map to populate with data
     * @param itemReader The ObjectReader to use for reading values
     * @param features Reader features to apply during reading
     * @since 2.0.35
     */
    public void read(Map object, ObjectReader itemReader, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads JSON data into a Map with specified features.
     *
     * @param object The Map to populate with data
     * @param features Reader features to apply during reading
     */
    public void read(Map object, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads JSON data into a Map with specified key and value types.
     *
     * @param object The Map to populate with data
     * @param keyType The type of keys in the map
     * @param valueType The type of values in the map
     * @param features Reader features to apply during reading
     */
    public final void read(Map object, Type keyType, Type valueType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T read(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads JSON data and returns it as a Map.
     *
     * @return A Map representation of the JSON data
     * @throws JSONException if there is an error parsing the JSON
     */
    public Map<String, Object> readObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Skips a comment in the JSON data, advancing the reader to the end of the comment.
     */
    public abstract void skipComment();

    /**
     * Reads a boolean value from JSON data.
     *
     * @return The boolean value, or null if the value is null in JSON
     * @throws JSONException if there is an error parsing the JSON
     */
    public Boolean readBool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a boolean value from JSON data as a primitive boolean.
     *
     * @return The boolean value
     * @throws JSONException if there is an error parsing the JSON
     */
    /**
     * Reads a boolean value from JSON data.
     *
     * @return The boolean value
     */
    public abstract boolean readBoolValue();

    /**
     * Reads any JSON value and returns it as an Object.
     *
     * @return The JSON value as an Object
     */
    public Object readAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a JSON array with elements of a specified type.
     *
     * @param itemType The type of elements in the array
     * @return A List containing the array elements
     */
    public List readArray(Type itemType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a JSON array with elements of specified types.
     *
     * @param types The types of elements in the array
     * @return A List containing the array elements
     */
    public List readList(Type[] types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a JSON array with elements of specified types into an Object array.
     *
     * @param types The types of elements in the array
     * @return An Object array containing the array elements
     */
    public final Object[] readArray(Type[] types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void readArray(List list, Type itemType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readArray(Collection list, Type itemType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a JSON array and returns it as a JSONArray.
     *
     * @return A JSONArray representation of the JSON array
     */
    public final JSONArray readJSONArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a JSON object and returns it as a JSONObject.
     *
     * @return A JSONObject representation of the JSON object
     */
    public final JSONObject readJSONObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a JSON array and returns it as a List.
     *
     * @return A List representation of the JSON array
     */
    public List readArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void add(List<Object> list, int i, Object val) {
        if (val instanceof JSONPath) {
            addResolveTask(list, i, (JSONPath) val);
            list.add(null);
        } else {
            list.add(val);
        }
    }

    public final BigInteger getBigInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final BigDecimal getBigDecimal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final Number getNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public abstract /**
     * Closes the JSONReader and releases any resources associated with it.
     *
     * @throws IOException if an I/O error occurs
     */
    void close();

    protected final int toInt32(String val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final long toInt64(String val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final long toLong(Map map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final int toInt(List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final Number toNumber(Map map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final BigDecimal decimal(JSONObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final Number toNumber(List list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final String toString(List array) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final String toString(Map object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a JSONReader from a byte array containing UTF-8 encoded JSON.
     *
     * @param utf8Bytes The byte array containing UTF-8 encoded JSON
     * @return A JSONReader instance
     */
    public static JSONReader of(byte[] utf8Bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public static JSONReader of(Context context, byte[] utf8Bytes) {
        return JSONReaderUTF8.of(utf8Bytes, 0, utf8Bytes.length, context);
    }

    public static JSONReader of(byte[] utf8Bytes, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a JSONReader from a character array containing JSON data.
     *
     * @param chars The character array containing JSON data
     * @return A JSONReader instance
     */
    public static JSONReader of(char[] chars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public static JSONReader of(Context context, char[] chars) {
        return ofUTF16(null, chars, 0, chars.length, context);
    }

    public static JSONReader of(char[] chars, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a JSONReader from a byte array containing JSONB (binary JSON) data.
     *
     * @param jsonbBytes The byte array containing JSONB data
     * @return A JSONReader instance for JSONB data
     */
    public static JSONReader ofJSONB(byte[] jsonbBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public static JSONReader ofJSONB(Context context, byte[] jsonbBytes) {
        return new JSONReaderJSONB(context, jsonbBytes, 0, jsonbBytes.length);
    }

    public static JSONReader ofJSONB(byte[] jsonbBytes, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader ofJSONB(InputStream in, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader ofJSONB(byte[] jsonbBytes, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader ofJSONB(byte[] bytes, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader ofJSONB(byte[] bytes, int offset, int length, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader ofJSONB(byte[] bytes, int offset, int length, SymbolTable symbolTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(byte[] bytes, int offset, int length, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static JSONReader ofUTF16(byte[] bytes, int offset, int length, Context ctx) {
        return new JSONReaderUTF16(ctx, bytes, offset, length);
    }

    private static JSONReader ofUTF16(String str, char[] chars, int offset, int length, Context ctx) {
        return new JSONReaderUTF16(ctx, str, chars, offset, length);
    }

    public static JSONReader of(byte[] bytes, int offset, int length, Charset charset, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(byte[] bytes, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(byte[] bytes, int offset, int length, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(char[] chars, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(char[] chars, int offset, int length, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(URL url, Context context) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a JSONReader from an InputStream containing JSON data.
     *
     * @param is The InputStream containing JSON data
     * @param charset The character encoding of the JSON data
     * @return A JSONReader instance
     */
    public static JSONReader of(InputStream is, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(InputStream is, Charset charset, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a JSONReader from a Reader containing JSON data.
     *
     * @param is The Reader containing JSON data
     * @return A JSONReader instance
     */
    public static JSONReader of(Reader is) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(Reader is, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(ByteBuffer buffer, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(ByteBuffer buffer, Charset charset, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public static JSONReader of(Context context, String str) {
        return of(str, context);
    }

    /**
     * Creates a JSONReader from a String containing JSON data.
     *
     * @param str The String containing JSON data
     * @return A JSONReader instance
     */
    public static JSONReader of(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(String str, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a JSONReader from a substring of a String containing JSON data.
     *
     * @param str The String containing JSON data
     * @param offset The starting position of the substring
     * @param length The length of the substring
     * @return A JSONReader instance
     */
    public static JSONReader of(String str, int offset, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader of(String str, int offset, int length, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final void bigInt(char[] chars, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final void bigInt(byte[] chars, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface AutoTypeBeforeHandler extends Filter {

        default Class<?> apply(long typeNameHash, Class<?> expectClass, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Class<?> apply(String typeName, Class<?> expectClass, long features);
    }

    public static AutoTypeBeforeHandler autoTypeFilter(String... names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AutoTypeBeforeHandler autoTypeFilter(boolean includeBasic, String... names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AutoTypeBeforeHandler autoTypeFilter(Class... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AutoTypeBeforeHandler autoTypeFilter(boolean includeBasic, Class... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Context holds the configuration and state information for JSON reading operations.
     * It controls various aspects of the deserialization process including formatting,
     * features, providers, and other settings that affect how JSON data is parsed and
     * converted to Java objects.
     *
     * <p>The Context class is responsible for:</p>
     * <ul>
     *   <li>Managing reader features that control deserialization behavior</li>
     *   <li>Handling date/time formatting and timezone settings</li>
     *   <li>Providing object and array suppliers for custom collection creation</li>
     *   <li>Managing auto-type handlers for security and customization</li>
     *   <li>Storing parser configuration such as max nesting level and buffer size</li>
     * </ul>
     *
     * <p>Context instances can be created in several ways:</p>
     * <pre>
     * // Using default configuration
     * JSONReader.Context context = new JSONReader.Context();
     *
     * // With specific features enabled
     * JSONReader.Context context = new JSONReader.Context(
     *     JSONReader.Feature.FieldBased,
     *     JSONReader.Feature.TrimString
     * );
     *
     * // With custom date format
     * JSONReader.Context context = new JSONReader.Context("yyyy-MM-dd HH:mm:ss");
     *
     * // With custom provider and features
     * ObjectReaderProvider provider = JSONFactory.getDefaultObjectReaderProvider();
     * JSONReader.Context context = new JSONReader.Context(provider,
     *     JSONReader.Feature.FieldBased
     * );
     * </pre>
     *
     * <p>Once created, a Context can be configured further:</p>
     * <pre>
     * context.setZoneId(ZoneId.of("UTC"));
     * context.setLocale(Locale.US);
     * context.setMaxLevel(1000);
     * context.setBufferSize(64 * 1024);
     * context.setDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
     * </pre>
     *
     * <p>Context instances are typically used when creating JSONReader instances:</p>
     * <pre>
     * JSONReader.Context context = new JSONReader.Context();
     * context.config(JSONReader.Feature.FieldBased);
     *
     * try (JSONReader reader = JSONReader.of(json, context)) {
     *     MyObject obj = reader.read(MyObject.class);
     * }
     * </pre>
     *
     * <p>Note that Context instances are not thread-safe and should not be shared
     * between multiple concurrent reading operations. Each JSONReader should have
     * its own Context instance or use the default context provided by factory methods.</p>
     *
     * @see JSONReader
     * @see JSONReader.Feature
     * @see ObjectReaderProvider
     * @since 2.0.0
     */
    public static final class Context {

        String dateFormat;

        boolean formatComplex;

        boolean formatyyyyMMddhhmmss19;

        boolean formatyyyyMMddhhmmssT19;

        boolean yyyyMMddhhmm16;

        boolean formatyyyyMMdd8;

        boolean formatMillis;

        boolean formatUnixTime;

        boolean formatISO8601;

        boolean formatHasDay;

        boolean formatHasHour;

        boolean useSimpleFormatter;

        int maxLevel = 2048;

        int bufferSize = 1024 * 512;

        DateTimeFormatter dateFormatter;

        ZoneId zoneId;

        long features;

        Locale locale;

        TimeZone timeZone;

        Supplier<Map> objectSupplier;

        Supplier<List> arraySupplier;

        AutoTypeBeforeHandler autoTypeBeforeHandler;

        ExtraProcessor extraProcessor;

        final ObjectReaderProvider provider;

        final SymbolTable symbolTable;

        /**
         * Creates a new Context with the specified object reader provider.
         *
         * @param provider the object reader provider to use
         */
        public Context(ObjectReaderProvider provider) {
            this.features = defaultReaderFeatures;
            this.provider = provider;
            this.objectSupplier = JSONFactory.defaultObjectSupplier;
            this.arraySupplier = JSONFactory.defaultArraySupplier;
            this.symbolTable = null;
            this.zoneId = defaultReaderZoneId;
            String format = defaultReaderFormat;
            if (format != null) {
                setDateFormat(format);
            }
        }

        /**
         * Creates a new Context with the specified object reader provider and features.
         *
         * @param provider the object reader provider to use
         * @param features the initial features bitmask
         */
        public Context(ObjectReaderProvider provider, long features) {
            this.features = features;
            this.provider = provider;
            this.objectSupplier = JSONFactory.defaultObjectSupplier;
            this.arraySupplier = JSONFactory.defaultArraySupplier;
            this.symbolTable = null;
            this.zoneId = defaultReaderZoneId;
            String format = defaultReaderFormat;
            if (format != null) {
                setDateFormat(format);
            }
        }

        /**
         * Creates a new Context with the specified features.
         *
         * @param features the features to enable
         */
        public Context(Feature... features) {
            this.features = defaultReaderFeatures;
            this.provider = JSONFactory.getDefaultObjectReaderProvider();
            this.objectSupplier = JSONFactory.defaultObjectSupplier;
            this.arraySupplier = JSONFactory.defaultArraySupplier;
            this.symbolTable = null;
            this.zoneId = defaultReaderZoneId;
            String format = defaultReaderFormat;
            if (format != null) {
                setDateFormat(format);
            }
            for (Feature feature : features) {
                this.features |= feature.mask;
            }
        }

        /**
         * Creates a new Context with the specified date format and features.
         *
         * @param dateFormat the date format pattern to use
         * @param features the features to enable
         */
        public Context(String dateFormat, Feature... features) {
            this.features = defaultReaderFeatures;
            this.provider = JSONFactory.getDefaultObjectReaderProvider();
            this.objectSupplier = JSONFactory.defaultObjectSupplier;
            this.arraySupplier = JSONFactory.defaultArraySupplier;
            this.symbolTable = null;
            this.zoneId = defaultReaderZoneId;
            String format = defaultReaderFormat;
            if (format != null) {
                setDateFormat(format);
            }
            for (Feature feature : features) {
                this.features |= feature.mask;
            }
            setDateFormat(dateFormat);
        }

        /**
         * Creates a new Context with the specified object reader provider and features.
         *
         * @param provider the object reader provider to use
         * @param features the features to enable
         */
        public Context(ObjectReaderProvider provider, Feature... features) {
            this.features = defaultReaderFeatures;
            this.provider = provider;
            this.objectSupplier = JSONFactory.defaultObjectSupplier;
            this.arraySupplier = JSONFactory.defaultArraySupplier;
            this.symbolTable = null;
            this.zoneId = defaultReaderZoneId;
            String format = defaultReaderFormat;
            if (format != null) {
                setDateFormat(format);
            }
            for (Feature feature : features) {
                this.features |= feature.mask;
            }
        }

        /**
         * Creates a new Context with the specified object reader provider, filter, and features.
         *
         * @param provider the object reader provider to use
         * @param filter the filter to configure
         * @param features the features to enable
         */
        public Context(ObjectReaderProvider provider, Filter filter, Feature... features) {
            this.features = defaultReaderFeatures;
            this.provider = provider;
            this.objectSupplier = JSONFactory.defaultObjectSupplier;
            this.arraySupplier = JSONFactory.defaultArraySupplier;
            this.symbolTable = null;
            this.zoneId = defaultReaderZoneId;
            config(filter);
            String format = defaultReaderFormat;
            if (format != null) {
                setDateFormat(format);
            }
            for (Feature feature : features) {
                this.features |= feature.mask;
            }
        }

        /**
         * Creates a new Context with the specified object reader provider and symbol table.
         *
         * @param provider the object reader provider to use
         * @param symbolTable the symbol table to use
         */
        public Context(ObjectReaderProvider provider, SymbolTable symbolTable) {
            this.features = defaultReaderFeatures;
            this.provider = provider;
            this.symbolTable = symbolTable;
            this.zoneId = defaultReaderZoneId;
            String format = defaultReaderFormat;
            if (format != null) {
                setDateFormat(format);
            }
        }

        /**
         * Creates a new Context with the specified object reader provider, symbol table, and features.
         *
         * @param provider the object reader provider to use
         * @param symbolTable the symbol table to use
         * @param features the features to enable
         */
        public Context(ObjectReaderProvider provider, SymbolTable symbolTable, Feature... features) {
            this.features = defaultReaderFeatures;
            this.provider = provider;
            this.symbolTable = symbolTable;
            this.zoneId = defaultReaderZoneId;
            String format = defaultReaderFormat;
            if (format != null) {
                setDateFormat(format);
            }
            for (Feature feature : features) {
                this.features |= feature.mask;
            }
        }

        /**
         * Creates a new Context with the specified object reader provider, symbol table, filters, and features.
         *
         * @param provider the object reader provider to use
         * @param symbolTable the symbol table to use
         * @param filters the filters to configure
         * @param features the features to enable
         */
        public Context(ObjectReaderProvider provider, SymbolTable symbolTable, Filter[] filters, Feature... features) {
            this.features = defaultReaderFeatures;
            this.provider = provider;
            this.symbolTable = symbolTable;
            this.zoneId = defaultReaderZoneId;
            config(filters);
            String format = defaultReaderFormat;
            if (format != null) {
                setDateFormat(format);
            }
            for (Feature feature : features) {
                this.features |= feature.mask;
            }
        }

        /**
         * Checks if the context is configured to format Unix time.
         *
         * @return true if Unix time formatting is enabled, false otherwise
         */
        public boolean isFormatUnixTime() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Checks if the context is configured to format dates in yyyyMMddHHmmss format (19 characters).
         *
         * @return true if this format is enabled, false otherwise
         */
        public boolean isFormatyyyyMMddhhmmss19() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Checks if the context is configured to format dates in yyyy-MM-dd'T'HH:mm:ss format (19 characters).
         *
         * @return true if this format is enabled, false otherwise
         */
        public boolean isFormatyyyyMMddhhmmssT19() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Checks if the context is configured to format dates in yyyyMMdd format (8 characters).
         *
         * @return true if this format is enabled, false otherwise
         */
        public boolean isFormatyyyyMMdd8() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Checks if the context is configured to format milliseconds.
         *
         * @return true if millisecond formatting is enabled, false otherwise
         */
        public boolean isFormatMillis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Checks if the context is configured to format dates in ISO8601 format.
         *
         * @return true if ISO8601 formatting is enabled, false otherwise
         */
        public boolean isFormatISO8601() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Checks if the context is configured to format dates with hour information.
         *
         * @return true if hour formatting is enabled, false otherwise
         */
        public boolean isFormatHasHour() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets an ObjectReader for the specified type.
         *
         * @param type The type for which to get an ObjectReader
         * @return An ObjectReader for the specified type
         */
        public ObjectReader getObjectReader(Type type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the ObjectReaderProvider used by this context.
         *
         * @return The ObjectReaderProvider
         */
        public ObjectReaderProvider getProvider() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets an ObjectReader for the specified type hash code.
         *
         * @param hashCode The hash code of the type
         * @return An ObjectReader for the specified type hash code, or null if not found
         */
        public ObjectReader getObjectReaderAutoType(long hashCode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets an ObjectReader for the specified type name and expected class.
         *
         * @param typeName The type name
         * @param expectClass The expected class
         * @return An ObjectReader for the specified type, or null if not found
         */
        public ObjectReader getObjectReaderAutoType(String typeName, Class expectClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the AutoTypeBeforeHandler configured for this context.
         *
         * @return The AutoTypeBeforeHandler, or null if not configured
         */
        public AutoTypeBeforeHandler getContextAutoTypeBeforeHandler() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets an ObjectReader for the specified type name, expected class, and additional features.
         *
         * @param typeName The type name
         * @param expectClass The expected class
         * @param features Additional features to consider
         * @return An ObjectReader for the specified type, or null if not found
         */
        public ObjectReader getObjectReaderAutoType(String typeName, Class expectClass, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the ExtraProcessor configured for this context.
         *
         * @return The ExtraProcessor, or null if not configured
         */
        public ExtraProcessor getExtraProcessor() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the ExtraProcessor for this context.
         *
         * @param extraProcessor The ExtraProcessor to set
         */
        public void setExtraProcessor(ExtraProcessor extraProcessor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the object supplier configured for this context.
         *
         * @return The object supplier
         */
        public Supplier<Map> getObjectSupplier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the object supplier for this context.
         *
         * @param objectSupplier The object supplier to set
         */
        public void setObjectSupplier(Supplier<Map> objectSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the array supplier configured for this context.
         *
         * @return The array supplier
         */
        public Supplier<List> getArraySupplier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the array supplier for this context.
         *
         * @param arraySupplier The array supplier to set
         */
        public void setArraySupplier(Supplier<List> arraySupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the date formatter configured for this context.
         *
         * @return The DateTimeFormatter, or null if not configured
         */
        public DateTimeFormatter getDateFormatter() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the date formatter for this context.
         *
         * @param dateFormatter The DateTimeFormatter to set
         */
        public void setDateFormatter(DateTimeFormatter dateFormatter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the date format pattern configured for this context.
         *
         * @return The date format pattern, or null if not set
         */
        public String getDateFormat() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the date format pattern for this context.
         *
         * @param format The date format pattern to set
         */
        public void setDateFormat(String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the ZoneId configured for this context.
         *
         * @return The ZoneId
         */
        public ZoneId getZoneId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the features bitmask for this context.
         *
         * @return The features bitmask
         */
        public long getFeatures() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the features bitmask for this context.
         *
         * @param features The features bitmask to set
         * @since 2.0.51
         */
        public void setFeatures(long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the ZoneId for this context.
         *
         * @param zoneId The ZoneId to set
         */
        public void setZoneId(ZoneId zoneId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the maximum nesting level allowed for this context.
         *
         * @return The maximum nesting level
         */
        public int getMaxLevel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the maximum nesting level allowed for this context.
         *
         * @param maxLevel The maximum nesting level to set
         */
        public void setMaxLevel(int maxLevel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the buffer size configured for this context.
         *
         * @return The buffer size in bytes
         */
        public int getBufferSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the buffer size for this context.
         *
         * @param bufferSize The buffer size to set in bytes
         * @return This Context instance for method chaining
         * @throws IllegalArgumentException if bufferSize is negative
         */
        public Context setBufferSize(int bufferSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the Locale configured for this context.
         *
         * @return The Locale
         */
        public Locale getLocale() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the Locale for this context.
         *
         * @param locale The Locale to set
         */
        public void setLocale(Locale locale) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Gets the TimeZone configured for this context.
         *
         * @return The TimeZone
         */
        public TimeZone getTimeZone() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the TimeZone for this context.
         *
         * @param timeZone The TimeZone to set
         */
        public void setTimeZone(TimeZone timeZone) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Configures features for this context.
         *
         * @param features The features to enable
         */
        public void config(Feature... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Configures a filter and features for this context.
         *
         * @param filter The filter to configure
         * @param features The features to enable
         */
        public void config(Filter filter, Feature... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Configures a filter for this context.
         *
         * @param filter The filter to configure
         */
        public void config(Filter filter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Configures filters and features for this context.
         *
         * @param filters The filters to configure
         * @param features The features to enable
         */
        public void config(Filter[] filters, Feature... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Configures filters for this context.
         *
         * @param filters The filters to configure
         */
        public void config(Filter[] filters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Checks if the specified feature is enabled in this context.
         *
         * @param feature The feature to check
         * @return true if the feature is enabled, false otherwise
         */
        public boolean isEnabled(Feature feature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Configures a specific feature for this context.
         *
         * @param feature The feature to configure
         * @param state true to enable the feature, false to disable it
         */
        public void config(Feature feature, boolean state) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static final long MASK_FIELD_BASED = 1L;

    protected static final long MASK_IGNORE_NONE_SERIALIZABLE = 1L << 1;

    protected static final long MASK_ERROR_ON_NONE_SERIALIZABLE = 1L << 2;

    protected static final long MASK_SUPPORT_ARRAY_TO_BEAN = 1L << 3;

    protected static final long MASK_INIT_STRING_FIELD_AS_EMPTY = 1L << 4;

    protected static final long MASK_SUPPORT_AUTO_TYPE = 1L << 5;

    protected static final long MASK_SUPPORT_SMART_MATCH = 1L << 6;

    protected static final long MASK_TRIM_STRING = 1L << 14;

    protected static final long MASK_ALLOW_UN_QUOTED_FIELD_NAMES = 1L << 17;

    protected static final long MASK_EMPTY_STRING_AS_NULL = 1L << 27;

    protected static final long MASK_DISABLE_SINGLE_QUOTE = 1L << 31L;

    protected static final long MASK_DISABLE_REFERENCE_DETECT = 1L << 33;

    /**
     * Feature is used to control the behavior of JSON reading and parsing in FASTJSON2.
     * Each feature represents a specific configuration option that can be enabled or disabled
     * to customize how JSON data is processed during deserialization.
     *
     * <p>Features can be enabled in several ways:
     * <ul>
     *   <li>Using factory methods like {@link JSONReader#of(String, Context)} with {@link JSONFactory#createReadContext(JSONReader.Feature...)}</li>
     *   <li>Using {@link Context#config(Feature...)} method</li>
     *   <li>Using {@link JSONFactory#getDefaultReaderFeatures()} for global configuration</li>
     * </ul>
     *
     * <p>Example usage:
     * <pre>
     * // Enable FieldBased feature for this reader only
     * try (JSONReader reader = JSONReader.of(json, JSONReader.Feature.FieldBased)) {
     *     MyObject obj = reader.read(MyObject.class);
     * }
     *
     * // Enable multiple features
     * try (JSONReader reader = JSONReader.of(json,
     *         JSONReader.Feature.FieldBased,
     *         JSONReader.Feature.TrimString)) {
     *     MyObject obj = reader.read(MyObject.class);
     * }
     *
     * // Using context configuration
     * JSONReader.Context context = new JSONReader.Context();
     * context.config(JSONReader.Feature.FieldBased);
     * try (JSONReader reader = JSONReader.of(json, context)) {
     *     MyObject obj = reader.read(MyObject.class);
     * }
     * </pre>
     *
     * <p>Features are implemented as bitmask flags for efficient storage and checking.
     * Each feature has a unique mask value that is used internally to determine
     * whether the feature is enabled in a given configuration.</p>
     *
     * @see JSONReader.Context
     * @see JSONFactory
     * @since 2.0.0
     */
    public enum Feature {

        /**
         * Feature that determines whether to use field-based deserialization instead of getter/setter-based deserialization.
         * When enabled, fields are directly accessed rather than using getter and setter methods.
         * This can improve performance but may bypass validation logic in setters.
         *
         * <p>By default, this feature is disabled, meaning that getter/setter-based deserialization is used.</p>
         *
         * @since 2.0.0
         */
        FieldBased(MASK_FIELD_BASED),
        /**
         * Feature that determines whether to ignore non-serializable classes during deserialization.
         * When enabled, classes that do not implement {@link java.io.Serializable} will be ignored
         * rather than causing an exception to be thrown.
         *
         * <p>By default, this feature is disabled, meaning that non-serializable classes are not ignored.</p>
         *
         * @since 2.0.0
         */
        IgnoreNoneSerializable(MASK_IGNORE_NONE_SERIALIZABLE),
        /**
         * Feature that determines whether to throw an exception when encountering non-serializable classes
         * during deserialization.
         * When enabled, an exception will be thrown if a class does not implement {@link java.io.Serializable}.
         *
         * <p>By default, this feature is disabled, meaning that no exception is thrown for non-serializable classes.</p>
         *
         * @since 2.0.14
         */
        ErrorOnNoneSerializable(MASK_ERROR_ON_NONE_SERIALIZABLE),
        /**
         * Feature that determines whether to support deserializing JSON arrays into Java beans.
         * When enabled, JSON arrays can be mapped to Java bean properties, with each array element
         * corresponding to a property in the bean.
         *
         * <p>By default, this feature is disabled, meaning that array-to-bean conversion is not supported.</p>
         *
         * @since 2.0.0
         */
        SupportArrayToBean(MASK_SUPPORT_ARRAY_TO_BEAN),
        /**
         * Feature that determines whether to initialize string fields as empty strings instead of null values.
         * When enabled, string fields will be initialized with empty strings ("") rather than null.
         *
         * <p>By default, this feature is disabled, meaning that string fields are initialized with null values.</p>
         *
         * @since 2.0.0
         */
        InitStringFieldAsEmpty(MASK_INIT_STRING_FIELD_AS_EMPTY),
        /**
         * Feature that enables automatic type detection during deserialization.
         * It is not safe to explicitly turn on autoType, it is recommended to use AutoTypeBeforeHandler.
         *
         * <p>This feature is deprecated and should not be used in production code.</p>
         *
         * @deprecated It is not safe to explicitly turn on autoType, it is recommended to use AutoTypeBeforeHandler
         * @since 2.0.0
         */
        @Deprecated
        SupportAutoType(MASK_SUPPORT_AUTO_TYPE),
        /**
         * Feature that enables smart matching of field names during deserialization.
         * When enabled, field names in JSON can be matched to Java bean properties in a case-insensitive
         * manner or with other smart matching rules.
         *
         * <p>By default, this feature is disabled, meaning that exact field name matching is required.</p>
         *
         * @since 2.0.0
         */
        SupportSmartMatch(MASK_SUPPORT_SMART_MATCH),
        /**
         * Feature that determines whether to use native Java objects (HashMap, ArrayList) instead of
         * FASTJSON's JSONObject and JSONArray during deserialization.
         * When enabled, standard Java collections are used rather than FASTJSON-specific ones.
         *
         * <p>By default, this feature is disabled, meaning that FASTJSON's JSONObject and JSONArray are used.</p>
         *
         * @since 2.0.0
         */
        UseNativeObject(1 << 7),
        /**
         * Feature that enables support for Class.forName() during deserialization.
         * When enabled, the deserializer can use Class.forName() to load classes by name.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.0
         */
        SupportClassForName(1 << 8),
        /**
         * Feature that determines whether to ignore null values when setting properties.
         * When enabled, null values in JSON will not be set on Java bean properties,
         * preserving their default values.
         *
         * <p>By default, this feature is disabled, meaning that null values are set on properties.</p>
         *
         * @since 2.0.0
         */
        IgnoreSetNullValue(1 << 9),
        /**
         * Feature that determines whether to use default constructors as much as possible during deserialization.
         * When enabled, the deserializer will prefer to use default (no-argument) constructors when creating objects.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.0
         */
        UseDefaultConstructorAsPossible(1 << 10),
        /**
         * Feature that determines whether to deserialize floating-point numbers as BigDecimal
         * when the target type is float.
         * When enabled, float values will be represented with higher precision using BigDecimal.
         *
         * <p>By default, this feature is disabled, meaning that standard float precision is used.</p>
         *
         * @since 2.0.0
         */
        UseBigDecimalForFloats(1 << 11),
        /**
         * Feature that determines whether to deserialize floating-point numbers as BigDecimal
         * when the target type is double.
         * When enabled, double values will be represented with higher precision using BigDecimal.
         *
         * <p>By default, this feature is disabled, meaning that standard double precision is used.</p>
         *
         * @since 2.0.0
         */
        UseBigDecimalForDoubles(1 << 12),
        /**
         * Feature that determines whether to throw an exception when an enum value in JSON does not
         * match any of the defined enum constants.
         * When enabled, an exception will be thrown if an unknown enum value is encountered.
         *
         * <p>By default, this feature is disabled, meaning that unknown enum values are ignored.</p>
         *
         * @since 2.0.0
         */
        ErrorOnEnumNotMatch(1 << 13),
        /**
         * Feature that determines whether to trim whitespace from string values during deserialization.
         * When enabled, leading and trailing whitespace will be removed from string values.
         *
         * <p>By default, this feature is disabled, meaning that string values are not trimmed.</p>
         *
         * @since 2.0.0
         */
        TrimString(MASK_TRIM_STRING),
        /**
         * Feature that determines whether to throw an exception when autoType is not supported.
         * When enabled, an exception will be thrown if autoType functionality is not available.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.0
         */
        ErrorOnNotSupportAutoType(1 << 15),
        /**
         * Feature that determines how to handle duplicate keys in JSON objects.
         * When enabled, duplicate keys will be stored as arrays rather than overwriting previous values.
         *
         * <p>By default, this feature is disabled, meaning that duplicate keys overwrite previous values.</p>
         *
         * @since 2.0.0
         */
        DuplicateKeyValueAsArray(1 << 16),
        /**
         * Feature that determines whether to allow unquoted field names in JSON.
         * When enabled, field names in JSON objects do not need to be enclosed in quotes.
         *
         * <p>By default, this feature is disabled, meaning that field names must be quoted.</p>
         *
         * @since 2.0.0
         */
        AllowUnQuotedFieldNames(MASK_ALLOW_UN_QUOTED_FIELD_NAMES),
        /**
         * Feature that determines whether to treat non-string keys as strings during deserialization.
         * When enabled, keys in JSON objects that are not strings will be converted to string representation.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.0
         */
        NonStringKeyAsString(1 << 18),
        /**
         * Feature that determines whether to treat Base64-encoded strings as byte arrays during deserialization.
         * When enabled, strings that contain Base64-encoded data will be automatically decoded to byte arrays.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.13
         */
        Base64StringAsByteArray(1 << 19),
        /**
         * Feature that determines whether to ignore checking for resource cleanup.
         * When enabled, the deserializer will not perform checks to ensure proper resource cleanup.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.16
         */
        IgnoreCheckClose(1 << 20),
        /**
         * Feature that determines whether to throw an exception when null values are encountered
         * for primitive types during deserialization.
         * When enabled, an exception will be thrown if a null value is found for a primitive type field.
         *
         * <p>By default, this feature is disabled, meaning that primitive types are initialized with default values.</p>
         *
         * @since 2.0.20
         */
        ErrorOnNullForPrimitives(1 << 21),
        /**
         * Feature that determines whether to return null on error during deserialization.
         * When enabled, errors during deserialization will result in null values rather than exceptions.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.20
         */
        NullOnError(1 << 22),
        /**
         * Feature that determines whether to ignore autoType mismatches during deserialization.
         * When enabled, mismatches between expected and actual types in autoType scenarios will be ignored.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.21
         */
        IgnoreAutoTypeNotMatch(1 << 23),
        /**
         * Feature that determines whether to cast non-zero numbers to boolean true during deserialization.
         * When enabled, any non-zero numeric value will be treated as true when converting to boolean.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.24
         */
        NonZeroNumberCastToBooleanAsTrue(1 << 24),
        /**
         * Feature that determines whether to ignore null property values during deserialization.
         * When enabled, properties with null values in JSON will be ignored rather than set to null.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.40
         */
        IgnoreNullPropertyValue(1 << 25),
        /**
         * Feature that determines whether to throw an exception when unknown properties are encountered
         * during deserialization.
         * When enabled, an exception will be thrown if JSON contains properties that do not exist in the target class.
         *
         * <p>By default, this feature is disabled, meaning that unknown properties are ignored.</p>
         *
         * @since 2.0.42
         */
        ErrorOnUnknownProperties(1 << 26),
        /**
         * Feature that determines whether to convert empty strings to null values during deserialization.
         * When enabled, empty string values ("") in JSON will be converted to null values.
         *
         * <p>By default, this feature is disabled, meaning that empty strings are preserved as empty strings.</p>
         *
         * @since 2.0.48
         */
        EmptyStringAsNull(MASK_EMPTY_STRING_AS_NULL),
        /**
         * Feature that determines whether to avoid throwing exceptions on number overflow during deserialization.
         * When enabled, numeric overflow conditions will not cause exceptions to be thrown.
         *
         * <p>By default, this feature is disabled, meaning that number overflow will cause exceptions.</p>
         *
         * @since 2.0.48
         */
        NonErrorOnNumberOverflow(1 << 28),
        /**
         * Feature that determines whether JSON integral (non-floating-point)
         * numbers are to be deserialized into {@link java.math.BigInteger}s
         * if only generic type description (either {@link Object} or
         * {@link Number}, or within untyped {@link java.util.Map}
         * or {@link java.util.Collection} context) is available.
         * If enabled such values will be deserialized as
         * {@link java.math.BigInteger}s;
         * if disabled, will be deserialized as "smallest" available type,
         * which is either {@link Integer}, {@link Long} or
         * {@link java.math.BigInteger}, depending on number of digits.
         * <p>
         * Feature is disabled by default, meaning that "untyped" integral
         * numbers will by default be deserialized using whatever
         * is the most compact integral type, to optimize efficiency.
         * @since 2.0.51
         */
        UseBigIntegerForInts(1 << 29),
        /**
         *  Feature that determines how "small" JSON integral (non-floating-point)
         *  numbers -- ones that fit in 32-bit signed integer (`int`) -- are bound
         *  when target type is loosely typed as {@link Object} or {@link Number}
         *  (or within untyped {@link java.util.Map} or {@link java.util.Collection} context).
         *  If enabled, such values will be deserialized as {@link java.lang.Long};
         *  if disabled, they will be deserialized as "smallest" available type,
         *  {@link Integer}.
         * <p>
         *  Note: if {@link #UseBigIntegerForInts} is enabled, it has precedence
         *  over this setting, forcing use of {@link java.math.BigInteger} for all
         *  integral values.
         * <p>
         *  Feature is disabled by default, meaning that "untyped" integral
         *  numbers will by default be deserialized using {@link java.lang.Integer}
         *  if value fits.
         *
         *  @since 2.0.51
         */
        UseLongForInts(1 << 30),
        /**
         * Feature that disables the support for single quote.
         * When enabled, single quotes are not allowed as string delimiters in JSON.
         *
         * <p>By default, this feature is disabled, meaning that single quotes are supported.</p>
         *
         * @since 2.0.53
         */
        DisableSingleQuote(MASK_DISABLE_SINGLE_QUOTE),
        /**
         * Feature that determines whether to deserialize decimal numbers as double values.
         * When enabled, decimal values will be represented as double precision floating-point numbers.
         *
         * <p>By default, this feature is disabled.</p>
         *
         * @since 2.0.53
         */
        UseDoubleForDecimals(1L << 32L),
        /**
         * Feature that disables reference detection during deserialization.
         * When enabled, JSON references (such as those using $ref) will not be processed.
         *
         * <p>By default, this feature is disabled, meaning that reference detection is enabled.</p>
         *
         * @since 2.0.56
         */
        DisableReferenceDetect(MASK_DISABLE_REFERENCE_DETECT),
        /**
         * Feature that determines whether to unwrap single-element string arrays to scalar values.
         * When enabled, JSON arrays containing a single string element will be
         * unwrapped to just that string value rather than returning the array.
         * For example, ["value"] would be returned as "value".
         * @since 2.0.60
         */
        DisableStringArrayUnwrapping(1L << 34L);

        public final long mask;

        Feature(long mask) {
            this.mask = mask;
        }

        /**
         * Combines the masks of the specified features into a single bitmask.
         *
         * @param features The features to combine
         * @return A bitmask representing the combined features, or 0 if features is null
         */
        public static long of(Feature[] features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Checks if this feature is enabled in the specified features bitmask.
         *
         * @param features The features bitmask to check
         * @return true if this feature is enabled, false otherwise
         */
        public boolean isEnabled(long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Checks if the specified feature is enabled in the given features bitmask.
         *
         * @param features The features bitmask to check
         * @param feature The feature to check for
         * @return true if the specified feature is enabled, false otherwise
         */
        public static boolean isEnabled(long features, Feature feature) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ResolveTask {

        final FieldReader fieldReader;

        final Object object;

        final Object name;

        final JSONPath reference;

        ResolveTask(FieldReader fieldReader, Object object, Object name, JSONPath reference) {
            this.fieldReader = fieldReader;
            this.object = object;
            this.name = name;
            this.reference = reference;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public SavePoint mark() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reset(SavePoint savePoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final boolean checkNameBegin(int quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final JSONException notSupportName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final JSONException valueError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final JSONException error(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final JSONException error(String message, int ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final JSONException error(String message, Exception cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final JSONException error() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final JSONException error(int offset, int ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONException syntaxError(int ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONException syntaxError(int offset, int ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONException numberError(int offset, int ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JSONException numberError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final String info() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String info(String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isFirstIdentifier(int ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class SavePoint {

        protected final int offset;

        protected final int current;

        protected SavePoint(int offset, int current) {
            this.offset = offset;
            this.current = current;
        }
    }

    static final class BigIntegerCreator implements BiFunction<Integer, int[], BigInteger> {

        static final BiFunction<Integer, int[], BigInteger> BIG_INTEGER_CREATOR;

        static {
            BiFunction<Integer, int[], BigInteger> bigIntegerCreator = null;
            if (!ANDROID && !GRAAL) {
                try {
                    MethodHandles.Lookup caller = JDKUtils.trustedLookup(BigInteger.class);
                    MethodHandle handle = caller.findConstructor(BigInteger.class, MethodType.methodType(void.class, int.class, int[].class));
                    CallSite callSite = LambdaMetafactory.metafactory(caller, "apply", MethodType.methodType(BiFunction.class), handle.type().generic(), handle, MethodType.methodType(BigInteger.class, Integer.class, int[].class));
                    bigIntegerCreator = (BiFunction<Integer, int[], BigInteger>) callSite.getTarget().invokeExact();
                } catch (Throwable ignored) {
                    // ignored
                }
            }
            if (bigIntegerCreator == null) {
                bigIntegerCreator = new BigIntegerCreator();
            }
            BIG_INTEGER_CREATOR = bigIntegerCreator;
        }

        @Override
        public BigInteger apply(Integer integer, int[] mag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Gets an ObjectReader for the specified type hash, expected class, and features.
     * This method handles auto-type detection and applies any configured auto-type before handlers.
     *
     * @param typeHash The hash code of the type
     * @param expectClass The expected class
     * @param features Additional features to consider
     * @return An ObjectReader for the specified type, or null if not found
     */
    public ObjectReader getObjectReaderAutoType(long typeHash, Class expectClass, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final String readStringNotMatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String stringValue(String str, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected final long readFieldNameHashCodeError(int nameBegin, int ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
