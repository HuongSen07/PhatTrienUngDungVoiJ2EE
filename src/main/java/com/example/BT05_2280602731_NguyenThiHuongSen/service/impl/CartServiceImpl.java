package com.example.BT05_2280602731_NguyenThiHuongSen.service.impl;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Book;
import com.example.BT05_2280602731_NguyenThiHuongSen.entity.CartItem;
import com.example.BT05_2280602731_NguyenThiHuongSen.service.BookService;
import com.example.BT05_2280602731_NguyenThiHuongSen.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class CartServiceImpl implements CartService {

    private static final String CART_SESSION_KEY = "CART";

    private final HttpSession session;
    private final BookService bookService;

    public CartServiceImpl(HttpSession session, BookService bookService) {
        this.session = session;
        this.bookService = bookService;
    }

    @SuppressWarnings("unchecked")
    private Map<Long, CartItem> getCart() {
        Map<Long, CartItem> cart = (Map<Long, CartItem>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    @Override
    public void addToCart(Long bookId, int quantity) {
        if (quantity <= 0) {
            quantity = 1;
        }

        Book book = bookService.findById(bookId);
        if (book == null) {
            return;
        }

        Map<Long, CartItem> cart = getCart();

        if (cart.containsKey(bookId)) {
            CartItem item = cart.get(bookId);
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            cart.put(bookId, new CartItem(book, quantity));
        }

        session.setAttribute(CART_SESSION_KEY, cart);
    }

    @Override
    public void updateQuantity(Long bookId, int quantity) {
        Map<Long, CartItem> cart = getCart();

        if (!cart.containsKey(bookId)) {
            return;
        }

        if (quantity <= 0) {
            cart.remove(bookId);
        } else {
            cart.get(bookId).setQuantity(quantity);
        }

        session.setAttribute(CART_SESSION_KEY, cart);
    }

    @Override
    public void removeFromCart(Long bookId) {
        Map<Long, CartItem> cart = getCart();
        cart.remove(bookId);
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    @Override
    public void clearCart() {
        session.removeAttribute(CART_SESSION_KEY);
    }

    @Override
    public Collection<CartItem> getCartItems() {
        return getCart().values();
    }

    @Override
    public double getTotalAmount() {
        return getCart().values().stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    @Override
    public int getTotalQuantity() {
        return getCart().values().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
}