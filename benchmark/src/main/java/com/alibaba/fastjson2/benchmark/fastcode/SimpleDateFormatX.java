package com.alibaba.fastjson2.benchmark.fastcode;

import java.text.FieldPosition;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class SimpleDateFormatX extends SimpleDateFormat {

    transient boolean format19;

    transient boolean format10;

    public SimpleDateFormatX(String pattern) {
        super(pattern);
        switch(pattern) {
            case "yyyy-MM-dd HH:mm:ss":
                format19 = true;
                break;
            case "yyyy-MM-dd":
                format10 = true;
                break;
            default:
                break;
        }
    }

    @Override
    public StringBuffer format(Date date, StringBuffer toAppendTo, FieldPosition pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Date parse(String text) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
