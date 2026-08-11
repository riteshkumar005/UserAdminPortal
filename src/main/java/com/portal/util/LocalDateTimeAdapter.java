
package com.portal.util;

import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;

public class LocalDateTimeAdapter
        implements JsonSerializer<LocalDateTime>, JsonDeserializer<LocalDateTime> {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public JsonElement serialize(
            LocalDateTime dateTime,
            Type type,
            JsonSerializationContext context) {

        return new com.google.gson.JsonPrimitive(
                dateTime.format(FORMATTER)
        );
    }

    @Override
    public LocalDateTime deserialize(
            JsonElement json,
            Type type,
            JsonDeserializationContext context)
            throws JsonParseException {

        return LocalDateTime.parse(
                json.getAsString(),
                FORMATTER
        );
    }
}

