package com.alibaba.fastjson2.benchmark;

import com.alibaba.fastjson2.support.csv.CSVReader;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.infra.Blackhole;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.net.URL;
import java.util.Date;

public class CSVCDCList {

    static final String file = "csv/CDC_STATE_System_E-Cigarette_Legislation_-_Tax.csv";

    @Benchmark
    public void rowCount(Blackhole bh) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void readLines(Blackhole bh) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void readLineValues(Blackhole bh) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
