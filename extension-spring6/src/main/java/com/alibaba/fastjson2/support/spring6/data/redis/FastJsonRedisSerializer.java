package com.alibaba.fastjson2.support.spring6.data.redis;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.support.config.FastJsonConfig;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;

/**
 * Fastjson for Spring Data Redis Serializer.
 *
 * @author lihengming
 * @author Victor.Zxy
 * @see RedisSerializer
 * @since 2.0.23
 */
public class FastJsonRedisSerializer<T> implements RedisSerializer<T> {

    private FastJsonConfig config = new FastJsonConfig();

    private final Class<T> type;

    public FastJsonRedisSerializer(Class<T> type) {
        this.type = type;
    }

    public FastJsonConfig getFastJsonConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFastJsonConfig(FastJsonConfig fastJsonConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public byte[] serialize(T t) throws SerializationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T deserialize(byte[] bytes) throws SerializationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
