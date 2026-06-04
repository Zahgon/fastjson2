package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.TypeUtils;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Map;

public class JSONPath {

    private final com.alibaba.fastjson2.JSONPath path;

    private JSONPath(com.alibaba.fastjson2.JSONPath path) {
        this.path = path;
    }

    public static JSONPath compile(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object eval(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean set(Object object, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T read(String json, String path, Type clazz, ParserConfig parserConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T read(String json, String path, Type clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object eval(String rootObject, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object eval(Object rootObject, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean set(Object rootObject, String path, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, Object> paths(Object javaObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void arrayAdd(Object rootObject, String path, Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object extract(String json, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean remove(Object root, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean contains(Object rootObject, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object read(String json, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
