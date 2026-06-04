package com.alibaba.fastjson2.benchmark;

import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.JDKUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import static com.alibaba.fastjson2.util.JDKUtils.*;

public class DateWrite {

    static final ZoneId ZONE_ID_SHANGHAI = ZoneId.of("Asia/Shanghai");

    static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZONE_ID_SHANGHAI);

    static final ThreadLocal<SimpleDateFormat> formatThreadLocal = ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

    static Date[] dates = new Date[12];

    static {
        String[] strings = { "2001-07-01 01:02:03", "2011-06-02 09:02:03", "2021-11-03 02:02:03", "2001-11-14 07:02:03", "2002-10-07 16:02:03", "2003-09-12 15:02:03", "2006-08-16 02:02:03", "2002-01-30 22:02:03", "2009-02-27 01:02:03", "2011-04-26 11:02:03", "2012-06-23 01:02:03", "2022-02-18 09:02:03" };
        for (int i = 0; i < strings.length; i++) {
            LocalDateTime ldt = LocalDateTime.parse(strings[i], formatter);
            long millis = ldt.atZone(ZONE_ID_SHANGHAI).toInstant().toEpochMilli();
            dates[i] = new Date(millis);
        }
    }

    @Benchmark
    public void dateTimeFormatter(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void simpleDateFormat(Blackhole bh) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void formatYYYYMMDDHHMMSS19(Blackhole bh) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String formatYYYYMMDDHHMMSS19(ZoneId zoneId, Date date) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
