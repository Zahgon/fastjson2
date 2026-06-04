package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONObject;

public final class BooleanSchema extends JSONSchema {

    BooleanSchema(JSONObject input) {
        super(input);
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONObject toJSONObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
