package com.example.BT05_2280602731_NguyenThiHuongSen.controller;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Book;
import com.example.BT05_2280602731_NguyenThiHuongSen.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.security.access.prepost.PreAuthorize;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final Path uploadRoot = Paths.get("uploads");

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "books/list";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public String create(@ModelAttribute Book book,
                         @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        handleUploadImage(book, imageFile, null);
        bookService.save(book);
        return "redirect:/books";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        if (book == null) return "redirect:/books";
        model.addAttribute("book", book);
        return "books/form";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/edit")
    public String edit(@ModelAttribute Book book,
                       @RequestParam("imageFile") MultipartFile imageFile) throws IOException {

        Book old = bookService.findById(book.getId());
        String oldImage = (old != null) ? old.getImageName() : null;

        handleUploadImage(book, imageFile, oldImage);
        bookService.save(book);
        return "redirect:/books";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) throws IOException {
        Book old = bookService.findById(id);
        if (old != null && old.getImageName() != null && !old.getImageName().isBlank()) {
            Files.deleteIfExists(uploadRoot.resolve(old.getImageName()));
        }
        bookService.deleteById(id);
        return "redirect:/books";
    }

    private void handleUploadImage(Book book, MultipartFile imageFile, String oldImageName) throws IOException {
        if (imageFile == null || imageFile.isEmpty()) {
            book.setImageName(oldImageName); // giữ ảnh cũ khi edit mà không upload mới
            return;
        }

        if (!Files.exists(uploadRoot)) Files.createDirectories(uploadRoot);

        if (oldImageName != null && !oldImageName.isBlank()) {
            Files.deleteIfExists(uploadRoot.resolve(oldImageName));
        }

        String original = imageFile.getOriginalFilename() == null ? "" : imageFile.getOriginalFilename();
        String ext = "";
        int dot = original.lastIndexOf('.');
        if (dot >= 0) ext = original.substring(dot);

        String fileName = System.currentTimeMillis() + "_" + UUID.randomUUID() + ext;
        Path target = uploadRoot.resolve(fileName);

        Files.copy(imageFile.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        book.setImageName(fileName);
    }
}