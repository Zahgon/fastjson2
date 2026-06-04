package com.alibaba.fastjson2;

import com.alibaba.fastjson2.reader.*;
import com.alibaba.fastjson2.util.*;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.util.*;
import static com.alibaba.fastjson2.JSONB.*;
import static com.alibaba.fastjson2.JSONB.Constants.*;
import static com.alibaba.fastjson2.JSONFactory.*;
import static com.alibaba.fastjson2.JSONReaderUTF8.*;
import static com.alibaba.fastjson2.util.DateUtils.*;
import static com.alibaba.fastjson2.util.IOUtils.*;
import static com.alibaba.fastjson2.util.JDKUtils.*;
import static com.alibaba.fastjson2.util.TypeUtils.toBigDecimal;
import static java.nio.charset.StandardCharsets.ISO_8859_1;

final class JSONReaderJSONB extends JSONReader {

    static final long BASE = UNSAFE.arrayBaseOffset(byte[].class);

    static final byte[] SHANGHAI_ZONE_ID_NAME_BYTES = JSONB.toBytes(SHANGHAI_ZONE_ID_NAME);

    static Charset GB18030;

    static final byte[] FIXED_TYPE_SIZE;

    static {
        byte[] bytes = new byte[256];
        for (int i = BC_INT32_NUM_MIN; i < BC_INT32_NUM_MAX; i++) {
            bytes[i & 0xFF] = 1;
        }
        for (int i = BC_INT32_BYTE_MIN; i < BC_INT32_BYTE_MAX; i++) {
            bytes[i & 0xFF] = 2;
        }
        for (int i = BC_INT32_SHORT_MIN; i < BC_INT32_SHORT_MAX; i++) {
            bytes[i & 0xFF] = 3;
        }
        for (int i = BC_INT64_NUM_MIN; i < BC_INT64_NUM_MAX; i++) {
            bytes[i & 0xFF] = 1;
        }
        for (int i = BC_INT64_BYTE_MIN; i < BC_INT64_BYTE_MAX; i++) {
            bytes[i & 0xFF] = 2;
        }
        for (int i = BC_INT64_SHORT_MIN; i < BC_INT64_SHORT_MAX; i++) {
            bytes[i & 0xFF] = 3;
        }
        for (int i = BC_STR_ASCII_FIX_MIN; i < BC_STR_ASCII_FIX_MAX; i++) {
            bytes[i & 0xFF] = (byte) (i - BC_STR_ASCII_FIX_MIN + 1);
        }
        bytes[BC_ARRAY_FIX_0 & 0xFF] = 1;
        bytes[BC_STR_ASCII_FIX_0 & 0xFF] = 1;
        bytes[BC_NULL & 0xFF] = 1;
        bytes[BC_FALSE & 0xFF] = 1;
        bytes[BC_TRUE & 0xFF] = 1;
        bytes[BC_INT8 & 0xFF] = 2;
        bytes[BC_INT16 & 0xFF] = 3;
        bytes[BC_INT32 & 0xFF] = 5;
        bytes[BC_TIMESTAMP_SECONDS & 0xFF] = 5;
        bytes[BC_FLOAT & 0xFF] = 5;
        bytes[BC_INT64_INT & 0xFF] = 5;
        bytes[BC_INT64 & 0xFF] = 9;
        bytes[BC_TIMESTAMP_MILLIS & 0xFF] = 9;
        bytes[BC_DOUBLE & 0xFF] = 9;
        bytes[BC_STR_ASCII & 0xFF] = -1;
        bytes[BC_STR_UTF8 & 0xFF] = -1;
        bytes[BC_STR_UTF16 & 0xFF] = -1;
        bytes[BC_STR_UTF16LE & 0xFF] = -1;
        bytes[BC_STR_UTF16BE & 0xFF] = -1;
        FIXED_TYPE_SIZE = bytes;
    }

    final byte[] bytes;

    final int length;

    final int end;

    byte type;

    int strlen;

    byte strtype;

    int strBegin;

    byte[] valueBytes;

    char[] charBuf;

    final CacheItem cacheItem;

    final SymbolTable symbolTable;

    long symbol0Hash;

    int symbol0Begin;

    int symbol0Length;

    byte symbol0StrType;

    long[] symbols;

