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
package com.alibaba.fastjson;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.Wrapper;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import java.io.*;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;
import static com.alibaba.fastjson2.util.TypeUtils.toBigDecimal;

/**
 * @author wenshao[szujobs@hotmail.com]
 */
public class JSONObject extends JSON implements Map<String, Object>, Cloneable, Serializable, InvocationHandler, Wrapper {

    static ObjectReader<JSONArray> arrayReader;

    static ObjectReader<JSONObject> objectReader;

    private static final long serialVersionUID = 1L;

    private static final int DEFAULT_INITIAL_CAPACITY = 16;

    private final Map<String, Object> map;

    public JSONObject() {
        this(DEFAULT_INITIAL_CAPACITY, false);
    }

    public JSONObject(Map<String, Object> map) {
        if (map == null) {
            throw new IllegalArgumentException("map is null.");
        }
        this.map = map;
    }

    public JSONObject(boolean ordered) {
        this(DEFAULT_INITIAL_CAPACITY, ordered);
    }

    public JSONObject(int initialCapacity) {
        this(initialCapacity, false);
    }

    public JSONObject(int initialCapacity, boolean ordered) {
        if (ordered) {
            map = new LinkedHashMap<>(initialCapacity);
        } else {
            map = new HashMap<>(initialCapacity);
        }
    }

    public static <T> T toJavaObject(JSON json, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsKey(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsValue(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object get(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject getJSONObject(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray getJSONArray(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getObject(String key, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    public <T> T getObject(String key, Class<T> clazz, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getObject(String key, TypeReference typeReference) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getBoolean(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Byte getByte(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBytes(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getObject(String key, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getObject(String key, Type type, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getBooleanValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte getByteValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Short getShort(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public short getShortValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getInteger(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    public int getIntValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    public Long getLong(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLongValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getFloat(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float getFloatValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getDouble(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getDoubleValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigDecimal getBigDecimal(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigInteger getBigInteger(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getString(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDate(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public java.sql.Date getSqlDate(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public java.sql.Timestamp getTimestamp(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object put(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject fluentPut(String key, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void putAll(Map<? extends String, ?> m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject fluentPutAll(Map<? extends String, ?> m) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject fluentClear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object remove(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject fluentRemove(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> keySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<Object> values() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Entry<String, Object>> entrySet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getInnerMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T toJavaObject(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T toJavaObject(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T toJavaObject(Class<T> clazz, ParserConfig config, int features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T unwrap(Class<T> iface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class Creator implements Supplier<Map> {

        static final Creator INSTANCE = new Creator();

        @Override
        public Map get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
