package com.ecommerce.commons.constant;

/**
 * ERROR CODES
 * ===========
 * Standard error codes for the entire system
 *
 * FORMAT: DOMAIN_ERROR_TYPE
 * Examples:
 * - ORDER_NOT_FOUND
 * - PAYMENT_FAILED
 * - INSUFFICIENT_STOCK
 */
public final class ErrorCodes {

    private ErrorCodes() {
        throw new UnsupportedOperationException("This is a utility class");
    }

    // ==========================================
    // GENERAL ERRORS (1000-1999)
    // ==========================================
    public static final String INTERNAL_SERVER_ERROR = "ERR_1000";
    public static final String VALIDATION_ERROR = "ERR_1001";
    public static final String UNAUTHORIZED = "ERR_1002";
    public static final String FORBIDDEN = "ERR_1003";

    // ==========================================
    // ORDER ERRORS (2000-2999)
    // ==========================================
    public static final String ORDER_NOT_FOUND = "ERR_2000";
    public static final String ORDER_ALREADY_CONFIRMED = "ERR_2001";
    public static final String ORDER_CANNOT_BE_CANCELLED = "ERR_2002";

    // ==========================================
    // PAYMENT ERRORS (3000-3999)
    // ==========================================
    public static final String PAYMENT_FAILED = "ERR_3000";
    public static final String INSUFFICIENT_FUNDS = "ERR_3001";
    public static final String INVALID_CARD = "ERR_3002";
    public static final String PAYMENT_GATEWAY_ERROR = "ERR_3003";

    // ==========================================
    // INVENTORY ERRORS (4000-4999)
    // ==========================================
    public static final String INSUFFICIENT_STOCK = "ERR_4000";
    public static final String PRODUCT_NOT_FOUND = "ERR_4001";
    public static final String RESERVATION_EXPIRED = "ERR_4002";

    // ==========================================
    // USER ERRORS (5000-5999)
    // ==========================================
    public static final String USER_NOT_FOUND = "ERR_5000";
    public static final String EMAIL_ALREADY_EXISTS = "ERR_5001";
    public static final String INVALID_CREDENTIALS = "ERR_5002";
}