package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONException;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.time.LocalTime;
import static com.alibaba.fastjson2.util.JDKUtils.*;
import static com.alibaba.fastjson2.util.NumberUtils.MULTIPLY_HIGH;

/**
 * IOUtils is a utility class that provides various I/O operations and helper methods
 * for working with byte arrays, character arrays, and other data structures used in
 * FASTJSON2 for serialization and deserialization.
 *
 * <p>This class contains optimized methods for:</p>
 * <ul>
 *   <li>Writing and reading primitive values to/from byte and character arrays</li>
 *   <li>Handling UTF-8 and UTF-16 encoding/decoding</li>
 *   <li>Working with date/time values</li>
 *   <li>Performing low-level memory operations</li>
 *   <li>Managing resource cleanup</li>
 * </ul>
 *
 * <p>All methods in this class are static and thread-safe.</p>
 *
 * @since 2.0.0
 */
public class IOUtils {

    static final short DOT_ZERO_16 = BIG_ENDIAN ? (short) ('.' << 8 | '0') : (short) ('0' << 8 | '.');

    static final int DOT_ZERO_32 = BIG_ENDIAN ? '.' << 16 | '0' : '0' << 16 | '.';

    static final short ZERO_DOT_16 = BIG_ENDIAN ? (short) ('0' << 8 | '.') : (short) ('.' << 8 | '0');

    static final int ZERO_DOT_32 = BIG_ENDIAN ? '0' << 16 | '.' : '.' << 16 | '0';

    static final short ZERO_ZERO_16 = '0' << 8 | '0';

    static final int ZERO_ZERO_32 = '0' << 16 | '0';

    static final int NULL_32 = BIG_ENDIAN ? 0x6e756c6c : 0x6c6c756e;

    static final long NULL_64 = BIG_ENDIAN ? 0x6e0075006c006cL : 0x6c006c0075006eL;

    static final int TRUE = BIG_ENDIAN ? 0x74727565 : 0x65757274;

    static final long TRUE_64 = BIG_ENDIAN ? 0x74007200750065L : 0x65007500720074L;

    static final int ALSE = BIG_ENDIAN ? 0x616c7365 : 0x65736c61;

    static final long ALSE_64 = BIG_ENDIAN ? 0x61006c00730065L : 0x650073006c0061L;

    public static final long DOT_X0 = BIG_ENDIAN ? 0x2e00L : 0x2eL;

    static final int[] sizeTable = { 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE };

    public static final int[] DIGITS_K_32 = new int[1024];

    public static final long[] DIGITS_K_64 = new long[1024];

    private static final byte[] MIN_LONG_BYTES = "-9223372036854775808".getBytes();

    private static final char[] MIN_LONG_CHARS = "-9223372036854775808".toCharArray();

    public static final short[] PACKED_DIGITS;

    public static final int[] PACKED_DIGITS_UTF16;

    static final long[] POWER_TEN = { 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L };

    private static final short ZERO_DOT_LATIN1;

    static {
        short[] shorts = new short[] { 0x3030, 0x3130, 0x3230, 0x3330, 0x3430, 0x3530, 0x3630, 0x3730, 0x3830, 0x3930, 0x3031, 0x3131, 0x3231, 0x3331, 0x3431, 0x3531, 0x3631, 0x3731, 0x3831, 0x3931, 0x3032, 0x3132, 0x3232, 0x3332, 0x3432, 0x3532, 0x3632, 0x3732, 0x3832, 0x3932, 0x3033, 0x3133, 0x3233, 0x3333, 0x3433, 0x3533, 0x3633, 0x3733, 0x3833, 0x3933, 0x3034, 0x3134, 0x3234, 0x3334, 0x3434, 0x3534, 0x3634, 0x3734, 0x3834, 0x3934, 0x3035, 0x3135, 0x3235, 0x3335, 0x3435, 0x3535, 0x3635, 0x3735, 0x3835, 0x3935, 0x3036, 0x3136, 0x3236, 0x3336, 0x3436, 0x3536, 0x3636, 0x3736, 0x3836, 0x3936, 0x3037, 0x3137, 0x3237, 0x3337, 0x3437, 0x3537, 0x3637, 0x3737, 0x3837, 0x3937, 0x3038, 0x3138, 0x3238, 0x3338, 0x3438, 0x3538, 0x3638, 0x3738, 0x3838, 0x3938, 0x3039, 0x3139, 0x3239, 0x3339, 0x3439, 0x3539, 0x3639, 0x3739, 0x3839, 0x3939, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 };
        int[] digits = new int[] { 0x300030, 0x310030, 0x320030, 0x330030, 0x340030, 0x350030, 0x360030, 0x370030, 0x380030, 0x390030, 0x300031, 0x310031, 0x320031, 0x330031, 0x340031, 0x350031, 0x360031, 0x370031, 0x380031, 0x390031, 0x300032, 0x310032, 0x320032, 0x330032, 0x340032, 0x350032, 0x360032, 0x370032, 0x380032, 0x390032, 0x300033, 0x310033, 0x320033, 0x330033, 0x340033, 0x350033, 0x360033, 0x370033, 0x380033, 0x390033, 0x300034, 0x310034, 0x320034, 0x330034, 0x340034, 0x350034, 0x360034, 0x370034, 0x380034, 0x390034, 0x300035, 0x310035, 0x320035, 0x330035, 0x340035, 0x350035, 0x360035, 0x370035, 0x380035, 0x390035, 0x300036, 0x310036, 0x320036, 0x330036, 0x340036, 0x350036, 0x360036, 0x370036, 0x380036, 0x390036, 0x300037, 0x310037, 0x320037, 0x330037, 0x340037, 0x350037, 0x360037, 0x370037, 0x380037, 0x390037, 0x300038, 0x310038, 0x320038, 0x330038, 0x340038, 0x350038, 0x360038, 0x370038, 0x380038, 0x390038, 0x300039, 0x310039, 0x320039, 0x330039, 0x340039, 0x350039, 0x360039, 0x370039, 0x380039, 0x390039, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1 };
        PACKED_DIGITS = shorts;
        PACKED_DIGITS_UTF16 = digits;
        for (int i = 0; i < 1000; i++) {
            int c0 = i < 10 ? 2 : i < 100 ? 1 : 0;
            int c1 = (i / 100) + '0';
            int c2 = ((i / 10) % 10) + '0';
            int c3 = i % 10 + '0';
            DIGITS_K_32[i] = c0 + (c1 << 8) + (c2 << 16) + (c3 << 24);
            long v = (c1 << 16) + (((long) c2) << 32) + (((long) c3) << 48);
            DIGITS_K_64[i] = c0 + v;
        }
        ZERO_DOT_LATIN1 = UNSAFE.getShort(new byte[] { '0', '.' }, ARRAY_BYTE_BASE_OFFSET);
    }

    private static short digitPair(int value) {
        return PACKED_DIGITS[value & 0x7f];
    }

