package com.alibaba.fastjson2.support.jaxrs.javax;

import org.glassfish.jersey.CommonProperties;
import org.glassfish.jersey.internal.InternalProperties;
import org.glassfish.jersey.internal.util.PropertiesHelper;
import javax.ws.rs.core.Configuration;
import javax.ws.rs.core.Feature;
import javax.ws.rs.core.FeatureContext;
import javax.ws.rs.ext.MessageBodyReader;
import javax.ws.rs.ext.MessageBodyWriter;

/**
 * FastJson2Feature
 * 参考：@see com.alibaba.fastjson.support.jaxrs.FastJsonFeature
 *
 * @author 张治保
 * @since 2024/10/16
 * @see Feature
 */
public class FastJson2Feature implements Feature {

    private static final String JSON_FEATURE = FastJson2Feature.class.getSimpleName();

    @Override
    public boolean configure(final FeatureContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
