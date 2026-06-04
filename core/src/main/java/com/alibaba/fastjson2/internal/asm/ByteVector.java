// ASM: a very small and fast Java bytecode manipulation framework
// Copyright (c) 2000-2011 INRIA, France Telecom
// All rights reserved.
//
// Redistribution and use in source and binary forms, with or without
// modification, are permitted provided that the following conditions
// are met:
// 1. Redistributions of source code must retain the above copyright
//    notice, this list of conditions and the following disclaimer.
// 2. Redistributions in binary form must reproduce the above copyright
//    notice, this list of conditions and the following disclaimer in the
//    documentation and/or other materials provided with the distribution.
// 3. Neither the name of the copyright holders nor the names of its
//    contributors may be used to endorse or promote products derived from
//    this software without specific prior written permission.
//
// THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
// AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
// IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
// ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE
// LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
// CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
// SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
// INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
// CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
// ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF
// THE POSSIBILITY OF SUCH DAMAGE.
package com.alibaba.fastjson2.internal.asm;

/**
 * A dynamically extensible vector of bytes. This class is roughly equivalent to a DataOutputStream
 * on top of a ByteArrayOutputStream, but is more efficient.
 *
 * @author Eric Bruneton
 */
public class ByteVector {

    /**
     * The content of this vector. Only the first {@link #length} bytes contain real data.
     */
    byte[] data;

    /**
     * The actual number of bytes in this vector.
     */
    int length;

    /**
     * Constructs a new {@link ByteVector} with the given initial capacity.
     *
     * @param initialCapacity the initial capacity of the byte vector to be constructed.
     */
    public ByteVector(final int initialCapacity) {
        data = new byte[initialCapacity];
    }

    /**
     * Puts a byte into this byte vector. The byte vector is automatically enlarged if necessary.
     *
     * @param byteValue a byte.
     * @return this byte vector.
     */
    public ByteVector putByte(final int byteValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts two bytes into this byte vector. The byte vector is automatically enlarged if necessary.
     *
     * @param byteValue1 a byte.
     * @param byteValue2 another byte.
     */
    final void put11(final int byteValue1, final int byteValue2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts a short into this byte vector. The byte vector is automatically enlarged if necessary.
     *
     * @param shortValue a short.
     * @return this byte vector.
     */
    public ByteVector putShort(final int shortValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts a byte and a short into this byte vector. The byte vector is automatically enlarged if
     * necessary.
     *
     * @param byteValue  a byte.
     * @param shortValue a short.
     * @return this byte vector.
     */
    final ByteVector put12(final int byteValue, final int shortValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts an int into this byte vector. The byte vector is automatically enlarged if necessary.
     *
     * @param intValue an int.
     * @return this byte vector.
     */
    public ByteVector putInt(final int intValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts one byte and two shorts into this byte vector. The byte vector is automatically enlarged
     * if necessary.
     *
     * @param byteValue a byte.
     * @param shortValue1 a short.
     * @param shortValue2 another short.
     */
    final void put122(final int byteValue, final int shortValue1, final int shortValue2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts a long into this byte vector. The byte vector is automatically enlarged if necessary.
     *
     * @param longValue a long.
     */
    public void putLong(final long longValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts an UTF8 string into this byte vector. The byte vector is automatically enlarged if
     * necessary.
     *
     * @param stringValue a String whose UTF8 encoded length must be less than 65536.
     */
    // DontCheck(AbbreviationAsWordInName): can't be renamed (for backward binary compatibility).
    public void putUTF8(final String stringValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts an UTF8 string into this byte vector. The byte vector is automatically enlarged if
     * necessary. The string length is encoded in two bytes before the encoded characters, if there is
     * space for that (i.e. if this.length - offset - 2 &gt;= 0).
     *
     * @param stringValue the String to encode.
     * @param offset the index of the first character to encode. The previous characters are supposed
     * to have already been encoded, using only one byte per character.
     */
    final void encodeUtf8(final String stringValue, final int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts an array of bytes into this byte vector. The byte vector is automatically enlarged if
     * necessary.
     *
     * @param byteArrayValue an array of bytes. May be {@literal null} to put {@code byteLength} null
     * bytes into this byte vector.
     * @param byteOffset index of the first byte of byteArrayValue that must be copied.
     * @param byteLength number of bytes of byteArrayValue that must be copied.
     */
    public void putByteArray(final byte[] byteArrayValue, final int byteOffset, final int byteLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enlarges this byte vector so that it can receive 'size' more bytes.
     *
     * @param size number of additional bytes that this byte vector should be able to receive.
     */
    private void enlarge(final int size) {
        int doubleCapacity = 2 * data.length;
        int minimalCapacity = length + size;
        byte[] newData = new byte[Math.max(doubleCapacity, minimalCapacity)];
        System.arraycopy(data, 0, newData, 0, length);
        data = newData;
    }
}
