package com.eshopping.OrderService.Exception;

public class OrderServiceCommunicationException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public OrderServiceCommunicationException(String message) {
        super(message);
    }
}