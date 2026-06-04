package com.alibaba.fastjson2.stream;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.reader.ObjectReaderAdapter;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;

public abstract class JSONStreamReader<T> extends StreamReader<T> {

    protected ObjectReaderAdapter objectReader;

    public JSONStreamReader(Type[] types) {
        super(types);
    }

    public JSONStreamReader(ObjectReaderAdapter objectReader) {
        this.objectReader = objectReader;
    }

    public static JSONStreamReader of(File file) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONStreamReader of(InputStream in) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONStreamReader of(InputStream in, Type... types) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONStreamReader of(InputStream in, Charset charset, Type... types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONStreamReader of(InputStream in, Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONStreamReader of(InputStream in, Charset charset, Class objectClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnStat getColumnStat(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void stat(ColumnStat stat, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void statAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void statLine(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void statArray(String parentKey, List list, int level) {
        if (level > 10) {
            return;
        }
        if (list.size() > 10) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            Object item = list.get(i);
            String strKey = parentKey == null ? "[" + i + "]" : parentKey + "[" + i + "]";
            ColumnStat stat = getColumnStat(parentKey);
            stat(stat, item);
            if (item instanceof Map) {
                statMap(strKey, (Map) item, level + 1);
            } else if (item instanceof List) {
                statArray(strKey, (List) item, level + 1);
            }
        }
    }

    private void statMap(String parentKey, Map map, int level) {
        if (level > 10) {
            return;
        }
        for (Object o : map.entrySet()) {
            Map.Entry entry = (Map.Entry) o;
            Object key = entry.getKey();
            if (key instanceof String) {
                String strKey = parentKey == null ? (String) key : parentKey + "." + key;
                ColumnStat stat = getColumnStat(strKey);
                Object entryValue = entry.getValue();
                stat(stat, entryValue);
                if (entryValue instanceof Map) {
                    statMap(strKey, (Map) entryValue, level + 1);
                } else if (entryValue instanceof List) {
                    statArray(strKey, (List) entryValue, level + 1);
                }
            }
        }
    }
}
