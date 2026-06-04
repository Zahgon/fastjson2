package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.internal.asm.ASMUtils;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.*;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;

@SuppressWarnings({ "rawtypes", "unchecked" })
final class ConstructorFunction<T> implements Function<Map<Long, Object>, T> {

    final Constructor constructor;

    final Function function;

    final BiFunction biFunction;

    final Parameter[] parameters;

    final String[] paramNames;

    final boolean marker;

    final long[] hashCodes;

    final List<Constructor> alternateConstructors;

    Map<Set<Long>, Constructor> alternateConstructorMap;

    Map<Set<Long>, String[]> alternateConstructorNames;

    Map<Set<Long>, long[]> alternateConstructorNameHashCodes;

    Map<Set<Long>, Type[]> alternateConstructorArgTypes;

    ConstructorFunction(List<Constructor> alternateConstructors, Constructor constructor, Function function, BiFunction biFunction, Constructor markerConstructor, String... paramNames) {
        this.function = function;
        this.biFunction = biFunction;
        this.marker = markerConstructor != null;
        this.constructor = marker ? markerConstructor : constructor;
        this.parameters = constructor.getParameters();
        this.paramNames = paramNames;
        this.hashCodes = new long[parameters.length];
        for (int i = 0; i < parameters.length; i++) {
            String name;
            if (i < paramNames.length) {
                name = paramNames[i];
            } else {
                name = parameters[i].getName();
            }
            if (name == null) {
                name = "arg" + i;
            }
            hashCodes[i] = Fnv.hashCode64(name);
        }
        this.alternateConstructors = alternateConstructors;
        if (alternateConstructors != null) {
            final int size = alternateConstructors.size();
            alternateConstructorMap = new HashMap<>(size, 1F);
            alternateConstructorNames = new HashMap<>(size, 1F);
            alternateConstructorArgTypes = new HashMap<>(size, 1F);
            alternateConstructorNameHashCodes = new HashMap<>(size, 1F);
            for (int i = 0; i < size; i++) {
                Constructor alternateConstructor = alternateConstructors.get(i);
                alternateConstructor.setAccessible(true);
                String[] parameterNames = ASMUtils.lookupParameterNames(alternateConstructor);
                Parameter[] parameters = alternateConstructor.getParameters();
                FieldInfo fieldInfo = new FieldInfo();
                ObjectReaderProvider provider = JSONFactory.getDefaultObjectReaderProvider();
                for (int j = 0; j < parameters.length && j < parameterNames.length; j++) {
                    fieldInfo.init();
                    Parameter parameter = parameters[j];
                    provider.getFieldInfo(fieldInfo, alternateConstructor.getDeclaringClass(), alternateConstructor, j, parameter);
                    if (fieldInfo.fieldName != null) {
                        parameterNames[j] = fieldInfo.fieldName;
                    }
                }
                long[] parameterNameHashCodes = new long[parameterNames.length];
                Type[] parameterTypes = alternateConstructor.getGenericParameterTypes();
                Set<Long> paramHashCodes = new HashSet<>(parameterNames.length);
                for (int j = 0; j < parameterNames.length; j++) {
                    long hashCode64 = Fnv.hashCode64(parameterNames[j]);
                    parameterNameHashCodes[j] = hashCode64;
                    paramHashCodes.add(hashCode64);
                }
                alternateConstructorMap.put(paramHashCodes, alternateConstructor);
                alternateConstructorNames.put(paramHashCodes, parameterNames);
                alternateConstructorNameHashCodes.put(paramHashCodes, parameterNameHashCodes);
                alternateConstructorArgTypes.put(paramHashCodes, parameterTypes);
            }
        }
    }

    @Override
    public T apply(Map<Long, Object> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
