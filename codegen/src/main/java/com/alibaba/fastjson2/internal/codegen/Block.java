package com.alibaba.fastjson2.internal.codegen;

import com.alibaba.fastjson2.JSONException;
import java.util.ArrayList;
import java.util.List;
import static com.alibaba.fastjson2.internal.codegen.Opcodes.*;

public class Block {

    protected final List<Statement> statements = new ArrayList<>();

    public void invoke(String method, Opcodes.Op... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void invoke(Opcodes.Op owner, String method, Opcodes.Op... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putField(String fieldName, Opcodes.Op value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putField(Opcodes.Op owner, String fieldName, Opcodes.Op value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ret(Opcodes.Op value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void continueStmt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void continueStmt(String label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void breakStmt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void breakStmt(String label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IfStmt ifStmt(Opcodes.Op testValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IfStmt ifNull(Opcodes.Op testValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IfStmt ifNotNull(Opcodes.Op testValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void newLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void label(String label) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ForStmt forStmt(Class initType, Opcodes.Op init, Opcodes.Op condition, Opcodes.Op increment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WhileStmt whileStmtStmt(Opcodes.Op condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SwitchStmt switchStmt(Opcodes.Op op, int[] hashCodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Statement stmt(Opcodes.Op op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Statement declare(Class type, Opcodes.OpName name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Statement declare(String type, Opcodes.OpName name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Statement declare(Class type, Opcodes.OpName name, Opcodes.Op initValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Statement declare(Class type, Opcodes.OpName name, Object initValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Statement declare(String type, Opcodes.OpName name, Op initValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface Statement {

        default void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Empty implements Statement {

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class IfStmt extends Block implements Statement {

        final Opcodes.Op condition;

        Block elseStmt;

        public IfStmt(Opcodes.Op testValue) {
            this.condition = testValue;
        }

        public Block elseStmt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class Label implements Statement {

        final String label;

        public Label(String label) {
            this.label = label;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class SwitchStmt implements Statement {

        final Opcodes.Op op;

        final int[] hashKeys;

        final Block[] lables;

        final Block dflt;

        public SwitchStmt(Opcodes.Op op, int[] hashKeys) {
            this.op = op;
            this.hashKeys = hashKeys;
            this.lables = new Block[hashKeys.length];
            for (int i = 0; i < lables.length; i++) {
                lables[i] = new Block();
            }
            this.dflt = new Block();
        }

        public int labels() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block label(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int labelKey(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Block dflt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ForStmt extends Block implements Statement {

        final Class initType;

        final Opcodes.Op init;

        final Opcodes.Op condition;

        final Opcodes.Op increment;

        public ForStmt(Class initType, Opcodes.Op init, Opcodes.Op condition, Opcodes.Op increment) {
            this.initType = initType;
            this.init = init;
            this.condition = condition;
            this.increment = increment;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class WhileStmt extends Block implements Statement {

        final Opcodes.Op condition;

        public WhileStmt(Opcodes.Op condition) {
            this.condition = condition;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class DeclareStmt implements Statement {

        public final String type;

        public final Opcodes.OpName name;

        public final Opcodes.Op initValue;

        public DeclareStmt(String type, Opcodes.OpName name, Opcodes.Op initValue) {
            this.type = type;
            this.name = name;
            this.initValue = initValue;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class StatementOp implements Statement {

        public final Opcodes.Op op;

        StatementOp(Opcodes.Op op) {
            this.op = op;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class StatementRet implements Statement {

        public final Opcodes.Op op;

        public StatementRet(Opcodes.Op op) {
            this.op = op;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class StatementContinue implements Statement {

        public final String label;

        public StatementContinue(String label) {
            this.label = label;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class StatementBreak implements Statement {

        public final String label;

        public StatementBreak(String label) {
            this.label = label;
        }

        public void toString(MethodWriter mw, StringBuilder buf, int indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
