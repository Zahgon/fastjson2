package com.alibaba.fastjson2.benchmark.fastcode;

import com.alibaba.fastjson2.util.JDKUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;
import static com.alibaba.fastjson2.util.IOUtils.PACKED_DIGITS;
import static com.alibaba.fastjson2.util.JDKUtils.*;

public class LocalDateTimeFormat19 {

    static final String pattern = "yyyy-MM-dd HH:mm:ss";

    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);

    static LocalDateTime ldt = LocalDateTime.of(2023, 8, 16, 20, 21, 15);

    @Benchmark
    public void javaTimeFormatter(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void formatYMDHMS19(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void formatYMDHMS19_o(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatYMDHMS19(LocalDateTime ldt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String formatYMDHMS19_o(LocalDateTime ldt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
