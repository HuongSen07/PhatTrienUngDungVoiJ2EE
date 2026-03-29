package com.example.BT05_2280602731_NguyenThiHuongSen.controller;

import com.example.BT05_2280602731_NguyenThiHuongSen.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CheckoutController {

    private final OrderService orderService;

    public CheckoutController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/checkout")
    public String checkout(Authentication authentication) {
        String username = authentication.getName();
        orderService.checkout(username);
        return "redirect:/orders/my";
    }
}