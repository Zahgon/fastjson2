package com.alibaba.fastjson2.schema;

final class Any extends JSONSchema {

    public static final com.alibaba.fastjson2.schema.Any INSTANCE = new com.alibaba.fastjson2.schema.Any();

    public static final com.alibaba.fastjson2.schema.JSONSchema NOT_ANY = new Not(INSTANCE, null, null);

    public Any() {
        super(null, null);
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
