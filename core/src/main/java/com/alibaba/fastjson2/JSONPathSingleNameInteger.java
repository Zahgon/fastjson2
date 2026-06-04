package com.alibaba.fastjson2;

final class JSONPathSingleNameInteger extends JSONPathTyped {

    final long nameHashCode;

    final String name;

    public JSONPathSingleNameInteger(JSONPathSingleName jsonPath) {
        super(jsonPath, Integer.class);
        this.nameHashCode = jsonPath.nameHashCode;
        this.name = jsonPath.name;
    }

    @Override
    public Object extract(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
