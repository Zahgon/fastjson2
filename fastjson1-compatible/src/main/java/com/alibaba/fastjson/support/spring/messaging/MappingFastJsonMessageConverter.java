package com.alibaba.fastjson.support.spring.messaging;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.converter.AbstractMessageConverter;
import org.springframework.util.MimeType;
import java.nio.charset.StandardCharsets;

/**
 * Fastjson for Spring Messaging Json Converter.
 * <p>
 * Compatible fastjson 1.2.x
 *
 * @author KimmKing
 * @author Victor.Zxy
 * @see AbstractMessageConverter
 * @since 2.0.2
 */
public class MappingFastJsonMessageConverter extends AbstractMessageConverter {

    /**
     * with fastJson config
     */
    private FastJsonConfig fastJsonConfig = new FastJsonConfig();

    public MappingFastJsonMessageConverter() {
        super(new MimeType("application", "json", StandardCharsets.UTF_8));
    }

    /**
     * @return the fastJsonConfig.
     */
    public FastJsonConfig getFastJsonConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param fastJsonConfig the fastJsonConfig to set.
     */
    public void setFastJsonConfig(FastJsonConfig fastJsonConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean supports(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean canConvertFrom(Message<?> message, Class<?> targetClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected boolean canConvertTo(Object payload, MessageHeaders headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object convertFromInternal(Message<?> message, Class<?> targetClass, Object conversionHint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object convertToInternal(Object payload, MessageHeaders headers, Object conversionHint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
