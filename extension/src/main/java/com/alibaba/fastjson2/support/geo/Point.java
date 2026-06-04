package com.alibaba.fastjson2.support.geo;

import com.alibaba.fastjson2.annotation.JSONField;
import com.alibaba.fastjson2.annotation.JSONType;

/**
 * @since 1.2.68
 */
@JSONType(typeName = "Point", orders = { "type", "bbox", "coordinates" })
public class Point extends Geometry {

    private double longitude;

    private double latitude;

    public Point() {
        super("Point");
    }

    public double[] getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCoordinates(double[] coordinates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JSONField(serialize = false)
    public double getLongitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JSONField(serialize = false)
    public double getLatitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JSONField(deserialize = false)
    public void setLongitude(double longitude) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JSONField(deserialize = false)
    public void setLatitude(double latitude) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
