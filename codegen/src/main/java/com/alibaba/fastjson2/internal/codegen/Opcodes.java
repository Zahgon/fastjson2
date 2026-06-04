package com.alibaba.fastjson2.internal.codegen;

import com.alibaba.fastjson2.JSONException;
import static com.alibaba.fastjson2.internal.codegen.ClassWriter.getTypeName;

public class Opcodes {

    public static OpName THIS = var("this");

    public static OpName SUPER = var("super");

    public static Op arrayGet(Op owner, Op index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op ldc(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static OpName var(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op invoke(Op owner, String method, Op... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op invoke(String method, Op... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op invokeStatic(Class type, String method, Op... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MethodRef methodRef(String type, String method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Lambda lambda(String type, String name, Op op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Lambda lambda(String type0, String name0, String type1, String name1, Op op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op allocate(Class type, Op... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op allocate(String type, Op... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op allocateArray(Class type, Op size, Op... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op allocateArray(String type, Op size, Op... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op putField(Op owner, String fieldName, Op value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op getStatic(Class type, String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op getStatic(String type, String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op getField(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op getField(Op owner, String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op getField(String owner, String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op eqNull(Op value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op notNull(Op value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op cast(Op value, Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op cast(Op value, String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op bitOr(Op a, Op b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op and(Op a, Op b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op and(Op a, Op b, Op c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op assign(Op a, Op b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op assign(String name, Op b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op ne(Op a, Op b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op eq(Op a, Op b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op urs(Op a, Op b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op eor(Op a, Op b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op lt(Op a, Op b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op increment(Op value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Op not(Op value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class ArrayGet implements Op {

        final Op array;

        final Op index;

        public ArrayGet(Op array, Op index) {
            this.array = array;
            this.index = index;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class PutField implements Op {

        public final Op owner;

        public final String fieldName;

        public final Op value;

        public PutField(Op owner, String fieldName, Op value) {
            this.owner = owner;
            this.fieldName = fieldName;
            this.value = value;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class GetStatic implements Op {

        public final String type;

        public final String fieldName;

        public GetStatic(String type, String fieldName) {
            this.type = type;
            this.fieldName = fieldName;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class GetField implements Op {

        public final Op owner;

        public final String fieldName;

        public GetField(Op owner, String fieldName) {
            this.owner = owner;
            this.fieldName = fieldName;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Cast implements Op {

        public final String type;

        public final Op value;

        public Cast(String type, Op value) {
            this.type = type;
            this.value = value;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public interface Op {

        default void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class OpInvoke implements Op {

        public final Op owner;

        public final String method;

        public final Op[] args;

        public OpInvoke(Op owner, String method, Op[] args) {
            this.owner = owner;
            this.method = method;
            this.args = args;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class MethodRef implements Op {

        public final String type;

        public final String method;

        public MethodRef(String type, String method) {
            this.type = type;
            this.method = method;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Lambda implements Op {

        public final String[] paramTypes;

        public final String[] paramNames;

        public final Op op;

        public Lambda(String[] paramTypes, String[] paramNames, Op op) {
            this.paramTypes = paramTypes;
            this.paramNames = paramNames;
            this.op = op;
        }

        @Override
        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class OpAllocate implements Op {

        public final String type;

        public final Op[] args;

        public OpAllocate(String type, Op[] args) {
            this.type = type;
            this.args = args;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class OpAllocateArray implements Op {

        public final String type;

        public final Op size;

        public final Op[] values;

        public OpAllocateArray(String type, Op size, Op[] values) {
            this.type = type;
            this.size = size;
            this.values = values;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class OpConstant implements Op {

        public final Object value;

        public OpConstant(Object value) {
            this.value = value;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class OpName implements Op {

        public final String name;

        public OpName(String name) {
            this.name = name;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class OpBinary implements Op {

        public final Op left;

        public final String op;

        public final Op right;

        public OpBinary(Op left, String op, Op right) {
            this.left = left;
            this.op = op;
            this.right = right;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class OpUnary implements Op {

        public final Op left;

        public final String op;

        public OpUnary(Op left, String op) {
            this.left = left;
            this.op = op;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
