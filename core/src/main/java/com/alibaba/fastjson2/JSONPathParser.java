package com.alibaba.fastjson2;

import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Pattern;
import static com.alibaba.fastjson2.JSONReader.EOI;

class JSONPathParser {

    final String path;

    final JSONReader jsonReader;

    boolean dollar;

    boolean lax;

    boolean strict;

    int segmentIndex;

    JSONPathSegment first;

    JSONPathSegment second;

    List<JSONPathSegment> segments;

    int filterNests;

    boolean negative;

    public JSONPathParser(String str) {
        this.jsonReader = JSONReader.of(this.path = str, JSONPath.PARSE_CONTEXT);
        if (jsonReader.ch == 'l' && jsonReader.nextIfMatchIdent('l', 'a', 'x')) {
            lax = true;
        } else if (jsonReader.ch == 's' && jsonReader.nextIfMatchIdent('s', 't', 'r', 'i', 'c', 't')) {
            strict = true;
        }
        if (jsonReader.ch == '-') {
            jsonReader.next();
            negative = true;
        }
        if (jsonReader.ch == '$') {
            jsonReader.next();
            dollar = true;
        }
    }

    JSONPath parse(JSONPath.Feature... features) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JSONPathSegment parseArrayAccess() {
        jsonReader.next();
        JSONPathSegment segment;
        switch(jsonReader.ch) {
            case '-':
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
                {
                    int index = jsonReader.readInt32Value();
                    boolean last = false;
                    if (jsonReader.ch == ':') {
                        jsonReader.next();
                        if (jsonReader.ch == ']') {
                            segment = new JSONPathSegment.RangeIndexSegment(index, index >= 0 ? Integer.MAX_VALUE : 0);
                        } else {
                            int end = jsonReader.readInt32Value();
                            segment = new JSONPathSegment.RangeIndexSegment(index, end);
                        }
                    } else if (jsonReader.isNumber() || (last = jsonReader.nextIfMatchIdent('l', 'a', 's', 't'))) {
                        List<Integer> list = new ArrayList<>();
                        list.add(index);
                        if (last) {
                            list.add(-1);
                            jsonReader.nextIfComma();
                        }
                        while (true) {
                            if (jsonReader.isNumber()) {
                                index = jsonReader.readInt32Value();
                                list.add(index);
                            } else if (jsonReader.nextIfMatchIdent('l', 'a', 's', 't')) {
                                list.add(-1);
                                jsonReader.nextIfComma();
                            } else {
                                break;
                            }
                        }
                        int[] indics = new int[list.size()];
                        for (int i = 0; i < list.size(); i++) {
                            indics[i] = list.get(i);
                        }
                        segment = new JSONPathSegment.MultiIndexSegment(indics);
                    } else {
                        segment = JSONPathSegmentIndex.of(index);
                    }
                    break;
                }
            case '*':
                jsonReader.next();
                segment = JSONPathSegment.AllSegment.INSTANCE_ARRAY;
                break;
            case ':':
                {
                    jsonReader.next();
                    int end = jsonReader.ch == ']' ? 0 : jsonReader.readInt32Value();
                    if (end > 0) {
                        segment = new JSONPathSegment.RangeIndexSegment(0, end);
                    } else {
                        segment = new JSONPathSegment.RangeIndexSegment(Integer.MIN_VALUE, end);
                    }
                    break;
                }
            case '"':
            case '\'':
                String name = jsonReader.readString();
                if (jsonReader.current() == ']') {
                    segment = new JSONPathSegmentName(name, Fnv.hashCode64(name));
                } else if (jsonReader.isString()) {
                    List<String> names = new ArrayList<>();
                    names.add(name);
                    do {
                        names.add(jsonReader.readString());
                    } while (jsonReader.isString());
                    String[] nameArray = new String[names.size()];
                    names.toArray(nameArray);
                    segment = new JSONPathSegment.MultiNameSegment(nameArray);
                } else {
                    throw new JSONException("TODO : " + jsonReader.current());
                }
                break;
            case '?':
                jsonReader.next();
                segment = parseFilter();
                break;
            case 'r':
                {
                    String fieldName = jsonReader.readFieldNameUnquote();
                    if ("randomIndex".equals(fieldName)) {
                        if (jsonReader.nextIfMatch('(') && jsonReader.nextIfMatch(')') && jsonReader.ch == (']')) {
                            segment = JSONPathSegment.RandomIndexSegment.INSTANCE;
                            break;
                        }
                    }
                    throw new JSONException("not support : " + fieldName);
                }
            case 'l':
                {
                    String fieldName = jsonReader.readFieldNameUnquote();
                    if ("last".equals(fieldName)) {
                        segment = JSONPathSegmentIndex.of(-1);
                    } else {
                        throw new JSONException("not support : " + fieldName);
                    }
                    break;
                }
            case '(':
                {
                    jsonReader.next();
                    if (jsonReader.nextIfMatch('@') && jsonReader.nextIfMatch('.')) {
                        String fieldName = jsonReader.readFieldNameUnquote();
                        switch(fieldName) {
                            case "length":
                            case "size":
                                {
                                    int index = jsonReader.readInt32Value();
                                    if (!jsonReader.nextIfMatch(')')) {
                                        throw new JSONException("not support : " + fieldName);
                                    }
                                    if (index > 0) {
                                        throw new JSONException("not support : " + fieldName);
                                    } else {
                                        segment = JSONPathSegmentIndex.of(index);
                                    }
                                    break;
                                }
                            default:
                                throw new JSONException("not support : " + path);
                        }
                    } else {
                        throw new JSONException("not support : " + path);
                    }
                    break;
                }
            default:
                throw new JSONException("TODO : " + jsonReader.current());
        }
        while (jsonReader.ch == '&' || jsonReader.ch == '|' || jsonReader.ch == 'a' || jsonReader.ch == 'o') {
            filterNests--;
            segment = parseFilterRest(segment);
        }
        while (filterNests > 0) {
            jsonReader.next();
            filterNests--;
        }
        if (!jsonReader.nextIfArrayEnd()) {
            throw new JSONException(jsonReader.info("jsonpath syntax error"));
        }
        return segment;
    }

