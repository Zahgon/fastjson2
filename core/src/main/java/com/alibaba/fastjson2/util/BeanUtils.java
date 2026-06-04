package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.annotation.JSONType;
import com.alibaba.fastjson2.codec.BeanInfo;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.modules.ObjectCodecProvider;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.writer.ObjectWriter;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.annotation.Inherited;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.*;
import java.util.function.Consumer;
import static com.alibaba.fastjson2.util.JDKUtils.ANDROID_SDK_INT;
import static com.alibaba.fastjson2.util.JDKUtils.JVM_VERSION;

/**
 * @author Bob Lee
 * @author Jesse Wilson
 * @author Shaojin Wen
 * @author poo0054
 */
public abstract class BeanUtils {

    static final Type[] EMPTY_TYPE_ARRAY = new Type[] {};

    static final ConcurrentMap<Class, Field[]> fieldCache = new ConcurrentHashMap<>();

    static final ConcurrentMap<Class, Map<String, Field>> fieldMapCache = new ConcurrentHashMap<>();

    static final ConcurrentMap<Class, Field[]> declaredFieldCache = new ConcurrentHashMap<>();

    static final ConcurrentMap<Class, Method[]> methodCache = new ConcurrentHashMap<>();

    static final ConcurrentMap<Class, Constructor[]> constructorCache = new ConcurrentHashMap<>();

    private static volatile Class RECORD_CLASS;

    private static volatile Method RECORD_GET_RECORD_COMPONENTS;

    private static volatile Method RECORD_COMPONENT_GET_NAME;

    public static final String SUPER = "$super$";

    // com.alibaba.fastjson2.util.BeanUtilsTest.buildIgnores
    static final long[] IGNORE_CLASS_HASH_CODES = { -9214723784238596577L, -9030616758866828325L, -8335274122997354104L, -6963030519018899258L, -4863137578837233966L, -3653547262287832698L, -2819277587813726773L, -2669552864532011468L, -2458634727370886912L, -2291619803571459675L, -1811306045128064037L, -864440709753525476L, -779604756358333743L, 8731803887940231L, 1616814008855344660L, 2164749833121980361L, 2688642392827789427L, 3724195282986200606L, 3742915795806478647L, 3977020351318456359L, 4775491097662790952L, 4882459834864833642L, 6033839080488254886L, 7981148566008458638L, 8344106065386396833L, 9215465129261900012L };

