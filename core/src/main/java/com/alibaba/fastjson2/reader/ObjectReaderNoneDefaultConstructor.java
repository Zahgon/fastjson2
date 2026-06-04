package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;
import static com.alibaba.fastjson2.JSONB.Constants.BC_NULL;
import static com.alibaba.fastjson2.JSONB.Constants.BC_TYPED_ANY;

public class ObjectReaderNoneDefaultConstructor<T> extends ObjectReaderAdapter<T> {

    final String[] paramNames;

    final FieldReader[] setterFieldReaders;

    final Function<Map<Long, Object>, T> creatorFunction;

    final Map<Long, FieldReader> paramFieldReaderMap;

    final Constructor noneDefaultConstructor;

    final BiFunction bifunction;

    final Function function;

    final FactoryFunction factoryFunction;

    public ObjectReaderNoneDefaultConstructor(Class objectClass, String typeKey, String typeName, long features, Function<Map<Long, Object>, T> creator, List<Constructor> alternateConstructors, String[] paramNames, FieldReader[] paramFieldReaders, FieldReader[] setterFieldReaders, Class[] seeAlso, String[] seeAlsoNames) {
        super(objectClass, typeKey, typeName, features, null, null, null, seeAlso, seeAlsoNames, null, concat(paramFieldReaders, setterFieldReaders));
        this.paramNames = paramNames;
        this.creatorFunction = creator;
        this.setterFieldReaders = setterFieldReaders;
        this.paramFieldReaderMap = new HashMap<>();
        for (FieldReader paramFieldReader : paramFieldReaders) {
            paramFieldReaderMap.put(paramFieldReader.fieldNameHash, paramFieldReader);
        }
        if (creatorFunction instanceof ConstructorFunction) {
            noneDefaultConstructor = ((ConstructorFunction) creator).constructor;
        } else {
            noneDefaultConstructor = null;
        }
        if (creator instanceof ConstructorFunction) {
            bifunction = ((ConstructorFunction<T>) creator).biFunction;
            function = ((ConstructorFunction<T>) creator).function;
            factoryFunction = null;
        } else if (creator instanceof FactoryFunction) {
            bifunction = ((FactoryFunction<T>) creator).biFunction;
            function = ((FactoryFunction<T>) creator).function;
            factoryFunction = (FactoryFunction) creator;
        } else {
            bifunction = null;
            function = null;
            factoryFunction = null;
        }
    }

    static FieldReader[] concat(FieldReader[] a, FieldReader[] b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public Collection<FieldReader> getParameterFieldReaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T createInstanceNoneDefaultConstructor(Map<Long, Object> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readJSONBObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readArrayMappingObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T readObject(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T readFromCSV(JSONReader jsonReader, Type fieldType, Object fieldName, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T createInstance(Collection collection, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T createInstance(Map map, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T createInstance(Object[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
