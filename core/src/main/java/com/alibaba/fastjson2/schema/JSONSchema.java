package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.annotation.JSONCreator;
import com.alibaba.fastjson2.annotation.JSONType;
import com.alibaba.fastjson2.reader.FieldReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderAdapter;
import com.alibaba.fastjson2.reader.ObjectReaderBean;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.Predicate;

@JSONType(serializer = JSONSchema.JSONSchemaWriter.class)
public abstract class JSONSchema {

    static final Map<String, JSONSchema> CACHE = new ConcurrentHashMap<>();

    final String title;

    final String description;

    final String customErrorMessage;

    static final JSONReader.Context CONTEXT = JSONFactory.createReadContext();

    JSONSchema(JSONObject input) {
        this.title = input.getString("title");
        this.description = input.getString("description");
        this.customErrorMessage = input.getString("error");
    }

    JSONSchema(String title, String description) {
        this.title = title;
        this.description = description;
        this.customErrorMessage = null;
    }

    void addResolveTask(UnresolvedReference.ResolveTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONSchema of(JSONObject input, Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Not ofNot(JSONObject input, Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONSchema parseSchema(String schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JSONCreator
    public static JSONSchema of(JSONObject input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONSchema of(java.lang.reflect.Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONSchema ofValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONSchema ofValue(Object value, JSONSchema root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONSchema of(java.lang.reflect.Type type, JSONSchema root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JSONCreator
    public static JSONSchema of(JSONObject input, JSONSchema parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static AnyOf anyOf(JSONObject input, Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONSchema[] makeSchemaItems(JSONArray array, Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static AnyOf anyOf(JSONArray array, Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static AllOf allOf(JSONObject input, Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static OneOf oneOf(JSONObject input, Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static OneOf oneOf(JSONArray array, Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract Type getType();

    protected abstract ValidateResult validateInternal(Object value);

    public final ValidateResult validate(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid(float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid(Float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValid(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ValidateResult validateInternal(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ValidateResult validate(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ValidateResult validateInternal(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ValidateResult validate(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ValidateResult validateInternal(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ValidateResult validate(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ValidateResult validateInternal(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ValidateResult validate(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ValidateResult validateInternal(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ValidateResult validate(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ValidateResult validateInternal(Float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final ValidateResult validate(Float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertValidate(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertValidate(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertValidate(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertValidate(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertValidate(Float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertValidate(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void assertValidate(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject toJSONObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum Type {

        Null,
        Boolean,
        Object,
        Array,
        Number,
        String,
        // extended type
        Integer,
        Enum,
        Const,
        OneOf,
        AllOf,
        AnyOf,
        Any,
        UnresolvedReference;

        public static Type of(String typeStr) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final ValidateResult SUCCESS = new ValidateResult(true, "success");

    static final ValidateResult FAIL_INPUT_NULL = new ValidateResult(false, "input null");

    static final ValidateResult FAIL_INPUT_NOT_ENCODED = new ValidateResult(false, "input not encoded string");

    static final ValidateResult FAIL_ANY_OF = new ValidateResult(false, "anyOf fail");

    static final ValidateResult FAIL_ONE_OF = new ValidateResult(false, "oneOf fail");

    static final ValidateResult FAIL_NOT = new ValidateResult(false, "not fail");

    static final ValidateResult FAIL_TYPE_NOT_MATCH = new ValidateResult(false, "type not match");

    static final ValidateResult FAIL_PROPERTY_NAME = new ValidateResult(false, "propertyName not match");

    static final ValidateResult CONTAINS_NOT_MATCH = new ValidateResult(false, "contains not match");

    static final ValidateResult UNIQUE_ITEMS_NOT_MATCH = new ValidateResult(false, "uniqueItems not match");

    static final ValidateResult REQUIRED_NOT_MATCH = new ValidateResult(false, "required");

    static class JSONSchemaWriter implements ObjectWriter {

        @Override
        public void write(JSONWriter jsonWriter, Object object, Object fieldName, java.lang.reflect.Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void accept(Predicate<JSONSchema> v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONObject injectIfPresent(JSONObject object, AllOf allOf, AnyOf anyOf, OneOf oneOf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
