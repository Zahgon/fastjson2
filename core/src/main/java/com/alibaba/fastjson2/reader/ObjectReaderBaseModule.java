package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.annotation.*;
import com.alibaba.fastjson2.codec.BeanInfo;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.function.impl.*;
import com.alibaba.fastjson2.modules.ObjectReaderAnnotationProcessor;
import com.alibaba.fastjson2.modules.ObjectReaderModule;
import com.alibaba.fastjson2.support.LambdaMiscCodec;
import com.alibaba.fastjson2.support.money.MoneySupport;
import com.alibaba.fastjson2.util.*;
import java.io.*;
import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.*;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.chrono.HijrahDate;
import java.time.chrono.JapaneseDate;
import java.time.chrono.MinguoDate;
import java.time.chrono.ThaiBuddhistDate;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.function.Function;
import java.util.regex.Pattern;
import static com.alibaba.fastjson2.util.BeanUtils.*;

public class ObjectReaderBaseModule implements ObjectReaderModule {

    static Method METHOD_getPermittedSubclasses;

    final ObjectReaderProvider provider;

    final ReaderAnnotationProcessor annotationProcessor;

    public ObjectReaderBaseModule(ObjectReaderProvider provider) {
        this.provider = provider;
        this.annotationProcessor = new ReaderAnnotationProcessor();
    }

