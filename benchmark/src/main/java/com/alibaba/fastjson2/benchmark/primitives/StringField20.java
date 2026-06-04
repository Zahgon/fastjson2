package com.alibaba.fastjson2.benchmark.primitives;

import com.alibaba.fastjson2.JSON;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.IOUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

public class StringField20 {

    static String str;

    static ObjectMapper mapper = new ObjectMapper();

    public StringField20() {
        try {
            InputStream is = StringField20.class.getClassLoader().getResourceAsStream("data/String20_compact.json");
            str = IOUtils.toString(is, "UTF-8");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Benchmark
    public com.alibaba.fastjson2.benchmark.primitives.vo.StringField20 fastjson1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public com.alibaba.fastjson2.benchmark.primitives.vo.StringField20 fastjson2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public com.alibaba.fastjson2.benchmark.primitives.vo.StringField20 jackson() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Test
    public void fastjson2_perf_test() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void fastjson2_perf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Test
    public void fastjson1_perf_test() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void fastjson1_perf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
