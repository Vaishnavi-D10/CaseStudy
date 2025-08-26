// GlobalExceptionHandlerTest.java

package com.eshopping.main;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;

import com.eshopping.productservice.exception.GlobalExceptionHandler;
import com.eshopping.productservice.exception.*;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void testHandleProductNotFound() {
        ProductNotFoundException ex = new ProductNotFoundException("Not found");
        ResponseEntity<String> response = handler.handleProductNotFound(ex);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Not found", response.getBody());
    }

    @Test
    void testHandleProductAlreadyExists() {
        ProductAlreadyExistsException ex = new ProductAlreadyExistsException("Already exists");
        ResponseEntity<String> response = handler.handleProductAlreadyExists(ex);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    void testHandleInvalidData() {
        InvalidProductDataException ex = new InvalidProductDataException("Invalid data");
        ResponseEntity<String> response = handler.handleInvalidData(ex);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    void testHandleDeleteError() {
        ProductDeletionException ex = new ProductDeletionException("Delete failed");
        ResponseEntity<String> response = handler.handleDeleteError(ex);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    void testHandleJsonParseError() {
        HttpMessageNotReadableException ex = new HttpMessageNotReadableException("Malformed JSON");
        ResponseEntity<String> response = handler.handleJsonParseError(ex);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertTrue(response.getBody().contains("Malformed JSON"));
    }

    @Test
    void testHandleOtherExceptions() {
        Exception ex = new Exception("Something went wrong");
        ResponseEntity<String> response = handler.handleOtherExceptions(ex);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}