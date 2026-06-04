package com.alibaba.fastjson2.support.arrow;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.support.csv.CSVWriter;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.JDKUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import org.apache.arrow.memory.ArrowBuf;
import org.apache.arrow.vector.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import static com.alibaba.fastjson2.util.JDKUtils.*;

public class ArrowUtils {

    static final boolean LITTLE_ENDIAN = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;

    static final byte DECIMAL_TYPE_WIDTH = 16;

    public static void write(CSVWriter writer, VectorSchemaRoot root) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void writeDecimal(CSVWriter writer, int row, DecimalVector decimalVector) {
        int precision = decimalVector.getPrecision();
        decimalVector.getObject(row);
        if (precision < 20) {
            final long startIndex = (long) row * DecimalVector.TYPE_WIDTH;
            int scale = decimalVector.getScale();
            long unscaleValue;
            ArrowBuf dataBuffer = decimalVector.getDataBuffer();
            if (LITTLE_ENDIAN) {
                unscaleValue = dataBuffer.getLong(startIndex);
            } else {
                long littleEndianValue = dataBuffer.getLong(startIndex + 8);
                unscaleValue = Long.reverseBytes(littleEndianValue);
            }
            writer.writeDecimal(unscaleValue, scale);
        } else {
            BigDecimal decimal = decimalVector.getObject(row);
            writer.writeDecimal(decimal);
        }
    }

    public static void setValue(FieldVector vector, int row, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setDecimal(DecimalVector vector, int row, String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setString(VarCharVector vector, int row, String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setDecimal(DecimalVector vector, int row, char[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setDecimal(DecimalVector vector, int row, byte[] bytes, int off, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void setDecimal(DecimalVector vector, int row, BigDecimal decimal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
