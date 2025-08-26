package com.eshopping.CartService.service;

import java.util.List;

import com.eshopping.CartService.entity.Cart;
import com.eshopping.CartService.entity.Items;

public interface CartService {
	Cart getCartById(int cartId);
	void updateCart(Cart cart);
    void addCart(Cart cart);
    List<Cart> getAllCarts();
    double cartTotal(Cart cart);
    public Cart addItemToCart(int cartId, int productId, int quantity);
	void removeItemFromCart(int cartId, int itemId);
	public Cart getCartByCustomerId(int customerId);
}
