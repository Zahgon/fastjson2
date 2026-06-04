package com.alibaba.fastjson2.support.csv;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.*;
import com.alibaba.fastjson2.stream.StreamReader;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import static com.alibaba.fastjson2.util.JDKUtils.*;

public abstract class CSVReader<T> extends StreamReader<T> implements Closeable {

    boolean quote;

    protected Class<T> objectClass;

    private boolean objectSupport = true;

    CSVReader() {
    }

    CSVReader(Class<T> objectClass) {
        this.objectClass = objectClass;
    }

    public CSVReader(Type[] types) {
        super(types);
        this.objectSupport = false;
    }

    public void config(Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void config(Feature feature, boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(Reader reader, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader of(String str, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(char[] chars, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(byte[] utf8Bytes, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(File file, Type... types) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(File file, ByteArrayValueConsumer consumer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(File file, Charset charset, ByteArrayValueConsumer consumer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(File file, CharArrayValueConsumer consumer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(File file, Charset charset, CharArrayValueConsumer consumer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(File file, Charset charset, Type... types) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(File file, Class<T> objectClass) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(File file, Charset charset, Class<T> objectClass) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(InputStream in, Type... types) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(InputStream in, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(InputStream in, Charset charset, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(InputStream in, Charset charset, Type... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(Reader in, Type... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(String str, Type... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(char[] chars, Type... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(char[] chars, int off, int len, CharArrayValueConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(byte[] utf8Bytes, Type... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CSVReader of(byte[] utf8Bytes, ByteArrayValueConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(byte[] utf8Bytes, int off, int len, Charset charset, ByteArrayValueConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(byte[] utf8Bytes, Charset charset, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(byte[] utf8Bytes, int off, int len, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(byte[] utf8Bytes, int off, int len, Charset charset, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CSVReader<T> of(char[] utf8Bytes, int off, int len, Class<T> objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void skipLines(int lines) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> readHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getColumn(int columnIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getColumnType(int columnIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ColumnStat> getColumnStats() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readLineObjectAll(Consumer<T> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void readLineObjectAll(boolean readHeader, Consumer<T> consumer);

    public T readLineObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract boolean isEnd();

    public final Object[] readLineValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract Object[] readLineValues(boolean strings);

    public final String[] readLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int rowCount(String str, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int rowCount(byte[] bytes, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int rowCount(char[] chars, Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int rowCount(File file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int rowCount(InputStream in) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int errorCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int rowCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rowCount(String bytes, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rowCount(byte[] bytes, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void rowCount(char[] bytes, int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object error(int columnIndex, Exception e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnStat getColumnStat(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnStat getColumnStat(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.30
     */
    public List<String[]> readLineAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @since 2.0.30
     */
    public List<T> readLineObjectAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isObjectSupport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract void statAll();

    public abstract void statAll(int maxRows);

    public abstract void readAll();

    public abstract void readAll(int maxRows);
}
