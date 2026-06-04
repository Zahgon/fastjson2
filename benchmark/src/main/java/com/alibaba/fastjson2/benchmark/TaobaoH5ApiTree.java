package com.alibaba.fastjson2.benchmark;

import com.alibaba.fastjson2.JSON;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.IOUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class TaobaoH5ApiTree {

    static String str;

    static ObjectMapper mapper = new ObjectMapper();

    public TaobaoH5ApiTree() {
        try {
            InputStream is = TaobaoH5ApiTree.class.getClassLoader().getResourceAsStream("data/taobao_h5api.json");
            str = IOUtils.toString(is, "UTF-8");
        } catch (Exception ex) {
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

    @Benchmark
    public void wastjson(Blackhole bh) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
