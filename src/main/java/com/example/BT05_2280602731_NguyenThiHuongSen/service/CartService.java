package com.example.BT05_2280602731_NguyenThiHuongSen.service;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.CartItem;

import java.util.Collection;

public interface CartService {
    void addToCart(Long bookId, int quantity);
    void updateQuantity(Long bookId, int quantity);
    void removeFromCart(Long bookId);
    void clearCart();
    Collection<CartItem> getCartItems();
    double getTotalAmount();
    int getTotalQuantity();
}