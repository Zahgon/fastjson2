package com.alibaba.fastjson2.support.solon;

import com.alibaba.fastjson2.*;
import org.noear.solon.core.handle.Context;
import org.noear.solon.core.util.Assert;
import org.noear.solon.core.util.LazyReference;
import org.noear.solon.core.wrap.MethodWrap;
import org.noear.solon.core.wrap.ParamWrap;
import org.noear.solon.serialization.AbstractStringEntityConverter;
import org.noear.solon.serialization.SerializerNames;
import java.util.Collection;
import java.util.List;

/**
 * Fastjson2 EntityConverter
 *
 * @author noear
 * @since 3.6
 */
public class Fastjson2EntityConverter extends AbstractStringEntityConverter<Fastjson2StringSerializer> {

    public Fastjson2EntityConverter(Fastjson2StringSerializer serializer) {
        super(serializer);
        serializer.getDeserializeConfig().addFeatures(JSONReader.Feature.ErrorOnEnumNotMatch);
        serializer.getSerializeConfig().addFeatures(JSONWriter.Feature.BrowserCompatible);
    }

    /**
     * Suffix or name mapping
     */
    @Override
    public String[] mappings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Change body
     *
     * @param ctx Handling context
     * @param mWrap Method wrappers
     */
    @Override
    protected Object changeBody(Context ctx, MethodWrap mWrap) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Change value
     *
     * @param ctx Handling context
     * @param p Parameter wrappers
     * @param pi Parameter index
     * @param pt Parameter type
     * @param bodyRef BodyValue Reference
     */
    @Override
    protected Object changeValue(Context ctx, ParamWrap p, int pi, Class<?> pt, LazyReference bodyRef) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Fastjson2Decl<C, F> {

        private final boolean forSerialize;

        private C context;

        public Fastjson2Decl(C context) {
            this.context = context;
            if (context instanceof JSONWriter.Context) {
                forSerialize = true;
            } else {
                forSerialize = false;
            }
        }

        /**
         * Get context
         */
        public C getContext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Reset context
         */
        public void setContext(C context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Set features
         */
        public void setFeatures(F... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Add features
         */
        public void addFeatures(F... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Remove features
         */
        public void removeFeatures(F... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
