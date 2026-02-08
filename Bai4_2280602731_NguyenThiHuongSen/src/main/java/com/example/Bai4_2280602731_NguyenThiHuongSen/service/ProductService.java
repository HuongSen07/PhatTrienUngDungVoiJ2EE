package com.example.Bai4_2280602731_NguyenThiHuongSen.service;

import com.example.Bai4_2280602731_NguyenThiHuongSen.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final List<Product> listProduct = new ArrayList<>();
    private int nextId = 1;

    public List<Product> getAll() {
        return listProduct;
    }

    public Product getById(int id) {
        for (Product p : listProduct) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public void add(Product product) {
        product.setId(nextId++);
        listProduct.add(product);
    }

    public void update(Product product) {
        Product p = getById(product.getId());
        if (p != null) {
            p.setName(product.getName());
            p.setPrice(product.getPrice());
            p.setCategory(product.getCategory());
            p.setImage(product.getImage());
        }
    }

    public void delete(int id) {
        listProduct.removeIf(p -> p.getId() == id);
    }
}
