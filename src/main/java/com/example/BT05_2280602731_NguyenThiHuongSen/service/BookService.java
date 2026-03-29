package com.example.BT05_2280602731_NguyenThiHuongSen.service;

import com.example.BT05_2280602731_NguyenThiHuongSen.entity.Book;
import org.springframework.data.domain.Page;

import java.util.List;

public interface BookService {
    List<Book> findAll();
    Book findById(Long id);
    Book save(Book book);
    void deleteById(Long id);

    Page<Book> findPaginated(int page, int size);
    Page<Book> searchFilterAndSort(String keyword, Long categoryId, String sort, int page, int size);
}