package com.example.BT05_2280602731_NguyenThiHuongSen.service;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> findAll();
    Category findById(Long id);
}