package com.alibaba.fastjson.support.geo;

import com.alibaba.fastjson.annotation.JSONType;

/**
 * @since 1.2.68
 */
@JSONType(typeName = "LineString", orders = { "type", "bbox", "coordinates" })
public class LineString extends Geometry {

    private double[][] coordinates;

    public LineString() {
        super("LineString");
    }

    public double[][] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCoordinates(double[][] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
