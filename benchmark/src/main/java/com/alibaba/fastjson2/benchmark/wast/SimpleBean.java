package com.alibaba.fastjson2.benchmark.wast;

import java.util.Date;
import java.util.List;
import java.util.Map;

public class SimpleBean {

    private int id;

    private long version;

    private double percent;

    private String name;

    @com.alibaba.fastjson.annotation.JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @com.alibaba.fastjson2.annotation.JSONField(format = "yyyy-MM-dd HH:mm:ss")
    @com.fasterxml.jackson.annotation.JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date date;

    private SimpleEnum simpleEnum;

    private Map<String, Object> mapInstance;

    private List<Object> list;

    private List<Object> versions;

    public enum SimpleEnum {

        EnumOne, EnumTwo, EnumThree
    }

    public int getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(int id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersion(long version) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getPercent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPercent(double percent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date getDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDate(Date date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SimpleEnum getSimpleEnum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSimpleEnum(SimpleEnum simpleEnum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getMapInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMapInstance(Map<String, Object> mapInstance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Object> getList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setList(List<Object> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Object> getVersions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVersions(List<Object> versions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
