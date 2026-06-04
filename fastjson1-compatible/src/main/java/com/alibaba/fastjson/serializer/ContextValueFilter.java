package com.alibaba.fastjson.serializer;

public interface ContextValueFilter extends com.alibaba.fastjson2.filter.ContextValueFilter, SerializeFilter {

    @Override
    default Object process(com.alibaba.fastjson2.filter.BeanContext context, Object object, String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Object process(BeanContext context, Object object, String name, Object value);
}
