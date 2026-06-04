package com.alibaba.fastjson2.support.geo;

import com.alibaba.fastjson2.annotation.JSONType;

/**
 * @since 1.2.68
 */
@JSONType(seeAlso = { GeometryCollection.class, LineString.class, MultiLineString.class, Point.class, MultiPoint.class, Polygon.class, MultiPolygon.class, Feature.class, FeatureCollection.class }, typeKey = "type")
public abstract class Geometry {

    private final String type;

    private double[] bbox;

    protected Geometry(String type) {
        this.type = type;
    }

    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] getBbox() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBbox(double[] bbox) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
