package com.ecommerce.commons.exception;

import lombok.Getter;

/**
 * BUSINESS EXCEPTION
 * ==================
 * For expected business errors
 *
 * Examples:
 * - Order not found
 * - Insufficient stock
 * - Payment failed
 *
 * NOT for:
 * - NullPointerException (code bug)
 * - Database connection error (infrastructure issue)
 */

@Getter
public class BusinessException extends RuntimeException {

    private final String errorCode;
    private final String message;

    public BusinessException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
        this.message = message;
    }

    public BusinessException(String errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.message = message;
    }
}