package com.alibaba.fastjson2.support.spring.codec;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.support.config.FastJsonConfig;
import org.reactivestreams.Publisher;
import org.springframework.core.ResolvableType;
import org.springframework.core.codec.AbstractEncoder;
import org.springframework.core.codec.EncodingException;
import org.springframework.core.codec.Hints;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.http.MediaType;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.util.MimeType;
import reactor.core.publisher.Flux;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/**
 * spring message codec encoder for Fastjson2.
 *
 * @author 张治保
 * @since 2025/8/6
 */
public final class Fastjson2Encoder extends AbstractEncoder<Object> {

    private final FastJsonConfig config;

    /**
     * default constructor
     */
    public Fastjson2Encoder() {
        this(new FastJsonConfig(), MediaType.APPLICATION_JSON, new MediaType("application", "*+json"));
    }

    /**
     * Constructor with custom configs
     *
     * @param config    FastJsonConfig
     * @param mimeTypes the mime types to support
     */
    public Fastjson2Encoder(FastJsonConfig config, MimeType... mimeTypes) {
        super(mimeTypes == null || mimeTypes.length == 0 ? new MimeType[] { MediaType.APPLICATION_JSON, new MediaType("application", "*+json") } : mimeTypes);
        this.config = config;
    }

    @Override
    @NonNull
    public Flux<DataBuffer> encode(@NonNull Publisher<?> inputStream, @NonNull DataBufferFactory bufferFactory, @NonNull ResolvableType elementType, MimeType mimeType, Map<String, Object> hints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @NonNull
    public DataBuffer encodeValue(@Nullable Object value, @NonNull DataBufferFactory bufferFactory, @NonNull ResolvableType valueType, MimeType mimeType, Map<String, Object> hints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
