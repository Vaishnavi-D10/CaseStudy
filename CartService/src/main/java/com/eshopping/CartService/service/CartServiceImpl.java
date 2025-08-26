package com.eshopping.CartService.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eshopping.CartService.DTO.ProductDTO;
import com.eshopping.CartService.client.ProductClient;
import com.eshopping.CartService.entity.Cart;
import com.eshopping.CartService.entity.Items;
import com.eshopping.CartService.exception.CartNotFoundException;
import com.eshopping.CartService.exception.CartValidationException;
import com.eshopping.CartService.exception.DatabaseOperationException;
import com.eshopping.CartService.exception.ItemException;
import com.eshopping.CartService.exception.ItemNotFoundException;
import com.eshopping.CartService.exception.ProductNotFoundException;
import com.eshopping.CartService.repository.CartRepository;
import com.eshopping.CartService.repository.ItemsRepository;
import com.google.common.base.Optional;

import jakarta.transaction.Transactional;

@Service
public class CartServiceImpl implements CartService{
	
	@Autowired
    private CartRepository cartRepository;
	
	@Autowired
    private ItemsRepository itemsRepository;
	
	 @Autowired
	 private ProductClient productClient;
	
	public CartServiceImpl(CartRepository cartRepository, ItemsRepository itemsRepository) {
	    this.cartRepository = cartRepository;
	    this.itemsRepository = itemsRepository;
	}


	@Override
	public Cart getCartById(int cartId) {
	    return cartRepository.findById(cartId)
	        .orElseThrow(() -> new CartNotFoundException(cartId));
	}

	@Override
	@Transactional
	public void updateCart(Cart cart) {
	    try {
	    	calculateTotalPrice(cart);
	        cartRepository.save(cart);
	    } catch (Exception e) {
	        throw new DatabaseOperationException("Failed to update cart in DB", e);
	    }
	}


    @Override
    @Transactional
    public void addCart(Cart cart) {
        if (cart == null || cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new CartValidationException("Cart or items cannot be null/empty");
        }
        for (Items item : cart.getItems()) {
            item.setCart(cart);  // Link item to cart
        }
        calculateTotalPrice(cart);
        cartRepository.save(cart);
    }

    

    @Override
    public List<Cart> getAllCarts() {
        return cartRepository.findAll();
    }
    
    

    @Override
    public double cartTotal(Cart cart) {
    	return cart.getItems().stream().mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();    
    }
    
    @Transactional
    public Cart addItemToCart(int cartId, int productId, int quantity) {
        // 1. Get Product details
        ProductDTO product;
        try {
            product = productClient.getProductById(productId).getBody();
        } catch (Exception e) {
            throw new ProductNotFoundException("Product not found or service unavailable");
        }

        if (product == null) {
            throw new ProductNotFoundException("Product with ID " + productId + " not found.");
        }

        // 2. Check cart exists
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new CartNotFoundException(cartId));

        // 3. Create and save Item
        Items item = new Items();
        item.setProductId(productId);
        item.setProductName(product.getProductName());
        item.setPrice(product.getPrice());
        item.setQuantity(quantity);
        item.setCart(cart);

        itemsRepository.save(item);
        cart.getItems().add(item);

        // 💡 Add this line to update total price
        calculateTotalPrice(cart);

        return cartRepository.save(cart);
    }
    
    @Transactional
    public void removeItemFromCart(int cartId, int itemId) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new CartNotFoundException(cartId));

        Items item = itemsRepository.findById(itemId)
                .orElseThrow(() -> new ItemNotFoundException("Item not found with ID: " + itemId));

        itemsRepository.delete(item);
        calculateTotalPrice(cart);
        cartRepository.save(cart);
    }



	private void calculateTotalPrice(Cart cart) {
		double totalPrice = cart.getItems().stream().mapToDouble(item -> item.getPrice() * item.getQuantity()).sum();
		// ✅ Use BigDecimal for accurate rounding
	    BigDecimal roundedTotal = BigDecimal.valueOf(totalPrice)
	            .setScale(2, RoundingMode.HALF_UP);

	    cart.setTotalPrice(roundedTotal.doubleValue());
	}
	
	@Override
	public Cart getCartByCustomerId(int customerId) {
	    Optional<Cart> optionalCart = cartRepository.findByCustomerId(customerId);
	    if (optionalCart.isPresent()) {
	        return optionalCart.get();
	    } else {
	        throw new RuntimeException("Cart not found for customerId: " + customerId);
	    }
	}

	
}
