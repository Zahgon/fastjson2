package com.alibaba.fastjson2.internal.codegen;

import java.lang.reflect.Modifier;
import static com.alibaba.fastjson2.internal.codegen.ClassWriter.getTypeName;

public class MethodWriter extends Block {

    final ClassWriter classWriter;

    final int modifiers;

    final String name;

    final Class returnType;

    final Class[] paramTypes;

    final String[] paramNames;

    MethodWriter(ClassWriter classWriter, int modifiers, String name, Class returnType, Class[] paramTypes, String[] paramNames) {
        this.classWriter = classWriter;
        this.modifiers = modifiers;
        this.name = name;
        this.returnType = returnType;
        this.paramTypes = paramTypes;
        this.paramNames = paramNames;
    }

    public void toString(StringBuilder buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ident(StringBuilder buf, int indent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
