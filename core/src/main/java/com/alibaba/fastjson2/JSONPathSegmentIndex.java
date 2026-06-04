package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.IOUtils;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.BiFunction;
import static com.alibaba.fastjson2.JSONReader.EOI;
import static com.alibaba.fastjson2.util.JDKUtils.LATIN1;
import static com.alibaba.fastjson2.util.JDKUtils.STRING_CREATOR_JDK11;

final class JSONPathSegmentIndex extends JSONPathSegment {

    static final JSONPathSegmentIndex ZERO = new JSONPathSegmentIndex(0);

    static final JSONPathSegmentIndex ONE = new JSONPathSegmentIndex(1);

    static final JSONPathSegmentIndex TWO = new JSONPathSegmentIndex(2);

    static final JSONPathSegmentIndex LAST = new JSONPathSegmentIndex(-1);

    final int index;

    public JSONPathSegmentIndex(int index) {
        this.index = index;
    }

    static JSONPathSegmentIndex of(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void eval(JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Object eval(Map object) {
        Object value = object.get(index);
        if (value == null) {
            value = object.get(Integer.toString(index));
        }
        if (value == null) {
            int size = object.size();
            Iterator it = object.entrySet().iterator();
            if (size == 1 || object instanceof LinkedHashMap || object instanceof SortedMap) {
                for (int i = 0; i <= index && i < size && it.hasNext(); ++i) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object entryKey = entry.getKey();
                    Object entryValue = entry.getValue();
                    if (entryKey instanceof Long) {
                        if (entryKey.equals((long) index)) {
                            value = entryValue;
                            break;
                        }
                    } else {
                        if (i == index) {
                            value = entryValue;
                        }
                    }
                }
            } else {
                for (int i = 0; i <= index && i < object.size() && it.hasNext(); ++i) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object entryKey = entry.getKey();
                    Object entryValue = entry.getValue();
                    if (entryKey instanceof Long) {
                        if (entryKey.equals((long) index)) {
                            value = entryValue;
                            break;
                        }
                    }
                }
            }
        }
        return value;
    }

    @Override
    public void set(JSONPath.Context context, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCallback(JSONPath.Context context, BiFunction callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setInt(JSONPath.Context context, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLong(JSONPath.Context context, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(JSONReader jsonReader, JSONPath.Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
