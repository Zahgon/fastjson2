package com.alibaba.fastjson2.benchmark;

import com.alibaba.fastjson2.JSON;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.IOUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipInputStream;

public class LargeFile3MTest {

    static String str;

    static ObjectMapper mapper = new ObjectMapper();

    static final int COUNT = 100;

    static {
        try (InputStream fis = LargeFile3MTest.class.getClassLoader().getResourceAsStream("data/large-file-3m.json.zip");
            BufferedInputStream bis = new BufferedInputStream(fis);
            ZipInputStream zipIn = new ZipInputStream(bis)) {
            zipIn.getNextEntry();
            str = IOUtils.toString(zipIn, "UTF-8");
        } catch (Throwable ex) {
            ex.printStackTrace();
        }
    }

    @Benchmark
    public void fastjson1(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void fastjson2(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void jackson(Blackhole bh) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Test
    public void fastjson1_perf_test() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Test
    public void fastjson2_perf_test() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void jackson_perf_test() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void fastjson2_perf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void jackson_perf() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void fastjson1_perf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
