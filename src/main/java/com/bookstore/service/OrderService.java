package com.bookstore.service;

import com.bookstore.entity.Order;
import com.bookstore.entity.User;

import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order placeOrder(User user, String shippingAddress, String paymentMethod);
    List<Order> getOrdersByUser(User user);
    List<Order> getAllOrders();
    Optional<Order> getOrderById(Long id);
    void updateOrderStatus(Long id, String status);
}
