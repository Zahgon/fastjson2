package com.alibaba.fastjson2.filter;

public interface LabelFilter extends Filter {

    boolean apply(String label);

    static LabelFilter compose(LabelFilter before, LabelFilter after) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
