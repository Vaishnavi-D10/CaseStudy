package com.eshopping.OrderService.resource;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eshopping.OrderService.entity.Address;
import com.eshopping.OrderService.entity.Orders;
import com.eshopping.OrderService.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderResource {
    
	@Autowired
    private OrderService orderService;

    @GetMapping
    public List<Orders> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/addresses")
    public List<Address> getAllAddress() {
        return orderService.getAllAddress();
    }

    @GetMapping("/customer/{customerId}")
    public List<Orders> getOrderByCustomerId(@PathVariable int customerId) {
        return orderService.getOrderByCustomerId(customerId);
    }

    @GetMapping("/customer/{customerId}/addresses")
    public List<Address> getAddressByCustomerId(@PathVariable int customerId) {
        return orderService.getAddressByCustomerId(customerId);
    }

    @GetMapping("/max-order")
    public Orders findMAXByOrderId() {
        return orderService.getAllOrders().stream()
                .max((o1, o2) -> Integer.compare(o1.getOrderId(), o2.getOrderId()))
                .orElse(null);
    }

    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody Orders order) {
        orderService.placeOrder(order);
        return ResponseEntity.ok("Order placed successfully");
    }

    @PostMapping("/online-payment")
    public ResponseEntity<String> onlinePayment(@RequestBody Orders order) {
        orderService.onlinePayment(order);
        return ResponseEntity.ok("Payment processed successfully");
    }

    @PostMapping("/store-address")
    public ResponseEntity<String> storeAddress(@RequestBody Address address) {
        orderService.storeAddress(address);
        return ResponseEntity.ok("Address stored successfully");
    }

    @PutMapping("/change-status/{orderId}/{status}")
    public ResponseEntity<String> changeOrderStatus(@PathVariable String status, @PathVariable int orderId) {
        String response = orderService.changeStatus(status, orderId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<String> deleteOrder(@PathVariable int orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.ok("Order deleted successfully");
    }

    @PostMapping("/from-cart/{customerId}")
    public ResponseEntity<String> placeOrderFromCart(@PathVariable int customerId) {
        return ResponseEntity.ok(orderService.placeOrderFromCart(customerId));
    }
}

