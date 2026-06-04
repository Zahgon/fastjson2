package com.alibaba.fastjson2.internal.processor;

import com.alibaba.fastjson2.annotation.JSONCompiled;
import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.annotation.JSONType;
import com.alibaba.fastjson2.codec.FieldInfo;
import com.alibaba.fastjson2.util.BeanUtils;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.*;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.ElementFilter;
import javax.lang.model.util.Elements;
import javax.lang.model.util.Types;
import java.util.*;

public class Analysis {

    final ProcessingEnvironment processingEnv;

    final Elements elements;

    private final Types types;

    final TypeElement jsonCompiledElement;

    final TypeElement jsonTypeElement;

    public final DeclaredType jsonCompiledDeclaredType;

    public final DeclaredType jsonTypeDeclaredType;

    final Map<String, StructInfo> structs = new LinkedHashMap<>();

    public Analysis(ProcessingEnvironment processingEnv) {
        this.processingEnv = processingEnv;
        this.elements = processingEnv.getElementUtils();
        this.types = processingEnv.getTypeUtils();
        this.jsonCompiledElement = elements.getTypeElement(JSONCompiled.class.getName());
        this.jsonCompiledDeclaredType = types.getDeclaredType(jsonCompiledElement);
        this.jsonTypeElement = elements.getTypeElement(JSONType.class.getName());
        this.jsonTypeDeclaredType = types.getDeclaredType(jsonTypeElement);
    }

    public void processAnnotation(DeclaredType currentAnnotationType, Set<? extends Element> targets) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void findStructs(Element el, DeclaredType discoveredBy, String errorMessage, Stack<String> path, ExecutableElement factory, ExecutableElement builder) {
        if (!(el instanceof TypeElement)) {
            return;
        }
        String typeName = el.toString();
        final TypeElement element = (TypeElement) el;
        String name = "struct" + structs.size();
        String binaryName = elements.getBinaryName(element).toString();
        StructInfo info = new StructInfo(types, element, jsonCompiledDeclaredType, jsonTypeDeclaredType, name, binaryName);
        structs.put(typeName, info);
    }

    static int getModifiers(Set<Modifier> modifiers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, StructInfo> analyze() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void findRelatedReferences() {
        for (Map.Entry<String, StructInfo> entry : structs.entrySet()) {
            StructInfo info = entry.getValue();
            for (TypeElement inheritance : getTypeHierarchy(info.element)) {
                for (VariableElement field : ElementFilter.fieldsIn(inheritance.getEnclosedElements())) {
                    Set<Modifier> modifiers = field.getModifiers();
                    if (modifiers.contains(Modifier.TRANSIENT)) {
                        continue;
                    }
                    if (modifiers.contains(Modifier.STATIC)) {
                        // TODO enum
                        continue;
                    }
                    FieldInfo fieldInfo = new FieldInfo();
                    String name = field.getSimpleName().toString();
                    JSONField[] annotations = field.getAnnotationsByType(JSONField.class);
                    for (JSONField annotation : annotations) {
                        CodeGenUtils.getFieldInfo(fieldInfo, annotation, false);
                    }
                    if (fieldInfo.fieldName != null) {
                        name = fieldInfo.fieldName;
                    }
                    info.getAttributeByField(name, field);
                }
                for (ExecutableElement method : ElementFilter.methodsIn(inheritance.getEnclosedElements())) {
                    List<? extends VariableElement> parameters = method.getParameters();
                    int parameterCount = parameters.size();
                    String methodName = method.getSimpleName().toString();
                    if (parameterCount > 2) {
                        continue;
                    }
                    boolean ignored = false;
                    if (parameterCount == 0) {
                        switch(methodName) {
                            case "hashCode":
                                ignored = true;
                                break;
                            default:
                                break;
                        }
                    } else if (parameterCount == 1) {
                        ignored = "equals".equals(methodName);
                    }
                    if (ignored) {
                        continue;
                    }
                    ExecutableElement getter = null, setter = null;
                    TypeMirror type;
                    String name;
                    if (parameters.isEmpty() && (methodName.startsWith("get") || methodName.startsWith("is"))) {
                        name = BeanUtils.getterName(methodName, null);
                        getter = method;
                        type = method.getReturnType();
                    } else if (methodName.startsWith("set") && method.getParameters().size() == 1) {
                        name = BeanUtils.setterName(methodName, null);
                        setter = method;
                        type = method.getParameters().get(0).asType();
                    } else {
                        continue;
                    }
                    AttributeInfo attr = info.getAttributeByMethod(name, type, getter, setter);
                }
            }
        }
    }

    private List<TypeElement> getTypeHierarchy(TypeElement element) {
        List<TypeElement> result = new ArrayList<>();
        getAllTypes(element, result, new HashSet<>());
        return result;
    }

    private void getAllTypes(TypeElement element, List<TypeElement> result, Set<TypeElement> processed) {
        if (!processed.add(element) || element.getQualifiedName().contentEquals("java.lang.Object")) {
            return;
        }
        result.add(element);
        for (TypeMirror type : types.directSupertypes(element.asType())) {
            Element current = types.asElement(type);
            if (current instanceof TypeElement) {
                getAllTypes((TypeElement) current, result, processed);
            }
        }
    }
}
