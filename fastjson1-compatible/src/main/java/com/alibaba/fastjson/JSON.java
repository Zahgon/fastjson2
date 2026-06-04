package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.ParseProcess;
import com.alibaba.fastjson.serializer.*;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.filter.PropertyFilter;
import com.alibaba.fastjson2.filter.PropertyPreFilter;
import com.alibaba.fastjson2.filter.ValueFilter;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.support.AwtRederModule;
import com.alibaba.fastjson2.support.AwtWriterModule;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.ParameterizedTypeImpl;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Supplier;

public abstract class JSON implements JSONAware {

    private static final TimeZone DEFAULT_TIME_ZONE = TimeZone.getDefault();

    private static final int MAX_LEVEL = 2048;

    public static final String VERSION = com.alibaba.fastjson2.JSON.VERSION;

    static final Cache CACHE = new Cache();

    static final AtomicReferenceFieldUpdater<Cache, char[]> CHARS_UPDATER = AtomicReferenceFieldUpdater.newUpdater(Cache.class, char[].class, "chars");

    public static TimeZone defaultTimeZone = DEFAULT_TIME_ZONE;

    public static Locale defaultLocale = Locale.getDefault();

    public static String DEFAULT_TYPE_KEY = "@type";

    @Deprecated
    public static String DEFFAULT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";

    public static String DEFAULT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";

    public static int DEFAULT_PARSER_FEATURE;

    public static int DEFAULT_GENERATE_FEATURE;

    static {
        int features = 0;
        features |= Feature.AutoCloseSource.getMask();
        features |= Feature.InternFieldNames.getMask();
        features |= Feature.UseBigDecimal.getMask();
        features |= Feature.AllowUnQuotedFieldNames.getMask();
        features |= Feature.AllowSingleQuotes.getMask();
        features |= Feature.AllowArbitraryCommas.getMask();
        features |= Feature.SortFeidFastMatch.getMask();
        features |= Feature.IgnoreNotMatch.getMask();
        DEFAULT_PARSER_FEATURE = features;
    }

    static {
        int features = 0;
        features |= SerializerFeature.QuoteFieldNames.getMask();
        features |= SerializerFeature.SkipTransientField.getMask();
        features |= SerializerFeature.WriteEnumUsingName.getMask();
        features |= SerializerFeature.SortField.getMask();
        DEFAULT_GENERATE_FEATURE = features;
    }

    static final Supplier<List> arraySupplier = JSONArray::new;

    static final Supplier<Map> defaultSupplier = JSONObject.Creator.INSTANCE;

    static final Supplier<Map> orderedSupplier = () -> new JSONObject(true);

    static {
        boolean android = JDKUtils.ANDROID;
        ObjectReaderProvider readerProvider = JSONFactory.getDefaultObjectReaderProvider();
        if (!android) {
            readerProvider.register(AwtRederModule.INSTANCE);
        }
        readerProvider.register(new Fastjson1xReaderModule(readerProvider));
        ObjectWriterProvider writerProvider = SerializeConfig.DEFAULT_PROVIDER;
        if (!android) {
            writerProvider.register(AwtWriterModule.INSTANCE);
        }
        writerProvider.register(new Fastjson1xWriterModule(writerProvider));
    }

