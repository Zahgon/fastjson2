package com.alibaba.fastjson2.benchmark.eishay.vo;

import java.util.List;
import java.util.Objects;

//@com.alibaba.fastjson2.annotation.JSONCompiled
//@com.alibaba.fastjson2.annotation.JSONType(disableReferenceDetect = true, disableArrayMapping = true, disableSmartMatch = true, disableAutoType = true, disableJSONB = true)
@SuppressWarnings("serial")
public class Media implements java.io.Serializable {

    public enum Player {

        JAVA, FLASH
    }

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

    public Media(String uri, String title, int width, int height, String format, long duration, long size, int bitrate, List<String> persons, Player player, String copyright) {
        this.uri = uri;
        this.title = title;
        this.width = width;
        this.height = height;
        this.format = format;
        this.duration = duration;
        this.size = size;
        this.bitrate = bitrate;
        this.persons = persons;
        this.player = player;
        this.copyright = copyright;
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

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
