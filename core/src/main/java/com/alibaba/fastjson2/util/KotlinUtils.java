package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.codec.BeanInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.*;

/**
 * @author kraity
 * @since 2.0.39
 */
public class KotlinUtils {

    public static final int STATE;

    private static volatile Class kotlin_metadata;

    private static volatile boolean kotlin_metadata_error;

    private static volatile boolean kotlin_class_klass_error;

    private static volatile Constructor kotlin_kclass_constructor;

    private static volatile Method kotlin_kclass_getConstructors;

    private static volatile Method kotlin_kfunction_getParameters;

    private static volatile Method kotlin_kparameter_getName;

    private static volatile boolean kotlin_error;

    private static volatile Map<Class, String[]> kotlinIgnores;

    private static volatile boolean kotlinIgnores_error;

    static {
        int state = 0;
        try {
            Class.forName("kotlin.Metadata");
            state++;
            Class.forName("kotlin.reflect.jvm.ReflectJvmMapping");
            state++;
        } catch (Throwable e) {
            // Nothing
        }
        STATE = state;
    }

    private KotlinUtils() {
        throw new IllegalStateException();
    }

    /**
     * Gets the target constructor and its
     * parameter names of the specified {@code clazz}
     *
     * @param clazz the specified class for search
     */
    public static void getConstructor(Class<?> clazz, BeanInfo beanInfo) {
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

    public static boolean isKotlinIgnore(Class clazz, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
