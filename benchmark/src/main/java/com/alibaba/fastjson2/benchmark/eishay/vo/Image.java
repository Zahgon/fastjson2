package com.alibaba.fastjson2.benchmark.eishay.vo;

import java.util.Objects;

//@com.alibaba.fastjson2.annotation.JSONCompiled
//@com.alibaba.fastjson2.annotation.JSONType(disableReferenceDetect = true, disableArrayMapping = true, disableSmartMatch = true, disableAutoType = true, disableJSONB = true)
public class Image implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    public enum Size {

        SMALL, LARGE
    }

    private int height;

    private Size size;

    // Can be null
    private String title;

    private String uri;

    private int width;

    public Image() {
    }

    public Image(String uri, String title, int width, int height, Size size) {
        this.height = height;
        this.title = title;
        this.uri = uri;
        this.width = width;
        this.size = size;
    }

    public void setUri(String uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTitle(String title) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWidth(int width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHeight(int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSize(Size size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getWidth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getHeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Size getSize() {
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
