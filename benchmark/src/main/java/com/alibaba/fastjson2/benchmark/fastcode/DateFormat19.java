package com.alibaba.fastjson2.benchmark.fastcode;

import com.alibaba.fastjson2.util.DateUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class DateFormat19 {

    static final String pattern = "yyyy-MM-dd HH:mm:ss";

    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);

    static Date date = new Date(1340424794000L);

    static FastDateFormat fastDateFormat = FastDateFormat.getInstance(pattern);

    static String str = new SimpleDateFormat(pattern).format(date);

    static ThreadLocal<SimpleDateFormat> SIMPLE_DATE_FORMAT_LOCAL = ThreadLocal.withInitial(() -> new SimpleDateFormat(pattern));

    //    @Benchmark
    public void javaTimeFormatter(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void commonsFastFormat(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void simpleDateFormat(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void simpleDateFormatThreadLocal(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void fastjsonFormat(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void formatYMDHMS19(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void fastjsonFormat2(Blackhole bh) throws Throwable {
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