    private JSONPathSegment parseProperty() {
        final JSONPathSegment segment;
        if (jsonReader.ch == '*') {
            jsonReader.next();
            segment = JSONPathSegment.AllSegment.INSTANCE;
        } else if (jsonReader.ch == '.') {
            jsonReader.next();
            if (jsonReader.ch == '*') {
                jsonReader.next();
                segment = new JSONPathSegment.CycleNameSegment("*", Fnv.hashCode64("*"));
            } else {
                long hashCode = jsonReader.readFieldNameHashCodeUnquote();
                String name = jsonReader.getFieldName();
                segment = new JSONPathSegment.CycleNameSegment(name, hashCode);
            }
        } else {
            boolean isNum = jsonReader.isNumber();
            long hashCode = jsonReader.readFieldNameHashCodeUnquote();
            String name = jsonReader.getFieldName();
            if (isNum) {
                final int length = name.length();
                if (length <= 9) {
                    for (int i = 0; i < length; ++i) {
                        char ch = name.charAt(i);
                        if (ch < '0' || ch > '9') {
                            break;
                        }
                    }
                }
            }
            if (jsonReader.ch == '(') {
                jsonReader.next();
                switch(name) {
                    case "length":
                    case "size":
                        segment = JSONPathSegment.LengthSegment.INSTANCE;
                        break;
                    case "keys":
                        segment = JSONPathSegment.KeysSegment.INSTANCE;
                        break;
                    case "values":
                        segment = JSONPathSegment.ValuesSegment.INSTANCE;
                        break;
                    case "entrySet":
                        segment = JSONPathSegment.EntrySetSegment.INSTANCE;
                        break;
                    case "min":
                        segment = JSONPathSegment.MinSegment.INSTANCE;
                        break;
                    case "max":
                        segment = JSONPathSegment.MaxSegment.INSTANCE;
                        break;
                    case "sum":
                        segment = JSONPathSegment.SumSegment.INSTANCE;
                        break;
                    case "type":
                        segment = JSONPathFunction.FUNC_TYPE;
                        break;
                    case "floor":
                        segment = JSONPathFunction.FUNC_FLOOR;
                        break;
                    case "ceil":
                    case "ceiling":
                        segment = JSONPathFunction.FUNC_CEIL;
                        break;
                    case "double":
                        segment = JSONPathFunction.FUNC_DOUBLE;
                        break;
                    case "abs":
                        segment = JSONPathFunction.FUNC_ABS;
                        break;
                    case "lower":
                        segment = JSONPathFunction.FUNC_LOWER;
                        break;
                    case "upper":
                        segment = JSONPathFunction.FUNC_UPPER;
                        break;
                    case "trim":
                        segment = JSONPathFunction.FUNC_TRIM;
                        break;
                    case "negative":
                        segment = JSONPathFunction.FUNC_NEGATIVE;
                        break;
                    case "first":
                        segment = JSONPathFunction.FUNC_FIRST;
                        break;
                    case "last":
                        segment = JSONPathFunction.FUNC_LAST;
                        break;
                    case "index":
                        if (jsonReader.isNumber()) {
                            Number number = jsonReader.readNumber();
                            if (number instanceof BigDecimal) {
                                BigDecimal decimal = (BigDecimal) number;
                                decimal = decimal.stripTrailingZeros();
                                if (decimal.scale() != 0) {
                                    segment = new JSONPathFunction(new JSONPathFunction.IndexDecimal(decimal));
                                    break;
                                }
                                BigInteger unscaledValue = decimal.unscaledValue();
                                if (unscaledValue.compareTo(TypeUtils.BIGINT_INT64_MIN) >= 0 && unscaledValue.compareTo(TypeUtils.BIGINT_INT64_MAX) <= 0) {
                                    number = unscaledValue.longValue();
                                } else {
                                    number = unscaledValue;
                                }
                            }
                            if (number instanceof Integer || number instanceof Long) {
                                long longValue = number.longValue();
                                segment = new JSONPathFunction(new JSONPathFunction.IndexInt(longValue));
                                break;
                            }
                        } else if (jsonReader.isString()) {
                            String indexValue = jsonReader.readString();
                            segment = new JSONPathFunction(new JSONPathFunction.IndexString(indexValue));
                            break;
                        }
                        throw new JSONException("not support syntax, path : " + path);
                    default:
                        throw new JSONException("not support syntax, path : " + path);
                }
                if (!jsonReader.nextIfMatch(')')) {
                    throw new JSONException("not support syntax, path : " + path);
                }
            } else {
                segment = new JSONPathSegmentName(name, hashCode);
            }
        }
        return segment;
    }

    JSONPathSegment parseFilterRest(JSONPathSegment segment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JSONPathSegment parseFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JSONPathSegment parseSegment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isOperator(char ch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