    public static String[] getRecordFieldNames(Class<?> recordType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void fields(Class objectClass, Consumer<Field> fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method getMethod(Class objectClass, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method fluentSetter(Class objectClass, String methodName, Class paramType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method getMethod(Class objectClass, Method signature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Field getDeclaredField(Class objectClass, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type resolveCollectionItemType(Type fieldTypeResolved, Class<?> fieldClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method getSetter(Class objectClass, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ignore static fields
     */
    public static void declaredFields(Class objectClass, Consumer<Field> fieldConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void staticMethod(Class objectClass, Consumer<Method> methodConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method buildMethod(Class objectClass, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void constructor(Class objectClass, Consumer<Constructor> constructorConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Constructor[] getConstructor(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasPublicDefaultConstructor(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Constructor getDefaultConstructor(Class objectClass, boolean includeNoneStaticMember) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setters(Class objectClass, Consumer<Method> methodConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setters(Class objectClass, Class mixin, Consumer<Method> methodConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setters(Class objectClass, BeanInfo beanInfo, Class mixin, Consumer<Method> methodConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setters(Class objectClass, boolean checkPrefix, Consumer<Method> methodConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void annotationMethods(Class objectClass, Consumer<Method> methodConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isWriteEnumAsJavaBean(Class clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] getEnumAnnotationNames(Class enumClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Member getEnumValueField(Class enumClass, ObjectCodecProvider mixinProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void getters(Class objectClass, Consumer<Method> methodConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void getters(Class objectClass, Class mixinSource, Consumer<Method> methodConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void getters(Class objectClass, Class mixinSource, boolean kotlin, Consumer<Method> methodConsumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Method[] getMethods(Class objectClass) {
        Method[] methods;
        try {
            if (isRecord(objectClass)) {
                methods = getRecordMethods(objectClass);
            } else {
                methods = objectClass.getMethods();
            }
        } catch (NoClassDefFoundError ignored) {
            methods = new Method[0];
        }
        return methods;
    }

    private static Method[] getRecordMethods(Class<?> recordClass) {
        if (JVM_VERSION < 14 && ANDROID_SDK_INT < 33) {
            return new Method[0];
        }
        try {
            if (RECORD_GET_RECORD_COMPONENTS == null) {
                RECORD_GET_RECORD_COMPONENTS = Class.class.getMethod("getRecordComponents");
            }
            if (RECORD_COMPONENT_GET_NAME == null) {
                Class<?> c = Class.forName("java.lang.reflect.RecordComponent");
                RECORD_COMPONENT_GET_NAME = c.getMethod("getName");
            }
            final Object[] components = (Object[]) RECORD_GET_RECORD_COMPONENTS.invoke(recordClass);
            final Method[] allMethods = recordClass.getMethods();
            String[] componentNames = new String[components.length];
            for (int i = 0; i < components.length; i++) {
                componentNames[i] = (String) RECORD_COMPONENT_GET_NAME.invoke(components[i]);
            }
            Method[] orderedComponents = new Method[components.length];
            boolean[] isComponentMethod = new boolean[allMethods.length];
            for (int i = 0; i < allMethods.length; i++) {
                Method method = allMethods[i];
                if (method.getParameterCount() == 0) {
                    String methodName = method.getName();
                    for (int j = 0; j < componentNames.length; j++) {
                        if (componentNames[j].equals(methodName)) {
                            if (orderedComponents[j] == null) {
                                orderedComponents[j] = method;
                                isComponentMethod[i] = true;
                            }
                            break;
                        }
                    }
                }
            }
            Method[] results = new Method[allMethods.length];
            int index = 0;
            for (Method m : orderedComponents) {
                if (m != null) {
                    results[index++] = m;
                }
            }
            for (int i = 0; i < allMethods.length; i++) {
                if (!isComponentMethod[i]) {
                    results[index++] = allMethods[i];
                }
            }
            return results;
        } catch (Exception e) {
            throw new RuntimeException(String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", e.getClass().getName(), e.getMessage()), e);
        }
    }

    private static boolean isJSONField(AnnotatedElement element) {
        Annotation[] annotations = element.getAnnotations();
        for (Annotation annotation : annotations) {
            String annotationTypeName = annotation.annotationType().getName();
            switch(annotationTypeName) {
                case "com.alibaba.fastjson.annotation.JSONField":
                case "com.alibaba.fastjson2.annotation.JSONField":
                    return true;
                case "com.fasterxml.jackson.annotation.JsonValue":
                case "com.fasterxml.jackson.annotation.JsonRawValue":
                case "com.fasterxml.jackson.annotation.JsonProperty":
                case "com.fasterxml.jackson.annotation.JsonUnwrapped":
                    if (JSONFactory.isUseJacksonAnnotation()) {
                        return true;
                    }
                    break;
                default:
                    break;
            }
        }
        return false;
    }

    static boolean ignore(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isRecord(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String setterName(String methodName, String namingStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String setterName(String methodName, int prefixLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getterName(Method method, String namingStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getterName(Method method, boolean kotlin, String namingStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Field getField(Class objectClass, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Field getField(Class objectClass, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getterName(String methodName, String namingStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String pascal(String methodName, int methodNameLength, int prefixLength) {
        char[] chars = new char[methodNameLength - prefixLength];
        methodName.getChars(prefixLength, methodNameLength, chars, 0);
        char c0 = chars[0];
        if (c0 >= 'a' && c0 <= 'z' && chars.length > 1) {
            chars[0] = (char) (c0 - 32);
        } else if (c0 == '_' && chars.length > 2) {
            char c1 = chars[1];
            if (c1 >= 'a' && c1 <= 'z' && chars[2] >= 'a' && chars[2] <= 'z') {
                chars[1] = (char) (c1 - 32);
            }
        }
        return new String(chars);
    }

    public static String fieldName(String methodName, String namingStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String snakeCase(String methodName, int prefixLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String upperCamelWith(String methodName, int prefixLength, char separator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String underScores(String methodName, int prefixLength, boolean upper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String dashes(String methodName, int prefixLength, boolean upper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String dots(String methodName, int prefixLength, boolean upper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type getFieldType(TypeReference typeReference, Class<?> raw, Member field, Type fieldType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type getParamType(TypeReference type, Class<?> raw, Class declaringClass, Parameter field, Type fieldType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a new parameterized type, applying {@code typeArguments} to
     * {@code rawType} and enclosed by {@code ownerType}.
     *
     * @return a {@link java.io.Serializable serializable} parameterized type.
     */
    public static ParameterizedType newParameterizedTypeWithOwner(Type ownerType, Type rawType, Type... typeArguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns an array type whose elements are all instances of
     * {@code componentType}.
     *
     * @return a {@link java.io.Serializable serializable} generic array type.
     */
    public static GenericArrayType arrayOf(Type componentType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a type that represents an unknown type that extends {@code bound}.
     * For example, if {@code bound} is {@code CharSequence.class}, this returns
     * {@code ? extends CharSequence}. If {@code bound} is {@code Object.class},
     * this returns {@code ?}, which is shorthand for {@code ? extends Object}.
     */
    public static WildcardType subtypeOf(Type bound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a type that represents an unknown supertype of {@code bound}. For
     * example, if {@code bound} is {@code String.class}, this returns {@code ?
     * super String}.
     */
    public static WildcardType supertypeOf(Type bound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a type that is functionally equal but not necessarily equal
     * according to {@link Object#equals(Object) Object.equals()}. The returned
     * type is {@link java.io.Serializable}.
     */
    public static Type canonicalize(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> getRawType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean equal(Object a, Object b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if {@code a} and {@code b} are equal.
     */
    public static boolean equals(Type a, Type b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int hashCodeOrZero(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String typeToString(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the generic supertype for {@code supertype}. For example, given a class {@code
     * IntegerSet}, the result for when supertype is {@code Set.class} is {@code Set<Integer>} and the
     * result when the supertype is {@code Collection.class} is {@code Collection<Integer>}.
     */
    static Type getGenericSupertype(Type context, Class<?> rawType, Class<?> toResolve) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type resolve(Type context, Class<?> contextRawType, Type toResolve) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Type resolve(Type context, Class<?> contextRawType, Type toResolve, Map<TypeVariable<?>, Type> visitedTypeVariables) {
        // this implementation is made a little more complicated in an attempt to avoid object-creation
        TypeVariable<?> resolving = null;
        while (true) {
            if (toResolve instanceof TypeVariable) {
                TypeVariable<?> typeVariable = (TypeVariable<?>) toResolve;
                Type previouslyResolved = visitedTypeVariables.get(typeVariable);
                if (previouslyResolved != null) {
                    // cannot reduce due to infinite recursion
                    return (previouslyResolved == Void.TYPE) ? toResolve : previouslyResolved;
                }
                // Insert a placeholder to mark the fact that we are in the process of resolving this type
                visitedTypeVariables.put(typeVariable, Void.TYPE);
                if (resolving == null) {
                    resolving = typeVariable;
                }
                toResolve = resolveTypeVariable(context, contextRawType, typeVariable);
                if (toResolve == typeVariable) {
                    break;
                }
            } else if (toResolve instanceof Class && ((Class<?>) toResolve).isArray()) {
                Class<?> original = (Class<?>) toResolve;
                Type componentType = original.getComponentType();
                Type newComponentType = resolve(context, contextRawType, componentType, visitedTypeVariables);
                toResolve = equal(componentType, newComponentType) ? original : arrayOf(newComponentType);
                break;
            } else if (toResolve instanceof GenericArrayType) {
                GenericArrayType original = (GenericArrayType) toResolve;
                Type componentType = original.getGenericComponentType();
                Type newComponentType = resolve(context, contextRawType, componentType, visitedTypeVariables);
                toResolve = equal(componentType, newComponentType) ? original : arrayOf(newComponentType);
                break;
            } else if (toResolve instanceof ParameterizedType) {
                ParameterizedType original = (ParameterizedType) toResolve;
                Type ownerType = original.getOwnerType();
                Type newOwnerType = resolve(context, contextRawType, ownerType, visitedTypeVariables);
                boolean changed = !equal(newOwnerType, ownerType);
                Type[] args = original.getActualTypeArguments();
                for (int i = 0, length = args.length; i < length; i++) {
                    Type arg = args[i];
                    if (arg == String.class) {
                        continue;
                    }
                    Type resolvedTypeArgument = resolve(context, contextRawType, arg, visitedTypeVariables);
                    if (!equal(resolvedTypeArgument, arg)) {
                        if (!changed) {
                            args = args.clone();
                            changed = true;
                        }
                        args[i] = resolvedTypeArgument;
                    }
                }
                toResolve = changed ? newParameterizedTypeWithOwner(newOwnerType, original.getRawType(), args) : original;
                break;
            } else if (toResolve instanceof WildcardType) {
                WildcardType original = (WildcardType) toResolve;
                Type[] originalLowerBound = original.getLowerBounds();
                Type[] originalUpperBound = original.getUpperBounds();
                if (originalLowerBound.length == 1) {
                    Type lowerBound = resolve(context, contextRawType, originalLowerBound[0], visitedTypeVariables);
                    if (lowerBound != originalLowerBound[0]) {
                        toResolve = supertypeOf(lowerBound);
                        break;
                    }
                } else if (originalUpperBound.length == 1) {
                    Type upperBound = resolve(context, contextRawType, originalUpperBound[0], visitedTypeVariables);
                    if (upperBound != originalUpperBound[0]) {
                        toResolve = subtypeOf(upperBound);
                        break;
                    }
                }
                break;
            } else {
                break;
            }
        }
        // ensure that any in-process resolution gets updated with the final result
        if (resolving != null) {
            visitedTypeVariables.put(resolving, toResolve);
        }
        return toResolve;
    }

    static Type resolveTypeVariable(Type context, Class<?> contextRawType, TypeVariable<?> unknown) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int indexOf(Object[] array, Object toFind) {
        for (int i = 0, length = array.length; i < length; i++) {
            if (toFind.equals(array[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    /**
     * Returns the declaring class of {@code typeVariable}, or {@code null} if it was not declared by
     * a class.
     */
    private static Class<?> declaringClassOf(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        return genericDeclaration instanceof Class ? (Class<?>) genericDeclaration : null;
    }

    static void checkNotPrimitive(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find the first annotation of {@code annotationType} that is either
     * <em>directly present</em>, <em>meta-present</em>, or <em>indirectly
     * present</em> on the supplied {@code element}.
     *
     * <p>If the element is a class and the annotation is neither <em>directly
     * present</em> nor <em>meta-present</em> on the class, this method will additionally search on
     * interfaces implemented by the class before finding an annotation that is <em>indirectly
     * present</em> on the class.
     *
     * @param element the element on which to search for the annotation
     * @param annotationType the annotation type of need to search
     * @param <A> the annotation
     * @return the searched annotation type
     */
    public static <A extends Annotation> A findAnnotation(AnnotatedElement element, Class<A> annotationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the {@code annotation}'s annotationType is not {@code annotationType}, then to find the
     * first annotation of {@code annotationType} that is either
     * <em>directly present</em>, <em>meta-present</em>, or <em>indirectly
     * present</em> on the supplied {@code element}.
     *
     * @param annotation annotation
     * @param annotationType the annotation type of need to search
     * @param <A> the searched annotation type
     * @return the searched annotation
     */
    @SuppressWarnings("unchecked")
    public static <A extends Annotation> A findAnnotation(Annotation annotation, Class<A> annotationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find the first annotation of {@code annotationType} that is either
     * <em>directly present</em>, <em>meta-present</em>, or <em>indirectly
     * present</em> on the supplied {@code element}.
     *
     * <p>If the element is a class and the annotation is neither <em>directly
     * present</em> nor <em>meta-present</em> on the class, this method will additionally search on
     * interfaces implemented by the class before finding an annotation that is <em>indirectly
     * present</em> on the class.
     *
     * @param element the element on which to search for the annotation
     * @param annotationType the annotation type of need to search
     * @param inherited whether has {@link Inherited}
     * @param visited this annotation whether visited
     * @param <A> the annotation type
     * @return the searched annotation
     */
    private static <A extends Annotation> A findAnnotation(AnnotatedElement element, Class<A> annotationType, boolean inherited, Set<Annotation> visited) {
        if (element == null || annotationType == null) {
            return null;
        }
        A annotation = element.getDeclaredAnnotation(annotationType);
        if (annotation != null) {
            return annotation;
        }
        Annotation[] declaredAnnotations = element.getDeclaredAnnotations();
        A directMetaAnnotation = findMetaAnnotation(annotationType, declaredAnnotations, inherited, visited);
        if (directMetaAnnotation != null) {
            return directMetaAnnotation;
        }
        if (element instanceof Class) {
            Class<?> clazz = (Class<?>) element;
            for (Class<?> ifc : clazz.getInterfaces()) {
                if (ifc != Annotation.class) {
                    A annotationOnInterface = findAnnotation(ifc, annotationType, inherited, visited);
                    if (annotationOnInterface != null) {
                        return annotationOnInterface;
                    }
                }
            }
            if (inherited) {
                Class<?> superclass = clazz.getSuperclass();
                if (superclass != null && superclass != Object.class) {
                    A annotationOnSuperclass = findAnnotation(superclass, annotationType, true, visited);
                    if (annotationOnSuperclass != null) {
                        return annotationOnSuperclass;
                    }
                }
            }
        }
        return findMetaAnnotation(annotationType, getAnnotations(element), inherited, visited);
    }

    /**
     * Find meta-present on indirectly present annotations.
     *
     * @param annotationType the annotation type of need to search
     * @param candidates annotations for candidates
     * @param inherited whether has {@link Inherited}
     * @param visited this annotation whether visited
     * @param <A> the annotation type
     * @return the searched annotation
     */
    private static <A extends Annotation> A findMetaAnnotation(Class<A> annotationType, Annotation[] candidates, boolean inherited, Set<Annotation> visited) {
        for (Annotation candidateAnnotation : candidates) {
            Class<? extends Annotation> candidateAnnotationType = candidateAnnotation.annotationType();
            String name = candidateAnnotationType.getName();
            boolean isInJavaLangAnnotationPackage = name.startsWith("java.lang.annotation") || name.startsWith("kotlin.");
            if (!isInJavaLangAnnotationPackage && visited.add(candidateAnnotation)) {
                A metaAnnotation = findAnnotation(candidateAnnotationType, annotationType, inherited, visited);
                if (metaAnnotation != null) {
                    return metaAnnotation;
                }
            }
        }
        return null;
    }

    public static Annotation[] getAnnotations(AnnotatedElement element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {

        private final Type ownerType;

        private final Type rawType;

        private final Type[] typeArguments;

        public ParameterizedTypeImpl(Type ownerType, Type rawType, Type... typeArguments) {
            // require an owner type if the raw type needs it
            if (rawType instanceof Class<?>) {
                Class<?> rawTypeAsClass = (Class<?>) rawType;
                boolean isStaticOrTopLevelClass = Modifier.isStatic(rawTypeAsClass.getModifiers()) || rawTypeAsClass.getEnclosingClass() == null;
                checkArgument(ownerType != null || isStaticOrTopLevelClass);
            }
            this.ownerType = ownerType == null ? null : canonicalize(ownerType);
            this.rawType = canonicalize(rawType);
            this.typeArguments = typeArguments.clone();
            for (int t = 0, length = this.typeArguments.length; t < length; t++) {
                checkNotPrimitive(this.typeArguments[t]);
                this.typeArguments[t] = canonicalize(this.typeArguments[t]);
            }
        }

        @Override
        public Type[] getActualTypeArguments() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Type getRawType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Type getOwnerType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final long serialVersionUID = 0;
    }

    public static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {

        private final Type componentType;

        public GenericArrayTypeImpl(Type componentType) {
            this.componentType = canonicalize(componentType);
        }

        @Override
        public Type getGenericComponentType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final long serialVersionUID = 0;
    }

    /**
     * The WildcardType interface supports multiple upper bounds and multiple
     * lower bounds. We only support what the Java 6 language needs - at most one
     * bound. If a lower bound is set, the upper bound must be Object.class.
     */
    static final class WildcardTypeImpl implements WildcardType, Serializable {

        private final Type upperBound;

        private final Type lowerBound;

        public WildcardTypeImpl(Type[] upperBounds, Type[] lowerBounds) {
            checkArgument(lowerBounds.length <= 1);
            checkArgument(upperBounds.length == 1);
            if (lowerBounds.length == 1) {
                checkNotPrimitive(lowerBounds[0]);
                checkArgument(upperBounds[0] == Object.class);
                this.lowerBound = canonicalize(lowerBounds[0]);
                this.upperBound = Object.class;
            } else {
                checkNotPrimitive(upperBounds[0]);
                this.lowerBound = null;
                this.upperBound = canonicalize(upperBounds[0]);
            }
        }

        @Override
        public Type[] getUpperBounds() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Type[] getLowerBounds() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static final long serialVersionUID = 0;
    }

    static void checkArgument(boolean condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void processJacksonJsonIgnore(FieldInfo fieldInfo, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNoneStaticMemberClass(Class objectClass, Class memberClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setNoneStaticMemberClassParent(Object object, Object parent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void cleanupCache(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void cleanupCache(ClassLoader classLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void processJSONType1x(BeanInfo beanInfo, Annotation jsonType1x, Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void processJacksonJsonFormat(FieldInfo fieldInfo, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void processJacksonJsonFormat(BeanInfo beanInfo, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void processJacksonJsonInclude(BeanInfo beanInfo, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void processJacksonJsonInclude(FieldInfo fieldInfo, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void processJacksonJsonUnwrapped(FieldInfo fieldInfo, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void processJacksonJsonTypeName(BeanInfo beanInfo, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void processJacksonJsonSubTypesType(BeanInfo beanInfo, int index, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void processGsonSerializedName(FieldInfo fieldInfo, Annotation annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isExtendedMap(Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
