package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.annotation.JSONCreator;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.support.LambdaMiscCodec;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.lang.reflect.Type;
import java.util.function.BiFunction;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONB.Constants.BC_TYPED_ANY;

public interface ApacheLang3Support {

    interface TripleMixIn<L, M, R> {

        @JSONCreator
        static <L, M, R> Object of(L left, M middle, R right) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    class PairReader implements ObjectReader {

        static final long LEFT = Fnv.hashCode64("left");

        static final long RIGHT = Fnv.hashCode64("right");

        final Class objectClass;

        final Type leftType;

        final Type rightType;

        final BiFunction of;

        public PairReader(Class objectClass, Type leftType, Type rightType) {
            this.objectClass = objectClass;
            this.leftType = leftType;
            this.rightType = rightType;
            try {
                of = LambdaMiscCodec.createBiFunction(objectClass.getMethod("of", Object.class, Object.class));
            } catch (NoSuchMethodException e) {
                throw new JSONException("Pair.of method not found", e);
            }
        }

        @Override
        public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    class PairWriter implements ObjectWriter {

        final Class objectClass;

        final String typeName;

        final long typeNameHash;

        Function left;

        Function right;

        byte[] typeNameJSONB;

        static final byte[] leftName = JSONB.toBytes("left");

        static final byte[] rightName = JSONB.toBytes("right");

        public PairWriter(Class objectClass) {
            this.objectClass = objectClass;
            this.typeName = objectClass.getName();
            this.typeNameHash = Fnv.hashCode64(typeName);
        }

        @Override
        public void writeJSONB(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Object getLeft(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Object getRight(Object object) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
