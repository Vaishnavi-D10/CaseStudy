package com.eshopping.UserProfileService.exception;

public class EmptyUserProfileListException extends RuntimeException {
    public EmptyUserProfileListException(String message) {
        super(message);
    }
}