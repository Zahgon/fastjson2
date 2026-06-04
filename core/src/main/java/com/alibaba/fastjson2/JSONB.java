package com.alibaba.fastjson2;

import com.alibaba.fastjson2.filter.Filter;
import com.alibaba.fastjson2.internal.trove.map.hash.TLongIntHashMap;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderBean;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.*;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.util.*;
import static com.alibaba.fastjson2.JSONB.Constants.*;
import static com.alibaba.fastjson2.JSONFactory.*;
import static com.alibaba.fastjson2.JSONWriter.*;
import static com.alibaba.fastjson2.JSONWriter.Feature.*;
import static com.alibaba.fastjson2.util.IOUtils.*;
import static com.alibaba.fastjson2.util.JDKUtils.*;

/**
 * This is the main entry point for using fastjson2 binary format (JSONB) API.
 * JSONB is a high-performance binary serialization format that is more compact and faster than JSON text format.
 *
 * <p>JSONB binary format specification:
 * <pre>
 * x90          # type_char int
 * x91          # binary len_int32 bytes
 * x92          # type [str] symbol_int32 jsonb
 * x93          # reference
 *
 * x94 - xa3    # array_0 - array_15
 * xa4          # array len_int32 item*
 *
 * xa5          # object_end
 * xa6          # object_start
 *
 * xa7          # local time b0 b1 b2
 * xa8          # local datetime b0 b1 b2 b3 b4 b5 b6
 * xa9          # local date b0 b1 b2 b3
 * xab          # timestamp millis b0 b1 b2 b3 b4 b5 b6 b7
 * xac          # timestamp seconds b0 b1 b2 b3
 * xad          # timestamp minutes b0 b1 b2 b3
 * xae          # timestamp b0 b1 b2 b3 b4 b5 b6 b7 nano_int32
 *
 * xaf          # null
 * xb0          # boolean false
 * xb1          # boolean true
 * xb2          # double 0
 * xb3          # double 1
 * xb4          # double_long
 * xb5          # double
 * xb6          # float_int
 * xb7          # float
 * xb8          # decimal_long
 * xb9          # decimal
 * xba          # bigint_long
 * xbb          # bigint
 * xbc          # short
 * xbd          # byte
 * xbe          # long
 * xbf          # long encoded as 32-bit int
 * xc0 - xc7    # three-octet compact long (-x40000 to x3ffff)
 * xc8 - xd7    # two-octet compact long (-x800 to x7ff, xd0 is 0)
 * xd8 - xef    # one-octet compact long (-x8 to xf, e0 is 0)
 *
 * xf0 - xff    # one-octet compact int
 * x00 - x2f    # one-octet compact int
 *
 * x30 - x3f    # two-octet compact int (-x800 to x7ff)
 * x40 - x47    # three-octet compact int (-x40000 to x3ffff)
 * x48          # 32-bit signed integer ('I')
 *
 * x49 - x78    # ascii string length 0-47
 * x79          # ascii-8 string variable-length
 * x7a          # utf-8 string variable-length
 * x7b          # utf-16 string variable-length
 * x7c          # utf-16LE string variable-length
 * x7d          # utf-16BE string variable-length
 * x7e          # gb18030 string variable-length
 * x7f          # symbol
 * </pre>
 *
 * <p>Example usage:
 * <pre>
 * // 1. Convert object to JSONB bytes
 * User user = new User(1L, "John", 30);
 * byte[] jsonbBytes = JSONB.toBytes(user);
 *
 * // 2. Parse JSONB bytes to object
 * User parsedUser = JSONB.parseObject(jsonbBytes, User.class);
 *
 * // 3. Convert primitive values to JSONB bytes
 * byte[] intBytes = JSONB.toBytes(123);
 * byte[] strBytes = JSONB.toBytes("Hello World");
 * byte[] boolBytes = JSONB.toBytes(true);
 *
 * // 4. Parse JSONB bytes with features
 * User user = JSONB.parseObject(jsonbBytes, User.class, JSONReader.Feature.FieldBased);
 *
 * // 5. Convert JSONB bytes to JSON string for debugging
 * String jsonString = JSONB.toJSONString(jsonbBytes);
 *
 * // 6. Parse JSONB bytes to JSONObject
 * JSONObject jsonObject = JSONB.parseObject(jsonbBytes);
 *
 * // 7. Parse JSONB bytes to JSONArray
 * JSONArray jsonArray = JSONB.parseArray(jsonbBytes);
 *
 * // 8. Parse JSONB bytes to List
 * List&lt;User&gt; userList = JSONB.parseArray(jsonbBytes, User.class);
 * </pre>
 *
 * @since 2.0.0
 */
public interface JSONB {

