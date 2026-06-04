package com.alibaba.fastjson2.filter;

public interface PropertyFilter extends Filter {

    boolean apply(Object object, String name, Object value);

    static PropertyFilter compose(PropertyFilter before, PropertyFilter after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
