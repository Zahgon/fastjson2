package com.alibaba.fastjson2.filter;

import java.util.ArrayList;
import java.util.List;

final class CompositeLabelFilter implements LabelFilter {

    private final List<LabelFilter> filters = new ArrayList<>();

    CompositeLabelFilter(LabelFilter... filters) {
        for (LabelFilter filter : filters) {
            if (filter != null) {
                this.filters.add(filter);
            }
        }
    }

    void add(LabelFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean apply(String label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
