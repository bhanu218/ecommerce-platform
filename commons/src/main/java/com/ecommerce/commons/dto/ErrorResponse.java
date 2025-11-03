package com.ecommerce.commons.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * ERROR RESPONSE
 * ==============
 * Standard error response format for ALL services
 *
 * EXAMPLE:
 * --------
 * {
 *   "timestamp": "2024-01-15T10:30:00Z",
 *   "errorCode": "ERR_2000",
 *   "message": "Order not found with ID: order-789",
 *   "path": "/api/v1/orders/order-789"
 * }
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {

    private Instant timestamp = Instant.now();
    private String errorCode;
    private String message;
    private String path;           // API endpoint that failed
    private String traceId;        // For distributed tracing

    public static ErrorResponse of(String errorCode, String message, String path) {
        return ErrorResponse.builder()
                .timestamp(Instant.now())
                .errorCode(errorCode)
                .message(message)
                .path(path)
                .build();
    }
}