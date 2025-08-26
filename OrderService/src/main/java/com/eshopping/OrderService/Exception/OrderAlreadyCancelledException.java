package com.eshopping.OrderService.Exception;

public class OrderAlreadyCancelledException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public OrderAlreadyCancelledException(String message) {
        super(message);
    }
}
