package com.alibaba.fastjson2.benchmark;

import com.alibaba.fastjson2.util.DateUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class DateParse {

    static final String[] dates = { "2001-07-01 01:02:03", "2011-06-02 09:02:03", "2021-11-03 02:02:03", "2001-11-14 07:02:03", "2002-10-07 16:02:03", "2003-09-12 15:02:03", "2006-08-16 02:02:03", "2002-01-30 22:02:03", "2009-02-27 01:02:03", "2011-04-26 11:02:03", "2012-06-23 01:02:03", "2022-02-18 09:02:03" };

    static ThreadLocal<SimpleDateFormat> formatThreadLocal = ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

    static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    static final ZoneId DEFAULT_ZONE_ID = ZoneId.systemDefault();

    static final ZoneId SHANGHAI_ZONE_ID = "Asia/Shanghai".equals(DEFAULT_ZONE_ID.getId()) ? DEFAULT_ZONE_ID : ZoneId.of("Asia/Shanghai");

    static final ZoneOffset SHANGHAI_ZONE_OFFSET = SHANGHAI_ZONE_ID.getRules().getOffset(LocalDateTime.of(LocalDate.of(1992, 1, 1), LocalTime.MIN));

    @Benchmark
    public void simpleDateFormat(Blackhole bh) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void dateTimeFormatter(Blackhole bh) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void localDateTimeParse(Blackhole bh) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void parseYYYYMMDDHHMMSS19(Blackhole bh) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Date parseYYYYMMDDHHMMSS19(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
