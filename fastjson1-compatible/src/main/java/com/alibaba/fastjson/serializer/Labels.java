package com.alibaba.fastjson.serializer;

public class Labels {

    private static class DefaultLabelFilter extends com.alibaba.fastjson2.filter.Labels.DefaultLabelFilter implements LabelFilter {

        public DefaultLabelFilter(String[] includes, String[] excludes) {
            super(includes, excludes);
        }
    }

    public static LabelFilter includes(String... views) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LabelFilter excludes(String... views) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
