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
 * A Java field or method type. This class can be used to make it easier to manipulate type and
 * method descriptors.
 *
 * @author Eric Bruneton
 * @author Chris Nokleberg
 */
public final class Type {

    static final int VOID = 0;

    static final int BOOLEAN = 1;

    static final int CHAR = 2;

    static final int BYTE = 3;

    static final int SHORT = 4;

    static final int INT = 5;

    static final int FLOAT = 6;

    static final int LONG = 7;

    static final int DOUBLE = 8;

    static final int ARRAY = 9;

    static final int OBJECT = 10;

    static final int METHOD = 11;

    static final int INTERNAL = 12;

    static final Type VOID_TYPE = new Type(VOID, "VZCBSIFJD", VOID, VOID + 1);

    static final Type BOOLEAN_TYPE = new Type(BOOLEAN, "VZCBSIFJD", BOOLEAN, BOOLEAN + 1);

    static final Type CHAR_TYPE = new Type(CHAR, "VZCBSIFJD", CHAR, CHAR + 1);

    static final Type BYTE_TYPE = new Type(BYTE, "VZCBSIFJD", BYTE, BYTE + 1);

    static final Type SHORT_TYPE = new Type(SHORT, "VZCBSIFJD", SHORT, SHORT + 1);

    static final Type INT_TYPE = new Type(INT, "VZCBSIFJD", INT, INT + 1);

    static final Type FLOAT_TYPE = new Type(FLOAT, "VZCBSIFJD", FLOAT, FLOAT + 1);

    static final Type LONG_TYPE = new Type(LONG, "VZCBSIFJD", LONG, LONG + 1);

    static final Type DOUBLE_TYPE = new Type(DOUBLE, "VZCBSIFJD", DOUBLE, DOUBLE + 1);

    static final Type TYPE_CLASS = new Type(10, "Ljava/lang/Class;", 1, 16);

    static final Type TYPE_TYPE = new Type(10, "Ljava/lang/reflect/Type;", 1, 23);

    static final Type TYPE_OBJECT = new Type(10, "Ljava/lang/Object;", 1, 17);

    static final Type TYPE_STRING = new Type(10, "Ljava/lang/String;", 1, 17);

    static final Type TYPE_LIST = new Type(10, "Ljava/util/List;", 1, 15);

    static final Type TYPE_JSON_READER = new Type(10, "Lcom/alibaba/fastjson2/JSONReader;", 1, 33);

    static final Type TYPE_JSON_WRITER = new Type(10, "Lcom/alibaba/fastjson2/JSONWriter;", 1, 33);

    static final Type TYPE_SUPPLIER = new Type(10, "Ljava/util/function/Supplier;", 1, 28);

    static final Type[] TYPES_0 = new Type[] { TYPE_CLASS, TYPE_STRING, TYPE_STRING, LONG_TYPE, TYPE_LIST };

    static final Type[] TYPES_1 = new Type[] { TYPE_JSON_WRITER, TYPE_OBJECT, TYPE_OBJECT, TYPE_TYPE, LONG_TYPE };

    static final Type[] TYPES_2 = new Type[] { TYPE_CLASS, TYPE_SUPPLIER, TYPE_JSON_READER };

    static final Type[] TYPES_3 = new Type[] { LONG_TYPE };

    static final Type[] TYPES_4 = new Type[] { TYPE_JSON_READER, TYPE_TYPE, TYPE_OBJECT, LONG_TYPE };

    final int sort;

    final String valueBuffer;

    final int valueBegin;

    final int valueEnd;

    private Type(final int sort, final String valueBuffer, final int valueBegin, final int valueEnd) {
        this.sort = sort;
        this.valueBuffer = valueBuffer;
        this.valueBegin = valueBegin;
        this.valueEnd = valueEnd;
    }

