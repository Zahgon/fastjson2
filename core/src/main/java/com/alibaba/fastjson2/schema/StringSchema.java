package com.alibaba.fastjson2.schema;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class StringSchema extends JSONSchema {

    static final Pattern EMAIL_PATTERN = Pattern.compile("^\\s*?(.+)@(.+?)\\s*$");

    static final Pattern IP_DOMAIN_PATTERN = Pattern.compile("^\\[(.*)\\]$");

    static final Pattern USER_PATTERN = Pattern.compile("^\\s*(((\\\\.)|[^\\s\\p{Cntrl}\\(\\)<>@,;:'\\\\\\\"\\.\\[\\]]|')+|(\"[^\"]*\"))(\\.(((\\\\.)|[^\\s\\p{Cntrl}\\(\\)<>@,;:'\\\\\\\"\\.\\[\\]]|')+|(\"[^\"]*\")))*$");

    final int maxLength;

    final int minLength;

    final String format;

    final String patternFormat;

    final Pattern pattern;

    final boolean typed;

    final AnyOf anyOf;

    final OneOf oneOf;

    final String constValue;

    final Set<String> enumValues;

    final Predicate<String> formatValidator;

    StringSchema(JSONObject input) {
        super(input);
        this.typed = "string".equalsIgnoreCase(input.getString("type"));
        this.minLength = input.getIntValue("minLength", -1);
        this.maxLength = input.getIntValue("maxLength", -1);
        this.patternFormat = input.getString("pattern");
        this.pattern = patternFormat == null ? null : Pattern.compile(patternFormat);
        this.format = input.getString("format");
        Object anyOf = input.get("anyOf");
        if (anyOf instanceof JSONArray) {
            this.anyOf = anyOf((JSONArray) anyOf, String.class);
        } else {
            this.anyOf = null;
        }
        Object oneOf = input.get("oneOf");
        if (oneOf instanceof JSONArray) {
            this.oneOf = oneOf((JSONArray) oneOf, String.class);
        } else {
            this.oneOf = null;
        }
        this.constValue = input.getString("const");
        {
            Set<String> enumValues = null;
            Object property = input.get("enum");
            if (property instanceof Collection) {
                Collection enums = (Collection) property;
                enumValues = new LinkedHashSet<>(enums.size(), 1F);
                enumValues.addAll((Collection<String>) enums);
            } else if (property instanceof Object[]) {
                enumValues = input.getObject("enum", TypeReference.collectionType(LinkedHashSet.class, String.class));
            }
            this.enumValues = enumValues;
        }
        if (format == null) {
            formatValidator = null;
        } else {
            switch(format) {
                case "email":
                    formatValidator = StringSchema::isEmail;
                    break;
                case "ipv4":
                    formatValidator = TypeUtils::validateIPv4;
                    break;
                case "ipv6":
                    formatValidator = TypeUtils::validateIPv6;
                    break;
                case "uri":
                    formatValidator = url -> {
                        if (url == null || url.isEmpty()) {
                            return false;
                        }
                        try {
                            new URI(url);
                            return true;
                        } catch (URISyntaxException ignored) {
                            return false;
                        }
                    };
                    break;
                case "date-time":
                    formatValidator = DateUtils::isDate;
                    break;
                case "date":
                    formatValidator = DateUtils::isLocalDate;
                    break;
                case "time":
                    formatValidator = DateUtils::isLocalTime;
                    break;
                case "duration":
                    formatValidator = str -> {
                        if (str == null || str.isEmpty()) {
                            return false;
                        }
                        try {
                            Duration.parse(str);
                            return true;
                        } catch (DateTimeParseException ignored) {
                            return false;
                        }
                    };
                    break;
                case "uuid":
                    formatValidator = TypeUtils::isUUID;
                    break;
                default:
                    formatValidator = null;
                    break;
            }
        }
    }

    @Override
    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected ValidateResult validateInternal(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEmail(String email) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONObject toJSONObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
