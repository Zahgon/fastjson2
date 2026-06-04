package com.alibaba.fastjson2.benchmark.simdjson;

import com.alibaba.fastjson2.JSON;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import org.simdjson.SimdJsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import static com.alibaba.fastjson2.benchmark.simdjson.SimdJsonPaddingUtil.padded;

@State(Scope.Benchmark)
@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.SECONDS)
public class SchemaBasedParseAndSelectBenchmark {

    private final SimdJsonParser simdJsonParser;

    private final ObjectMapper objectMapper = new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public SchemaBasedParseAndSelectBenchmark() {
        SimdJsonParser p = null;
        try {
            p = new SimdJsonParser();
        } catch (Throwable e) {
            e.printStackTrace();
        }
        simdJsonParser = p;
    }

    private byte[] buffer;

    private byte[] bufferPadded;

    @Setup(Level.Trial)
    public void setup() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public int countUniqueUsersWithDefaultProfile_simdjson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public int countUniqueUsersWithDefaultProfile_simdjsonPadded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @Benchmark
    public int countUniqueUsersWithDefaultProfile_jackson() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public int countUniqueUsersWithDefaultProfile_fastjson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public int countUniqueUsersWithDefaultProfile_wast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public record SimdJsonUser(boolean default_profile, String screen_name) {
    }

    public record SimdJsonStatus(SimdJsonUser user) {
    }

    public record SimdJsonTwitter(List<SimdJsonStatus> statuses) {
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
