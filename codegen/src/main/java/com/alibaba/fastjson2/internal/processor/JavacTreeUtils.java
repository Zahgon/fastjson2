package com.alibaba.fastjson2.internal.processor;

import com.alibaba.fastjson2.JSONWriter;
import com.sun.source.tree.MemberReferenceTree;
import com.sun.tools.javac.code.Flags;
import com.sun.tools.javac.code.Symbol;
import com.sun.tools.javac.code.TypeTag;
import com.sun.tools.javac.processing.JavacProcessingEnvironment;
import com.sun.tools.javac.tree.JCTree;
import com.sun.tools.javac.tree.TreeMaker;
import com.sun.tools.javac.util.List;
import com.sun.tools.javac.util.ListBuffer;
import com.sun.tools.javac.util.Name;
import com.sun.tools.javac.util.Names;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.TypeElement;
import javax.lang.model.util.Elements;
import java.lang.reflect.*;
import static com.alibaba.fastjson2.internal.processor.CodeGenUtils.JVM_VERSION;

final class JavacTreeUtils {

    private static TreeMaker treeMaker;

    private static Names names;

    private static Elements elements;

    private JavacTreeUtils() {
        throw new UnsupportedOperationException("this class can not be instantiated");
    }

    static void initialize(TreeMaker _treeMaker, Names _names, Elements _elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ProcessingEnvironment unwrapProcessingEnv(ProcessingEnvironment processingEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ProcessingEnvironment unwrapIntelliJ(ProcessingEnvironment processingEnv) {
        try {
            InvocationHandler handler = Proxy.getInvocationHandler(processingEnv);
            Field field = handler.getClass().getDeclaredField("val$delegateTo");
            field.setAccessible(true);
            Object object = field.get(handler);
            if (object instanceof ProcessingEnvironment) {
                return (ProcessingEnvironment) object;
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            // just ignore
        }
        return null;
    }

    private static ProcessingEnvironment unwrapGradle(Class<?> delegateClass, ProcessingEnvironment processingEnv) {
        try {
            Field field = delegateClass.getDeclaredField("delegate");
            field.setAccessible(true);
            Object object = field.get(processingEnv);
            if (object instanceof ProcessingEnvironment) {
                return (ProcessingEnvironment) object;
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            // just ignore
        }
        return null;
    }

    static JCTree.JCLiteral defNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Name name(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCIdent ident(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCIdent ident(Name name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCIdent ident(JCTree.JCVariableDecl var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCExpression qualIdent(Class type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCExpression qualIdent(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCExpression arrayIdentType(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCExpression identType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String boxed(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCArrayTypeTree arrayType(JCTree.JCExpression elemTypeExpr, int dims) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCTypeApply collectionIdent(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static JCTree.JCTypeApply collectionType(String type) {
        int open = type.indexOf("<");
        int close = type.indexOf(">");
        String clazz = type.substring(0, open);
        if (close == type.length() - 1) {
            String args = type.substring(open + 1, close);
            ListBuffer<JCTree.JCExpression> generics = new ListBuffer<>();
            for (String g : args.split(",")) {
                generics.append(qualIdent(g));
            }
            return typeApply(qualIdent(clazz), generics.toList());
        } else {
            return typeApply(qualIdent(clazz), List.of(collectionType(type.substring(open + 1, close + 1))));
        }
    }

    static JCTree.JCVariableDecl defVar(long flag, String identName, JCTree.JCExpression identType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(String identName, JCTree.JCExpression identType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(long flag, String identName, TypeTag typeTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(String identName, TypeTag typeTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(String identName, JCTree.JCExpression identType, JCTree.JCExpression init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(Name identName, JCTree.JCExpression identType, JCTree.JCExpression init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(long flag, Name identName, JCTree.JCExpression identType, JCTree.JCExpression init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(long flag, String identName, JCTree.JCExpression identType, JCTree.JCExpression init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(String identName, TypeTag typeTag, JCTree.JCExpression init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(long flag, String identName, TypeTag typeTag, JCTree.JCExpression init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(String identName, long init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(String identName, int init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(long flag, String identName, long init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(long flag, String identName, int init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(String identName, boolean init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCVariableDecl defVar(long flag, String identName, boolean init) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodDecl defMethod(long flag, String name, JCTree.JCExpression rtnType, List<JCTree.JCVariableDecl> params, JCTree.JCBlock block) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodDecl defMethod(long flag, String name, JCTree.JCExpression rtnType, List<JCTree.JCTypeParameter> typeArgs, List<JCTree.JCVariableDecl> params, List<JCTree.JCExpression> recvArgs, JCTree.JCBlock block, JCTree.JCExpression defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodDecl defMethod(long flag, Name name, JCTree.JCExpression rtnType, List<JCTree.JCTypeParameter> typeArgs, List<JCTree.JCVariableDecl> params, List<JCTree.JCExpression> recvArgs, JCTree.JCBlock block, JCTree.JCExpression defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression method, List<JCTree.JCExpression> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression owner, String methodName, List<JCTree.JCExpression> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression method, JCTree.JCExpression arg0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression method, JCTree.JCExpression arg0, JCTree.JCExpression arg1, JCTree.JCExpression arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(Name owner, String methodName, List<JCTree.JCExpression> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression owner, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(Name owner, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCVariableDecl owner, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression owner, String methodName, JCTree.JCExpression arg0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(Name owner, String methodName, JCTree.JCExpression arg0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCVariableDecl owner, String methodName, JCTree.JCExpression arg0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, JCTree.JCExpression arg0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, String arg0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, JCTree.JCVariableDecl arg0) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(Name owner, String methodName, JCTree.JCExpression arg0, JCTree.JCExpression arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression owner, String methodName, JCTree.JCExpression arg0, JCTree.JCExpression arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression owner, String methodName, JCTree.JCExpression arg0, JCTree.JCVariableDecl arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, JCTree.JCExpression arg0, JCTree.JCExpression arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, int arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, int arg1, byte arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, byte arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, int arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, long arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, JCTree.JCExpression arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCVariableDecl owner, String methodName, JCTree.JCExpression arg0, JCTree.JCExpression arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, JCTree.JCExpression arg0, JCTree.JCVariableDecl arg1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression owner, String methodName, JCTree.JCExpression arg0, JCTree.JCExpression arg1, JCTree.JCExpression arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, JCTree.JCExpression arg0, JCTree.JCExpression arg1, JCTree.JCExpression arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(Name owner, String methodName, JCTree.JCExpression arg0, JCTree.JCExpression arg1, JCTree.JCExpression arg2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, long arg2, long arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, long arg2, int arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, long arg2, byte arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, int arg2, byte arg3) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, long arg2, int arg3, byte arg4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, long arg2, long arg3, byte arg4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, long arg2, long arg3, int arg4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, long arg2, long arg3, long arg4) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCIdent owner, String methodName, long arg0, long arg1, long arg2, long arg3, int arg4, byte arg5) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(Name owner, String methodName, JCTree.JCExpression arg0, JCTree.JCExpression arg1, JCTree.JCExpression arg2, JCTree.JCExpression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(JCTree.JCExpression owner, String methodName, JCTree.JCExpression arg0, JCTree.JCExpression arg1, JCTree.JCExpression arg2, JCTree.JCExpression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMethodInvocation method(List<JCTree.JCExpression> typeArgs, JCTree.JCExpression method, List<JCTree.JCExpression> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCFieldAccess field(JCTree.JCVariableDecl expr, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCFieldAccess field(JCTree.JCExpression expr, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCFieldAccess field(Name expr, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCFieldAccess field(JCTree.JCExpression expr, Name name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCModifiers modifiers(long flag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCExpressionStatement exec(JCTree.JCExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCAssign assign(JCTree.JCVariableDecl expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCAssign assign(Name expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCAssign assign(JCTree.JCExpression expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCIf defIf(JCTree.JCVariableDecl cond, JCTree.JCStatement thenStmt, JCTree.JCStatement elseStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCIf defIf(JCTree.JCExpression cond, JCTree.JCStatement thenStmt, JCTree.JCStatement elseStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCIf defIf(JCTree.JCExpression cond, JCTree.JCStatement thenStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCIf defIfReturn(JCTree.JCExpression cond, JCTree.JCStatement thenStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary binary(JCTree.Tag tag, JCTree.JCExpression expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary or(JCTree.JCExpression expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary lt(JCTree.JCExpression expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary lt(JCTree.JCExpression expr1, int expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary lt(JCTree.JCVariableDecl expr1, int expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary eq(JCTree.JCVariableDecl expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary eq(JCTree.JCExpression expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary eq(JCTree.JCExpression expr1, JCTree.JCVariableDecl expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary eq(JCTree.JCExpression expr1, int expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary eq(JCTree.JCExpression expr1, long expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary eq(JCTree.JCVariableDecl expr1, int expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary notNull(JCTree.JCVariableDecl expr1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary notNull(JCTree.JCExpression expr1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary ne(JCTree.JCExpression expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary ne(JCTree.JCVariableDecl expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary ne(JCTree.JCVariableDecl expr1, int expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary ne(JCTree.JCVariableDecl expr1, long expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary ne(Name expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary ne(JCTree.JCExpression expr1, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary ne(JCTree.JCExpression expr1, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary and(JCTree.JCExpression expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary bitXor(JCTree.JCExpression expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary bitAnd(JCTree.JCExpression expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary bitAnd(JCTree.JCExpression expr1, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary bitAnd(JCTree.JCVariableDecl expr1, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary bitAnd(JCTree.JCExpression expr1, JSONWriter.Feature value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary bitOr(JCTree.JCExpression expr1, JCTree.JCExpression expr2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCUnary unary(JCTree.Tag tag, JCTree.JCExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCUnary not(JCTree.JCExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCUnary not(JCTree.JCVariableDecl var) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCUnary not(JCTree.JCExpression expr, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBlock block(JCTree.JCStatement stmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBlock block(JCTree.JCMethodInvocation expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBlock block(JCTree.JCStatement... stmts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBlock block(List<JCTree.JCStatement> stmts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBlock block(long pos, JCTree.JCStatement stmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBlock block(long pos, List<JCTree.JCStatement> stmts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCLiteral literal(TypeTag tag, Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCExpression literal(byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCLiteral literal(int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCLiteral literal(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCLiteral literal(Object object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCTypeCast cast(JCTree type, JCTree.JCExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCTypeCast cast(TypeTag typeTage, JCTree.JCExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCNewClass newClass(JCTree.JCExpression encl, List<JCTree.JCExpression> typeArgs, JCTree.JCExpression clazz, List<JCTree.JCExpression> args, JCTree.JCClassDecl def) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCPrimitiveTypeTree type(TypeTag tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCLabeledStatement label(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCLabeledStatement label(String name, JCTree.JCStatement stmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBreak defBreak(JCTree.JCLabeledStatement labeledStatement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCContinue defContinue(JCTree.JCLabeledStatement labeledStatement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCContinue defContinue(Name name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCForLoop forLoop(List<JCTree.JCStatement> initStmts, JCTree.JCExpression condExpr, List<JCTree.JCExpressionStatement> stepExprs, JCTree.JCStatement bodyStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCCase defCase(JCTree.JCExpression matchExpr, List<JCTree.JCStatement> matchStmts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCSwitch defSwitch(JCTree.JCExpression selectorExpr, List<JCTree.JCCase> cases) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCReturn defReturn(JCTree.JCExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCReturn defReturn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCParens parens(JCTree.JCExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCWhileLoop whileLoop(JCTree.JCExpression condExpr, JCTree.JCStatement bodyStmt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCTypeApply typeApply(JCTree.JCExpression clazz, List<JCTree.JCExpression> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCArrayAccess indexed(JCTree.JCExpression indexedExpr, JCTree.JCExpression indexExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCLambda lambda(JCTree.JCVariableDecl arg, JCTree body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCLambda lambda(List<JCTree.JCVariableDecl> args, JCTree body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMemberReference constructorRef(JCTree.JCExpression beanClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCMemberReference methodRef(JCTree.JCExpression beanClass, String methodName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCNewArray newArray(JCTree.JCExpression elemTypeExpr, List<JCTree.JCExpression> dimsExprs, List<JCTree.JCExpression> elemDataExprs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCClassDecl defClass(long flag, String name, List<JCTree.JCTypeParameter> typeArgs, JCTree.JCExpression extendExpr, List<JCTree.JCExpression> implementExprs, List<JCTree> defs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCAnnotation annotation(JCTree type, List<JCTree.JCExpression> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCConditional ternary(JCTree.JCExpression cond, JCTree.JCExpression trueExpr, JCTree.JCExpression falseExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCConditional ternary(JCTree.JCVariableDecl cond, JCTree.JCExpression trueExpr, JCTree.JCExpression falseExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCConditional ternary(JCTree.JCExpression cond, JCTree.JCExpression trueExpr, boolean falseExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCConditional ternary(JCTree.JCExpression cond, int trueExpr, int falseExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCConditional ternary(JCTree.JCVariableDecl cond, int trueExpr, int falseExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCConditional ternary(JCTree.JCExpression cond, long trueExpr, long falseExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void pos(int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary isDisable(JCTree.JCExpression featureValues, JSONWriter.Feature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary isDisable(JCTree.JCExpression featureValues, JSONWriter.Feature feature0, JSONWriter.Feature feature1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary isEnable(JCTree.JCExpression featureValues, JSONWriter.Feature feature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary isEnable(JCTree.JCExpression featureValues, JSONWriter.Feature feature0, JSONWriter.Feature feature1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JCTree.JCBinary isEnable(JCTree.JCExpression featureValues, JSONWriter.Feature feature0, JSONWriter.Feature feature1, JSONWriter.Feature feature2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
