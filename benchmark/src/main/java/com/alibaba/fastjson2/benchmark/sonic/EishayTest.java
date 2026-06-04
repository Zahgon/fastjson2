package com.alibaba.fastjson2.benchmark.sonic;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.JDKUtils;
import java.util.List;

public class EishayTest {

    public static void main(String[] args) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class MediaContent implements java.io.Serializable {

        public Media media;

        public List<Image> images;

        public MediaContent() {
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

    public enum Size {

        SMALL, LARGE
    }

    public static class Image implements java.io.Serializable {

        private int height;

        private Size size;

        private String title;

        private String uri;

        private int width;

        public Image() {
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
    }

    public enum Player {

        JAVA, FLASH
    }

    public static class Media implements java.io.Serializable {

        // Can be unset.
        private int bitrate;

        private long duration;

        private String format;

        private int height;

        private List<String> persons;

        private Player player;

        private long size;

        private String title;

        private String uri;

        private int width;

        private String copyright;

        public Media() {
        }

        public String getUri() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setUri(String uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getTitle() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setTitle(String title) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getWidth() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setWidth(int width) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getHeight() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setHeight(int height) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getFormat() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setFormat(String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getDuration() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setDuration(long duration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setSize(long size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getBitrate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setBitrate(int bitrate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<String> getPersons() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPersons(List<String> persons) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Player getPlayer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setPlayer(Player player) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getCopyright() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setCopyright(String copyright) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
