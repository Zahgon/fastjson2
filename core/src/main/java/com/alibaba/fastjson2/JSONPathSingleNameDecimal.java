package com.alibaba.fastjson2;

import java.math.BigDecimal;

final class JSONPathSingleNameDecimal extends JSONPathTyped {

    final long nameHashCode;

    final String name;

    public JSONPathSingleNameDecimal(JSONPathSingleName jsonPath) {
        super(jsonPath, BigDecimal.class);
        this.nameHashCode = jsonPath.nameHashCode;
        this.name = jsonPath.name;
    }

    @Override
    public Object extract(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
