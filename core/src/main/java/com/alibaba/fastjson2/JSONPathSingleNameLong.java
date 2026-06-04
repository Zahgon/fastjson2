package com.alibaba.fastjson2;

final class JSONPathSingleNameLong extends JSONPathTyped {

    final long nameHashCode;

    final String name;

    public JSONPathSingleNameLong(JSONPathSingleName jsonPath) {
        super(jsonPath, Long.class);
        this.nameHashCode = jsonPath.nameHashCode;
        this.name = jsonPath.name;
    }

    @Override
    public Object extract(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