    /**
     * Writes a pair of digits to a byte array at the specified position.
     * This method is used for efficient digit pair writing during number formatting.
     *
     * @param buf the byte array buffer to write to
     * @param charPos the position in the buffer where to write the digit pair
     * @param value the value (0-99) to write as a digit pair
     */
    public static void writeDigitPair(byte[] buf, int charPos, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a pair of digits to a character array at the specified position.
     * This method is used for efficient digit pair writing during number formatting.
     *
     * @param buf the character array buffer to write to
     * @param charPos the position in the buffer where to write the digit pair
     * @param value the value (0-99) to write as a digit pair
     */
    public static void writeDigitPair(char[] buf, int charPos, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the string size (number of digits) needed to represent an integer value.
     * This method is used to determine the buffer size needed for number formatting.
     *
     * @param x the integer value to calculate the string size for
     * @return the number of digits needed to represent the integer value
     */
    public static int stringSize(int x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the string size (number of digits) needed to represent a long value.
     * This method is used to determine the buffer size needed for number formatting.
     *
     * @param x the long value to calculate the string size for
     * @return the number of digits needed to represent the long value
     */
    public static int stringSize(long x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an integer to its character representation and writes it to a byte array.
     * This method handles negative numbers and optimizes digit conversion by processing
     * two digits at a time when possible.
     *
     * @param i the integer value to convert
     * @param index the starting index in the buffer where to write the characters
     * @param buf the byte array buffer to write the characters to
     */
    public static void getChars(int i, int index, byte[] buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts an integer to its character representation and writes it to a character array.
     * This method handles negative numbers and optimizes digit conversion by processing
     * two digits at a time when possible.
     *
     * @param i the integer value to convert
     * @param index the starting index in the buffer where to write the characters
     * @param buf the character array buffer to write the characters to
     */
    public static void getChars(int i, int index, char[] buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a long integer to its character representation and writes it to a byte array.
     * This method handles negative numbers and optimizes digit conversion by processing
     * two digits at a time when possible, switching to int-based processing when the value
     * fits in an integer.
     *
     * @param i the long integer value to convert
     * @param index the starting index in the buffer where to write the characters
     * @param buf the byte array buffer to write the characters to
     */
    public static void getChars(long i, int index, byte[] buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a long integer to its character representation and writes it to a character array.
     * This method handles negative numbers and optimizes digit conversion by processing
     * two digits at a time when possible, switching to int-based processing when the value
     * fits in an integer.
     *
     * @param i the long integer value to convert
     * @param index the starting index in the buffer where to write the characters
     * @param buf the character array buffer to write the characters to
     */
    public static void getChars(long i, int index, char[] buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a decimal number to a byte array buffer
     *
     * @param buf byte array buffer
     * @param off buffer starting offset
     * @param unscaledVal unscaled value (precision part of BigDecimal)
     * @param scale number of digits after the decimal point, caller must ensure scale &gt;= 0
     * @return offset after writing
     *
     * Note: This method trusts that the caller has ensured scale &gt;= 0
     */
    public static int writeDecimal(byte[] buf, int off, long unscaledVal, int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a decimal number to a character array buffer
     *
     * @param buf character array buffer
     * @param off buffer starting offset
     * @param unscaledVal unscaled value (precision part of BigDecimal)
     * @param scale number of digits after the decimal point, caller must ensure scale &gt;= 0
     * @return offset after writing
     *
     * Note: This method trusts that the caller has ensured scale &gt;= 0
     */
    public static int writeDecimal(char[] buf, int off, long unscaledVal, int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Encodes a UTF-16 byte array to UTF-8 byte array.
     * This method converts characters from a source byte array (containing UTF-16 encoded data)
     * to a destination byte array in UTF-8 encoding format.
     *
     * @param src the source byte array containing UTF-16 encoded data
     * @param offset the starting offset in the source array
     * @param len the number of bytes to encode from the source array
     * @param dst the destination byte array to write UTF-8 encoded data to
     * @param dp the starting position in the destination array
     * @return the updated position in the destination array after encoding
     */
    public static int encodeUTF8(byte[] src, int offset, int len, byte[] dst, int dp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Encodes a UTF-16 character array to UTF-8 byte array.
     * This method converts characters from a source character array to a destination
     * byte array in UTF-8 encoding format, with optimized handling for ASCII characters.
     *
     * @param src the source character array
     * @param offset the starting offset in the source array
     * @param len the number of characters to encode from the source array
     * @param dst the destination byte array to write UTF-8 encoded data to
     * @param dp the starting position in the destination array
     * @return the updated position in the destination array after encoding
     */
    public static int encodeUTF8(char[] src, int offset, int len, byte[] dst, int dp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void utf8_char2(byte[] src, int offset, int sl, char c, byte[] dst, int dp) {
        char d;
        if (c > '\uDBFF' || sl - offset < 1 || (d = UNSAFE.getChar(src, ARRAY_BYTE_BASE_OFFSET + offset)) < '\uDC00' || d > '\uDFFF') {
            throw new JSONException("malformed input off : " + offset);
        }
        int uc = ((c << 10) + d) + (0x010000 - ('\uD800' << 10) - '\uDC00');
        dst[dp] = (byte) (0xf0 | ((uc >> 18)));
        dst[dp + 1] = (byte) (0x80 | ((uc >> 12) & 0x3f));
        dst[dp + 2] = (byte) (0x80 | ((uc >> 6) & 0x3f));
        dst[dp + 3] = (byte) (0x80 | (uc & 0x3f));
    }

    private static void utf8_char2(char[] src, int offset, int sl, char c, byte[] dst, int dp) {
        char d;
        if (c > '\uDBFF' || sl - offset < 1 || (d = src[offset]) < '\uDC00' || d > '\uDFFF') {
            throw new JSONException("malformed input off : " + offset);
        }
        int uc = ((c << 10) + d) + (0x010000 - ('\uD800' << 10) - '\uDC00');
        dst[dp] = (byte) (0xf0 | ((uc >> 18)));
        dst[dp + 1] = (byte) (0x80 | ((uc >> 12) & 0x3f));
        dst[dp + 2] = (byte) (0x80 | ((uc >> 6) & 0x3f));
        dst[dp + 3] = (byte) (0x80 | (uc & 0x3f));
    }

    /**
     * Checks if the given string represents a valid number.
     * A valid number may have an optional leading '+' or '-' sign,
     * followed by one or more digits.
     *
     * @param str the string to check
     * @return true if the string represents a valid number, false otherwise
     */
    public static boolean isNumber(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the character array segment represents a valid number.
     * A valid number may have an optional leading '+' or '-' sign,
     * followed by one or more digits.
     *
     * @param buf the character array to check
     * @param off the starting offset in the array
     * @param len the number of characters to check
     * @return true if the character array segment represents a valid number, false otherwise
     */
    public static boolean isNumber(char[] buf, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the byte array segment represents a valid number.
     * A valid number may have an optional leading '+' or '-' sign,
     * followed by one or more digits.
     *
     * @param buf the byte array to check
     * @param off the starting offset in the array
     * @param len the number of bytes to check
     * @return true if the byte array segment represents a valid number, false otherwise
     */
    public static boolean isNumber(byte[] buf, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Safely closes a Closeable resource, ignoring any exceptions that may occur.
     * This method is a utility to close resources without having to handle
     * IOException or other exceptions.
     *
     * @param x the Closeable resource to close, can be null
     */
    public static void close(Closeable x) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decodes UTF-8 encoded byte array to a UTF-16 byte array.
     * This method converts UTF-8 encoded data from a source byte array to UTF-16 encoded
     * data in a destination byte array. Each UTF-16 character is stored as two consecutive bytes.
     *
     * @param src the source byte array containing UTF-8 encoded data
     * @param off the starting offset in the source array
     * @param len the number of bytes to decode from the source array
     * @param dst the destination byte array to write UTF-16 encoded data to
     * @return the number of bytes written to the destination array, or -1 if decoding fails
     */
    public static int decodeUTF8(byte[] src, int off, int len, byte[] dst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decodes UTF-8 encoded byte array to a character array.
     * This method converts UTF-8 encoded data from a source byte array to Unicode characters
     * in a destination character array, with optimized handling for ASCII characters.
     *
     * @param src the source byte array containing UTF-8 encoded data
     * @param off the starting offset in the source array
     * @param len the number of bytes to decode from the source array
     * @param dst the destination character array to write decoded characters to
     * @return the number of characters written to the destination array, or -1 if decoding fails
     */
    public static int decodeUTF8(byte[] src, int off, int len, char[] dst) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Counts the number of lines in a file.
     *  This method reads the specified file and counts the number of newline characters ('\
     * ')
     *  to determine the total number of lines in the file.
     *
     *  @param file the File to count lines in
     *  @return the number of lines in the file
     *  @throws Exception if an I/O error occurs while reading the file
     */
    public static long lines(File file) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     *  Counts the number of lines in an InputStream.
     *  This method reads data from the specified InputStream and counts the number of
     *  newline characters ('\
     * ') to determine the total number of lines in the stream.
     *
     *  @param in the InputStream to count lines in
     *  @return the number of lines in the stream
     *  @throws Exception if an I/O error occurs while reading the stream
     */
    public static long lines(InputStream in) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a LocalDate value to a byte array in ISO8601 format (yyyy-MM-dd).
     * This method formats a date with year, month, and day components and writes it to
     * the specified byte array buffer at the given offset.
     *
     * @param buf the byte array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param year the year component of the date
     * @param month the month component of the date (1-12)
     * @param dayOfMonth the day component of the date (1-31)
     * @return the updated offset after writing the date
     */
    public static int writeLocalDate(byte[] buf, int off, int year, int month, int dayOfMonth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a LocalDate value to a character array in ISO8601 format (yyyy-MM-dd).
     * This method formats a date with year, month, and day components and writes it to
     * the specified character array buffer at the given offset.
     *
     * @param buf the character array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param year the year component of the date
     * @param month the month component of the date (1-12)
     * @param dayOfMonth the day component of the date (1-31)
     * @return the updated offset after writing the date
     */
    public static int writeLocalDate(char[] buf, int off, int year, int month, int dayOfMonth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a LocalTime value to a byte array in ISO8601 format (HH:mm:ss).
     * This method formats a time with hour, minute, and second components and writes it to
     * the specified byte array buffer at the given offset.
     *
     * @param buf the byte array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param hour the hour component of the time (0-23)
     * @param minute the minute component of the time (0-59)
     * @param second the second component of the time (0-59)
     */
    public static void writeLocalTime(byte[] buf, int off, int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a LocalTime value to a byte array in ISO8601 format (HH:mm:ss[.nnnnnnnnn]).
     * This method formats a time with hour, minute, second, and nanosecond components
     * and writes it to the specified byte array buffer at the given offset.
     *
     * @param buf the byte array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param time the LocalTime object to write
     * @return the updated offset after writing the time (including nanoseconds if present)
     */
    public static int writeLocalTime(byte[] buf, int off, LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes nanosecond values to a byte array.
     * This method formats nanosecond values and writes them to the specified byte array
     * buffer at the given offset, typically used for writing fractional seconds in time values.
     *
     * @param buf the byte array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param nano the nanosecond value to write (0-999,999,999)
     * @return the updated offset after writing the nanoseconds
     */
    public static int writeNano(byte[] buf, int off, int nano) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes nanosecond values to a character array.
     * This method formats nanosecond values and writes them to the specified character array
     * buffer at the given offset, typically used for writing fractional seconds in time values.
     *
     * @param buf the character array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param nano the nanosecond value to write (0-999,999,999)
     * @return the updated offset after writing the nanoseconds
     */
    public static int writeNano(char[] buf, int off, int nano) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a LocalTime value to a character array in ISO8601 format (HH:mm:ss).
     * This method formats a time with hour, minute, and second components and writes it to
     * the specified character array buffer at the given offset.
     *
     * @param buf the character array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param hour the hour component of the time (0-23)
     * @param minute the minute component of the time (0-59)
     * @param second the second component of the time (0-59)
     */
    public static void writeLocalTime(char[] buf, int off, int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a LocalTime value to a character array in ISO8601 format (HH:mm:ss[.nnnnnnnnn]).
     * This method formats a time with hour, minute, second, and nanosecond components
     * and writes it to the specified character array buffer at the given offset.
     *
     * @param buf the character array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param time the LocalTime object to write
     * @return the updated offset after writing the time (including nanoseconds if present)
     */
    public static int writeLocalTime(char[] buf, int off, LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int writeInt4(byte[] buf, int off, int v) {
        // v / 100;
        int v1 = (int) (v * 1374389535L >> 37);
        int v0 = v - v1 * 100;
        int v2 = PACKED_DIGITS[v1 & 0x7f] | (PACKED_DIGITS[v0 & 0x7f] << 16);
        if (BIG_ENDIAN) {
            v2 = Integer.reverseBytes(v2);
        }
        UNSAFE.putInt(buf, ARRAY_BYTE_BASE_OFFSET + off, v2);
        return off + 4;
    }

    private static int writeInt4(char[] buf, int off, int v) {
        // v / 100;
        int v1 = (int) (v * 1374389535L >> 37);
        putLongUnaligned(buf, off, mergeInt64(v - v1 * 100, v1));
        return off + 4;
    }

    private static long mergeInt64(int v1, int v2) {
        long v = PACKED_DIGITS_UTF16[v2 & 0x7f] | ((long) PACKED_DIGITS_UTF16[v1 & 0x7f] << 32);
        if (BIG_ENDIAN) {
            v = Long.reverseBytes(v);
        }
        return v;
    }

    private static int writeInt3(byte[] buf, int off, int val) {
        int v = DIGITS_K_32[val & 0x3ff];
        UNSAFE.putInt(buf, ARRAY_BYTE_BASE_OFFSET + off, v >> ((((byte) v) + 1) << 3));
        return off + 3 - (byte) v;
    }

    private static int writeInt3(char[] buf, int off, int val) {
        long v = DIGITS_K_64[val & 0x3ff];
        UNSAFE.putLong(buf, ARRAY_CHAR_BASE_OFFSET + ((long) off << 1), v >> ((((short) v) + 1) << 4));
        return off + 3 - (byte) v;
    }

    private static int writeInt8(byte[] buf, int off, int v1, int v2) {
        // v1 / 100;
        int r1 = (int) (v1 * 1374389535L >> 37);
        // v2 / 100;
        int r2 = (int) (v2 * 1374389535L >> 37);
        long v = (PACKED_DIGITS[r1 & 0x7f]) | (PACKED_DIGITS[(v1 - r1 * 100) & 0x7f] << 16) | ((long) PACKED_DIGITS[r2 & 0x7f] << 32) | ((long) PACKED_DIGITS[(v2 - r2 * 100) & 0x7f] << 48);
        if (BIG_ENDIAN) {
            v = Long.reverseBytes(v);
        }
        UNSAFE.putLong(buf, ARRAY_BYTE_BASE_OFFSET + off, v);
        return off + 8;
    }

    private static int writeInt8(char[] buf, int off, int v1, int v2) {
        // v1 / 100;
        int r1 = (int) (v1 * 1374389535L >> 37);
        long x1 = (PACKED_DIGITS_UTF16[r1 & 0x7f]) | ((long) PACKED_DIGITS_UTF16[(v1 - r1 * 100) & 0x7f] << 32);
        // v2 / 100;
        int r2 = (int) (v2 * 1374389535L >> 37);
        long x2 = (PACKED_DIGITS_UTF16[r2 & 0x7f]) | ((long) PACKED_DIGITS_UTF16[(v2 - r2 * 100) & 0x7f] << 32);
        if (BIG_ENDIAN) {
            x1 = Long.reverseBytes(x1);
            x2 = Long.reverseBytes(x2);
        }
        UNSAFE.putLong(buf, ARRAY_CHAR_BASE_OFFSET + ((long) off << 1), x1);
        UNSAFE.putLong(buf, ARRAY_CHAR_BASE_OFFSET + ((long) off << 1) + 8, x2);
        return off + 8;
    }

    /**
     * Writes a 64-bit long integer value to a byte array.
     * This method converts a long integer to its string representation and writes it
     * to the specified byte array buffer at the given offset, handling negative values
     * and optimizing for different value ranges.
     *
     * @param buf the byte array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param val the long integer value to write
     * @return the updated offset after writing the value
     */
    public static int writeInt64(byte[] buf, int off, long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a 64-bit long integer value to a character array.
     * This method converts a long integer to its string representation and writes it
     * to the specified character array buffer at the given offset, handling negative values
     * and optimizing for different value ranges.
     *
     * @param buf the character array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param val the long integer value to write
     * @return the updated offset after writing the value
     */
    public static int writeInt64(char[] buf, int off, long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an 8-bit byte value as an integer to a byte array.
     * This method converts a byte value to its string representation and writes it
     * to the specified byte array buffer at the given position, handling negative values
     * and optimizing for different value ranges.
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to start writing
     * @param value the byte value to write as an integer
     * @return the updated position after writing the value
     */
    public static int writeInt8(final byte[] buf, int pos, final byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an 8-bit byte value as an integer to a character array.
     * This method converts a byte value to its string representation and writes it
     * to the specified character array buffer at the given position, handling negative values
     * and optimizing for different value ranges.
     *
     * @param buf the character array buffer to write to
     * @param pos the position in the buffer where to start writing
     * @param value the byte value to write as an integer
     * @return the updated position after writing the value
     */
    public static int writeInt8(char[] buf, int pos, final byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a 16-bit short value as an integer to a byte array.
     * This method converts a short value to its string representation and writes it
     * to the specified byte array buffer at the given position, handling negative values
     * and optimizing for different value ranges.
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to start writing
     * @param value the short value to write as an integer
     * @return the updated position after writing the value
     */
    public static int writeInt16(byte[] buf, int pos, final short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a 16-bit short value as an integer to a character array.
     * This method converts a short value to its string representation and writes it
     * to the specified character array buffer at the given position, handling negative values
     * and optimizing for different value ranges.
     *
     * @param buf the character array buffer to write to
     * @param pos the position in the buffer where to start writing
     * @param value the short value to write as an integer
     * @return the updated position after writing the value
     */
    public static int writeInt16(char[] buf, int pos, final short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a 32-bit integer value to a byte array.
     * This method converts a long value to its string representation and writes it
     * to the specified byte array buffer at the given offset, handling negative values
     * and optimizing for different value ranges.
     *
     * @param buf the byte array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param val the long value to write as an integer
     * @return the updated offset after writing the value
     */
    public static int writeInt32(final byte[] buf, int off, long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a 32-bit integer value to a character array.
     * This method converts a long value to its string representation and writes it
     * to the specified character array buffer at the given offset, handling negative values
     * and optimizing for different value ranges.
     *
     * @param buf the character array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param val the long value to write as an integer
     * @return the updated offset after writing the value
     */
    public static int writeInt32(final char[] buf, int off, long val) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a byte value from a byte array at the specified position.
     * This method retrieves a byte value from the specified byte array at the given position
     * using unsafe memory operations for improved performance.
     *
     * @param buf the byte array buffer to read from
     * @param pos the position in the buffer where to read the byte value
     * @return the byte value at the specified position
     */
    public static byte getByte(byte[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a character value from a character array at the specified position.
     * This method retrieves a character value from the specified character array at the given position
     * using unsafe memory operations for improved performance.
     *
     * @param buf the character array buffer to read from
     * @param pos the position in the buffer where to read the character value
     * @return the character value at the specified position
     */
    public static char getChar(char[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a character value from a byte array at the specified position.
     * This method retrieves a character value from the specified byte array at the given position
     * using unsafe memory operations for improved performance.
     *
     * @param buf the byte array buffer to read from
     * @param pos the position in the buffer where to read the character value
     * @return the character value at the specified position
     */
    public static char getChar(byte[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void putByte(byte[] buf, int pos, byte v) {
        UNSAFE.putByte(buf, ARRAY_BYTE_BASE_OFFSET + pos, v);
    }

    private static void putChar(char[] buf, int pos, char v) {
        UNSAFE.putChar(buf, ARRAY_CHAR_BASE_OFFSET + ((long) pos << 1), v);
    }

    /**
     * Writes a short value to a byte array in big-endian byte order.
     * This method puts a short value into the specified byte array at the given position
     * using big-endian byte ordering (most significant byte first).
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to write the short value
     * @param v the short value to write
     */
    public static void putShortBE(byte[] buf, int pos, short v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a short value to a byte array in little-endian byte order.
     * This method puts a short value into the specified byte array at the given position
     * using little-endian byte ordering (least significant byte first).
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to write the short value
     * @param v the short value to write
     */
    public static void putShortLE(byte[] buf, int pos, short v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an int value to a byte array in big-endian byte order.
     * This method puts an int value into the specified byte array at the given position
     * using big-endian byte ordering (most significant byte first).
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to write the int value
     * @param v the int value to write
     */
    public static void putIntBE(byte[] buf, int pos, int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an int value to a byte array in little-endian byte order.
     * This method puts an int value into the specified byte array at the given position
     * using little-endian byte ordering (least significant byte first).
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to write the int value
     * @param v the int value to write
     */
    public static void putIntLE(byte[] buf, int pos, int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an int value to a character array in little-endian byte order.
     * This method puts an int value into the specified character array at the given position
     * using little-endian byte ordering (least significant byte first).
     *
     * @param buf the character array buffer to write to
     * @param pos the position in the buffer where to write the int value
     * @param v the int value to write
     */
    public static void putIntLE(char[] buf, int pos, int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a short value to a byte array without alignment considerations.
     * This method puts a short value into the specified byte array at the given position
     * without performing any byte order conversion or alignment adjustments.
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to write the short value
     * @param v the short value to write
     */
    public static void putShortUnaligned(byte[] buf, int pos, short v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an int value to a character array without alignment considerations.
     * This method puts an int value into the specified character array at the given position
     * without performing any byte order conversion or alignment adjustments.
     *
     * @param buf the character array buffer to write to
     * @param pos the position in the buffer where to write the int value
     * @param v the int value to write
     */
    public static void putIntUnaligned(char[] buf, int pos, int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes an int value to a byte array without alignment considerations.
     * This method puts an int value into the specified byte array at the given position
     * without performing any byte order conversion or alignment adjustments.
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to write the int value
     * @param v the int value to write
     */
    public static void putIntUnaligned(byte[] buf, int pos, int v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a long value to a character array in little-endian byte order.
     * This method puts a long value into the specified character array at the given position
     * using little-endian byte ordering (least significant byte first).
     *
     * @param buf the character array buffer to write to
     * @param pos the position in the buffer where to write the long value
     * @param v the long value to write
     */
    public static void putLongLE(char[] buf, int pos, long v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a long value to a character array without alignment considerations.
     * This method puts a long value into the specified character array at the given position
     * without performing any byte order conversion or alignment adjustments.
     *
     * @param buf the character array buffer to write to
     * @param pos the position in the buffer where to write the long value
     * @param v the long value to write
     */
    public static void putLongUnaligned(char[] buf, int pos, long v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a long value to a byte array without alignment considerations.
     * This method puts a long value into the specified byte array at the given position
     * without performing any byte order conversion or alignment adjustments.
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to write the long value
     * @param v the long value to write
     */
    public static void putLongUnaligned(byte[] buf, int pos, long v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a long value to a byte array in big-endian byte order.
     * This method puts a long value into the specified byte array at the given position
     * using big-endian byte ordering (most significant byte first).
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to write the long value
     * @param v the long value to write
     */
    public static void putLongBE(byte[] buf, int pos, long v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a long value to a byte array in little-endian byte order.
     * This method puts a long value into the specified byte array at the given position
     * using little-endian byte ordering (least significant byte first).
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to write the long value
     * @param v the long value to write
     */
    public static void putLongLE(byte[] buf, int pos, long v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a boolean value to a byte array as a string representation.
     * This method writes either "true" or "false" to the specified byte array at the given offset.
     * For true values, it writes "true" (4 bytes), and for false values, it writes "false" (5 bytes).
     *
     * @param buf the byte array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param v the boolean value to write
     * @return the updated offset after writing the boolean value
     */
    public static int putBoolean(byte[] buf, int off, boolean v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes a boolean value to a character array as a string representation.
     * This method writes either "true" or "false" to the specified character array at the given offset.
     * For true values, it writes "true" (4 characters), and for false values, it writes "false" (5 characters).
     *
     * @param buf the character array buffer to write to
     * @param off the offset in the buffer where to start writing
     * @param v the boolean value to write
     * @return the updated offset after writing the boolean value
     */
    public static int putBoolean(char[] buf, int off, boolean v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a byte array contains the string "alse".
     * This method is used to verify if a byte sequence matches the "alse" portion of "false".
     *
     * @param buf the byte array buffer to check
     * @param pos the position in the buffer to check
     * @return true if the position contains "alse", false otherwise
     */
    public static boolean isALSE(byte[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a byte array does not contain the string "alse".
     * This method is used to verify if a byte sequence does not match the "alse" portion of "false".
     *
     * @param buf the byte array buffer to check
     * @param pos the position in the buffer to check
     * @return true if the position does not contain "alse", false otherwise
     */
    public static boolean notALSE(byte[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a character array contains the string "alse".
     * This method is used to verify if a character sequence matches the "alse" portion of "false".
     *
     * @param buf the character array buffer to check
     * @param pos the position in the buffer to check
     * @return true if the position contains "alse", false otherwise
     */
    public static boolean isALSE(char[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a character array does not contain the string "alse".
     * This method is used to verify if a character sequence does not match the "alse" portion of "false".
     *
     * @param buf the character array buffer to check
     * @param pos the position in the buffer to check
     * @return true if the position does not contain "alse", false otherwise
     */
    public static boolean notALSE(char[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a byte array contains the string "null".
     * This method is used to verify if a byte sequence matches the string "null".
     *
     * @param buf the byte array buffer to check
     * @param pos the position in the buffer to check
     * @return true if the position contains "null", false otherwise
     */
    public static boolean isNULL(byte[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a byte array does not contain the string "null".
     * This method is used to verify if a byte sequence does not match the string "null".
     *
     * @param buf the byte array buffer to check
     * @param pos the position in the buffer to check
     * @return true if the position does not contain "null", false otherwise
     */
    public static boolean notNULL(byte[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a byte array does not contain the string "true".
     * This method is used to verify if a byte sequence does not match the string "true".
     *
     * @param buf the byte array buffer to check
     * @param pos the position in the buffer to check
     * @return true if the position does not contain "true", false otherwise
     */
    public static boolean notTRUE(byte[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a character array does not contain the string "true".
     * This method is used to verify if a character sequence does not match the string "true".
     *
     * @param buf the character array buffer to check
     * @param pos the position in the buffer to check
     * @return true if the position does not contain "true", false otherwise
     */
    public static boolean notTRUE(char[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a character array contains the string "null".
     * This method is used to verify if a character sequence matches the string "null".
     *
     * @param buf the character array buffer to check
     * @param pos the position in the buffer to check
     * @return true if the position contains "null", false otherwise
     */
    public static boolean isNULL(char[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a character array does not contain the string "null".
     * This method is used to verify if a character sequence does not match the string "null".
     *
     * @param buf the character array buffer to check
     * @param pos the position in the buffer to check
     * @return true if the position does not contain "null", false otherwise
     */
    public static boolean notNULL(char[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes the string "null" to a byte array at the specified position.
     * This method puts the byte representation of "null" into the specified byte array
     * at the given position.
     *
     * @param buf the byte array buffer to write to
     * @param pos the position in the buffer where to write "null"
     */
    public static void putNULL(byte[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Writes the string "null" to a character array at the specified position.
     * This method puts the character representation of "null" into the specified character array
     * at the given position.
     *
     * @param buf the character array buffer to write to
     * @param pos the position in the buffer where to write "null"
     */
    public static void putNULL(char[] buf, int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a 4-digit number from a character array at the specified offset.
     * This method performs optimized digit extraction by processing 4 characters at once
     * using vector operations for improved performance.
     *
     * @param buf the character array to extract digits from
     * @param off the offset in the array where to start extracting
     * @return the extracted 4-digit number, or -1 if the characters are not valid digits
     */
    public static int digit4(char[] buf, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a 4-digit number from a byte array at the specified offset.
     * This method performs optimized digit extraction by processing 4 bytes at once
     * using vector operations for improved performance.
     *
     * @param buf the byte array to extract digits from
     * @param off the offset in the array where to start extracting
     * @return the extracted 4-digit number, or -1 if the bytes are not valid digits
     */
    public static int digit4(byte[] buf, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a 4-digit number from an integer value.
     * This method performs optimized digit extraction on a packed integer containing 4 digits
     * using vector operations for improved performance.
     *
     * @param x the integer containing packed digit information
     * @return the extracted 4-digit number, or -1 if the value does not contain valid digits
     */
    private static int digit4(int x) {
        /*
            Here we are doing a 4-Byte Vector operation on the Int type.

            x & 0xF0 != 0xC0
            ---------------
            0 0b0011_0000 & 0b1111_0000 = 0b0011_0000
            1 0b0011_0001 & 0b1111_0000 = 0b0011_0000
            2 0b0011_0010 & 0b1111_0000 = 0b0011_0000
            3 0b0011_0011 & 0b1111_0000 = 0b0011_0000
            4 0b0011_0100 & 0b1111_0000 = 0b0011_0000
            5 0b0011_0101 & 0b1111_0000 = 0b0011_0000
            6 0b0011_0110 & 0b1111_0000 = 0b0011_0000
            7 0b0011_0111 & 0b1111_0000 = 0b0011_0000
            8 0b0011_1000 & 0b1111_0000 = 0b0011_0000
            9 0b0011_1001 & 0b1111_0000 = 0b0011_0000

            (((d = x & 0x0F) + 0x06) & 0xF0) != 0
            ---------------
            0 ((0b0011_0000) & 0b0000_1111 + 0b0110_0000) & 0b1111_0000 = 0b0110_0000
            1 ((0b0011_0001) & 0b0000_1111 + 0b0110_0000) & 0b1111_0000 = 0b0110_0000
            2 ((0b0011_0010) & 0b0000_1111 + 0b0110_0000) & 0b1111_0000 = 0b0110_0000
            3 ((0b0011_0011) & 0b0000_1111 + 0b0110_0000) & 0b1111_0000 = 0b0110_0000
            4 ((0b0011_0100) & 0b0000_1111 + 0b0110_0000) & 0b1111_0000 = 0b0110_0000
            5 ((0b0011_0101) & 0b0000_1111 + 0b0110_0000) & 0b1111_0000 = 0b0110_0000
            6 ((0b0011_0110) & 0b0000_1111 + 0b0110_0000) & 0b1111_0000 = 0b0110_0000
            7 ((0b0011_0111) & 0b0000_1111 + 0b0110_0000) & 0b1111_0000 = 0b0110_0000
            8 ((0b0011_1000) & 0b0000_1111 + 0b0110_0000) & 0b1111_0000 = 0b0110_0000
            9 ((0b0011_1001) & 0b0000_1111 + 0b0110_0000) & 0b1111_0000 = 0b0110_0000
         */
        int d;
        if ((((x & 0xF0F0F0F0) - 0x30303030) | (((d = x & 0x0F0F0F0F) + 0x06060606) & 0xF0F0F0F0)) != 0) {
            return -1;
        }
        return (((d & 0xF) * 10 + ((d >> 8) & 0xF)) * 10 + ((d >> 16) & 0xF)) * 10 + (d >> 24);
    }

    /**
     * Extracts a 3-digit number from a character array at the specified offset.
     * This method performs optimized digit extraction by processing 3 characters at once
     * using vector operations for improved performance.
     *
     * @param buf the character array to extract digits from
     * @param off the offset in the array where to start extracting
     * @return the extracted 3-digit number, or -1 if the characters are not valid digits
     */
    public static int digit3(char[] buf, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a 3-digit number from a byte array at the specified offset.
     * This method performs optimized digit extraction by processing 3 bytes at once
     * using vector operations for improved performance.
     *
     * @param buf the byte array to extract digits from
     * @param off the offset in the array where to start extracting
     * @return the extracted 3-digit number, or -1 if the bytes are not valid digits
     */
    public static int digit3(byte[] buf, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a 3-digit number from an integer value.
     * This method performs optimized digit extraction on a packed integer containing 3 digits
     * using vector operations for improved performance.
     *
     * @param x the integer containing packed digit information
     * @return the extracted 3-digit number, or -1 if the value does not contain valid digits
     */
    private static int digit3(int x) {
        int d;
        if ((((x & 0xF0F0F0) - 0x303030) | (((d = x & 0x0F0F0F) + 0x060606) & 0xF0F0F0)) != 0) {
            return -1;
        }
        return ((d & 0xF) * 10 + ((d >> 8) & 0xF)) * 10 + (d >> 16);
    }

    /**
     * Extracts a 2-digit number from a character array at the specified offset.
     * This method performs optimized digit extraction by processing 2 characters at once
     * using vector operations for improved performance.
     *
     * @param buf the character array to extract digits from
     * @param off the offset in the array where to start extracting
     * @return the extracted 2-digit number, or -1 if the characters are not valid digits
     */
    public static int digit2(char[] buf, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a 2-digit number from a byte array at the specified offset.
     * This method performs optimized digit extraction by processing 2 bytes at once
     * using vector operations for improved performance.
     *
     * @param buf the byte array to extract digits from
     * @param off the offset in the array where to start extracting
     * @return the extracted 2-digit number, or -1 if the bytes are not valid digits
     */
    public static int digit2(byte[] buf, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the 2 characters at the specified offset in a character array represent valid digits.
     * This method performs optimized digit validation by processing 2 characters at once
     * using vector operations for improved performance.
     *
     * @param buf the character array to check
     * @param off the offset in the array where to start checking
     * @return true if both characters represent valid digits (0-9), false otherwise
     */
    public static boolean isDigit2(char[] buf, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Validates if the specified integer value represents a single digit (0-9).
     * This method checks if the input value is within the valid digit range.
     *
     * @param d the integer value to check
     * @return the input value if it's a valid digit (0-9), -1 otherwise
     */
    public static int digit(int d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a single digit from a character array at the specified offset.
     * This method performs optimized digit extraction for a single character.
     *
     * @param buf the character array to extract the digit from
     * @param off the offset in the array where to extract the digit
     * @return the extracted digit value (0-9), or -1 if the character is not a valid digit
     */
    public static int digit1(char[] buf, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a single digit from a byte array at the specified offset.
     * This method performs optimized digit extraction for a single byte.
     *
     * @param buf the byte array to extract the digit from
     * @param off the offset in the array where to extract the digit
     * @return the extracted digit value (0-9), or -1 if the byte is not a valid digit
     */
    public static int digit1(byte[] buf, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of a quote character in a byte array.
     * This method searches for either a single quote (') or double quote (") character
     * within the specified range of the byte array.
     *
     * @param buf the byte array to search in
     * @param quote the quote character to search for (either '\'' or '"')
     * @param fromIndex the index to start searching from
     * @param max the maximum index to search up to (exclusive)
     * @return the index of the quote character, or -1 if not found
     */
    public static int indexOfQuote(byte[] buf, int quote, int fromIndex, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of a quote character in a byte array using vectorized operations.
     * This method searches for either a single quote (') or double quote (") character
     * within the specified range of the byte array using optimized vector operations.
     *
     * @param buf the byte array to search in
     * @param quote the quote character to search for (either '\'' or '"')
     * @param fromIndex the index to start searching from
     * @param max the maximum index to search up to (exclusive)
     * @return the index of the quote character, or -1 if not found
     */
    public static int indexOfQuoteV(byte[] buf, int quote, int fromIndex, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of a double quote character in a byte array.
     * This method searches for a double quote (") character within the specified range
     * of the byte array.
     *
     * @param buf the byte array to search in
     * @param fromIndex the index to start searching from
     * @param max the maximum index to search up to (exclusive)
     * @return the index of the double quote character, or -1 if not found
     */
    public static int indexOfDoubleQuote(byte[] buf, int fromIndex, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of a double quote character in a byte array using vectorized operations.
     * This method searches for a double quote (") character within the specified range
     * of the byte array using optimized vector operations.
     *
     * @param buf the byte array to search in
     * @param fromIndex the index to start searching from
     * @param max the maximum index to search up to (exclusive)
     * @return the index of the double quote character, or -1 if not found
     */
    public static int indexOfDoubleQuoteV(byte[] buf, int fromIndex, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of a line separator character in a byte array.
     * This method searches for a newline ('\n') character within the specified range
     * of the byte array.
     *
     * @param buf the byte array to search in
     * @param fromIndex the index to start searching from
     * @param max the maximum index to search up to (exclusive)
     * @return the index of the line separator character, or -1 if not found
     */
    public static int indexOfLineSeparator(byte[] buf, int fromIndex, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of a line separator character in a byte array using vectorized operations.
     * This method searches for a newline ('\n') character within the specified range
     * of the byte array using optimized vector operations.
     *
     * @param buf the byte array to search in
     * @param fromIndex the index to start searching from
     * @param max the maximum index to search up to (exclusive)
     * @return the index of the line separator character, or -1 if not found
     */
    public static int indexOfLineSeparatorV(byte[] buf, int fromIndex, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of a slash character in a byte array.
     * This method searches for a backslash ('\') character within the specified range
     * of the byte array.
     *
     * @param buf the byte array to search in
     * @param fromIndex the index to start searching from
     * @param max the maximum index to search up to (exclusive)
     * @return the index of the slash character, or -1 if not found
     */
    public static int indexOfSlash(byte[] buf, int fromIndex, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of a slash character in a byte array using vectorized operations.
     * This method searches for a backslash ('\') character within the specified range
     * of the byte array using optimized vector operations.
     *
     * @param buf the byte array to search in
     * @param fromIndex the index to start searching from
     * @param max the maximum index to search up to (exclusive)
     * @return the index of the slash character, or -1 if not found
     */
    public static int indexOfSlashV(byte[] buf, int fromIndex, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if a byte array region matches a prefix string.
     * This method compares a segment of a byte array with a string prefix to see
     * if they match exactly.
     *
     * @param bytes the byte array to check
     * @param off the offset in the byte array where to start checking
     * @param prefix the string prefix to match against
     * @return true if the byte array region matches the prefix, false otherwise
     */
    public static boolean regionMatches(byte[] bytes, int off, String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of a character in a byte array.
     * This method searches for a specific character within the specified range
     * of the byte array.
     *
     * @param buf the byte array to search in
     * @param ch the character to search for
     * @param fromIndex the index to start searching from
     * @param max the maximum index to search up to (exclusive)
     * @return the index of the character, or -1 if not found
     */
    public static int indexOfChar(byte[] buf, int ch, int fromIndex, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Finds the index of a character in a character array.
     * This method searches for a specific character within the specified range
     * of the character array.
     *
     * @param buf the character array to search in
     * @param ch the character to search for
     * @param fromIndex the index to start searching from
     * @param max the maximum index to search up to (exclusive)
     * @return the index of the character, or -1 if not found
     */
    public static int indexOfChar(char[] buf, int ch, int fromIndex, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean notContains(long value, long vector) {
        /*
          for (int i = 0; i < 8; ++i) {
            byte c = (byte) v;
            if (c == quote) {
                return true;
            }
            v >>>= 8;
          }
          return false;
         */
        long x = value ^ vector;
        return (((x - 0x0101010101010101L) & ~x) & 0x8080808080808080L) == 0;
    }

    public static int hexDigit4(byte[] buf, int offset, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JSONException outOfBoundsCheckFromToIndex(int offset, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a 4-digit hexadecimal number from a byte array at the specified offset.
     * This method performs optimized hexadecimal digit extraction by processing 4 bytes at once
     * using vector operations for improved performance.
     *
     * @param buf the byte array to extract hexadecimal digits from
     * @param offset the offset in the array where to start extracting
     * @return the extracted 4-digit hexadecimal number
     */
    public static int hexDigit4(byte[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int hexDigit4(char[] buf, int offset, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts a 4-digit hexadecimal number from a character array at the specified offset.
     * This method performs optimized hexadecimal digit extraction by processing 4 characters at once
     * using vector operations for improved performance.
     *
     * @param buf the character array to extract hexadecimal digits from
     * @param offset the offset in the array where to start extracting
     * @return the extracted 4-digit hexadecimal number
     */
    public static int hexDigit4(char[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified character is a digit (0-9).
     * This method determines if a character represents a valid decimal digit.
     *
     * @param ch the character to check
     * @return true if the character is a digit (0-9), false otherwise
     */
    public static boolean isDigit(int ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a short value from a byte array at the specified offset without alignment considerations.
     * This method retrieves a short value from the specified byte array at the given offset
     * without performing any byte order conversion or alignment adjustments.
     *
     * @param buf the byte array to read from
     * @param offset the offset in the array where to read the short value
     * @return the short value at the specified offset
     */
    public static short getShortUnaligned(byte[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a short value from a byte array at the specified offset in big-endian byte order.
     * This method retrieves a short value from the specified byte array at the given offset
     * using big-endian byte ordering (most significant byte first).
     *
     * @param buf the byte array to read from
     * @param offset the offset in the array where to read the short value
     * @return the short value at the specified offset in big-endian order
     */
    public static short getShortBE(byte[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a short value from a byte array at the specified offset in little-endian byte order.
     * This method retrieves a short value from the specified byte array at the given offset
     * using little-endian byte ordering (least significant byte first).
     *
     * @param buf the byte array to read from
     * @param offset the offset in the array where to read the short value
     * @return the short value at the specified offset in little-endian order
     */
    public static short getShortLE(byte[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the specified position in a byte array contains a UTF-8 Byte Order Mark (BOM).
     * This method verifies if the first three bytes at the specified offset match the UTF-8 BOM
     * sequence (0xEF, 0xBB, 0xBF).
     *
     * @param buf the byte array to check
     * @param off the offset in the array where to check for the BOM
     * @return true if the position contains a UTF-8 BOM, false otherwise
     */
    public static boolean isUTF8BOM(byte[] buf, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an int value from a byte array at the specified offset in big-endian byte order.
     * This method retrieves an int value from the specified byte array at the given offset
     * using big-endian byte ordering (most significant byte first).
     *
     * @param buf the byte array to read from
     * @param offset the offset in the array where to read the int value
     * @return the int value at the specified offset in big-endian order
     */
    public static int getIntBE(byte[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an int value from a byte array at the specified offset in little-endian byte order.
     * This method retrieves an int value from the specified byte array at the given offset
     * using little-endian byte ordering (least significant byte first).
     *
     * @param buf the byte array to read from
     * @param offset the offset in the array where to read the int value
     * @return the int value at the specified offset in little-endian order
     */
    public static int getIntLE(byte[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an int value from a character array at the specified offset in little-endian byte order.
     * This method retrieves an int value from the specified character array at the given offset
     * using little-endian byte ordering (least significant byte first).
     *
     * @param buf the character array to read from
     * @param offset the offset in the array where to read the int value
     * @return the int value at the specified offset in little-endian order
     */
    public static int getIntLE(char[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an int value from a byte array at the specified offset without alignment considerations.
     * This method retrieves an int value from the specified byte array at the given offset
     * without performing any byte order conversion or alignment adjustments.
     *
     * @param buf the byte array to read from
     * @param offset the offset in the array where to read the int value
     * @return the int value at the specified offset
     */
    public static int getIntUnaligned(byte[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets an int value from a character array at the specified offset without alignment considerations.
     * This method retrieves an int value from the specified character array at the given offset
     * without performing any byte order conversion or alignment adjustments.
     *
     * @param buf the character array to read from
     * @param offset the offset in the array where to read the int value
     * @return the int value at the specified offset
     */
    public static int getIntUnaligned(char[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a long value from a byte array at the specified offset in big-endian byte order.
     * This method retrieves a long value from the specified byte array at the given offset
     * using big-endian byte ordering (most significant byte first).
     *
     * @param buf the byte array to read from
     * @param offset the offset in the array where to read the long value
     * @return the long value at the specified offset in big-endian order
     */
    public static long getLongBE(byte[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a long value from a byte array at the specified offset without alignment considerations.
     * This method retrieves a long value from the specified byte array at the given offset
     * without performing any byte order conversion or alignment adjustments.
     *
     * @param buf the byte array to read from
     * @param offset the offset in the array where to read the long value
     * @return the long value at the specified offset
     */
    public static long getLongUnaligned(byte[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a long value from a character array at the specified offset without alignment considerations.
     * This method retrieves a long value from the specified character array at the given offset
     * without performing any byte order conversion or alignment adjustments.
     *
     * @param buf the character array to read from
     * @param offset the offset in the array where to read the long value
     * @return the long value at the specified offset
     */
    public static long getLongUnaligned(char[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a long value from a byte array at the specified offset in little-endian byte order.
     * This method retrieves a long value from the specified byte array at the given offset
     * using little-endian byte ordering (least significant byte first).
     *
     * @param buf the byte array to read from
     * @param offset the offset in the array where to read the long value
     * @return the long value at the specified offset in little-endian order
     */
    public static long getLongLE(byte[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets a long value from a character array at the specified offset in little-endian byte order.
     * This method retrieves a long value from the specified character array at the given offset
     * using little-endian byte ordering (least significant byte first).
     *
     * @param buf the character array to read from
     * @param offset the offset in the array where to read the long value
     * @return the long value at the specified offset in little-endian order
     */
    public static long getLongLE(char[] buf, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a 2-digit hexadecimal value to its character representation.
     * This method transforms a packed 2-digit hexadecimal value into its ASCII character
     * representation using optimized bit operations.
     *
     * @param i the packed 2-digit hexadecimal value to convert
     * @return the character representation of the hexadecimal value
     */
    public static short hex2(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a 2-digit hexadecimal value to its uppercase character representation.
     * This method transforms a packed 2-digit hexadecimal value into its uppercase ASCII
     * character representation using optimized bit operations.
     *
     * @param i the packed 2-digit hexadecimal value to convert
     * @return the uppercase character representation of the hexadecimal value
     */
    public static short hex2U(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a 2-digit hexadecimal value to its UTF-16 character representation.
     * This method transforms a packed 2-digit hexadecimal value into its UTF-16 character
     * representation using optimized bit operations.
     *
     * @param i the packed 2-digit hexadecimal value to convert
     * @return the UTF-16 character representation of the hexadecimal value
     */
    public static int utf16Hex2(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a 4-digit hexadecimal value to its uppercase character representation.
     * This method transforms a packed 4-digit hexadecimal value into its uppercase ASCII
     * character representation using optimized bit operations.
     *
     * @param i the packed 4-digit hexadecimal value to convert
     * @return the uppercase character representation of the hexadecimal value
     */
    public static int hex4U(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a 4-digit hexadecimal value to its uppercase UTF-16 character representation.
     * This method transforms a packed 4-digit hexadecimal value into its uppercase UTF-16
     * character representation using optimized bit operations.
     *
     * @param i the packed 4-digit hexadecimal value to convert
     * @return the uppercase UTF-16 character representation of the hexadecimal value
     */
    public static long utf16Hex4U(long i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int reverseBytesExpand(int i) {
        // i = Integer.reverseBytes(Integer.expand(i, 0xF0F0F0F0));
        return ((i & 0xF000) >> 12) | (i & 0xF00) | ((i & 0xF0) << 12) | ((i & 0xF) << 24);
    }

    private static long utf16ReverseBytesExpand(long i) {
        // i = Long.reverseBytes(Long.expand(i, 0x00F000F0_00F000F0));
        return ((i & 0xF000L) >> 12) | ((i & 0xF00L) << 8) | ((i & 0xF0L) << 28) | ((i & 0xFL) << 48);
    }

    /**
     * Converts an integer value between big-endian and little-endian byte orders.
     * This method conditionally reverses the byte order of an integer value based on
     * the specified endianness flag and the system's native endianness.
     *
     * @param big true to convert to big-endian, false to convert to little-endian
     * @param n the integer value to convert
     * @return the converted integer value in the specified byte order
     */
    public static int convEndian(boolean big, int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a long value between big-endian and little-endian byte orders.
     * This method conditionally reverses the byte order of a long value based on
     * the specified endianness flag and the system's native endianness.
     *
     * @param big true to convert to big-endian, false to convert to little-endian
     * @param n the long value to convert
     * @return the converted long value in the specified byte order
     */
    public static long convEndian(boolean big, long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static short convEndian(boolean big, short n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if a character array segment contains only Latin-1 characters.
     * This method verifies that all characters in the specified segment of the character
     * array are within the Latin-1 character set (Unicode code points 0-255).
     *
     * @param buf the character array to check
     * @param off the starting offset in the array
     * @param len the number of characters to check
     * @return true if all characters in the segment are Latin-1, false otherwise
     */
    public static boolean isLatin1(char[] buf, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if a string contains only ASCII characters.
     * This method verifies that all characters in the specified string are within
     * the ASCII character set (Unicode code points 0-127).
     *
     * @param str the string to check
     * @return true if all characters in the string are ASCII, false otherwise
     */
    public static boolean isASCII(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if a byte array contains only ASCII characters.
     * This method verifies that all bytes in the specified byte array are within
     * the ASCII character set (values 0-127).
     *
     * @param buf the byte array to check
     * @return true if all bytes in the array are ASCII, false otherwise
     */
    public static boolean isASCII(byte[] buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if a byte array segment contains only ASCII characters.
     * This method verifies that all bytes in the specified segment of the byte array
     * are within the ASCII character set (values 0-127).
     *
     * @param buf the byte array to check
     * @param off the starting offset in the array
     * @param len the number of bytes to check
     * @return true if all bytes in the segment are ASCII, false otherwise
     */
    public static boolean isASCII(byte[] buf, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if a byte array segment contains only ASCII characters and no backslash characters.
     * This method verifies that all bytes in the specified segment of the byte array are within
     * the ASCII character set (values 0-127) and do not contain any backslash ('\\') characters.
     *
     * @param buf the byte array to check
     * @param off the starting offset in the array
     * @param len the number of bytes to check
     * @return true if all bytes in the segment are ASCII and not backslashes, false otherwise
     */
    public static boolean isNonSlashASCII(byte[] buf, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isDigitLatin1(int c) {
        return c >= '0' && c <= '9';
    }

    /**
     * Parses an integer value from a byte array segment.
     * This method converts a sequence of ASCII digit characters in a byte array segment
     * to an integer value, handling optional leading '+' or '-' signs.
     *
     * @param buf the byte array containing the digit characters
     * @param off the starting offset in the array
     * @param len the number of bytes to parse
     * @return the parsed integer value
     * @throws NumberFormatException if the byte array segment does not contain a valid integer representation
     */
    public static int parseInt(byte[] buf, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
