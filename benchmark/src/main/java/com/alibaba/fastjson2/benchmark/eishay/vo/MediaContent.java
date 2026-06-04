package com.alibaba.fastjson2.benchmark.eishay.vo;

import java.util.List;

//@com.alibaba.fastjson2.annotation.JSONCompiled
//@com.alibaba.fastjson2.annotation.JSONType(disableReferenceDetect = true, disableArrayMapping = true, disableSmartMatch = true, disableAutoType = true, disableJSONB = true)
@SuppressWarnings("serial")
public class MediaContent implements java.io.Serializable {

    private Media media;

    private List<Image> images;

    public MediaContent() {
    }

    public MediaContent(Media media, List<Image> images) {
        this.media = media;
        this.images = images;
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMedia(Media media) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setImages(List<Image> images) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Media getMedia() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Image> getImages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
