package com.alibaba.fastjson2.internal.codegen;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ClassWriter {

    final String packageName;

    final String name;

    final Class superClass;

    final Class[] interfaces;

    private Set<String> imports = new TreeSet<>();

    private List<FieldWriter> fields = new ArrayList<>();

    private List<MethodWriter> methods = new ArrayList<>();

    public ClassWriter(String packageName, String name, Class superClass, Class[] interfaces) {
        this.packageName = packageName;
        this.name = name;
        this.superClass = superClass;
        this.interfaces = interfaces;
    }

    public MethodWriter method(int modifiers, String name, Class returnType, Class[] paramTypes, String[] paramNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String getTypeName(Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FieldWriter field(int modifier, String name, Class fieldClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void toString(StringBuilder buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
