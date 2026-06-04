package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.reader.FieldReader;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import java.lang.reflect.Array;
import java.util.*;

public class PropertiesUtils {

    public static <T> T toJavaObject(Properties properties, Class<T> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T toJavaObject(Properties properties, ObjectReaderProvider provider, Class<T> clazz, JSONReader.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Properties toProperties(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Properties toProperties(ObjectWriterProvider provider, Object object, JSONWriter.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void paths(ObjectWriterProvider provider, Map<Object, String> values, Map paths, String parent, Object javaObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
