package com.alibaba.fastjson2;

import java.lang.reflect.Type;
import java.time.ZoneId;

public class JSONPathTypedMultiNamesPrefixIndex1 extends JSONPathTypedMultiNames {

    final int index;

    JSONPathTypedMultiNamesPrefixIndex1(JSONPath[] paths, JSONPathSingleIndex prefix, JSONPath[] namePaths, Type[] types, String[] formats, long[] pathFeatures, ZoneId zoneId, long features) {
        super(paths, prefix, namePaths, types, formats, pathFeatures, zoneId, features);
        index = prefix.index;
    }

    @Override
    public Object extract(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
