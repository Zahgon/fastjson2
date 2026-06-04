package com.alibaba.fastjson2.benchmark.along;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.benchmark.along.vo.SkillFire_S2C_Msg;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import org.apache.commons.io.IOUtils;
import org.apache.fory.Fory;
import org.apache.fory.config.Language;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

public class AlongWriteBinaryArrayMapping {

    static final ObjectWriterProvider providerFeatures = new ObjectWriterProvider();

    static final JSONWriter.Context contextFeatures;

    static SkillFire_S2C_Msg object;

    static Fory fory;

    static {
        try {
            InputStream is = AlongWriteBinaryArrayMapping.class.getClassLoader().getResourceAsStream("data/along.json");
            String str = IOUtils.toString(is, "UTF-8");
            object = JSONReader.of(str).read(SkillFire_S2C_Msg.class);
            fory = Fory.builder().withLanguage(Language.JAVA).withRefTracking(false).requireClassRegistration(false).withNumberCompressed(true).build();
        } catch (Throwable ex) {
            ex.printStackTrace();
        }
        providerFeatures.setDisableAutoType(true);
        providerFeatures.setDisableReferenceDetect(true);
        contextFeatures = new JSONWriter.Context(providerFeatures, JSONWriter.Feature.BeanToArray, JSONWriter.Feature.FieldBased);
    }

    public int jsonbSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void jsonb(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void jsonbFeatures(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void fory(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int forySize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void json(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public void jsonStr(Blackhole bh) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
