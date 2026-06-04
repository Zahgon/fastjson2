package com.alibaba.fastjson2.util;

import java.lang.invoke.*;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import static com.alibaba.fastjson2.util.IOUtils.*;
import static com.alibaba.fastjson2.util.JDKUtils.ANDROID;

/**
 * Author: wangy
 */
public final class NumberUtils {

    @FunctionalInterface
    interface LongBiFunction {

        long multiplyHigh(long x, long y);
    }

    static long multiplyHigh(long x, long y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final LongBiFunction MULTIPLY_HIGH;

    static {
        LongBiFunction function = null;
        if (JDKUtils.JVM_VERSION > 8 && !ANDROID) {
            try {
                MethodHandles.Lookup lookup = JDKUtils.trustedLookup(NumberUtils.class);
                MethodType methodType = MethodType.methodType(long.class, long.class, long.class);
                MethodHandle methodHandle = lookup.findStatic(Math.class, "multiplyHigh", methodType);
                CallSite callSite = LambdaMetafactory.metafactory(lookup, "multiplyHigh", MethodType.methodType(LongBiFunction.class), methodType, methodHandle, methodType);
                function = (LongBiFunction) callSite.getTarget().invokeExact();
            } catch (Throwable ignored) {
                // ignored
            }
        }
        if (function == null) {
            function = NumberUtils::multiplyHigh;
        }
        MULTIPLY_HIGH = function;
    }

    private NumberUtils() {
    }

    static final long INFI;

    static final long NITY;

    static final long INFINITY;

    static {
        String str = "Infinity";
        INFINITY = IOUtils.getLongUnaligned(str.getBytes(StandardCharsets.ISO_8859_1), 0);
        char[] chars = str.toCharArray();
        INFI = IOUtils.getLongUnaligned(chars, 0);
        NITY = IOUtils.getLongUnaligned(chars, 4);
    }

    static final double[] POSITIVE_DECIMAL_POWER = new double[325];

    static final double[] NEGATIVE_DECIMAL_POWER = new double[325];

    static final long[] POW10_LONG_VALUES = new long[] { 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L, 9223372036854775807L };

    static final long[] POW5_LONG_VALUES = new long[27];

    static final BigInteger[] POW5_BI_VALUES = new BigInteger[343];

    static {
        // e0 ~ e360(e306)
        for (int i = 0, len = POSITIVE_DECIMAL_POWER.length; i < len; ++i) {
            POSITIVE_DECIMAL_POWER[i] = Double.valueOf("1.0E" + i);
            NEGATIVE_DECIMAL_POWER[i] = Double.valueOf("1.0E-" + i);
        }
        // 4.9e-324
        NEGATIVE_DECIMAL_POWER[NEGATIVE_DECIMAL_POWER.length - 1] = Double.MIN_VALUE;
        long val = 1;
        for (int i = 0; i < POW5_LONG_VALUES.length; ++i) {
            POW5_LONG_VALUES[i] = val;
            val *= 5;
        }
        BigInteger five = BigInteger.valueOf(5);
        POW5_BI_VALUES[0] = BigInteger.ONE;
        for (int i = 1; i < POW5_BI_VALUES.length; ++i) {
            BigInteger pow5Value = five.pow(i);
            POW5_BI_VALUES[i] = pow5Value;
        }
    }

    static final int MOD_DOUBLE_EXP = (1 << 11) - 1;

    static final long MOD_DOUBLE_MANTISSA = (1L << 52) - 1;

    /**
     * multiplyOutput
     *
     * @param x > 0
     * @param y > 0
     * @param shift > 0
     * @return
     */
    static long multiplyHighAndShift(long x, long y, int shift) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unsigned algorithm:  (H * 2^64 * 2^n + L * 2^n + H1 * 2^64 + L1) / 2^(n+s) = (H * 2^64 + L + (H1 * 2^64 + L1) / 2^n) / 2^s
     * <p>
     * use BigInteger:  BigInteger.valueOf(pd.y).shiftLeft(n).add(BigInteger.valueOf(f & MASK_32_BITS)).multiply(BigInteger.valueOf(x)).shiftRight(s + n).longValue()
     *
     * @param x 63bits
     * @param y 63bits
     * @param y32 unsigned int32 f(32bits)
     * @param s s > 0
     * @return
     */
    static long multiplyHighAndShift(long x, long y, long y32, int s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Conversion of ieee floating point numbers to Scientific notation
     *
     * <p> Using the difference estimation method </p>
     * <p> The output may not be the shortest, but the general result is correct </p>
     *
     * @param doubleValue &gt; 0
     */
    public static Scientific doubleToScientific(double doubleValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final char[][] POSITIVE_DECIMAL_POWER_CHARS = new char[325][];

    static final char[][] NEGATIVE_DECIMAL_POWER_CHARS = new char[325][];

    static {
        for (int i = 0, len = POSITIVE_DECIMAL_POWER_CHARS.length; i < len; ++i) {
            String positive = "1.0E" + i;
            String negative = "1.0E-" + i;
            POSITIVE_DECIMAL_POWER_CHARS[i] = positive.toCharArray();
            NEGATIVE_DECIMAL_POWER_CHARS[i] = negative.toCharArray();
        }
        NEGATIVE_DECIMAL_POWER_CHARS[NEGATIVE_DECIMAL_POWER_CHARS.length - 1] = "4.9E-324".toCharArray();
    }

    public static int writeDouble(byte[] buf, int off, double doubleValue, boolean json, boolean writeSpecialAsString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int writeDouble(char[] buf, int off, double doubleValue, boolean json, boolean writeSpecialAsString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int writeFloat(byte[] buf, int off, float floatValue, boolean json, boolean writeSpecialAsString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int writeFloat(char[] buf, int off, float floatValue, boolean json, boolean writeSpecialAsString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int writeSpecial(byte[] buf, int off, float floatValue, boolean json, boolean writeSpecialAsString) {
        if (json && !writeSpecialAsString) {
            IOUtils.putIntUnaligned(buf, off, NULL_32);
            return off + 4;
        }
        if (writeSpecialAsString) {
            buf[off++] = '"';
        }
        if (Float.isNaN(floatValue)) {
            buf[off] = 'N';
            buf[off + 1] = 'a';
            buf[off + 2] = 'N';
            off += 3;
        } else {
            if (floatValue < 0) {
                buf[off++] = '-';
            }
            IOUtils.putLongUnaligned(buf, off, INFINITY);
            off += 8;
        }
        if (writeSpecialAsString) {
            buf[off++] = '"';
        }
        return off;
    }

    private static int writeSpecial(char[] buf, int off, float floatValue, boolean json, boolean writeSpecialAsString) {
        if (json && !writeSpecialAsString) {
            IOUtils.putLongUnaligned(buf, off, NULL_64);
            return off + 4;
        }
        if (writeSpecialAsString) {
            buf[off++] = '"';
        }
        if (Float.isNaN(floatValue)) {
            buf[off] = 'N';
            buf[off + 1] = 'a';
            buf[off + 2] = 'N';
            off += 3;
        } else {
            if (floatValue < 0) {
                buf[off++] = '-';
            }
            IOUtils.putLongUnaligned(buf, off, INFI);
            IOUtils.putLongUnaligned(buf, off + 4, NITY);
            off += 8;
        }
        if (writeSpecialAsString) {
            buf[off++] = '"';
        }
        return off;
    }

    static final int MOD_FLOAT_EXP = (1 << 8) - 1;

    static final int MOD_FLOAT_MANTISSA = (1 << 23) - 1;

    public static Scientific floatToScientific(float floatValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final int[] TWO_DIGITS_32_BITS = new int[100];

    static final short[] TWO_DIGITS_16_BITS = new short[100];

    static {
        for (long d1 = 0; d1 < 10; ++d1) {
            for (long d2 = 0; d2 < 10; ++d2) {
                long intVal64;
                int intVal32;
                if (JDKUtils.BIG_ENDIAN) {
                    intVal64 = (d1 + 48) << 16 | (d2 + 48);
                    intVal32 = ((int) d1 + 48) << 8 | ((int) d2 + 48);
                } else {
                    intVal64 = (d2 + 48) << 16 | (d1 + 48);
                    intVal32 = ((int) d2 + 48) << 8 | ((int) d1 + 48);
                }
                int k = (int) (d1 * 10 + d2);
                TWO_DIGITS_32_BITS[k] = (int) intVal64;
                TWO_DIGITS_16_BITS[k] = (short) intVal32;
            }
        }
    }

    private static int writeDecimal(long value, int digitCnt, int e10, byte[] buf, int off) {
        if ((value & 1) == 0 && value % 5 == 0) {
            while (value % 100 == 0) {
                digitCnt -= 2;
                value /= 100;
                if (digitCnt == 1) {
                    break;
                }
            }
            if ((value & 1) == 0 && value % 5 == 0) {
                if (value > 0) {
                    --digitCnt;
                    value /= 10;
                }
            }
        }
        // Whether to use Scientific notation
        // !((e10 >= -3) && (e10 < 7));
        boolean useScientific = e10 < -3 || e10 >= 7;
        if (useScientific) {
            if (digitCnt == 1) {
                buf[off] = (byte) (value + 48);
                IOUtils.putShortUnaligned(buf, off + 1, DOT_ZERO_16);
                // .0
                off += 3;
            } else {
                int pos = digitCnt - 2;
                // get the first digit
                long tl = POW10_LONG_VALUES[pos];
                int fd = (int) (value / tl);
                buf[off] = (byte) (fd + 48);
                buf[off + 1] = '.';
                off += 2;
                long pointAfter = value - fd * tl;
                // fill zeros
                while (--pos > -1 && pointAfter < POW10_LONG_VALUES[pos]) {
                    buf[off++] = '0';
                }
                off = IOUtils.writeInt64(buf, off, pointAfter);
            }
            buf[off++] = 'E';
            if (e10 < 0) {
                buf[off++] = '-';
                e10 = -e10;
            }
            if (e10 > 99) {
                //e10 / 100;
                int n = (int) (e10 * 1374389535L >> 37);
                buf[off] = (byte) (n + 48);
                e10 = e10 - n * 100;
                IOUtils.putShortUnaligned(buf, off + 1, TWO_DIGITS_16_BITS[e10]);
                off += 3;
            } else {
                if (e10 > 9) {
                    IOUtils.putShortUnaligned(buf, off, TWO_DIGITS_16_BITS[e10]);
                    off += 2;
                } else {
                    buf[off++] = (byte) (e10 + 48);
                }
            }
        } else {
            // for non-scientific notation such as 12345, write a decimal point when size = decimalExp.
            if (e10 < 0) {
                // -1/-2/-3
                // 0.
                IOUtils.putShortUnaligned(buf, off, ZERO_DOT_16);
                off += 2;
                if (e10 == -2) {
                    buf[off++] = '0';
                } else if (e10 == -3) {
                    // 00
                    IOUtils.putShortUnaligned(buf, off, ZERO_ZERO_16);
                    off += 2;
                }
                off = writeInt64(buf, off, value);
            } else {
                // 0 - 6
                int decimalPointPos = (digitCnt - 1) - e10;
                if (decimalPointPos > 0) {
                    int pos = decimalPointPos - 1;
                    long tl = POW10_LONG_VALUES[pos];
                    int pointBefore = (int) (value / tl);
                    off = writeInt32(buf, off, pointBefore);
                    buf[off++] = '.';
                    long pointAfter = value - pointBefore * tl;
                    // fill zeros
                    while (--pos > -1 && pointAfter < POW10_LONG_VALUES[pos]) {
                        buf[off++] = '0';
                    }
                    off = writeInt64(buf, off, pointAfter);
                } else {
                    off = writeInt64(buf, off, value);
                    int zeroCnt = -decimalPointPos;
                    if (zeroCnt > 0) {
                        for (int i = 0; i < zeroCnt; ++i) {
                            buf[off++] = '0';
                        }
                    }
                    // .0
                    IOUtils.putShortUnaligned(buf, off, DOT_ZERO_16);
                    off += 2;
                }
            }
        }
        return off;
    }

    private static int writeDecimal(long value, int digitCnt, int e10, char[] buf, int off) {
        if ((value & 1) == 0 && value % 5 == 0) {
            while (value % 100 == 0) {
                digitCnt -= 2;
                value /= 100;
                if (digitCnt == 1) {
                    break;
                }
            }
            if ((value & 1) == 0 && value % 5 == 0) {
                if (value > 0) {
                    --digitCnt;
                    value /= 10;
                }
            }
        }
        // whether to use scientific notation
        // !((e10 >= -3) && (e10 < 7));
        boolean useScientific = e10 < -3 || e10 >= 7;
        if (useScientific) {
            if (digitCnt == 1) {
                buf[off] = (char) (value + 48);
                IOUtils.putIntUnaligned(buf, off + 1, DOT_ZERO_32);
                off += 3;
            } else {
                int pos = digitCnt - 2;
                // get the first digit
                long tl = POW10_LONG_VALUES[pos];
                int fd = (int) (value / tl);
                buf[off] = (char) (fd + 48);
                buf[off + 1] = '.';
                off += 2;
                long pointAfter = value - fd * tl;
                // fill zeros
                while (--pos > -1 && pointAfter < POW10_LONG_VALUES[pos]) {
                    buf[off++] = '0';
                }
                off = IOUtils.writeInt64(buf, off, pointAfter);
            }
            buf[off++] = 'E';
            if (e10 < 0) {
                buf[off++] = '-';
                e10 = -e10;
            }
            if (e10 > 99) {
                //
                int n = (int) (e10 * 1374389535L >> 37);
                buf[off] = (char) (n + 48);
                e10 = e10 - n * 100;
                IOUtils.putIntUnaligned(buf, off + 1, TWO_DIGITS_32_BITS[e10]);
                off += 3;
            } else {
                if (e10 > 9) {
                    IOUtils.putIntUnaligned(buf, off, TWO_DIGITS_32_BITS[e10]);
                    off += 2;
                } else {
                    buf[off++] = (char) (e10 + 48);
                }
            }
        } else {
            // for non-scientific notation such as 12345, write a decimal point when size = decimalExp.
            if (e10 < 0) {
                // -1/-2/-3
                // 0.
                IOUtils.putIntUnaligned(buf, off, ZERO_DOT_32);
                off += 2;
                if (e10 == -2) {
                    buf[off++] = '0';
                } else if (e10 == -3) {
                    // 00
                    IOUtils.putIntUnaligned(buf, off, ZERO_ZERO_32);
                    off += 2;
                }
                off = writeInt64(buf, off, value);
            } else {
                // 0 - 6
                int decimalPointPos = (digitCnt - 1) - e10;
                if (decimalPointPos > 0) {
                    int pos = decimalPointPos - 1;
                    long tl = POW10_LONG_VALUES[pos];
                    int pointBefore = (int) (value / tl);
                    off = writeInt64(buf, off, pointBefore);
                    buf[off++] = '.';
                    long pointAfter = value - pointBefore * tl;
                    // fill zeros
                    while (--pos > -1 && pointAfter < POW10_LONG_VALUES[pos]) {
                        buf[off++] = '0';
                    }
                    off = writeInt64(buf, off, pointAfter);
                } else {
                    off = writeInt64(buf, off, value);
                    int zeroCnt = -decimalPointPos;
                    if (zeroCnt > 0) {
                        for (int i = 0; i < zeroCnt; ++i) {
                            buf[off++] = '0';
                        }
                    }
                    // .0
                    IOUtils.putIntUnaligned(buf, off, DOT_ZERO_32);
                    off += 2;
                }
            }
        }
        return off;
    }
}
