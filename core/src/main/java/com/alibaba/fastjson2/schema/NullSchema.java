package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONObject;

final class NullSchema extends JSONSchema {

    NullSchema(JSONObject input) {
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
}
