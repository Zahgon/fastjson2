package com.alibaba.fastjson2.benchmark;

import com.alibaba.fastjson2.benchmark.eishay.EishayParseBinary;
import com.alibaba.fastjson2.support.csv.CSVReader;
import com.univocity.parsers.annotations.Parsed;
import com.univocity.parsers.csv.CsvParserSettings;
import com.univocity.parsers.csv.CsvRoutines;
import lombok.Data;
import org.apache.commons.io.IOUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

public class CSVPerson {

    static final String file = "csv/person.csv";

    static byte[] byteArray;

    static {
        try (InputStream is = EishayParseBinary.class.getClassLoader().getResourceAsStream(file)) {
            String str = IOUtils.toString(is, "UTF-8");
            byteArray = str.getBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Benchmark
    public void fastjson2(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void univocity(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cainiao(Blackhole BH) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Data
    public static class Person {

        @Parsed(index = 0)
        public String name;

        @Parsed(index = 1)
        public Double weight;

        @Parsed(index = 2)
        public Integer age;

        @Parsed(index = 3)
        public String gender;

        @Parsed(index = 4)
        public Integer height;

        @Parsed(index = 5)
        public String address;

        @Parsed(index = 6)
        public Integer id;

        @Parsed(index = 7)
        public Boolean single;
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
