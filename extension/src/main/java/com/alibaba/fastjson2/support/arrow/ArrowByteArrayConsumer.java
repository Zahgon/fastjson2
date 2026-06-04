package com.alibaba.fastjson2.support.arrow;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.reader.ByteArrayValueConsumer;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import org.apache.arrow.memory.BufferAllocator;
import org.apache.arrow.memory.RootAllocator;
import org.apache.arrow.vector.*;
import org.apache.arrow.vector.types.pojo.Field;
import org.apache.arrow.vector.types.pojo.Schema;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.ObjIntConsumer;

public class ArrowByteArrayConsumer implements ByteArrayValueConsumer {

    static final int CHUNK_SIZE = 1_000_000;

    final Schema schema;

    final int rowCount;

    final int varcharValueSize = 128;

    final ObjIntConsumer<VectorSchemaRoot> rootConsumer;

    final Consumer<Long[]> committer;

    BufferAllocator allocator;

    VectorSchemaRoot root;

    int blockSize;

    int blockRowIndex;

    int blockIndex = -1;

    int[] valueCapacities;

    public ArrowByteArrayConsumer(Schema schema, int rowCount, ObjIntConsumer<VectorSchemaRoot> rootConsumer, Consumer<Long[]> committer) {
        allocator = new RootAllocator();
        this.schema = schema;
        this.rowCount = rowCount;
        this.rootConsumer = rootConsumer;
        this.committer = committer;
        int blockSize = Math.min(CHUNK_SIZE, rowCount);
        allocateNew(blockSize);
    }

    public void afterRow(int row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void allocateNew(int blockSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void accept(int row, int column, byte[] bytes, int off, int len, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
