package com.example.BT05_2280602731_NguyenThiHuongSen.controller;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Book;
import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Category;
import com.example.BT05_2280602731_NguyenThiHuongSen.service.BookService;
import com.example.BT05_2280602731_NguyenThiHuongSen.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final CategoryService categoryService;
    private final Path uploadRoot = Paths.get("uploads");

    public BookController(BookService bookService, CategoryService categoryService) {
        this.bookService = bookService;
        this.categoryService = categoryService;
    }

    @GetMapping
    public String rootRedirect(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        return isAdmin ? "redirect:/books/admin/manage" : "redirect:/books/shop";
    }

    @GetMapping("/shop")
    public String userList(@RequestParam(defaultValue = "0") int page,
                           @RequestParam(defaultValue = "") String keyword,
                           @RequestParam(required = false) Long categoryId,
                           @RequestParam(defaultValue = "") String sort,
                           Model model) {

        Page<Book> bookPage = bookService.searchFilterAndSort(keyword, categoryId, sort, page, 5);

        model.addAttribute("books", bookPage.getContent());
        model.addAttribute("bookPage", bookPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", bookPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("sort", sort);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("categories", categoryService.findAll());

        return "books/user-list";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/list")
    public String adminList(@RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "") String keyword,
                            @RequestParam(required = false) Long categoryId,
                            @RequestParam(defaultValue = "") String sort,
                            Model model) {

        Page<Book> bookPage = bookService.searchFilterAndSort(keyword, categoryId, sort, page, 5);

        model.addAttribute("books", bookPage.getContent());
        model.addAttribute("bookPage", bookPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", bookPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("sort", sort);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("categories", categoryService.findAll());

        return "books/admin-list";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/manage")
    public String adminManage(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "") String keyword,
                              @RequestParam(required = false) Long categoryId,
                              @RequestParam(defaultValue = "") String sort,
                              Model model) {

        Page<Book> bookPage = bookService.searchFilterAndSort(keyword, categoryId, sort, page, 5);

        model.addAttribute("books", bookPage.getContent());
        model.addAttribute("bookPage", bookPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", bookPage.getTotalPages());
        model.addAttribute("keyword", keyword);
        model.addAttribute("sort", sort);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("categories", categoryService.findAll());

        return "books/admin-manage";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", categoryService.findAll());
        return "books/form";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public String create(@ModelAttribute Book book,
                         @RequestParam("categoryId") Long categoryId,
                         @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        Category category = categoryService.findById(categoryId);
        book.setCategory(category);

        handleUploadImage(book, imageFile, null);
        bookService.save(book);

        return "redirect:/books/admin/manage";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        if (book == null) {
            return "redirect:/books/admin/manage";
        }

        model.addAttribute("book", book);
        model.addAttribute("categories", categoryService.findAll());
        return "books/form";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/edit")
    public String edit(@ModelAttribute Book book,
                       @RequestParam("categoryId") Long categoryId,
                       @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        Book old = bookService.findById(book.getId());
        if (old == null) {
            return "redirect:/books/admin/manage";
        }

        // giữ ảnh cũ nếu không upload ảnh mới
        String oldImage = old.getImageName();
        handleUploadImage(book, imageFile, oldImage);

        // giữ ngày cũ nếu bị null
        if (book.getPublishDate() == null) {
            book.setPublishDate(old.getPublishDate());
        }

        // giữ category
        Category category = categoryService.findById(categoryId);
        book.setCategory(category);

        bookService.save(book);
        return "redirect:/books/admin/manage";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) throws IOException {
        Book old = bookService.findById(id);

        if (old != null && old.getImageName() != null && !old.getImageName().isBlank()) {
            Files.deleteIfExists(uploadRoot.resolve(old.getImageName()));
        }

        bookService.deleteById(id);
        return "redirect:/books/admin/manage";
    }

    private void handleUploadImage(Book book, MultipartFile imageFile, String oldImageName) throws IOException {
        if (imageFile == null || imageFile.isEmpty()) {
            book.setImageName(oldImageName);
            return;
        }

        if (!Files.exists(uploadRoot)) {
            Files.createDirectories(uploadRoot);
        }

        if (oldImageName != null && !oldImageName.isBlank()) {
            Files.deleteIfExists(uploadRoot.resolve(oldImageName));
        }

        String original = imageFile.getOriginalFilename() == null ? "" : imageFile.getOriginalFilename();
        String ext = "";
        int dot = original.lastIndexOf('.');
        if (dot >= 0) {
            ext = original.substring(dot);
        }

        String fileName = System.currentTimeMillis() + "_" + UUID.randomUUID() + ext;
        Path target = uploadRoot.resolve(fileName);

        Files.copy(imageFile.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        book.setImageName(fileName);
    }
}