package com.example.Bai4_2280602731_NguyenThiHuongSen.service;

import com.example.Bai4_2280602731_NguyenThiHuongSen.model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {
    private final List<Category> listCategory = new ArrayList<>();

    public CategoryService() {
        listCategory.add(new Category(1, "Điện thoại"));
        listCategory.add(new Category(2, "Laptop"));
    }

    public List<Category> getAll() {
        return listCategory;
    }

    public Category getById(int id) {
        for (Category c : listCategory) {
            if (c.getId() == id) return c;
        }
        return null;
    }
}
