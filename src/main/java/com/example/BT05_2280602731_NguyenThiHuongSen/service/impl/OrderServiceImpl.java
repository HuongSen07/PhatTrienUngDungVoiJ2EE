package com.example.BT05_2280602731_NguyenThiHuongSen.service.impl;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.CartItem;
import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Order;
import com.example.BT05_2280602731_NguyenThiHuongSen.entity.OrderDetail;
import com.example.BT05_2280602731_NguyenThiHuongSen.entity.OrderStatus;
import com.example.BT05_2280602731_NguyenThiHuongSen.repository.OrderRepository;
import com.example.BT05_2280602731_NguyenThiHuongSen.service.CartService;
import com.example.BT05_2280602731_NguyenThiHuongSen.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final CartService cartService;
    private final OrderRepository orderRepository;

    public OrderServiceImpl(CartService cartService, OrderRepository orderRepository) {
        this.cartService = cartService;
        this.orderRepository = orderRepository;
    }

    @Override
    @Transactional
    public void checkout(String username) {
        if (cartService.getCartItems().isEmpty()) {
            return;
        }

        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(cartService.getTotalAmount());
        order.setStatus(OrderStatus.PENDING);
        order.setUsername(username);

        for (CartItem item : cartService.getCartItems()) {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            detail.setBook(item.getBook());
            detail.setPrice(item.getBook().getPrice());
            detail.setQuantity(item.getQuantity());
            detail.setAmount(item.getTotalPrice());

            order.getOrderDetails().add(detail);
        }

        orderRepository.save(order);
        cartService.clearCart();
    }

    @Override
    public List<Order> getOrdersByUsername(String username) {
        return orderRepository.findByUsernameOrderByIdDesc(username);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByIdDesc();
    }

    @Override
    public void cancelOrder(Long orderId, String username) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) {
            return;
        }

        if (!order.getUsername().equals(username)) {
            return;
        }

        if (order.getStatus() == OrderStatus.PENDING) {
            order.setStatus(OrderStatus.CANCELLED);
            orderRepository.save(order);
        }
    }

    @Override
    public void confirmOrder(Long orderId) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) {
            return;
        }

        if (order.getStatus() == OrderStatus.PENDING) {
            order.setStatus(OrderStatus.CONFIRMED);
            orderRepository.save(order);
        }
    }

    @Override
    public void adminCancelOrder(Long orderId) {
        Order order = orderRepository.findById(orderId).orElse(null);
        if (order == null) {
            return;
        }

        if (order.getStatus() == OrderStatus.PENDING) {
            order.setStatus(OrderStatus.CANCELLED);
            orderRepository.save(order);
        }
    }
}