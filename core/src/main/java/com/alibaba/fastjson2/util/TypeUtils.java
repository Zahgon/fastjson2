package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplEnum;
import com.alibaba.fastjson2.reader.ObjectReaderImplInstant;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterPrimitiveImpl;
import java.lang.invoke.*;
import java.lang.reflect.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.text.NumberFormat;
import java.text.ParseException;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.*;
import static com.alibaba.fastjson2.util.JDKUtils.*;
import static java.lang.invoke.MethodType.methodType;

public class TypeUtils {

    public static final Class CLASS_JSON_OBJECT_1x;

    public static final Field FIELD_JSON_OBJECT_1x_map;

    public static final Class CLASS_JSON_ARRAY_1x;

    public static final Class CLASS_SINGLE_SET = Collections.singleton(1).getClass(), CLASS_SINGLE_LIST = Collections.singletonList(1).getClass(), CLASS_UNMODIFIABLE_COLLECTION = Collections.unmodifiableCollection(new ArrayList<>()).getClass(), CLASS_UNMODIFIABLE_LIST = Collections.unmodifiableList(new ArrayList<>()).getClass(), CLASS_UNMODIFIABLE_SET = Collections.unmodifiableSet(new HashSet<>()).getClass(), CLASS_UNMODIFIABLE_SORTED_SET = Collections.unmodifiableSortedSet(new TreeSet<>()).getClass(), CLASS_UNMODIFIABLE_NAVIGABLE_SET = Collections.unmodifiableNavigableSet(new TreeSet<>()).getClass();

    public static final ParameterizedType PARAM_TYPE_LIST_STR = new ParameterizedTypeImpl(List.class, String.class);

    public static final MethodType METHOD_TYPE_SUPPLIER = MethodType.methodType(Supplier.class), METHOD_TYPE_FUNCTION = MethodType.methodType(Function.class), METHOD_TYPE_TO_INT_FUNCTION = MethodType.methodType(ToIntFunction.class), METHOD_TYPE_TO_LONG_FUNCTION = MethodType.methodType(ToLongFunction.class), METHOD_TYPE_OBJECT_INT_CONSUMER = MethodType.methodType(ObjIntConsumer.class), METHOD_TYPE_INT_FUNCTION = MethodType.methodType(IntFunction.class), METHOD_TYPE_LONG_FUNCTION = MethodType.methodType(LongFunction.class), METHOD_TYPE_DOUBLE_FUNCTION = MethodType.methodType(DoubleFunction.class), METHOD_TYPE_BI_FUNCTION = MethodType.methodType(BiFunction.class), METHOD_TYPE_BI_CONSUMER = MethodType.methodType(BiConsumer.class), METHOD_TYPE_VOO = MethodType.methodType(void.class, Object.class, Object.class), METHOD_TYPE_OBJECT = MethodType.methodType(Object.class), METHOD_TYPE_OBJECT_OBJECT = MethodType.methodType(Object.class, Object.class), METHOD_TYPE_INT_OBJECT = MethodType.methodType(int.class, Object.class), METHOD_TYPE_LONG_OBJECT = MethodType.methodType(long.class, Object.class), METHOD_TYPE_VOID_OBJECT_INT = MethodType.methodType(void.class, Object.class, int.class), METHOD_TYPE_OBJECT_LONG = MethodType.methodType(Object.class, long.class), METHOD_TYPE_OBJECT_DOUBLE = MethodType.methodType(Object.class, double.class), METHOD_TYPE_VOID_LONG = MethodType.methodType(void.class, long.class), METHOD_TYPE_OBJECT_OBJECT_OBJECT = MethodType.methodType(Object.class, Object.class, Object.class), METHOD_TYPE_VOID = MethodType.methodType(void.class), METHOD_TYPE_VOID_INT = MethodType.methodType(void.class, int.class), METHOD_TYPE_VOID_STRING = MethodType.methodType(void.class, String.class), METHOD_TYPE_OBJECT_INT = MethodType.methodType(Object.class, int.class);

    static final long LONG_JAVASCRIPT_LOW = -9007199254740991L;

