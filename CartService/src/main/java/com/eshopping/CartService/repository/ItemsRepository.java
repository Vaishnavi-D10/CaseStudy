package com.eshopping.CartService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.eshopping.CartService.entity.Items;

@Repository
public interface ItemsRepository extends JpaRepository<Items, Integer> {

}
