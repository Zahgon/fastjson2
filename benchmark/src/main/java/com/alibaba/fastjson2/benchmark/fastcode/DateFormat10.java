package com.alibaba.fastjson2.benchmark.fastcode;

import com.alibaba.fastjson2.util.DateUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class DateFormat10 {

    static final String pattern = "yyyy-MM-dd";

    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);

    static Date date = new Date(1673323068000L);

    static final String str = "2023-01-10";

    //    @Benchmark
    public void javaTimeDateFormatter(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void fastjson_format(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void fastjson_formatYMD10(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void simpleFormat(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void simpleFormatX(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void simpleParse(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void simpleParseX(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
