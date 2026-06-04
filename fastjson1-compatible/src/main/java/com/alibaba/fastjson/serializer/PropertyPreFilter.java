package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson2.JSONWriter;

public interface PropertyPreFilter extends com.alibaba.fastjson2.filter.PropertyPreFilter, SerializeFilter {

    default boolean process(JSONWriter writer, Object source, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean apply(JSONSerializer serializer, Object object, String name);
}
