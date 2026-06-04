package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.ObjectReaderImplDate;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.zone.ZoneRules;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import static com.alibaba.fastjson2.util.DateUtils.DateTimeFormatPattern.*;
import static com.alibaba.fastjson2.util.IOUtils.*;
import static com.alibaba.fastjson2.util.JDKUtils.*;
import static java.time.ZoneOffset.UTC;

/**
 * DateUtils provides utility methods for parsing and formatting dates in various formats.
 * It supports multiple date formats including ISO 8601, RFC formats, and custom patterns.
 *
 * <p>This class offers functionality for:
 * <ul>
 *   <li>Parsing date strings in various formats to Date objects</li>
 *   <li>Formatting Date objects to date strings</li>
 *   <li>Working with different time zones and locales</li>
 *   <li>Handling special date formats like cookies and HTTP headers</li>
 *   <li>Converting between different date representations</li>
 * </ul>
 *
 * <p>Example usage:
 * <pre>
 * // Parse a date string
 * Date date = DateUtils.parseDate("2023-12-25 10:30:45");
 *
 * // Format a Date object
 * String formatted = DateUtils.formatDate(new Date(), "yyyy-MM-dd HH:mm:ss");
 *
 * // Parse with specific format and time zone
 * Date date2 = DateUtils.parseDate("2023/12/25 10:30:45", "yyyy/MM/dd HH:mm:ss", ZoneId.of("UTC"));
 * </pre>
 *
 * @since 2.0.0
 */
public class DateUtils {

    public static final ZoneId DEFAULT_ZONE_ID = ZoneId.systemDefault();

    public static final String SHANGHAI_ZONE_ID_NAME = "Asia/Shanghai";

    public static final ZoneId SHANGHAI_ZONE_ID;

    public static final ZoneRules SHANGHAI_ZONE_RULES;

    static {
        ZoneId zoneId = null;
        ZoneRules zoneRules = null;
        try {
            zoneId = SHANGHAI_ZONE_ID_NAME.equals(DEFAULT_ZONE_ID.getId()) ? DEFAULT_ZONE_ID : ZoneId.of(SHANGHAI_ZONE_ID_NAME);
            zoneRules = zoneId.getRules();
        } catch (Exception ignored) {
            // ignore
        }
        SHANGHAI_ZONE_ID = zoneId;
        SHANGHAI_ZONE_RULES = zoneRules;
    }

    public static final String OFFSET_8_ZONE_ID_NAME = "+08:00";

    public static final ZoneId OFFSET_8_ZONE_ID = ZoneId.of(OFFSET_8_ZONE_ID_NAME);

    public static final LocalDate LOCAL_DATE_19700101 = LocalDate.of(1970, 1, 1);

    static DateTimeFormatter DATE_TIME_FORMATTER_34;

    static DateTimeFormatter DATE_TIME_FORMATTER_COOKIE;

    static DateTimeFormatter DATE_TIME_FORMATTER_COOKIE_LOCAL;

    static DateTimeFormatter DATE_TIME_FORMATTER_RFC_2822;

    static final int LOCAL_EPOCH_DAY;

    static {
        final long timeMillis = System.currentTimeMillis();
        ZoneId zoneId = DEFAULT_ZONE_ID;
        final long SECONDS_PER_DAY = 60 * 60 * 24;
        long epochSecond = Math.floorDiv(timeMillis, 1000L);
        int offsetTotalSeconds;
        if (zoneId == SHANGHAI_ZONE_ID || zoneId.getRules() == SHANGHAI_ZONE_RULES) {
            offsetTotalSeconds = getShanghaiZoneOffsetTotalSeconds(epochSecond);
        } else {
            Instant instant = Instant.ofEpochMilli(timeMillis);
            offsetTotalSeconds = zoneId.getRules().getOffset(instant).getTotalSeconds();
        }
        long localSecond = epochSecond + offsetTotalSeconds;
        LOCAL_EPOCH_DAY = (int) Math.floorDiv(localSecond, SECONDS_PER_DAY);
    }

    static class CacheDate8 {

        static final String[] CACHE = new String[1024];
    }

    static class CacheDate10 {

        static final String[] CACHE = new String[1024];
    }

