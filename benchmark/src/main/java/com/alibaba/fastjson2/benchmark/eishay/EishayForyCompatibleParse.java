package com.alibaba.fastjson2.benchmark.eishay;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.benchmark.eishay.vo.MediaContent;
import org.apache.commons.io.IOUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.io.*;
import java.util.concurrent.TimeUnit;

public class EishayForyCompatibleParse {

    static MediaContent mc;

    static JSONReader.Feature[] features = { JSONReader.Feature.SupportAutoType, JSONReader.Feature.IgnoreNoneSerializable, JSONReader.Feature.UseDefaultConstructorAsPossible, JSONReader.Feature.UseNativeObject, JSONReader.Feature.FieldBased };

    static JSONReader.Context context = new JSONReader.Context(JSONFactory.getDefaultObjectReaderProvider(), features);

    static byte[] jsonbBytes;

    static byte[] foryCompatibleBytes;

    static org.apache.fory.ThreadSafeFory foryCompatible = org.apache.fory.Fory.builder().withLanguage(org.apache.fory.config.Language.JAVA).withRefTracking(true).requireClassRegistration(false).withCompatibleMode(org.apache.fory.config.CompatibleMode.COMPATIBLE).buildThreadSafeFory();

    static {
        try {
            InputStream is = EishayForyCompatibleParse.class.getClassLoader().getResourceAsStream("data/eishay.json");
            String str = IOUtils.toString(is, "UTF-8");
            mc = JSONReader.of(str).read(MediaContent.class);
            jsonbBytes = JSONB.toBytes(mc, EishayForyCompatibleWrite.features);
            foryCompatibleBytes = foryCompatible.serialize(mc);
        } catch (Throwable ex) {
            ex.printStackTrace();
        }
    }

    @Benchmark
    public void jsonb(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void fory(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
