package com.alibaba.fastjson2.benchmark.fastcode;

import com.alibaba.fastjson2.util.JDKUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.infra.Blackhole;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.function.BiFunction;
import static java.lang.invoke.MethodType.methodType;

public class DecimalDToString {

    static final BigInteger unscaledVal;

    static int scale = 2;

    static BigDecimal decimal;

    static BiFunction<BigDecimal, Boolean, String> LAYOUT_CHARS;

    static {
        decimal = new BigDecimal("0.09313609545535894707057877894840203225612640380859375");
        unscaledVal = decimal.unscaledValue();
        try {
            MethodHandles.Lookup lookup = JDKUtils.trustedLookup(BigDecimal.class);
            MethodHandle handle = lookup.findVirtual(BigDecimal.class, "layoutChars", methodType(String.class, boolean.class));
            CallSite callSite = LambdaMetafactory.metafactory(lookup, "apply", methodType(BiFunction.class), methodType(Object.class, Object.class, Object.class), handle, methodType(String.class, BigDecimal.class, Boolean.class));
            LAYOUT_CHARS = (BiFunction<BigDecimal, Boolean, String>) callSite.getTarget().invokeExact();
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }

    @Benchmark
    public void toPlainString(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void layoutChars(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void toPlainStringDec(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void toStringCharWithInt8(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void toStringCharWithInt8UTF16(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
