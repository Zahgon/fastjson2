package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import java.util.*;
import java.util.function.Predicate;
import java.util.regex.Pattern;

public final class ObjectSchema extends JSONSchema {

    final boolean typed;

    final Map<String, JSONSchema> definitions;

    final Map<String, JSONSchema> defs;

    final Map<String, JSONSchema> properties;

    final Set<String> required;

    final boolean additionalProperties;

    final JSONSchema additionalPropertySchema;

    final long[] requiredHashCode;

    final PatternProperty[] patternProperties;

    final JSONSchema propertyNames;

    final int minProperties;

    final int maxProperties;

    final Map<String, String[]> dependentRequired;

    final Map<Long, long[]> dependentRequiredHashCodes;

    final Map<String, JSONSchema> dependentSchemas;

    final Map<Long, JSONSchema> dependentSchemasHashMapping;

    final JSONSchema ifSchema;

    final JSONSchema thenSchema;

    final JSONSchema elseSchema;

    final AllOf allOf;

    final AnyOf anyOf;

    final OneOf oneOf;

    final boolean encoded;

    transient List<UnresolvedReference.ResolveTask> resolveTasks;

    public ObjectSchema(JSONObject input) {
        this(input, null);
    }

    public ObjectSchema(JSONObject input, JSONSchema root) {
        super(input);
        this.typed = "object".equalsIgnoreCase(input.getString("type"));
        this.properties = new LinkedHashMap<>();
        this.definitions = new LinkedHashMap<>();
        this.defs = new LinkedHashMap<>();
        this.encoded = input.getBooleanValue("encoded", false);
        JSONObject definitions = input.getJSONObject("definitions");
        if (definitions != null) {
            for (Map.Entry<String, Object> entry : definitions.entrySet()) {
                String entryKey = entry.getKey();
                JSONObject entryValue = (JSONObject) entry.getValue();
                JSONSchema schema = JSONSchema.of(entryValue, root == null ? this : root);
                this.definitions.put(entryKey, schema);
            }
        }
        JSONObject defs = input.getJSONObject("$defs");
        if (defs != null) {
            for (Map.Entry<String, Object> entry : defs.entrySet()) {
                String entryKey = entry.getKey();
                JSONObject entryValue = (JSONObject) entry.getValue();
                JSONSchema schema = JSONSchema.of(entryValue, root == null ? this : root);
                this.defs.put(entryKey, schema);
            }
            if (resolveTasks != null) {
                for (UnresolvedReference.ResolveTask resolveTask : resolveTasks) {
                    resolveTask.resolve(this);
                }
            }
        }
        JSONObject properties = input.getJSONObject("properties");
        if (properties != null) {
            for (Map.Entry<String, Object> entry : properties.entrySet()) {
                String entryKey = entry.getKey();
                Object entryValue = entry.getValue();
                JSONSchema schema;
                if (entryValue instanceof Boolean) {
                    schema = (Boolean) entryValue ? Any.INSTANCE : Any.NOT_ANY;
                } else if (entryValue instanceof JSONSchema) {
                    schema = (JSONSchema) entryValue;
                } else {
                    schema = JSONSchema.of((JSONObject) entryValue, root == null ? this : root);
                }
                this.properties.put(entryKey, schema);
                if (schema instanceof UnresolvedReference) {
                    String refName = ((UnresolvedReference) schema).refName;
                    UnresolvedReference.PropertyResolveTask task = new UnresolvedReference.PropertyResolveTask(this.properties, entryKey, refName);
                    JSONSchema resolveRoot = root == null ? this : root;
                    resolveRoot.addResolveTask(task);
                }
            }
        }
        JSONObject patternProperties = input.getJSONObject("patternProperties");
        if (patternProperties != null) {
            this.patternProperties = new PatternProperty[patternProperties.size()];
            int index = 0;
            for (Map.Entry<String, Object> entry : patternProperties.entrySet()) {
                String entryKey = entry.getKey();
                Object entryValue = entry.getValue();
                JSONSchema schema;
                if (entryValue instanceof Boolean) {
                    schema = (Boolean) entryValue ? Any.INSTANCE : Any.NOT_ANY;
                } else {
                    schema = JSONSchema.of((JSONObject) entryValue, root == null ? this : root);
                }
                this.patternProperties[index++] = new PatternProperty(Pattern.compile(entryKey), schema);
            }
        } else {
            this.patternProperties = new PatternProperty[0];
        }
        JSONArray required = input.getJSONArray("required");
        if (required == null || required.isEmpty()) {
            this.required = Collections.emptySet();
            this.requiredHashCode = new long[0];
        } else {
            this.required = new LinkedHashSet<>(required.size());
            for (int i = 0; i < required.size(); i++) {
                this.required.add(required.getString(i));
            }
            this.requiredHashCode = new long[this.required.size()];
            int i = 0;
            for (String item : this.required) {
                this.requiredHashCode[i++] = Fnv.hashCode64(item);
            }
        }
        Object additionalProperties = input.get("additionalProperties");
        if (additionalProperties instanceof Boolean) {
            this.additionalPropertySchema = null;
            this.additionalProperties = (Boolean) additionalProperties;
        } else {
            if (additionalProperties instanceof JSONObject) {
                this.additionalPropertySchema = JSONSchema.of((JSONObject) additionalProperties, root);
                this.additionalProperties = false;
            } else {
                this.additionalPropertySchema = null;
                this.additionalProperties = true;
            }
        }
        Object propertyNames = input.get("propertyNames");
        if (propertyNames == null) {
            this.propertyNames = null;
        } else if (propertyNames instanceof Boolean) {
            this.propertyNames = (Boolean) propertyNames ? Any.INSTANCE : Any.NOT_ANY;
        } else {
            this.propertyNames = new StringSchema((JSONObject) propertyNames);
        }
        this.minProperties = input.getIntValue("minProperties", -1);
        this.maxProperties = input.getIntValue("maxProperties", -1);
        JSONObject dependentRequired = input.getJSONObject("dependentRequired");
        if (dependentRequired != null && !dependentRequired.isEmpty()) {
            this.dependentRequired = new LinkedHashMap<>(dependentRequired.size(), 1F);
            this.dependentRequiredHashCodes = new LinkedHashMap<>(dependentRequired.size(), 1F);
            Set<String> keys = dependentRequired.keySet();
            for (String key : keys) {
                String[] dependentRequiredProperties = dependentRequired.getObject(key, String[].class);
                long[] dependentRequiredPropertiesHash = new long[dependentRequiredProperties.length];
                for (int i = 0; i < dependentRequiredProperties.length; i++) {
                    dependentRequiredPropertiesHash[i] = Fnv.hashCode64(dependentRequiredProperties[i]);
                }
                this.dependentRequired.put(key, dependentRequiredProperties);
                this.dependentRequiredHashCodes.put(Fnv.hashCode64(key), dependentRequiredPropertiesHash);
            }
        } else {
            this.dependentRequired = null;
            this.dependentRequiredHashCodes = null;
        }
        JSONObject dependentSchemas = input.getJSONObject("dependentSchemas");
        if (dependentSchemas != null && !dependentSchemas.isEmpty()) {
            this.dependentSchemas = new LinkedHashMap<>(dependentSchemas.size(), 1F);
            this.dependentSchemasHashMapping = new LinkedHashMap<>(dependentSchemas.size(), 1F);
            Set<String> keys = dependentSchemas.keySet();
            for (String key : keys) {
                JSONSchema dependentSchema = dependentSchemas.getObject(key, JSONSchema::of);
                this.dependentSchemas.put(key, dependentSchema);
                this.dependentSchemasHashMapping.put(Fnv.hashCode64(key), dependentSchema);
            }
        } else {
            this.dependentSchemas = null;
            this.dependentSchemasHashMapping = null;
        }
        this.ifSchema = input.getObject("if", JSONSchema::of);
        this.elseSchema = input.getObject("else", JSONSchema::of);
        this.thenSchema = input.getObject("then", JSONSchema::of);
        allOf = allOf(input, null);
        anyOf = anyOf(input, null);
        oneOf = oneOf(input, null);
    }

    @Override
    void addResolveTask(UnresolvedReference.ResolveTask task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ValidateResult validate(Map map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, JSONSchema> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONSchema getProperty(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getRequired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class PatternProperty {

        final Pattern pattern;

        final JSONSchema schema;

        public PatternProperty(Pattern pattern, JSONSchema schema) {
            this.pattern = pattern;
            this.schema = schema;
        }
    }

    @JSONField(value = true)
    public JSONObject toJSONObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void accept(Predicate<JSONSchema> v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONSchema getDefs(String def) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
