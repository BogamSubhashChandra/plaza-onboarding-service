package com.example.plaza.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;

public final class JsonUtil {

    private static final ObjectMapper mapper =
            JsonMapper.builder()
                    .findAndAddModules()
                    .build();

    private JsonUtil() {
        // utility class
    }

    public static String toJson(Object obj) {
        try {
            return mapper.writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert object to JSON", e);
        }
    }
}
