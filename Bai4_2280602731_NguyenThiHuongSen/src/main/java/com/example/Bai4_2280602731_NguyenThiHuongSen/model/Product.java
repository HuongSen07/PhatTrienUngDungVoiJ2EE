package com.example.Bai4_2280602731_NguyenThiHuongSen.model;

import jakarta.validation.constraints.*;

public class Product {
    private int id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(max = 200, message = "Tên sản phẩm không quá 200 ký tự")
    private String name;

    @NotNull(message = "Giá sản phẩm không được để trống")
    @Min(value = 1, message = "Giá sản phẩm phải lớn hơn 0")
    @Max(value = 9999999, message = "Giá sản phẩm không quá 9,999,999")
    private Integer price;

    private String image;

    //@NotNull(message = "Vui lòng chọn danh mục")
    private Category category;

    public Product() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}
