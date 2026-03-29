package com.example.BT05_2280602731_NguyenThiHuongSen.service;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Order;

import java.util.List;

public interface OrderService {
    void checkout(String username);
    List<Order> getOrdersByUsername(String username);
    List<Order> getAllOrders();
    void cancelOrder(Long orderId, String username);
    void confirmOrder(Long orderId);
    void adminCancelOrder(Long orderId);
}