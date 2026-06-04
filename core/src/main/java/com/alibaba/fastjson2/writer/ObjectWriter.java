package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.filter.*;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

/**
 * ObjectWriter is responsible for serializing Java objects into JSON format.
 * It provides a set of methods for writing objects to JSON, handling field mapping,
 * and supporting various serialization features.
 *
 * <p>This interface supports various features including:
 * <ul>
 *   <li>Object serialization to JSON and JSONB formats</li>
 *   <li>Field mapping and value extraction</li>
 *   <li>Array mapping serialization</li>
 *   <li>Type information writing</li>
 *   <li>Custom feature configuration</li>
 *   <li>Filter support for property filtering</li>
 * </ul>
 *
 * <p>Example usage:
 * <pre>
 * // Get an ObjectWriter for a specific type
 * ObjectWriter&lt;User&gt; writer = JSONFactory.getDefaultObjectWriterProvider().getObjectWriter(User.class);
 *
 * // Write to JSON string
 * User user = new User(1, "John");
 * String jsonString = writer.toJSONString(user);
 *
 * // Write to JSONWriter
 * try (JSONWriter jsonWriter = JSONWriter.of()) {
 *     writer.write(jsonWriter, user);
 *     String result = jsonWriter.toString();
 * }
 * </pre>
 *
 * @param <T> the type of objects that this ObjectWriter can serialize
 * @since 2.0.0
 */
public interface ObjectWriter<T> {

    /**
     * Gets the features enabled by this ObjectWriter.
     *
     * @return the enabled features as a bit mask
     */
    default long getFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the list of FieldWriters associated with this ObjectWriter.
     *
     * @return the list of FieldWriters, or an empty list if none are available
     */
    default List<FieldWriter> getFieldWriters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the FieldWriter for the specified field hash code.
     *
     * @param hashCode the hash code of the field name
     * @return the FieldWriter for the field, or null if not found
     */
    default FieldWriter getFieldWriter(long hashCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the value of a field from the specified object.
     *
     * @param object the object from which to get the field value
     * @param fieldName the name of the field to get
     * @return the value of the field, or null if the field is not found
     */
    default Object getFieldValue(Object object, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the FieldWriter for the specified field name.
     *
     * @param name the name of the field
     * @return the FieldWriter for the field, or null if not found
     */
    default FieldWriter getFieldWriter(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes type information to the JSON output. This is used for polymorphic serialization
     * to include type information in the JSON output.
     *
     * @param jsonWriter the JSONWriter to which type information should be written
     * @return true if type information was written, false otherwise
     */
    default boolean writeTypeInfo(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an object to the JSONWriter in JSONB format.
     *
     * @param jsonWriter the JSONWriter to which the object should be written
     * @param object the object to write
     * @param fieldName the name of the field being written
     * @param fieldType the type of the field being written
     * @param features the features to use for writing
     */
    default void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an object to the JSONWriter in array mapping JSONB format.
     *
     * @param jsonWriter the JSONWriter to which the object should be written
     * @param object the object to write
     */
    default void writeArrayMappingJSONB(JSONWriter jsonWriter, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an object to the JSONWriter in array mapping JSONB format with additional parameters.
     *
     * @param jsonWriter the JSONWriter to which the object should be written
     * @param object the object to write
     * @param fieldName the name of the field being written
     * @param fieldType the type of the field being written
     * @param features the features to use for writing
     */
    default void writeArrayMappingJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an object to the JSONWriter in array mapping format.
     *
     * @param jsonWriter the JSONWriter to which the object should be written
     * @param object the object to write
     * @param fieldName the name of the field being written
     * @param fieldType the type of the field being written
     * @param features the features to use for writing
     */
    default void writeArrayMapping(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the JSONWriter has any filters enabled that would affect serialization.
     *
     * @param jsonWriter the JSONWriter to check
     * @return true if filters are enabled, false otherwise
     */
    default boolean hasFilter(JSONWriter jsonWriter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an object to the JSONWriter using default parameters.
     *
     * @param jsonWriter the JSONWriter to which the object should be written
     * @param object the object to write
     */
    default void write(JSONWriter jsonWriter, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an object to its JSON string representation using the specified features.
     *
     * @param object the object to convert to JSON
     * @param features the JSON writer features to use
     * @return the JSON string representation of the object
     */
    default String toJSONString(T object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an object to the JSONWriter with the given field name, field type, and features.
     *
     * @param jsonWriter the JSONWriter to which the object should be written
     * @param object the object to write
     * @param fieldName the name of the field being written
     * @param fieldType the type of the field being written
     * @param features the features to use for writing
     */
    void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features);

    /**
     * Writes an object to the JSONWriter with filter support using default parameters.
     *
     * @param jsonWriter the JSONWriter to which the object should be written
     * @param object the object to write
     */
    default void writeWithFilter(JSONWriter jsonWriter, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an object to the JSONWriter with filter support.
     *
     * @param jsonWriter the JSONWriter to which the object should be written
     * @param object the object to write
     * @param fieldName the name of the field being written
     * @param fieldType the type of the field being written
     * @param features the features to use for writing
     * @throws UnsupportedOperationException if the method is not implemented
     */
    default void writeWithFilter(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the property filter for this ObjectWriter.
     *
     * @param propertyFilter the property filter to set
     */
    default void setPropertyFilter(PropertyFilter propertyFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the value filter for this ObjectWriter.
     *
     * @param valueFilter the value filter to set
     */
    default void setValueFilter(ValueFilter valueFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the name filter for this ObjectWriter.
     *
     * @param nameFilter the name filter to set
     */
    default void setNameFilter(NameFilter nameFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets the property pre-filter for this ObjectWriter.
     *
     * @param propertyPreFilter the property pre-filter to set
     */
    default void setPropertyPreFilter(PropertyPreFilter propertyPreFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a filter for this ObjectWriter. The filter type is determined at runtime
     * and the appropriate setter method is called.
     *
     * @param filter the filter to set
     */
    default void setFilter(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
