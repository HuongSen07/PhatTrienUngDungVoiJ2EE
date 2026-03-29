package com.example.BT05_2280602731_NguyenThiHuongSen.controller;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Account;
import com.example.BT05_2280602731_NguyenThiHuongSen.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ================= LOGIN =================
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // ================= ACCESS DENIED =================
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }

    // ================= REGISTER (GET) =================
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("account", new Account());
        return "register";
    }

    // ================= REGISTER (POST) =================
    @PostMapping("/register")
    public String register(
            @ModelAttribute("account") Account account,
            @RequestParam("confirmPassword") String confirmPassword,
            Model model
    ) {

        // ===== validate =====
        if (account.getUsername() == null || account.getUsername().trim().isEmpty()) {
            model.addAttribute("error", "Username không được để trống");
            return "register";
        }

        if (account.getUsername().length() < 3) {
            model.addAttribute("error", "Username phải >= 3 ký tự");
            return "register";
        }

        if (account.getPassword() == null || account.getPassword().isEmpty()) {
            model.addAttribute("error", "Password không được để trống");
            return "register";
        }

        if (account.getPassword().length() < 6) {
            model.addAttribute("error", "Password phải >= 6 ký tự");
            return "register";
        }

        if (!account.getPassword().equals(confirmPassword)) {
            model.addAttribute("error", "Xác nhận mật khẩu không khớp");
            return "register";
        }

        // ===== check username tồn tại =====
        if (accountService.existsByUsername(account.getUsername())) {
            model.addAttribute("error", "Username đã tồn tại");
            return "register";
        }

        // ===== encode password =====
        account.setPassword(passwordEncoder.encode(account.getPassword()));
        account.setEnabled(true);

        // ===== lưu account (ROLE_USER) =====
        accountService.registerUser(account);

        // ===== thành công =====
        model.addAttribute("success", "Đăng ký thành công! Hãy đăng nhập.");
        return "login";
    }
}