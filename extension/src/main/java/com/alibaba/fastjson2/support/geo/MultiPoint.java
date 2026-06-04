package com.alibaba.fastjson2.support.geo;

import com.alibaba.fastjson2.annotation.JSONType;

/**
 * @since 1.2.68
 */
@JSONType(typeName = "MultiPoint", orders = { "type", "bbox", "coordinates" })
public class MultiPoint extends Geometry {

    private double[][] coordinates;

    public MultiPoint() {
        super("MultiPoint");
    }

    public double[][] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCoordinates(double[][] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
