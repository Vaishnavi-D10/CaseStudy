/**
 * Exception thrown when there's a database operation failure
 */
package com.eshopping.CartService.exception;

public class DatabaseOperationException extends CartServiceException {
    
    private static final long serialVersionUID = 1L;
    
    public DatabaseOperationException(String message, Throwable cause) {
        super("Database operation failed: " + message, cause);
    }
}