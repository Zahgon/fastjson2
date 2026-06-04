package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONObject;
import java.math.BigDecimal;
import java.math.BigInteger;

public final class NumberSchema extends JSONSchema {

    final BigDecimal minimum;

    final long minimumLongValue;

    final boolean exclusiveMinimum;

    final BigDecimal maximum;

    final long maximumLongValue;

    final boolean exclusiveMaximum;

    final BigDecimal multipleOf;

    final long multipleOfLongValue;

    final boolean typed;

    NumberSchema(JSONObject input) {
        super(input);
        this.typed = "number".equals(input.get("type"));
        Object exclusiveMinimum = input.get("exclusiveMinimum");
        BigDecimal minimum = input.getBigDecimal("minimum");
        if (exclusiveMinimum == Boolean.TRUE) {
            this.minimum = minimum;
            this.exclusiveMinimum = true;
        } else if (exclusiveMinimum instanceof Number) {
            this.minimum = input.getBigDecimal("exclusiveMinimum");
            this.exclusiveMinimum = true;
        } else {
            this.minimum = minimum;
            this.exclusiveMinimum = false;
        }
        if (this.minimum == null || !(this.minimum.compareTo(BigDecimal.valueOf(this.minimum.longValue())) == 0)) {
            minimumLongValue = Long.MIN_VALUE;
        } else {
            minimumLongValue = this.minimum.longValue();
        }
        BigDecimal maximum = input.getBigDecimal("maximum");
        Object exclusiveMaximum = input.get("exclusiveMaximum");
        if (exclusiveMaximum == Boolean.TRUE) {
            this.maximum = maximum;
            this.exclusiveMaximum = true;
        } else if (exclusiveMaximum instanceof Number) {
            this.maximum = input.getBigDecimal("exclusiveMaximum");
            this.exclusiveMaximum = true;
        } else {
            this.maximum = maximum;
            this.exclusiveMaximum = false;
        }
        if (this.maximum == null || !(this.maximum.compareTo(BigDecimal.valueOf(this.maximum.longValue())) == 0)) {
            maximumLongValue = Long.MIN_VALUE;
        } else {
            maximumLongValue = this.maximum.longValue();
        }
        this.multipleOf = input.getBigDecimal("multipleOf");
        if (this.multipleOf == null) {
            this.multipleOfLongValue = Long.MIN_VALUE;
        } else {
            long longValue = multipleOf.longValue();
            if (multipleOf.compareTo(BigDecimal.valueOf(longValue)) == 0) {
                this.multipleOfLongValue = longValue;
            } else {
                this.multipleOfLongValue = Long.MIN_VALUE;
            }
        }
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(Float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONObject toJSONObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
