package com.alibaba.fastjson.support.jaxrs;

import org.glassfish.jersey.CommonProperties;
import org.glassfish.jersey.internal.InternalProperties;
import org.glassfish.jersey.internal.util.PropertiesHelper;
import javax.ws.rs.core.Configuration;
import javax.ws.rs.core.Feature;
import javax.ws.rs.core.FeatureContext;
import javax.ws.rs.ext.MessageBodyReader;
import javax.ws.rs.ext.MessageBodyWriter;

/**
 * <p>Title: FastJsonFeature</p>
 * <p>Description: FastJsonFeature</p>
 *
 * @author Victor.Zxy
 * @see Feature
 * @since 1.2.37
 */
public class FastJsonFeature implements Feature {

    private static final String JSON_FEATURE = FastJsonFeature.class.getSimpleName();

    @Override
    public boolean configure(final FeatureContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
