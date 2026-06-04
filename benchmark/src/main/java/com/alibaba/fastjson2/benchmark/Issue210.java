package com.alibaba.fastjson2.benchmark;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONPath;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.runner.RunnerException;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Issue210 {

    static final JSONPath jsonPath = JSONPath.of("$.password");

    static final Sha256BiFunction callbackBiFunction = new Sha256BiFunction();

    static final JSONObject object;

    static final Bean bean;

    static {
        bean = new Bean();
        bean.password = "12345678";
        object = JSONObject.of("password", bean.password);
    }

    @Benchmark
    public void objectSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public void beanSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class Sha256BiFunction implements BiFunction {

        @Override
        public Object apply(Object o, Object o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class Sha256 implements Function {

        @Override
        public Object apply(Object val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Bean {

        private String password;

        public Bean() {
        }

        public String getPassword() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPassword(String password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static void main(String[] args) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
