package com.eshopping.OrderService.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.eshopping.OrderService.entity.Address;
import com.eshopping.OrderService.entity.Orders;
import com.eshopping.OrderService.entity.Product;
import com.eshopping.OrderService.DTO.CartDTO;
import com.eshopping.OrderService.DTO.ItemDTO;
import com.eshopping.OrderService.Exception.*;
import com.eshopping.OrderService.client.CartClient;
import com.eshopping.OrderService.client.WalletClient;
import com.eshopping.OrderService.repository.AddressRepository;
import com.eshopping.OrderService.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private CartClient cartClient;
    
    @Autowired
    private WalletClient walletClient;


	@Override
	public CartDTO getCartById(int customerId) {
	    return cartClient.getCartByCustomerId(customerId);
	}
    
	
    @Override
    public List<Orders> getAllOrders() {
        List<Orders> orders = orderRepository.findAll();
        if (orders.isEmpty()) {
            throw new EmptyOrderListException("No orders available.");
        }
        return orders;
    }

    @Override
    public Optional<Orders> getOrderById(int orderId) {
        Optional<Orders> order = orderRepository.findById(orderId);
        if (order.isEmpty()) {
            throw new OrderNotFoundException("Order ID " + orderId + " not found.");
        }
        return order;
    }

    @Override
    public List<Orders> getOrderByCustomerId(int customerId) {
        List<Orders> orders = orderRepository.findByCustomerId(customerId);
        if (orders.isEmpty()) {
            throw new OrderNotFoundException("No orders found for customer ID " + customerId);
        }
        return orders;
    }

    @Override
    public void placeOrder(Orders order) {
    	// Fetch cart for customer
        CartDTO cart = cartClient.getCartByCustomerId(order.getCustomerId());
        if (cart == null || cart.getItems().isEmpty()) {
            throw new InvalidOrderRequestException("Cart is empty or not found for customer ID: " + order.getCustomerId());
        }

        // Set order metadata
        order.setOrderDate(LocalDate.now());
        order.setAmountPaid(cart.getTotalPrice());
        order.setOrderStatus("Pending");
        order.setQuantity(cart.getItems().stream().mapToInt(i -> i.getQuantity()).sum());

        // Save address
        Address managedAddress = addressRepository.save(order.getAddress());
        order.setAddress(managedAddress);

        // Save order
        orderRepository.save(order);
    }

    @Override
    public String changeStatus(String status, int orderId) {
        Orders order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order ID " + orderId + " not found."));

        if (status == null || status.isBlank()) {
            throw new InvalidStatusUpdateException("Order status cannot be null or blank.");
        }

        order.setOrderStatus(status);
        orderRepository.save(order);
        return "Order status updated successfully.";
    }

    @Override
    public void deleteOrder(int orderId) {
        if (!orderRepository.existsById(orderId)) {
            throw new OrderNotFoundException("Order ID " + orderId + " not found.");
        }
        orderRepository.deleteById(orderId);
    }

    @Override
    public void storeAddress(Address address) {
        if (address == null || address.getCity() == null) {
            throw new AddressNotFoundException("Address is incomplete or invalid.");
        }
        addressRepository.save(address);
    }

    @Override
    public List<Address> getAddressByCustomerId(int customerId) {
        List<Address> addresses = addressRepository.findByCustomerId(customerId);
        if (addresses.isEmpty()) {
            throw new AddressNotFoundException("No addresses found for customer ID " + customerId);
        }
        return addresses;
    }

    @Override
    public List<Address> getAllAddress() {
        return addressRepository.findAll();
    }

    @Override
    public void onlinePayment(Orders order) {
        if (order == null) {
            throw new InvalidOrderRequestException("Cannot process null order.");
        }

        order.setModeOfPayment("Online");
        order.setOrderStatus("Paid");
        orderRepository.save(order);
    }
    
    @Override
    public String placeOrderFromCart(int customerId) {
        CartDTO cart = cartClient.getCartByCustomerId(customerId);

        if (cart == null || cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty or not found for customerId: " + customerId);
        }

        for (ItemDTO item : cart.getItems()) {
            double amount = item.getPrice() * item.getQuantity();

            // Call WalletService to deduct the amount
            ResponseEntity<Boolean> response = walletClient.deductAmount((long) customerId, amount);

            if (!response.getStatusCode().is2xxSuccessful() || Boolean.FALSE.equals(response.getBody())) {
                throw new RuntimeException("Payment failed for item: " + item.getProductName());
            }

            Orders newOrder = new Orders();
            newOrder.setCustomerId(customerId);
            newOrder.setAmountPaid(amount);
            newOrder.setOrderStatus("PLACED");
            newOrder.setOrderDate(LocalDate.now());
            newOrder.setQuantity(item.getQuantity());

            Product product = new Product();
            product.setProductId(item.getProductId());
            product.setProductName(item.getProductName());

            newOrder.setProduct(product);

            orderRepository.save(newOrder);
        }

        return "Orders placed and payments processed successfully for each cart item!";
    }




}
