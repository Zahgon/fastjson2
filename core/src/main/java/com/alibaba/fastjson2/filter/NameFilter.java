package com.alibaba.fastjson2.filter;

import com.alibaba.fastjson2.PropertyNamingStrategy;
import com.alibaba.fastjson2.util.BeanUtils;
import java.util.function.Function;

public interface NameFilter extends Filter {

    String process(Object object, String name, Object value);

    static NameFilter of(PropertyNamingStrategy namingStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NameFilter compose(NameFilter before, NameFilter after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static NameFilter of(Function<String, String> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
