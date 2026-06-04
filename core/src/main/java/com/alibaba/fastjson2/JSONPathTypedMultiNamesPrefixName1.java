package com.alibaba.fastjson2;

import java.lang.reflect.Type;
import java.time.ZoneId;

public class JSONPathTypedMultiNamesPrefixName1 extends JSONPathTypedMultiNames {

    final JSONPathSingleName prefixName;

    final long prefixNameHash;

    JSONPathTypedMultiNamesPrefixName1(JSONPath[] paths, JSONPath prefix, JSONPath[] namePaths, Type[] types, String[] formats, long[] pathFeatures, ZoneId zoneId, long features) {
        super(paths, prefix, namePaths, types, formats, pathFeatures, zoneId, features);
        prefixName = (JSONPathSingleName) prefix;
        prefixNameHash = prefixName.nameHashCode;
    }

    @Override
    public Object extract(JSONReader jsonReader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
