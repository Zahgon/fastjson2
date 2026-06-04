package com.alibaba.fastjson2;

final class JSONPathSingleNameString extends JSONPathTyped {

    final long nameHashCode;

    final String name;

    public JSONPathSingleNameString(JSONPathSingleName jsonPath) {
        super(jsonPath, String.class);
        this.nameHashCode = jsonPath.nameHashCode;
        this.name = jsonPath.name;
    }

    @Override
    public Object extract(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
