package com.alibaba.fastjson2.internal.processor;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.reader.*;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import com.alibaba.fastjson2.writer.*;
import java.util.*;

public class CodeGenUtils {

    public static final int JVM_VERSION;

    static {
        int jvmVersion = -1;
        try {
            String javaSpecVer = System.getProperty("java.specification.version");
            if (javaSpecVer.startsWith("1.")) {
                javaSpecVer = javaSpecVer.substring(2);
            }
            if (javaSpecVer.indexOf('.') == -1) {
                jvmVersion = Integer.parseInt(javaSpecVer);
            }
        } catch (Throwable ignored) {
            // ignored
        }
        JVM_VERSION = jvmVersion;
    }

    static Map<String, String> readDirectMap = new HashMap<>();

    static Map<String, String> writeDirectMap = new HashMap<>();

    static {
        readDirectMap.put("boolean", "readBoolValue");
        readDirectMap.put("char", "readCharValue");
        writeDirectMap.put("boolean", "writeBool");
        writeDirectMap.put("char", "writeChar");
        readDirectMap.put("byte", "readInt8Value");
        readDirectMap.put("short", "readInt16Value");
        readDirectMap.put("int", "readInt32Value");
        readDirectMap.put("long", "readInt64Value");
        readDirectMap.put("float", "readFloatValue");
        readDirectMap.put("double", "readDoubleValue");
        writeDirectMap.put("byte", "writeInt8");
        writeDirectMap.put("short", "writeInt16");
        writeDirectMap.put("int", "writeInt32");
        writeDirectMap.put("long", "writeInt64");
        writeDirectMap.put("float", "writeFloat");
        writeDirectMap.put("double", "writeDouble");
        readDirectMap.put("java.lang.Boolean", "readBool");
        readDirectMap.put("java.lang.Character", "readCharacter");
        writeDirectMap.put("java.lang.Boolean", "writeBool");
        writeDirectMap.put("java.lang.Character", "writeCharacter");
        readDirectMap.put("java.lang.Byte", "readInt8");
        readDirectMap.put("java.lang.Short", "readInt16");
        readDirectMap.put("java.lang.Integer", "readInt32");
        readDirectMap.put("java.lang.Long", "readInt64");
        readDirectMap.put("java.lang.Float", "readFloat");
        readDirectMap.put("java.lang.Double", "readDouble");
        readDirectMap.put("java.lang.Number", "readNumber");
        writeDirectMap.put("java.lang.Byte", "writeInt8");
        writeDirectMap.put("java.lang.Short", "writeInt16");
        writeDirectMap.put("java.lang.Integer", "writeInt32");
        writeDirectMap.put("java.lang.Long", "writeInt64");
        writeDirectMap.put("java.lang.Float", "writeFloat");
        writeDirectMap.put("java.lang.Double", "writeDouble");
        writeDirectMap.put("java.lang.Number", "writeNumber");
        readDirectMap.put("java.lang.String", "readString");
        writeDirectMap.put("java.lang.String", "writeString");
        readDirectMap.put("java.math.BigInteger", "readBigInteger");
        readDirectMap.put("java.math.BigDecimal", "readBigDecimal");
        writeDirectMap.put("java.math.BigInteger", "writeBigInteger");
        writeDirectMap.put("java.math.BigDecimal", "writeBigDecimal");
        readDirectMap.put("java.util.UUID", "readUUID");
        readDirectMap.put("java.util.Date", "readDate");
        readDirectMap.put("java.util.Calendar", "readCalendar");
        writeDirectMap.put("java.util.UUID", "writeUUID");
        writeDirectMap.put("java.util.Date", "writeDate");
        writeDirectMap.put("java.util.Calendar", "writeCalendar");
        readDirectMap.put("java.time.LocalDate", "readLocalDate");
        readDirectMap.put("java.time.LocalTime", "readLocalTime");
        readDirectMap.put("java.time.LocalDateTime", "readLocalDateTime");
        readDirectMap.put("java.time.ZonedDateTime", "readZonedDateTime");
        readDirectMap.put("java.time.OffsetDateTime", "readOffsetDateTime");
        readDirectMap.put("java.time.OffsetTime", "readOffsetTime");
        writeDirectMap.put("java.time.LocalDate", "writeLocalDate");
        writeDirectMap.put("java.time.LocalTime", "writeLocalTime");
        writeDirectMap.put("java.time.LocalDateTime", "writeLocalDateTime");
        writeDirectMap.put("java.time.ZonedDateTime", "writeZonedDateTime");
        writeDirectMap.put("java.time.OffsetDateTime", "writeOffsetDateTime");
        writeDirectMap.put("java.time.OffsetTime", "writeOffsetTime");
        readDirectMap.put("int[]", "readInt32ValueArray");
        readDirectMap.put("long[]", "readInt64ValueArray");
        readDirectMap.put("java.lang.String[]", "readStringArray");
        writeDirectMap.put("int[]", "writeInt32ValueArray");
        writeDirectMap.put("long[]", "writeInt64ValueArray");
        writeDirectMap.put("java.lang.String[]", "writeStringArray");
        readDirectMap.put("com.alibaba.fastjson2.JSONObject", "readJSONObject");
        readDirectMap.put("com.alibaba.fastjson2.JSONArray", "readJSONArray");
        writeDirectMap.put("com.alibaba.fastjson2.JSONObject", "writeJSONObject");
        writeDirectMap.put("com.alibaba.fastjson2.JSONArray", "writeJSONArray");
    }

    public static Class getReadSuperClass(int fieldReaders) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class getWriteSuperClass(int fieldWriters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String fieldReader(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String fieldWriter(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String fieldObjectReader(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String fieldObjectWriter(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String fieldItemObjectReader(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String fieldItemObjectWriter(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String getName(String base, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isReference(String typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void getFieldInfo(FieldInfo fieldInfo, JSONField jsonField, boolean serialize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean supportReadDirect(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean supportWriteDirect(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getReadDirectMethod(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getWriteDirectMethod(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNotReferenceDetect(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
