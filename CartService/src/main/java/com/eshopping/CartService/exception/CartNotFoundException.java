/**
 * Exception thrown when a cart is not found in the database
 */

package com.eshopping.CartService.exception;

public class CartNotFoundException extends CartServiceException {
    
    private static final long serialVersionUID = 1L;
    
    public CartNotFoundException(int cartId) {
        super("Cart not found with ID: " + cartId);
    }
}