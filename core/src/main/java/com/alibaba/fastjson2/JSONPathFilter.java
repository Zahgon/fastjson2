package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

abstract class JSONPathFilter extends JSONPathSegment implements JSONPathSegment.EvalSegment {

    private boolean and = true;

    public boolean isAnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONPathFilter setAnd(boolean and) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    abstract boolean apply(JSONPath.Context context, Object object);

    enum Operator {

        EQ,
        NE,
        GT,
        GE,
        LT,
        LE,
        LIKE,
        NOT_LIKE,
        RLIKE,
        NOT_RLIKE,
        IN,
        NOT_IN,
        BETWEEN,
        NOT_BETWEEN,
        AND,
        OR,
        REG_MATCH,
        STARTS_WITH,
        ENDS_WITH,
        CONTAINS,
        NOT_CONTAINS;

        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameIsNull extends NameFilter {

        public NameIsNull(String fieldName, long fieldNameNameHash, String[] fieldName2, long[] fieldNameNameHash2, Function function) {
            super(fieldName, fieldNameNameHash, fieldName2, fieldNameNameHash2, function);
        }

        protected boolean applyNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameIntOpSegment extends NameFilter {

        final Operator operator;

        final long value;

        public NameIntOpSegment(String name, long nameHashCode, String[] fieldName2, long[] fieldNameNameHash2, Function expr, Operator operator, long value) {
            super(name, nameHashCode, fieldName2, fieldNameNameHash2, expr);
            this.operator = operator;
            this.value = value;
        }

        @Override
        protected boolean applyNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(JSONPath.Context context, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCallback(JSONPath.Context context, BiFunction callback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameDecimalOpSegment extends NameFilter {

        final Operator operator;

        final BigDecimal value;

        public NameDecimalOpSegment(String name, long nameHashCode, Operator operator, BigDecimal value) {
            super(name, nameHashCode);
            this.operator = operator;
            this.value = value;
        }

        protected boolean applyNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameDoubleOpSegment extends NameFilter {

        final Operator operator;

        final double value;

        public NameDoubleOpSegment(String name, long nameHashCode, Operator operator, Double value) {
            super(name, nameHashCode);
            this.operator = operator;
            this.value = value;
        }

        protected boolean applyNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameRLikeSegment extends NameFilter {

        final Pattern pattern;

        final boolean not;

        public NameRLikeSegment(String fieldName, long fieldNameNameHash, Pattern pattern, boolean not) {
            super(fieldName, fieldNameNameHash);
            this.pattern = pattern;
            this.not = not;
        }

        @Override
        boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class StartsWithSegment extends NameFilter {

        final String prefix;

        public StartsWithSegment(String fieldName, long fieldNameNameHash, String prefix) {
            super(fieldName, fieldNameNameHash);
            this.prefix = prefix;
        }

        @Override
        boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class EndsWithSegment extends NameFilter {

        final String prefix;

        public EndsWithSegment(String fieldName, long fieldNameNameHash, String prefix) {
            super(fieldName, fieldNameNameHash);
            this.prefix = prefix;
        }

        @Override
        boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class GroupFilter extends JSONPathSegment implements EvalSegment {

        final List<JSONPathFilter> filters;

        public GroupFilter(List<JSONPathFilter> filters) {
            this.filters = filters;
        }

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    abstract static class NameFilter extends JSONPathFilter {

        final String fieldName;

        final long fieldNameNameHash;

        final String[] fieldName2;

        final long[] fieldNameNameHash2;

        final Function function;

        boolean includeArray = true;

        public NameFilter(String fieldName, long fieldNameNameHash) {
            this.fieldName = fieldName;
            this.fieldNameNameHash = fieldNameNameHash;
            this.fieldName2 = null;
            this.fieldNameNameHash2 = null;
            this.function = null;
        }

        public NameFilter(String fieldName, long fieldNameNameHash, String[] fieldName2, long[] fieldNameNameHash2, Function function) {
            this.fieldName = fieldName;
            this.fieldNameNameHash = fieldNameNameHash;
            this.fieldName2 = fieldName2;
            this.fieldNameNameHash2 = fieldNameNameHash2;
            this.function = function;
        }

        abstract boolean apply(Object fieldValue);

        @Override
        public final void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean remove(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected boolean applyNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected Object extractFieldValue(JSONPath.Context context, Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(JSONPath.Context context, Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void excludeArray() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameStringOpSegment extends NameFilter {

        final Operator operator;

        final String value;

        public NameStringOpSegment(String fieldName, long fieldNameNameHash, String[] fieldName2, long[] fieldNameNameHash2, Function expr, Operator operator, String value) {
            super(fieldName, fieldNameNameHash, fieldName2, fieldNameNameHash2, expr);
            this.operator = operator;
            this.value = value;
        }

        protected boolean applyNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameArrayOpSegment extends NameFilter {

        final Operator operator;

        final JSONArray array;

        public NameArrayOpSegment(String fieldName, long fieldNameNameHash, String[] fieldName2, long[] fieldNameNameHash2, Function function, Operator operator, JSONArray array) {
            super(fieldName, fieldNameNameHash, fieldName2, fieldNameNameHash2, function);
            this.operator = operator;
            this.array = array;
        }

        @Override
        boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameObjectOpSegment extends NameFilter {

        final Operator operator;

        final JSONObject object;

        public NameObjectOpSegment(String fieldName, long fieldNameNameHash, String[] fieldName2, long[] fieldNameNameHash2, Function function, Operator operator, JSONObject object) {
            super(fieldName, fieldNameNameHash, fieldName2, fieldNameNameHash2, function);
            this.operator = operator;
            this.object = object;
        }

        @Override
        boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameStringInSegment extends NameFilter {

        private final String[] values;

        private final boolean not;

        public NameStringInSegment(String fieldName, long fieldNameNameHash, String[] values, boolean not) {
            super(fieldName, fieldNameNameHash);
            this.values = values;
            this.not = not;
        }

        protected boolean applyNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameStringContainsSegment extends NameFilter {

        private final String[] values;

        private final boolean not;

        public NameStringContainsSegment(String fieldName, long fieldNameNameHash, String[] fieldName2, long[] fieldNameNameHash2, String[] values, boolean not) {
            super(fieldName, fieldNameNameHash, fieldName2, fieldNameNameHash2, null);
            this.values = values;
            this.not = not;
        }

        @Override
        public boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameMatchFilter extends NameFilter {

        final String startsWithValue;

        final String endsWithValue;

        final String[] containsValues;

        final int minLength;

        final boolean not;

        public NameMatchFilter(String fieldName, long fieldNameNameHash, String startsWithValue, String endsWithValue, String[] containsValues, boolean not) {
            super(fieldName, fieldNameNameHash);
            this.startsWithValue = startsWithValue;
            this.endsWithValue = endsWithValue;
            this.containsValues = containsValues;
            this.not = not;
            int len = 0;
            if (startsWithValue != null) {
                len += startsWithValue.length();
            }
            if (endsWithValue != null) {
                len += endsWithValue.length();
            }
            if (containsValues != null) {
                for (String item : containsValues) {
                    len += item.length();
                }
            }
            this.minLength = len;
        }

        @Override
        boolean apply(Object arg) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameSubFilterSegment extends NameFilter {

        final JSONPathFilter subFilter;

        NameSubFilterSegment(String fieldName, long fieldNameNameHash, String[] fieldName2, long[] fieldNameNameHash2, JSONPathFilter subFilter) {
            super(fieldName, fieldNameNameHash, fieldName2, fieldNameNameHash2, null);
            this.subFilter = subFilter;
        }

        @Override
        public boolean apply(JSONPath.Context context, Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameExistsFilter extends JSONPathFilter {

        final String name;

        final long nameHashCode;

        public NameExistsFilter(String name, long nameHashCode) {
            this.name = name;
            this.nameHashCode = nameHashCode;
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(JSONPath.Context context, Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NamesExistsFilter extends JSONPathFilter {

        final String[] names;

        final long[] nameHashCodes;

        public NamesExistsFilter(List<String> names) {
            this.names = names.toArray(new String[0]);
            long[] nameHashCodes = new long[this.names.length];
            for (int i = 0; i < nameHashCodes.length; i++) {
                nameHashCodes[i] = Fnv.hashCode64(this.names[i]);
            }
            this.nameHashCodes = nameHashCodes;
        }

        @Override
        public void eval(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void accept(JSONReader jsonReader, JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(JSONPath.Context context, Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameIntBetweenSegment extends NameFilter {

        private final long begin;

        private final long end;

        private final boolean not;

        public NameIntBetweenSegment(String fieldName, long fieldNameNameHash, long begin, long end, boolean not) {
            super(fieldName, fieldNameNameHash);
            this.begin = begin;
            this.end = end;
            this.not = not;
        }

        protected boolean applyNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameLongContainsSegment extends NameFilter {

        private final long[] values;

        private final boolean not;

        public NameLongContainsSegment(String fieldName, long fieldNameNameHash, String[] fieldName2, long[] fieldNameNameHash2, long[] values, boolean not) {
            super(fieldName, fieldNameNameHash, fieldName2, fieldNameNameHash2, null);
            this.values = values;
            this.not = not;
        }

        @Override
        public boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameIntInSegment extends NameFilter {

        private final long[] values;

        private final boolean not;

        public NameIntInSegment(String fieldName, long fieldNameNameHash, String[] fieldName2, long[] fieldNameNameHash2, Function expr, long[] values, boolean not) {
            super(fieldName, fieldNameNameHash, fieldName2, fieldNameNameHash2, expr);
            this.values = values;
            this.not = not;
        }

        protected boolean applyNull() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class NameName extends NameFilter {

        final String fieldName1;

        final long fieldNameName1Hash;

        public NameName(String fieldName, long fieldNameNameHash, String fieldName1, long fieldNameName1Hash) {
            super(fieldName, fieldNameNameHash);
            this.fieldName1 = fieldName1;
            this.fieldNameName1Hash = fieldNameName1Hash;
        }

        @Override
        public boolean apply(JSONPath.Context context, Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        boolean apply(Object fieldValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class SegmentFilter extends JSONPathFilter {

        final JSONPathSegment expr;

        final Operator operator;

        final Object value;

        public SegmentFilter(JSONPathSegment expr, Operator operator, Object value) {
            this.expr = expr;
            this.operator = operator;
            this.value = value;
        }

        @Override
        boolean apply(JSONPath.Context context, Object object) {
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

        @Override
        public boolean remove(JSONPath.Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void set(JSONPath.Context context, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class RangeIndexSegmentFilter extends JSONPathFilter {

        final RangeIndexSegment expr;

        final Operator operator;

        final Object value;

        public RangeIndexSegmentFilter(RangeIndexSegment expr, Operator operator, Object value) {
            this.expr = expr;
            this.operator = operator;
            this.value = value;
        }

        @Override
        boolean apply(JSONPath.Context context, Object object) {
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
    }

    static final class Segment2Filter extends JSONPathFilter {

        final JSONPathSegment left;

        final Operator operator;

        final JSONPathSegment right;

        public Segment2Filter(JSONPathSegment left, Operator operator, JSONPathSegment right) {
            this.left = left;
            this.operator = operator;
            this.right = right;
        }

        @Override
        boolean apply(JSONPath.Context context, Object object) {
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
    }
}
