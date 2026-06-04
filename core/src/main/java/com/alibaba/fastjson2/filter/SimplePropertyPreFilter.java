package com.alibaba.fastjson2.filter;

import com.alibaba.fastjson2.JSONWriter;
import java.util.HashSet;
import java.util.Set;

public class SimplePropertyPreFilter implements PropertyPreFilter {

    private final Class<?> clazz;

    private final Set<String> includes = new HashSet<>();

    private final Set<String> excludes = new HashSet<>();

    private int maxLevel;

    public SimplePropertyPreFilter(String... properties) {
        this(null, properties);
    }

    public SimplePropertyPreFilter(Class<?> clazz, String... properties) {
        super();
        this.clazz = clazz;
        for (String item : properties) {
            if (item != null) {
                this.includes.add(item);
            }
        }
    }

    /**
     * @since 1.2.9
     */
    public int getMaxLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.2.9
     */
    public void setMaxLevel(int maxLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getClazz() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getIncludes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getExcludes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean process(JSONWriter writer, Object source, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
