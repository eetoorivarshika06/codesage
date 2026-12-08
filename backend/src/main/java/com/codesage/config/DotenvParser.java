package com.codesage.config;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Small .env reader. Real operating-system variables are applied separately
 * and always win; this class only turns file text into key/value pairs.
 */
public final class DotenvParser {

    private DotenvParser() {
    }

    public static Map<String, String> parse(String content) {
        Map<String, String> values = new LinkedHashMap<>();
        if (content == null || content.isEmpty()) {
            return values;
        }

        String normalized = content.startsWith("\uFEFF") ? content.substring(1) : content;
        for (String rawLine : normalized.split("\\R")) {
            String line = rawLine.trim();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            if (line.startsWith("export ")) {
                line = line.substring("export ".length()).trim();
            }

            int separator = line.indexOf('=');
            if (separator <= 0) {
                continue;
            }

            String key = line.substring(0, separator).trim();
            String value = stripQuotes(line.substring(separator + 1).trim());
            values.put(key, value);
        }
        return values;
    }

    private static String stripQuotes(String value) {
        if (value.length() >= 2) {
            char first = value.charAt(0);
            char last = value.charAt(value.length() - 1);
            if ((first == '"' && last == '"') || (first == '\'' && last == '\'')) {
                return value.substring(1, value.length() - 1);
            }
        }
        return value;
    }
}
