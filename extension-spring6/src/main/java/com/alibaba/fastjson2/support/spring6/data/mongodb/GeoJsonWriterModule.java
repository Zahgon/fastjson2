package com.alibaba.fastjson2.support.spring6.data.mongodb;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.annotation.JSONType;
import com.alibaba.fastjson2.modules.ObjectWriterModule;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import org.springframework.data.geo.Point;
import org.springframework.data.mongodb.core.geo.GeoJsonLineString;
import org.springframework.data.mongodb.core.geo.GeoJsonMultiPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.geo.GeoJsonPolygon;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class GeoJsonWriterModule implements ObjectWriterModule {

    public static final GeoJsonWriterModule INSTANCE = new GeoJsonWriterModule();

    @Override
    public void init(ObjectWriterProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JSONType(orders = { "type", "coordinates" })
    static class GeoJsonLineStringMixin {

        public String getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<GeoJsonLineString> getCoordinates() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @JSONType(includes = { "type", "coordinates" }, orders = { "type", "coordinates" })
    static class GeoJsonMultiPointMixin {

        public String getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<Point> getCoordinates() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class GeoJsonPolygonWriter implements ObjectWriter {

        public static final GeoJsonPolygonWriter INSTANCE = new GeoJsonPolygonWriter();

        static final String PREFIX = "{\"type\":\"Polygon\",\"coordinates\":";

        static final byte[] utf8Prefix = PREFIX.getBytes(StandardCharsets.US_ASCII);

        static final char[] charsPrefix = PREFIX.toCharArray();

        @Override
        public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class PointWriter implements ObjectWriter {

        public static final PointWriter INSTANCE = new PointWriter();

        @Override
        public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class GeoJsonPointWriter implements ObjectWriter {

        public static final GeoJsonPointWriter INSTANCE = new GeoJsonPointWriter();

        static final String PREFIX = "{\"type\":\"Point\",\"coordinates\":";

        static final byte[] utf8Prefix = PREFIX.getBytes(StandardCharsets.US_ASCII);

        static final char[] charsPrefix = PREFIX.toCharArray();

        @Override
        public void write(JSONWriter jsonWriter, Object object, Object fieldName, Type fieldType, long features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
