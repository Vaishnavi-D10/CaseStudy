/**
 * Base exception class for all custom exceptions in the Cart Service
 */

package com.eshopping.CartService.exception;

public class CartServiceException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;

    public CartServiceException(String message) {
        super(message);
    }
    
    public CartServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}