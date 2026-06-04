package com.alibaba.fastjson;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;

public class JSONValidator {

    public enum Type {

        Object, Array, Value
    }

    private JSONReader jsonReader;

    private Boolean validateResult;

    private Type type;

    private char firstChar;

    private JSONValidator(JSONReader jsonReader) {
        this.jsonReader = jsonReader;
    }

    public static JSONValidator fromUtf8(byte[] jsonBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JSONValidator from(String jsonStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
