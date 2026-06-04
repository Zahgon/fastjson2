package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.time.temporal.TemporalAccessor;
import java.util.*;
import java.util.function.Function;
import static com.alibaba.fastjson2.util.TypeUtils.toBigDecimal;

public class JSONArray extends JSON implements List<Object>, Serializable, Cloneable {

    static ObjectReader<JSONArray> arrayReader;

    static ObjectReader<JSONObject> objectReader;

    private List list = new com.alibaba.fastjson2.JSONArray();

    protected transient Object relatedArray;

    protected transient Type componentType;

    public JSONArray() {
    }

    public JSONArray(List list) {
        this.list = list;
    }

    public JSONArray(int initialCapacity) {
        this.list = new ArrayList<>(initialCapacity);
    }

    public Byte getByte(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Short getShort(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float getFloat(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getDouble(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIntValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigDecimal getBigDecimal(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLongValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getInteger(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getLong(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean getBooleanValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getBoolean(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONObject getJSONObject(int index) {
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
    public boolean contains(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] toArray(Object[] a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(Object item) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(Collection c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(int index, Collection c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray fluentClear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray fluentRemove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray fluentRemove(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray fluentSet(int index, Object element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray fluentRemoveAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray fluentAddAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a short value at the specified location in this {@link com.alibaba.fastjson.JSONArray}.
     *
     * @param index index of the element to return
     * @return short
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable short
     * @throws JSONException Unsupported type conversion to short value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public short getShortValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a float value at the specified location in this {@link com.alibaba.fastjson.JSONArray}.
     *
     * @param index index of the element to return
     * @return float
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable float
     * @throws JSONException Unsupported type conversion to float value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public float getFloatValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a double value at the specified location in this {@link com.alibaba.fastjson.JSONArray}.
     *
     * @param index index of the element to return
     * @return double
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable double
     * @throws JSONException Unsupported type conversion to double value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public double getDoubleValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean retainAll(Collection c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAll(Collection c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsAll(Collection c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a byte value at the specified location in this {@link com.alibaba.fastjson2.JSONArray}.
     *
     * @param index index of the element to return
     * @return byte
     * @throws NumberFormatException If the value of get is {@link String} and it contains no parsable byte
     * @throws JSONException Unsupported type conversion to byte value
     * @throws IndexOutOfBoundsException if the index is out of range {@code (index < 0 || index >= size())}
     */
    public byte getByteValue(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigInteger getBigInteger(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public java.sql.Date getSqlDate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Timestamp getTimestamp(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDate(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object set(int index, Object element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(int index, Object element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object remove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int indexOf(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int lastIndexOf(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ListIterator listIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ListIterator listIterator(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getString(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray getJSONArray(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getObject(int index, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T getObject(int index, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> List<T> toJavaList(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONArray fluentAdd(Object e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T toJavaObject(Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONArray clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T toJavaObject(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public Type getComponentType() {
        return componentType;
    }

    @Deprecated
    public void setComponentType(Type componentType) {
        this.componentType = componentType;
    }

    @Deprecated
    public Object getRelatedArray() {
        return relatedArray;
    }

    @Deprecated
    public void setRelatedArray(Object relatedArray) {
        this.relatedArray = relatedArray;
    }
}