    /**
     * Parses a date string in the format "yyyy-MM-dd HH:mm:ss" to a Date object.
     * Uses the default time zone for parsing.
     *
     * @param str the date string to parse, e.g., "2023-12-25 10:30:45"
     * @return the parsed Date object, or null if the input string is null or empty
     */
    public static Date parseDateYMDHMS19(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a date string with the specified format to a Date object.
     * Uses the default time zone for parsing.
     *
     * @param str the date string to parse
     * @param format the format pattern to use for parsing
     * @return the parsed Date object, or null if the input string is null, empty, or "null"
     */
    public static Date parseDate(String str, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a date string with the specified format and time zone to a Date object.
     *
     * @param str the date string to parse
     * @param format the format pattern to use for parsing
     * @param zoneId the time zone to use for parsing
     * @return the parsed Date object, or null if the input string is null, empty, or "null"
     */
    public static Date parseDate(String str, String format, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a date string to a Date object using default parsing rules.
     * Uses the default time zone for parsing.
     *
     * @param str the date string to parse
     * @return the parsed Date object, or null if the input string is null, empty, or "null"
     */
    public static Date parseDate(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a date string to a Date object using default parsing rules.
     * Uses the specified time zone for parsing.
     *
     * @param str the date string to parse
     * @param zoneId the time zone to use for parsing
     * @return the parsed Date object, or null if the input string is null, empty, or "null"
     */
    public static Date parseDate(String str, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a date string to milliseconds since epoch using default parsing rules.
     * Uses the default time zone for parsing.
     *
     * @param str the date string to parse
     * @return the parsed milliseconds since epoch, or 0 if the input string is null
     */
    public static long parseMillis(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a date string to milliseconds since epoch using default parsing rules.
     * Uses the specified time zone for parsing.
     *
     * @param str the date string to parse
     * @param zoneId the time zone to use for parsing
     * @return the parsed milliseconds since epoch, or 0 if the input string is null
     */
    public static long parseMillis(String str, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a date string to a LocalDateTime object using default parsing rules.
     *
     * @param str the date string to parse
     * @return the parsed LocalDateTime object, or null if the input string is null or empty
     */
    public static LocalDateTime parseLocalDateTime(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a date string to a LocalDateTime object using default parsing rules
     * with specified offset and length.
     *
     * @param str the date string to parse
     * @param off the offset in the string to start parsing from
     * @param len the length of the substring to parse
     * @return the parsed LocalDateTime object, or null if the input string is null or empty
     */
    public static LocalDateTime parseLocalDateTime(String str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a character array to a LocalDateTime object using default parsing rules
     * with specified offset and length.
     *
     * @param str the character array to parse
     * @param off the offset in the array to start parsing from
     * @param len the length of the subarray to parse
     * @return the parsed LocalDateTime object, or null if the input array is null or empty
     */
    /**
     * Parses a character array to a LocalDateTime object using default parsing rules
     * with specified offset and length.
     *
     * @param str the character array to parse
     * @param off the offset in the array to start parsing from
     * @param len the length of the subarray to parse
     * @return the parsed LocalDateTime object, or null if the input array is null or empty
     */
    public static LocalDateTime parseLocalDateTime(char[] str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a byte array to a LocalTime object with 5-character format (HH:mm).
     * Supports formats like "10:30".
     *
     * @param str the byte array to parse
     * @param off the offset in the array to start parsing from
     * @return the parsed LocalTime object, or null if the input array is null or too short
     */
    public static LocalTime parseLocalTime5(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a character array to a LocalTime object with 5-character format (HH:mm).
     * Supports formats like "10:30".
     *
     * @param str the character array to parse
     * @param off the offset in the array to start parsing from
     * @return the parsed LocalTime object, or null if the input array is null or too short
     */
    public static LocalTime parseLocalTime5(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a byte array to a LocalTime object with 6-character format (HHmmss).
     * Supports formats like "103045".
     *
     * @param str the byte array to parse
     * @param off the offset in the array to start parsing from
     * @return the parsed LocalTime object, or null if the input array is null or too short
     */
    public static LocalTime parseLocalTime6(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a character array to a LocalTime object with 6-character format (HHmmss).
     * Supports formats like "103045".
     *
     * @param str the character array to parse
     * @param off the offset in the array to start parsing from
     * @return the parsed LocalTime object, or null if the input array is null or too short
     */
    public static LocalTime parseLocalTime6(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime7(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime7(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime8(byte[] bytes, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime8(char[] bytes, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime(char c0, char c1, char c2, char c3, char c4, char c5, char c6, char c7) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime10(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime10(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime11(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime11(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime12(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime12(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime15(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime15(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime18(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime parseLocalTime18(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LocalTime localTime(int hour, int minute, int second) {
        return (hour | minute | second) < 0 ? null : LocalTime.of(hour, minute, second);
    }

    public static LocalDateTime parseLocalDateTime(byte[] str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDate parseLocalDate(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDate parseLocalDate(byte[] str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a character array to a LocalDate object using default parsing rules
     * with specified offset and length.
     *
     * @param str the character array to parse
     * @param off the offset in the array to start parsing from
     * @param len the length of the subarray to parse
     * @return the parsed LocalDate object, or null if the input array is null or empty
     */
    public static LocalDate parseLocalDate(char[] str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseMillis(byte[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseMillis(byte[] bytes, int off, int len, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseMillis(byte[] chars, int off, int len, Charset charset, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseMillis(char[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseMillis(char[] chars, int off, int len, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-m-d
     * yyyyMMdd
     * d-MMM-yy
     */
    public static LocalDate parseLocalDate8(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-m-d
     * yyyyMMdd
     * d-MMM-yy
     */
    public static LocalDate parseLocalDate8(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-MM-d
     * yyyy-M-dd
     * dd-MMM-yy
     */
    public static LocalDate parseLocalDate9(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-MM-d
     * yyyy-M-dd
     * dd-MMM-yy
     */
    public static LocalDate parseLocalDate9(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-MM-dd
     * yyyy/MM/dd
     * MM/dd/yyyy
     * dd.MM.yyyy
     * yyyy年M月dd日
     * yyyy年MM月d日
     * yyyy MMM d
     */
    public static LocalDate parseLocalDate10(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-MM-dd
     * yyyy/MM/dd
     * MM/dd/yyyy
     * dd.MM.yyyy
     * yyyy年M月dd日
     * yyyy年MM月d日
     * yyyy MMM d
     */
    public static LocalDate parseLocalDate10(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy年MM月dd日
     * yyyy년MM월dd일
     */
    public static LocalDate parseLocalDate11(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     */
    public static LocalDate parseLocalDate11(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime12(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * parseLocalDateTime use format 'yyyyMMddHHmm'
     */
    public static LocalDateTime parseLocalDateTime12(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyyMMddHHmmss
     */
    public static LocalDateTime parseLocalDateTime14(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyyMMddHHmmss
     */
    public static LocalDateTime parseLocalDateTime14(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-MM-ddTHH:mm
     * yyyy-MM-dd HH:mm
     * yyyyMMddTHHmmssZ
     * yyyy-MM-ddTH:m:s
     * yyyy-MM-dd H:m:s
     */
    public static LocalDateTime parseLocalDateTime16(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-MM-ddTHH:mm
     * yyyy-MM-dd HH:mm
     * yyyyMMddTHHmmssZ
     * yyyy-MM-ddTH:m:s
     * yyyy-MM-dd H:m:s
     */
    public static LocalDateTime parseLocalDateTime16(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-MM-ddTHH:mmZ
     * yyyy-MM-dd HH:mmZ
     * yyyy-M-dTHH:mm:ss
     * yyyy-M-d HH:mm:ss
     */
    public static LocalDateTime parseLocalDateTime17(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-MM-ddTHH:mmZ
     * yyyy-MM-dd HH:mmZ
     * yyyy-M-dTHH:mm:ss
     * yyyy-M-d HH:mm:ss
     */
    public static LocalDateTime parseLocalDateTime17(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-M-ddTHH:mm:ss
     * yyyy-M-dd HH:mm:ss
     * yyyy-MM-dTHH:mm:ss
     * yyyy-MM-d HH:mm:ss
     * yyyy-MM-ddTH:mm:ss
     * yyyy-MM-dd H:mm:ss
     * yyyy-MM-ddTHH:m:ss
     * yyyy-MM-dd HH:m:ss
     * yyyy-MM-ddTHH:mm:s
     * yyyy-MM-dd HH:mm:s
     */
    public static LocalDateTime parseLocalDateTime18(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-M-ddTHH:mm:ss
     * yyyy-M-dd HH:mm:ss
     * yyyy-MM-dTHH:mm:ss
     * yyyy-MM-d HH:mm:ss
     * yyyy-MM-ddTH:mm:ss
     * yyyy-MM-dd H:mm:ss
     * yyyy-MM-ddTHH:m:ss
     * yyyy-MM-dd HH:m:ss
     * yyyy-MM-ddTHH:mm:s
     * yyyy-MM-dd HH:mm:s
     */
    public static LocalDateTime parseLocalDateTime18(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-MM-ddTHH:mm:ss
     * yyyy-MM-dd HH:mm:ss
     * yyyy/MM/ddTHH:mm:ss
     * yyyy/MM/dd HH:mm:ss
     */
    public static LocalDateTime parseLocalDateTime19(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime19(String str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * yyyy-MM-ddTHH:mm:ss
     * yyyy-MM-dd HH:mm:ss
     * yyyy/MM/ddTHH:mm:ss
     * yyyy/MM/dd HH:mm:ss
     */
    public static LocalDateTime parseLocalDateTime19(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime20(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime20(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime26(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime26(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime27(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime27(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime28(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime28(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime29(byte[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTime29(char[] str, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTimeX(char[] str, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime parseLocalDateTimeX(byte[] str, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ISO Date with offset, example '2011-12-03+01:00'
     */
    static ZonedDateTime parseZonedDateTime16(char[] str, int off, ZoneId defaultZonedId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ISO Date with offset, example '2011-12-03+01:00'
     */
    static ZonedDateTime parseZonedDateTime16(byte[] str, int off, ZoneId defaultZonedId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZonedDateTime parseZonedDateTime(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZonedDateTime parseZonedDateTime(String str, ZoneId defaultZoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZonedDateTime parseZonedDateTime(byte[] str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a character array to a ZonedDateTime object using default parsing rules
     * with specified offset and length.
     *
     * @param str the character array to parse
     * @param off the offset in the array to start parsing from
     * @param len the length of the subarray to parse
     * @return the parsed ZonedDateTime object, or null if the input array is null or empty
     */
    public static ZonedDateTime parseZonedDateTime(char[] str, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZonedDateTime parseZonedDateTime(byte[] str, int off, int len, ZoneId defaultZoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZonedDateTime parseZonedDateTime(char[] str, int off, int len, ZoneId defaultZoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ZonedDateTime parseZonedDateTimeCookie(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZoneId getZoneId(String zoneIdStr, ZoneId defaultZoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseMillisYMDHMS19(String str, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static long calcEpochDay(int year, int month, int dom) {
        final int DAYS_PER_CYCLE = 146097;
        final long DAYS_0000_TO_1970 = (DAYS_PER_CYCLE * 5L) - (30L * 365L + 7L);
        long total = (365 * year) + ((year + 3) / 4 - (year + 99) / 100 + (year + 399) / 400) + ((367 * month - 362) / 12) + (dom - 1);
        if (month > 2) {
            total--;
            boolean leapYear = (year & 3) == 0 && ((year % 100) != 0 || (year % 400) == 0);
            if (!leapYear) {
                total--;
            }
        }
        return total - DAYS_0000_TO_1970;
    }

    static long parseMillis19(String str, ZoneId zoneId, DateTimeFormatPattern pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long parseMillis10(String str, ZoneId zoneId, DateTimeFormatPattern pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseMillis19(String str, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseMillis19(byte[] bytes, int off, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long parseMillis19(char[] bytes, int off, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime localDateTime(char y0, char y1, char y2, char y3, char m0, char m1, char d0, char d1, char h0, char h1, char i0, char i1, char s0, char s1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime localDateTime(char y0, char y1, char y2, char y3, char m0, char m1, char d0, char d1, char h0, char h1, char i0, char i1, char s0, char s1, char S0, char S1, char S2, char S3, char S4, char S5, char S6, char S7, char S8) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long millis(LocalDateTime ldt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long millis(LocalDateTime ldt, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long millis(ZoneId zoneId, int year, int month, int dom, int hour, int minute, int second, int nanoOfSecond) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long utcSeconds(int year, int month, int dom, int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Formats a Date object to a string in the format "yyyy-MM-dd HH:mm:ss".
     * Uses the system default time zone for formatting.
     *
     * @param date the Date object to format
     * @return the formatted date string, e.g., "2023-12-25 10:30:45"
     */
    public static String formatYMDHMS19(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Formats a Date object to a string in the format "yyyy-MM-dd HH:mm:ss".
     * Uses the specified time zone for formatting.
     *
     * @param date the Date object to format
     * @param zoneId the time zone to use for formatting
     * @return the formatted date string, e.g., "2023-12-25 10:30:45"
     */
    public static String formatYMDHMS19(Date date, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Formats a Date object to a string in the format "yyyyMMdd".
     * Uses the system default time zone for formatting.
     *
     * @param date the Date object to format
     * @return the formatted date string, e.g., "20231225"
     */
    public static String formatYMD8(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Formats a timestamp in milliseconds to a string in the format "yyyyMMdd".
     * Uses the specified time zone for formatting.
     *
     * @param timeMillis the timestamp in milliseconds to format
     * @param zoneId the time zone to use for formatting
     * @return the formatted date string, e.g., "20231225"
     */
    public static String formatYMD8(long timeMillis, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatYMD10(int year, int month, int dayOfMonth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatYMD10(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatYMD10(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatYMD8(LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatYMD10(long timeMillis, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(Date date, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatYMDHMS19(ZonedDateTime zdt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(ZonedDateTime zdt, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatYMDHMS19(LocalDateTime ldt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(LocalDateTime ldt, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String formatYMDHMS19(LocalDate localDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(LocalDate localDate, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(int year, int month, int dayOfMonth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(int year, int month, int dayOfMonth, DateTimeFormatPattern pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(long timeMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(long timeMillis, DateTimeFormatPattern pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String format(int year, int month, int dayOfMonth, int hour, int minute, int second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String format(int year, int month, int dayOfMonth, int hour, int minute, int second, DateTimeFormatPattern pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String toString(long timeMillis, boolean timeZone, ZoneId zoneId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int month(byte c0, byte c1, byte c2) {
        return month((char) c0, (char) c1, (char) c2);
    }

    public static int month(char c0, char c1, char c2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int hourAfterNoon(char h0, char h1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getShanghaiZoneOffsetTotalSeconds(long seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum DateTimeFormatPattern {

        DATE_FORMAT_10_DASH("yyyy-MM-dd", 10),
        DATE_FORMAT_10_SLASH("yyyy/MM/dd", 10),
        DATE_FORMAT_10_DOT("dd.MM.yyyy", 10),
        DATE_TIME_FORMAT_19_DASH("yyyy-MM-dd HH:mm:ss", 19),
        DATE_TIME_FORMAT_19_DASH_T("yyyy-MM-dd'T'HH:mm:ss", 19),
        DATE_TIME_FORMAT_19_SLASH("yyyy/MM/dd HH:mm:ss", 19),
        DATE_TIME_FORMAT_19_DOT("dd.MM.yyyy HH:mm:ss", 19);

        public final String pattern;

        public final int length;

        DateTimeFormatPattern(String pattern, int length) {
            this.pattern = pattern;
            this.length = length;
        }
    }

    public static boolean isLocalDate(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDate(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isLocalTime(String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readNanos(final char[] chars, final int len, final int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int readNanos(final byte[] bytes, final int len, final int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZoneOffset zoneOffset(byte[] bytes, int start, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ZoneOffset zoneOffset(char[] bytes, int start, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int nanos(int value, int nanoSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final int[] POWERS = { 1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 0, 0, 0, 0, 0, 0 };

    public static long hms(byte[] bytes, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int yy(byte[] bytes, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDate localDateYMD(byte[] bytes, int off) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
