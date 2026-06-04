package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Properties;

public class ParserConfig {

    public static final String DENY_PROPERTY = "fastjson.parser.deny";

    public static final String AUTOTYPE_ACCEPT = "fastjson.parser.autoTypeAccept";

    public static ParserConfig global = new ParserConfig(JSONFactory.getDefaultObjectReaderProvider(), false);

    public static ParserConfig getGlobalInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    final ObjectReaderProvider provider;

    public final boolean fieldBase;

    private boolean asmEnable;

    private boolean autoTypeSupport;

    ParserConfig(ObjectReaderProvider provider, boolean fieldBase) {
        this.provider = provider;
        this.fieldBase = fieldBase;
    }

    public ParserConfig() {
        this(new ObjectReaderProvider(), false);
    }

    public ParserConfig(ClassLoader parentClassLoader) {
        this(new ObjectReaderProvider(), false);
    }

    public ParserConfig(boolean fieldBase) {
        this(new ObjectReaderProvider(), fieldBase);
    }

    public boolean isAsmEnable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAsmEnable(boolean asmEnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectReaderProvider getProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putDeserializer(Type type, ObjectDeserializer deserializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> checkAutoType(Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSafeMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSafeMode(boolean safeMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAutoTypeSupport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAutoTypeSupport(boolean autoTypeSupport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAccept(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDeny(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDenyInternal(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public void setDefaultClassLoader(ClassLoader defaultClassLoader) {
        // skip
    }

    public void addAutoTypeCheckHandler(AutoTypeCheckHandler h) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 1.2.68
     */
    public interface AutoTypeCheckHandler extends JSONReader.AutoTypeBeforeHandler {

        Class<?> handler(String typeName, Class<?> expectClass, int features);

        default Class<?> apply(long typeNameHash, Class<?> expectClass, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default Class<?> apply(String typeName, Class<?> expectClass, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void configFromPropety(Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addItemsToDeny(final String[] items) {
        if (items == null) {
            return;
        }
        for (int i = 0; i < items.length; ++i) {
            String item = items[i];
            this.addDeny(item);
        }
    }

    private void addItemsToAccept(final String[] items) {
        if (items == null) {
            return;
        }
        for (int i = 0; i < items.length; ++i) {
            String item = items[i];
            this.addAccept(item);
        }
    }

    private static String[] splitItemsFormProperty(final String property) {
        if (property != null && property.length() > 0) {
            return property.split(",");
        }
        return null;
    }

    public ObjectDeserializer get(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectDeserializer getDeserializer(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ObjectDeserializer getDeserializer(Class<?> clazz, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * fieldName,field ，先生成fieldName的快照，减少之后的findField的轮询
     *
     * @param clazz the specified goal class
     * @param fieldCacheMap :map&lt;fieldName ,Field&gt;
     */
    public static void parserAllFieldToCache(Class<?> clazz, Map<String, Field> fieldCacheMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Field getFieldFromCache(String fieldName, Map<String, Field> fieldCacheMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
