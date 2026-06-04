package com.alibaba.fastjson2.support.config;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.SymbolTable;
import com.alibaba.fastjson2.filter.Filter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * Configuration for FastJson.
 *
 * @author Victor.Zxy
 * @see JSONReader.Feature
 * @see JSONWriter.Feature
 * @see Filter
 * @since 2.0.2
 */
public class FastJsonConfig {

    /**
     * default charset
     */
    private Charset charset;

    /**
     * format date type
     */
    private String dateFormat;

    /**
     * JSONReader Features
     */
    private JSONReader.Feature[] readerFeatures;

    /**
     * JSONWriter Features
     */
    private JSONWriter.Feature[] writerFeatures;

    /**
     * JSONReader Filters
     */
    private Filter[] readerFilters;

    /**
     * JSONWriter Filters
     */
    private Filter[] writerFilters;

    /**
     * The Write content length.
     */
    private boolean writeContentLength;

    /**
     * JSONB flag.
     */
    private boolean jsonb;

    /**
     * JSONB symbol table.
     */
    private SymbolTable symbolTable;

    /**
     * internal cache for JSONReader.Context, avoid repeatedly constructing new objects
     */
    private transient JSONReader.Context readerContext;

    /**
     * internal cache for JSONWriter.Context, avoid repeatedly constructing new objects
     */
    private transient JSONWriter.Context writerContext;

    /**
     * init param.
     */
    public FastJsonConfig() {
        this.dateFormat = "yyyy-MM-dd HH:mm:ss";
        this.charset = StandardCharsets.UTF_8;
        this.readerFeatures = new JSONReader.Feature[0];
        this.writerFeatures = new JSONWriter.Feature[] { JSONWriter.Feature.WriteByteArrayAsBase64, JSONWriter.Feature.BrowserSecure };
        this.readerFilters = new Filter[0];
        this.writerFilters = new Filter[0];
        this.writeContentLength = true;
    }

    /**
     * Gets charset.
     *
     * @return the charset
     */
    public Charset getCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets charset.
     *
     * @param charset the charset
     */
    public void setCharset(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets date format.
     *
     * @return the date format
     */
    public String getDateFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets date format.
     *
     * @param dateFormat the date format
     */
    public void setDateFormat(String dateFormat) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get reader features json reader . feature [ ].
     *
     * @return the json reader . feature [ ]
     */
    public JSONReader.Feature[] getReaderFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets reader features.
     *
     * @param readerFeatures the reader features
     */
    public void setReaderFeatures(JSONReader.Feature... readerFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get writer features json writer . feature [ ].
     *
     * @return the json writer . feature [ ]
     */
    public JSONWriter.Feature[] getWriterFeatures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets writer features.
     *
     * @param writerFeatures the writer features
     */
    public void setWriterFeatures(JSONWriter.Feature... writerFeatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get reader filters filter [ ].
     *
     * @return the filter [ ]
     */
    public Filter[] getReaderFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets reader filters.
     *
     * @param readerFilters the reader filters
     */
    public void setReaderFilters(Filter... readerFilters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get writer filters filter [ ].
     *
     * @return the filter [ ]
     */
    public Filter[] getWriterFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets writer filters.
     *
     * @param writerFilters the writer filters
     */
    public void setWriterFilters(Filter... writerFilters) {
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
     * Is jsonb boolean.
     *
     * @return the boolean
     * @since 2.0.5
     */
    public boolean isJSONB() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets jsonb flag.
     *
     * @param jsonb the jsonb
     * @since 2.0.5
     */
    public void setJSONB(boolean jsonb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets symbol table.
     *
     * @return the symbol table
     * @since 2.0.5
     */
    public SymbolTable getSymbolTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets symbol table.
     *
     * @param names the names
     * @since 2.0.5
     */
    public void setSymbolTable(String... names) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clear internal caches of JSONReader.Context and JSONWriter.Context
     */
    public void clearContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONReader.Context readerContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONWriter.Context writerContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
