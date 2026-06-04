package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

public class ObjectReaderImplMethod implements ObjectReader<Method> {

    static final long HASH_DECLARING_CLASS = Fnv.hashCode64("declaringClass");

    static final long HASH_NAME = Fnv.hashCode64("name");

    static final long HASH_PARAMETER_TYPES = Fnv.hashCode64("parameterTypes");

    @Override
    public Method readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Method readArrayMappingJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Method readArrayMappingObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Method readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Method getMethod(long features, String methodName, String declaringClassName, List<String> paramTypeNames) {
        Class declaringClass;
        boolean supportClassForName = (features & JSONReader.Feature.SupportClassForName.mask) != 0;
        if (supportClassForName) {
            declaringClass = TypeUtils.loadClass(declaringClassName);
        } else {
            throw new JSONException("ClassForName not support");
        }
        Class[] paramTypes;
        if (paramTypeNames == null) {
            paramTypes = new Class[0];
        } else {
            paramTypes = new Class[paramTypeNames.size()];
            for (int i = 0; i < paramTypeNames.size(); i++) {
                String paramTypeName = paramTypeNames.get(i);
                paramTypes[i] = TypeUtils.loadClass(paramTypeName);
            }
        }
        try {
            return declaringClass.getDeclaredMethod(methodName, paramTypes);
        } catch (NoSuchMethodException e) {
            throw new JSONException("method not found", e);
        }
    }
}