    static final long LONG_JAVASCRIPT_HIGH = 9007199254740991L;

    public static final BigInteger BIGINT_INT32_MIN = BigInteger.valueOf(Integer.MIN_VALUE), BIGINT_INT32_MAX = BigInteger.valueOf(Integer.MAX_VALUE), BIGINT_INT64_MIN = BigInteger.valueOf(Long.MIN_VALUE), BIGINT_INT64_MAX = BigInteger.valueOf(Long.MAX_VALUE), BIGINT_JAVASCRIPT_LOW = BigInteger.valueOf(LONG_JAVASCRIPT_LOW), BIGINT_JAVASCRIPT_HIGH = BigInteger.valueOf(LONG_JAVASCRIPT_HIGH);

    /**
     * All the positive powers of 10 that can be
     * represented exactly in double/float.
     */
    public static final double[] SMALL_10_POW = { 1.0e0, 1.0e1, 1.0e2, 1.0e3, 1.0e4, 1.0e5, 1.0e6, 1.0e7, 1.0e8, 1.0e9, 1.0e10, 1.0e11, 1.0e12, 1.0e13, 1.0e14, 1.0e15, 1.0e16, 1.0e17, 1.0e18, 1.0e19, 1.0e20, 1.0e21, 1.0e22 };

    static final float[] SINGLE_SMALL_10_POW = { 1.0e0f, 1.0e1f, 1.0e2f, 1.0e3f, 1.0e4f, 1.0e5f, 1.0e6f, 1.0e7f, 1.0e8f, 1.0e9f, 1.0e10f };

    static final double[] BIG_10_POW = { 1e16, 1e32, 1e64, 1e128, 1e256 };

    static final double[] TINY_10_POW = { 1e-16, 1e-32, 1e-64, 1e-128, 1e-256 };

    static volatile boolean METHOD_NEW_PROXY_INSTANCE_ERROR;

    static volatile MethodHandle METHOD_NEW_PROXY_INSTANCE;

