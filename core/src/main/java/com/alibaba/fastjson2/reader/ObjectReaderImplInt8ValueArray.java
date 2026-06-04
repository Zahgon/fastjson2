package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONReader.Feature.Base64StringAsByteArray;

class ObjectReaderImplInt8ValueArray extends ObjectReaderPrimitive {

    static final ObjectReaderImplInt8ValueArray INSTANCE = new ObjectReaderImplInt8ValueArray(null);

    static final long HASH_TYPE = Fnv.hashCode64("[B");

    final String format;

    final Function<byte[], Object> builder;

    final long features;

    ObjectReaderImplInt8ValueArray(String format) {
        super(byte[].class);
        this.format = format;
        this.builder = null;
        this.features = 0;
    }

    ObjectReaderImplInt8ValueArray(Function<byte[], Object> builder, String format) {
        super(byte[].class);
        this.format = format;
        this.features = "base64".equals(format) ? Base64StringAsByteArray.mask : 0;
        this.builder = builder;
    }

    @Override
    public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object createInstance(Collection collection, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
