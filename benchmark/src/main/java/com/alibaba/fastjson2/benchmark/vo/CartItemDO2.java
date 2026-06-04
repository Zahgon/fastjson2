package com.alibaba.fastjson2.benchmark.vo;

import com.alibaba.fastjson2.annotation.JSONField;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class CartItemDO2 implements Serializable {

    private static final long serialVersionUID = -3291877592429392571L;

    private String id = "myId";

    private long cartId;

    @JSONField(format = "symbol")
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getCartId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCartId(long cartId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUserId(long userId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTrackId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTrackId(String trackId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getItemId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setItemId(long itemId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSkuId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSkuId(long skuId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getQuantity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setQuantity(int quantity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMainType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMainType(int mainType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTpId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTpId(long tpId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getSubType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSubType(long subType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getCityCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCityCode(long cityCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getAttributes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAttributes(Map<String, String> attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long userId;

    private String trackId = "myTrackId";

    private long itemId;

    private long skuId;

    private int quantity;

    private int mainType;

    private long tpId;

    private long subType;

    public long cityCode;

    private Map<String, String> attributes = new HashMap();
}
