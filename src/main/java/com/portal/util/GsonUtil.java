package com.portal.util;

import com.google.gson.Gson;

import com.google.gson.GsonBuilder;

import java.time.LocalDateTime;

public final class GsonUtil {


    private static final Gson GSON =
            new GsonBuilder()

                    // Support LocalDateTime serialization
                    .registerTypeAdapter(
                            LocalDateTime.class,
                            new LocalDateTimeAdapter()
                    )

                    .setPrettyPrinting()

                    .create();



    private GsonUtil() {
        // Prevent object creation
    }



    /**
     * Convert Java Object to JSON
     *
     * @param object Java object
     * @return JSON string
     */
    public static String toJson(Object object) {

        return GSON.toJson(object);

    }




    /**
     * Convert JSON to Java Object
     *
     * @param json JSON string
     * @param classType target class
     * @return Java object
     */
    public static <T> T fromJson(
            String json,
            Class<T> classType
    ) {

        return GSON.fromJson(
                json,
                classType
        );

    }



    public static Gson getGson() {

        return GSON;

    }

}