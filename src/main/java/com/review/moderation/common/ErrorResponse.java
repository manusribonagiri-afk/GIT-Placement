package com.review.moderation.common.exceptions;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponse(
    LocalDateTime timestamp,
    int status,
    String error,
    String message,
    LocalDateTime timestamp,
    Map<String, String> validationErrors){
        
}