package com.alibaba.fastjson2.filter;

import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

public interface ValueFilter extends Filter {

    Object apply(Object object, String name, Object value);

    static ValueFilter compose(ValueFilter before, ValueFilter after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ValueFilter of(final String name, Function function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ValueFilter of(final String name, Map map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ValueFilter of(Predicate<String> nameMatcher, Function function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
