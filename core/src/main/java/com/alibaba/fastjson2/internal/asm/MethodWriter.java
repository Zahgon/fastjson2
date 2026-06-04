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

import com.alibaba.fastjson2.JSONException;

/**
 * @author Eric Bruneton
 * @author Eugene Kuleshov
 */
public final class MethodWriter {

    MethodWriter mv;

    /**
     * Where the constants used in this MethodWriter must be stored.
     */
    private final SymbolTable symbolTable;

    private final int accessFlags;

    /**
     * The name_index field of the method_info JVMS structure.
     */
    private final int nameIndex;

    /**
     * The name of this method.
     */
    private final String name;

    /**
     * The descriptor_index field of the method_info JVMS structure.
     */
    private final int descriptorIndex;

    /**
     * The descriptor of this method.
     */
    private final String descriptor;

    // Code attribute fields and sub attributes:
    /**
     * The max_stack field of the Code attribute.
     */
    private int maxStack;

    /**
     * The max_locals field of the Code attribute.
     */
    private int maxLocals;

    /**
     * The 'code' field of the Code attribute.
     */
    private final ByteVector code;

    /**
     * The number_of_entries field of the StackMapTable code attribute.
     */
    int stackMapTableNumberOfEntries;

    /**
     * The 'entries' array of the StackMapTable code attribute.
     */
    private ByteVector stackMapTableEntries;

    /**
     * The first basic block of the method. The next ones (in bytecode offset order) can be accessed
     * with the {@link Label#nextBasicBlock} field.
     */
    private final Label firstBasicBlock;

    /**
     * The last basic block of the method (in bytecode offset order). This field is updated each time
     * a basic block is encountered, and is used to append it at the end of the basic block list.
     */
    private Label lastBasicBlock;

    private Label currentBasicBlock;

    /**
     * The last frame that was written in {@link #stackMapTableEntries}. This field has the same
     * format as {@link #currentFrame}.
     */
    private int[] previousFrame;

    private int[] currentFrame;

    boolean hasAsmInstructions;

    /**
     * The start offset of the last visited instruction. Used to set the offset field of type
     * annotations of type 'offset_target' (see <a
     * href="https://docs.oracle.com/javase/specs/jvms/se9/html/jvms-4.html#jvms-4.7.20.1">JVMS
     * 4.7.20.1</a>).
     */
    private int lastBytecodeOffset;

    // -----------------------------------------------------------------------------------------------
    // Constructor and accessors
    // -----------------------------------------------------------------------------------------------
    /**
     * Constructs a new {@link MethodWriter}.
     *
     * @param symbolTable where the constants used in this AnnotationWriter must be stored.
     * @param access      the method's access flags (see {@link Opcodes}).
     * @param name        the method's name.
     * @param descriptor  the method's descriptor (see {@link Type}).
     */
    MethodWriter(SymbolTable symbolTable, int access, String name, String descriptor, int codeInitCapacity) {
        this.symbolTable = symbolTable;
        this.accessFlags = "<init>".equals(name) ? access | Constants.ACC_CONSTRUCTOR : access;
        this.nameIndex = symbolTable.addConstantUtf8(name);
        this.name = name;
        this.descriptorIndex = symbolTable.addConstantUtf8(descriptor);
        this.descriptor = descriptor;
        this.code = new ByteVector(codeInitCapacity);
        // Update maxLocals and currentLocals.
        int argumentsSize = Type.getArgumentsAndReturnSizes(descriptor) >> 2;
        if ((access & Opcodes.ACC_STATIC) != 0) {
            --argumentsSize;
        }
        maxLocals = argumentsSize;
        // Create and visit the label for the first basic block.
        firstBasicBlock = new Label();
        visitLabel(firstBasicBlock);
    }

