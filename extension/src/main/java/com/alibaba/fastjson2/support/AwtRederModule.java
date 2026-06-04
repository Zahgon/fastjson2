package com.alibaba.fastjson2.support;

import com.alibaba.fastjson2.modules.ObjectReaderModule;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.reader.ObjectReaders;
import com.alibaba.fastjson2.util.Fnv;
import java.awt.*;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.function.Function;
import static com.alibaba.fastjson2.reader.ObjectReaders.fieldReader;

public class AwtRederModule implements ObjectReaderModule {

    // Android not support
    static final long HASH_X = Fnv.hashCode64("x");

    static final long HASH_Y = Fnv.hashCode64("y");

    static final long HASH_NAME = Fnv.hashCode64("name");

    static final long HASH_SIZE = Fnv.hashCode64("size");

    static final long HASH_STYLE = Fnv.hashCode64("style");

    public static AwtRederModule INSTANCE = new AwtRederModule();

    @Override
    public ObjectReader getObjectReader(ObjectReaderProvider provider, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class ColorCreator implements Function<Map<Long, Object>, Color> {

        static final long HASH_RGB = Fnv.hashCode64("rgb");

        static final long HASH_R = Fnv.hashCode64("r");

        static final long HASH_G = Fnv.hashCode64("g");

        static final long HASH_B = Fnv.hashCode64("b");

        @Override
        public Color apply(Map<Long, Object> values) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