    /**
     * Dumps the JSONB bytes to standard output for debugging purposes
     *
     * @param jsonbBytes the JSONB bytes to dump
     */
    static void dump(byte[] jsonbBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Dumps the JSONB bytes to standard output for debugging purposes with a symbol table
     *
     * @param jsonbBytes the JSONB bytes to dump
     * @param symbolTable the symbol table to use
     */
    static void dump(byte[] jsonbBytes, SymbolTable symbolTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Constants for JSONB binary format specification
     *
     * @since 2.0.0
     */
    interface Constants {

        /**
         * Binary character type int
         */
        // 0x90
        byte BC_CHAR = -112;

        /**
         * Binary data with length
         */
        // 0x91
        byte BC_BINARY = -111;

        /**
         * Typed object with symbol
         */
        // 0x92
        byte BC_TYPED_ANY = -110;

        /**
         * Reference to previously serialized object
         */
        // 0x93
        byte BC_REFERENCE = -109;

        /**
         * Fixed array length
         */
        int ARRAY_FIX_LEN = 15;

        /**
         * Fixed array with 0 elements
         */
        // 0x94
        byte BC_ARRAY_FIX_0 = -108;

        /**
         * Minimum fixed array marker
         */
        byte BC_ARRAY_FIX_MIN = BC_ARRAY_FIX_0;

        /**
         * Maximum fixed array marker
         */
        // -105
        byte BC_ARRAY_FIX_MAX = BC_ARRAY_FIX_MIN + ARRAY_FIX_LEN;

        /**
         * Variable length array
         */
        // 0xa4 len_int32 item*
        byte BC_ARRAY = -92;

        /**
         * Object end marker
         */
        // 0xa5
        byte BC_OBJECT_END = -91;

        /**
         * Object start marker
         */
        // 0xa6
        byte BC_OBJECT = -90;

        /**
         * Local time
         */
        // 0xa7 b0 b1 b2 nano_int32
        byte BC_LOCAL_TIME = -89;

        /**
         * Local datetime
         */
        // 0xa8 b0 b1 b2 b3 b4 b5 b6 nano_int32
        byte BC_LOCAL_DATETIME = -88;

        /**
         * Local date
         */
        // 0xa9 b0 b1 b2 b3
        byte BC_LOCAL_DATE = -87;

        /**
         * Timestamp with timezone
         */
        // 0xaa b0 b1 b2 b3 b4 b5 b6 b7 str_zone
        byte BC_TIMESTAMP_WITH_TIMEZONE = -86;

        /**
         * Timestamp in milliseconds
         */
        // 0xab b0 b1 b2 b3 b4 b5 b6 b7
        byte BC_TIMESTAMP_MILLIS = -85;

        /**
         * Timestamp in seconds
         */
        // 0xac b0 b1 b2 b3
        byte BC_TIMESTAMP_SECONDS = -84;

        /**
         * Timestamp in minutes
         */
        // 0xad b0 b1 b2 b3
        byte BC_TIMESTAMP_MINUTES = -83;

        /**
         * Timestamp
         */
        // 0xae millis_8 + nano_int32
        byte BC_TIMESTAMP = -82;

        /**
         * Null value
         */
        // 0xaf
        byte BC_NULL = -81;

        /**
         * Boolean false
         */
        // 0xb0
        byte BC_FALSE = -80;

        /**
         * Boolean true
         */
        // 0xb1
        byte BC_TRUE = -79;

        /**
         * Double 0
         */
        // 0xb2
        byte BC_DOUBLE_NUM_0 = -78;

        /**
         * Double 1
         */
        // 0xb3
        byte BC_DOUBLE_NUM_1 = -77;

        /**
         * Double as long
         */
        // 0xb4
        byte BC_DOUBLE_LONG = -76;

        /**
         * Double
         */
        // 0xb5
        byte BC_DOUBLE = -75;

        /**
         * Float as int
         */
        // 0xb6
        byte BC_FLOAT_INT = -74;

        /**
         * Float
         */
        // 0xb7
        byte BC_FLOAT = -73;

        /**
         * Decimal as long
         */
        // 0xb8
        byte BC_DECIMAL_LONG = -72;

        /**
         * Decimal
         */
        // 0xb9
        byte BC_DECIMAL = -71;

        /**
         * BigInteger as long
         */
        // 0xba
        byte BC_BIGINT_LONG = -70;

        /**
         * BigInteger
         */
        // 0xbb
        byte BC_BIGINT = -69;

        /**
         * Short
         */
        // 0xbc b0 b1
        byte BC_INT16 = -68;

        /**
         * Byte
         */
        // 0xbd b0
        byte BC_INT8 = -67;

        /**
         * Long
         */
        // 0xbe b0 b1 b2 b3 b4 b5 b6 b7
        byte BC_INT64 = -66;

        /**
         * Long as int
         */
        // 0xbf b0 b1 b2 b3
        byte BC_INT64_INT = -65;

        /**
         * Minimum 3-byte compact long
         */
        // -262144
        int INT64_SHORT_MIN = -0x40000;

        /**
         * Maximum 3-byte compact long
         */
        // 262143
        int INT64_SHORT_MAX = 0x3ffff;

        /**
         * Minimum 2-byte compact long
         */
        // -2048
        int INT64_BYTE_MIN = -0x800;

        /**
         * Maximum 2-byte compact long
         */
        // 2047
        int INT64_BYTE_MAX = 0x7ff;

        /**
         * Minimum 3-byte compact long marker
         */
        // 0xc0
        byte BC_INT64_SHORT_MIN = -64;

        /**
         * Zero 3-byte compact long marker
         */
        //
        byte BC_INT64_SHORT_ZERO = -60;

        /**
         * Maximum 3-byte compact long marker
         */
        // 0xc7
        byte BC_INT64_SHORT_MAX = -57;

        /**
         * Minimum 2-byte compact long marker
         */
        // 0xc8
        byte BC_INT64_BYTE_MIN = -56;

        /**
         * Zero 2-byte compact long marker
         */
        byte BC_INT64_BYTE_ZERO = -48;

        /**
         * Maximum 2-byte compact long marker
         */
        // 0xd7
        byte BC_INT64_BYTE_MAX = -41;

        /**
         * Minimum 1-byte compact long marker
         */
        // 0xd8 -8
        byte BC_INT64_NUM_MIN = -40;

        /**
         * Maximum 1-byte compact long marker
         */
        // 0xef 15
        byte BC_INT64_NUM_MAX = -17;

        /**
         * Minimum 1-byte compact long value
         */
        // -8
        int INT64_NUM_LOW_VALUE = -8;

        /**
         * Maximum 1-byte compact long value
         */
        // 15
        int INT64_NUM_HIGH_VALUE = 15;

        /**
         * Integer 0
         */
        byte BC_INT32_NUM_0 = 0;

        /**
         * Integer 1
         */
        byte BC_INT32_NUM_1 = 1;

        /**
         * Integer 16
         */
        byte BC_INT32_NUM_16 = 16;

        /**
         * Minimum 1-byte compact int
         */
        // 0xf0
        byte BC_INT32_NUM_MIN = -16;

        /**
         * Maximum 1-byte compact int
         */
        // 0x2f
        byte BC_INT32_NUM_MAX = 47;

        /**
         * Minimum 2-byte compact int marker
         */
        // 0x30
        byte BC_INT32_BYTE_MIN = 48;

        /**
         * Zero 2-byte compact int marker
         */
        // 0x38
        byte BC_INT32_BYTE_ZERO = 56;

        /**
         * Maximum 2-byte compact int marker
         */
        // 0x3f
        byte BC_INT32_BYTE_MAX = 63;

        /**
         * Minimum 3-byte compact int marker
         */
        // 0x40
        byte BC_INT32_SHORT_MIN = 64;

        /**
         * Zero 3-byte compact int marker
         */
        byte BC_INT32_SHORT_ZERO = 68;

        /**
         * Maximum 3-byte compact int marker
         */
        // 0x47
        byte BC_INT32_SHORT_MAX = 71;

        /**
         * 32-bit signed integer
         */
        // 0x48
        byte BC_INT32 = 72;

        /**
         * Minimum 2-byte compact int value
         */
        // -2048
        int INT32_BYTE_MIN = -0x800;

        /**
         * Maximum 2-byte compact int value
         */
        // 2047
        int INT32_BYTE_MAX = 0x7ff;

        /**
         * Minimum 3-byte compact int value
         */
        // -262144
        int INT32_SHORT_MIN = -0x40000;

        /**
         * Maximum 3-byte compact int value
         */
        // 262143
        int INT32_SHORT_MAX = 0x3ffff;

        /**
         * ASCII string with 0 characters
         */
        byte BC_STR_ASCII_FIX_0 = 73;

        /**
         * ASCII string with 1 character
         */
        byte BC_STR_ASCII_FIX_1 = 74;

        /**
         * ASCII string with 4 characters
         */
        byte BC_STR_ASCII_FIX_4 = 77;

        /**
         * ASCII string with 5 characters
         */
        byte BC_STR_ASCII_FIX_5 = 78;

        /**
         * ASCII string with 32 characters
         */
        byte BC_STR_ASCII_FIX_32 = 105;

        /**
         * ASCII string with 36 characters
         */
        byte BC_STR_ASCII_FIX_36 = 109;

        /**
         * Fixed ASCII string length
         */
        int STR_ASCII_FIX_LEN = 47;

        /**
         * Minimum fixed ASCII string marker
         */
        // 0x49
        byte BC_STR_ASCII_FIX_MIN = 73;

        /**
         * Maximum fixed ASCII string marker
         */
        // 120 0x78
        byte BC_STR_ASCII_FIX_MAX = BC_STR_ASCII_FIX_MIN + STR_ASCII_FIX_LEN;

        /**
         * Variable length ASCII string
         */
        byte BC_STR_ASCII = 121;

        /**
         * UTF-8 string
         */
        byte BC_STR_UTF8 = 122;

        /**
         * UTF-16 string
         */
        byte BC_STR_UTF16 = 123;

        /**
         * UTF-16LE string
         */
        byte BC_STR_UTF16LE = 124;

        /**
         * UTF-16BE string
         */
        byte BC_STR_UTF16BE = 125;

        /**
         * GB18030 string
         */
        byte BC_STR_GB18030 = 126;

        /**
         * Symbol
         */
        byte BC_SYMBOL = 127;
    }

    /**
     * Converts a boolean value to JSONB bytes
     *
     * @param v the boolean value to convert
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(boolean v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an integer value to JSONB bytes
     *
     * @param i the integer value to convert
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a byte value to JSONB bytes
     *
     * @param i the byte value to convert
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(byte i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a short value to JSONB bytes
     *
     * @param i the short value to convert
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(short i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a long value to JSONB bytes
     *
     * @param i the long value to convert
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(long i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object using the specified context
     *
     * @param jsonbBytes the JSONB bytes to parse
     * @param context the JSON reader context
     * @return the parsed object
     * @since 2.0.46
     */
    static Object parse(byte[] jsonbBytes, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object with specified features
     *
     * @param jsonbBytes the JSONB bytes to parse
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static Object parse(byte[] jsonbBytes, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB from an input stream to an object using the specified context
     *
     * @param in the input stream to parse from
     * @param context the JSON reader context
     * @return the parsed object
     */
    static Object parse(InputStream in, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object with a symbol table and features
     *
     * @param jsonbBytes the JSONB bytes to parse
     * @param symbolTable the symbol table to use
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static Object parse(byte[] jsonbBytes, SymbolTable symbolTable, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to a JSONObject
     *
     * @param jsonbBytes the JSONB bytes to parse
     * @return the parsed JSONObject
     */
    static JSONObject parseObject(byte[] jsonbBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to a JSONObject with specified features
     *
     * @param jsonbBytes the JSONB bytes to parse
     * @param features the JSON reader features to apply
     * @return the parsed JSONObject
     */
    static JSONObject parseObject(byte[] jsonbBytes, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to a JSONObject using the specified context
     *
     * @param in the input stream to parse from
     * @param context the JSON reader context
     * @return the parsed JSONObject
     */
    static JSONObject parseObject(InputStream in, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to a JSONArray
     *
     * @param jsonbBytes the JSONB bytes to parse
     * @return the parsed JSONArray
     */
    static JSONArray parseArray(byte[] jsonbBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB from an input stream to a JSONArray using the specified context
     *
     * @param in the input stream to parse from
     * @param context the JSON reader context
     * @return the parsed JSONArray
     */
    static JSONArray parseArray(InputStream in, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to a list of objects of the specified type
     *
     * @param <T> the type of objects in the list
     * @param jsonbBytes the JSONB bytes to parse
     * @param type the type of objects in the list
     * @return the parsed list of objects
     */
    static <T> List<T> parseArray(byte[] jsonbBytes, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to a list of objects of the specified type with features
     *
     * @param <T> the type of objects in the list
     * @param jsonbBytes the JSONB bytes to parse
     * @param type the type of objects in the list
     * @param features the JSON reader features to apply
     * @return the parsed list of objects
     */
    static <T> List<T> parseArray(byte[] jsonbBytes, Type type, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to a list of objects with specified types
     *
     * @param <T> the type of objects in the list
     * @param jsonbBytes the JSONB bytes to parse
     * @param types the types of objects in the list
     * @return the parsed list of objects
     */
    static <T> List<T> parseArray(byte[] jsonbBytes, Type... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to a list of objects with specified types and features
     *
     * @param <T> the type of objects in the list
     * @param jsonbBytes the JSONB bytes to parse
     * @param types the types of objects in the list
     * @param features the JSON reader features to apply
     * @return the parsed list of objects
     */
    static <T> List<T> parseArray(byte[] jsonbBytes, Type[] types, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object of the specified class
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param objectClass the class of the object to parse to
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object of the specified type
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param objectType the type of the object to parse to
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, Type objectType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object with specified types
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param types the types of the object to parse to
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, Type... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object of the specified type with a symbol table
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param objectType the type of the object to parse to
     * @param symbolTable the symbol table to use
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, Type objectType, SymbolTable symbolTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object of the specified type with a symbol table and features
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param objectType the type of the object to parse to
     * @param symbolTable the symbol table to use
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, Type objectType, SymbolTable symbolTable, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object of the specified class with a filter and features
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param objectClass the class of the object to parse to
     * @param filter the filter to apply
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, Class<T> objectClass, Filter filter, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object of the specified type with a symbol table, filters and features
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param objectType the type of the object to parse to
     * @param symbolTable the symbol table to use
     * @param filters the filters to apply
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, Type objectType, SymbolTable symbolTable, Filter[] filters, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a deep copy of the specified object
     *
     * @param <T> the type of the object
     * @param object the object to copy
     * @param features the JSON writer features to apply
     * @return a deep copy of the object
     * @since 2.0.30
     */
    static <T> T copy(T object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object of the specified type reference
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param typeReference the type reference of the object to parse to
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, TypeReference typeReference, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB from an input stream to an object of the specified class
     *
     * @param <T> the type of the object
     * @param in the input stream to parse from
     * @param objectClass the class of the object to parse to
     * @param features the JSON reader features to apply
     * @return the parsed object
     * @throws IOException if an I/O error occurs
     * @since 2.0.30
     */
    static <T> T parseObject(InputStream in, Class objectClass, JSONReader.Feature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB from an input stream to an object of the specified type
     *
     * @param <T> the type of the object
     * @param in the input stream to parse from
     * @param objectType the type of the object to parse to
     * @param features the JSON reader features to apply
     * @return the parsed object
     * @throws IOException if an I/O error occurs
     * @since 2.0.30
     */
    static <T> T parseObject(InputStream in, Type objectType, JSONReader.Feature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB from an input stream to an object of the specified type using the specified context
     *
     * @param <T> the type of the object
     * @param in the input stream to parse from
     * @param objectType the type of the object to parse to
     * @param context the JSON reader context
     * @return the parsed object
     * @since 2.0.30
     */
    static <T> T parseObject(InputStream in, Type objectType, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB from an input stream to an object of the specified class using the specified context
     *
     * @param <T> the type of the object
     * @param in the input stream to parse from
     * @param objectClass the class of the object to parse to
     * @param context the JSON reader context
     * @return the parsed object
     * @since 2.0.30
     */
    static <T> T parseObject(InputStream in, Class objectClass, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB from an input stream with specified length to an object of the specified type using the specified context
     *
     * @param <T> the type of the object
     * @param in the input stream to parse from
     * @param length the length of data to read
     * @param objectType the type of the object to parse to
     * @param context the JSON reader context
     * @return the parsed object
     * @throws IOException if an I/O error occurs
     */
    static <T> T parseObject(InputStream in, int length, Type objectType, JSONReader.Context context) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB from an input stream with specified length to an object of the specified type with features
     *
     * @param <T> the type of the object
     * @param in the input stream to parse from
     * @param length the length of data to read
     * @param objectType the type of the object to parse to
     * @param features the JSON reader features to apply
     * @return the parsed object
     * @throws IOException if an I/O error occurs
     */
    static <T> T parseObject(InputStream in, int length, Type objectType, JSONReader.Feature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object of the specified class with features
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param objectClass the class of the object to parse to
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, Class<T> objectClass, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object of the specified class using the specified context
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param objectClass the class of the object to parse to
     * @param context the JSON reader context
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, Class<T> objectClass, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes to an object of the specified type with features
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param objectClass the type of the object to parse to
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, Type objectClass, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes with offset and length to an object of the specified class
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param off the offset in the byte array
     * @param len the length of data to parse
     * @param objectClass the class of the object to parse to
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, int off, int len, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes with offset and length to an object of the specified type
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param off the offset in the byte array
     * @param len the length of data to parse
     * @param type the type of the object to parse to
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, int off, int len, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes with offset and length to an object of the specified class with features
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param off the offset in the byte array
     * @param len the length of data to parse
     * @param objectClass the class of the object to parse to
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, int off, int len, Class<T> objectClass, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes with offset and length to an object of the specified type using the specified context
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param off the offset in the byte array
     * @param len the length of data to parse
     * @param objectType the type of the object to parse to
     * @param context the JSON reader context
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, int off, int len, Type objectType, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes with offset and length to an object of the specified type with features
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param off the offset in the byte array
     * @param len the length of data to parse
     * @param objectType the type of the object to parse to
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, int off, int len, Type objectType, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes with offset and length to an object of the specified class with a symbol table
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param off the offset in the byte array
     * @param len the length of data to parse
     * @param objectClass the class of the object to parse to
     * @param symbolTable the symbol table to use
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, int off, int len, Class<T> objectClass, SymbolTable symbolTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes with offset and length to an object of the specified type with a symbol table
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param off the offset in the byte array
     * @param len the length of data to parse
     * @param objectClass the type of the object to parse to
     * @param symbolTable the symbol table to use
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, int off, int len, Type objectClass, SymbolTable symbolTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes with offset and length to an object of the specified class with a symbol table and features
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param off the offset in the byte array
     * @param len the length of data to parse
     * @param objectClass the class of the object to parse to
     * @param symbolTable the symbol table to use
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, int off, int len, Class<T> objectClass, SymbolTable symbolTable, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSONB bytes with offset and length to an object of the specified type with a symbol table and features
     *
     * @param <T> the type of the object
     * @param jsonbBytes the JSONB bytes to parse
     * @param off the offset in the byte array
     * @param len the length of data to parse
     * @param objectClass the type of the object to parse to
     * @param symbolTable the symbol table to use
     * @param features the JSON reader features to apply
     * @return the parsed object
     */
    static <T> T parseObject(byte[] jsonbBytes, int off, int len, Type objectClass, SymbolTable symbolTable, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a string to JSONB bytes
     *
     * @param str the string to convert
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a string to JSONB bytes with specified charset
     *
     * @param str the string to convert
     * @param charset the charset to use
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(String str, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an object to JSONB bytes
     *
     * @param object the object to convert
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an object to JSONB bytes with specified context
     *
     * @param object the object to convert
     * @param context the JSON writer context
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(Object object, JSONWriter.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an object to JSONB bytes with a symbol table
     *
     * @param object the object to convert
     * @param symbolTable the symbol table to use
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(Object object, SymbolTable symbolTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an object to JSONB bytes with a symbol table and features
     *
     * @param object the object to convert
     * @param symbolTable the symbol table to use
     * @param features the JSON writer features to apply
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(Object object, SymbolTable symbolTable, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an object to JSONB bytes with specified context, symbol table and features
     *
     * @param object the object to convert
     * @param context the JSON writer context
     * @param symbolTable the symbol table to use
     * @param features the JSON writer features to apply
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(Object object, JSONWriter.Context context, SymbolTable symbolTable, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an object to JSONB bytes with a symbol table, filters and features
     *
     * @param object the object to convert
     * @param symbolTable the symbol table to use
     * @param filters the filters to apply
     * @param features the JSON writer features to apply
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(Object object, SymbolTable symbolTable, Filter[] filters, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an object to JSONB bytes with specified features
     *
     * @param object the object to convert
     * @param features the JSON writer features to apply
     * @return the JSONB bytes representation
     */
    static byte[] toBytes(Object object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a symbol table with the specified names
     *
     * @param names the names to include in the symbol table
     * @return the created symbol table
     */
    static SymbolTable symbolTable(String... names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts JSONB bytes to a JSON string
     *
     * @param jsonbBytes the JSONB bytes to convert
     * @return the JSON string representation
     */
    static String toJSONString(byte[] jsonbBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts JSONB bytes to a JSON string
     *
     * @param jsonbBytes the JSONB bytes to convert
     * @param raw whether to use raw format
     * @return the JSON string representation
     * @since 2.0.28
     */
    static String toJSONString(byte[] jsonbBytes, boolean raw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts JSONB bytes to a JSON string with a symbol table
     *
     * @param jsonbBytes the JSONB bytes to convert
     * @param symbolTable the symbol table to use
     * @return the JSON string representation
     */
    static String toJSONString(byte[] jsonbBytes, SymbolTable symbolTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts JSONB bytes to a JSON string with a symbol table
     *
     * @param jsonbBytes the JSONB bytes to convert
     * @param symbolTable the symbol table to use
     * @param raw whether to use raw format
     * @return the JSON string representation
     */
    static String toJSONString(byte[] jsonbBytes, SymbolTable symbolTable, boolean raw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an object to an output stream as JSONB bytes
     *
     * @param out the output stream to write to
     * @param object the object to write
     * @param features the JSON writer features to apply
     * @return the number of bytes written
     */
    static int writeTo(OutputStream out, Object object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a JSON string to JSONB bytes
     *
     * @param str the JSON string to convert
     * @return the JSONB bytes representation
     */
    static byte[] fromJSONString(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts JSON bytes to JSONB bytes
     *
     * @param jsonUtf8Bytes the JSON bytes to convert
     * @return the JSONB bytes representation
     */
    static byte[] fromJSONBytes(byte[] jsonUtf8Bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the type name for the specified type byte
     *
     * @param type the type byte
     * @return the type name
     */
    static String typeName(byte type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified type is an int32 type
     *
     * @param type the type to check
     * @return true if the type is an int32 type, false otherwise
     */
    static boolean isInt32(int type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified type is an int32 number type
     *
     * @param type the type to check
     * @return true if the type is an int32 number type, false otherwise
     */
    static boolean isInt32Num(int type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified type is an int32 byte type
     *
     * @param type the type to check
     * @return true if the type is an int32 byte type, false otherwise
     */
    static boolean isInt32Byte(int type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified type is an int32 short type
     *
     * @param type the type to check
     * @return true if the type is an int32 short type, false otherwise
     */
    static boolean isInt32Short(int type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified type is an int64 number type
     *
     * @param type the type to check
     * @return true if the type is an int64 number type, false otherwise
     */
    static boolean isInt64Num(int type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified type is an int64 byte type
     *
     * @param type the type to check
     * @return true if the type is an int64 byte type, false otherwise
     */
    static boolean isInt64Byte(int type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified type is an int64 short type
     *
     * @param type the type to check
     * @return true if the type is an int64 short type, false otherwise
     */
    static boolean isInt64Short(int type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified integer value can be represented as an int32 byte value
     *
     * @param i the integer value to check
     * @return true if the value can be represented as an int32 byte value, false otherwise
     */
    static boolean isInt32ByteValue(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified integer value is within the int32 byte value range
     *
     * @param i the integer value to check
     * @return true if the value is within the int32 byte value range, false otherwise
     */
    static boolean isInt32ByteValue1(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * IO utility methods for JSONB serialization
     */
    interface IO {

        /**
         * Calculates the capacity needed for an enum
         *
         * @param e the enum value
         * @param features the features to apply
         * @return the capacity needed
         */
        static int enumCapacity(Enum e, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes an enum value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param e the enum value to write
         * @param features the features to apply
         * @return the new offset
         */
        static int writeEnum(byte[] bytes, int off, Enum e, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a Boolean value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the Boolean value to write
         * @return the new offset
         */
        static int writeBoolean(byte[] bytes, int off, Boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a boolean value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the boolean value to write
         * @return the new offset
         */
        static int writeBoolean(byte[] bytes, int off, boolean value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a boolean array to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param values the boolean array to write
         * @return the new offset
         */
        static int writeBoolean(byte[] bytes, int off, boolean[] values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a Float value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the Float value to write
         * @param features the features to apply
         * @return the new offset
         */
        static int writeFloat(byte[] bytes, int off, Float value, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a float array to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param values the float array to write
         * @return the new offset
         */
        static int writeFloat(byte[] bytes, int off, float[] values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a float value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the float value to write
         * @return the new offset
         */
        static int writeFloat(byte[] bytes, int off, float value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a Double value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the Double value to write
         * @param features the features to apply
         * @return the new offset
         */
        static int writeDouble(byte[] bytes, int off, Double value, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a double value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the double value to write
         * @return the new offset
         */
        static int writeDouble(byte[] bytes, int off, double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a double array to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param values the double array to write
         * @return the new offset
         */
        static int writeDouble(byte[] bytes, int off, double[] values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a Byte value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param val the Byte value to write
         * @param features the features to apply
         * @return the new offset
         */
        static int writeInt8(byte[] bytes, int off, Byte val, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a byte value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param val the byte value to write
         * @return the new offset
         */
        static int writeInt8(byte[] bytes, int off, byte val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a Short value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param val the Short value to write
         * @param features the features to apply
         * @return the new offset
         */
        static int writeInt16(byte[] bytes, int off, Short val, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a short value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param val the short value to write
         * @return the new offset
         */
        static int writeInt16(byte[] bytes, int off, short val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes an Integer value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the Integer value to write
         * @param features the features to apply
         * @return the new offset
         */
        static int writeInt32(byte[] bytes, int off, Integer value, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a string with a symbol table to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param str the string to write
         * @param symbolTable the symbol table to use
         * @return the new offset
         */
        static int writeSymbol(byte[] bytes, int off, String str, SymbolTable symbolTable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a symbol to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param symbol the symbol to write
         * @return the new offset
         */
        static int writeSymbol(byte[] bytes, int off, int symbol) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Checks and writes a type name to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param object the object to check
         * @param fieldClass the field class
         * @param jsonWriter the JSON writer
         * @return the new offset
         */
        static int checkAndWriteTypeName(byte[] bytes, int off, Object object, Class<?> fieldClass, JSONWriter jsonWriter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a type name to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param typeName the type name to write
         * @param jsonWriter the JSON writer
         * @return the new offset
         */
        static int writeTypeName(byte[] bytes, int off, String typeName, JSONWriter jsonWriter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes an integer value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the integer value to write
         * @return the new offset
         */
        static int writeInt32(byte[] bytes, int off, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a collection of Long values to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param values the collection of Long values to write
         * @param features the features to apply
         * @return the new offset
         */
        static int writeInt64(byte[] bytes, int off, Collection<Long> values, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a Long value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the Long value to write
         * @param features the features to apply
         * @return the new offset
         */
        static int writeInt64(byte[] bytes, int off, Long value, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a long value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the long value to write
         * @return the new offset
         */
        static int writeInt64(byte[] bytes, int off, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Starts an array in a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param size the size of the array
         * @return the new offset
         */
        static int startArray(byte[] bytes, int off, int size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a collection of strings to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param strings the collection of strings to write
         * @param features the features to apply
         * @return the new offset
         */
        static int writeString(byte[] bytes, int off, Collection<String> strings, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a string array to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param strings the string array to write
         * @param features the features to apply
         * @return the new offset
         */
        static int writeString(byte[] bytes, int off, String[] strings, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a string to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param str the string to write
         * @return the new offset
         */
        static int writeString(byte[] bytes, int off, String str) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a UTF-16 string to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the UTF-16 byte array to write
         * @return the new offset
         */
        static int writeStringUTF16(byte[] bytes, int off, byte[] value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a Latin-1 string to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the Latin-1 byte array to write
         * @return the new offset
         */
        static int writeStringLatin1(byte[] bytes, int off, byte[] value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Calculates the capacity needed for a collection of strings
         *
         * @param strings the collection of strings
         * @return the capacity needed
         */
        static int stringCapacity(Collection<String> strings) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Calculates the capacity needed for a string array
         *
         * @param strings the string array
         * @return the capacity needed
         */
        static int stringCapacity(String[] strings) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Calculates the capacity needed for a collection of Long values
         *
         * @param values the collection of Long values
         * @return the capacity needed
         */
        static int int64Capacity(Collection<Long> values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Calculates the capacity needed for a string
         *
         * @param str the string
         * @return the capacity needed
         */
        static int stringCapacity(String str) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Puts a small string size to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param val the size value to write
         * @return the new offset
         */
        static int putStringSizeSmall(byte[] bytes, int off, int val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Puts a large string size to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param strlen the size value to write
         * @return the new offset
         */
        static int putStringSizeLarge(byte[] bytes, int off, int strlen) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a character array to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param chars the character array to write
         * @return the new offset
         */
        static int writeString(byte[] bytes, int off, char[] chars) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a character array with offset and length to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param chars the character array to write
         * @param coff the offset in the character array
         * @param strlen the length of characters to write
         * @return the new offset
         */
        static int writeString(byte[] bytes, int off, char[] chars, int coff, int strlen) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a Latin-1 character array to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param chars the character array to write
         * @param coff the offset in the character array
         * @param strlen the length of characters to write
         * @return the new offset
         */
        static int writeStringLatin1(byte[] bytes, int off, char[] chars, int coff, int strlen) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a UTF-8 character array to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param chars the character array to write
         * @param coff the offset in the character array
         * @param strlen the length of characters to write
         * @return the new offset
         */
        static int writeUTF8(byte[] bytes, int off, char[] chars, int coff, int strlen) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Calculates the size needed for an integer value
         *
         * @param i the integer value
         * @return the size needed
         */
        static int sizeOfInt(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a UUID value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the UUID value to write
         * @return the new offset
         */
        static int writeUUID(byte[] bytes, int off, UUID value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes an Instant value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the Instant value to write
         * @return the new offset
         */
        static int writeInstant(byte[] bytes, int off, Instant value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a LocalDate value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the LocalDate value to write
         * @return the new offset
         */
        static int writeLocalDate(byte[] bytes, int off, LocalDate value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a LocalTime value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the LocalTime value to write
         * @return the new offset
         */
        static int writeLocalTime(byte[] bytes, int off, LocalTime value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a LocalDateTime value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the LocalDateTime value to write
         * @return the new offset
         */
        static int writeLocalDateTime(byte[] bytes, int off, LocalDateTime value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes an OffsetDateTime value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the OffsetDateTime value to write
         * @return the new offset
         */
        static int writeOffsetDateTime(byte[] bytes, int off, OffsetDateTime value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes an OffsetTime value to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param value the OffsetTime value to write
         * @return the new offset
         */
        static int writeOffsetTime(byte[] bytes, int off, OffsetTime value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a reference to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param path the reference path
         * @param jsonWriter the JSON writer
         * @return the new offset
         */
        static int writeReference(byte[] bytes, int off, String path, JSONWriter jsonWriter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Writes a raw name to a byte array
         *
         * @param bytes the byte array to write to
         * @param off the offset in the byte array
         * @param name the name byte array to write
         * @param nameHash the name hash
         * @param jsonWriter the JSON writer
         * @return the new offset
         */
        static int writeNameRaw(byte[] bytes, int off, byte[] name, long nameHash, JSONWriter jsonWriter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
