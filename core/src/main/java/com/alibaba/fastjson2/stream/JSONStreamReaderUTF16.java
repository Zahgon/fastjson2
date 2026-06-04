package com.alibaba.fastjson2.stream;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.ObjectReaderAdapter;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;

public class JSONStreamReaderUTF16<T> extends JSONStreamReader<T> {

    char[] buf;

    final Reader input;

    final JSONReader.Context context;

    JSONStreamReaderUTF16(Reader input, ObjectReaderAdapter objectReader) {
        super(objectReader);
        this.input = input;
        this.context = JSONFactory.createReadContext();
    }

    JSONStreamReaderUTF16(Reader input, Type[] types) {
        super(types);
        this.input = input;
        this.context = JSONFactory.createReadContext();
    }

    @Override
    protected boolean seekLine() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T readLineObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
