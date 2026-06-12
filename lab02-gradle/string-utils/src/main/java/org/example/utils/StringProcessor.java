package org.example.utils;

import org.apache.commons.lang3.StringUtils;

public class StringProcessor {

    public String process(String input) {
        if (input == null || input.isBlank()) {
            return "";
        }
        String trimmed = StringUtils.trim(input);
        return StringUtils.capitalize(StringUtils.reverse(trimmed));
    }
}
