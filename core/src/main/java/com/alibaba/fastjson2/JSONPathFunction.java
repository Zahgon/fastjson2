package com.alibaba.fastjson2;

import com.alibaba.fastjson2.function.impl.ToDouble;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;

final class JSONPathFunction extends JSONPathSegment implements JSONPathSegment.EvalSegment {

    static final JSONPathFunction FUNC_TYPE = new JSONPathFunction(JSONPathFunction::type);

    static final JSONPathFunction FUNC_DOUBLE = new JSONPathFunction(new ToDouble(null));

    static final JSONPathFunction FUNC_FLOOR = new JSONPathFunction(JSONPathFunction::floor);

    static final JSONPathFunction FUNC_CEIL = new JSONPathFunction(JSONPathFunction::ceil);

    static final JSONPathFunction FUNC_ABS = new JSONPathFunction(JSONPathFunction::abs);

    static final JSONPathFunction FUNC_NEGATIVE = new JSONPathFunction(JSONPathFunction::negative);

    static final JSONPathFunction FUNC_EXISTS = new JSONPathFunction(JSONPathFunction::exists);

    static final JSONPathFunction FUNC_LOWER = new JSONPathFunction(JSONPathFunction::lower);

    static final JSONPathFunction FUNC_UPPER = new JSONPathFunction(JSONPathFunction::upper);

    static final JSONPathFunction FUNC_TRIM = new JSONPathFunction(JSONPathFunction::trim);

    static final JSONPathFunction FUNC_FIRST = new JSONPathFunction(JSONPathFunction::first);

    static final JSONPathFunction FUNC_LAST = new JSONPathFunction(JSONPathFunction::last);

    final Function function;

    public JSONPathFunction(Function function) {
        this.function = function;
    }

    static Object floor(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object ceil(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object exists(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object negative(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object first(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object last(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object abs(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String type(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object lower(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object upper(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Object trim(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(JSONReader jsonReader, JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eval(JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class TypeFunction implements Function {

        static final TypeFunction INSTANCE = new TypeFunction();

        @Override
        public Object apply(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class SizeFunction implements Function {

        static final SizeFunction INSTANCE = new SizeFunction();

        @Override
        public Object apply(Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class BiFunctionAdapter implements BiFunction {

        private final Function function;

        BiFunctionAdapter(Function function) {
            this.function = function;
        }

        @Override
        public Object apply(Object o1, Object o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    abstract static class Index implements Function {

        protected abstract boolean eq(Object item);

        @Override
        public final Object apply(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class IndexInt extends Index {

        final long value;

        transient BigDecimal decimalValue;

        public IndexInt(long value) {
            this.value = value;
        }

        protected boolean eq(Object item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class IndexDecimal extends Index {

        final BigDecimal value;

        public IndexDecimal(BigDecimal value) {
            this.value = value;
        }

        @Override
        protected boolean eq(Object item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class IndexString extends Index {

        final String value;

        public IndexString(String value) {
            this.value = value;
        }

        @Override
        protected boolean eq(Object item) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class IndexValue implements Function {

        final int index;

        public IndexValue(int index) {
            this.index = index;
        }

        @Override
        public Object apply(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FilterFunction implements Function {

        final JSONPathFilter filter;

        FilterFunction(JSONPathFilter filter) {
            this.filter = filter;
        }

        @Override
        public Object apply(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
