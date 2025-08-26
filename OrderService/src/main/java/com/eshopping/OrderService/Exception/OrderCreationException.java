package com.eshopping.OrderService.Exception;

public class OrderCreationException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public OrderCreationException(String message) {
        super(message);
    }
}
