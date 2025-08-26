/**
 * Exception thrown when there are issues with cart items
 */
package com.eshopping.CartService.exception;

public class ItemException extends CartServiceException {
    
    private static final long serialVersionUID = 1L;
    
    public ItemException(String message) {
        super(message);
    }
}