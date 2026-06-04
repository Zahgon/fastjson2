package com.alibaba.fastjson2.support.solon;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import org.noear.solon.Utils;
import org.noear.solon.core.convert.Converter;
import org.noear.solon.core.handle.Context;
import org.noear.solon.core.handle.ModelAndView;
import org.noear.solon.core.util.Assert;
import org.noear.solon.core.util.MimeType;
import org.noear.solon.lang.Nullable;
import org.noear.solon.serialization.EntityStringSerializer;
import org.noear.solon.serialization.prop.JsonProps;
import org.noear.solon.serialization.prop.JsonPropsUtil2;
import java.io.IOException;
import java.lang.reflect.Type;

/**
 * Fastjson2 字符串序列化
 *
 * @author noear
 * @author 暮城留风
 * @since 1.10
 * @since 2.8
 */
public class Fastjson2StringSerializer implements EntityStringSerializer {

    private static final String label = "/json";

    private static final Fastjson2StringSerializer _default = new Fastjson2StringSerializer();

    public static Fastjson2StringSerializer getDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Fastjson2Decl<JSONWriter.Context, JSONWriter.Feature> serializeConfig;

    private Fastjson2Decl<JSONReader.Context, JSONReader.Feature> deserializeConfig;

    public Fastjson2StringSerializer(JsonProps jsonProps) {
        loadJsonProps(jsonProps);
    }

    public Fastjson2StringSerializer() {
    }

    /**
     * 获取序列化配置
     */
    public Fastjson2Decl<JSONWriter.Context, JSONWriter.Feature> getSerializeConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 获取反序列化配置
     */
    public Fastjson2Decl<JSONReader.Context, JSONReader.Feature> getDeserializeConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 内容类型
     */
    @Override
    public String mimeType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 数据类型
     */
    @Override
    public Class<String> dataType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 是否匹配
     *
     * @param ctx 请求上下文
     * @param mime 内容类型
     */
    @Override
    public boolean matched(Context ctx, String mime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 序列化器名字
     */
    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 序列化
     *
     * @param obj 对象
     */
    @Override
    public String serialize(Object obj) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 反序列化
     *
     * @param data 数据
     * @param toType 目标类型
     */
    @Override
    public Object deserialize(String data, Type toType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 序列化主体
     *
     * @param ctx 请求上下文
     * @param data 数据
     */
    @Override
    public void serializeToBody(Context ctx, Object data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 反序列化主体
     *
     * @param ctx 请求上下文
     */
    @Override
    public Object deserializeFromBody(Context ctx, @Nullable Type bodyType) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 添加编码器
     *
     * @param clz 类型
     * @param encoder 编码器
     */
    public <T> void addEncoder(Class<T> clz, ObjectWriter encoder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * 添加转换器（编码器的简化版）
     *
     * @param clz 类型
     * @param converter 转换器
     */
    @Override
    public <T> void addEncoder(Class<T> clz, Converter<T, Object> converter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void loadJsonProps(JsonProps jsonProps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Fastjson2Decl<C, F> {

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

        public C getContext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setContext(C context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setFeatures(F... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void addFeatures(F... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void removeFeatures(F... features) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
