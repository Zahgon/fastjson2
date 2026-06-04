package com.alibaba.fastjson2.benchmark.along;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.benchmark.along.vo.HarmDTO;
import com.alibaba.fastjson2.benchmark.along.vo.SkillCategory;
import com.alibaba.fastjson2.benchmark.along.vo.SkillFire_S2C_Msg;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import org.apache.commons.io.IOUtils;
import org.apache.fory.Fory;
import org.apache.fory.config.Language;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import static com.alibaba.fastjson2.JSONReader.Feature.FieldBased;
import static com.alibaba.fastjson2.JSONReader.Feature.SupportArrayToBean;

public class AlongParseBinaryArrayMapping {

    static final ObjectReaderProvider providerFeatures = new ObjectReaderProvider();

    static final JSONReader.Context contextFeatures;

    static Fory fory;

    static SkillFire_S2C_Msg object;

    static byte[] fastjson2JSONBBytes;

    static byte[] foryBytes;

    static {
        providerFeatures.setDisableAutoType(true);
        providerFeatures.setDisableReferenceDetect(true);
        contextFeatures = new JSONReader.Context(providerFeatures, JSONReader.Feature.SupportArrayToBean, JSONReader.Feature.FieldBased);
        try {
            InputStream is = AlongParseBinaryArrayMapping.class.getClassLoader().getResourceAsStream("data/along.json");
            String str = IOUtils.toString(is, "UTF-8");
            object = JSONReader.of(str, contextFeatures).read(SkillFire_S2C_Msg.class);
            fory = Fory.builder().withLanguage(Language.JAVA).withRefTracking(false).requireClassRegistration(false).withNumberCompressed(true).build();
            fory.register(SkillCategory.class);
            fory.register(SkillFire_S2C_Msg.class);
            fory.register(HarmDTO.class);
            fastjson2JSONBBytes = JSONB.toBytes(object, JSONWriter.Feature.BeanToArray);
            foryBytes = fory.serializeJavaObject(object);
        } catch (Throwable ex) {
            ex.printStackTrace();
        }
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

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