    public static JSONReader.Context createReadContext(int featuresValue, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONReader.Context createReadContext(ObjectReaderProvider provider, int featuresValue, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONObject parseObject(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONObject parseObject(String text, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(byte[] bytes, Charset charset, Type objectClass, ParserConfig config, ParseProcess processor, int featureValues, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(byte[] bytes, int offset, int len, Charset charset, Type objectType, ParserConfig config, ParseProcess processor, int featureValues, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(char[] str, int length, Type objectType, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(char[] str, Class<T> objectClass, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(String str, Type objectClass, ParserConfig config, ParseProcess processor, int featureValues, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(String input, Type clazz, ParserConfig config, int featureValues, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(String str, Type objectType, ParseProcess processor, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> T parseObject(String str, Class<T> objectClass, ParseProcess processor, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(String str, TypeReference<T> typeReference, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(String input, Type clazz, int featureValues, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(String str, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(String str, Class<T> objectType, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(String str, Type objectType, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.2.11
     */
    public static <T> T parseObject(String str, Type objectType, ParserConfig config, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(InputStream is, Type objectType, Feature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(InputStream is, Class<T> objectType, Feature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(InputStream is, Charset charset, Type objectType, ParserConfig config, ParseProcess processor, int featureValues, Feature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(InputStream is, Charset charset, Type type, ParserConfig config, Feature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(InputStream is, Charset charset, Type objectType, Feature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.7
     */
    public static JSONObject parseObject(byte[] jsonBytes, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(byte[] jsonBytes, Class<T> type, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(byte[] jsonBytes, Type type, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(byte[] jsonBytes, Type type, JSONReader.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(byte[] jsonBytes, Type type, SerializeFilter filter, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parse(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parse(String text, int features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parse(String str, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parse(String str, ParserConfig config, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parse(String str, ParserConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parse(String str, ParserConfig config, int features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parse(byte[] utf8Bytes, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parse(byte[] input, int off, int len, CharsetDecoder charsetDecoder, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parse(byte[] input, int off, int len, CharsetDecoder charsetDecoder, int features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(byte[] input, int off, int len, CharsetDecoder charsetDecoder, Type clazz, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T parseObject(byte[] input, int off, int len, Charset charset, Type clazz, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONWriter.Context createWriteContext(SerializeConfig config, int featuresValue, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object, SerializeConfig config, SerializeFilter[] filters, String dateFormat, int defaultFeatures, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object, SerializeConfig config, SerializeFilter[] filters, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object, SerializeFilter[] filters, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void configFilter(JSONWriter.Context context, SerializeFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, SerializeConfig config, SerializeFilter[] filters, int defaultFeatures, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, SerializeConfig config, SerializeFilter filter, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Charset charset, Object object, SerializeConfig config, SerializeFilter[] filters, String dateFormat, int defaultFeatures, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, SerializeFilter[] filters, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, SerializeConfig config, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object, boolean prettyFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object, SerializeFilter filter0, SerializeFilter filter1, SerializeFilter... filters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, SerializeFilter... filters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, int defaultFeatures, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, SerializeFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, SerializeFilter filter, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, SerializeConfig config, SerializeFilter[] filters, String dateFormat, int defaultFeatures, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static byte[] toJSONBytes(Object object, SerializeConfig config, int defaultFeatures, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object, SerializeConfig config, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONStringZ(Object object, SerializeConfig mapping, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object, SerializeConfig config, SerializeFilter filter, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object, SerializeFilter filter, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONString(Object object, int defaultFeatures, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toJSONStringWithDateFormat(Object object, String dateFormat, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final int writeJSONString(OutputStream os, Object object, SerializerFeature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final int writeJSONString(OutputStream os, Object object, SerializeFilter[] filters) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final int writeJSONString(OutputStream os, Charset charset, Object object, SerializerFeature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeJSONString(Writer writer, Object object, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeJSONString(Writer writer, Object object, int defaultFeatures, SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final int writeJSONString(OutputStream os, Object object, int defaultFeatures, SerializerFeature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final int writeJSONString(OutputStream os, Charset charset, Object object, SerializeConfig config, SerializeFilter[] filters, String dateFormat, int defaultFeatures, SerializerFeature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final int writeJSONString(OutputStream os, Object object, SerializeFilter[] filters, SerializerFeature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final int writeJSONString(OutputStream os, Object object, String dateFormat, SerializeFilter[] filters, SerializerFeature... features) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONArray parseArray(String str, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONArray parseArray(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> List<T> parseArray(String text, Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> List<T> parseArray(String text, Class<T> clazz, ParserConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> List<T> parseArray(String text, Class<T> type, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isValid(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isValidArray(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isValidObject(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract <T> T toJavaObject(Class<T> objectClass);

    public abstract <T> T toJavaObject(Type type);

    public <T> T toJavaObject(TypeReference<T> typeReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T toJavaObject(JSON json, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object toJSON(Object javaObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object adaptResult(Object result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Object adaptResult(Object result, int level) {
        if (level > MAX_LEVEL) {
            throw new JSONException("level too large : " + level);
        }
        if (result instanceof com.alibaba.fastjson2.JSONObject) {
            JSONObject jsonObject = new JSONObject();
            com.alibaba.fastjson2.JSONObject object = (com.alibaba.fastjson2.JSONObject) result;
            for (Map.Entry<?, Object> entry : object.entrySet()) {
                String key = (entry.getKey() == null) ? null : entry.getKey().toString();
                jsonObject.put(key, adaptResult(entry.getValue(), level + 1));
            }
            return jsonObject;
        } else if (result instanceof com.alibaba.fastjson2.JSONArray) {
            JSONArray jsonArray = new JSONArray();
            com.alibaba.fastjson2.JSONArray array = (com.alibaba.fastjson2.JSONArray) result;
            for (int i = 0; i < array.size(); ++i) {
                jsonArray.set(i, adaptResult(array.get(i), level + 1));
            }
            return jsonArray;
        }
        return result;
    }

    public static Object toJSON(Object javaObject, SerializeConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object toJSON(Object javaObject, ParserConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Object> parseArray(String text, Type[] types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void addMixInAnnotations(Type target, Type mixinSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void removeMixInAnnotations(Type target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void clearMixInAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type getMixInAnnotations(Type target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Cache {

        volatile char[] chars;
    }

    public String toJSONString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toString(SerializerFeature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeJSONString(Appendable appendable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
