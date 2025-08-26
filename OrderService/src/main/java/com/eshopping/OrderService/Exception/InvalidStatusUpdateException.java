package com.eshopping.OrderService.Exception;

public class InvalidStatusUpdateException extends RuntimeException {

	private static final long serialVersionUID = 1L;
    public InvalidStatusUpdateException(String message) {
        super(message);
    }

    public InvalidStatusUpdateException(String message, Throwable cause) {
        super(message, cause);
    }
}