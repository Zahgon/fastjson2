package com.alibaba.fastjson2.support.solon.integration;

import com.alibaba.fastjson2.support.solon.Fastjson2EntityConverter;
import com.alibaba.fastjson2.support.solon.Fastjson2StringSerializer;
import org.noear.solon.core.AppContext;
import org.noear.solon.core.Plugin;
import org.noear.solon.serialization.SerializerNames;
import org.noear.solon.serialization.prop.JsonProps;

/**
 * Fastjson2 for solon extension integration plugin
 *
 * @author noear
 */
public class Fastjson2Plugin implements Plugin {

    @Override
    public void start(AppContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
