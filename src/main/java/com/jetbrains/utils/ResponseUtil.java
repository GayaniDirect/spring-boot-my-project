package com.jetbrains.utils;


import com.jetbrains.common.CommonResponse;

public class ResponseUtil {

    // Success response (200)
    public static <T> CommonResponse<T> success(T data, String message) {
        return new CommonResponse<>(200, message, data);
    }

    // Created response (201)
    public static <T> CommonResponse<T> created(T data, String message) {
        return new CommonResponse<>(201, message, data);
    }

    // Error response (500)
    public static <T> CommonResponse<T> error(String message) {
        return new CommonResponse<>(500, message, null);
    }
}