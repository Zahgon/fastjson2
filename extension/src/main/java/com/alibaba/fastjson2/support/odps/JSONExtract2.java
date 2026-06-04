package com.alibaba.fastjson2.support.odps;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.aliyun.odps.udf.UDF;

public class JSONExtract2 extends UDF {

    public String evaluate(String json, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
