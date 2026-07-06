package com.marchub.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Generic { success, message, user/data } wrapper —
// matches the shape your frontend already expects: result.success, result.user, result.message
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse {
    private boolean success;
    private String message;
    private Object data;   // holds "user" or "enrollments" depending on endpoint

    public static ApiResponse ok(Object data) {
        return new ApiResponse(true, null, data);
    }

    public static ApiResponse ok(String message, Object data) {
        return new ApiResponse(true, message, data);
    }

    public static ApiResponse fail(String message) {
        return new ApiResponse(false, message, null);
    }
}