    // -----------------------------------------------------------------------------------------------
    // Methods to get Type(s) from a descriptor, a reflected Method or Constructor, other types, etc.
    // -----------------------------------------------------------------------------------------------
    //
    //    /**
    //     * Returns the {@link Type} corresponding to the given type descriptor.
    //     *
    //     * @param typeDescriptor a field or method type descriptor.
    //     * @return the {@link Type} corresponding to the given type descriptor.
    //     */
    //    public static Type getType(final String typeDescriptor) {
    //        return getTypeInternal(typeDescriptor, 0, typeDescriptor.length());
    //    }
    /**
     * Returns the {@link Type} values corresponding to the argument types of the given method
     * descriptor.
     *
     * @param methodDescriptor a method descriptor.
     * @return the {@link Type} values corresponding to the argument types of the given method
     * descriptor.
     */
    static Type[] getArgumentTypes(final String methodDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    //    /**
    //     * Returns the start index of the return type of the given method descriptor.
    //     *
    //     * @param descriptor a method descriptor.
    //     * @return the start index of the return type of the given method descriptor.
    //     */
    //    static int getReturnTypeOffset(final String descriptor) {
    //        // Skip the first character, which is always a '('.
    //        int currentOffset = 1;
    //        // Skip the argument types, one at a each loop iteration.
    //        while (descriptor.charAt(currentOffset) != ')') {
    //            while (descriptor.charAt(currentOffset) == '[') {
    //                currentOffset++;
    //            }
    //            if (descriptor.charAt(currentOffset++) == 'L') {
    //                // Skip the argument descriptor content.
    //                int semiColumnOffset = descriptor.indexOf(';', currentOffset);
    //                currentOffset = Math.max(currentOffset, semiColumnOffset + 1);
    //            }
    //        }
    //        return currentOffset + 1;
    //    }
    /**
     * Returns the {@link Type} corresponding to the given field or method descriptor.
     *
     * @param descriptorBuffer a buffer containing the field or method descriptor.
     * @param descriptorBegin  the beginning index, inclusive, of the field or method descriptor in
     *                         descriptorBuffer.
     * @param descriptorEnd    the end index, exclusive, of the field or method descriptor in
     *                         descriptorBuffer.
     * @return the {@link Type} corresponding to the given type descriptor.
     */
    static Type getTypeInternal(final String descriptorBuffer, final int descriptorBegin, final int descriptorEnd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------------------
    // Methods to get class names, internal names or descriptors.
    // -----------------------------------------------------------------------------------------------
    //
    //    /**
    //     * Returns the internal name of the class corresponding to this object or array type. The internal
    //     * name of a class is its fully qualified name (as returned by Class.getName(), where '.' are
    //     * replaced by '/'). This method should only be used for an object or array type.
    //     *
    //     * @return the internal name of the class corresponding to this object type.
    //     */
    //    public String getInternalName() {
    //        return valueBuffer.substring(valueBegin, valueEnd);
    //    }
    /**
     * Returns the descriptor corresponding to this type.
     *
     * @return the descriptor corresponding to this type.
     */
    public String getDescriptor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------------------
    // Methods to get the sort, dimension, size, and opcodes corresponding to a Type or descriptor.
    // -----------------------------------------------------------------------------------------------
    //
    //    public int getSort() {
    //        return sort == INTERNAL ? OBJECT : sort;
    //    }
    /**
     * Computes the size of the arguments and of the return value of a method.
     *
     * @param methodDescriptor a method descriptor.
     * @return the size of the arguments of the method (plus one for the implicit this argument),
     * argumentsSize, and the size of its return value, returnSize, packed into a single int i =
     * {@code (argumentsSize &lt;&lt; 2) | returnSize} (argumentsSize is therefore equal to {@code
     * i &gt;&gt; 2}, and returnSize to {@code i &amp; 0x03}).
     */
    public static int getArgumentsAndReturnSizes(final String methodDescriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    //    public Type getElementType() {
    //        return getTypeInternal(valueBuffer, valueBegin + getDimensions(), valueEnd);
    //    }
    public int getDimensions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
