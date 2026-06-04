package com.alibaba.fastjson2.internal.graalmeta;

import java.util.Objects;

public class ReflectionMetadata {

    private TypeReachableMetadata[] condition;

    /**
     * Name of the class that should be registered for reflection
     */
    private String name;

    /**
     * List of methods that should be registered for the class declared in <name>
     */
    private MethodMetadata[] methods;

    /**
     * List of methods that are queried for the class declared in <name>
     */
    private MethodMetadata[] queriedMethods;

    /**
     * List of class fields that can be looked up, read, or modified for the class declared in <name>
     */
    private FieldMetadata[] fields;

    /**
     * Register classes which would be returned by the java.lang.Class#getDeclaredClasses call
     */
    private Boolean allDeclaredClasses;

    /**
     * Register methods which would be returned by the java.lang.Class#getDeclaredMethods call
     */
    private Boolean allDeclaredMethods;

    /**
     * Register fields which would be returned by the java.lang.Class#getDeclaredFields call
     */
    private Boolean allDeclaredFields;

    /**
     * Register constructors which would be returned by the java.lang.Class#getDeclaredConstructors call
     */
    private Boolean allDeclaredConstructors;

    /**
     * Register all public classes which would be returned by the java.lang.Class#getClasses call
     */
    private Boolean allPublicClasses;

    /**
     * Register all public methods which would be returned by the java.lang.Class#getMethods call
     */
    private Boolean allPublicMethods;

    /**
     * Register all public fields which would be returned by the java.lang.Class#getFields call
     */
    private Boolean allPublicFields;

    /**
     * Register all public constructors which would be returned by the java.lang.Class#getConstructors call
     */
    private Boolean allPublicConstructors;

    /**
     * Register record components which would be returned by the java.lang.Class#getRecordComponents call
     */
    private Boolean allRecordComponents;

    /**
     * Register permitted subclasses which would be returned by the java.lang.Class#getPermittedSubclasses call
     */
    private Boolean allPermittedSubclasses;

    /**
     * Register nest members which would be returned by the java.lang.Class#getNestMembers call
     */
    private Boolean allNestMembers;

    /**
     * Register signers which would be returned by the java.lang.Class#getSigners call
     */
    private Boolean allSigners;

    /**
     * Register methods which would be returned by the java.lang.Class#getDeclaredMethods call but only for lookup
     */
    private Boolean queryAllDeclaredMethods;

    /**
     * Register constructors which would be returned by the java.lang.Class#getDeclaredConstructors call but only for lookup
     */
    private Boolean queryAllDeclaredConstructors;

    /**
     * Register all public methods which would be returned by the java.lang.Class#getMethods call but only for lookup
     */
    private Boolean queryAllPublicMethods;

    /**
     * Register all public constructors which would be returned by the java.lang.Class#getConstructors call but only for lookup
     */
    private Boolean queryAllPublicConstructors;

    /**
     * Allow objects of this class to be instantiated with a call to jdk.internal.misc.Unsafe#allocateInstance
     */
    private Boolean unsafeAllocated;

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeReachableMetadata[] getCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCondition(TypeReachableMetadata[] condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MethodMetadata[] getMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMethods(MethodMetadata[] methods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MethodMetadata[] getQueriedMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueriedMethods(MethodMetadata[] queriedMethods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FieldMetadata[] getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFields(FieldMetadata[] fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllDeclaredClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllDeclaredClasses(Boolean allDeclaredClasses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllDeclaredMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllDeclaredMethods(Boolean allDeclaredMethods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllDeclaredFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllDeclaredFields(Boolean allDeclaredFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllDeclaredConstructors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllDeclaredConstructors(Boolean allDeclaredConstructors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllPublicClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllPublicClasses(Boolean allPublicClasses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllPublicMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllPublicMethods(Boolean allPublicMethods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllPublicFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllPublicFields(Boolean allPublicFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllPublicConstructors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllPublicConstructors(Boolean allPublicConstructors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllRecordComponents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllRecordComponents(Boolean allRecordComponents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllPermittedSubclasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllPermittedSubclasses(Boolean allPermittedSubclasses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllNestMembers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllNestMembers(Boolean allNestMembers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getAllSigners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAllSigners(Boolean allSigners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getQueryAllDeclaredMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueryAllDeclaredMethods(Boolean queryAllDeclaredMethods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getQueryAllDeclaredConstructors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueryAllDeclaredConstructors(Boolean queryAllDeclaredConstructors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getQueryAllPublicMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueryAllPublicMethods(Boolean queryAllPublicMethods) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getQueryAllPublicConstructors() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQueryAllPublicConstructors(Boolean queryAllPublicConstructors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getUnsafeAllocated() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUnsafeAllocated(Boolean unsafeAllocated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
