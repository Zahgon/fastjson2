package com.alibaba.fastjson.support.config;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.ParseProcess;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.util.IOUtils;
import java.nio.charset.Charset;
import java.util.Map;

/**
 * Configuration for FastJson.
 * <p>
 * Compatible fastjson 1.2.x
 *
 * @author VictorZeng
 * @see SerializeConfig
 * @see ParserConfig
 * @see ParseProcess
 * @see SerializerFeature
 * @see SerializeFilter
 * @see Feature
 * @since 2.0.2
 */
public class FastJsonConfig {

    /**
     * default charset
     */
    private Charset charset;

    /**
     * serializeConfig
     */
    private SerializeConfig serializeConfig;

    /**
     * parserConfig
     */
    private ParserConfig parserConfig;

    /**
     * parseProcess
     */
    private ParseProcess parseProcess;

    /**
     * serializerFeatures
     */
    private SerializerFeature[] serializerFeatures;

    /**
     * serializeFilters
     */
    private SerializeFilter[] serializeFilters;

    /**
     * features
     */
    private Feature[] features;

    /**
     * class level serializeFilter
     */
    private Map<Class<?>, SerializeFilter> classSerializeFilters;

    /**
     * format date type
     */
    private String dateFormat;

    /**
     * The Write content length.
     */
    private boolean writeContentLength;

    /**
     * init param.
     */
    public FastJsonConfig() {
        this.charset = IOUtils.UTF8;
        this.serializeConfig = SerializeConfig.getGlobalInstance();
        this.parserConfig = ParserConfig.getGlobalInstance();
        this.serializerFeatures = new SerializerFeature[] { SerializerFeature.BrowserSecure };
        this.serializeFilters = new SerializeFilter[0];
        this.features = new Feature[0];
        this.writeContentLength = true;
    }

    /**
     * @return the serializeConfig
     */
    public SerializeConfig getSerializeConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param serializeConfig the serializeConfig to set
     */
    public void setSerializeConfig(SerializeConfig serializeConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the parserConfig
     */
    public ParserConfig getParserConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param parserConfig the parserConfig to set
     */
    public void setParserConfig(ParserConfig parserConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the serializerFeatures
     */
    public SerializerFeature[] getSerializerFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param serializerFeatures the serializerFeatures to set
     */
    public void setSerializerFeatures(SerializerFeature... serializerFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the serializeFilters
     */
    public SerializeFilter[] getSerializeFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param serializeFilters the serializeFilters to set
     */
    public void setSerializeFilters(SerializeFilter... serializeFilters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the features
     */
    public Feature[] getFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param features the features to set
     */
    public void setFeatures(Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the classSerializeFilters
     */
    public Map<Class<?>, SerializeFilter> getClassSerializeFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param classSerializeFilters the classSerializeFilters to set
     */
    public void setClassSerializeFilters(Map<Class<?>, SerializeFilter> classSerializeFilters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the dateFormat
     */
    public String getDateFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param dateFormat the dateFormat to set
     */
    public void setDateFormat(String dateFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the charset
     */
    public Charset getCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param charset the charset to set
     */
    public void setCharset(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Is write content length boolean.
     *
     * @return the boolean
     */
    public boolean isWriteContentLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets write content length.
     *
     * @param writeContentLength the write content length
     */
    public void setWriteContentLength(boolean writeContentLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets parse process.
     *
     * @return the parse process
     */
    public ParseProcess getParseProcess() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets parse process.
     *
     * @param parseProcess the parse process
     */
    public void setParseProcess(ParseProcess parseProcess) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
