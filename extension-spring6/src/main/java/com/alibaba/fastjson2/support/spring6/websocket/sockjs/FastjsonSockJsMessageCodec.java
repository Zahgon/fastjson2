package com.alibaba.fastjson2.support.spring6.websocket.sockjs;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.support.config.FastJsonConfig;
import org.springframework.web.socket.sockjs.frame.AbstractSockJsMessageCodec;
import java.io.InputStream;

public class FastjsonSockJsMessageCodec extends AbstractSockJsMessageCodec {

    private FastJsonConfig config = new FastJsonConfig();

    public FastJsonConfig getFastJsonConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFastJsonConfig(FastJsonConfig fastJsonConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] decode(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] decodeInputStream(InputStream content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected char[] applyJsonQuoting(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String encode(String... messages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
