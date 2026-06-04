package com.alibaba.fastjson2.benchmark.primitives;

import com.alibaba.fastjson2.JSONWriter;
import org.openjdk.jmh.infra.Blackhole;
import java.time.LocalDate;

public class LocalDateBench {

    private static final LocalDate VALUE = LocalDate.of(2024, 2, 20);

    public void utf8(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void utf16(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
