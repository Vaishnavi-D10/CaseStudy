package com.eshopping.OrderService.service;

import java.util.List;
import java.util.Optional;

import com.eshopping.OrderService.DTO.CartDTO;
import com.eshopping.OrderService.entity.Address;
import com.eshopping.OrderService.entity.Orders;

import jakarta.persistence.criteria.Order;

public interface OrderService {
	List<Orders> getAllOrders();
    Optional<Orders> getOrderById(int orderId);
    List<Orders> getOrderByCustomerId(int customerId);
    void placeOrder(Orders order);
    void onlinePayment(Orders order);
    String changeStatus(String status, int orderId);
    void deleteOrder(int orderId);
    void storeAddress(Address address);
    List<Address> getAddressByCustomerId(int customerId);
    List<Address> getAllAddress();
    public CartDTO getCartById(int customerId);
    public String placeOrderFromCart(int customerId);
}
