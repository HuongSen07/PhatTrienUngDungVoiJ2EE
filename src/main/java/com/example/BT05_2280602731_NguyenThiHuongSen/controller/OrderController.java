package com.example.BT05_2280602731_NguyenThiHuongSen.controller;

import com.example.BT05_2280602731_NguyenThiHuongSen.service.OrderService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/my")
    public String myOrders(Authentication authentication, Model model) {
        String username = authentication.getName();
        model.addAttribute("orders", orderService.getOrdersByUsername(username));
        return "orders/my-orders";
    }

    @PostMapping("/cancel/{id}")
    public String cancelOrder(@PathVariable Long id, Authentication authentication) {
        String username = authentication.getName();
        orderService.cancelOrder(id, username);
        return "redirect:/orders/my";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminOrders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "orders/admin-orders";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/confirm/{id}")
    public String confirmOrder(@PathVariable Long id) {
        orderService.confirmOrder(id);
        return "redirect:/orders/admin";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/cancel/{id}")
    public String adminCancelOrder(@PathVariable Long id) {
        orderService.adminCancelOrder(id);
        return "redirect:/orders/admin";
    }
}