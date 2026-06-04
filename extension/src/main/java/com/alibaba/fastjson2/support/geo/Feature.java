package com.alibaba.fastjson2.support.geo;

import com.alibaba.fastjson2.annotation.JSONType;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @since 1.2.68
 */
@JSONType(typeName = "Feature", orders = { "type", "id", "bbox", "coordinates", "properties" })
public class Feature extends Geometry {

    private String id;

    private Geometry geometry;

    private Map<String, String> properties = new LinkedHashMap<>();

    public Feature() {
        super("Feature");
    }

    public Geometry getGeometry() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeometry(Geometry geometry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProperties(Map<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
