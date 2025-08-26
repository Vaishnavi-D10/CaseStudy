package com.eshopping.CartService.resource;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.eshopping.CartService.DTO.CartDTO;
import com.eshopping.CartService.DTO.ItemDTO;
import com.eshopping.CartService.entity.Cart;
import com.eshopping.CartService.entity.Items;
import com.eshopping.CartService.service.CartService;

@RestController
@RequestMapping("/cart")
public class CartResource {

    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<String> addCart(@RequestBody Cart cart) {
        cartService.addCart(cart);
        return ResponseEntity.ok("Cart added successfully!");
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateCart(@RequestBody Cart cart) {
        cartService.updateCart(cart);
        return ResponseEntity.ok("Cart updated successfully!");
    }

    @PostMapping("/{cartId}/addItem")
    public ResponseEntity<Cart> addItemToCart(
            @PathVariable int cartId,
            @RequestParam int productId,
            @RequestParam int quantity
    ) {
        Cart updatedCart = cartService.addItemToCart(cartId, productId, quantity);
        return ResponseEntity.ok(updatedCart);
    }


    @GetMapping("/{cartId}")
    public ResponseEntity<Cart> getCartById(@PathVariable int cartId) {
        return ResponseEntity.ok(cartService.getCartById(cartId));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Cart>> getAllCarts() {
        return ResponseEntity.ok(cartService.getAllCarts());
    }

    @GetMapping("/total/{cartId}")
    public ResponseEntity<Double> getCartTotal(@PathVariable int cartId) {
        return ResponseEntity.ok(cartService.cartTotal(cartService.getCartById(cartId)));
    }
    
    @DeleteMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<String> removeItemFromCart(@PathVariable int cartId, @PathVariable int itemId) {
        cartService.removeItemFromCart(cartId, itemId);
        return ResponseEntity.ok("Item removed successfully");
    }
    
    @GetMapping("/by-customer/{customerId}")
    public ResponseEntity<CartDTO> getCartByCustomerId(@PathVariable int customerId) {
        Cart cart = cartService.getCartByCustomerId(customerId);

        CartDTO cartDTO = new CartDTO();
        cartDTO.setCartId(cart.getCartId());
        cartDTO.setCustomerId(cart.getCustomerId());
        cartDTO.setTotalPrice(cart.getTotalPrice());

        List<ItemDTO> itemDTOs = cart.getItems().stream().map(item -> {
            ItemDTO dto = new ItemDTO();
//            dto.setItemId(item.getItemId());
            dto.setProductId(item.getProductId());
            dto.setProductName(item.getProductName());
            dto.setPrice(item.getPrice());
            dto.setQuantity(item.getQuantity());
            return dto;
        }).toList();

        cartDTO.setItems(itemDTOs);

        return ResponseEntity.ok(cartDTO);
    }
    
}