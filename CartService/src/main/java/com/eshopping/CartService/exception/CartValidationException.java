/**
 * Exception thrown when there are validation errors with cart data
 */
package com.eshopping.CartService.exception;

public class CartValidationException extends CartServiceException {
    
    private static final long serialVersionUID = 1L;
    
    public CartValidationException(String message) {
        super(message);
    }
}