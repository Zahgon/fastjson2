package com.alibaba.fastjson2.util;

import java.util.Arrays;

public final class FDBigInteger {

    private static final int[] SMALL_5_POW = { 1, 5, 25, 125, 625, 3125, 15625, 78125, 390625, 1953125, 9765625, 48828125, 244140625, 1220703125 };

    private static final FDBigInteger[] POW_5_CACHE;

    static {
        POW_5_CACHE = new FDBigInteger[340];
        int i = 0;
        while (i < SMALL_5_POW.length) {
            FDBigInteger pow5 = new FDBigInteger(new int[] { SMALL_5_POW[i] }, 0);
            pow5.makeImmutable();
            POW_5_CACHE[i] = pow5;
            i++;
        }
        FDBigInteger prev = POW_5_CACHE[i - 1];
        while (i < 340) {
            POW_5_CACHE[i] = prev = prev.mult(5);
            prev.makeImmutable();
            i++;
        }
    }

    // value: data[0] is least significant
    private int[] data;

    // number of least significant zero padding ints
    private int offset;

    // data[nWords-1]!=0, all values above are zero
    private int nWords;

    private boolean immutable;

    private FDBigInteger(int[] data, int offset) {
        this.data = data;
        this.offset = offset;
        this.nWords = data.length;
        trimLeadingZeros();
    }

    public FDBigInteger(long lValue, byte[] digits, int kDigits, int nDigits) {
        // estimate size needed.
        int n = Math.max((nDigits + 8) / 9, 2);
        // allocate enough space
        data = new int[n];
        // starting value
        data[0] = (int) lValue;
        data[1] = (int) (lValue >>> 32);
        offset = 0;
        nWords = 2;
        int i = kDigits;
        // slurp digits 5 at a time.
        int limit = nDigits - 5;
        int v;
        while (i < limit) {
            int ilim = i + 5;
            v = (int) digits[i++] - (int) '0';
            while (i < ilim) {
                v = 10 * v + (int) digits[i++] - (int) '0';
            }
            // ... where 100000 is 10^5.
            multAddMe(100000, v);
        }
        int factor = 1;
        v = 0;
        while (i < nDigits) {
            v = 10 * v + (int) digits[i++] - (int) '0';
            factor *= 10;
        }
        if (factor != 1) {
            multAddMe(factor, v);
        }
        trimLeadingZeros();
    }

    public void makeImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void multAddMe(int iv, int addend) {
        long v = iv & 0XFFFFFFFFL;
        // unroll 0th iteration, doing addition.
        long p = v * (data[0] & 0XFFFFFFFFL) + (addend & 0XFFFFFFFFL);
        data[0] = (int) p;
        p >>>= 32;
        for (int i = 1; i < nWords; i++) {
            p += v * (data[i] & 0XFFFFFFFFL);
            data[i] = (int) p;
            p >>>= 32;
        }
        if (p != 0L) {
            // will fail noisily if illegal!
            data[nWords++] = (int) p;
        }
    }

    private void trimLeadingZeros() {
        int i = nWords;
        if (i > 0 && (data[--i] == 0)) {
            //for (; i > 0 && data[i - 1] == 0; i--) ;
            while (i > 0 && data[i - 1] == 0) {
                i--;
            }
            this.nWords = i;
            if (i == 0) {
                // all words are zero
                this.offset = 0;
            }
        }
    }

    private int size() {
        return nWords + offset;
    }

    public FDBigInteger multByPow52(int p5, int p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static FDBigInteger big5pow(int p) {
        // negative power of 5
        assert p >= 0 : p;
        if (p < 340) {
            return POW_5_CACHE[p];
        }
        return big5powRec(p);
    }

    private FDBigInteger mult(int i) {
        if (this.nWords == 0) {
            return this;
        }
        int[] r = new int[nWords + 1];
        mult(data, nWords, i, r);
        return new FDBigInteger(r, offset);
    }

    private FDBigInteger mult(FDBigInteger other) {
        if (this.nWords == 0) {
            return this;
        }
        if (this.size() == 1) {
            return other.mult(data[0]);
        }
        if (other.nWords == 0) {
            return other;
        }
        if (other.size() == 1) {
            return this.mult(other.data[0]);
        }
        int[] r = new int[nWords + other.nWords];
        mult(this.data, this.nWords, other.data, other.nWords, r);
        return new FDBigInteger(r, this.offset + other.offset);
    }

    private static void mult(int[] src, int srcLen, int value, int[] dst) {
        final long val = value & 0XFFFFFFFFL;
        long carry = 0;
        for (int i = 0; i < srcLen; i++) {
            long product = (src[i] & 0XFFFFFFFFL) * val + carry;
            dst[i] = (int) product;
            carry = product >>> 32;
        }
        dst[srcLen] = (int) carry;
    }

    private static void mult(int[] s1, int s1Len, int[] s2, int s2Len, int[] dst) {
        for (int i = 0; i < s1Len; i++) {
            long v = s1[i] & 0XFFFFFFFFL;
            long p = 0L;
            for (int j = 0; j < s2Len; j++) {
                p += (dst[i + j] & 0XFFFFFFFFL) + v * (s2[j] & 0XFFFFFFFFL);
                dst[i + j] = (int) p;
                p >>>= 32;
            }
            dst[i + s2Len] = (int) p;
        }
    }

    private static void mult(int[] src, int srcLen, int v0, int v1, int[] dst) {
        mult(src, srcLen, v0, dst);
        long v = v1 & 0XFFFFFFFFL;
        long carry = 0;
        for (int j = 0; j < srcLen; j++) {
            long product = (dst[j + 1] & 0XFFFFFFFFL) + v * (src[j] & 0XFFFFFFFFL) + carry;
            dst[j + 1] = (int) product;
            carry = product >>> 32;
        }
        dst[srcLen + 1] = (int) carry;
    }

    private static void leftShift(int[] src, int idx, int[] result, int bitcount, int anticount, int prev) {
        for (; idx > 0; idx--) {
            int v = (prev << bitcount);
            prev = src[idx - 1];
            v |= (prev >>> anticount);
            result[idx] = v;
        }
        int v = prev << bitcount;
        result[0] = v;
    }

    public FDBigInteger leftShift(int shift) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static FDBigInteger big5powRec(int p) {
        if (p < 340) {
            return POW_5_CACHE[p];
        }
        // construct the value.
        // recursively.
        int q, r;
        // in order to compute 5^p,
        // compute its square root, 5^(p/2) and square.
        // or, let q = p / 2, r = p -q, then
        // 5^p = 5^(q+r) = 5^q * 5^r
        q = p >> 1;
        r = p - q;
        FDBigInteger bigq = big5powRec(q);
        if (r < SMALL_5_POW.length) {
            return bigq.mult(SMALL_5_POW[r]);
        } else {
            return bigq.mult(big5powRec(r));
        }
    }

    public static FDBigInteger valueOfMulPow52(long value, int p5, int p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int cmp(FDBigInteger other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int checkZeroTail(int[] a, int from) {
        while (from > 0) {
            if (a[--from] != 0) {
                return 1;
            }
        }
        return 0;
    }

    public FDBigInteger leftInplaceSub(FDBigInteger subtrahend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FDBigInteger rightInplaceSub(FDBigInteger subtrahend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int cmpPow52(int p5, int p2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
