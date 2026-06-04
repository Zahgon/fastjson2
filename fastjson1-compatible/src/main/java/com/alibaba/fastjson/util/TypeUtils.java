/*
 * Copyright 1999-2017 Alibaba Group.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.util.KotlinUtils;
import java.io.InputStream;
import java.io.Reader;
import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.*;

/**
 * @author wenshao[szujobs@hotmail.com]
 */
public class TypeUtils {

    static final long FNV1A_64_MAGIC_HASHCODE = 0xcbf29ce484222325L;

    static final long FNV1A_64_MAGIC_PRIME = 0x100000001b3L;

    private static boolean setAccessibleEnable = true;

    public static boolean compatibleWithJavaBean;

    public static boolean compatibleWithFieldName;

    private static boolean transientClassInited;

    private static Class<? extends Annotation> transientClass;

    public static <T> T cast(Object obj, Class<T> clazz, ParserConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> T cast(Object obj, Type type, ParserConfig mapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static <T> T cast(Object obj, ParameterizedType type, ParserConfig mapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> void castItemsTo(ParserConfig mapping, Iterable items, Type itemType, Collection to) {
        for (Object item : items) {
            Object itemValue;
            if (itemType instanceof Class) {
                if (item != null && item.getClass() == JSONObject.class) {
                    itemValue = ((JSONObject) item).toJavaObject((Class<T>) itemType, mapping, 0);
                } else {
                    itemValue = cast(item, (Class<T>) itemType, mapping);
                }
            } else {
                itemValue = cast(item, itemType, mapping);
            }
            to.add(itemValue);
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> T castToJavaBean(Map<String, Object> map, Class<T> clazz, ParserConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type checkPrimitiveArray(GenericArrayType genericArrayType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isProxy(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isGenericParamType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type getGenericParamType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isTransient(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String castToString(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long fnv1a_64_lower(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long fnv1a_64(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long fnv1a_64_extract(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long castToLong(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer castToInt(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean castToBoolean(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long longExtractValue(Number number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <A extends Annotation> A getAnnotation(Class<?> targetClass, Class<A> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <A extends Annotation> A getAnnotationOrCandidate(Class<?> clazz, Class<A> annotationClass) {
        A target = clazz.getAnnotation(annotationClass);
        if (target == null) {
            Annotation[] candidates = clazz.getAnnotations();
            for (Annotation annotation : candidates) {
                target = annotation.annotationType().getAnnotation(annotationClass);
                if (target != null) {
                    break;
                }
            }
        }
        return target;
    }

    public static <A extends Annotation> A getAnnotation(Field field, Class<A> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Class<?> getMixInClass(Class<?> clazz) {
        Type type = JSON.getMixInAnnotations(clazz);
        Class<?> mixInClass = null;
        if (type instanceof Class<?>) {
            mixInClass = (Class<?>) type;
        }
        return mixInClass;
    }

    public static <A extends Annotation> A getAnnotation(Method method, Class<A> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Double castToDouble(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T castToJavaBean(Object obj, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> getClass(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal castToBigDecimal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger castToBigInteger(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object castToTimestamp(final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object castToSqlDate(final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte byteValue(BigDecimal decimal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short shortValue(BigDecimal decimal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int intValue(BigDecimal decimal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long longValue(BigDecimal decimal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Character castToChar(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Short castToShort(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Byte castToByte(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Float castToFloat(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Date castToDate(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Date castToDate(Object value, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] castToBytes(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<FieldInfo> computeGetters(Class<?> clazz, Map<String, String> aliasMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<FieldInfo> computeGetters(Class<?> clazz, Map<String, String> aliasMap, boolean sorted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static //
    List<FieldInfo> //
    computeGetters(//
    Class<?> clazz, //
    JSONType jsonType, //
    Map<String, String> aliasMap, //
    Map<String, Field> fieldCacheMap, //
    boolean sorted, //
    PropertyNamingStrategy propertyNamingStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void computeFields(Class<?> clazz, Map<String, String> aliasMap, PropertyNamingStrategy propertyNamingStrategy, Map<String, FieldInfo> fieldInfoMap, Field[] fields) {
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                continue;
            }
            JSONField fieldAnnotation = TypeUtils.getAnnotation(field, JSONField.class);
            int ordinal = 0, serialzeFeatures = 0, parserFeatures = 0;
            String propertyName = field.getName();
            String label = null;
            if (fieldAnnotation != null) {
                if (!fieldAnnotation.serialize()) {
                    continue;
                }
                ordinal = fieldAnnotation.ordinal();
                serialzeFeatures = SerializerFeature.of(fieldAnnotation.serialzeFeatures());
                parserFeatures = Feature.of(fieldAnnotation.parseFeatures());
                if (fieldAnnotation.name().length() != 0) {
                    propertyName = fieldAnnotation.name();
                }
                if (fieldAnnotation.label().length() != 0) {
                    label = fieldAnnotation.label();
                }
            }
            if (aliasMap != null) {
                propertyName = aliasMap.get(propertyName);
                if (propertyName == null) {
                    continue;
                }
            }
            if (propertyNamingStrategy != null) {
                propertyName = propertyNamingStrategy.translate(propertyName);
            }
            if (!fieldInfoMap.containsKey(propertyName)) {
                FieldInfo fieldInfo = new FieldInfo(propertyName, null, field, clazz, null, ordinal, serialzeFeatures, parserFeatures, null, fieldAnnotation, label);
                fieldInfoMap.put(propertyName, fieldInfo);
            }
        }
    }

    private static List<FieldInfo> getFieldInfos(Class<?> clazz, boolean sorted, Map<String, FieldInfo> fieldInfoMap) {
        List<FieldInfo> fieldInfoList = new ArrayList<>();
        String[] orders = null;
        JSONType annotation = TypeUtils.getAnnotation(clazz, JSONType.class);
        if (annotation != null) {
            orders = annotation.orders();
        }
        if (orders != null && orders.length > 0) {
            LinkedHashMap<String, FieldInfo> map = new LinkedHashMap<>(fieldInfoMap.size());
            for (FieldInfo field : fieldInfoMap.values()) {
                map.put(field.name, field);
            }
            for (String item : orders) {
                FieldInfo field = map.get(item);
                if (field != null) {
                    fieldInfoList.add(field);
                    map.remove(item);
                }
            }
            fieldInfoList.addAll(map.values());
        } else {
            fieldInfoList.addAll(fieldInfoMap.values());
            if (sorted) {
                Collections.sort(fieldInfoList);
            }
        }
        return fieldInfoList;
    }

    static void setAccessible(AccessibleObject obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isKotlin(Class clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Constructor getKotlinConstructor(Constructor[] constructors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Constructor getKotlinConstructor(Constructor[] constructors, String[] paramNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] getKoltinConstructorParameters(Class clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isKotlinIgnore(Class clazz, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isJSONTypeIgnore(Class<?> clazz, String propertyName) {
        JSONType jsonType = TypeUtils.getAnnotation(clazz, JSONType.class);
        if (jsonType != null) {
            // 1、新增 includes 支持，如果 JSONType 同时设置了includes 和 ignores 属性，则以includes为准。
            // 2、个人认为对于大小写敏感的Java和JS而言，使用 equals() 比 equalsIgnoreCase() 更好，改动的唯一风险就是向后兼容性的问题
            // 不过，相信开发者应该都是严格按照大小写敏感的方式进行属性设置的
            String[] fields = jsonType.includes();
            if (fields.length > 0) {
                for (String field : fields) {
                    if (propertyName.equals(field)) {
                        return false;
                    }
                }
                return true;
            } else {
                fields = jsonType.ignores();
                for (String field : fields) {
                    if (propertyName.equals(field)) {
                        return true;
                    }
                }
            }
        }
        if (clazz.getSuperclass() != Object.class && clazz.getSuperclass() != null) {
            return isJSONTypeIgnore(clazz.getSuperclass(), propertyName);
        }
        return false;
    }

    public static JSONField getSuperMethodAnnotation(final Class<?> clazz, final Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getPropertyNameByCompatibleFieldName(Map<String, Field> fieldCacheMap, String methodName, String propertyName, int fromIdx) {
        if (compatibleWithFieldName) {
            if (!fieldCacheMap.containsKey(propertyName)) {
                String tempPropertyName = methodName.substring(fromIdx);
                return fieldCacheMap.containsKey(tempPropertyName) ? tempPropertyName : propertyName;
            }
        }
        return propertyName;
    }

    public static String decapitalize(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * resolve property name from get/set method name
     *
     * @param methodName get/set method name
     * @return property name
     */
    public static String getPropertyNameByMethodName(String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Annotation[][] getParameterAnnotations(Constructor constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class MethodInheritanceComparator implements Comparator<Method> {

        public int compare(Method m1, Method m2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
