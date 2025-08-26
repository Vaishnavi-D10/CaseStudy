/**
 * Exception thrown when an item is not found in the database
 */
package com.eshopping.CartService.exception;

public class ItemNotFoundException extends ItemException {
    
    private static final long serialVersionUID = 1L;
    
    public ItemNotFoundException(int itemId) {
        super("Item not found with ID: " + itemId);
    }
    public ItemNotFoundException(String message) {
        super(message);
    }
}