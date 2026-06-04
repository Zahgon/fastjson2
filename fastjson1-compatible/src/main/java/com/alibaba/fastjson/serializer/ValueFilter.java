package com.alibaba.fastjson.serializer;

public interface ValueFilter extends SerializeFilter, com.alibaba.fastjson2.filter.ValueFilter {

    Object process(Object object, String name, Object value);

    @Override
    default Object apply(Object object, String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ValueFilter compose(ValueFilter before, ValueFilter after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
