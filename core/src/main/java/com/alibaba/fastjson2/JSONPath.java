package com.alibaba.fastjson2;

import com.alibaba.fastjson2.reader.*;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.time.ZoneId;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * Represents a JSONPath expression for querying and manipulating JSON data.
 *
 * <p>JSONPath is a query language for JSON, similar to XPath for XML.
 * It allows you to select and extract data from a JSON document.
 *
 * <p>Example usage:
 * <pre>{@code
 * // Parse JSON string and extract value using JSONPath
 * String json = "{\"name\":\"John\", \"age\":30, \"city\":\"New York\"}";
 * Object result = JSONPath.extract(json, "$.name");
 * // result = "John"
 *
 * // Evaluate JSONPath on an object
 * Map<String, Object> map = new HashMap<>();
 * map.put("name", "John");
 * map.put("age", 30);
 * Object result = JSONPath.eval(map, "$.name");
 * // result = "John"
 *
 * // Set value using JSONPath
 * JSONPath.set(map, "$.name", "Jane");
 * // map.get("name") = "Jane"
 *
 * // Remove value using JSONPath
 * JSONPath.remove(map, "$.age");
 * // map.size() = 1 (age field removed)
 *
 * // Check if path exists
 * boolean exists = JSONPath.contains(map, "$.name");
 * // exists = true
 * }</pre>
 *
 * <p>Supported JSONPath expressions:
 * <ul>
 *   <li><code>$</code> - Root object/element</li>
 *   <li><code>@</code> - Current object/element</li>
 *   <li><code>. or []</code> - Child operator</li>
 *   <li><code>..</code> - Recursive descent</li>
 *   <li><code>*</code> - Wildcard</li>
 *   <li><code>[]</code> - Array index or filter</li>
 *   <li><code>[start:end:step]</code> - Array slice</li>
 *   <li><code>?()</code> - Filter expression</li>
 * </ul>
 *
 * @see <a href="https://github.com/json-path/JsonPath">JSONPath specification</a>
 * @since 2.0.0
 */
public abstract class JSONPath {

    static final JSONReader.Context PARSE_CONTEXT = JSONFactory.createReadContext();

    /**
     * Context for JSON reading operations
     */
    JSONReader.Context readerContext;

    /**
     * Context for JSON writing operations
     */
    JSONWriter.Context writerContext;

    /**
     * The JSONPath expression string
     */
    final String path;

    /**
     * Feature flags for this JSONPath
     */
    final long features;

    /**
     * Constructs a JSONPath with the specified path and features
     *
     * @param path the JSONPath expression
     * @param features the features to apply
     */
    protected JSONPath(String path, Feature... features) {
        this.path = path;
        long featuresValue = 0;
        for (Feature feature : features) {
            featuresValue |= feature.mask;
        }
        this.features = featuresValue;
    }

    /**
     * Constructs a JSONPath with the specified path and feature flags
     *
     * @param path the JSONPath expression
     * @param features the feature flags to apply
     */
    protected JSONPath(String path, long features) {
        this.path = path;
        this.features = features;
    }

    /**
     * Gets the parent JSONPath of this path
     *
     * @return the parent JSONPath, or null if this is the root path
     */
    public abstract JSONPath getParent();

