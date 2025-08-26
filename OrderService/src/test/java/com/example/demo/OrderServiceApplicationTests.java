package com.example.demo;

import com.eshopping.OrderService.entity.Address;
import com.eshopping.OrderService.entity.Orders;
import com.eshopping.OrderService.entity.Product;
import com.eshopping.OrderService.resource.OrderResource;
import com.eshopping.OrderService.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
class OrderServiceApplicationTests {

	@Mock
	private OrderService orderService;

	@InjectMocks
	private OrderResource orderResource;

	private Orders order;
	private Address address;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		address = new Address(1, "John Doe", "1234567890", "A-101", "CityX", "StateX", "123456");
		Product product = new Product(1, "Product1");

		order = new Orders(1, LocalDate.now(), 1001, 500.0, "Credit Card", "Placed", 2, address, product);
	}

	@Test
	void contextLoads() {
	}

	@Test
	void testGetAllOrders() {
		when(orderService.getAllOrders()).thenReturn(Collections.singletonList(order));

		List<Orders> result = orderResource.getAllOrders();

		assertEquals(1, result.size());
		assertEquals(1001, result.get(0).getCustomerId());
		verify(orderService, times(1)).getAllOrders();
	}

	@Test
	void testGetAllAddress() {
		when(orderService.getAllAddress()).thenReturn(Collections.singletonList(address));

		List<Address> result = orderResource.getAllAddress();

		assertEquals("John Doe", result.get(0).getFullName());
		verify(orderService, times(1)).getAllAddress();
	}

	@Test
	void testGetOrderByCustomerId() {
		when(orderService.getOrderByCustomerId(1001)).thenReturn(Collections.singletonList(order));

		List<Orders> result = orderResource.getOrderByCustomerId(1001);

		assertEquals(1, result.size());
		assertEquals("Credit Card", result.get(0).getModeOfPayment());
	}

	@Test
	void testGetAddressByCustomerId() {
		when(orderService.getAddressByCustomerId(1)).thenReturn(Collections.singletonList(address));

		List<Address> result = orderResource.getAddressByCustomerId(1);

		assertEquals("CityX", result.get(0).getCity());
	}

	@Test
	void testFindMAXByOrderId() {
		Orders order2 = new Orders(2, LocalDate.now(), 1002, 1000.0, "Cash", "Shipped", 1, address, null);
		when(orderService.getAllOrders()).thenReturn(Arrays.asList(order, order2));

		Orders result = orderResource.findMAXByOrderId();

		assertEquals(2, result.getOrderId());
	}

	@Test
	void testPlaceOrder() {
		doNothing().when(orderService).placeOrder(any());

		ResponseEntity<String> response = orderResource.placeOrder(order);

		assertEquals("Order placed successfully", response.getBody());
	}

	@Test
	void testOnlinePayment() {
		doNothing().when(orderService).onlinePayment(any());

		ResponseEntity<String> response = orderResource.onlinePayment(order);

		assertEquals("Payment processed successfully", response.getBody());
	}

	@Test
	void testStoreAddress() {
		doNothing().when(orderService).storeAddress(any());

		ResponseEntity<String> response = orderResource.storeAddress(address);

		assertEquals("Address stored successfully", response.getBody());
	}

	@Test
	void testChangeOrderStatus() {
		when(orderService.changeStatus("Delivered", 1)).thenReturn("Status updated successfully");

		ResponseEntity<String> response = orderResource.changeOrderStatus("Delivered", 1);

		assertEquals("Status updated successfully", response.getBody());
	}

	@Test
	void testDeleteOrder() {
		doNothing().when(orderService).deleteOrder(1);

		ResponseEntity<String> response = orderResource.deleteOrder(1);

		assertEquals("Order deleted successfully", response.getBody());
		verify(orderService, times(1)).deleteOrder(1);
	}
	
	
	

	@Test
	void testPlaceOrderThrowsRuntimeException() {
		doThrow(new RuntimeException("Internal server error")).when(orderService).placeOrder(any());

		RuntimeException exception = assertThrows(RuntimeException.class, () -> {
			orderResource.placeOrder(order);
		});

		assertEquals("Internal server error", exception.getMessage());
	}

	@Test
	void testDeleteOrderThrowsIllegalArgumentException() {
		doThrow(new IllegalArgumentException("Invalid order ID")).when(orderService).deleteOrder(-1);

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			orderResource.deleteOrder(-1);
		});

		assertEquals("Invalid order ID", exception.getMessage());
	}

}
