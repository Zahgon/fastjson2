package com.alibaba.fastjson2.schema;

import java.util.Map;

public class UnresolvedReference extends JSONSchema {

    final String refName;

    UnresolvedReference(String refName) {
        super(null, null);
        this.refName = refName;
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract static class ResolveTask {

        abstract void resolve(JSONSchema root);
    }

    static class PropertyResolveTask extends ResolveTask {

        final Map<String, JSONSchema> properties;

        final String entryKey;

        final String refName;

        PropertyResolveTask(Map<String, JSONSchema> properties, String entryKey, String refName) {
            this.properties = properties;
            this.entryKey = entryKey;
            this.refName = refName;
        }

        @Override
        void resolve(JSONSchema root) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