    public static <T> T newProxyInstance(Class<T> objectClass, JSONObject object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class X1 {

        static final Function<byte[], char[]> TO_CHARS;

        static {
            Function<byte[], char[]> toChars = null;
            if (JDKUtils.JVM_VERSION > 9) {
                try {
                    Class<?> latin1Class = Class.forName("java.lang.StringLatin1");
                    MethodHandles.Lookup lookup = JDKUtils.trustedLookup(latin1Class);
                    MethodHandle handle = lookup.findStatic(latin1Class, "toChars", MethodType.methodType(char[].class, byte[].class));
                    CallSite callSite = LambdaMetafactory.metafactory(lookup, "apply", methodType(Function.class), methodType(Object.class, Object.class), handle, methodType(char[].class, byte[].class));
                    toChars = (Function<byte[], char[]>) callSite.getTarget().invokeExact();
                } catch (Throwable ignored) {
                    // ignored
                }
            }
            if (toChars == null) {
                toChars = TypeUtils::toAsciiCharArray;
            }
            TO_CHARS = toChars;
        }
    }

    static class X2 {

        static final String[] chars;

        static final String[] chars2;

        // 32
        static final char START = ' ';

        // 126
        static final char END = '~';

        static final int SIZE2 = (END - START + 1);

        static {
            String[] array0 = new String[128];
            for (char i = 0; i < array0.length; i++) {
                array0[i] = Character.toString(i);
            }
            chars = array0;
            String[] array1 = new String[SIZE2 * SIZE2];
            char[] c2 = new char[2];
            for (char i = START; i <= END; i++) {
                for (char j = START; j <= END; j++) {
                    int value = (i - START) * SIZE2 + (j - START);
                    c2[0] = i;
                    c2[1] = j;
                    array1[value] = new String(c2);
                }
            }
            chars2 = array1;
        }
    }

    static char[] toAsciiCharArray(byte[] bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(byte ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(char c0, char c1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(byte c0, byte c1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type intern(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double parseDouble(byte[] in, int off, int len) throws NumberFormatException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double parseDouble(char[] in, int off, int len) throws NumberFormatException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float parseFloat(byte[] in, int off, int len) throws NumberFormatException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float parseFloat(char[] in, int off, int len) throws NumberFormatException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double doubleValue(boolean isNegative, int decExp, byte[] digits, int nDigits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float floatValue(boolean isNegative, int decExponent, byte[] digits, int nDigits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Cache {

        volatile char[] chars;
    }

    static final Cache CACHE = new Cache();

    static final AtomicReferenceFieldUpdater<Cache, char[]> CHARS_UPDATER = AtomicReferenceFieldUpdater.newUpdater(Cache.class, char[].class, "chars");

    public static Class<?> getMapping(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Date toDate(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Instant toInstant(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object[] cast(Object obj, Type[] types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] toStringArray(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T cast(Object obj, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static <T> T cast(Object obj, Type type, ObjectReaderProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T cast(Object obj, Class<T> targetClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static <T> T cast(Object obj, Class<T> targetClass, ObjectReaderProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final Map<Class, String> NAME_MAPPINGS = new IdentityHashMap<>();

    static final Map<String, Class> TYPE_MAPPINGS = new ConcurrentHashMap<>();

    static {
        CLASS_JSON_OBJECT_1x = loadClass("com.alibaba.fastjson.JSONObject");
        {
            Field field = null;
            if (CLASS_JSON_OBJECT_1x != null) {
                try {
                    field = CLASS_JSON_OBJECT_1x.getDeclaredField("map");
                    field.setAccessible(true);
                } catch (Throwable ignore) {
                    // ignore
                }
            }
            FIELD_JSON_OBJECT_1x_map = field;
        }
        CLASS_JSON_ARRAY_1x = loadClass("com.alibaba.fastjson.JSONArray");
        NAME_MAPPINGS.put(byte.class, "B");
        NAME_MAPPINGS.put(short.class, "S");
        NAME_MAPPINGS.put(int.class, "I");
        NAME_MAPPINGS.put(long.class, "J");
        NAME_MAPPINGS.put(float.class, "F");
        NAME_MAPPINGS.put(double.class, "D");
        NAME_MAPPINGS.put(char.class, "C");
        NAME_MAPPINGS.put(boolean.class, "Z");
        NAME_MAPPINGS.put(Object[].class, "[O");
        NAME_MAPPINGS.put(Object[][].class, "[[O");
        NAME_MAPPINGS.put(byte[].class, "[B");
        NAME_MAPPINGS.put(byte[][].class, "[[B");
        NAME_MAPPINGS.put(short[].class, "[S");
        NAME_MAPPINGS.put(short[][].class, "[[S");
        NAME_MAPPINGS.put(int[].class, "[I");
        NAME_MAPPINGS.put(int[][].class, "[[I");
        NAME_MAPPINGS.put(long[].class, "[J");
        NAME_MAPPINGS.put(long[][].class, "[[J");
        NAME_MAPPINGS.put(float[].class, "[F");
        NAME_MAPPINGS.put(float[][].class, "[[F");
        NAME_MAPPINGS.put(double[].class, "[D");
        NAME_MAPPINGS.put(double[][].class, "[[D");
        NAME_MAPPINGS.put(char[].class, "[C");
        NAME_MAPPINGS.put(char[][].class, "[[C");
        NAME_MAPPINGS.put(boolean[].class, "[Z");
        NAME_MAPPINGS.put(boolean[][].class, "[[Z");
        NAME_MAPPINGS.put(Byte[].class, "[Byte");
        NAME_MAPPINGS.put(Byte[][].class, "[[Byte");
        NAME_MAPPINGS.put(Short[].class, "[Short");
        NAME_MAPPINGS.put(Short[][].class, "[[Short");
        NAME_MAPPINGS.put(Integer[].class, "[Integer");
        NAME_MAPPINGS.put(Integer[][].class, "[[Integer");
        NAME_MAPPINGS.put(Long[].class, "[Long");
        NAME_MAPPINGS.put(Long[][].class, "[[Long");
        NAME_MAPPINGS.put(Float[].class, "[Float");
        NAME_MAPPINGS.put(Float[][].class, "[[Float");
        NAME_MAPPINGS.put(Double[].class, "[Double");
        NAME_MAPPINGS.put(Double[][].class, "[[Double");
        NAME_MAPPINGS.put(Character[].class, "[Character");
        NAME_MAPPINGS.put(Character[][].class, "[[Character");
        NAME_MAPPINGS.put(Boolean[].class, "[Boolean");
        NAME_MAPPINGS.put(Boolean[][].class, "[[Boolean");
        NAME_MAPPINGS.put(String[].class, "[String");
        NAME_MAPPINGS.put(String[][].class, "[[String");
        NAME_MAPPINGS.put(BigDecimal[].class, "[BigDecimal");
        NAME_MAPPINGS.put(BigDecimal[][].class, "[[BigDecimal");
        NAME_MAPPINGS.put(BigInteger[].class, "[BigInteger");
        NAME_MAPPINGS.put(BigInteger[][].class, "[[BigInteger");
        NAME_MAPPINGS.put(UUID[].class, "[UUID");
        NAME_MAPPINGS.put(UUID[][].class, "[[UUID");
        NAME_MAPPINGS.put(Object.class, "Object");
        NAME_MAPPINGS.put(HashMap.class, "M");
        TYPE_MAPPINGS.put("HashMap", HashMap.class);
        TYPE_MAPPINGS.put("java.util.HashMap", HashMap.class);
        NAME_MAPPINGS.put(LinkedHashMap.class, "LM");
        TYPE_MAPPINGS.put("LinkedHashMap", LinkedHashMap.class);
        TYPE_MAPPINGS.put("java.util.LinkedHashMap", LinkedHashMap.class);
        NAME_MAPPINGS.put(TreeMap.class, "TM");
        TYPE_MAPPINGS.put("TreeMap", TreeMap.class);
        NAME_MAPPINGS.put(ArrayList.class, "A");
        TYPE_MAPPINGS.put("ArrayList", ArrayList.class);
        TYPE_MAPPINGS.put("java.util.ArrayList", ArrayList.class);
        NAME_MAPPINGS.put(LinkedList.class, "LA");
        TYPE_MAPPINGS.put("LA", LinkedList.class);
        TYPE_MAPPINGS.put("LinkedList", LinkedList.class);
        TYPE_MAPPINGS.put("java.util.LinkedList", LinkedList.class);
        TYPE_MAPPINGS.put("java.util.concurrent.ConcurrentLinkedQueue", ConcurrentLinkedQueue.class);
        TYPE_MAPPINGS.put("java.util.concurrent.ConcurrentLinkedDeque", ConcurrentLinkedDeque.class);
        //java.util.LinkedHashMap.class,
        NAME_MAPPINGS.put(HashSet.class, "HashSet");
        NAME_MAPPINGS.put(TreeSet.class, "TreeSet");
        NAME_MAPPINGS.put(LinkedHashSet.class, "LinkedHashSet");
        NAME_MAPPINGS.put(ConcurrentHashMap.class, "ConcurrentHashMap");
        NAME_MAPPINGS.put(ConcurrentLinkedQueue.class, "ConcurrentLinkedQueue");
        NAME_MAPPINGS.put(ConcurrentLinkedDeque.class, "ConcurrentLinkedDeque");
        NAME_MAPPINGS.put(JSONObject.class, "JSONObject");
        NAME_MAPPINGS.put(JSONArray.class, "JSONArray");
        NAME_MAPPINGS.put(Currency.class, "Currency");
        NAME_MAPPINGS.put(TimeUnit.class, "TimeUnit");
        Class<?>[] classes = new Class[] { Object.class, Cloneable.class, AutoCloseable.class, java.lang.Exception.class, java.lang.RuntimeException.class, java.lang.IllegalAccessError.class, java.lang.IllegalAccessException.class, java.lang.IllegalArgumentException.class, java.lang.IllegalMonitorStateException.class, java.lang.IllegalStateException.class, java.lang.IllegalThreadStateException.class, java.lang.IndexOutOfBoundsException.class, java.lang.InstantiationError.class, java.lang.InstantiationException.class, java.lang.InternalError.class, java.lang.InterruptedException.class, java.lang.LinkageError.class, java.lang.NegativeArraySizeException.class, java.lang.NoClassDefFoundError.class, java.lang.NoSuchFieldError.class, java.lang.NoSuchFieldException.class, java.lang.NoSuchMethodError.class, java.lang.NoSuchMethodException.class, java.lang.NullPointerException.class, java.lang.NumberFormatException.class, java.lang.OutOfMemoryError.class, java.lang.SecurityException.class, java.lang.StackOverflowError.class, java.lang.StringIndexOutOfBoundsException.class, java.lang.TypeNotPresentException.class, java.lang.VerifyError.class, java.lang.StackTraceElement.class, java.util.Hashtable.class, java.util.TreeMap.class, java.util.IdentityHashMap.class, java.util.WeakHashMap.class, java.util.HashSet.class, java.util.LinkedHashSet.class, java.util.TreeSet.class, java.util.LinkedList.class, java.util.concurrent.TimeUnit.class, java.util.concurrent.ConcurrentHashMap.class, java.util.concurrent.atomic.AtomicInteger.class, java.util.concurrent.atomic.AtomicLong.class, java.util.Collections.EMPTY_MAP.getClass(), java.lang.Boolean.class, java.lang.Character.class, java.lang.Byte.class, java.lang.Short.class, java.lang.Integer.class, java.lang.Long.class, java.lang.Float.class, java.lang.Double.class, java.lang.Number.class, java.lang.String.class, java.math.BigDecimal.class, java.math.BigInteger.class, java.util.BitSet.class, java.util.Calendar.class, java.util.Date.class, java.util.Locale.class, java.util.UUID.class, java.util.Currency.class, java.text.SimpleDateFormat.class, JSONObject.class, JSONArray.class, java.util.concurrent.ConcurrentSkipListMap.class, java.util.concurrent.ConcurrentSkipListSet.class };
        for (Class clazz : classes) {
            TYPE_MAPPINGS.put(clazz.getSimpleName(), clazz);
            TYPE_MAPPINGS.put(clazz.getName(), clazz);
            NAME_MAPPINGS.put(clazz, clazz.getSimpleName());
        }
        TYPE_MAPPINGS.put("JO10", JSONObject1O.class);
        TYPE_MAPPINGS.put("[O", Object[].class);
        TYPE_MAPPINGS.put("[Ljava.lang.Object;", Object[].class);
        TYPE_MAPPINGS.put("[java.lang.Object", Object[].class);
        TYPE_MAPPINGS.put("[Object", Object[].class);
        TYPE_MAPPINGS.put("StackTraceElement", StackTraceElement.class);
        TYPE_MAPPINGS.put("[StackTraceElement", StackTraceElement[].class);
        String[] items = { "java.util.Collections$UnmodifiableMap", "java.util.Collections$UnmodifiableCollection" };
        for (String className : items) {
            Class<?> clazz = loadClass(className);
            TYPE_MAPPINGS.put(clazz.getName(), clazz);
        }
        {
            if (CLASS_JSON_OBJECT_1x != null) {
                TYPE_MAPPINGS.putIfAbsent("JO1", CLASS_JSON_OBJECT_1x);
                TYPE_MAPPINGS.putIfAbsent(CLASS_JSON_OBJECT_1x.getName(), CLASS_JSON_OBJECT_1x);
            }
            if (CLASS_JSON_ARRAY_1x != null) {
                TYPE_MAPPINGS.putIfAbsent("JA1", CLASS_JSON_ARRAY_1x);
                TYPE_MAPPINGS.putIfAbsent(CLASS_JSON_ARRAY_1x.getName(), CLASS_JSON_ARRAY_1x);
            }
        }
        NAME_MAPPINGS.put(new HashMap().keySet().getClass(), "Set");
        NAME_MAPPINGS.put(new LinkedHashMap().keySet().getClass(), "Set");
        NAME_MAPPINGS.put(new TreeMap<>().keySet().getClass(), "Set");
        // bug fix for android9
        NAME_MAPPINGS.put(((Map) new ConcurrentHashMap()).keySet().getClass(), "Set");
        // bug fix for android9
        NAME_MAPPINGS.put(((Map) new ConcurrentSkipListMap()).keySet().getClass(), "Set");
        TYPE_MAPPINGS.put("Set", HashSet.class);
        NAME_MAPPINGS.put(new HashMap().values().getClass(), "List");
        NAME_MAPPINGS.put(new LinkedHashMap().values().getClass(), "List");
        NAME_MAPPINGS.put(new TreeMap().values().getClass(), "List");
        NAME_MAPPINGS.put(new ConcurrentHashMap().values().getClass(), "List");
        NAME_MAPPINGS.put(new ConcurrentSkipListMap().values().getClass(), "List");
        TYPE_MAPPINGS.put("List", ArrayList.class);
        TYPE_MAPPINGS.put("java.util.ImmutableCollections$Map1", HashMap.class);
        TYPE_MAPPINGS.put("java.util.ImmutableCollections$MapN", LinkedHashMap.class);
        TYPE_MAPPINGS.put("java.util.ImmutableCollections$Set12", LinkedHashSet.class);
        TYPE_MAPPINGS.put("java.util.ImmutableCollections$SetN", LinkedHashSet.class);
        TYPE_MAPPINGS.put("java.util.ImmutableCollections$List12", ArrayList.class);
        TYPE_MAPPINGS.put("java.util.ImmutableCollections$ListN", ArrayList.class);
        TYPE_MAPPINGS.put("java.util.ImmutableCollections$SubList", ArrayList.class);
        for (Map.Entry<Class, String> entry : NAME_MAPPINGS.entrySet()) {
            TYPE_MAPPINGS.putIfAbsent(entry.getValue(), entry.getKey());
        }
    }

    public static String getTypeName(Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class getMapping(String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal toBigDecimal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal toBigDecimal(long i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal toBigDecimal(float f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal toBigDecimal(double d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal toBigDecimal(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal toBigDecimal(char[] chars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal toBigDecimal(byte[] strBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInt32(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInt64(BigInteger value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * decimal is integer, check has non-zero small
     *
     * @param decimal the BigDecimal value to check
     * @return true if the decimal is an integer, false otherwise
     */
    public static boolean isInteger(BigDecimal decimal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigInteger toBigInteger(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long toLong(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long toLongValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean parseBoolean(byte[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean parseBoolean(char[] chars, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int parseInt(byte[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int parseInt(char[] chars, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseLong(byte[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseLong(char[] chars, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal parseBigDecimal(char[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal parseBigDecimal(byte[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer toInteger(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Byte toByte(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte toByteValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Short toShort(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static short toShortValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int toIntValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean toBooleanValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean toBoolean(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float toFloatValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Float toFloat(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double toDoubleValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Double toDouble(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int compare(Object a, Object b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object getDefaultValue(Type paramType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class loadClass(String className) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> getArrayClass(Class componentClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class nonePrimitive(Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<?> getClass(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isProxy(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map getInnerMap(Map object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFunction(Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInteger(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInteger(byte[] str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isInteger(char[] str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNumber(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNumber(byte[] str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNumber(char[] str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isUUID(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean validateIPv4(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean validateIPv4(String str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean validateIPv6(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Double.PRECISION
    private static final int P_D = 53;

    //(Double.MIN_EXPONENT - (P_D - 1));
    private static final int Q_MIN_D = -1074;

    // (Double.MAX_EXPONENT - (P_D - 1));
    private static final int Q_MAX_D = 971;

    private static final double L = 3.321928094887362;

    private static final int P_F = 24;

    private static final int Q_MIN_F = -149;

    private static final int Q_MAX_F = 104;

    public static double doubleValue(int signNum, long intCompact, int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static float floatValue(int signNum, long intCompact, int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isJavaScriptSupport(long i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isJavaScriptSupport(BigDecimal decimal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isJavaScriptSupport(BigInteger i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type getMapValueType(Type fieldType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List toList(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
