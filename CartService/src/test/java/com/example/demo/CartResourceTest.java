package com.example.demo;

import com.eshopping.CartService.entity.Cart;
import com.eshopping.CartService.entity.Items;
import com.eshopping.CartService.exception.CartNotFoundException;
import com.eshopping.CartService.resource.CartResource;
import com.eshopping.CartService.service.CartService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class CartResourceTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CartService cartService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddCart_Success() throws Exception {
        Cart cart = new Cart();
        cart.setCartId(1);
        cart.setItems(List.of(new Items("Pen", 10.0, 1)));

        mockMvc.perform(post("/cart/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cart)))
                .andExpect(status().isOk())
                .andExpect(content().string("Cart added successfully!"));
    }

    @Test
    void testGetCartById_Success() throws Exception {
        Cart cart = new Cart();
        cart.setCartId(1);
        cart.setItems(List.of(new Items("Book", 50.0, 2)));

        when(cartService.getCartById(1)).thenReturn(cart);

        mockMvc.perform(get("/cart/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cartId").value(1));
    }

    @Test
    void testGetCartById_NotFound() throws Exception {
        when(cartService.getCartById(999)).thenThrow(new CartNotFoundException(999));

        mockMvc.perform(get("/cart/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Cart not found with ID: 999"));
    }

    @Test
    void testRemoveItem_Success() throws Exception {
        doNothing().when(cartService).removeItemFromCart(1, 101);

        mockMvc.perform(delete("/cart/1/items/101"))
                .andExpect(status().isOk())
                .andExpect(content().string("Item removed successfully"));
    }

//    @Test
//    void testRemoveItem_NotFound() throws Exception {
//        doThrow(new RuntimeException("Item not found with ID: 404"))
//                .when(cartService).removeItemFromCart(1, 404);
//
//        mockMvc.perform(delete("/cart/1/items/404"))
//                .andExpect(status().isInternalServerError())
//                .andExpect(content().string("Item not found with ID: 404"));
//    }
}