    /**
     * Checks if this path ends with a filter
     *
     * @return true if this path ends with a filter, false otherwise
     */
    public boolean endsWithFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if this path represents a previous reference
     *
     * @return true if this path is a previous reference, false otherwise
     */
    public boolean isPrevious() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the string representation of this JSONPath
     *
     * @return the JSONPath expression string
     */
    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a value from JSON string using the specified path
     *
     * @param json the JSON string to extract from
     * @param path the JSONPath expression
     * @return the extracted value, or null if not found
     */
    public static Object extract(String json, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a value from JSON string using the specified path and features
     *
     * @param json the JSON string to extract from
     * @param path the JSONPath expression
     * @param features the features to apply during extraction
     * @return the extracted value, or null if not found
     */
    public static Object extract(String json, String path, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Evaluates the JSONPath expression on a JSON string
     *
     * @param str the JSON string to evaluate
     * @param path the JSONPath expression
     * @return the evaluated result, or null if not found
     */
    public static Object eval(String str, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Evaluates the JSONPath expression on an object
     *
     * @param rootObject the root object to evaluate
     * @param path the JSONPath expression
     * @return the evaluated result, or null if not found
     */
    public static Object eval(Object rootObject, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a value in a JSON string using the specified path and returns the modified JSON
     *
     * @param json the JSON string to modify
     * @param path the JSONPath expression
     * @param value the value to set
     * @return the modified JSON string
     */
    public static String set(String json, String path, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified path exists in the object
     *
     * @param rootObject the root object to check
     * @param path the JSONPath expression
     * @return true if the path exists, false otherwise
     */
    public static boolean contains(Object rootObject, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a value in an object using the specified path
     *
     * @param rootObject the root object to modify
     * @param path the JSONPath expression
     * @param value the value to set
     * @return the modified root object
     */
    public static Object set(Object rootObject, String path, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a callback function for the specified path in an object
     *
     * @param rootObject the root object to modify
     * @param path the JSONPath expression
     * @param callback the callback function to set
     * @return the modified root object
     */
    public static Object setCallback(Object rootObject, String path, Function callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a callback function for the specified path in an object
     *
     * @param rootObject the root object to modify
     * @param path the JSONPath expression
     * @param callback the callback function to set
     * @return the modified root object
     */
    public static Object setCallback(Object rootObject, String path, BiFunction callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes a value from a JSON string using the specified path and returns the modified JSON
     *
     * @param json the JSON string to modify
     * @param path the JSONPath expression
     * @return the modified JSON string
     */
    public static String remove(String json, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes a value from an object using the specified path
     *
     * @param rootObject the root object to modify
     * @param path the JSONPath expression
     */
    public static void remove(Object rootObject, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets all paths in the object
     *
     * @param javaObject the object to get paths from
     * @return a map of paths to values
     */
    public static Map<String, Object> paths(Object javaObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Recursively collects paths and values from the object
     *
     * @param values map to store object to path mappings
     * @param paths map to store path to value mappings
     * @param parent the parent path
     * @param javaObject the object to process
     */
    void paths(Map<Object, String> values, Map paths, String parent, Object javaObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if this path is a reference
     *
     * @return true if this path is a reference, false otherwise
     */
    public abstract boolean isRef();

    /**
     * Adds values to an array at the specified root object
     *
     * @param root the root object
     * @param values the values to add
     */
    public void arrayAdd(Object root, Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the path exists in the object
     *
     * @param object the object to check
     * @return true if the path exists, false otherwise
     */
    public abstract boolean contains(Object object);

    /**
     * Evaluates the path on the object
     *
     * @param object the object to evaluate
     * @return the evaluation result
     */
    public abstract Object eval(Object object);

    /**
     * Creates a new reading context
     *
     * @return a new JSONReader.Context
     */
    protected JSONReader.Context createContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a value from a JSON string
     *
     * @param jsonStr the JSON string to extract from
     * @return the extracted value, or null if input is null
     */
    public Object extract(String jsonStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a value from a JSON byte array
     *
     * @param jsonBytes the JSON bytes to extract from
     * @return the extracted value, or null if input is null
     */
    public Object extract(byte[] jsonBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a value from a JSON byte array with specified offset, length and charset
     *
     * @param jsonBytes the JSON bytes to extract from
     * @param off the offset in the byte array
     * @param len the number of bytes to read
     * @param charset the charset to use
     * @return the extracted value, or null if input is null
     */
    public Object extract(byte[] jsonBytes, int off, int len, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a value using the provided JSONReader
     *
     * @param jsonReader the JSONReader to use
     * @return the extracted value
     */
    public abstract Object extract(JSONReader jsonReader);

    /**
     * Extracts a scalar value using the provided JSONReader
     *
     * @param jsonReader the JSONReader to use
     * @return the extracted scalar value
     */
    public abstract String extractScalar(JSONReader jsonReader);

    /**
     * Gets the reading context, creating it if necessary
     *
     * @return the JSONReader.Context
     */
    public JSONReader.Context getReaderContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the reading context
     *
     * @param context the context to set
     * @return this JSONPath instance
     */
    public JSONPath setReaderContext(JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the writing context, creating it if necessary
     *
     * @return the JSONWriter.Context
     */
    public JSONWriter.Context getWriterContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the writing context
     *
     * @param writerContext the context to set
     * @return this JSONPath instance
     */
    public JSONPath setWriterContext(JSONWriter.Context writerContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a value in the object
     *
     * @param object the object to modify
     * @param value the value to set
     */
    public abstract void set(Object object, Object value);

    /**
     * Sets a value in the object with specified reader features
     *
     * @param object the object to modify
     * @param value the value to set
     * @param readerFeatures the reader features to apply
     */
    public abstract void set(Object object, Object value, JSONReader.Feature... readerFeatures);

    /**
     * Sets a callback function for the object
     *
     * @param object the object to modify
     * @param callback the callback function to set
     */
    public void setCallback(Object object, Function callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a callback function for the object
     *
     * @param object the object to modify
     * @param callback the callback function to set
     */
    public abstract void setCallback(Object object, BiFunction callback);

    /**
     * Sets an integer value in the object
     *
     * @param object the object to modify
     * @param value the integer value to set
     */
    public abstract void setInt(Object object, int value);

    /**
     * Sets a long value in the object
     *
     * @param object the object to modify
     * @param value the long value to set
     */
    public abstract void setLong(Object object, long value);

    /**
     * Removes a value from the object
     *
     * @param object the object to modify
     * @return true if removal was successful, false otherwise
     */
    public abstract boolean remove(Object object);

    /**
     * Extracts a value using the provided JSONReader and passes it to the consumer
     *
     * @param jsonReader the JSONReader to use
     * @param consumer the consumer to accept the extracted value
     */
    public void extract(JSONReader jsonReader, ValueConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a scalar value using the provided JSONReader and passes it to the consumer
     *
     * @param jsonReader the JSONReader to use
     * @param consumer the consumer to accept the extracted scalar value
     */
    public void extractScalar(JSONReader jsonReader, ValueConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a Long value using the provided JSONReader
     *
     * @param jsonReader the JSONReader to use
     * @return the extracted Long value, or null if the value was null
     */
    public Long extractInt64(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a long value using the provided JSONReader
     *
     * @param jsonReader the JSONReader to use
     * @return the extracted long value, or 0 if the value was null
     */
    public long extractInt64Value(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts an Integer value using the provided JSONReader
     *
     * @param jsonReader the JSONReader to use
     * @return the extracted Integer value, or null if the value was null
     */
    public Integer extractInt32(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts an int value using the provided JSONReader
     *
     * @param jsonReader the JSONReader to use
     * @return the extracted int value, or 0 if the value was null
     */
    public int extractInt32Value(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compiles a JSONPath expression (deprecated, use {@link #of(String)} instead)
     *
     * @param path the JSONPath expression to compile
     * @return the compiled JSONPath
     * @deprecated use {@link #of(String)} instead
     */
    @Deprecated
    public static JSONPath compile(String path) {
        return of(path);
    }

    /**
     * Compiles a JSONPath expression for a specific object class
     *
     * @param strPath the JSONPath expression to compile
     * @param objectClass the class of the object to use with this path
     * @return the compiled JSONPath
     */
    public static JSONPath compile(String strPath, Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a single segment JSONPath from a segment
     *
     * @param segment the segment to create a path from
     * @return the created JSONPath
     */
    static JSONPathSingle of(JSONPathSegment segment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a JSONPath from a path string
     *
     * @param path the JSONPath expression
     * @return the created JSONPath
     */
    public static JSONPath of(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a typed JSONPath from a path string and type
     *
     * @param path the JSONPath expression
     * @param type the type of the result
     * @return the created JSONPath
     */
    public static JSONPath of(String path, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a typed JSONPath from a path string, type and features
     *
     * @param path the JSONPath expression
     * @param type the type of the result
     * @param features the features to apply
     * @return the created JSONPath
     */
    public static JSONPath of(String path, Type type, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a multi-path JSONPath
     *
     * @param paths the JSONPath expressions
     * @param types the types of the results
     * @return the created JSONPath
     * @since 2.0.20
     */
    public static JSONPath of(String[] paths, Type[] types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a multi-path JSONPath
     *
     * @param paths the JSONPath expressions
     * @param types the types of the results
     * @param features the reader features to apply
     * @return the created JSONPath
     * @since 2.0.20
     */
    public static JSONPath of(String[] paths, Type[] types, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a multi-path JSONPath
     *
     * @param paths the JSONPath expressions
     * @param types the types of the results
     * @param formats the formats to apply
     * @param pathFeatures the path features
     * @param zoneId the zone ID
     * @param features the reader features to apply
     * @return the created JSONPath
     * @since 2.0.20
     */
    public static JSONPath of(String[] paths, Type[] types, String[] formats, long[] pathFeatures, ZoneId zoneId, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a JSONPath from a path string with specified features
     *
     * @param path the JSONPath expression
     * @param features the features to apply
     * @return the created JSONPath
     */
    public static JSONPath of(String path, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses an operator from the JSONReader
     *
     * @param jsonReader the JSONReader to parse from
     * @return the parsed operator
     */
    static JSONPathFilter.Operator parseOperator(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represents a previous path reference
     */
    static final class PreviousPath extends JSONPath {

        static final PreviousPath INSTANCE = new PreviousPath("#-1");

        PreviousPath(String path) {
            super(path);
        }

        @Override
        public boolean isRef() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isPrevious() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean contains(Object rootObject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object eval(Object rootObject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object extract(JSONReader jsonReader) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String extractScalar(JSONReader jsonReader) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(Object rootObject, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(Object rootObject, Object value, JSONReader.Feature... readerFeatures) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setCallback(Object rootObject, BiFunction callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public JSONPath getParent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setInt(Object rootObject, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setLong(Object rootObject, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean remove(Object rootObject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents the root path ($)
     */
    static final class RootPath extends JSONPath {

        static final RootPath INSTANCE = new RootPath();

        private RootPath() {
            super("$");
        }

        @Override
        public boolean isRef() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean contains(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object eval(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object extract(JSONReader jsonReader) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String extractScalar(JSONReader jsonReader) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(Object object, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(Object object, Object value, JSONReader.Feature... readerFeatures) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setCallback(Object object, BiFunction callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setInt(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setLong(Object object, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean remove(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public JSONPath getParent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents the execution context for JSONPath operations
     */
    static final class Context {

        final JSONPath path;

        final Context parent;

        final JSONPathSegment current;

        final JSONPathSegment next;

        final long readerFeatures;

        Object root;

        Object value;

        boolean eval;

        Context(JSONPath path, Context parent, JSONPathSegment current, JSONPathSegment next, long readerFeatures) {
            this.path = path;
            this.current = current;
            this.next = next;
            this.parent = parent;
            this.readerFeatures = readerFeatures;
        }
    }

    /**
     * Represents a sequence of values
     */
    static class Sequence {

        final List values;

        public Sequence(List values) {
            this.values = values;
        }
    }

    /**
     * Features that can be applied to JSONPath operations
     */
    public enum Feature {

        /**
         * Always return results as a list
         */
        AlwaysReturnList(1),
        /**
         * Return null on error instead of throwing exceptions
         */
        NullOnError(1 << 1),
        /**
         * Keep null values in results
         */
        KeepNullValue(1 << 2),
        /**
         * Unwrap single-element string arrays to scalar values.
         * When enabled, JSON arrays containing a single string element will be
         * unwrapped to just that string value rather than returning the array.
         * For example, ["value"] would be returned as "value".
         */
        DisableStringArrayUnwrapping(1 << 3);

        public final long mask;

        Feature(long mask) {
            this.mask = mask;
        }
    }
}
