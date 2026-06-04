package com.alibaba.fastjson2.benchmark;

import com.alibaba.fastjson2.benchmark.eishay.EishayParseBinary;
import com.alibaba.fastjson2.support.csv.CSVReader;
import com.univocity.parsers.annotations.Parsed;
import com.univocity.parsers.csv.CsvParserSettings;
import com.univocity.parsers.csv.CsvRoutines;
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
import java.util.concurrent.TimeUnit;

public class CSVBank {

    static final String file = "csv/banklist.csv";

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

    public static class Bank {

        @Parsed(index = 0)
        public String bankName;

        @Parsed(index = 1)
        public String city;

        @Parsed(index = 2)
        public String state;

        @Parsed(index = 3)
        public Integer cert;

        @Parsed(index = 4)
        public String acquiringInstitution;

        @Parsed(index = 5)
        public String closingDate;

        @Parsed(index = 6)
        public Integer fund;
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
