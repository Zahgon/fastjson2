package com.alibaba.fastjson2.support.jaxrs.jakarta;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.support.config.FastJsonConfig;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.*;
import jakarta.ws.rs.ext.*;
import lombok.Getter;
import lombok.Setter;
import java.io.*;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/**
 * Fastjson for JAX-RS Provider.
 * 参考：com.alibaba.fastjson.support.jaxrs.FastJsonProvider
 * @author 张治保
 * @since 2024/10/16
 * @see MessageBodyReader
 * @see MessageBodyWriter
 */
@Provider
@Consumes(MediaType.WILDCARD)
@Produces(MediaType.WILDCARD)
public class FastJson2Provider implements MessageBodyReader<Object>, MessageBodyWriter<Object> {

    /**
     * These are classes that we never use for reading
     * (never try to deserialize instances of these types).
     */
    public static final Class<?>[] DEFAULT_UNREADABLES = new Class<?>[] { InputStream.class, Reader.class };

    /**
     * These are classes that we never use for writing
     * (never try to serialize instances of these types).
     */
    public static final Class<?>[] DEFAULT_UNWRITABLES = new Class<?>[] { InputStream.class, OutputStream.class, Writer.class, StreamingOutput.class, Response.class };

    /**
     * Injectable context object used to locate configured
     * instance of {@link FastJsonConfig} to use for actual
     * serialization.
     */
    @Context
    protected Providers providers;

    /**
     * with fastJson config
     */
    @Getter
    @Setter
    private FastJsonConfig fastJsonConfig = new FastJsonConfig();

    /**
     * allow serialize/deserialize types in clazzes
     */
    private Class<?>[] clazzes;

    /**
     * Can serialize/deserialize all types.
     */
    public FastJson2Provider() {
        this((Class<?>[]) null);
    }

    /**
     * Only serialize/deserialize all types in clazzes.
     */
    public FastJson2Provider(Class<?>[] clazzes) {
        this.clazzes = clazzes;
    }

    /**
     * Check some are interface/abstract classes to exclude.
     *
     * @param type the type
     * @param classes the classes
     * @return the boolean
     */
    protected boolean isNotAssignableFrom(Class<?> type, Class<?>[] classes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check whether a class can be serialized or deserialized. It can check
     * based on packages, annotations on entities or explicit classes.
     *
     * @param type class need to check
     * @return true if valid
     */
    protected boolean isValidType(Class<?> type, Annotation[] classAnnotations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check media type like "application/json".
     *
     * @param mediaType media type
     * @return true if the media type is valid
     */
    protected boolean hasNotMatchingMediaType(MediaType mediaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Method that JAX-RS container calls to try to check whether given value
     * (of specified type) can be serialized by this provider.
     */
    @Override
    public boolean isWriteable(Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Method that JAX-RS container calls to serialize given value.
     */
    @Override
    public void writeTo(Object object, Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType, MultivaluedMap<String, Object> httpHeaders, OutputStream entityStream) throws IOException, WebApplicationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Method that JAX-RS container calls to try to check whether values of
     * given type (and media type) can be deserialized by this provider.
     */
    @Override
    public boolean isReadable(Class<?> type, Type genericType, Annotation[] annotations, MediaType mediaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Method that JAX-RS container calls to deserialize given value.
     */
    @Override
    public Object readFrom(Class<Object> type, Type genericType, Annotation[] annotations, MediaType mediaType, MultivaluedMap<String, String> httpHeaders, InputStream entityStream) throws IOException, WebApplicationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Helper method that is called if no config has been explicitly configured.
     */
    protected FastJsonConfig locateConfigProvider(Class<?> type, MediaType mediaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
