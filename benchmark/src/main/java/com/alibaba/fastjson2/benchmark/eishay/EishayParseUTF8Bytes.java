package com.alibaba.fastjson2.benchmark.eishay;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.benchmark.eishay.vo.MediaContent;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.dslplatform.json.DslJson;
import com.dslplatform.json.runtime.Settings;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import org.apache.commons.io.IOUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

public class EishayParseUTF8Bytes {

    static byte[] utf8Bytes;

    static final ObjectMapper mapper = new ObjectMapper();

    static final Gson gson = new Gson();

    static final DslJson<Object> dslJson = new DslJson<>(Settings.withRuntime().includeServiceLoader());

    static final ObjectReaderProvider featuresProvider;

    static final JSONReader.Context featuresContext;

    static {
        ObjectReaderProvider provider = new ObjectReaderProvider();
        provider.setDisableReferenceDetect(true);
        provider.setDisableJSONB(true);
        provider.setDisableArrayMapping(true);
        provider.setDisableAutoType(true);
        featuresProvider = provider;
        featuresContext = new JSONReader.Context(provider);
        try {
            InputStream is = EishayParseUTF8Bytes.class.getClassLoader().getResourceAsStream("data/eishay_compact.json");
            utf8Bytes = IOUtils.toString(is, "UTF-8").getBytes(StandardCharsets.UTF_8);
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

    //    @Benchmark
    public void fastjson2_charset(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void fastjson2_features(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void dsljson(Blackhole bh) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void jackson(Blackhole bh) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void gson(Blackhole bh) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
