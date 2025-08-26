package com.example.demo;

import com.eshopping.CartService.entity.Cart;
import com.eshopping.CartService.entity.Items;
import com.eshopping.CartService.exception.CartNotFoundException;
import com.eshopping.CartService.repository.CartRepository;
import com.eshopping.CartService.repository.ItemsRepository;
import com.eshopping.CartService.service.CartServiceImpl;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CartServiceImplTest {

    private CartRepository cartRepository;
    private CartServiceImpl cartServiceImpl;
    private ItemsRepository itemsRepository;

    @BeforeEach
    void setup() {
        cartRepository = mock(CartRepository.class);
        itemsRepository = mock(ItemsRepository.class);
        cartServiceImpl = new CartServiceImpl(cartRepository, itemsRepository);
    }

    @Test
    void testAddCart() {
        Cart cart = new Cart();
        cart.setCartId(2);
        cart.setItems(List.of(new Items("Mouse", 500.0, 1)));

        when(cartRepository.save(cart)).thenReturn(cart);

        cartServiceImpl.addCart(cart);
        verify(cartRepository, times(1)).save(cart); // verify it was called correctly
    }

    @Test
    void testGetCartById_Success() {
        Cart cart = new Cart();
        cart.setCartId(1);

        when(cartRepository.findById(1)).thenReturn(Optional.of(cart));

        assertEquals(cart, cartServiceImpl.getCartById(1));
    }

    @Test
    void testGetCartById_NotFound() {
        when(cartRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(CartNotFoundException.class, () -> {
            cartServiceImpl.getCartById(999);
        });
    }

//    @Test
//    void testRemoveItemFromCart_Success() {
//        Items item1 = new Items("Keyboard", 1000.0, 1);
//        item1.setId(1);
//        Items item2 = new Items("Headphones", 1500.0, 1);
//        item2.setId(2);
//
//        Cart cart = new Cart();
//        cart.setCartId(1);
//        cart.setItems(new ArrayList<>(List.of(item1, item2)));
//
//        when(cartRepository.findById(1)).thenReturn(Optional.of(cart));
//        when(cartRepository.save(any())).thenReturn(cart);
//
//        cartServiceImpl.removeItemFromCart(1, 2);
//
//        assertEquals(1, cart.getItems().size());
//        assertEquals("Keyboard", cart.getItems().get(0).getProductName());
//    }
}
