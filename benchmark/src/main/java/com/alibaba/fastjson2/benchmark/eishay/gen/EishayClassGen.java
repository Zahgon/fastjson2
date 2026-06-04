package com.alibaba.fastjson2.benchmark.eishay.gen;

import com.alibaba.fastjson2.*;
import com.alibaba.fastjson2.TypeReference;
import com.alibaba.fastjson2.benchmark.eishay.EishayForyWriteNoneCache;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.DynamicClassLoader;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import org.apache.commons.io.IOUtils;
import org.objectweb.asm.*;
import java.io.InputStream;
import java.lang.reflect.ParameterizedType;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import static org.objectweb.asm.Opcodes.*;

public class EishayClassGen {

    public Class genMedia(DynamicClassLoader classLoader, String packageName) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void genCode(String packageName, Map<String, byte[]> classBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class FieldInfo {

        final String name;

        final String desc;

        final String signature;

        FieldInfo(String name, java.lang.reflect.Type type) {
            this.name = name;
            Class fieldClass = TypeUtils.getClass(type);
            this.desc = Type.getDescriptor(fieldClass);
            this.signature = getSignature(type);
        }

        FieldInfo(String name, String desc, String signature) {
            this.name = name;
            this.desc = desc;
            this.signature = signature;
        }
    }

    static String getSignature(java.lang.reflect.Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] genClass(String type, FieldInfo... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] genEnum(String type, String... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[][] genFastjsonJSONBBytes(int count, JSONWriter.Feature[] writerFeatures) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LinkedHashMap<String, byte[]> genCodes(int count) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[][] genForyBytes(int count) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
