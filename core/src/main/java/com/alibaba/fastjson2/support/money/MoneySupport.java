package com.alibaba.fastjson2.support.money;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.reader.*;
import com.alibaba.fastjson2.support.LambdaMiscCodec;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.fastjson2.writer.*;
import java.lang.invoke.*;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import static com.alibaba.fastjson2.util.TypeUtils.*;

public class MoneySupport {

    static Class CLASS_MONETARY;

    static Class CLASS_MONETARY_AMOUNT;

    static Class CLASS_MONETARY_AMOUNT_FACTORY;

    static Class CLASS_DEFAULT_NUMBER_VALUE;

    static Class CLASS_NUMBER_VALUE;

    static Class CLASS_CURRENCY_UNIT;

    static Function<Object, Object> FUNC_CREATE;

    static Supplier<Object> FUNC_GET_DEFAULT_AMOUNT_FACTORY;

    static BiFunction<Object, Object, Object> FUNC_SET_CURRENCY;

    static BiFunction<Object, Object, Number> FUNC_SET_NUMBER;

    static Function<String, Object> FUNC_GET_CURRENCY;

    static Function<Object, BigDecimal> FUNC_NUMBER_VALUE;

    public static ObjectReader createCurrencyUnitReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectReader createMonetaryAmountReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Method METHOD_NUMBER_VALUE_OF;

    public static ObjectReader createNumberValueReader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter createMonetaryAmountWriter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectWriter createNumberValueWriter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object createMonetaryAmount(Object currency, Object number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
