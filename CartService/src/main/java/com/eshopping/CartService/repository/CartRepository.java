package com.eshopping.CartService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eshopping.CartService.entity.Cart;
import com.google.common.base.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {
    Cart findByCartId(int cartId);
    Optional<Cart> findByCustomerId(int customerId);
}