    // -----------------------------------------------------------------------------------------------
    // Implementation of the MethodVisitor abstract class
    // -----------------------------------------------------------------------------------------------
    public void return_() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ireturn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void areturn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void iconst_0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void iconst_1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void iconst_2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void iconst_3() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void iconst_4() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void iconst_5() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void iconst_n(int n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void iconst_m1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void lconst_0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void lcmp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void land() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void iadd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void isub() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void imul() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bastore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void castore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void aconst_null() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ixor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ineg() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void lor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void swap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void arraylength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void l2i() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void i2l() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void i2f() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void i2d() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void cmpWithZero(Class<?> fieldClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void lxor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void lushr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void aaload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void aastore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitInsn(final int opcode) {
        lastBytecodeOffset = code.length;
        // Add the instruction to the bytecode of the method.
        code.putByte(opcode);
        // If needed, update the maximum stack size and number of locals, and stack map frames.
        if (currentBasicBlock != null) {
            currentBasicBlock.frame.execute(opcode, 0, null, null);
            if ((opcode >= Opcodes.IRETURN && opcode <= Opcodes.RETURN) || opcode == Opcodes.ATHROW) {
                endCurrentBasicBlockWithNoSuccessor();
            }
        }
    }

    public void sipush(final int operand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void bipush(final int operand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitIntInsn(final int opcode, final int operand) {
        lastBytecodeOffset = code.length;
        // Add the instruction to the bytecode of the method.
        if (opcode == Opcodes.SIPUSH) {
            code.put12(opcode, operand);
        } else {
            // BIPUSH or NEWARRAY
            code.put11(opcode, operand);
        }
        // If needed, update the maximum stack size and number of locals, and stack map frames.
        if (currentBasicBlock != null) {
            currentBasicBlock.frame.execute(opcode, operand, null, null);
        }
    }

    public void loadLocal(Class<?> cls, int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void storeLocal(Class<?> cls, int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void aload(final int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void astore(final int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void iload(final int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void istore(final int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void lload(final int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void lstore(final int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void fstore(final int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dstore(final int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dup(Class<?> fieldClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void dup2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitVarInsn(final int opcode, final int var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void checkcast(final String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void new_(final String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void anewArray(final String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void instanceOf(final String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitTypeInsn(final int opcode, final String type) {
        lastBytecodeOffset = code.length;
        // Add the instruction to the bytecode of the method.
        Symbol typeSymbol = symbolTable.addConstantUtf8Reference(/*CONSTANT_CLASS_TAG*/
        7, type);
        code.put12(opcode, typeSymbol.index);
        // If needed, update the maximum stack size and number of locals, and stack map frames.
        if (currentBasicBlock != null) {
            currentBasicBlock.frame.execute(opcode, lastBytecodeOffset, typeSymbol, symbolTable);
        }
    }

    public void getfield(final String owner, final String name, final String descriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putfield(final String owner, final String name, final String descriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void getstatic(final String owner, final String name, final String descriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitFieldInsn(final int opcode, final String owner, final String name, final String descriptor) {
        lastBytecodeOffset = code.length;
        // Add the instruction to the bytecode of the method.
        Symbol fieldrefSymbol = symbolTable.addConstantMemberReference(/*CONSTANT_FIELDREF_TAG*/
        9, owner, name, descriptor);
        code.put12(opcode, fieldrefSymbol.index);
        // If needed, update the maximum stack size and number of locals, and stack map frames.
        if (currentBasicBlock != null) {
            currentBasicBlock.frame.execute(opcode, 0, fieldrefSymbol, symbolTable);
        }
    }

    public void invokestatic(final String owner, final String name, final String descriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void invokestatic(final String owner, final String name, final String descriptor, final boolean isInterface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void invokevirtual(final String owner, final String name, final String descriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void invokeinterface(final String owner, final String name, final String descriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void invokespecial(final String owner, final String name, final String descriptor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor, final boolean isInterface) {
        lastBytecodeOffset = code.length;
        // Add the instruction to the bytecode of the method.
        Symbol methodrefSymbol = symbolTable.addConstantMemberReference(isInterface ? /*CONSTANT_INTERFACE_METHODREF_TAG*/
        11 : /*CONSTANT_METHODREF_TAG*/
        10, owner, name, descriptor);
        if (opcode == Opcodes.INVOKEINTERFACE) {
            code.put12(Opcodes.INVOKEINTERFACE, methodrefSymbol.index).put11(methodrefSymbol.getArgumentsAndReturnSizes() >> 2, 0);
        } else {
            code.put12(opcode, methodrefSymbol.index);
        }
        // If needed, update the maximum stack size and number of locals, and stack map frames.
        if (currentBasicBlock != null) {
            currentBasicBlock.frame.execute(opcode, 0, methodrefSymbol, symbolTable);
        }
    }

    public void ifeq(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ifne(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ifge(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ifnull(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void if_icmpeq(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void if_acmpeq(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void if_acmpne(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void goto_(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ifnonnull(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void if_icmpge(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void if_icmple(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void if_icmpne(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitJumpInsn(final int opcode, final Label label) {
        lastBytecodeOffset = code.length;
        // Add the instruction to the bytecode of the method.
        // Compute the 'base' opcode, i.e. GOTO or JSR if opcode is GOTO_W or JSR_W, otherwise opcode.
        int baseOpcode = opcode >= Constants.GOTO_W ? opcode - Constants.WIDE_JUMP_OPCODE_DELTA : opcode;
        boolean nextInsnIsJumpTarget = false;
        if ((label.flags & Label.FLAG_RESOLVED) != 0 && label.bytecodeOffset - code.length < Short.MIN_VALUE) {
            // Case of a backward jump with an offset < -32768. In this case we automatically replace GOTO
            // with GOTO_W, JSR with JSR_W and IFxxx <l> with IFNOTxxx <L> GOTO_W <l> L:..., where
            // IFNOTxxx is the "opposite" opcode of IFxxx (e.g. IFNE for IFEQ) and where <L> designates
            // the instruction just after the GOTO_W.
            if (baseOpcode == Opcodes.GOTO) {
                code.putByte(Constants.GOTO_W);
            } else if (baseOpcode == Opcodes.JSR) {
                code.putByte(Constants.JSR_W);
            } else {
                // Put the "opposite" opcode of baseOpcode. This can be done by flipping the least
                // significant bit for IFNULL and IFNONNULL, and similarly for IFEQ ... IF_ACMPEQ (with a
                // pre and post offset by 1). The jump offset is 8 bytes (3 for IFNOTxxx, 5 for GOTO_W).
                code.putByte(baseOpcode >= Opcodes.IFNULL ? baseOpcode ^ 1 : ((baseOpcode + 1) ^ 1) - 1);
                code.putShort(8);
                // Here we could put a GOTO_W in theory, but if ASM specific instructions are used in this
                // method or another one, and if the class has frames, we will need to insert a frame after
                // this GOTO_W during the additional ClassReader -> ClassWriter round trip to remove the ASM
                // specific instructions. To not miss this additional frame, we need to use an ASM_GOTO_W
                // here, which has the unfortunate effect of forcing this additional round trip (which in
                // some case would not have been really necessary, but we can't know this at this point).
                code.putByte(Constants.ASM_GOTO_W);
                hasAsmInstructions = true;
                // The instruction after the GOTO_W becomes the target of the IFNOT instruction.
                nextInsnIsJumpTarget = true;
            }
            label.put(code, code.length - 1, true);
        } else if (baseOpcode != opcode) {
            // Case of a GOTO_W or JSR_W specified by the user (normally ClassReader when used to remove
            // ASM specific instructions). In this case we keep the original instruction.
            code.putByte(opcode);
            label.put(code, code.length - 1, true);
        } else {
            // Case of a jump with an offset >= -32768, or of a jump with an unknown offset. In these
            // cases we store the offset in 2 bytes (which will be increased via a ClassReader ->
            // ClassWriter round trip if it turns out that 2 bytes are not sufficient).
            code.putByte(baseOpcode);
            label.put(code, code.length - 1, false);
        }
        // If needed, update the maximum stack size and number of locals, and stack map frames.
        if (currentBasicBlock != null) {
            Label nextBasicBlock = null;
            currentBasicBlock.frame.execute(baseOpcode, 0, null, null);
            // Record the fact that 'label' is the target of a jump instruction.
            label.getCanonicalInstance().flags |= Label.FLAG_JUMP_TARGET;
            // Add 'label' as a successor of the current basic block.
            addSuccessorToCurrentBasicBlock(label);
            if (baseOpcode != Opcodes.GOTO) {
                // The next instruction starts a new basic block (except for GOTO: by default the code
                // following a goto is unreachable - unless there is an explicit label for it - and we
                // should not compute stack frame types for its instructions).
                nextBasicBlock = new Label();
            }
            // If the next instruction starts a new basic block, call visitLabel to add the label of this
            // instruction as a successor of the current block, and to start a new basic block.
            if (nextBasicBlock != null) {
                if (nextInsnIsJumpTarget) {
                    nextBasicBlock.flags |= Label.FLAG_JUMP_TARGET;
                }
                visitLabel(nextBasicBlock);
            }
            if (baseOpcode == Opcodes.GOTO) {
                endCurrentBasicBlockWithNoSuccessor();
            }
        }
    }

    public void visitLabel(final Label label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //
    //  public void visitLdcInsn(final Object value) {
    //    lastBytecodeOffset = code.length;
    //    // Add the instruction to the bytecode of the method.
    //    Symbol constantSymbol = symbolTable.addConstant(value);
    //    int constantIndex = constantSymbol.index;
    //    char firstDescriptorChar;
    //    boolean isLongOrDouble =
    //            constantSymbol.tag == Symbol.CONSTANT_LONG_TAG
    //                    || constantSymbol.tag == Symbol.CONSTANT_DOUBLE_TAG
    //                    || (constantSymbol.tag == Symbol.CONSTANT_DYNAMIC_TAG
    //                    && ((firstDescriptorChar = constantSymbol.value.charAt(0)) == 'J'
    //                    || firstDescriptorChar == 'D'));
    //    if (isLongOrDouble) {
    //      code.put12(Constants.LDC2_W, constantIndex);
    //    } else if (constantIndex >= 256) {
    //      code.put12(Constants.LDC_W, constantIndex);
    //    } else {
    //      code.put11(Opcodes.LDC, constantIndex);
    //    }
    //    // If needed, update the maximum stack size and number of locals, and stack map frames.
    //    if (currentBasicBlock != null) {
    //      currentBasicBlock.frame.execute(Opcodes.LDC, 0, constantSymbol, symbolTable);
    //    }
    //  }
    public void visitLdcInsn(final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitLdcInsn(Class value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitLdcInsn(final Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitLdcInsn(final int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitLdcInsn(final long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitIincInsn(final int var, final int increment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visitLookupSwitchInsn(final Label dflt, final int[] keys, final Label[] labels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitSwitchInsn(final Label dflt, final Label[] labels) {
        if (currentBasicBlock != null) {
            currentBasicBlock.frame.execute(Opcodes.LOOKUPSWITCH, 0, null, null);
            // Add all the labels as successors of the current basic block.
            addSuccessorToCurrentBasicBlock(dflt);
            dflt.getCanonicalInstance().flags |= Label.FLAG_JUMP_TARGET;
            for (int i = 0; i < labels.length; i++) {
                Label label = labels[i];
                addSuccessorToCurrentBasicBlock(label);
                label.getCanonicalInstance().flags |= Label.FLAG_JUMP_TARGET;
            }
            // End the current basic block.
            endCurrentBasicBlockWithNoSuccessor();
        }
    }

    public void visitMaxs(final int maxStack, final int maxLocals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -----------------------------------------------------------------------------------------------
    // Utility methods: control flow analysis algorithm
    // -----------------------------------------------------------------------------------------------
    /**
     * Adds a successor to {@link #currentBasicBlock} in the control flow graph.
     *
     * @param successor the successor block to be added to the current basic block.
     */
    private void addSuccessorToCurrentBasicBlock(final Label successor) {
        currentBasicBlock.outgoingEdges = new Edge(successor, currentBasicBlock.outgoingEdges);
    }

    /**
     * Ends the current basic block. This method must be used in the case where the current basic
     * block does not have any successor.
     *
     * <p>WARNING: this method must be called after the currently visited instruction has been put in
     * {@link #code} (if frames are computed, this method inserts a new Label to start a new basic
     * block after the current instruction).
     */
    private void endCurrentBasicBlockWithNoSuccessor() {
        Label nextBasicBlock = new Label();
        nextBasicBlock.frame = new Frame(nextBasicBlock);
        nextBasicBlock.resolve(code.data, code.length);
        lastBasicBlock.nextBasicBlock = nextBasicBlock;
        lastBasicBlock = nextBasicBlock;
        currentBasicBlock = null;
    }

    // -----------------------------------------------------------------------------------------------
    // Utility methods: stack map frames
    // -----------------------------------------------------------------------------------------------
    /**
     * Starts the visit of a new stack map frame, stored in {@link #currentFrame}.
     *
     * @param offset   the bytecode offset of the instruction to which the frame corresponds.
     * @param numLocal the number of local variables in the frame.
     * @param numStack the number of stack elements in the frame.
     * @return the index of the next element to be written in this frame.
     */
    int visitFrameStart(final int offset, final int numLocal, final int numStack) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets an abstract type in {@link #currentFrame}.
     *
     * @param frameIndex   the index of the element to be set in {@link #currentFrame}.
     * @param abstractType an abstract type.
     */
    void visitAbstractType(final int frameIndex, final int abstractType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Ends the visit of {@link #currentFrame} by writing it in the StackMapTable entries and by
     * updating the StackMapTable number_of_entries (except if the current frame is the first one,
     * which is implicit in StackMapTable). Then resets {@link #currentFrame} to {@literal null}.
     */
    void visitFrameEnd() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compresses and writes {@link #currentFrame} in a new StackMapTable entry.
     */
    private void putFrame() {
        final int numLocal = currentFrame[1];
        final int numStack = currentFrame[2];
        final int offsetDelta = stackMapTableNumberOfEntries == 0 ? currentFrame[0] : currentFrame[0] - previousFrame[0] - 1;
        final int previousNumlocal = previousFrame[1];
        final int numLocalDelta = numLocal - previousNumlocal;
        int type = Frame.FULL_FRAME;
        if (numStack == 0) {
            switch(numLocalDelta) {
                case -3:
                case -2:
                case -1:
                    type = Frame.CHOP_FRAME;
                    break;
                case 0:
                    type = offsetDelta < 64 ? Frame.SAME_FRAME : Frame.SAME_FRAME_EXTENDED;
                    break;
                case 1:
                case 2:
                case 3:
                    type = Frame.APPEND_FRAME;
                    break;
                default:
                    // Keep the FULL_FRAME type.
                    break;
            }
        } else if (numLocalDelta == 0 && numStack == 1) {
            type = offsetDelta < 63 ? Frame.SAME_LOCALS_1_STACK_ITEM_FRAME : Frame.SAME_LOCALS_1_STACK_ITEM_FRAME_EXTENDED;
        }
        if (type != Frame.FULL_FRAME) {
            // Verify if locals are the same as in the previous frame.
            int frameIndex = 3;
            for (int i = 0; i < previousNumlocal && i < numLocal; i++) {
                if (currentFrame[frameIndex] != previousFrame[frameIndex]) {
                    type = Frame.FULL_FRAME;
                    break;
                }
                frameIndex++;
            }
        }
        switch(type) {
            case Frame.SAME_FRAME:
                stackMapTableEntries.putByte(offsetDelta);
                break;
            case Frame.SAME_LOCALS_1_STACK_ITEM_FRAME:
                stackMapTableEntries.putByte(Frame.SAME_LOCALS_1_STACK_ITEM_FRAME + offsetDelta);
                putAbstractTypes(3 + numLocal, 4 + numLocal);
                break;
            case Frame.SAME_LOCALS_1_STACK_ITEM_FRAME_EXTENDED:
                stackMapTableEntries.putByte(Frame.SAME_LOCALS_1_STACK_ITEM_FRAME_EXTENDED).putShort(offsetDelta);
                putAbstractTypes(3 + numLocal, 4 + numLocal);
                break;
            case Frame.SAME_FRAME_EXTENDED:
                stackMapTableEntries.putByte(Frame.SAME_FRAME_EXTENDED).putShort(offsetDelta);
                break;
            case Frame.CHOP_FRAME:
                stackMapTableEntries.putByte(Frame.SAME_FRAME_EXTENDED + numLocalDelta).putShort(offsetDelta);
                break;
            case Frame.APPEND_FRAME:
                stackMapTableEntries.putByte(Frame.SAME_FRAME_EXTENDED + numLocalDelta).putShort(offsetDelta);
                putAbstractTypes(3 + previousNumlocal, 3 + numLocal);
                break;
            case Frame.FULL_FRAME:
            default:
                stackMapTableEntries.putByte(Frame.FULL_FRAME).putShort(offsetDelta).putShort(numLocal);
                putAbstractTypes(3, 3 + numLocal);
                stackMapTableEntries.putShort(numStack);
                putAbstractTypes(3 + numLocal, 3 + numLocal + numStack);
                break;
        }
    }

    /**
     * Puts some abstract types of {@link #currentFrame} in {@link #stackMapTableEntries} , using the
     * JVMS verification_type_info format used in StackMapTable attributes.
     *
     * @param start index of the first type in {@link #currentFrame} to write.
     * @param end   index of last type in {@link #currentFrame} to write (exclusive).
     */
    private void putAbstractTypes(final int start, final int end) {
        for (int i = start; i < end; ++i) {
            final int abstractType = currentFrame[i];
            final ByteVector output = stackMapTableEntries;
            int arrayDimensions = (abstractType & Frame.DIM_MASK) >> Frame.DIM_SHIFT;
            if (arrayDimensions == 0) {
                int typeValue = abstractType & Frame.VALUE_MASK;
                switch(abstractType & Frame.KIND_MASK) {
                    case Frame.CONSTANT_KIND:
                        output.putByte(typeValue);
                        break;
                    case Frame.REFERENCE_KIND:
                        output.putByte(Frame.ITEM_OBJECT).putShort(symbolTable.addConstantUtf8Reference(/*CONSTANT_CLASS_TAG*/
                        7, symbolTable.typeTable[typeValue].value).index);
                        break;
                    case Frame.UNINITIALIZED_KIND:
                        output.putByte(Frame.ITEM_UNINITIALIZED).putShort((int) symbolTable.typeTable[typeValue].data);
                        break;
                    default:
                        throw new AssertionError();
                }
            } else {
                // Case of an array type, we need to build its descriptor first.
                StringBuilder typeDescriptor = new StringBuilder();
                while (arrayDimensions-- > 0) {
                    typeDescriptor.append('[');
                }
                if ((abstractType & Frame.KIND_MASK) == Frame.REFERENCE_KIND) {
                    typeDescriptor.append('L').append(symbolTable.typeTable[abstractType & Frame.VALUE_MASK].value).append(';');
                } else {
                    switch(abstractType & Frame.VALUE_MASK) {
                        case Frame.ITEM_ASM_BOOLEAN:
                            typeDescriptor.append('Z');
                            break;
                        case Frame.ITEM_ASM_BYTE:
                            typeDescriptor.append('B');
                            break;
                        case Frame.ITEM_ASM_CHAR:
                            typeDescriptor.append('C');
                            break;
                        case Frame.ITEM_ASM_SHORT:
                            typeDescriptor.append('S');
                            break;
                        case Frame.ITEM_INTEGER:
                            typeDescriptor.append('I');
                            break;
                        case Frame.ITEM_FLOAT:
                            typeDescriptor.append('F');
                            break;
                        case Frame.ITEM_LONG:
                            typeDescriptor.append('J');
                            break;
                        case Frame.ITEM_DOUBLE:
                            typeDescriptor.append('D');
                            break;
                        default:
                            throw new AssertionError();
                    }
                }
                output.putByte(Frame.ITEM_OBJECT).putShort(symbolTable.addConstantUtf8Reference(/*CONSTANT_CLASS_TAG*/
                7, typeDescriptor.toString()).index);
            }
        }
    }

    // -----------------------------------------------------------------------------------------------
    // Utility methods
    // -----------------------------------------------------------------------------------------------
    /**
     * Returns the size of the method_info JVMS structure generated by this MethodWriter. Also add the
     * names of the attributes of this method in the constant pool.
     *
     * @return the size in bytes of the method_info JVMS structure.
     */
    int computeMethodInfoSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Puts the content of the method_info JVMS structure generated by this MethodWriter into the
     * given ByteVector.
     *
     * @param output where the method_info structure must be put.
     */
    void putMethodInfo(final ByteVector output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
