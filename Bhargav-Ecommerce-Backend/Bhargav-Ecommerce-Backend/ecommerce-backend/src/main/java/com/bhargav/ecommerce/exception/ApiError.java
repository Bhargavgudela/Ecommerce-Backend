package com.bhargav.ecommerce.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ApiError(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        Map<String, String> validationErrors
) {

    public static ApiError of(
            int status,
            String error,
            String message,
            Map<String, String> validationErrors) {

        return new ApiError(
                LocalDateTime.now(),
                status,
                error,
                message,
                validationErrors
        );
    }
}