    JSONReaderJSONB(Context ctx, InputStream is) {
        super(ctx, true, false);
        int cacheIndex = System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1);
        cacheItem = CACHE_ITEMS[cacheIndex];
        byte[] bytes = BYTES_UPDATER.getAndSet(cacheItem, null);
        int bufferSize = ctx.bufferSize;
        if (bytes == null) {
            bytes = new byte[bufferSize];
        }
        int off = 0;
        try {
            for (; ; ) {
                int n = is.read(bytes, off, bytes.length - off);
                if (n == -1) {
                    break;
                }
                off += n;
                if (off == bytes.length) {
                    bytes = Arrays.copyOf(bytes, bytes.length + bufferSize);
                }
            }
        } catch (IOException ioe) {
            throw new JSONException("read error", ioe);
        }
        this.bytes = bytes;
        this.offset = 0;
        this.length = off;
        this.end = length;
        this.symbolTable = ctx.symbolTable;
    }

    JSONReaderJSONB(Context ctx, byte[] bytes, int off, int length) {
        super(ctx, true, false);
        this.bytes = bytes;
        this.offset = off;
        this.length = length;
        this.end = off + length;
        this.symbolTable = ctx.symbolTable;
        this.cacheItem = CACHE_ITEMS[System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1)];
    }

    @Override
    public String getString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int readLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int getIntByte(byte[] bytes, int offset, int type) {
        return ((type - BC_INT32_BYTE_ZERO) << 8) + (bytes[offset] & 0xFF);
    }

    private static int getInt3(byte[] bytes, int offset, int type) {
        return ((type - BC_INT32_SHORT_ZERO) << 16) + (getShortBE(bytes, offset) & 0xFFFF);
    }

    private static int getLongByte(byte[] bytes, int offset, int type) {
        return ((type - BC_INT64_BYTE_ZERO) << 8) + (bytes[offset] & 0xFF);
    }

    private static int getLong3(byte[] bytes, int offset, int type) {
        return (((type - BC_INT64_SHORT_ZERO) << 16) + (getShortBE(bytes, offset) & 0xFFFF));
    }

    @Override
    public boolean isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfMatch(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfArrayStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfComma() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfArrayEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfObjectStart() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfObjectEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfNullOrEmptyString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T read(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T read(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> readObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void read(final Map map, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object readAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ZonedDateTime readTimestampWithTimeZone() {
        byte[] bytes = this.bytes;
        int year = (bytes[offset++] << 8) + (bytes[offset++] & 0xFF);
        byte month = bytes[offset++];
        byte dayOfMonth = bytes[offset++];
        byte hour = bytes[offset++];
        byte minute = bytes[offset++];
        byte second = bytes[offset++];
        int nano = readInt32Value();
        // SHANGHAI_ZONE_ID_NAME_BYTES
        ZoneId zoneId;
        {
            boolean shanghai;
            byte[] shanghaiZoneIdNameBytes = SHANGHAI_ZONE_ID_NAME_BYTES;
            if (offset + shanghaiZoneIdNameBytes.length < bytes.length) {
                shanghai = true;
                for (int i = 0; i < shanghaiZoneIdNameBytes.length; ++i) {
                    if (bytes[offset + i] != shanghaiZoneIdNameBytes[i]) {
                        shanghai = false;
                        break;
                    }
                }
            } else {
                shanghai = false;
            }
            if (shanghai) {
                offset += shanghaiZoneIdNameBytes.length;
                zoneId = SHANGHAI_ZONE_ID;
            } else {
                String zoneIdStr = readString();
                zoneId = DateUtils.getZoneId(zoneIdStr, SHANGHAI_ZONE_ID);
            }
        }
        LocalDateTime ldt = LocalDateTime.of(year, month, dayOfMonth, hour, minute, second, nano);
        return ZonedDateTime.of(ldt, zoneId);
    }

    @Override
    public byte getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List readArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List readArray(Type itemType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List readList(Type[] types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] readHex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String readReference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean readReference(Collection list, int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Object readAnyObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ObjectReader checkAutoType(Class expectClass, long expectClassHash, long features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ObjectReader checkAutoTypeWithHandler(Class expectClass, long features, AutoTypeBeforeHandler autoTypeBeforeHandler, long typeHash) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void autoTypeError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ObjectReader getObjectReaderContext(ObjectReader autoTypeObjectReader, Class objectClass, ClassLoader contextClassLoader) {
        String typeName = getString();
        Class contextClass = TypeUtils.getMapping(typeName);
        if (contextClass == null) {
            try {
                contextClass = (contextClassLoader != null ? contextClassLoader : JSON.class.getClassLoader()).loadClass(typeName);
            } catch (ClassNotFoundException ignored) {
            }
        }
        if (contextClass != null && !objectClass.equals(contextClass)) {
            autoTypeObjectReader = getObjectReader(contextClass);
        }
        return autoTypeObjectReader;
    }

    @Override
    public int startArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String error(byte type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readFieldNameHashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JSONException readFieldNameHashCodeError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Date readNullOrNewDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean readIfNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readTypeHashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long readTypeHashCode0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readValueHashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getNameHashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getNameHashCodeLCase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void skipValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean skipName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONException notSupportType(byte type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JSONException notSupportString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JSONException readInt32ValueError(byte type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JSONException readInt64ValueError(byte type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JSONException readStringError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONException typeRefNotFound(int typeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String readFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String readString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String readStringNonAscii() {
        String str = null;
        Charset charset;
        int strtype = this.strtype;
        if (strtype >= BC_STR_ASCII_FIX_MIN && strtype <= BC_STR_ASCII) {
            charset = ISO_8859_1;
        } else if (strtype == BC_STR_UTF8) {
            str = readStringUTF8();
            charset = StandardCharsets.UTF_8;
        } else if (strtype == BC_STR_UTF16) {
            strlen = readLength();
            strBegin = offset;
            charset = StandardCharsets.UTF_16;
        } else if (strtype == BC_STR_UTF16LE) {
            str = readUTF16LE();
            charset = StandardCharsets.UTF_16LE;
        } else if (strtype == BC_STR_UTF16BE) {
            str = readUTF16BE();
            if (str != null) {
                return str;
            }
            charset = StandardCharsets.UTF_16BE;
        } else if (strtype == BC_STR_GB18030) {
            readGB18030();
            charset = GB18030;
        } else {
            return readStringTypeNotMatch();
        }
        if (str != null) {
            if ((context.features & Feature.TrimString.mask) != 0) {
                str = str.trim();
            }
            // empty string to null
            if (str.isEmpty() && (context.features & Feature.EmptyStringAsNull.mask) != 0) {
                str = null;
            }
            return str;
        }
        return readString(charset);
    }

    private String readString(Charset charset) {
        String str;
        if (strlen < 0) {
            return symbolTable.getName(-strlen);
        }
        char[] chars = null;
        if (JVM_VERSION == 8 && strtype == BC_STR_UTF8 && strlen < 8192) {
            final int cacheIndex = System.identityHashCode(Thread.currentThread()) & (CACHE_ITEMS.length - 1);
            final CacheItem cacheItem = CACHE_ITEMS[cacheIndex];
            chars = CHARS_UPDATER.getAndSet(cacheItem, null);
            if (chars == null) {
                chars = new char[8192];
            }
        }
        if (chars != null) {
            int len = IOUtils.decodeUTF8(bytes, offset, strlen, chars);
            str = new String(chars, 0, len);
            if (chars.length < CACHE_THRESHOLD) {
                CHARS_UPDATER.lazySet(cacheItem, chars);
            }
        } else {
            str = new String(bytes, offset, strlen, charset);
        }
        offset += strlen;
        if ((context.features & Feature.TrimString.mask) != 0) {
            str = str.trim();
        }
        // empty string to null
        if (str.isEmpty() && (context.features & Feature.EmptyStringAsNull.mask) != 0) {
            str = null;
        }
        return str;
    }

    private void readGB18030() {
        strlen = readLength();
        strBegin = offset;
        if (GB18030 == null) {
            GB18030 = Charset.forName("GB18030");
        }
    }

    private String readUTF16BE() {
        strlen = readLength();
        strBegin = offset;
        if (STRING_CREATOR_JDK11 != null && JDKUtils.BIG_ENDIAN) {
            byte[] chars = new byte[strlen];
            System.arraycopy(bytes, offset, chars, 0, strlen);
            String str = STRING_CREATOR_JDK11.apply(chars, UTF16);
            offset += strlen;
            if ((context.features & Feature.TrimString.mask) != 0) {
                str = str.trim();
            }
            // empty string to null
            if (str.isEmpty() && (context.features & Feature.EmptyStringAsNull.mask) != 0) {
                str = null;
            }
            return str;
        }
        return null;
    }

    private String readUTF16LE() {
        byte strType = bytes[offset];
        if (isInt32Num(strType)) {
            offset++;
            strlen = strType;
        } else if (isInt32Byte(strType)) {
            // strType >= BC_INT32_BYTE_MIN && strType <= BC_INT32_BYTE_MAX
            strlen = getIntByte(bytes, offset + 1, strType);
            offset += 2;
        } else {
            strlen = readLength();
        }
        strBegin = offset;
        if (strlen == 0) {
            return "";
        }
        if (STRING_CREATOR_JDK11 != null && !JDKUtils.BIG_ENDIAN) {
            byte[] chars = new byte[strlen];
            System.arraycopy(bytes, offset, chars, 0, strlen);
            String str = STRING_CREATOR_JDK11.apply(chars, UTF16);
            offset += strlen;
            if ((context.features & Feature.TrimString.mask) != 0) {
                str = str.trim();
            }
            // empty string to null
            if (str.isEmpty() && (context.features & Feature.EmptyStringAsNull.mask) != 0) {
                str = null;
            }
            return str;
        }
        return null;
    }

    private String readStringUTF8() {
        byte strType = bytes[offset];
        if (isInt32Num(strType)) {
            offset++;
            strlen = strType;
        } else if (isInt32Byte(strType)) {
            strlen = getIntByte(bytes, offset + 1, strType);
            offset += 2;
        } else {
            strlen = readLength();
        }
        strBegin = offset;
        if (STRING_CREATOR_JDK11 != null && !JDKUtils.BIG_ENDIAN) {
            if (valueBytes == null) {
                valueBytes = BYTES_UPDATER.getAndSet(cacheItem, null);
                if (valueBytes == null) {
                    valueBytes = new byte[8192];
                }
            }
            int minCapacity = strlen << 1;
            if (minCapacity > valueBytes.length) {
                valueBytes = new byte[minCapacity];
            }
            int utf16_len = IOUtils.decodeUTF8(bytes, offset, strlen, valueBytes);
            if (utf16_len != -1) {
                byte[] value = new byte[utf16_len];
                System.arraycopy(valueBytes, 0, value, 0, utf16_len);
                String str = STRING_CREATOR_JDK11.apply(value, UTF16);
                offset += strlen;
                if ((context.features & Feature.TrimString.mask) != 0) {
                    str = str.trim();
                }
                // empty string to null
                if (str.isEmpty() && (context.features & Feature.EmptyStringAsNull.mask) != 0) {
                    str = null;
                }
                return str;
            }
        }
        return null;
    }

    private String readStringTypeNotMatch() {
        int end = this.end;
        final byte strtype = this.strtype;
        if (isInt32Num(strtype)) {
            return Byte.toString(strtype);
        } else if (isInt32Byte(strtype)) {
            return Integer.toString(getIntByte(bytes, offset++, strtype));
        } else if (isInt32Short(strtype) && offset + 1 < end) {
            int int3 = getInt3(bytes, offset, strtype);
            offset += 2;
            return Integer.toString(int3);
        } else if (isInt64Num(strtype)) {
            int intValue = INT64_NUM_LOW_VALUE + (strtype - BC_INT64_NUM_MIN);
            return Integer.toString(intValue);
        } else if (isInt64Byte(strtype)) {
            return Integer.toString(getLongByte(bytes, offset++, strtype));
        } else if (isInt64Short(strtype) && offset + 1 < end) {
            int intValue = getLong3(bytes, offset, strtype);
            offset += 2;
            return Integer.toString(intValue);
        }
        switch(strtype) {
            case BC_NULL:
                return null;
            case BC_DOUBLE_NUM_0:
                return "0.0";
            case BC_DOUBLE_NUM_1:
                return "1.0";
            case BC_INT64_INT:
            case BC_INT32:
                {
                    int int32Value = IOUtils.getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    return Long.toString(int32Value);
                }
            case BC_FLOAT_INT:
                return Float.toString(readInt32Value());
            case BC_FLOAT:
                {
                    int int32Value = IOUtils.getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    return Float.toString(Float.intBitsToFloat(int32Value));
                }
            case BC_DOUBLE:
                {
                    long int64Value = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    return Double.toString(Double.longBitsToDouble(int64Value));
                }
            case BC_TIMESTAMP_SECONDS:
                {
                    long millis = getIntBE(bytes, check3(offset, end)) * 1000L;
                    offset += 4;
                    return DateUtils.toString(new Date(millis));
                }
            case BC_TIMESTAMP_MINUTES:
                {
                    long millis = getIntBE(bytes, check3(offset, end)) * 60000L;
                    offset += 4;
                    return DateUtils.toString(new Date(millis));
                }
            case BC_TIMESTAMP_MILLIS:
                {
                    long millis = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    return DateUtils.toString(new Date(millis));
                }
            case BC_INT64:
                long int64Value = getLongBE(bytes, check7(offset, end));
                offset += 8;
                return Long.toString(int64Value);
            case BC_BIGINT:
                {
                    int len = readInt32Value();
                    byte[] bytes = new byte[len];
                    System.arraycopy(this.bytes, offset, bytes, 0, len);
                    offset += len;
                    return new BigInteger(bytes).toString();
                }
            case BC_DECIMAL:
                {
                    int scale = readInt32Value();
                    BigInteger unscaledValue = readBigInteger();
                    BigDecimal decimal;
                    if (scale == 0) {
                        decimal = new BigDecimal(unscaledValue);
                    } else {
                        decimal = new BigDecimal(unscaledValue, scale);
                    }
                    return decimal.toString();
                }
            case BC_TYPED_ANY:
                {
                    offset--;
                    Object typedAny = readAny();
                    return typedAny == null ? null : JSON.toJSONString(typedAny, JSONWriter.Feature.WriteThrowableClassName);
                }
            case BC_DECIMAL_LONG:
            case BC_BIGINT_LONG:
                {
                    return Long.toString(readInt64Value());
                }
            case BC_DOUBLE_LONG:
                {
                    double doubleValue = readInt64Value();
                    return Double.toString(doubleValue);
                }
            default:
                break;
        }
        throw notSupportString();
    }

    public String[] readStringArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char readCharValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int[] readInt32ValueArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long[] readInt64ValueArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readInt64Value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long readInt64Value0(byte[] bytes, byte type) {
        {
            int offset = this.offset;
            if (isInt32Num(type)) {
                return type;
            }
            if (isInt32Byte(type)) {
                long value = getIntByte(bytes, offset, type);
                this.offset = offset + 1;
                return value;
            }
            if (isInt32Short(type) && offset + 1 < this.end) {
                this.offset = offset + 2;
                return getInt3(bytes, offset, type);
            }
        }
        switch(type) {
            case BC_NULL:
                if ((context.features & Feature.ErrorOnNullForPrimitives.mask) != 0) {
                    throw new JSONException(info("long value not support input null"));
                }
                wasNull = true;
                return 0;
            case BC_FALSE:
            case BC_DOUBLE_NUM_0:
                return 0;
            case BC_TRUE:
            case BC_DOUBLE_NUM_1:
                return 1;
            case BC_INT8:
                return bytes[offset++];
            case BC_INT16:
                int int16Value = ((bytes[offset + 1] & 0xFF) + (bytes[offset] << 8));
                offset += 2;
                return int16Value;
            case BC_INT32:
                {
                    int int32Value = IOUtils.getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    return int32Value;
                }
            case BC_FLOAT:
                {
                    int int32Value = IOUtils.getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    float floatValue = Float.intBitsToFloat(int32Value);
                    return (long) floatValue;
                }
            case BC_DOUBLE:
                {
                    offset--;
                    return (long) readDoubleValue();
                }
            case BC_FLOAT_INT:
                return (long) ((float) readInt32Value());
            case BC_DOUBLE_LONG:
                return (long) ((double) readInt64Value());
            case BC_TIMESTAMP_MINUTES:
                {
                    long minutes = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    return minutes * 60 * 1000;
                }
            case BC_TIMESTAMP_SECONDS:
                {
                    long seconds = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    return seconds * 1000;
                }
            case BC_TIMESTAMP_MILLIS:
                long int64Value = getLongBE(bytes, check7(offset, end));
                offset += 8;
                return int64Value;
            case BC_DECIMAL:
                {
                    int scale = readInt32Value();
                    BigInteger unscaledValue = readBigInteger();
                    BigDecimal decimal;
                    if (scale == 0) {
                        decimal = new BigDecimal(unscaledValue);
                    } else {
                        decimal = new BigDecimal(unscaledValue, scale);
                    }
                    return decimal.longValue();
                }
            case BC_STR_ASCII:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, ISO_8859_1);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_STR_UTF8:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_8);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_STR_UTF16LE:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_16LE);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            default:
                if (type >= BC_STR_ASCII_FIX_MIN && type <= BC_STR_ASCII_FIX_MAX) {
                    int strlen = type - BC_STR_ASCII_FIX_MIN;
                    String str = readFixedAsciiString(strlen);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).longValue();
                    } else {
                        return toBigDecimal(str).longValue();
                    }
                }
                break;
        }
        throw readInt64ValueError(type);
    }

    @Override
    public int readInt32Value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int readInt32Value0(byte[] bytes, byte type) {
        if (isInt64Num(type)) {
            return INT64_NUM_LOW_VALUE + (type - BC_INT64_NUM_MIN);
        }
        if (isInt64Byte(type)) {
            return getLongByte(bytes, offset++, type);
        }
        int end = this.end;
        if (isInt64Short(type) && offset + 1 < end) {
            int value = getLong3(bytes, offset, type);
            offset += 2;
            return value;
        }
        switch(type) {
            case BC_NULL:
                if ((context.features & Feature.ErrorOnNullForPrimitives.mask) != 0) {
                    throw new JSONException(info("int value not support input null"));
                }
                wasNull = true;
                return 0;
            case BC_FALSE:
            case BC_DOUBLE_NUM_0:
                return 0;
            case BC_TRUE:
            case BC_DOUBLE_NUM_1:
                return 1;
            case BC_INT8:
                return bytes[offset++];
            case BC_INT16:
                int int16Value = ((bytes[offset + 1] & 0xFF) + (bytes[offset] << 8));
                offset += 2;
                return int16Value;
            case BC_DOUBLE_LONG:
                {
                    return (int) readInt64Value();
                }
            case BC_INT64:
                {
                    long int64Value = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    return (int) int64Value;
                }
            case BC_FLOAT_INT:
                return (int) (float) readInt32Value();
            case BC_FLOAT:
                {
                    int int32Value = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    float floatValue = Float.intBitsToFloat(int32Value);
                    return (int) floatValue;
                }
            case BC_DOUBLE:
                {
                    offset--;
                    return (int) readDoubleValue();
                }
            case BC_TIMESTAMP_MINUTES:
            case BC_TIMESTAMP_SECONDS:
            case BC_INT64_INT:
                int int32Value = getIntBE(bytes, check3(offset, end));
                offset += 4;
                return int32Value;
            case BC_STR_ASCII:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, ISO_8859_1);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_STR_UTF16LE:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_16LE);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_STR_UTF8:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_8);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_DECIMAL:
                {
                    int scale = readInt32Value();
                    BigInteger unscaledValue = readBigInteger();
                    BigDecimal decimal;
                    if (scale == 0) {
                        decimal = new BigDecimal(unscaledValue);
                    } else {
                        decimal = new BigDecimal(unscaledValue, scale);
                    }
                    return decimal.intValue();
                }
            case BC_TIMESTAMP_MILLIS:
                long millis = getLongBE(bytes, check7(offset, end));
                offset += 8;
                return (int) millis;
            default:
                if (type >= BC_STR_ASCII_FIX_MIN && type <= BC_STR_ASCII_FIX_MAX) {
                    int strlen = type - BC_STR_ASCII_FIX_MIN;
                    String str = readFixedAsciiString(strlen);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
                break;
        }
        throw readInt32ValueError(type);
    }

    @Override
    public boolean isBinary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] readBinary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer readInt32() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long readInt64() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String readFixedAsciiString(int strlen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Float readFloat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float readFloatValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private float readFloat0() {
        int end = this.end;
        final byte[] bytes = this.bytes;
        byte type = bytes[offset++];
        switch(type) {
            case BC_NULL:
                if ((context.features & Feature.ErrorOnNullForPrimitives.mask) != 0) {
                    throw new JSONException(info("long value not support input null"));
                }
                wasNull = true;
                return 0;
            case BC_INT8:
                return bytes[offset++];
            case BC_INT16:
                int int16Value = ((bytes[offset + 1] & 0xFF) + (bytes[offset] << 8));
                offset += 2;
                return int16Value;
            case BC_INT64:
                {
                    long int64Value = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    return (float) int64Value;
                }
            case BC_INT64_INT:
            case BC_INT32:
                {
                    int int32Value = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    return int32Value;
                }
            case BC_DOUBLE:
                {
                    long int64Value = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    return (float) Double.longBitsToDouble(int64Value);
                }
            case BC_FLOAT_INT:
                {
                    return (float) readInt32Value();
                }
            case BC_DOUBLE_LONG:
                {
                    return (float) (double) readInt64Value();
                }
            case BC_STR_ASCII:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, ISO_8859_1);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_STR_UTF16LE:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_16LE);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_STR_UTF8:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_8);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_DECIMAL:
                {
                    int scale = readInt32Value();
                    BigInteger unscaledValue = readBigInteger();
                    BigDecimal decimal;
                    if (scale == 0) {
                        decimal = new BigDecimal(unscaledValue);
                    } else {
                        decimal = new BigDecimal(unscaledValue, scale);
                    }
                    return decimal.intValue();
                }
            case BC_FALSE:
            //            case FLOAT_NUM_0:
            case BC_DOUBLE_NUM_0:
                return 0;
            case BC_TRUE:
            //            case FLOAT_NUM_1:
            case BC_DOUBLE_NUM_1:
                return 1;
            default:
                if (isInt32Num(type)) {
                    return type;
                }
                if (isInt32Byte(type)) {
                    return getIntByte(bytes, offset++, type);
                }
                if (isInt32Short(type) && offset + 1 < end) {
                    int int3 = getInt3(bytes, offset, type);
                    this.offset = offset + 2;
                    return int3;
                }
                if (isInt64Num(type)) {
                    return (float) (INT64_NUM_LOW_VALUE + (type - BC_INT64_NUM_MIN));
                }
                if (isInt64Byte(type)) {
                    return getLongByte(bytes, offset++, type);
                }
                if (isInt64Short(type) && offset + 1 < end) {
                    int value = getLong3(bytes, offset, type);
                    offset += 2;
                    return value;
                }
                if (type >= BC_STR_ASCII_FIX_MIN && type <= BC_STR_ASCII_FIX_MAX) {
                    int strlen = type - BC_STR_ASCII_FIX_MIN;
                    String str = readFixedAsciiString(strlen);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).floatValue();
                    } else {
                        return toBigDecimal(str).floatValue();
                    }
                }
                break;
        }
        throw notSupportType(type);
    }

    @Override
    public double readDoubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private double readDoubleValue0() {
        final byte[] bytes = this.bytes;
        byte type = bytes[offset++];
        int end = this.end;
        switch(type) {
            case BC_NULL:
                if ((context.features & Feature.ErrorOnNullForPrimitives.mask) != 0) {
                    throw new JSONException(info("long value not support input null"));
                }
                wasNull = true;
                return 0;
            case BC_INT8:
                return bytes[offset++];
            case BC_INT16:
                int int16Value = ((bytes[offset + 1] & 0xFF) + (bytes[offset] << 8));
                offset += 2;
                return int16Value;
            case BC_INT64:
                {
                    long int64Value = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    return (double) int64Value;
                }
            case BC_INT64_INT:
            case BC_INT32:
                {
                    int int32Value = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    return int32Value;
                }
            case BC_FLOAT:
                int int32Value = getIntBE(bytes, check3(offset, end));
                offset += 4;
                return Float.intBitsToFloat(int32Value);
            case BC_FLOAT_INT:
                {
                    return (float) readInt32Value();
                }
            case BC_DOUBLE_LONG:
                return readInt64Value();
            case BC_STR_ASCII:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, ISO_8859_1);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_STR_UTF16LE:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_16LE);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_STR_UTF8:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_8);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).intValue();
                    } else {
                        return toBigDecimal(str).intValue();
                    }
                }
            case BC_DECIMAL:
                {
                    int scale = readInt32Value();
                    BigInteger unscaledValue = readBigInteger();
                    BigDecimal decimal;
                    if (scale == 0) {
                        decimal = new BigDecimal(unscaledValue);
                    } else {
                        decimal = new BigDecimal(unscaledValue, scale);
                    }
                    return decimal.intValue();
                }
            case BC_FALSE:
            //            case FLOAT_NUM_0:
            case BC_DOUBLE_NUM_0:
                return 0;
            //            case FLOAT_NUM_1:
            case BC_DOUBLE_NUM_1:
            case BC_TRUE:
                return 1;
            default:
                if (isInt32Num(type)) {
                    return type;
                }
                if (isInt32Byte(type)) {
                    return getIntByte(bytes, offset++, type);
                }
                if (isInt32Short(type) && offset + 1 < end) {
                    int int3 = getInt3(bytes, offset, type);
                    this.offset = offset + 2;
                    return int3;
                }
                if (isInt64Num(type)) {
                    return (long) INT64_NUM_LOW_VALUE + (type - BC_INT64_NUM_MIN);
                }
                if (isInt64Byte(type)) {
                    return getLongByte(bytes, offset++, type);
                }
                if (isInt64Short(type) && offset + 1 < end) {
                    int value = getLong3(bytes, offset, type);
                    offset += 2;
                    return value;
                }
                if (type >= BC_STR_ASCII_FIX_MIN && type <= BC_STR_ASCII_FIX_MAX) {
                    int strlen = type - BC_STR_ASCII_FIX_MIN;
                    String str = readFixedAsciiString(strlen);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str).doubleValue();
                    } else {
                        return toBigDecimal(str).doubleValue();
                    }
                }
                break;
        }
        throw notSupportType(type);
    }

    @Override
    protected void readNumber0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Number readNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal readBigDecimal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BigDecimal readDecimal0(byte type) {
        int end = this.end;
        switch(type) {
            case BC_NULL:
                return null;
            case BC_DOUBLE_NUM_0:
            case BC_FALSE:
                return BigDecimal.ZERO;
            case BC_DOUBLE_NUM_1:
            case BC_TRUE:
                return BigDecimal.ONE;
            case BC_INT8:
                return BigDecimal.valueOf(bytes[offset++]);
            case BC_INT16:
                int int16Value = ((bytes[offset + 1] & 0xFF) + (bytes[offset] << 8));
                offset += 2;
                return BigDecimal.valueOf(int16Value);
            case BC_INT64_INT:
            case BC_INT32:
                {
                    int int32Value = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    return BigDecimal.valueOf(int32Value);
                }
            case BC_FLOAT_INT:
                {
                    float floatValue = (float) readInt32Value();
                    return BigDecimal.valueOf((long) floatValue);
                }
            case BC_FLOAT:
                {
                    int int32Value = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    float floatValue = Float.intBitsToFloat(int32Value);
                    return BigDecimal.valueOf((long) floatValue);
                }
            case BC_DOUBLE:
                {
                    long int64Value = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    double doubleValue = Double.longBitsToDouble(int64Value);
                    return BigDecimal.valueOf((long) doubleValue);
                }
            case BC_INT64:
                {
                    long int64Value = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    return BigDecimal.valueOf(int64Value);
                }
            case BC_BIGINT:
                {
                    BigInteger bigInt = readBigInteger();
                    return new BigDecimal(bigInt);
                }
            case BC_DOUBLE_LONG:
                {
                    double doubleValue = readInt64Value();
                    return BigDecimal.valueOf((long) doubleValue);
                }
            case BC_STR_ASCII:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, ISO_8859_1);
                    offset += strlen;
                    return toBigDecimal(str);
                }
            case BC_STR_UTF16LE:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_16LE);
                    offset += strlen;
                    return toBigDecimal(str);
                }
            case BC_STR_UTF8:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_8);
                    offset += strlen;
                    return toBigDecimal(str);
                }
            default:
                if (isInt32Num(type)) {
                    return BigDecimal.valueOf(type);
                }
                if (isInt32Byte(type)) {
                    return BigDecimal.valueOf(getIntByte(bytes, offset++, type));
                }
                if (isInt32Short(type) && offset + 1 < end) {
                    int int3 = getInt3(bytes, offset, type);
                    this.offset = offset + 2;
                    return BigDecimal.valueOf(int3);
                }
                if (isInt64Num(type)) {
                    int intValue = INT64_NUM_LOW_VALUE + (type - BC_INT64_NUM_MIN);
                    return BigDecimal.valueOf(intValue);
                }
                if (isInt64Byte(type)) {
                    return BigDecimal.valueOf(getLongByte(bytes, offset++, type));
                }
                if (isInt64Short(type) && offset + 1 < end) {
                    int intValue = getLong3(bytes, offset, type);
                    offset += 2;
                    return BigDecimal.valueOf(intValue);
                }
                if (type >= BC_STR_ASCII_FIX_MIN && type <= BC_STR_ASCII_FIX_MAX) {
                    int strlen = type - BC_STR_ASCII_FIX_MIN;
                    String str = readFixedAsciiString(strlen);
                    offset += strlen;
                    return toBigDecimal(str);
                }
                break;
        }
        throw notSupportType(type);
    }

    @Override
    public BigInteger readBigInteger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BigInteger readBigInteger0(byte type) {
        final byte[] bytes = this.bytes;
        int end = this.end;
        switch(type) {
            case BC_NULL:
                return null;
            case BC_DOUBLE_NUM_0:
            case BC_FALSE:
                return BigInteger.ZERO;
            case BC_DOUBLE_NUM_1:
            case BC_TRUE:
                return BigInteger.ONE;
            case BC_INT8:
                return BigInteger.valueOf(bytes[offset++]);
            case BC_INT16:
                int int16Value = ((bytes[offset + 1] & 0xFF) + (bytes[offset] << 8));
                offset += 2;
                return BigInteger.valueOf(int16Value);
            case BC_INT64_INT:
            case BC_INT32:
                {
                    int int32Value = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    return BigInteger.valueOf(int32Value);
                }
            case BC_FLOAT_INT:
                {
                    float floatValue = (float) readInt32Value();
                    return BigInteger.valueOf((long) floatValue);
                }
            case BC_FLOAT:
                {
                    int int32Value = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    float floatValue = Float.intBitsToFloat(int32Value);
                    return BigInteger.valueOf((long) floatValue);
                }
            case BC_DOUBLE:
                {
                    long int64Value = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    double doubleValue = Double.longBitsToDouble(int64Value);
                    return BigInteger.valueOf((long) doubleValue);
                }
            case BC_INT64:
                {
                    long int64Value = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    return BigInteger.valueOf(int64Value);
                }
            case BC_BINARY:
                {
                    int len = readInt32Value();
                    byte[] buf = new byte[len];
                    System.arraycopy(this.bytes, offset, buf, 0, len);
                    offset += len;
                    return new BigInteger(buf);
                }
            case BC_DECIMAL:
                {
                    int scale = readInt32Value();
                    BigInteger unscaledValue = readBigInteger();
                    BigDecimal decimal;
                    if (scale == 0) {
                        decimal = new BigDecimal(unscaledValue);
                    } else {
                        decimal = new BigDecimal(unscaledValue, scale);
                    }
                    return decimal.toBigInteger();
                }
            case BC_DOUBLE_LONG:
                {
                    double doubleValue = readInt64Value();
                    return BigInteger.valueOf((long) doubleValue);
                }
            case BC_STR_ASCII:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, ISO_8859_1);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str);
                    } else {
                        return toBigDecimal(str).toBigInteger();
                    }
                }
            case BC_STR_UTF8:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_8);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str);
                    } else {
                        return toBigDecimal(str).toBigInteger();
                    }
                }
            case BC_STR_UTF16LE:
                {
                    int strlen = readInt32Value();
                    String str = new String(bytes, offset, strlen, StandardCharsets.UTF_16LE);
                    offset += strlen;
                    if (str.indexOf('.') == -1) {
                        return new BigInteger(str);
                    } else {
                        return toBigDecimal(str).toBigInteger();
                    }
                }
            default:
                if (isInt32Num(type)) {
                    return BigInteger.valueOf(type);
                }
                if (isInt32Byte(type)) {
                    return BigInteger.valueOf(getIntByte(bytes, offset++, type));
                }
                if (isInt32Short(type) && offset + 1 < end) {
                    int int3 = getInt3(bytes, offset, type);
                    this.offset = offset + 2;
                    return BigInteger.valueOf(int3);
                }
                if (isInt64Num(type)) {
                    int intValue = INT64_NUM_LOW_VALUE + (type - BC_INT64_NUM_MIN);
                    return BigInteger.valueOf(intValue);
                }
                if (isInt64Byte(type)) {
                    return BigInteger.valueOf(getLongByte(bytes, offset++, type));
                }
                if (isInt64Short(type) && offset + 1 < end) {
                    int intValue = getLong3(bytes, offset, type);
                    offset += 2;
                    return BigInteger.valueOf(intValue);
                }
                if (type >= BC_STR_ASCII_FIX_MIN && type <= BC_STR_ASCII_FIX_MAX) {
                    int strlen = type - BC_STR_ASCII_FIX_MIN;
                    String str = readFixedAsciiString(strlen);
                    offset += strlen;
                    return new BigInteger(str);
                }
                break;
        }
        throw notSupportType(type);
    }

    @Override
    public LocalDate readLocalDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LocalDate readLocalDate0(int type) {
        if (type == BC_LOCAL_DATETIME) {
            return readLocalDateTime().toLocalDate();
        }
        if (type == BC_TIMESTAMP_WITH_TIMEZONE) {
            return readZonedDateTime().toLocalDate();
        }
        if (type >= BC_STR_ASCII_FIX_MIN && type <= BC_STR_ASCII_FIX_MAX) {
            int len = getStringLength();
            switch(len) {
                case 8:
                    return readLocalDate8();
                case 9:
                    return readLocalDate9();
                case 10:
                    return readLocalDate10();
                case 11:
                    return readLocalDate11();
                default:
                    if (bytes[offset + len] == 'Z') {
                        ZonedDateTime zdt = readZonedDateTime();
                        return zdt.toInstant().atZone(context.getZoneId()).toLocalDate();
                    }
                    break;
            }
            throw new JSONException("TODO : " + len + ", " + readString());
        }
        if (type == BC_STR_UTF8 || type == BC_STR_ASCII) {
            strtype = (byte) type;
            offset++;
            strlen = readLength();
            switch(strlen) {
                case 8:
                    return readLocalDate8();
                case 9:
                    return readLocalDate9();
                case 10:
                    {
                        return readLocalDate10();
                    }
                case 11:
                    return readLocalDate11();
                default:
                    break;
            }
        }
        throw notSupportType((byte) type);
    }

    @Override
    public LocalDateTime readLocalDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LocalDateTime readLocalDateTime0(int type) {
        /**
         * 定义的类型为<code>LocalDateTime</code>时，但是序列化时通过<code>@JSONField(format = "yyyy-MM-dd")</code>指定格式为<code>LocalDate</code>类型
         */
        if (type == BC_LOCAL_DATE) {
            LocalDate localDate = readLocalDate();
            return localDate == null ? null : LocalDateTime.of(localDate, LocalTime.MIN);
        }
        if (type == BC_TIMESTAMP_WITH_TIMEZONE) {
            return readZonedDateTime().toLocalDateTime();
        }
        if (type >= BC_STR_ASCII_FIX_MIN && type <= BC_STR_ASCII_FIX_MAX) {
            int len = getStringLength();
            LocalDate localDate;
            switch(len) {
                case 8:
                    localDate = readLocalDate8();
                    return localDate == null ? null : LocalDateTime.of(localDate, LocalTime.MIN);
                case 9:
                    localDate = readLocalDate9();
                    return localDate == null ? null : LocalDateTime.of(localDate, LocalTime.MIN);
                case 10:
                    localDate = readLocalDate10();
                    return localDate == null ? null : LocalDateTime.of(localDate, LocalTime.MIN);
                case 11:
                    localDate = readLocalDate11();
                    return localDate == null ? null : LocalDateTime.of(localDate, LocalTime.MIN);
                case 16:
                    return readLocalDateTime16();
                case 17:
                    return readLocalDateTime17();
                case 18:
                    return readLocalDateTime18();
                case 19:
                    return readLocalDateTime19();
                case 20:
                    return readLocalDateTime20();
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    LocalDateTime ldt = readLocalDateTimeX(len);
                    if (ldt != null) {
                        return ldt;
                    }
                    ZonedDateTime zdt = readZonedDateTimeX(len);
                    if (zdt != null) {
                        return zdt.toLocalDateTime();
                    }
                    break;
                default:
                    break;
            }
            throw new JSONException("TODO : " + len + ", " + readString());
        }
        throw notSupportType((byte) type);
    }

    @Override
    protected LocalDateTime readLocalDateTime12() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalDateTime readLocalDateTime14() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalDateTime readLocalDateTime16() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalDateTime readLocalDateTime17() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalTime readLocalTime10() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalTime readLocalTime11() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ZonedDateTime readZonedDateTimeX(int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void skipComment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalTime readLocalTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant readInstant() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OffsetTime readOffsetTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OffsetDateTime readOffsetDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ZonedDateTime readZonedDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ZonedDateTime readZonedDateTime0(int type) {
        switch(type) {
            case BC_NULL:
                return null;
            case BC_TIMESTAMP:
                {
                    long second = readInt64Value();
                    int nano = readInt32Value();
                    Instant instant = Instant.ofEpochSecond(second, nano);
                    return ZonedDateTime.ofInstant(instant, DEFAULT_ZONE_ID);
                }
            case BC_TIMESTAMP_MINUTES:
                {
                    long minutes = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    Instant instant = Instant.ofEpochSecond(minutes * 60);
                    return ZonedDateTime.ofInstant(instant, DEFAULT_ZONE_ID);
                }
            case BC_TIMESTAMP_SECONDS:
                {
                    long seconds = getIntBE(bytes, check3(offset, end));
                    offset += 4;
                    Instant instant = Instant.ofEpochSecond(seconds);
                    return ZonedDateTime.ofInstant(instant, DEFAULT_ZONE_ID);
                }
            case BC_LOCAL_DATE:
                {
                    int year = (bytes[offset++] << 8) + (bytes[offset++] & 0xFF);
                    byte month = bytes[offset++];
                    byte dayOfMonth = bytes[offset++];
                    LocalDate localDate = LocalDate.of(year, month, dayOfMonth);
                    return ZonedDateTime.of(localDate, LocalTime.MIN, DEFAULT_ZONE_ID);
                }
            case BC_LOCAL_DATETIME:
                {
                    int year = (bytes[offset++] << 8) + (bytes[offset++] & 0xFF);
                    byte month = bytes[offset++];
                    byte dayOfMonth = bytes[offset++];
                    byte hour = bytes[offset++];
                    byte minute = bytes[offset++];
                    byte second = bytes[offset++];
                    int nano = readInt32Value();
                    LocalDateTime ldt = LocalDateTime.of(year, month, dayOfMonth, hour, minute, second, nano);
                    return ZonedDateTime.of(ldt, DEFAULT_ZONE_ID);
                }
            case BC_INT64:
            case BC_TIMESTAMP_MILLIS:
                {
                    long millis = getLongBE(bytes, check7(offset, end));
                    offset += 8;
                    Instant instant = Instant.ofEpochMilli(millis);
                    return ZonedDateTime.ofInstant(instant, DEFAULT_ZONE_ID);
                }
            default:
                if (type >= BC_STR_ASCII_FIX_0 && type <= BC_STR_ASCII_FIX_MAX) {
                    offset--;
                    return readZonedDateTimeX(type - BC_STR_ASCII_FIX_MIN);
                }
                break;
        }
        throw notSupportType((byte) type);
    }

    @Override
    public UUID readUUID() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean readBool() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean readBoolValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean readBoolValue0(byte type) {
        final byte[] bytes = this.bytes;
        switch(type) {
            case BC_INT32_NUM_1:
                return true;
            case BC_INT32_NUM_0:
                return false;
            case BC_NULL:
                if ((context.features & Feature.ErrorOnNullForPrimitives.mask) != 0) {
                    throw new JSONException(info("long value not support input null"));
                }
                wasNull = true;
                return false;
            case BC_STR_ASCII_FIX_1:
                if (bytes[offset] == '1' || bytes[offset] == 'Y') {
                    offset++;
                    return true;
                }
                if (bytes[offset] == '0' || bytes[offset] == 'N') {
                    offset++;
                    return false;
                }
            case BC_STR_ASCII_FIX_4:
                if (bytes[offset] == 't' && bytes[offset + 1] == 'r' && bytes[offset + 2] == 'u' && bytes[offset + 3] == 'e') {
                    offset += 4;
                    return true;
                }
                if (bytes[offset] == 'T' && bytes[offset + 1] == 'R' && bytes[offset + 2] == 'U' && bytes[offset + 3] == 'E') {
                    offset += 4;
                    return true;
                }
            case BC_STR_ASCII_FIX_5:
                if (bytes[offset] == 'f' && bytes[offset + 1] == 'a' && bytes[offset + 2] == 'l' && bytes[offset + 3] == 's' && bytes[offset + 4] == 'e') {
                    offset += 5;
                    return false;
                }
                if (bytes[offset] == 'F' && bytes[offset + 1] == 'A' && bytes[offset + 2] == 'L' && bytes[offset + 3] == 'S' && bytes[offset + 4] == 'E') {
                    offset += 5;
                    return false;
                }
            case BC_STR_UTF8:
            case BC_STR_ASCII:
                {
                    strlen = readLength();
                    if (strlen == 1) {
                        if (bytes[offset] == 'Y') {
                            offset++;
                            return true;
                        }
                        if (bytes[offset] == 'N') {
                            offset++;
                            return true;
                        }
                    } else if (strlen == 4 && bytes[offset] == 't' && bytes[offset + 1] == 'r' && bytes[offset + 2] == 'u' && bytes[offset + 3] == 'e') {
                        offset += 4;
                        return true;
                    } else if (strlen == 5) {
                        if (bytes[offset] == 'f' && bytes[offset + 1] == 'a' && bytes[offset + 2] == 'l' && bytes[offset + 3] == 's' && bytes[offset + 4] == 'e') {
                            offset += 5;
                            return false;
                        } else if (bytes[offset] == 'F' && bytes[offset + 1] == 'A' && bytes[offset + 2] == 'L' && bytes[offset + 3] == 'S' && bytes[offset + 4] == 'E') {
                            offset += 5;
                            return false;
                        }
                    }
                    String str = new String(bytes, offset, strlen, ISO_8859_1);
                    offset += strlen;
                    throw new JSONException("not support input " + str);
                }
            case BC_STR_UTF16:
            case BC_STR_UTF16BE:
            case BC_STR_UTF16LE:
                {
                    strlen = readLength();
                    byte[] chars = new byte[strlen];
                    System.arraycopy(bytes, offset, chars, 0, strlen);
                    Charset charset = type == BC_STR_UTF16BE ? StandardCharsets.UTF_16BE : type == BC_STR_UTF16LE ? StandardCharsets.UTF_16LE : StandardCharsets.UTF_16;
                    String str = new String(chars, charset);
                    offset += strlen;
                    switch(str) {
                        case "0":
                        case "N":
                        case "false":
                        case "FALSE":
                            return false;
                        case "1":
                        case "Y":
                        case "true":
                        case "TRUE":
                            return true;
                        default:
                            throw new JSONException("not support input " + str);
                    }
                }
            default:
                throw notSupportType(type);
        }
    }

    @Override
    public boolean nextIfMatch(byte type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nextIfMatchTypedAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected int getStringLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date readDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDate readLocalDate8() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDate readLocalDate9() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalDate readLocalDate10() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalDate readLocalDate11() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalTime readLocalTime5() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalTime readLocalTime6() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalTime readLocalTime7() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalTime readLocalTime8() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalTime readLocalTime9() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalTime readLocalTime12() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalTime readLocalTime15() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalTime readLocalTime18() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalDateTime readLocalDateTime18() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalDateTime readLocalDateTime20() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readMillis19() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalDateTime readLocalDateTime19() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected LocalDateTime readLocalDateTimeX(int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String readPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfMatchIdent(char c0, char c1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfMatchIdent(char c0, char c1, char c2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long readFieldNameHashCodeUnquote() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfInfinity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfMatchIdent(char c0, char c1, char c2, char c3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfMatchIdent(char c0, char c1, char c2, char c3, char c4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfMatchIdent(char c0, char c1, char c2, char c3, char c4, char c5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SavePoint mark() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset(SavePoint savePoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getRawInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getRawLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match3() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nextIfName4Match4(byte name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match5(int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match6(int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match7(int name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match8(int name1, byte name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match9(long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nextIfName4Match10(long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nextIfName4Match11(long name1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nextIfName4Match12(long name1, byte name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match13(long name1, int name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match14(long name1, int name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match15(long name1, int name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match16(long name1, int name2, byte name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match17(long name1, long name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match18(long name1, long name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match19(long name1, long name2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match20(long name1, long name2, byte name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match21(long name1, long name2, int name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match22(long name1, long name2, int name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match23(long name1, long name2, int name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean nextIfName4Match24(long name1, long name2, int name3, byte name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match25(long name1, long name2, long name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match26(long name1, long name2, long name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match27(long name1, long name2, long name3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match28(long name1, long name2, long name3, byte name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match29(long name1, long name2, long name3, int name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match30(long name1, long name2, long name3, int name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match31(long name1, long name2, long name3, int name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match32(long name1, long name2, long name3, int name4, byte name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match33(long name1, long name2, long name3, long name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match34(long name1, long name2, long name3, long name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match35(long name1, long name2, long name3, long name4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match36(long name1, long name2, long name3, long name4, byte name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match37(long name1, long name2, long name3, long name4, int name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match38(long name1, long name2, long name3, long name4, int name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match39(long name1, long name2, long name3, long name4, int name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match40(long name1, long name2, long name3, long name4, int name5, byte name6) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match41(long name1, long name2, long name3, long name4, long name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match42(long name1, long name2, long name3, long name4, long name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean nextIfName4Match43(long name1, long name2, long name3, long name4, long name5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int check3(int off, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int check7(int off, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONException outOfBoundsCheckFromToIndex(int offset, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readArray(Collection list, Type itemType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
