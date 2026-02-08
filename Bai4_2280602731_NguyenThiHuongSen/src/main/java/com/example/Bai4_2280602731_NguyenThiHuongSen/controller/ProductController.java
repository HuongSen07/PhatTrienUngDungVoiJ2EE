package com.example.Bai4_2280602731_NguyenThiHuongSen.controller;

import com.example.Bai4_2280602731_NguyenThiHuongSen.model.Category;
import com.example.Bai4_2280602731_NguyenThiHuongSen.model.Product;
import com.example.Bai4_2280602731_NguyenThiHuongSen.service.CategoryService;
import com.example.Bai4_2280602731_NguyenThiHuongSen.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    // LIST
    @GetMapping
    public String index(Model model) {
        model.addAttribute("products", productService.getAll());
        return "product/products";
    }

    // SHOW CREATE
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAll());
        model.addAttribute("selectedCategoryId", null);
        return "product/create";
    }

    // HANDLE CREATE
    @PostMapping("/create")
    public String save(@Valid @ModelAttribute("product") Product product,
                       BindingResult result,
                       @RequestParam(value = "categoryId", required = false) Integer categoryId,
                       @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                       Model model) {

        // ===== Bind category thủ công =====
        Category selected = null;
        if (categoryId != null && categoryId > 0) {
            selected = categoryService.getById(categoryId);
        }
        product.setCategory(selected);

        if (selected == null) {
            result.rejectValue("category", "category.null", "Vui lòng chọn danh mục");
        }

        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            model.addAttribute("selectedCategoryId", categoryId);
            return "product/create";
        }

        // ===== Upload image -> uploads/images =====
        String savedFileName = "";
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String uploadDir = "uploads/images/";
                Files.createDirectories(Paths.get(uploadDir));

                String original = imageFile.getOriginalFilename();
                String ext = "";
                if (original != null && original.contains(".")) {
                    ext = original.substring(original.lastIndexOf("."));
                }

                savedFileName = UUID.randomUUID() + ext;
                Path filePath = Paths.get(uploadDir, savedFileName);
                Files.write(filePath, imageFile.getBytes());
            } catch (Exception e) {
                e.printStackTrace();
                savedFileName = "";
            }
        }

        product.setImage(savedFileName);

        productService.add(product);
        return "redirect:/products";
    }

    // SHOW EDIT
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        Product p = productService.getById(id);
        if (p == null) return "redirect:/products";

        model.addAttribute("product", p);
        model.addAttribute("categories", categoryService.getAll());
        model.addAttribute("selectedCategoryId", (p.getCategory() != null) ? p.getCategory().getId() : null);
        return "product/edit";
    }

    // HANDLE EDIT
    @PostMapping("/edit")
    public String update(@Valid @ModelAttribute("product") Product product,
                         BindingResult result,
                         @RequestParam(value = "categoryId", required = false) Integer categoryId,
                         @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                         Model model) {

        // bind category
        Category selected = null;
        if (categoryId != null && categoryId > 0) {
            selected = categoryService.getById(categoryId);
        }
        product.setCategory(selected);

        if (selected == null) {
            result.rejectValue("category", "category.null", "Vui lòng chọn danh mục");
        }

        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            model.addAttribute("selectedCategoryId", categoryId);
            return "product/edit";
        }

        // giữ ảnh cũ nếu không upload mới
        Product old = productService.getById(product.getId());
        String oldImage = (old != null) ? old.getImage() : "";

        String savedFileName = oldImage;
        if (imageFile != null && !imageFile.isEmpty()) {
            try {
                String uploadDir = "uploads/images/";
                Files.createDirectories(Paths.get(uploadDir));

                String original = imageFile.getOriginalFilename();
                String ext = "";
                if (original != null && original.contains(".")) {
                    ext = original.substring(original.lastIndexOf("."));
                }

                savedFileName = UUID.randomUUID() + ext;
                Path filePath = Paths.get(uploadDir, savedFileName);
                Files.write(filePath, imageFile.getBytes());
            } catch (Exception e) {
                e.printStackTrace();
                savedFileName = oldImage;
            }
        }

        product.setImage(savedFileName);

        productService.update(product);
        return "redirect:/products";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        productService.delete(id);
        return "redirect:/products";
    }
}