    @Override
    public ObjectReaderProvider getProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void init(ObjectReaderProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class ReaderAnnotationProcessor implements ObjectReaderAnnotationProcessor {

        @Override
        public void getBeanInfo(BeanInfo beanInfo, Class<?> objectClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void processJacksonJsonSubTypes(BeanInfo beanInfo, Annotation annotation) {
            Class<? extends Annotation> annotationClass = annotation.getClass();
            BeanUtils.annotationMethods(annotationClass, m -> {
                String name = m.getName();
                try {
                    Object result = m.invoke(annotation);
                    if ("value".equals(name)) {
                        Object[] value = (Object[]) result;
                        if (value.length != 0) {
                            beanInfo.seeAlso = new Class[value.length];
                            beanInfo.seeAlsoNames = new String[value.length];
                            for (int i = 0; i < value.length; i++) {
                                Annotation subTypeAnn = (Annotation) value[i];
                                processJacksonJsonSubTypesType(beanInfo, i, subTypeAnn);
                            }
                        }
                    }
                } catch (Throwable ignored) {
                    // ignored
                }
            });
        }

        private void processJacksonJsonDeserializer(BeanInfo beanInfo, Annotation annotation) {
            Class<? extends Annotation> annotationClass = annotation.getClass();
            BeanUtils.annotationMethods(annotationClass, m -> {
                String name = m.getName();
                try {
                    Object result = m.invoke(annotation);
                    if ("using".equals(name) || "contentUsing".equals(name)) {
                        Class using = processUsing((Class) result);
                        if (using != null) {
                            beanInfo.deserializer = using;
                        }
                    } else if ("builder".equals(name)) {
                        processBuilder(beanInfo, (Class) result);
                    }
                } catch (Throwable ignored) {
                    // ignored
                }
            });
        }

        private void processJacksonJsonTypeInfo(BeanInfo beanInfo, Annotation annotation) {
            Class<? extends Annotation> annotationClass = annotation.getClass();
            BeanUtils.annotationMethods(annotationClass, m -> {
                String name = m.getName();
                try {
                    Object result = m.invoke(annotation);
                    if ("property".equals(name)) {
                        String value = (String) result;
                        if (!value.isEmpty()) {
                            beanInfo.typeKey = value;
                            beanInfo.readerFeatures |= JSONReader.Feature.SupportAutoType.mask;
                        }
                    }
                } catch (Throwable ignored) {
                    // ignored
                }
            });
        }

        private void getBeanInfo(BeanInfo beanInfo, Annotation[] annotations) {
            for (Annotation annotation : annotations) {
                Class<? extends Annotation> annotationType = annotation.annotationType();
                JSONType jsonType = findAnnotation(annotation, JSONType.class);
                if (jsonType != null) {
                    getBeanInfo1x(beanInfo, annotation);
                    if (jsonType == annotation) {
                        continue;
                    }
                }
                if (annotationType == JSONCompiler.class) {
                    JSONCompiler compiler = (JSONCompiler) annotation;
                    if (compiler.value() == JSONCompiler.CompilerOption.LAMBDA) {
                        beanInfo.readerFeatures |= FieldInfo.JIT;
                    }
                }
            }
        }

        void getBeanInfo1x(BeanInfo beanInfo, Annotation annotation) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void processBuilder(BeanInfo beanInfo, Class builderClass) {
            if (builderClass != void.class && builderClass != Void.class) {
                beanInfo.builder = builderClass;
                for (Annotation builderAnnotation : getAnnotations(builderClass)) {
                    Class<? extends Annotation> builderAnnotationClass = builderAnnotation.annotationType();
                    String builderAnnotationName = builderAnnotationClass.getName();
                    if ("com.alibaba.fastjson.annotation.JSONPOJOBuilder".equals(builderAnnotationName) || "com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder".equals(builderAnnotationName)) {
                        getBeanInfo1xJSONPOJOBuilder(beanInfo, builderClass, builderAnnotation, builderAnnotationClass);
                    } else {
                        JSONBuilder jsonBuilder = findAnnotation(builderClass, JSONBuilder.class);
                        if (jsonBuilder != null) {
                            String buildMethodName = jsonBuilder.buildMethod();
                            beanInfo.buildMethod = buildMethod(builderClass, buildMethodName);
                            String withPrefix = jsonBuilder.withPrefix();
                            if (!withPrefix.isEmpty()) {
                                beanInfo.builderWithPrefix = withPrefix;
                            }
                        }
                    }
                }
                if (beanInfo.buildMethod == null) {
                    beanInfo.buildMethod = BeanUtils.buildMethod(builderClass, "build");
                }
                if (beanInfo.buildMethod == null) {
                    beanInfo.buildMethod = BeanUtils.buildMethod(builderClass, "create");
                }
            }
        }

        private void processSeeAlsoAnnotation(BeanInfo beanInfo, Class<?> objectClass) {
            Class mixInSource = provider.mixInCache.get(objectClass);
            if (mixInSource == null) {
                String typeName = objectClass.getName();
                if ("org.apache.commons.lang3.tuple.Triple".equals(typeName)) {
                    provider.mixIn(objectClass, mixInSource = ApacheLang3Support.TripleMixIn.class);
                }
            }
            if (mixInSource != null && mixInSource != objectClass) {
                beanInfo.mixIn = true;
                processSeeAlsoAnnotation(beanInfo, getAnnotations(mixInSource));
            }
            processSeeAlsoAnnotation(beanInfo, getAnnotations(objectClass));
        }

        private void processSeeAlsoAnnotation(BeanInfo beanInfo, Annotation[] annotations) {
            for (Annotation annotation : annotations) {
                Class<? extends Annotation> itemAnnotationType = annotation.annotationType();
                BeanUtils.annotationMethods(itemAnnotationType, m -> {
                    String name = m.getName();
                    try {
                        Object result = m.invoke(annotation);
                        if ("typeName".equals(name)) {
                            String typeName = (String) result;
                            if (!typeName.isEmpty()) {
                                beanInfo.typeName = typeName;
                            }
                        }
                    } catch (Throwable ignored) {
                        // ignored
                    }
                });
            }
        }

        @Override
        public void getFieldInfo(FieldInfo fieldInfo, Class objectClass, Constructor constructor, int paramIndex, Parameter parameter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void getFieldInfo(FieldInfo fieldInfo, Class objectClass, Method method, int paramIndex, Parameter parameter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void getFieldInfo(FieldInfo fieldInfo, Class objectClass, Field field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void getFieldInfo(FieldInfo fieldInfo, Class objectClass, Method method) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void processAnnotation(FieldInfo fieldInfo, Annotation[] annotations) {
            for (Annotation annotation : annotations) {
                Class<? extends Annotation> annotationType = annotation.annotationType();
                JSONField jsonField = findAnnotation(annotation, JSONField.class);
                if (jsonField != null) {
                    getFieldInfo(fieldInfo, jsonField);
                    if (jsonField == annotation) {
                        continue;
                    }
                }
                if (annotationType == JSONCompiler.class) {
                    JSONCompiler compiler = (JSONCompiler) annotation;
                    if (compiler.value() == JSONCompiler.CompilerOption.LAMBDA) {
                        fieldInfo.features |= FieldInfo.JIT;
                    }
                }
                boolean useJacksonAnnotation = JSONFactory.isUseJacksonAnnotation();
                String annotationTypeName = annotationType.getName();
                switch(annotationTypeName) {
                    case "com.fasterxml.jackson.annotation.JsonIgnore":
                        if (useJacksonAnnotation) {
                            processJacksonJsonIgnore(fieldInfo, annotation);
                        }
                        break;
                    case "com.fasterxml.jackson.annotation.JsonAnyGetter":
                        if (useJacksonAnnotation) {
                            fieldInfo.features |= FieldInfo.UNWRAPPED_MASK;
                        }
                        break;
                    case "com.alibaba.fastjson.annotation.JSONField":
                        processJSONField1x(fieldInfo, annotation);
                        break;
                    case "com.fasterxml.jackson.annotation.JsonProperty":
                        if (useJacksonAnnotation) {
                            processJacksonJsonProperty(fieldInfo, annotation);
                        }
                        break;
                    case "com.fasterxml.jackson.annotation.JsonFormat":
                        if (useJacksonAnnotation) {
                            processJacksonJsonFormat(fieldInfo, annotation);
                        }
                        break;
                    case "com.fasterxml.jackson.databind.annotation.JsonDeserialize":
                        if (useJacksonAnnotation) {
                            processJacksonJsonDeserialize(fieldInfo, annotation);
                        }
                        break;
                    case "com.fasterxml.jackson.annotation.JsonAlias":
                        if (useJacksonAnnotation) {
                            processJacksonJsonAlias(fieldInfo, annotation);
                        }
                        break;
                    case "com.google.gson.annotations.SerializedName":
                        if (JSONFactory.isUseGsonAnnotation()) {
                            processGsonSerializedName(fieldInfo, annotation);
                        }
                        break;
                    case "com.fasterxml.jackson.annotation.JsonSetter":
                        if (useJacksonAnnotation) {
                            processJacksonJsonSetter(fieldInfo, annotation);
                        }
                        break;
                    case "com.fasterxml.jackson.annotation.JsonManagedReference":
                        if (useJacksonAnnotation) {
                            fieldInfo.features |= JSONWriter.Feature.ReferenceDetection.mask;
                        }
                        break;
                    case "com.fasterxml.jackson.annotation.JsonBackReference":
                        if (useJacksonAnnotation) {
                            fieldInfo.features |= FieldInfo.BACKR_REFERENCE;
                        }
                        break;
                    default:
                        break;
                }
            }
        }

        private void processJacksonJsonDeserialize(FieldInfo fieldInfo, Annotation annotation) {
            if (!JSONFactory.isUseJacksonAnnotation()) {
                return;
            }
            Class<? extends Annotation> annotationClass = annotation.getClass();
            BeanUtils.annotationMethods(annotationClass, m -> {
                String name = m.getName();
                try {
                    Object result = m.invoke(annotation);
                    switch(name) {
                        case "using":
                            {
                                Class using = processUsing((Class) result);
                                if (using != null) {
                                    fieldInfo.readUsing = using;
                                }
                                break;
                            }
                        case "keyUsing":
                            {
                                Class keyUsing = processUsing((Class) result);
                                if (keyUsing != null) {
                                    fieldInfo.keyUsing = keyUsing;
                                }
                                break;
                            }
                        case "valueUsing":
                            {
                                Class valueUsing = processUsing((Class) result);
                                if (valueUsing != null) {
                                    fieldInfo.keyUsing = valueUsing;
                                }
                                break;
                            }
                        default:
                            break;
                    }
                } catch (Throwable ignored) {
                    // ignored
                }
            });
        }

        private Class processUsing(Class using) {
            String usingName = using.getName();
            String noneClassName0 = "com.fasterxml.jackson.databind.JsonDeserializer$None";
            if (!noneClassName0.equals(usingName) && ObjectReader.class.isAssignableFrom(using)) {
                return using;
            }
            return null;
        }

        private void processJacksonJsonProperty(FieldInfo fieldInfo, Annotation annotation) {
            if (!JSONFactory.isUseJacksonAnnotation()) {
                return;
            }
            Class<? extends Annotation> annotationClass = annotation.getClass();
            BeanUtils.annotationMethods(annotationClass, m -> {
                String name = m.getName();
                try {
                    Object result = m.invoke(annotation);
                    switch(name) {
                        case "value":
                            {
                                String value = (String) result;
                                if (!value.isEmpty() && (fieldInfo.fieldName == null || fieldInfo.fieldName.isEmpty())) {
                                    fieldInfo.fieldName = value;
                                }
                                break;
                            }
                        case "access":
                            {
                                String access = ((Enum) result).name();
                                fieldInfo.ignore = "READ_ONLY".equals(access);
                                break;
                            }
                        case "required":
                            boolean required = (Boolean) result;
                            if (required) {
                                fieldInfo.required = true;
                            }
                            break;
                        default:
                            break;
                    }
                } catch (Throwable ignored) {
                    // ignored
                }
            });
        }

        private void processJacksonJsonSetter(FieldInfo fieldInfo, Annotation annotation) {
            Class<? extends Annotation> annotationClass = annotation.getClass();
            BeanUtils.annotationMethods(annotationClass, m -> {
                String name = m.getName();
                try {
                    Object result = m.invoke(annotation);
                    switch(name) {
                        case "value":
                            {
                                String value = (String) result;
                                if (!value.isEmpty()) {
                                    fieldInfo.fieldName = value;
                                }
                                break;
                            }
                        default:
                            break;
                    }
                } catch (Throwable ignored) {
                    // ignored
                }
            });
        }

        private void processJacksonJsonAlias(FieldInfo fieldInfo, Annotation annotation) {
            Class<? extends Annotation> annotationClass = annotation.getClass();
            BeanUtils.annotationMethods(annotationClass, m -> {
                String name = m.getName();
                try {
                    Object result = m.invoke(annotation);
                    if ("value".equals(name)) {
                        String[] values = (String[]) result;
                        if (values.length != 0) {
                            fieldInfo.alternateNames = values;
                        }
                    }
                } catch (Throwable ignored) {
                    // ignored
                }
            });
        }

        private void processJSONField1x(FieldInfo fieldInfo, Annotation annotation) {
            Class<? extends Annotation> annotationClass = annotation.getClass();
            BeanUtils.annotationMethods(annotationClass, m -> {
                String name = m.getName();
                try {
                    Object result = m.invoke(annotation);
                    switch(name) {
                        case "name":
                            {
                                String value = (String) result;
                                if (!value.isEmpty()) {
                                    fieldInfo.fieldName = value;
                                }
                                break;
                            }
                        case "format":
                            {
                                String format = (String) result;
                                if (!format.isEmpty()) {
                                    format = format.trim();
                                    if (format.indexOf('T') != -1 && !format.contains("'T'")) {
                                        format = format.replace("T", "'T'");
                                    }
                                    fieldInfo.format = format;
                                }
                                break;
                            }
                        case "label":
                            {
                                String label = (String) result;
                                if (!label.isEmpty()) {
                                    fieldInfo.label = label;
                                }
                                break;
                            }
                        case "defaultValue":
                            {
                                String value = (String) result;
                                if (!value.isEmpty()) {
                                    fieldInfo.defaultValue = value;
                                }
                                break;
                            }
                        case "alternateNames":
                            {
                                String[] alternateNames = (String[]) result;
                                if (alternateNames.length != 0) {
                                    if (fieldInfo.alternateNames == null) {
                                        fieldInfo.alternateNames = alternateNames;
                                    } else {
                                        Set<String> nameSet = new LinkedHashSet<>();
                                        nameSet.addAll(Arrays.asList(alternateNames));
                                        nameSet.addAll(Arrays.asList(fieldInfo.alternateNames));
                                        fieldInfo.alternateNames = nameSet.toArray(new String[nameSet.size()]);
                                    }
                                }
                                break;
                            }
                        case "ordinal":
                            {
                                int ordinal = (Integer) result;
                                if (ordinal != 0) {
                                    fieldInfo.ordinal = ordinal;
                                }
                                break;
                            }
                        case "deserialize":
                            {
                                boolean serialize = (Boolean) result;
                                if (!serialize) {
                                    fieldInfo.ignore = true;
                                }
                                break;
                            }
                        case "parseFeatures":
                            {
                                Enum[] features = (Enum[]) result;
                                for (Enum feature : features) {
                                    switch(feature.name()) {
                                        case "SupportAutoType":
                                            fieldInfo.features |= JSONReader.Feature.SupportAutoType.mask;
                                            break;
                                        case "SupportArrayToBean":
                                            fieldInfo.features |= JSONReader.Feature.SupportArrayToBean.mask;
                                            break;
                                        case "InitStringFieldAsEmpty":
                                            fieldInfo.features |= JSONReader.Feature.InitStringFieldAsEmpty.mask;
                                            break;
                                        default:
                                            break;
                                    }
                                }
                                break;
                            }
                        case "deserializeUsing":
                            {
                                Class<?> deserializeUsing = (Class) result;
                                if (ObjectReader.class.isAssignableFrom(deserializeUsing)) {
                                    fieldInfo.readUsing = deserializeUsing;
                                }
                                break;
                            }
                        case "unwrapped":
                            {
                                boolean unwrapped = (Boolean) result;
                                if (unwrapped) {
                                    fieldInfo.features |= FieldInfo.UNWRAPPED_MASK;
                                }
                                break;
                            }
                        default:
                            break;
                    }
                } catch (Throwable ignored) {
                    // ignored
                }
            });
        }

        private void getFieldInfo(FieldInfo fieldInfo, JSONField jsonField) {
            if (jsonField == null) {
                return;
            }
            String jsonFieldName = jsonField.name();
            if (!jsonFieldName.isEmpty()) {
                fieldInfo.fieldName = jsonFieldName;
            }
            String jsonFieldFormat = jsonField.format();
            if (!jsonFieldFormat.isEmpty()) {
                jsonFieldFormat = jsonFieldFormat.trim();
                if (jsonFieldFormat.indexOf('T') != -1 && !jsonFieldFormat.contains("'T'")) {
                    jsonFieldFormat = jsonFieldFormat.replace("T", "'T'");
                }
                fieldInfo.format = jsonFieldFormat;
            }
            String label = jsonField.label();
            if (!label.isEmpty()) {
                label = label.trim();
                fieldInfo.label = label;
            }
            String defaultValue = jsonField.defaultValue();
            if (!defaultValue.isEmpty()) {
                fieldInfo.defaultValue = defaultValue;
            }
            String locale = jsonField.locale();
            if (!locale.isEmpty()) {
                String[] parts = locale.split("_");
                if (parts.length == 2) {
                    fieldInfo.locale = new Locale(parts[0], parts[1]);
                }
            }
            String[] alternateNames = jsonField.alternateNames();
            if (alternateNames.length != 0) {
                if (fieldInfo.alternateNames == null) {
                    fieldInfo.alternateNames = alternateNames;
                } else {
                    Set<String> nameSet = new LinkedHashSet<>(alternateNames.length + fieldInfo.alternateNames.length, 1F);
                    Collections.addAll(nameSet, alternateNames);
                    Collections.addAll(nameSet, fieldInfo.alternateNames);
                    fieldInfo.alternateNames = nameSet.toArray(new String[nameSet.size()]);
                }
            }
            boolean ignore = !jsonField.deserialize();
            if (!fieldInfo.ignore) {
                fieldInfo.ignore = ignore;
            }
            for (JSONReader.Feature feature : jsonField.deserializeFeatures()) {
                fieldInfo.features |= feature.mask;
                if (fieldInfo.ignore && !ignore && feature == JSONReader.Feature.FieldBased) {
                    fieldInfo.ignore = false;
                }
            }
            int ordinal = jsonField.ordinal();
            if (ordinal != 0) {
                fieldInfo.ordinal = ordinal;
            }
            boolean value = jsonField.value();
            if (value) {
                fieldInfo.features |= FieldInfo.VALUE_MASK;
            }
            if (jsonField.unwrapped()) {
                fieldInfo.features |= FieldInfo.UNWRAPPED_MASK;
            }
            if (jsonField.required()) {
                fieldInfo.required = true;
            }
            String schema = jsonField.schema().trim();
            if (!schema.isEmpty()) {
                fieldInfo.schema = schema;
            }
            Class deserializeUsing = jsonField.deserializeUsing();
            if (ObjectReader.class.isAssignableFrom(deserializeUsing)) {
                fieldInfo.readUsing = deserializeUsing;
            }
            String keyName = jsonField.arrayToMapKey().trim();
            if (!keyName.isEmpty()) {
                fieldInfo.arrayToMapKey = keyName;
            }
            Class<?> arrayToMapDuplicateHandler = jsonField.arrayToMapDuplicateHandler();
            if (arrayToMapDuplicateHandler != Void.class) {
                fieldInfo.arrayToMapDuplicateHandler = arrayToMapDuplicateHandler;
            }
            Class<?> contentAs = jsonField.contentAs();
            if (contentAs != Void.class) {
                fieldInfo.contentAs = contentAs;
            }
        }
    }

    private void getBeanInfo1xJSONPOJOBuilder(BeanInfo beanInfo, Class<?> builderClass, Annotation builderAnnatation, Class<? extends Annotation> builderAnnatationClass) {
        BeanUtils.annotationMethods(builderAnnatationClass, method -> {
            try {
                String methodName = method.getName();
                switch(methodName) {
                    case "buildMethodName":
                    case "buildMethod":
                        {
                            String buildMethodName = (String) method.invoke(builderAnnatation);
                            beanInfo.buildMethod = BeanUtils.buildMethod(builderClass, buildMethodName);
                            break;
                        }
                    case "withPrefix":
                        {
                            String withPrefix = (String) method.invoke(builderAnnatation);
                            if (!withPrefix.isEmpty()) {
                                beanInfo.builderWithPrefix = withPrefix;
                            }
                            break;
                        }
                    default:
                        break;
                }
            } catch (Throwable ignored) {
            }
        });
    }

    private void getCreator(BeanInfo beanInfo, Class<?> objectClass, Constructor constructor) {
        if (objectClass.isEnum()) {
            return;
        }
        Annotation[] annotations = getAnnotations(constructor);
        boolean creatorMethod = false;
        for (Annotation annotation : annotations) {
            Class<? extends Annotation> annotationType = annotation.annotationType();
            JSONCreator jsonCreator = findAnnotation(annotation, JSONCreator.class);
            if (jsonCreator != null) {
                String[] createParameterNames = jsonCreator.parameterNames();
                if (createParameterNames.length != 0) {
                    beanInfo.createParameterNames = createParameterNames;
                }
                creatorMethod = true;
                if (jsonCreator == annotation) {
                    continue;
                }
            }
            switch(annotationType.getName()) {
                case "com.alibaba.fastjson.annotation.JSONCreator":
                case "com.alibaba.fastjson2.annotation.JSONCreator":
                    creatorMethod = true;
                    BeanUtils.annotationMethods(annotationType, m1 -> {
                        try {
                            if ("parameterNames".equals(m1.getName())) {
                                String[] createParameterNames = (String[]) m1.invoke(annotation);
                                if (createParameterNames.length != 0) {
                                    beanInfo.createParameterNames = createParameterNames;
                                }
                            }
                        } catch (Throwable ignored) {
                        }
                    });
                    break;
                case "com.fasterxml.jackson.annotation.JsonCreator":
                    if (JSONFactory.isUseJacksonAnnotation()) {
                        creatorMethod = true;
                    }
                    break;
                default:
                    break;
            }
        }
        if (!creatorMethod) {
            return;
        }
        Constructor<?> targetConstructor = null;
        try {
            targetConstructor = objectClass.getDeclaredConstructor(constructor.getParameterTypes());
        } catch (NoSuchMethodException ignored) {
        }
        if (targetConstructor != null) {
            beanInfo.creatorConstructor = targetConstructor;
        }
    }

    private void getCreator(BeanInfo beanInfo, Class<?> objectClass, Method method) {
        if (method.getDeclaringClass() == Enum.class) {
            return;
        }
        String methodName = method.getName();
        if (objectClass.isEnum()) {
            if ("values".equals(methodName)) {
                return;
            }
        }
        Annotation[] annotations = getAnnotations(method);
        boolean creatorMethod = false;
        JSONCreator jsonCreator = null;
        for (Annotation annotation : annotations) {
            Class<? extends Annotation> annotationType = annotation.annotationType();
            jsonCreator = findAnnotation(annotation, JSONCreator.class);
            if (jsonCreator == annotation) {
                continue;
            }
            switch(annotationType.getName()) {
                case "com.alibaba.fastjson.annotation.JSONCreator":
                    creatorMethod = true;
                    BeanUtils.annotationMethods(annotationType, m1 -> {
                        try {
                            if ("parameterNames".equals(m1.getName())) {
                                String[] createParameterNames = (String[]) m1.invoke(annotation);
                                if (createParameterNames.length != 0) {
                                    beanInfo.createParameterNames = createParameterNames;
                                }
                            }
                        } catch (Throwable ignored) {
                        }
                    });
                    break;
                case "com.fasterxml.jackson.annotation.JsonCreator":
                    if (JSONFactory.isUseJacksonAnnotation()) {
                        creatorMethod = true;
                        BeanUtils.annotationMethods(annotationType, m1 -> {
                            try {
                                if ("parameterNames".equals(m1.getName())) {
                                    String[] createParameterNames = (String[]) m1.invoke(annotation);
                                    if (createParameterNames.length != 0) {
                                        beanInfo.createParameterNames = createParameterNames;
                                    }
                                }
                            } catch (Throwable ignored) {
                            }
                        });
                    }
                    break;
                default:
                    break;
            }
        }
        if (jsonCreator != null) {
            String[] createParameterNames = jsonCreator.parameterNames();
            if (createParameterNames.length != 0) {
                beanInfo.createParameterNames = createParameterNames;
            }
            creatorMethod = true;
        }
        if (!creatorMethod) {
            return;
        }
        Method targetMethod = null;
        try {
            targetMethod = objectClass.getDeclaredMethod(methodName, method.getParameterTypes());
        } catch (NoSuchMethodException ignored) {
        }
        if (targetMethod != null) {
            beanInfo.createMethod = targetMethod;
        }
    }

    @Override
    public ReaderAnnotationProcessor getAnnotationProcessor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void getBeanInfo(BeanInfo beanInfo, Class<?> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void getFieldInfo(FieldInfo fieldInfo, Class objectClass, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjectReader getObjectReader(ObjectReaderProvider provider, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ObjectReader typedMap(Class mapType, Class instanceType, Type keyType, Type valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
