package com.ecommerce.commons.exception;

import com.ecommerce.commons.constant.ErrorCodes;

/**
 * RESOURCE NOT FOUND EXCEPTION
 * ============================
 * When something doesn't exist
 *
 * Examples:
 * - Order ID doesn't exist
 * - Product SKU not found
 * - User ID invalid
 */
public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(String resourceType, String resourceId) {
        super(
                ErrorCodes.ORDER_NOT_FOUND, // Will be dynamic in actual service
                String.format("%s not found with ID: %s", resourceType, resourceId)
        );
    }
}