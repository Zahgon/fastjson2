package com.alibaba.fastjson2.support;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaders;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriters;
import java.lang.invoke.*;
import java.lang.reflect.*;
import java.math.BigDecimal;
import java.util.function.*;
import static com.alibaba.fastjson2.util.TypeUtils.*;

public class LambdaMiscCodec {

    static volatile boolean hppcError;

    static volatile Throwable errorLast;

    public static ObjectWriter getObjectWriter(Type objectType, Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectReader getObjectReader(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LongFunction createLongFunction(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ToIntFunction createToIntFunction(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ToLongFunction createToLongFunction(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function createFunction(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Supplier createSupplier(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Supplier createSupplier(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BiFunction createBiFunction(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BiFunction createBiFunction(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Class<?> box(Class cls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ConstructorSupplier implements Supplier {

        final Constructor constructor;

        ConstructorSupplier(Constructor constructor) {
            this.constructor = constructor;
        }

        @Override
        public Object get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ConstructorFunction implements Function {

        final Constructor constructor;

        ConstructorFunction(Constructor constructor) {
            this.constructor = constructor;
        }

        @Override
        public Object apply(Object arg0) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ConstructorBiFunction implements BiFunction {

        final Constructor constructor;

        ConstructorBiFunction(Constructor constructor) {
            this.constructor = constructor;
        }

        @Override
        public Object apply(Object arg0, Object arg1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ReflectBiFunction implements BiFunction {

        final Method method;

        ReflectBiFunction(Method method) {
            this.method = method;
        }

        @Override
        public Object apply(Object arg0, Object arg1) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ReflectSupplier implements Supplier {

        final Method method;

        ReflectSupplier(Method method) {
            this.method = method;
        }

        @Override
        public Object get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Function createFunction(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjIntConsumer createObjIntConsumer(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ReflectObjIntConsumer implements ObjIntConsumer {

        final Method method;

        public ReflectObjIntConsumer(Method method) {
            this.method = method;
        }

        @Override
        public void accept(Object object, int value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class FactoryFunction implements Function {

        final Method method;

        FactoryFunction(Method method) {
            this.method = method;
        }

        @Override
        public Object apply(Object arg) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class GetterFunction implements Function {

        final Method method;

        GetterFunction(Method method) {
            this.method = method;
        }

        @Override
        public Object apply(Object arg) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ReflectLongFunction implements LongFunction {

        final Constructor constructor;

        public ReflectLongFunction(Constructor constructor) {
            this.constructor = constructor;
        }

        @Override
        public Object apply(long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ReflectToIntFunction implements ToIntFunction {

        final Method method;

        public ReflectToIntFunction(Method method) {
            this.method = method;
        }

        public int applyAsInt(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static final class ReflectToLongFunction implements ToLongFunction {

        final Method method;

        public ReflectToLongFunction(Method method) {
            this.method = method;
        }

        public long applyAsLong(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
