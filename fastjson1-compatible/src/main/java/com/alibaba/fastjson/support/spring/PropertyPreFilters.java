package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;
import java.util.ArrayList;
import java.util.List;

/**
 * {@link SimplePropertyPreFilter}的一个简单封装
 *
 * @author yanquanyu
 * @author liuming
 */
public class PropertyPreFilters {

    private List<MySimplePropertyPreFilter> filters = new ArrayList<>();

    public MySimplePropertyPreFilter addFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MySimplePropertyPreFilter addFilter(String... properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MySimplePropertyPreFilter addFilter(Class<?> clazz, String... properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<MySimplePropertyPreFilter> getFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFilters(List<MySimplePropertyPreFilter> filters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MySimplePropertyPreFilter[] toFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class MySimplePropertyPreFilter extends SimplePropertyPreFilter {

        public MySimplePropertyPreFilter() {
        }

        public MySimplePropertyPreFilter(String... properties) {
            super(properties);
        }

        public MySimplePropertyPreFilter(Class<?> clazz, String... properties) {
            super(clazz, properties);
        }

        public MySimplePropertyPreFilter addExcludes(String... filters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MySimplePropertyPreFilter addIncludes(String... filters) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
