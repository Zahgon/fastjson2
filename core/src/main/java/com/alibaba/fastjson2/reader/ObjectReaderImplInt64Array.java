package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONB.Constants.BC_TYPED_ANY;

public final class ObjectReaderImplInt64Array extends ObjectReaderPrimitive {

    static final ObjectReaderImplInt64Array INSTANCE = new ObjectReaderImplInt64Array();

    public static final long HASH_TYPE = Fnv.hashCode64("[Long");

    ObjectReaderImplInt64Array() {
        super(Long[].class);
    }

    @Override
    public Object createInstance(Collection collection, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
