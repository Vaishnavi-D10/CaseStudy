package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.eshopping.WalletService.exception.*;
import com.eshopping.WalletService.exception.GlobalExceptionHandler;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class WalletResourceTests {

    private final GlobalExceptionHandler exceptionHandler = new GlobalExceptionHandler();

    @Test
    public void testHandleWalletNotFound() {
        WalletNotFoundException ex = new WalletNotFoundException("Wallet not found");
        ResponseEntity<Map<String, Object>> response = exceptionHandler.handleWalletNotFound(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Wallet not found", response.getBody().get("message"));
        assertEquals(404, response.getBody().get("status"));
    }

    @Test
    public void testHandleInsufficientBalance() {
        InsufficientBalanceException ex = new InsufficientBalanceException("Insufficient balance");
        ResponseEntity<Map<String, Object>> response = exceptionHandler.handleInsufficientBalance(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Insufficient balance", response.getBody().get("message"));
        assertEquals(400, response.getBody().get("status"));
    }

    @Test
    public void testHandleInvalidAmount() {
        InvalidAmountException ex = new InvalidAmountException("Invalid amount");
        ResponseEntity<Map<String, Object>> response = exceptionHandler.handleInvalidAmount(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid amount", response.getBody().get("message"));
        assertEquals(400, response.getBody().get("status"));
    }

    @Test
    public void testHandleStatementNotFound() {
        StatementNotFoundException ex = new StatementNotFoundException("Statement not found");
        ResponseEntity<Map<String, Object>> response = exceptionHandler.handleStatementNotFound(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Statement not found", response.getBody().get("message"));
        assertEquals(404, response.getBody().get("status"));
    }

    @Test
    public void testHandleGeneralException() {
        Exception ex = new Exception("Something went wrong");
        ResponseEntity<Map<String, Object>> response = exceptionHandler.handleGeneral(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertTrue(response.getBody().get("message").toString().contains("Something went wrong"));
        assertEquals(500, response.getBody().get("status"));
    }
}