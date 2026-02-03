package com.example.Buoi2_2280602731_NguyenThiHuongSen.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class HomeController {
    @GetMapping("/home")
    public String Index(){
        return "index";
    }
}